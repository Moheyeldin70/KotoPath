package com.example.data.curriculum.grammar

import com.example.domain.ConjugationRow
import com.example.domain.ExampleSentence
import com.example.domain.GrammarClassification
import com.example.domain.GrammarExercise
import com.example.domain.GrammarLesson
import com.example.domain.HepburnRomanizer
import com.example.domain.JlptLevel
import com.example.domain.MultiText

internal fun mt(
    en: String,
    ar: String,
    fr: String,
    de: String,
    es: String,
    zh: String
): MultiText = MultiText(en = en, ar = ar, fr = fr, de = de, es = es, zh = zh)

internal fun ex(
    japanese: String,
    furigana: String,
    translations: MultiText,
    romaji: String? = null
): ExampleSentence = ExampleSentence(
    japanese = japanese,
    furigana = furigana,
    romaji = romaji ?: HepburnRomanizer.fromAnnotated(furigana),
    translations = translations
)

internal fun conj(form: String, polite: String, casual: String): ConjugationRow =
    ConjugationRow(form = form, polite = polite, casual = casual)

internal fun exercise(
    prompt: String,
    options: List<String>,
    correctIndex: Int,
    explanation: MultiText
): GrammarExercise = GrammarExercise(
    prompt = prompt,
    options = options,
    correctIndex = correctIndex,
    explanation = explanation
)

internal fun lesson(
    id: String,
    orderIndex: Int,
    level: JlptLevel,
    name: String,
    structure: String,
    formation: String,
    topic: String,
    meaning: MultiText,
    explanation: MultiText,
    politeForm: String,
    casualForm: String,
    positiveForm: String,
    negativeForm: String,
    conjugations: List<ConjugationRow>,
    examples: List<ExampleSentence>,
    usageSituations: MultiText,
    commonMistakes: String,
    exceptions: String,
    similarPatterns: List<String>,
    detailedComparison: String,
    memoryTip: String,
    timelineNote: String? = null,
    exercise: GrammarExercise,
    prerequisites: List<String> = emptyList(),
    relatedIds: List<String> = emptyList(),
    classification: GrammarClassification = GrammarClassification.JLPT_ESTABLISHED
): GrammarLesson = GrammarLesson(
    id = id,
    name = name,
    structure = structure,
    formation = formation,
    jlptLevel = level,
    topic = topic,
    meaning = meaning,
    explanation = explanation,
    politeForm = politeForm,
    casualForm = casualForm,
    positiveForm = positiveForm,
    negativeForm = negativeForm,
    conjugations = conjugations,
    examples = examples,
    usageSituations = usageSituations,
    commonMistakes = commonMistakes,
    exceptions = exceptions,
    similarPatterns = similarPatterns,
    memoryTip = memoryTip,
    timelineNote = timelineNote,
    exercise = exercise,
    orderIndex = orderIndex,
    prerequisites = prerequisites,
    relatedIds = relatedIds,
    classification = classification,
    detailedComparison = detailedComparison
)
