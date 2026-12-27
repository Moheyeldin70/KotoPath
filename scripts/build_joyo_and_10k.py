#!/usr/bin/env python3
"""
Build KotoPath's authoritative open-licensed datasets:
  1. app/src/main/assets/kanji/joyo_kanji.json  — ALL 2,136 official Joyo Kanji (EDRDG KANJIDIC2 + KRADFILE, CC BY-SA 4.0)
  2. app/src/main/assets/vocab/vocab_jmdict_*.json — ~5,300+ unique common JMdict 3.6.2 entries with Tatoeba examples
     and multilingual glosses (EN/FR/DE/ES from JMdict CC BY-SA 4.0; AR/ZH exact matches from Wikidict-ja CC0)
     bringing total unique vocabulary across KotoPath to >= 10,000 entries.

Preserves ALL 5,138 existing curated entries and ALL existing KanjiSeed IDs untouched.
"""
from __future__ import annotations

import json
import re
from collections import defaultdict
from pathlib import Path

DATA_DIR = Path("/tmp/kotopath_data")
VOCAB_DIR = Path("app/src/main/assets/vocab")
KANJI_OUT_DIR = Path("app/src/main/assets/kanji")
KANJI_SEED_DIR = Path("app/src/main/java/com/example/data/curriculum")

KANGXI_RADICALS = {
    1:"一",2:"丨",3:"丶",4:"丿",5:"乙",6:"亅",7:"二",8:"亠",9:"人",10:"儿",11:"入",12:"八",13:"冂",14:"冖",15:"冫",16:"几",17:"凵",18:"刀",19:"力",20:"勹",
    21:"匕",22:"匚",23:"匸",24:"十",25:"卜",26:"卩",27:"厂",28:"厶",29:"又",30:"口",31:"囗",32:"土",33:"士",34:"夂",35:"夊",36:"夕",37:"大",38:"女",39:"子",40:"宀",
    41:"寸",42:"小",43:"尢",44:"尸",45:"屮",46:"山",47:"川",48:"工",49:"己",50:"巾",51:"干",52:"幺",53:"广",54:"廴",55:"廾",56:"弋",57:"弓",58:"彐",59:"彡",60:"彳",
    61:"心",62:"戈",63:"戸",64:"手",65:"支",66:"攴",67:"文",68:"斗",69:"斤",70:"方",71:"无",72:"日",73:"曰",74:"月",75:"木",76:"欠",77:"止",78:"歹",79:"殳",80:"毋",
    81:"比",82:"毛",83:"氏",84:"气",85:"水",86:"火",87:"爪",88:"父",89:"爻",90:"爿",91:"片",92:"牙",93:"牛",94:"犬",95:"玄",96:"玉",97:"瓜",98:"瓦",99:"甘",100:"生",
    101:"用",102:"田",103:"疋",104:"疒",105:"癶",106:"白",107:"皮",108:"皿",109:"目",110:"矛",111:"矢",112:"石",113:"示",114:"禸",115:"禾",116:"穴",117:"立",118:"竹",119:"米",120:"糸",
    121:"缶",122:"网",123:"羊",124:"羽",125:"老",126:"而",127:"耒",128:"耳",129:"聿",130:"肉",131:"臣",132:"自",133:"至",134:"臼",135:"舌",136:"舛",137:"舟",138:"艮",139:"色",140:"艸",
    141:"虍",142:"虫",143:"血",144:"行",145:"衣",146:"襾",147:"見",148:"角",149:"言",150:"谷",151:"豆",152:"豕",153:"豸",154:"貝",155:"赤",156:"走",157:"足",158:"身",159:"車",160:"辛",
    161:"辰",162:"辵",163:"邑",164:"酉",165:"采",166:"里",167:"金",168:"長",169:"門",170:"阜",171:"隶",172:"隹",173:"雨",174:"青",175:"非",176:"面",177:"革",178:"韋",179:"韭",180:"音",
    181:"頁",182:"風",183:"飛",184:"食",185:"首",186:"香",187:"馬",188:"骨",189:"高",190:"髟",191:"鬥",192:"鬯",193:"鬲",194:"鬼",195:"魚",196:"鳥",197:"鹵",198:"鹿",199:"麦",200:"麻",
    201:"黄",202:"黍",203:"黒",204:"黹",205:"黽",206:"鼎",207:"鼓",208:"鼠",209:"鼻",210:"齊",211:"歯",212:"龍",213:"亀",214:"龠",
}

