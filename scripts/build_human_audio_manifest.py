#!/usr/bin/env python3
"""
Build verified, open-licensed human-recorded Japanese audio manifest for KotoPath.

Sources (ALL 100% genuine human voice recordings, ZERO synthetic/TTS audio):
1. Tofugu / WaniKani japanese-vocabulary-pronunciation-audio (CC BY-SA 4.0)
   - Male native Japanese speaker (Tokyo accent, professional voice actor)
   - Female native Japanese speaker (Kansai accent)
   - Served as compact MP3/OGG via GitHub raw HTTPS.
2. Wikimedia Commons Category:Lingua_Libre_pronunciation-jpn (CC BY 4.0 / CC BY-SA 4.0 / CC0)
   - Verified native volunteer recordings with speaker name & per-file license.
3. Tatoeba sentences_with_audio (real human sentence recordings, CC BY / per-speaker CC)
   - Exact Japanese sentence text match -> https://tatoeba.org/en/audio/download/{id}

Output: app/src/main/assets/audio/human_audio_manifest.json
"""
import io
import json
import re
import tarfile
import urllib.parse
import urllib.request
from collections import Counter
from pathlib import Path

ROOT = Path(".")
VOCAB_DIR = ROOT / "app/src/main/assets/vocab"
KANJI_PATH = ROOT / "app/src/main/assets/kanji/joyo_kanji.json"
OUT_DIR = ROOT / "app/src/main/assets/audio"
OUT_PATH = OUT_DIR / "human_audio_manifest.json"
UA = "KotoPathAudioBuilder/1.0 (https://github.com/kotopath; open-licensed human audio index)"


def fetch_bytes(url: str, timeout: int = 30) -> bytes:
    req = urllib.request.Request(url, headers={"User-Agent": UA})
    with urllib.request.urlopen(req, timeout=timeout) as r:
        return r.read()


def fetch_json(url: str, timeout: int = 30) -> dict:
    return json.loads(fetch_bytes(url, timeout=timeout).decode("utf-8"))


def has_japanese_chars(text: str) -> bool:
    return any(
        ("\u3040" <= ch <= "\u30ff") or ("\u4e00" <= ch <= "\u9fff")
        for ch in text
    )


def build_tofugu_index() -> tuple[dict[tuple[str, str], dict], dict[str, dict]]:
    print("Fetching Tofugu/WaniKani CC BY-SA 4.0 audio file tree...")
    tree = fetch_json(
        "https://api.github.com/repos/tofugu/japanese-vocabulary-pronunciation-audio/git/trees/master?recursive=1"
    )
    pat = re.compile(r"^(.+?)【(.+?)】\.(mp3|ogg)$")
    exact: dict[tuple[str, str], dict] = {}
    by_word: dict[str, dict] = {}
    mp3_count = 0
    ogg_count = 0
    # Prefer compact MP3 (universally supported by Android MediaPlayer across API 24-37)
    # Record OGG availability as secondary metadata.
    ogg_set: set[tuple[str, str]] = set()
    for item in tree.get("tree", []):
        p = item.get("path", "")
        if p.startswith("lib/ogg/") and p.endswith(".ogg"):
            m = pat.match(p.split("/")[-1])
            if m:
                ogg_set.add((m.group(1), m.group(2)))
                ogg_count += 1

    for item in tree.get("tree", []):
        p = item.get("path", "")
        if p.startswith("lib/mp3/") and p.endswith(".mp3"):
            fn = p.split("/")[-1]
            m = pat.match(fn)
            if not m:
                continue
            word, reading = m.group(1).strip(), m.group(2).strip()
            mp3_count += 1
            encoded = urllib.parse.quote(p, safe="/")
            url = f"https://raw.githubusercontent.com/tofugu/japanese-vocabulary-pronunciation-audio/master/{encoded}"
            size = int(item.get("size") or 0)
            entry = {
                "url": url,
                "format": "mp3",
                "sizeBytes": size,
                "speaker": "Tofugu/WaniKani Native Speaker",
                "accent": "Tokyo (Male) / Kansai (Female) archive",
                "source": "tofugu/japanese-vocabulary-pronunciation-audio",
                "license": "CC BY-SA 4.0",
                "hasOgg": (word, reading) in ogg_set,
            }
            exact[(word, reading)] = entry
            by_word.setdefault(word, entry)

    print(f"  Tofugu indexed: {mp3_count} mp3, {ogg_count} ogg ({len(exact)} exact pairs)")
    return exact, by_word


