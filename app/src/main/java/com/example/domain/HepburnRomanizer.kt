package com.example.domain

/**
 * Pure Kotlin Furigana tokenizer and Revised Hepburn romanizer.
 * Handles mixed kanji/hiragana/katakana, okurigana, digraphs, sokuon (っ/ッ),
 * syllabic nasal (ん/ン), and macron long vowels (ā ī ū ē ō).
 */
data class RubyToken(
    val base: String,
    val ruby: String? = null
)

object HepburnRomanizer {

    private val bracketRegex = Regex("\\[([^\\]]+)\\]")

    private fun isKanjiOrIter(ch: Char): Boolean =
        ch in '\u4E00'..'\u9FFF' ||
            ch in '\u3400'..'\u4DBF' ||
            ch == '々' || ch == 'ヶ' || ch == '〆' || ch == '〻'

    private fun isBoundary(ch: Char): Boolean =
        ch.isWhitespace() || ch in "、。！？—・「」『』（）(),.!?"

    fun parseRubyTokens(input: String): List<RubyToken> {
        val result = mutableListOf<RubyToken>()
        var cursor = 0
        for (match in bracketRegex.findAll(input)) {
            val ruby = match.groupValues[1]
            var baseEnd = match.range.first
            while (baseEnd > cursor && input[baseEnd - 1] == ' ') {
                baseEnd--
            }
            var baseStart = baseEnd
            while (baseStart > cursor && isKanjiOrIter(input[baseStart - 1])) {
                baseStart--
            }
            // Fallback for rare explicit kana/katakana annotations with no preceding kanji
            if (baseStart == baseEnd) {
                while (baseStart > cursor && !isBoundary(input[baseStart - 1])) {
                    baseStart--
                }
            }
            if (baseStart > cursor) {
                val plain = input.substring(cursor, baseStart)
                if (plain.isNotEmpty()) result.add(RubyToken(plain, null))
            }
            val base = input.substring(baseStart, baseEnd)
            if (base.isNotEmpty()) {
                result.add(RubyToken(base, ruby))
            }
            cursor = match.range.last + 1
        }
        if (cursor < input.length) {
            val tail = input.substring(cursor)
            if (tail.isNotEmpty()) result.add(RubyToken(tail, null))
        }
        return result
    }

    /** Strips ruby brackets leaving plain Japanese text (e.g. "毎朝[まいあさ]食[た]べる" -> "毎朝食べる"). */
    fun stripAnnotations(annotatedText: String): String =
        parseRubyTokens(annotatedText).joinToString("") { it.base }

    /** Replaces annotated kanji chunks with their kana reading (e.g. "毎朝[まいあさ]食[た]べる" -> "まいあさたべる"). */
    fun toPureKana(annotatedText: String): String =
        parseRubyTokens(annotatedText).joinToString("") { it.ruby ?: it.base }

    /**
     * Converts a mixed annotated furigana sentence to Revised Hepburn romaji.
     */
    fun fromAnnotated(annotatedText: String): String =
        romanizeKana(toPureKana(annotatedText))

    private val digraphs = mapOf(
        "きゃ" to "kya", "きゅ" to "kyu", "きょ" to "kyo",
        "しゃ" to "sha", "しゅ" to "shu", "しょ" to "sho",
        "ちゃ" to "cha", "ちゅ" to "chu", "ちょ" to "cho",
        "にゃ" to "nya", "にゅ" to "nyu", "にょ" to "nyo",
        "ひゃ" to "hya", "ひゅ" to "hyu", "ひょ" to "hyo",
        "みゃ" to "mya", "みゅ" to "myu", "みょ" to "myo",
        "りゃ" to "rya", "りゅ" to "ryu", "りょ" to "ryo",
        "ぎゃ" to "gya", "ぎゅ" to "gyu", "ぎょ" to "gyo",
        "じゃ" to "ja", "じゅ" to "ju", "じょ" to "jo",
        "ぢゃ" to "ja", "ぢゅ" to "ju", "ぢょ" to "jo",
        "びゃ" to "bya", "びゅ" to "byu", "びょ" to "byo",
        "ぴゃ" to "pya", "ぴゅ" to "pyu", "ぴょ" to "pyo",
        "ふぁ" to "fa", "ふぃ" to "fi", "ふぇ" to "fe", "ふぉ" to "fo",
        "てぃ" to "ti", "でぃ" to "di", "とぅ" to "tu", "どぅ" to "du",
        "うぃ" to "wi", "うぇ" to "we", "うぉ" to "wo",
        "しぇ" to "she", "じぇ" to "je", "ちぇ" to "che"
    )

