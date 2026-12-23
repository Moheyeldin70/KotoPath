package com.example.domain

/**
 * Canonical part-of-speech classification layer over raw `VocabEntry.partOfSpeech` strings.
 * Provides consistent filtering (e.g., Noun / Verb / i-Adjective / na-Adjective / Adverb / etc.),
 * primary badges, localized 6-language labels, and breakdown auditing without mutating catalog IDs.
 */
enum class PartOfSpeechCategory(
    val label: MultiText
) {
    NOUN(MultiText("Noun", "اسم", "Nom", "Nomen", "Sustantivo", "名词")),
    VERB(MultiText("Verb", "فعل", "Verbe", "Verb", "Verbo", "动词")),
    SURU_VERB(MultiText("Suru Verb", "فعل する", "Verbe suru", "Suru-Verb", "Verbo suru", "する动词")),
    I_ADJ(MultiText("i-Adjective", "صفة い", "Adj. -i", "i-Adjektiv", "Adj. -i", "い形容词")),
    NA_ADJ(MultiText("na-Adjective", "صفة な", "Adj. -na", "na-Adjektiv", "Adj. -na", "な形容词")),
    ADVERB(MultiText("Adverb", "ظرف", "Adverbe", "Adverb", "Adverbio", "副词")),
    PRONOUN(MultiText("Pronoun", "ضمير", "Pronom", "Pronomen", "Pronombre", "代词")),
    COUNTER_NUMBER(MultiText("Counter / Num.", "عدّاد / رقم", "Classif. / Nb.", "Zählwort / Zahl", "Clasif. / Núm.", "量词 / 数词")),
    CONJUNCTION(MultiText("Conjunction", "أداة ربط", "Conjonction", "Konjunktion", "Conjunción", "连词")),
    DETERMINER(MultiText("Determiner", "محدد / إشارة", "Déterminant", "Determinativ", "Determinante", "连体词")),
    EXPRESSION(MultiText("Expression", "تعبير", "Expression", "Ausdruck", "Expresión", "表达")),
    IDIOM_PROVERB(MultiText("Idiom / Proverb", "مثل / حكمة", "Idiome / Prov.", "Redewendung", "Modismo / Refrán", "成语 / 谚语")),
    SUFFIX(MultiText("Suffix", "لاحقة", "Suffixe", "Suffix", "Sufijo", "后缀"))
}

object PartOfSpeechClassifier {

    /**
     * Single canonical primary category per entry (used for color coding and sum-to-total audits).
     */
    fun primaryCategory(raw: String): PartOfSpeechCategory {
        val s = raw.trim().lowercase()
        return when {
            "yojijukugo" in s || "four-character" in s || "proverb" in s || "idiom" in s -> PartOfSpeechCategory.IDIOM_PROVERB
            "suru" in s -> PartOfSpeechCategory.SURU_VERB
            "godan" in s || "ichidan" in s || "irregular" in s || s == "verb" || s.startsWith("verb ") -> PartOfSpeechCategory.VERB
            "i-adj" in s -> PartOfSpeechCategory.I_ADJ
            "na-adj" in s -> PartOfSpeechCategory.NA_ADJ
            "counter" in s || "number" in s -> PartOfSpeechCategory.COUNTER_NUMBER
            "pronoun" in s -> PartOfSpeechCategory.PRONOUN
            "conjunction" in s -> PartOfSpeechCategory.CONJUNCTION
            "determiner" in s -> PartOfSpeechCategory.DETERMINER
            "suffix" in s -> PartOfSpeechCategory.SUFFIX
            "interjection" in s || "expression" in s -> PartOfSpeechCategory.EXPRESSION
            s.startsWith("adverb") -> PartOfSpeechCategory.ADVERB
            "noun" in s -> PartOfSpeechCategory.NOUN
            "adverb" in s -> PartOfSpeechCategory.ADVERB
            else -> PartOfSpeechCategory.NOUN
        }
    }

    /**
     * All applicable filter categories for an entry.
     * For example, `"Noun / Suru verb"` matches `SURU_VERB`, `VERB`, and `NOUN`.
     */
    fun matchingCategories(raw: String): Set<PartOfSpeechCategory> {
        val s = raw.trim().lowercase()
        val result = linkedSetOf<PartOfSpeechCategory>()
        result.add(primaryCategory(raw))

        if ("noun" in s || "no-adj" in s) result.add(PartOfSpeechCategory.NOUN)
        if ("suru" in s || "godan" in s || "ichidan" in s || "irregular" in s || "verb" in s) {
            result.add(PartOfSpeechCategory.VERB)
        }
        if ("suru" in s) result.add(PartOfSpeechCategory.SURU_VERB)
        if ("i-adj" in s) result.add(PartOfSpeechCategory.I_ADJ)
        if ("na-adj" in s) result.add(PartOfSpeechCategory.NA_ADJ)
        if ("adverb" in s) result.add(PartOfSpeechCategory.ADVERB)
        if ("pronoun" in s) result.add(PartOfSpeechCategory.PRONOUN)
        if ("counter" in s || "number" in s) result.add(PartOfSpeechCategory.COUNTER_NUMBER)
        if ("conjunction" in s) result.add(PartOfSpeechCategory.CONJUNCTION)
        if ("determiner" in s) result.add(PartOfSpeechCategory.DETERMINER)
        if ("expression" in s || "interjection" in s) result.add(PartOfSpeechCategory.EXPRESSION)
        if ("yojijukugo" in s || "four-character" in s || "proverb" in s || "idiom" in s) {
            result.add(PartOfSpeechCategory.IDIOM_PROVERB)
        }
        if ("suffix" in s) result.add(PartOfSpeechCategory.SUFFIX)

        return result
    }

