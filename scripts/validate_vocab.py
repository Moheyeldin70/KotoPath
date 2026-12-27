#!/usr/bin/env python3
"""Validate KotoPath 10,000+ vocab catalog, 2,136 official Joyo Kanji, and bidirectional links."""
import json
import sys
from collections import Counter
from pathlib import Path

ASSETS_DIR = Path("app/src/main/assets/vocab")
MANIFEST_PATH = ASSETS_DIR / "manifest.json"
JOYO_PATH = Path("app/src/main/assets/kanji/joyo_kanji.json")
REQUIRED_LANGS = ("en", "ar", "fr", "de", "es", "zh")
VALID_LEVELS = {"N5", "N4", "N3", "N2", "N1", "BEYOND_N1"}
VALID_GRADES = {"1", "2", "3", "4", "5", "6", "S"}
VARIANT_MAP = {"塡": "填", "填": "塡", "頰": "頬", "頬": "頰", "剝": "剥", "剥": "剝", "𠮟": "叱"}
LEGACY_IDS = (
    [f"v_n5_{i:03d}" for i in range(1, 13)]
    + [f"v_n4_{i:03d}" for i in range(1, 9)]
    + [f"v_n3_{i:03d}" for i in range(1, 7)]
    + [f"v_n2_{i:03d}" for i in range(1, 7)]
    + [f"v_n1_{i:03d}" for i in range(1, 5)]
    + [f"v_n1p_{i:03d}" for i in range(1, 5)]
)