    private val monographs = mapOf(
        'あ' to "a", 'い' to "i", 'う' to "u", 'え' to "e", 'お' to "o",
        'か' to "ka", 'き' to "ki", 'く' to "ku", 'け' to "ke", 'こ' to "ko",
        'さ' to "sa", 'し' to "shi", 'す' to "su", 'せ' to "se", 'そ' to "so",
        'た' to "ta", 'ち' to "chi", 'つ' to "tsu", 'て' to "te", 'と' to "to",
        'な' to "na", 'に' to "ni", 'ぬ' to "nu", 'ね' to "ne", 'の' to "no",
        'は' to "ha", 'ひ' to "hi", 'ふ' to "fu", 'へ' to "he", 'ほ' to "ho",
        'ま' to "ma", 'み' to "mi", 'む' to "mu", 'め' to "me", 'も' to "mo",
        'や' to "ya", 'ゆ' to "yu", 'よ' to "yo",
        'ら' to "ra", 'り' to "ri", 'る' to "ru", 'れ' to "re", 'ろ' to "ro",
        'わ' to "wa", 'ゐ' to "i", 'ゑ' to "e", 'を' to "o",
        'が' to "ga", 'ぎ' to "gi", 'ぐ' to "gu", 'げ' to "ge", 'ご' to "go",
        'ざ' to "za", 'じ' to "ji", 'ず' to "zu", 'ぜ' to "ze", 'ぞ' to "zo",
        'だ' to "da", 'ぢ' to "ji", 'づ' to "zu", 'で' to "de", 'ど' to "do",
        'ば' to "ba", 'び' to "bi", 'ぶ' to "bu", 'べ' to "be", 'ぼ' to "bo",
        'ぱ' to "pa", 'ぴ' to "pi", 'ぷ' to "pu", 'ぺ' to "pe", 'ぽ' to "po",
        'ぁ' to "a", 'ぃ' to "i", 'ぅ' to "u", 'ぇ' to "e", 'ぉ' to "o",
        'ゃ' to "ya", 'ゅ' to "yu", 'ょ' to "yo", 'ゔ' to "vu"
    )

    private fun katakanaToHiragana(text: String): String = buildString(text.length) {
        for (ch in text) {
            if (ch in '\u30A1'..'\u30F6') {
                append((ch.code - 0x60).toChar())
            } else {
                append(ch)
            }
        }
    }

    fun romanizeKana(input: String): String {
        val hira = katakanaToHiragana(input)
        val out = StringBuilder()
        var i = 0
        var doubleNext = false

        fun appendMora(mora: String) {
            var m = mora
            if (doubleNext && m.isNotEmpty()) {
                val first = m[0]
                m = if (m.startsWith("ch")) "t$m" else "$first$m"
                doubleNext = false
            }
            // Handle long vowels with macrons
            if (out.isNotEmpty()) {
                val prev = out.last()
                when {
                    prev == 'o' && (m == "u" || m == "o") -> {
                        out.setCharAt(out.lastIndex, 'ō'); return
                    }
                    prev == 'u' && m == "u" -> {
                        out.setCharAt(out.lastIndex, 'ū'); return
                    }
                    prev == 'a' && m == "a" -> {
                        out.setCharAt(out.lastIndex, 'ā'); return
                    }
                    prev == 'e' && m == "e" -> {
                        out.setCharAt(out.lastIndex, 'ē'); return
                    }
                }
            }
            out.append(m)
        }

        while (i < hira.length) {
            val ch = hira[i]
            when {
                ch == 'っ' -> {
                    doubleNext = true
                    i++
                }
                ch == 'ー' -> {
                    if (out.isNotEmpty()) {
                        when (out.last()) {
                            'a' -> out.setCharAt(out.lastIndex, 'ā')
                            'i' -> out.setCharAt(out.lastIndex, 'ī')
                            'u' -> out.setCharAt(out.lastIndex, 'ū')
                            'e' -> out.setCharAt(out.lastIndex, 'ē')
                            'o' -> out.setCharAt(out.lastIndex, 'ō')
                            else -> out.append('-')
                        }
                    }
                    i++
                }
                ch == 'ん' -> {
                    val next = hira.getOrNull(i + 1)
                    val nextRom = next?.let { monographs[it] } ?: ""
                    if (next != null && nextRom.isNotEmpty() &&
                        (nextRom[0] in "aiueoy")
                    ) {
                        out.append("n'")
                    } else {
                        out.append('n')
                    }
                    i++
                }
                ch == '、' -> { out.append(", "); i++ }
                ch == '。' -> { out.append(". "); i++ }
                ch == '！' -> { out.append("! "); i++ }
                ch == '？' -> { out.append("? "); i++ }
                ch == '「' || ch == '」' -> { out.append('"'); i++ }
                ch == '・' -> { out.append(' '); i++ }
                i + 1 < hira.length && digraphs.containsKey(hira.substring(i, i + 2)) -> {
                    appendMora(digraphs.getValue(hira.substring(i, i + 2)))
                    i += 2
                }
                monographs.containsKey(ch) -> {
                    appendMora(monographs.getValue(ch))
                    i++
                }
                else -> {
                    doubleNext = false
                    out.append(ch)
                    i++
                }
            }
        }
        return out.toString()
            .replace(Regex("\\s+"), " ")
            .replace(" ,", ",")
            .replace(" .", ".")
            .trim()
    }
}
