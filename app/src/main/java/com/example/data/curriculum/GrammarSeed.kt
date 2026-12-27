package com.example.data.curriculum

import com.example.data.curriculum.grammar.GrammarBeyondN1
import com.example.data.curriculum.grammar.GrammarBeyondN1Extra
import com.example.data.curriculum.grammar.GrammarN1
import com.example.data.curriculum.grammar.GrammarN1Extra
import com.example.data.curriculum.grammar.GrammarN2
import com.example.data.curriculum.grammar.GrammarN2Extra
import com.example.data.curriculum.grammar.GrammarN3
import com.example.data.curriculum.grammar.GrammarN3Extra
import com.example.data.curriculum.grammar.GrammarN4
import com.example.data.curriculum.grammar.GrammarN4Extra
import com.example.data.curriculum.grammar.GrammarN5
import com.example.data.curriculum.grammar.GrammarN5Extra
import com.example.domain.GrammarLesson

/**
 * Complete prerequisite-ordered Japanese grammar curriculum spanning JLPT N5 through N1
 * and Beyond N1 (literary, classical-influenced, academic & native-level patterns).
 *
 * Accuracy disclaimer: The JLPT does not publish an exhaustive official grammar syllabus.
 * Individual lessons clearly mark [com.example.domain.GrammarClassification.JLPT_ESTABLISHED]
 * versus [com.example.domain.GrammarClassification.PEDAGOGICAL].
 */
object GrammarSeed {

    const val CURRICULUM_DISCLAIMER_EN: String =
        "Note: The JLPT does not publish an exhaustive official grammar syllabus. " +
            "Patterns labeled 'JLPT Standard' reflect widely established reference classifications, " +
            "while 'Pedagogical' items cover foundational sequencing or Beyond-N1 literary/academic concepts."

    const val CURRICULUM_DISCLAIMER_AR: String =
        "ملاحظة: لا ينشر اختبار JLPT قائمة رسمية شاملة ونهائية للقواعد. " +
            "تميّز الدروس بين «معيار JLPT» الشائع أكاديمياً و«التصنيف التعليمي» للأسس التمهيدية أو التراكيب الأدبية فوق N1."

    val lessons: List<GrammarLesson> = (
        GrammarN5.lessons +
            GrammarN5Extra.lessons +
            GrammarN4.lessons +
            GrammarN4Extra.lessons +
            GrammarN3.lessons +
            GrammarN3Extra.lessons +
            GrammarN2.lessons +
            GrammarN2Extra.lessons +
            GrammarN1.lessons +
            GrammarN1Extra.lessons +
            GrammarBeyondN1.lessons +
            GrammarBeyondN1Extra.lessons
        ).sortedWith(compareBy({ it.jlptLevel.rank }, { it.orderIndex }))

    val byId: Map<String, GrammarLesson> = lessons.associateBy { it.id }
}