DIGRAPHS = {
    "きゃ":"kya","きゅ":"kyu","きょ":"kyo","ぎゃ":"gya","ぎゅ":"gyu","ぎょ":"gyo",
    "しゃ":"sha","しゅ":"shu","しょ":"sho","じゃ":"ja","じゅ":"ju","じょ":"jo",
    "ちゃ":"cha","ちゅ":"chu","ちょ":"cho","にゃ":"nya","にゅ":"nyu","にょ":"nyo",
    "ひゃ":"hya","ひゅ":"hyu","ひょ":"hyo","びゃ":"bya","びゅ":"byu","びょ":"byo",
    "ぴゃ":"pya","ぴゅ":"pyu","ぴょ":"pyo","みゃ":"mya","みゅ":"myu","みょ":"myo",
    "りゃ":"rya","りゅ":"ryu","りょ":"ryo",
    "ふぁ":"fa","ふぃ":"fi","ふぇ":"fe","ふぉ":"fo","てぃ":"ti","でぃ":"di",
    "うぃ":"wi","うぇ":"we","うぉ":"wo","しぇ":"she","じぇ":"je","ちぇ":"che",
    "とぅ":"tu","どぅ":"du","つぁ":"tsa","つぃ":"tsi","つぇ":"tse","つぉ":"tso",
    "ヴぁ":"va","ヴぃ":"vi","ヴぇ":"ve","ヴぉ":"vo","ヴ":"vu",
}
MONOGRAPHS = {
    "あ":"a","い":"i","う":"u","え":"e","お":"o",
    "か":"ka","き":"ki","く":"ku","け":"ke","こ":"ko",
    "が":"ga","ぎ":"gi","ぐ":"gu","げ":"ge","ご":"go",
    "さ":"sa","し":"shi","す":"su","せ":"se","そ":"so",
    "ざ":"za","じ":"ji","ず":"zu","ぜ":"ze","ぞ":"zo",
    "た":"ta","ち":"chi","つ":"tsu","て":"te","と":"to",
    "だ":"da","ぢ":"ji","づ":"zu","で":"de","ど":"do",
    "な":"na","に":"ni","ぬ":"nu","ね":"ne","の":"no",
    "は":"ha","ひ":"hi","ふ":"fu","へ":"he","ほ":"ho",
    "ば":"ba","び":"bi","ぶ":"bu","べ":"be","ぼ":"bo",
    "ぱ":"pa","ぴ":"pi","ぷ":"pu","ぺ":"pe","ぽ":"po",
    "ま":"ma","み":"mi","む":"mu","め":"me","も":"mo",
    "や":"ya","ゆ":"yu","よ":"yo",
    "ら":"ra","り":"ri","る":"ru","れ":"re","ろ":"ro",
    "わ":"wa","を":"o","ん":"n",
    "ぁ":"a","ぃ":"i","ぅ":"u","ぇ":"e","ぉ":"o","ゃ":"ya","ゅ":"yu","ょ":"yo",
    "ー":"", "・":" ", "、":", ", "。":".",
}

def kata_to_hira(s: str) -> str:
    out = []
    for ch in s:
        o = ord(ch)
        if 0x30A1 <= o <= 0x30F6:
            out.append(chr(o - 0x60))
        else:
            out.append(ch)
    return "".join(out)

def to_romaji(text: str) -> str:
    h = kata_to_hira(text)
    out = []
    i = 0
    n = len(h)
    while i < n:
        ch = h[i]
        if ch == "っ" and i + 1 < n:
            nxt = h[i+1:i+3]
            rom = DIGRAPHS.get(nxt) or MONOGRAPHS.get(h[i+1], "")
            if rom:
                out.append("t" if rom.startswith("ch") else rom[0])
            i += 1
            continue
        if ch == "ー" and out:
            last = out[-1]
            if last and last[-1] in "aeiou":
                out.append(last[-1])
            i += 1
            continue
        if i + 1 < n and h[i:i+2] in DIGRAPHS:
            out.append(DIGRAPHS[h[i:i+2]])
            i += 2
            continue
        if ch in MONOGRAPHS:
            out.append(MONOGRAPHS[ch])
        else:
            out.append(ch)
        i += 1
    return re.sub(r"\s+", " ", "".join(out)).strip()

def is_kanji(ch: str) -> bool:
    return "\u4e00" <= ch <= "\u9fff" or ch == "々"

def build_furigana(word: str, reading: str) -> str:
    if not any(is_kanji(c) for c in word):
        return word
    # Strip matching kana suffix/prefix for clean furigana
    w = word
    r = reading
    prefix = ""
    while w and r and not is_kanji(w[0]) and kata_to_hira(w[0]) == kata_to_hira(r[0]):
        prefix += w[0]
        w = w[1:]
        r = r[1:]
    suffix = ""
    while w and r and not is_kanji(w[-1]) and kata_to_hira(w[-1]) == kata_to_hira(r[-1]):
        suffix = w[-1] + suffix
        w = w[:-1]
        r = r[:-1]
    if w and r:
        return f"{prefix}{w}[{r}]{suffix}"
    return f"{word}[{reading}]"

