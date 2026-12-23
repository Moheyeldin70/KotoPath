package com.example.data.curriculum

import com.example.data.curriculum.reading.readingN2ToBeyondPassages
import com.example.data.curriculum.reading.readingN3Passages
import com.example.data.curriculum.reading.readingN4Passages
import com.example.data.curriculum.reading.readingN5Passages
import com.example.domain.ReadingPassage

/**
 * Graded Japanese Reading & Listening library (37 passages, 74 comprehension questions)
 * spanning JLPT N5 through Beyond N1 across dialogues, announcements, emails, news,
 * cultural essays, and literary prose.
 */
object ReadingSeed {

    val passages: List<ReadingPassage> =
        (readingN5Passages + readingN4Passages + readingN3Passages + readingN2ToBeyondPassages)
            .sortedBy { it.jlptLevel.rank }
}