    fun matchesFilter(raw: String, filter: PartOfSpeechCategory?): Boolean =
        filter == null || filter in matchingCategories(raw)

    /**
     * Exact primary-category counts across a vocabulary list (sums to entries.size).
     */
    fun countByPrimaryCategory(entries: List<VocabEntry>): Map<PartOfSpeechCategory, Int> {
        val counts = LinkedHashMap<PartOfSpeechCategory, Int>()
        PartOfSpeechCategory.entries.forEach { cat -> counts[cat] = 0 }
        entries.forEach { e ->
            val cat = primaryCategory(e.partOfSpeech)
            counts[cat] = (counts[cat] ?: 0) + 1
        }
        return counts
    }

    /**
     * Exact matching-category counts (inclusive: e.g., Verb includes Suru/Godan/Ichidan).
     */
    fun countByMatchingCategory(entries: List<VocabEntry>): Map<PartOfSpeechCategory, Int> {
        val counts = LinkedHashMap<PartOfSpeechCategory, Int>()
        PartOfSpeechCategory.entries.forEach { cat -> counts[cat] = 0 }
        entries.forEach { e ->
            matchingCategories(e.partOfSpeech).forEach { cat ->
                counts[cat] = (counts[cat] ?: 0) + 1
            }
        }
        return counts
    }

    /**
     * Localized human-readable label preserving verb group / nuance qualifiers (Godan, Ichidan, etc.).
     */
    fun displayLabel(raw: String, lang: AppLanguage): String {
        val s = raw.trim().lowercase()
        val parts = raw.split("/").map { it.trim() }.filter { it.isNotEmpty() }
        if (parts.size > 1 && lang == AppLanguage.AR) {
            return parts.joinToString(" / ") { formatSinglePartArabic(it) }
        }
        if (lang == AppLanguage.AR) {
            return formatSinglePartArabic(raw)
        }
        if (lang == AppLanguage.EN) {
            return parts.joinToString(" / ") { part ->
                part.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
            }
        }
        val primary = primaryCategory(raw).label.get(lang)
        val suffix = when {
            "godan" in s -> " (Godan)"
            "ichidan" in s -> " (Ichidan)"
            "irregular" in s -> " (Irr.)"
            "suru" in s && "noun" in s -> " (〜する)"
            else -> ""
        }
        return primary + suffix
    }

    private fun formatSinglePartArabic(part: String): String {
        val p = part.trim().lowercase()
        return when {
            p == "noun" -> "اسم"
            p == "noun (poetic)" -> "اسم (شعري)"
            p == "noun (aesthetic)" -> "اسم (جمالي)"
            p == "verb" -> "فعل"
            p == "godan verb" -> "فعل غودان"
            p == "godan verb (honorific)" -> "فعل غودان (تبجيل)"
            p == "ichidan verb" -> "فعل إيتشيدان"
            p == "ichidan verb (transitive)" -> "فعل إيتشيدان (متعدٍ)"
            p == "irregular verb" -> "فعل شاذ"
            p == "suru verb" || p == "suru-verb" -> "فعل する"
            p == "i-adjective" || p == "i-adj" -> "صفة い"
            p == "na-adjective" || p == "na-adj" -> "صفة な"
            p == "no-adjective" -> "صفة の"
            p == "adverb" -> "ظرف"
            p == "pronoun" -> "ضمير"
            p == "counter" -> "عدّاد"
            p == "number" -> "رقم"
            p == "conjunction" -> "أداة ربط"
            p == "determiner" -> "محدد / إشارة"
            p == "interjection" -> "تعجب / نداء"
            p == "expression" -> "تعبير"
            p == "proverb" -> "مثل"
            p == "idiom" -> "تعبير اصطلاحي"
            p == "yojijukugo" || p == "four-character idiom" -> "تعبير رباعي"
            p == "suffix" -> "لاحقة"
            else -> primaryCategory(part).label.ar
        }
    }

    /**
     * Checks whether a search query matches the entry's part-of-speech label in any of the 6 languages
     * or raw English string (e.g., searching "فعل", "اسم", "صفة", "verb", "adjective").
     */
    fun matchesSearch(raw: String, queryLower: String): Boolean {
        if (queryLower.isEmpty()) return false
        if (raw.lowercase().contains(queryLower)) return true
        return matchingCategories(raw).any { cat ->
            AppLanguage.entries.any { lang -> cat.label.get(lang).lowercase().contains(queryLower) }
        }
    }
}