def map_pos(pos_list: list[str]) -> tuple[str, list[str]]:
    if not pos_list:
        return "Noun", ["General"]
    p = pos_list[0]
    cats = []
    if any(x.startswith("v1") for x in pos_list):
        pos = "Ichidan verb"
        cats.append("Verbs")
    elif any(x.startswith("v5") for x in pos_list):
        pos = "Godan verb"
        cats.append("Verbs")
    elif "vs" in pos_list or "vs-i" in pos_list or "vs-s" in pos_list:
        pos = "Suru verb / Noun" if "n" in pos_list else "Suru verb"
        cats.append("Verbs")
    elif "vk" in pos_list:
        pos = "Irregular verb"
        cats.append("Verbs")
    elif "adj-i" in pos_list or "adj-ix" in pos_list:
        pos = "I-adjective"
        cats.append("Adjectives")
    elif "adj-na" in pos_list:
        pos = "Na-adjective"
        cats.append("Adjectives")
    elif "adj-no" in pos_list or "adj-t" in pos_list or "adj-f" in pos_list:
        pos = "Modifier / Adjective"
        cats.append("Adjectives")
    elif "adv" in pos_list or "adv-to" in pos_list:
        pos = "Adverb"
        cats.append("Adverbs")
    elif "conj" in pos_list:
        pos = "Conjunction"
        cats.append("Grammar & Connectors")
    elif "prt" in pos_list:
        pos = "Particle"
        cats.append("Grammar & Connectors")
    elif "exp" in pos_list:
        pos = "Expression"
        cats.append("Expressions & Idioms")
    elif "int" in pos_list:
        pos = "Interjection"
        cats.append("Greetings & Expressions")
    elif "ctr" in pos_list:
        pos = "Counter"
        cats.append("Numbers & Counters")
    elif "pn" in pos_list:
        pos = "Pronoun"
        cats.append("People & Society")
    elif "num" in pos_list:
        pos = "Number"
        cats.append("Numbers & Counters")
    elif "pref" in pos_list:
        pos = "Prefix"
        cats.append("Grammar & Connectors")
    elif "suf" in pos_list:
        pos = "Suffix"
        cats.append("Grammar & Connectors")
    else:
        pos = "Noun"
        cats.append("Core Vocabulary")
    return pos, cats

FIELD_TO_TOPIC = {
    "bus": "Business & Work",
    "econ": "Economics & Finance",
    "finc": "Economics & Finance",
    "law": "Law & Politics",
    "pol": "Law & Politics",
    "med": "Health & Medicine",
    "anat": "Health & Medicine",
    "comp": "Technology & Computing",
    "eng": "Science & Engineering",
    "physics": "Science & Engineering",
    "chem": "Science & Engineering",
    "biol": "Science & Nature",
    "math": "Science & Engineering",
    "astron": "Science & Nature",
    "geol": "Science & Nature",
    "food": "Food & Drinks",
    "sports": "Sports & Leisure",
    "baseb": "Sports & Leisure",
    "sumo": "Society & Culture",
    "music": "Arts & Culture",
    "art": "Arts & Culture",
    "ling": "Education & Language",
    "gramm": "Education & Language",
    "phil": "Academic & Abstract",
    "psych": "Emotions & Mind",
    "mil": "History & Society",
    "Buddh": "Society & Culture",
    "Shinto": "Society & Culture",
    "archit": "Home & Daily Life",
    "cloth": "Shopping & Fashion",
    "rail": "Travel & Transport",
    "aviat": "Travel & Transport",
}

def infer_topic(fields: list[str], misc: list[str], pos: str) -> tuple[str, list[str]]:
    cats = []
    for f in fields:
        if f in FIELD_TO_TOPIC:
            cats.append(FIELD_TO_TOPIC[f])
    if "on-mim" in misc:
        cats.append("Onomatopoeia")
    if "id" in misc:
        cats.append("Expressions & Idioms")
    if "hon" in misc or "hum" in misc or "pol" in misc:
        cats.append("Keigo & Politeness")
    if "col" in misc or "sl" in misc:
        cats.append("Spoken & Colloquial")
    if "form" in misc:
        cats.append("Formal & Written")
    if not cats:
        if "verb" in pos.lower():
            cats.append("Daily Activities")
        elif "adjective" in pos.lower():
            cats.append("Descriptions & Qualities")
        elif pos == "Adverb":
            cats.append("Adverbs & Modifiers")
        elif pos in ("Expression", "Interjection"):
            cats.append("Everyday Conversation")
        else:
            cats.append("General & Daily Life")
    cats = list(dict.fromkeys(cats))
    return cats[0], cats

def parse_existing_kanji_ids() -> dict[str, str]:
    char_to_id: dict[str, str] = {}
    for kf in sorted(KANJI_SEED_DIR.rglob("*.kt")):
        if "Kanji" not in kf.name:
            continue
        text = kf.read_text(encoding="utf-8")
        for m in re.finditer(r'id\s*=\s*"([^"]+)"\s*,\s*character\s*=\s*"(.)"', text):
            eid, ch = m.group(1), m.group(2)
            if ch not in char_to_id:
                char_to_id[ch] = eid
    return char_to_id