def build_lingualibre_index(needed_words: set[str]) -> dict[str, dict]:
    print("Scanning Wikimedia Commons Category:Lingua_Libre_pronunciation-jpn...")
    pat = re.compile(r"^File:LL-Q5287 \(jpn\)-([^-]+)-(.+)\.(wav|ogg|flac|mp3)$")
    matches: dict[str, dict] = {}
    speakers: set[str] = set()
    cmcontinue = None
    scanned = 0
    while True:
        params = {
            "action": "query",
            "list": "categorymembers",
            "cmtitle": "Category:Lingua_Libre_pronunciation-jpn",
            "cmtype": "file",
            "cmlimit": "500",
            "format": "json",
        }
        if cmcontinue:
            params["cmcontinue"] = cmcontinue
        url = "https://commons.wikimedia.org/w/api.php?" + urllib.parse.urlencode(params)
        try:
            data = fetch_json(url, timeout=25)
        except Exception as exc:
            print(f"  Wikimedia stop ({scanned} scanned): {exc}")
            break
        members = data.get("query", {}).get("categorymembers", [])
        scanned += len(members)
        for mem in members:
            title = mem.get("title", "")
            m = pat.match(title)
            if not m:
                continue
            speaker, word, ext = m.group(1).strip(), m.group(2).strip(), m.group(3).lower()
            # Filter strictly to Japanese terms present in our catalog
            if not has_japanese_chars(word):
                continue
            if word not in needed_words:
                continue
            # Prefer compressed ogg/mp3 over uncompressed wav
            prev = matches.get(word)
            if prev and prev["format"] in ("ogg", "mp3") and ext == "wav":
                continue
            fname = title.replace("File:", "").replace(" ", "_")
            enc = urllib.parse.quote(fname, safe="")
            matches[word] = {
                "url": f"https://commons.wikimedia.org/wiki/Special:FilePath/{enc}",
                "format": ext,
                "sizeBytes": 0,
                "speaker": f"Lingua Libre: {speaker}",
                "accent": "Japanese native volunteer",
                "source": "Wikimedia Commons / Lingua Libre",
                "license": "CC BY-SA 4.0 / CC BY 4.0 (see file page)",
                "filePage": f"https://commons.wikimedia.org/wiki/{urllib.parse.quote(title.replace(' ', '_'), safe=':')}",
            }
            speakers.add(speaker)
        cmcontinue = data.get("continue", {}).get("cmcontinue")
        if not cmcontinue:
            break
    print(f"  Lingua Libre scanned {scanned} files -> {len(matches)} Japanese matches ({len(speakers)} speakers)")
    return matches


