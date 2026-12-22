#!/usr/bin/env python3
"""Validate KotoPath JSON vocabulary packs for schema integrity and zero duplicates."""
import json
import sys
from pathlib import Path

ASSETS_DIR = Path("app/src/main/assets/vocab")
MANIFEST_PATH = ASSETS_DIR / "manifest.json"
REQUIRED_LANGS = ("en", "ar", "fr", "de", "es", "zh")
VALID_LEVELS = {"N5", "N4", "N3", "N2", "N1", "BEYOND_N1"}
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

    manifest = json.loads(MANIFEST_PATH.read_text(encoding="utf-8"))
    packs = manifest.get("packs", [])
    if not packs:
        print("ERROR: manifest.json defines no packs")
        return 1

    seen_ids: set[str] = set()
    seen_wr: set[str] = set()
    seen_examples: set[str] = set()
    level_counts: dict[str, int] = {lvl: 0 for lvl in VALID_LEVELS}
    categories_seen: set[str] = set()
    errors: list[str] = []

    for pack_name in packs:
        path = ASSETS_DIR / pack_name
        if not path.exists():
            errors.append(f"Missing pack file: {path}")
            continue
        data = json.loads(path.read_text(encoding="utf-8"))
        for idx, e in enumerate(data.get("entries", [])):
            eid = (e.get("id") or "").strip()
            word = (e.get("word") or "").strip()
            reading = (e.get("reading") or "").strip()
            lvl = (e.get("jlptLevel") or "").strip()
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

            meanings = e.get("meanings") or {}
            for lang in REQUIRED_LANGS:
                if not (meanings.get(lang) or "").strip():
                    errors.append(f"{eid}: missing meaning.{lang}")

            ex = e.get("example") or {}
            ex_jp = (ex.get("japanese") or "").strip()
            if not ex_jp:
                errors.append(f"{eid}: missing example.japanese")
            elif ex_jp in seen_examples:
                errors.append(f"Duplicate example sentence in {eid}: {ex_jp}")
            seen_examples.add(ex_jp)

            ex_tr = ex.get("translations") or {}
            for lang in REQUIRED_LANGS:
                if not (ex_tr.get(lang) or "").strip():
                    errors.append(f"{eid}: missing example.translations.{lang}")

            for cat in e.get("categories") or []:
                categories_seen.add(cat)

    missing_legacy = [lid for lid in LEGACY_IDS if lid not in seen_ids]
    if missing_legacy:
        errors.append(f"Missing legacy IDs: {missing_legacy}")

    print(f"Total entries: {len(seen_ids)}")
    print(f"Counts by level: {level_counts}")
    print(f"Distinct categories covered: {len(categories_seen)}")

    if errors:
        print("VALIDATION FAILED:")
        for err in errors:
            print(f"  - {err}")
        return 1

    print("VALIDATION PASSED: 0 errors, 0 duplicates, all 40 legacy IDs preserved.")
    return 0


if __name__ == "__main__":
    sys.exit(main())
