package com.example.domain

/**
 * Bidirectional Vocabulary <-> Kanji knowledge graph indexed in O(1).
 * Handles official Jōyō 2010 traditional/common glyph variants (e.g. 塡↔填, 頰↔頬)
 * so every vocabulary word and every Jōyō Kanji links accurately across KotoPath.
 */
class VocabKanjiGraph(
    val vocab: List<VocabEntry>,
    val kanji: List<KanjiEntry>
) {
    private val kanjiById: Map<String, KanjiEntry> = kanji.associateBy { it.id }
    private val kanjiByChar: Map<Char, KanjiEntry> = kanji
        .filter { it.character.length == 1 }
        .associateBy { it.character[0] }
    private val vocabById: Map<String, VocabEntry> = vocab.associateBy { it.id }

    private val vocabIdsByKanjiChar: Map<Char, List<String>> = buildMap<Char, MutableList<String>> {
        vocab.forEach { entry ->
            val charsSeen = mutableSetOf<Char>()
            entry.word.forEach { raw ->
                val ch = normalizeVariant(raw)
                if (ch in '\u4E00'..'\u9FFF') {
                    charsSeen.add(ch)
                    charsSeen.add(raw)
                }
            }
            entry.kanjiIds.forEach { kid ->
                kanjiById[kid]?.character?.firstOrNull()?.let { charsSeen.add(it) }
            }
            charsSeen.forEach { ch ->
                getOrPut(ch) { mutableListOf() }.add(entry.id)
            }
        }
    }

    data class GraphStats(
        val totalVocab: Int,
        val totalKanji: Int,
        val joyoCount: Int,
        val hyogaiCount: Int,
        val joyoWithVocabCount: Int,
        val brokenKanjiRefs: Int,
        val brokenVocabRefsInKanji: Int,
        val vocabWithKanjiLinks: Int
    )

    fun kanjiForVocab(entry: VocabEntry): List<KanjiEntry> {
        val result = LinkedHashMap<String, KanjiEntry>()
        entry.kanjiIds.forEach { id ->
            kanjiById[id]?.let { result[it.id] = it }
        }
        entry.word.forEach { raw ->
            val direct = kanjiByChar[raw] ?: kanjiByChar[normalizeVariant(raw)]
            if (direct != null) result[direct.id] = direct
        }
        return result.values.toList()
    }

    fun kanjiForText(text: String): List<KanjiEntry> {
        val result = LinkedHashMap<String, KanjiEntry>()
        text.forEach { raw ->
            val k = kanjiByChar[raw] ?: kanjiByChar[normalizeVariant(raw)]
            if (k != null) result[k.id] = k
        }
        return result.values.toList()
    }

    fun vocabForKanji(entry: KanjiEntry, limit: Int = 25): List<VocabEntry> {
        val ch = entry.character.firstOrNull() ?: return emptyList()
        val ids = LinkedHashSet<String>()
        ids.addAll(entry.exampleVocabIds)
        vocabIdsByKanjiChar[ch]?.let { ids.addAll(it) }
        vocabIdsByKanjiChar[normalizeVariant(ch)]?.let { ids.addAll(it) }
        return ids.mapNotNull { vocabById[it] }
            .sortedWith(compareBy({ it.jlptLevel.rank }, { it.word.length }, { it.id }))
            .take(limit)
    }

    fun relatedKanjiFor(entry: KanjiEntry, limit: Int = 8): List<KanjiEntry> {
        return entry.relatedKanji
            .mapNotNull { raw -> kanjiByChar[raw.firstOrNull() ?: return@mapNotNull null] }
            .filter { it.id != entry.id }
            .take(limit)
    }

    fun findKanjiByChar(ch: Char): KanjiEntry? = kanjiByChar[ch] ?: kanjiByChar[normalizeVariant(ch)]

    fun computeStats(): GraphStats {
        var brokenKanjiRefs = 0
        var vocabWithLinks = 0
        vocab.forEach { v ->
            val links = kanjiForVocab(v)
            if (links.isNotEmpty()) vocabWithLinks++
            v.kanjiIds.forEach { kid ->
                if (kid !in kanjiById) brokenKanjiRefs++
            }
        }
        var brokenVocabRefs = 0
        val joyo = kanji.filter { it.isJoyo }
        var joyoWithVocab = 0
        kanji.forEach { k ->
            k.exampleVocabIds.forEach { vid ->
                if (vid !in vocabById) brokenVocabRefs++
            }
            if (k.isJoyo && vocabForKanji(k, limit = 1).isNotEmpty()) joyoWithVocab++
        }
        return GraphStats(
            totalVocab = vocab.size,
            totalKanji = kanji.size,
            joyoCount = joyo.size,
            hyogaiCount = kanji.size - joyo.size,
            joyoWithVocabCount = joyoWithVocab,
            brokenKanjiRefs = brokenKanjiRefs,
            brokenVocabRefsInKanji = brokenVocabRefs,
            vocabWithKanjiLinks = vocabWithLinks
        )
    }

    companion object {
        private val VARIANT_MAP = mapOf(
            '塡' to '填',
            '填' to '塡',
            '頰' to '頬',
            '頬' to '頰',
            '剝' to '剥',
            '剥' to '剝'
        )

        fun normalizeVariant(ch: Char): Char = VARIANT_MAP[ch] ?: ch

        fun normalizeText(text: String): String =
            text.replace("\uD842\uDF9F", "叱")
    }
}