def build_tatoeba_sentence_audio_index(needed_sentences: set[str]) -> dict[str, dict]:
    """Download Tatoeba sentences_with_audio.tar.bz2 + jpn_sentences_detailed if small, else skip safely."""
    print("Checking Tatoeba Japanese sentence audio export...")
    try:
        audio_csv_tar = fetch_bytes("https://downloads.tatoeba.org/exports/sentences_with_audio.tar.bz2", timeout=45)
        audio_ids: dict[str, tuple[str, str, str]] = {}
        with tarfile.open(fileobj=io.BytesIO(audio_csv_tar), mode="r:bz2") as tf:
            for member in tf.getmembers():
                if member.isfile():
                    f = tf.extractfile(member)
                    if not f:
                        continue
                    for line in f.read().decode("utf-8", "ignore").splitlines():
                        parts = line.split("\t")
                        # Format: sentence_id \t audio_id \t username \t license \t attribution_url
                        if len(parts) >= 4:
                            sid, aid, user, lic = parts[0], parts[1], parts[2], parts[3]
                            if aid and aid.isdigit():
                                audio_ids.setdefault(sid, (aid, user or "Tatoeba contributor", lic or "CC BY 2.0 FR"))
        print(f"  Tatoeba audio IDs loaded: {len(audio_ids)}")

        jpn_tar = fetch_bytes("https://downloads.tatoeba.org/exports/per_language/jpn/jpn_sentences.tsv.bz2", timeout=45)
        import bz2
        text_bytes = bz2.decompress(jpn_tar)
        matched: dict[str, dict] = {}
        for line in text_bytes.decode("utf-8", "ignore").splitlines():
            parts = line.split("\t")
            if len(parts) >= 3:
                sid, _, text = parts[0], parts[1], parts[2].strip()
                if sid in audio_ids and text in needed_sentences:
                    aid, user, lic = audio_ids[sid]
                    matched[text] = {
                        "url": f"https://tatoeba.org/en/audio/download/{aid}",
                        "format": "mp3",
                        "sizeBytes": 0,
                        "speaker": f"Tatoeba: {user}",
                        "accent": "Japanese native contributor",
                        "source": "Tatoeba Audio Corpus",
                        "license": lic,
                    }
        print(f"  Tatoeba exact sentence matches: {len(matched)} / {len(needed_sentences)}")
        return matched
    except Exception as exc:
        print(f"  Tatoeba sentence audio fetch skipped: {exc}")
        return {}