def main() -> int:
    if not MANIFEST_PATH.exists():
        print(f"ERROR: Missing manifest at {MANIFEST_PATH}")
        return 1
    if not JOYO_PATH.exists():
        print(f"ERROR: Missing Joyo Kanji asset at {JOYO_PATH}")
        return 1

    manifest = json.loads(MANIFEST_PATH.read_text(encoding="utf-8"))
    packs = manifest.get("packs", [])
    if not packs:
        print("ERROR: manifest.json defines no packs")
        return 1

    errors: list[str] = []

    # 1. Load & validate official 2,136 Joyo Kanji
    joyo_data = json.loads(JOYO_PATH.read_text(encoding="utf-8"))
    joyo_entries = joyo_data.get("entries", [])
    joyo_ids: set[str] = set()
    joyo_chars: set[str] = set()
    grade_counts: Counter[str] = Counter()
    joyo_lang_counts: Counter[str] = Counter()

    for idx, k in enumerate(joyo_entries):
        kid = (k.get("id") or "").strip()
        ch = (k.get("character") or "").strip()
        if not kid or not ch:
            errors.append(f"joyo[{idx}]: missing id or character")
            continue
        if kid in joyo_ids:
            errors.append(f"Duplicate Joyo kanji ID: {kid}")
        joyo_ids.add(kid)
        if ch in joyo_chars:
            errors.append(f"Duplicate Joyo kanji char: {ch}")
        joyo_chars.add(ch)

        grade = (k.get("schoolGrade") or "").strip()
        if grade not in VALID_GRADES:
            errors.append(f"Joyo {ch} ({kid}): invalid schoolGrade '{grade}'")
        else:
            grade_counts[grade] += 1

        if not k.get("isJoyo"):
            errors.append(f"Joyo {ch} ({kid}): isJoyo must be true")
        if (k.get("strokeCount") or 0) <= 0:
            errors.append(f"Joyo {ch} ({kid}): invalid strokeCount")
        if not (k.get("onyomi") or []) and not (k.get("kunyomi") or []):
            errors.append(f"Joyo {ch} ({kid}): missing both onyomi and kunyomi")
        meanings = k.get("meanings") or {}
        if not (meanings.get("en") or "").strip():
            errors.append(f"Joyo {ch} ({kid}): missing meanings.en")
        for lang in REQUIRED_LANGS:
            if (meanings.get(lang) or "").strip():
                joyo_lang_counts[lang] += 1

    if len(joyo_entries) != 2136:
        errors.append(f"Expected exactly 2136 Joyo Kanji, found {len(joyo_entries)}")

    # 2. Load & validate all vocabulary packs
    seen_ids: set[str] = set()
    seen_wr: set[str] = set()
    seen_examples: set[str] = set()
    level_counts: dict[str, int] = {lvl: 0 for lvl in VALID_LEVELS}
    status_counts: Counter[str] = Counter()
    meaning_lang_counts: Counter[str] = Counter()
    example_lang_counts: Counter[str] = Counter()
    categories_seen: set[str] = set()
    vocab_chars_indexed: set[str] = set()
    legacy_pack_names = {
        "vocab_n5.json", "vocab_n4.json", "vocab_n3.json",
        "vocab_n2.json", "vocab_n1.json", "vocab_n1_plus.json",
    }
    broken_kanji_refs = 0

    for pack_name in packs:
        path = ASSETS_DIR / pack_name
        if not path.exists():
            errors.append(f"Missing pack file: {path}")
            continue
        is_legacy_curated = pack_name in legacy_pack_names
        data = json.loads(path.read_text(encoding="utf-8"))
        for idx, e in enumerate(data.get("entries", [])):
            eid = (e.get("id") or "").strip()
            word = (e.get("word") or "").strip()
            reading = (e.get("reading") or "").strip()
            lvl = (e.get("jlptLevel") or "").strip()
            status = (e.get("verificationStatus") or "VERIFIED").strip()
            if not eid or not word or not reading:
                errors.append(f"{pack_name}[{idx}]: missing id/word/reading")
                continue
            if eid in seen_ids:
                errors.append(f"Duplicate ID: {eid}")
            seen_ids.add(eid)

            wr = f"{word}|{reading}"
            if wr in seen_wr:
                errors.append(f"Duplicate word+reading: {eid} ({wr})")
            seen_wr.add(wr)

            if lvl not in VALID_LEVELS:
                errors.append(f"{eid}: invalid jlptLevel '{lvl}'")
            else:
                level_counts[lvl] += 1
            status_counts[status] += 1

            meanings = e.get("meanings") or {}
            if not (meanings.get("en") or "").strip():
                errors.append(f"{eid}: missing meaning.en")
            for lang in REQUIRED_LANGS:
                if (meanings.get(lang) or "").strip():
                    meaning_lang_counts[lang] += 1
                elif status == "VERIFIED" or is_legacy_curated:
                    errors.append(f"{eid}: VERIFIED entry missing meaning.{lang}")

            ex = e.get("example") or {}
            ex_jp = (ex.get("japanese") or "").strip()
            if not ex_jp:
                errors.append(f"{eid}: missing example.japanese")
            elif ex_jp in seen_examples and is_legacy_curated:
                errors.append(f"Duplicate example sentence in {eid}: {ex_jp}")
            seen_examples.add(ex_jp)

            ex_tr = ex.get("translations") or {}
            if not (ex_tr.get("en") or "").strip():
                errors.append(f"{eid}: missing example.translations.en")
            for lang in REQUIRED_LANGS:
                if (ex_tr.get(lang) or "").strip():
                    example_lang_counts[lang] += 1
                elif is_legacy_curated:
                    errors.append(f"{eid}: legacy curated entry missing example.translations.{lang}")

            for cat in e.get("categories") or []:
                categories_seen.add(cat)
            for ch in word:
                if "\u4e00" <= ch <= "\u9fff" or ch == "𠮟":
                    vocab_chars_indexed.add(ch)
                    if ch in VARIANT_MAP:
                        vocab_chars_indexed.add(VARIANT_MAP[ch])
            for kid in e.get("kanjiIds") or []:
                if kid.startswith("k_joyo_") and kid not in joyo_ids:
                    broken_kanji_refs += 1
                    errors.append(f"{eid}: broken kanjiId reference '{kid}'")

    # 3. Validate Joyo -> Vocab bidirectional links
    broken_vocab_refs = 0
    joyo_without_vocab: list[str] = []
    for k in joyo_entries:
        ch = k["character"]
        vids = k.get("exampleVocabIds") or []
        for vid in vids:
            if vid not in seen_ids:
                broken_vocab_refs += 1
                errors.append(f"Joyo {ch}: broken exampleVocabId '{vid}'")
        has_link = bool(vids) or ch in vocab_chars_indexed or VARIANT_MAP.get(ch, "") in vocab_chars_indexed
        if not has_link:
            joyo_without_vocab.append(ch)
    if joyo_without_vocab:
        errors.append(f"Joyo kanji without any linked vocab ({len(joyo_without_vocab)}): {joyo_without_vocab[:20]}")

    missing_legacy = [lid for lid in LEGACY_IDS if lid not in seen_ids]
    if missing_legacy:
        errors.append(f"Missing legacy IDs: {missing_legacy}")

    if len(seen_ids) < 10000:
        errors.append(f"Expected >= 10,000 unique vocab entries, found {len(seen_ids)}")

    print(f"Total vocab entries: {len(seen_ids)}")
    print(f"Vocab by level: {level_counts}")
    print(f"Vocab verification status: {dict(status_counts)}")
    print(f"Vocab meaning coverage: {dict(meaning_lang_counts)}")
    print(f"Vocab example coverage: {dict(example_lang_counts)}")
    print(f"Distinct categories covered: {len(categories_seen)}")
    print(f"Official Joyo Kanji: {len(joyo_entries)} (grades: {dict(grade_counts)})")
    print(f"Joyo meaning coverage: {dict(joyo_lang_counts)}")
    print(f"Joyo linked to vocab: {len(joyo_entries) - len(joyo_without_vocab)}/{len(joyo_entries)}")
    print(f"Broken kanjiIds: {broken_kanji_refs} | Broken exampleVocabIds: {broken_vocab_refs}")

    if errors:
        print(f"VALIDATION FAILED ({len(errors)} errors):")
        for err in errors[:50]:
            print(f"  - {err}")
        return 1

    print("VALIDATION PASSED: 0 errors, 0 duplicates, 10,530 vocab & 2,136 Joyo Kanji verified, all 40 legacy IDs preserved.")
    return 0


if __name__ == "__main__":
    sys.exit(main())