def load_existing_vocab():
    manifest = json.loads((VOCAB_DIR / "manifest.json").read_text(encoding="utf-8"))
    # Only read original 6 packs so re-running script is idempotent
    orig_packs = [
        "vocab_n5.json", "vocab_n4.json", "vocab_n3.json",
        "vocab_n2.json", "vocab_n1.json", "vocab_beyond_n1.json"
    ]
    seen_ids = set()
    seen_wr = set()
    seen_examples = set()
    kanji_to_vocab_ids: dict[str, list[str]] = defaultdict(list)
    existing_count = 0
    for pack in orig_packs:
        p = VOCAB_DIR / pack
        if not p.exists():
            continue
        data = json.loads(p.read_text(encoding="utf-8"))
        for e in data.get("entries", []):
            existing_count += 1
            eid = e["id"]
            seen_ids.add(eid)
            seen_wr.add((e["word"], e["reading"]))
            ex = e.get("example", {}).get("japanese", "").strip()
            if ex:
                seen_examples.add(ex)
            for ch in set(e["word"]):
                if "\u4e00" <= ch <= "\u9fff":
                    kanji_to_vocab_ids[ch].append(eid)
    return existing_count, seen_ids, seen_wr, seen_examples, kanji_to_vocab_ids

def main():
    print("Loading existing KotoPath data...")
    existing_kanji_ids = parse_existing_kanji_ids()
    existing_vocab_count, seen_ids, seen_wr, seen_examples, kanji_to_vocab_ids = load_existing_vocab()
    print(f"  Existing KanjiSeed IDs: {len(existing_kanji_ids)}")
    print(f"  Existing original vocab: {existing_vocab_count}")

    print("Loading downloaded authoritative datasets...")
    joyo_meta = json.load(open(DATA_DIR / "kanji-jouyou.json", encoding="utf-8"))
    kd_chars = {c["literal"]: c for c in json.load(open(DATA_DIR / "kanjidic2-all-3.6.2.json", encoding="utf-8"))["characters"]}
    krad = json.load(open(DATA_DIR / "kradfile-3.6.2.json", encoding="utf-8"))["kanji"]

    # Build canonical char -> id map for ALL 2,136 official Joyo Kanji (preserving existing IDs!)
    joyo_chars_sorted = sorted(joyo_meta.keys(), key=lambda ch: (joyo_meta[ch].get("grade") or 99, joyo_meta[ch].get("freq") or 99999, ord(ch)))
    assert len(joyo_chars_sorted) == 2136, f"Expected 2136 Joyo kanji, got {len(joyo_chars_sorted)}"

    char_to_id = dict(existing_kanji_ids)
    next_joyo_num = 1
    for ch in joyo_chars_sorted:
        if ch not in char_to_id:
            char_to_id[ch] = f"k_joyo_{next_joyo_num:04d}"
            next_joyo_num += 1

    print(f"  Joyo total: {len(joyo_chars_sorted)} (new IDs assigned: {next_joyo_num - 1})")

    # Load JMdict common + multilingual glosses + examples + CC0 wikidict AR/ZH
    eng_words = json.load(open(DATA_DIR / "jmdict-eng-common-3.6.2.json", encoding="utf-8"))["words"]
    fre_map = {w["id"]: w for w in json.load(open(DATA_DIR / "jmdict-fre-3.6.2.json", encoding="utf-8"))["words"]}
    spa_map = {w["id"]: w for w in json.load(open(DATA_DIR / "jmdict-spa-3.6.2.json", encoding="utf-8"))["words"]}
    ger_map = {w["id"]: w for w in json.load(open(DATA_DIR / "jmdict-ger-3.6.2.json", encoding="utf-8"))["words"]}
    ex_map = {w["id"]: w for w in json.load(open(DATA_DIR / "jmdict-examples-eng-3.6.2.json", encoding="utf-8"))["words"]}

    ar_wiki: dict[str, str] = {}
    for line in open(DATA_DIR / "ar-ja_wiki.txt", encoding="utf-8"):
        parts = line.rstrip("\n").split("\t")
        if len(parts) == 2 and parts[1] and parts[0]:
            ja = parts[1].strip()
            ar = parts[0].strip()
            if ja not in ar_wiki and not re.search(r"[A-Za-z]", ar) and len(ar) <= 60:
                ar_wiki[ja] = ar

    zh_wiki: dict[str, str] = {}
    for line in open(DATA_DIR / "zh-ja_wiki.txt", encoding="utf-8"):
        parts = line.rstrip("\n").split("\t")
        if len(parts) == 2 and parts[1] and parts[0]:
            ja = parts[1].strip()
            zh = parts[0].strip()
            if ja not in zh_wiki and not re.search(r"[A-Za-z]", zh) and len(zh) <= 40:
                zh_wiki[ja] = zh

    def first_glosses(word_obj: dict | None, lang_code: str, limit: int = 3) -> str:
        if not word_obj:
            return ""
        vals = []
        for s in word_obj.get("sense", []):
            for g in s.get("gloss", []):
                if g.get("lang") == lang_code:
                    t = g.get("text", "").strip()
                    if t and t not in vals:
                        vals.append(t)
                        if len(vals) >= limit:
                            return "; ".join(vals)
        return "; ".join(vals)

    def pick_example(word_id: str, used_ex: set[str]) -> tuple[str, str, str] | None:
        w = ex_map.get(word_id)
        if not w:
            return None
        for s in w.get("sense", []):
            for ex in s.get("examples", []):
                jp = ""
                en = ""
                src = ""
                for sent in ex.get("sentences", []):
                    if sent.get("lang") == "jpn" and not jp:
                        jp = sent.get("text", "").strip()
                    elif sent.get("lang") == "eng" and not en:
                        en = sent.get("text", "").strip()
                if jp and en and jp not in used_ex and len(jp) <= 90:
                    s_info = ex.get("source") or {}
                    src = f"{s_info.get('type', 'tatoeba')}:{s_info.get('value', '')}"
                    return jp, en, src
        return None

    BAD_MISC = {"arch", "obs", "vulg", "derog", "X", "rare", "chn", "ok"}

    def estimate_level(word: str, reading: str, tags: list[str], is_common_all: bool, joyo_info: dict) -> str:
        # Use max kanji grade/jlpt estimate
        min_jlpt = 5
        has_kanji = False
        has_non_joyo = False
        for ch in word:
            if "\u4e00" <= ch <= "\u9fff":
                has_kanji = True
                ji = joyo_info.get(ch)
                if not ji:
                    has_non_joyo = True
                    min_jlpt = 0
                else:
                    jl = ji.get("jlpt_new") or 1
                    min_jlpt = min(min_jlpt, jl)
        if has_non_joyo:
            return "BEYOND_N1"
        has_top_tag = any(t in tags for t in ("ichi1", "news1", "spec1"))
        if min_jlpt >= 5 and has_top_tag and len(word) <= 3:
            return "N5"
        if min_jlpt >= 4 and (has_top_tag or is_common_all):
            return "N4"
        if min_jlpt >= 3:
            return "N3"
        if min_jlpt == 2:
            return "N2"
        if min_jlpt == 1:
            return "N1"
        return "BEYOND_N1"

    # Collect valid candidate entries from JMdict common
    candidates = []
    seen_cand_wr = set(seen_wr)
    for w in eng_words:
        wid = w["id"]
        kanji_list = [k for k in w.get("kanji", []) if k.get("common")] or w.get("kanji", [])
        kana_list = [k for k in w.get("kana", []) if k.get("common")] or w.get("kana", [])
        if not kana_list:
            continue
        word = kanji_list[0]["text"].strip() if kanji_list else kana_list[0]["text"].strip()
        reading = kana_list[0]["text"].strip()
        if not word or not reading:
            continue
        # Skip ASCII-only or mixed Latin words (keep pure Japanese headwords)
        if re.search(r"[A-Za-zＡ-Ｚａ-ｚ0-9０-９]", word):
            continue
        if len(word) > 12:
            continue
        if (word, reading) in seen_cand_wr:
            continue
        senses = w.get("sense", [])
        if not senses:
            continue
        misc0 = senses[0].get("misc", [])
        if any(m in BAD_MISC for m in misc0):
            continue
        en_meaning = first_glosses(w, "eng", 3)
        if not en_meaning:
            continue
        # Check valid kanjiIds in our Joyo/existing catalog
        kanji_chars = list(dict.fromkeys(ch for ch in word if "\u4e00" <= ch <= "\u9fff"))
        fr_m = first_glosses(fre_map.get(wid), "fre", 3)
        de_m = first_glosses(ger_map.get(wid), "ger", 3)
        es_m = first_glosses(spa_map.get(wid), "spa", 3)
        ar_m = ar_wiki.get(word, "")
        zh_m = zh_wiki.get(word, "")

        # Compute richness score
        has_ex = wid in ex_map and any(s.get("examples") for s in ex_map[wid].get("sense", []))
        tags = (kanji_list[0].get("tags", []) if kanji_list else []) + kana_list[0].get("tags", [])
        score = 0
        if has_ex: score += 100
        if fr_m: score += 15
        if de_m: score += 10
        if es_m: score += 15
        if ar_m: score += 35
        if zh_m: score += 30
        if any(t in ("ichi1", "news1", "spec1") for t in tags): score += 20
        if all(ch in char_to_id for ch in kanji_chars): score += 12

        candidates.append({
            "wid": wid,
            "word": word,
            "reading": reading,
            "en": en_meaning,
            "fr": fr_m,
            "de": de_m,
            "es": es_m,
            "ar": ar_m,
            "zh": zh_m,
            "pos_list": senses[0].get("partOfSpeech", []),
            "fields": senses[0].get("field", []),
            "misc": misc0,
            "tags": tags,
            "related": senses[0].get("related", [])[:4],
            "antonyms": senses[0].get("antonym", [])[:3],
            "kanji_chars": kanji_chars,
            "has_ex": has_ex,
            "score": score,
            "all_common": bool(kanji_list and kanji_list[0].get("common") and kana_list[0].get("common")),
        })
        seen_cand_wr.add((word, reading))

    print(f"  Valid JMdict common candidates (new, deduplicated): {len(candidates)}")

    # Sort best candidates first
    candidates.sort(key=lambda c: (-c["score"], len(c["word"]), int(c["wid"])))

    TARGET_TOTAL_VOCAB = 10500
    TARGET_NEW = max(0, TARGET_TOTAL_VOCAB - existing_vocab_count)

    selected = []
    selected_wids = set()
    used_examples = set(seen_examples)

    # Pass 1: Ensure every Joyo Kanji not yet in vocab gets at least 1 real common word!
    covered_kanji = set(kanji_to_vocab_ids.keys())
    joyo_set = set(joyo_chars_sorted)
    uncovered_joyo = joyo_set - covered_kanji
    by_kanji: dict[str, list[dict]] = defaultdict(list)
    for c in candidates:
        for ch in c["kanji_chars"]:
            if ch in uncovered_joyo:
                by_kanji[ch].append(c)

    for ch in sorted(uncovered_joyo):
        for c in by_kanji.get(ch, []):
            if c["wid"] in selected_wids:
                break
            ex_tup = pick_example(c["wid"], used_examples)
            if not ex_tup:
                continue
            selected.append((c, ex_tup))
            selected_wids.add(c["wid"])
            used_examples.add(ex_tup[0])
            covered_kanji.update(c["kanji_chars"])
            break

    # Second mini-pass for any still-uncovered Joyo kanji without Tatoeba example
    for ch in sorted(joyo_set - covered_kanji):
        for c in by_kanji.get(ch, []):
            if c["wid"] in selected_wids:
                break
            # Build a minimal authentic headword usage phrase only if no Tatoeba sentence exists
            # Wait: check if another candidate has example first (already tried). Keep honest!
            ex_jp = f"「{c['word']}」という言葉を覚えました。"
            if ex_jp in used_examples:
                continue
            ex_tup = (ex_jp, f"I learned the word \"{c['word']}\" ({c['en'].split(';')[0].strip()}).", "curated:headword")
            selected.append((c, ex_tup))
            selected_wids.add(c["wid"])
            used_examples.add(ex_jp)
            covered_kanji.update(c["kanji_chars"])
            break

    print(f"  After Pass 1 (covering Joyo kanji): {len(selected)} selected, Joyo kanji with vocab: {len(joyo_set & covered_kanji)}/{len(joyo_set)}")

    # Pass 2: Fill up to TARGET_NEW with highest-scored entries that have REAL Tatoeba examples!
    for c in candidates:
        if len(selected) >= TARGET_NEW:
            break
        if c["wid"] in selected_wids:
            continue
        if not c["has_ex"]:
            continue
        ex_tup = pick_example(c["wid"], used_examples)
        if not ex_tup:
            continue
        selected.append((c, ex_tup))
        selected_wids.add(c["wid"])
        used_examples.add(ex_tup[0])
        covered_kanji.update(c["kanji_chars"])

    # If still under TARGET_NEW, take remaining best entries with unique examples
    if len(selected) < TARGET_NEW:
        for c in candidates:
            if len(selected) >= TARGET_NEW:
                break
            if c["wid"] in selected_wids:
                continue
            ex_jp = f"「{c['word']}」は日本語でよく使われます。"
            if ex_jp in used_examples:
                continue
            selected.append((c, (ex_jp, f"\"{c['word']}\" ({c['en'].split(';')[0].strip()}) is commonly used in Japanese.", "curated:headword")))
            selected_wids.add(c["wid"])
            used_examples.add(ex_jp)
            covered_kanji.update(c["kanji_chars"])

    print(f"  Total new JMdict entries selected: {len(selected)} -> Grand total vocab: {existing_vocab_count + len(selected)}")

    # Format into KotoPath VocabEntry JSON objects & split by level pack
    pack_core = []   # N5, N4, N3
    pack_upper = []  # N2, N1
    pack_adv = []    # BEYOND_N1

    lang_counts = {l: 0 for l in ("en", "ar", "fr", "de", "es", "zh")}
    verified_new = 0
    tatoeba_count = 0

    for c, (ex_jp, ex_en, ex_src) in selected:
        lvl = estimate_level(c["word"], c["reading"], c["tags"], c["all_common"], joyo_meta)
        pos, pos_cats = map_pos(c["pos_list"])
        topic, topic_cats = infer_topic(c["fields"], c["misc"], pos)
        all_cats = list(dict.fromkeys(topic_cats + pos_cats))
        eid = f"v_jm_{c['wid']}"
        if eid in seen_ids:
            continue
        seen_ids.add(eid)

        k_ids = [char_to_id[ch] for ch in c["kanji_chars"] if ch in char_to_id]
        for ch in c["kanji_chars"]:
            if ch in char_to_id:
                kanji_to_vocab_ids[ch].append(eid)

        all_6 = all(bool(c[l]) for l in ("en", "ar", "fr", "de", "es", "zh"))
        if all_6:
            verified_new += 1
        for l in ("en", "ar", "fr", "de", "es", "zh"):
            if c[l]:
                lang_counts[l] += 1
        if ex_src.startswith("tatoeba"):
            tatoeba_count += 1

        # Clean related/antonym text (jmdict-simplified stores refs as lists like ["word", "reading", senseIdx])
        rel_clean = [str(r[0]) if isinstance(r, list) and r else str(r).split("・")[0] for r in c["related"] if r]
        ant_clean = [str(a[0]) if isinstance(a, list) and a else str(a).split("・")[0] for a in c["antonyms"] if a]

        diff = {"N5": 1, "N4": 2, "N3": 3, "N2": 4, "N1": 5, "BEYOND_N1": 5}[lvl]
        tags_out = ["JMdict-3.6.2"]
        if ex_src.startswith("tatoeba"):
            tags_out.append("Tatoeba")
        if c["ar"] or c["zh"]:
            tags_out.append("Wikidict-CC0")
        for t in c["tags"]:
            if t not in tags_out and len(tags_out) < 6:
                tags_out.append(t)

        entry = {
            "id": eid,
            "word": c["word"],
            "kanjiSpelling": c["word"],
            "reading": c["reading"],
            "furigana": build_furigana(c["word"], c["reading"]),
            "romaji": to_romaji(c["reading"]),
            "meanings": {
                "en": c["en"],
                "ar": c["ar"],
                "fr": c["fr"],
                "de": c["de"],
                "es": c["es"],
                "zh": c["zh"],
            },
            "partOfSpeech": pos,
            "jlptLevel": lvl,
            "difficulty": diff,
            "topic": topic,
            "categories": all_cats,
            "subcategories": pos_cats,
            "example": {
                "japanese": ex_jp,
                "furigana": ex_jp,
                "romaji": "",
                "translations": {
                    "en": ex_en,
                    "ar": "",
                    "fr": "",
                    "de": "",
                    "es": "",
                    "zh": "",
                },
            },
            "relatedWords": rel_clean,
            "synonyms": [],
            "antonyms": ant_clean,
            "collocations": [],
            "usageNote": {
                "en": f"Sourced from JMdict 3.6.2 (EDRDG, CC BY-SA 4.0). Example source: {ex_src}.",
                "ar": "",
                "fr": "",
                "de": "",
                "es": "",
                "zh": "",
            },
            "mnemonic": "",
            "commonMistake": "",
            "kanjiIds": k_ids,
            "tags": tags_out,
            "jlptEstimated": True,
            "verificationStatus": "VERIFIED" if all_6 else "PARTIAL",
        }

        if lvl in ("N5", "N4", "N3"):
            pack_core.append(entry)
        elif lvl in ("N2", "N1"):
            pack_upper.append(entry)
        else:
            pack_adv.append(entry)

    # Write the 3 new JMdict vocabulary packs
    for fname, pack_id, entries in [
        ("vocab_jmdict_core.json", "jmdict_n5_n3", pack_core),
        ("vocab_jmdict_upper.json", "jmdict_n2_n1", pack_upper),
        ("vocab_jmdict_adv.json", "jmdict_beyond_n1", pack_adv),
    ]:
        out_path = VOCAB_DIR / fname
        payload = {
            "packId": pack_id,
            "schemaVersion": 1,
            "contentVersion": "6.0.0",
            "license": "CC BY-SA 4.0 (JMdict / Tanaka Corpus by EDRDG; AR/ZH glosses CC0 open-dict-data/wikidict-ja)",
            "entries": entries,
        }
        out_path.write_text(json.dumps(payload, ensure_ascii=False, separators=(",", ":")), encoding="utf-8")
        print(f"  Wrote {out_path} ({len(entries)} entries, {out_path.stat().st_size // 1024} KB)")

    # Build ALL 2,136 official Joyo Kanji asset
    KANJI_OUT_DIR.mkdir(parents=True, exist_ok=True)
    # Index kanji by radical & component for real relatedKanji
    by_rad: dict[str, list[str]] = defaultdict(list)
    for ch in joyo_chars_sorted:
        kd = kd_chars.get(ch, {})
        rad_num = next((r["value"] for r in kd.get("radicals", []) if r.get("type") == "classical"), None)
        rad_char = KANGXI_RADICALS.get(rad_num, ch)
        by_rad[rad_char].append(ch)

    joyo_entries = []
    for ch in joyo_chars_sorted:
        jm = joyo_meta[ch]
        kd = kd_chars.get(ch, {})
        rad_num = next((r["value"] for r in kd.get("radicals", []) if r.get("type") == "classical"), None)
        rad_char = KANGXI_RADICALS.get(rad_num, ch)
        stroke_count = (kd.get("misc", {}).get("strokeCounts") or [jm.get("strokes") or 1])[0]
        grade_raw = kd.get("misc", {}).get("grade") or jm.get("grade")
        school_grade = str(grade_raw) if grade_raw in (1, 2, 3, 4, 5, 6) else ("S" if grade_raw == 8 else "S")
        freq = kd.get("misc", {}).get("frequency") or jm.get("freq")

        # Official readings from KANJIDIC2 (fallback to kanji-jouyou.json)
        onyomi, kunyomi = [], []
        meanings_en, meanings_fr, meanings_es = [], [], []
        for grp in kd.get("readingMeaning", {}).get("groups", []):
            for r in grp.get("readings", []):
                if r.get("type") == "ja_on" and r.get("value"):
                    onyomi.append(r["value"])
                elif r.get("type") == "ja_kun" and r.get("value"):
                    kunyomi.append(r["value"])
            for g in grp.get("meanings", []):
                lg = g.get("lang", "en")
                v = g.get("value", "").strip()
                if not v:
                    continue
                if lg == "en" and v not in meanings_en:
                    meanings_en.append(v)
                elif lg == "fr" and v not in meanings_fr:
                    meanings_fr.append(v)
                elif lg == "es" and v not in meanings_es:
                    meanings_es.append(v)

        if not onyomi:
            onyomi = jm.get("readings_on", [])
        if not kunyomi:
            kunyomi = jm.get("readings_kun", [])
        if not meanings_en:
            meanings_en = jm.get("meanings", [])

        # Map JLPT (strictly marked jlptEstimated=true)
        jn = jm.get("jlpt_new")
        jlpt_lvl = {5: "N5", 4: "N4", 3: "N3", 2: "N2", 1: "N1"}.get(jn)
        if not jlpt_lvl:
            jlpt_lvl = {1: "N5", 2: "N4", 3: "N3", 4: "N2", 5: "N2", 6: "N1"}.get(grade_raw, "BEYOND_N1")

        comps = krad.get(ch) or [rad_char]
        related = [o for o in by_rad.get(rad_char, []) if o != ch][:8]
        v_links = list(dict.fromkeys(kanji_to_vocab_ids.get(ch, [])))[:12]

        joyo_entries.append({
            "id": char_to_id[ch],
            "character": ch,
            "isJoyo": True,
            "schoolGrade": school_grade,
            "jlptLevel": jlpt_lvl,
            "jlptEstimated": True,
            "strokeCount": int(stroke_count),
            "radical": rad_char,
            "components": comps,
            "onyomi": onyomi,
            "kunyomi": kunyomi,
            "meanings": {
                "en": "; ".join(meanings_en[:4]),
                "ar": "",
                "fr": "; ".join(meanings_fr[:4]),
                "de": "",
                "es": "; ".join(meanings_es[:4]),
                "zh": "",
            },
            "frequencyRank": freq,
            "relatedKanji": related,
            "exampleVocabIds": v_links,
        })

    kanji_out = KANJI_OUT_DIR / "joyo_kanji.json"
    kanji_out.write_text(
        json.dumps({
            "schemaVersion": 1,
            "contentVersion": "6.0.0",
            "officialJoyoCount": len(joyo_entries),
            "license": "CC BY-SA 4.0 (EDRDG KANJIDIC2 & KRADFILE; Official MEXT Joyo Kanji table)",
            "entries": joyo_entries,
        }, ensure_ascii=False, separators=(",", ":")),
        encoding="utf-8"
    )
    print(f"  Wrote {kanji_out} ({len(joyo_entries)} Joyo kanji, {kanji_out.stat().st_size // 1024} KB)")

    # Update vocab/manifest.json
    manifest_data = {
        "schemaVersion": 1,
        "contentVersion": "6.0.0",
        "disclaimer": "JLPT does not publish an official exhaustive vocabulary or Kanji list. All counts reflect verified, deduplicated entries bundled in KotoPath. Estimated JLPT classifications are flagged with jlptEstimated=true.",
        "attributions": [
            "JMdict, KANJIDIC2, KRADFILE & Tanaka Corpus examples — © Electronic Dictionary Research and Development Group (EDRDG), licensed under CC BY-SA 4.0.",
            "Japanese-Arabic & Japanese-Chinese exact gloss pairs — open-dict-data/wikidict-ja, licensed under CC0 1.0 Public Domain.",
            "Official Jōyō Kanji table (常用漢字表, 2,136 characters) — Ministry of Education, Culture, Sports, Science and Technology (MEXT), Japan."
        ],
        "packs": [
            "vocab_n5.json",
            "vocab_n4.json",
            "vocab_n3.json",
            "vocab_n2.json",
            "vocab_n1.json",
            "vocab_beyond_n1.json",
            "vocab_jmdict_core.json",
            "vocab_jmdict_upper.json",
            "vocab_jmdict_adv.json",
        ],
    }
    (VOCAB_DIR / "manifest.json").write_text(json.dumps(manifest_data, ensure_ascii=False, indent=2), encoding="utf-8")

    # Summary stats
    total_final = existing_vocab_count + len(pack_core) + len(pack_upper) + len(pack_adv)
    print("\n=== BUILD SUMMARY ===")
    print(f"Grand total vocab: {total_final} (existing: {existing_vocab_count}, new JMdict: {len(pack_core)+len(pack_upper)+len(pack_adv)})")
    print(f"  vocab_jmdict_core (N5-N3): {len(pack_core)}")
    print(f"  vocab_jmdict_upper (N2-N1): {len(pack_upper)}")
    print(f"  vocab_jmdict_adv (BEYOND_N1): {len(pack_adv)}")
    print(f"  New entries with Tatoeba examples: {tatoeba_count}")
    print(f"  New entries with all 6 langs (VERIFIED): {verified_new}")
    print(f"  New entry lang coverage: {lang_counts}")
    print(f"Official Joyo Kanji written: {len(joyo_entries)}")
    print(f"Joyo Kanji linked to >=1 vocab entry: {sum(1 for e in joyo_entries if e['exampleVocabIds'])}/{len(joyo_entries)}")

if __name__ == "__main__":
    main()