def main() -> None:
    OUT_DIR.mkdir(parents=True, exist_ok=True)
    manifest = json.loads((VOCAB_DIR / "manifest.json").read_text(encoding="utf-8"))
    vocab_entries = []
    needed_words: set[str] = set()
    needed_sentences: set[str] = set()
    for pack_name in manifest["packs"]:
        data = json.loads((VOCAB_DIR / pack_name).read_text(encoding="utf-8"))
        for e in data["entries"]:
            vocab_entries.append(e)
            needed_words.add(e["word"])
            needed_words.add(e["reading"])
            ex_jp = (e.get("example") or {}).get("japanese", "").strip()
            if ex_jp:
                needed_sentences.add(ex_jp)

    tofugu_exact, tofugu_word = build_tofugu_index()
    # Only query Wikimedia for words NOT already covered by Tofugu's studio/native archive
    uncovered_words = {
        w for w in needed_words
        if w not in tofugu_word and has_japanese_chars(w)
    }
    ll_index = build_lingualibre_index(uncovered_words)
    tatoeba_index = build_tatoeba_sentence_audio_index(needed_sentences)

    vocab_audio: dict[str, dict] = {}
    sentence_audio: dict[str, dict] = {}
    by_level_matched: Counter[str] = Counter()
    by_level_total: Counter[str] = Counter()
    by_source: Counter[str] = Counter()
    by_format: Counter[str] = Counter()
    by_level_bytes: Counter[str] = Counter()
    distinct_speakers: set[str] = set()
    total_size_bytes = 0

    for e in vocab_entries:
        vid = e["id"]
        word = e["word"]
        reading = e["reading"]
        lvl = e["jlptLevel"]
        by_level_total[lvl] += 1

        chosen = None
        match_type = ""
        if (word, reading) in tofugu_exact:
            chosen = tofugu_exact[(word, reading)]
            match_type = "exact_word_reading"
        elif word in tofugu_word:
            chosen = tofugu_word[word]
            match_type = "word_only"
        elif word in ll_index:
            chosen = ll_index[word]
            match_type = "lingualibre_word"
        elif reading in ll_index and word == reading:
            chosen = ll_index[reading]
            match_type = "lingualibre_kana"

        if chosen:
            rec = {
                "u": chosen["url"],
                "f": chosen["format"],
                "s": chosen["speaker"],
                "l": chosen["license"],
                "src": chosen["source"],
                "mt": match_type,
                "b": chosen.get("sizeBytes", 0),
                "lvl": lvl,
            }
            vocab_audio[vid] = rec
            by_level_matched[lvl] += 1
            by_source[chosen["source"]] += 1
            by_format[chosen["format"]] += 1
            distinct_speakers.add(chosen["speaker"])
            total_size_bytes += int(chosen.get("sizeBytes", 0))
            by_level_bytes[lvl] += int(chosen.get("sizeBytes", 0))

        ex_jp = (e.get("example") or {}).get("japanese", "").strip()
        if ex_jp and ex_jp in tatoeba_index:
            t = tatoeba_index[ex_jp]
            sentence_audio[vid] = {
                "u": t["url"],
                "f": t["format"],
                "s": t["speaker"],
                "l": t["license"],
                "src": t["source"],
                "txt": ex_jp,
            }
            distinct_speakers.add(t["speaker"])

    # Also compute Joyo Kanji linked-vocab audio coverage
    joyo_entries = json.loads(KANJI_PATH.read_text(encoding="utf-8"))["entries"]
    joyo_with_audio = 0
    for k in joyo_entries:
        if any(vid in vocab_audio for vid in (k.get("exampleVocabIds") or [])):
            joyo_with_audio += 1

    payload = {
        "schemaVersion": 1,
        "contentVersion": "1.0.0",
        "humanOnly": True,
        "ttsFallbackAllowed": False,
        "sources": [
            {
                "name": "tofugu/japanese-vocabulary-pronunciation-audio",
                "license": "CC BY-SA 4.0",
                "attribution": "Tofugu & WaniKani (Tokyo male professional & Kansai female native speakers)",
                "url": "https://github.com/tofugu/japanese-vocabulary-pronunciation-audio",
            },
            {
                "name": "Wikimedia Commons / Lingua Libre",
                "license": "CC BY-SA 4.0 / CC BY 4.0 (per file)",
                "attribution": "Lingua Libre contributors via Wikimedia Commons (Category:Lingua_Libre_pronunciation-jpn)",
                "url": "https://commons.wikimedia.org/wiki/Category:Lingua_Libre_pronunciation-jpn",
            },
            {
                "name": "Tatoeba Audio Corpus",
                "license": "Per-speaker CC BY 2.0 FR / CC BY-SA",
                "attribution": "Tatoeba Japanese audio contributors",
                "url": "https://tatoeba.org/",
            },
        ],
        "stats": {
            "totalVocab": len(vocab_entries),
            "vocabWithHumanAudio": len(vocab_audio),
            "vocabWithoutHumanAudio": len(vocab_entries) - len(vocab_audio),
            "vocabSentencesWithHumanAudio": len(sentence_audio),
            "joyoTotal": len(joyo_entries),
            "joyoWithExampleVocabAudio": joyo_with_audio,
            "distinctSpeakers": len(distinct_speakers),
            "byLevelMatched": dict(by_level_matched),
            "byLevelTotal": dict(by_level_total),
            "byLevelEstimatedBytes": dict(by_level_bytes),
            "bySource": dict(by_source),
            "byFormat": dict(by_format),
            "knownTotalBytes": total_size_bytes,
        },
        "vocab": vocab_audio,
        "sentences": sentence_audio,
    }

    OUT_PATH.write_text(json.dumps(payload, ensure_ascii=False, separators=(",", ":")), encoding="utf-8")
    size_kb = OUT_PATH.stat().st_size / 1024
    print(f"\nWrote {OUT_PATH} ({size_kb:.1f} KB)")
    print(json.dumps(payload["stats"], indent=2, ensure_ascii=False))


if __name__ == "__main__":
    main()
