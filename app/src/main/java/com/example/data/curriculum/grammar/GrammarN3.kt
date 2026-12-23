package com.example.data.curriculum.grammar

import com.example.domain.GrammarLesson
import com.example.domain.JlptLevel

/**
 * 18 prerequisite-ordered JLPT N3 intermediate grammar lessons.
 */
object GrammarN3 {
    val lessons: List<GrammarLesson> = listOf(
        lesson(
            id = "g_n3_001", orderIndex = 1, level = JlptLevel.N3,
            name = "〜わけではない (Not Necessarily)", structure = "Plain clause + わけではない",
            formation = "V/い-adj(plain) + わけではない | な-adj(な) / N(の) + わけではない", topic = "Nuance",
            meaning = mt("it does not mean that; not necessarily", "لا يعني ذلك بالضرورة؛ ليس دائماً", "cela ne veut pas dire que", "das heißt nicht, dass", "no quiere decir que", "并不是……；未必……"),
            explanation = mt(
                "Softly denies an assumption or overgeneralization without rejecting everything completely (e.g., 嫌いなわけではない = It's not that I hate it).",
                "ينفي افتراضاً أو تعميماً بشكل لطيف دون رفض كامل.",
                "Nie partiellement une supposition sans tout rejeter.",
                "Widerspricht einer Annahme differenziert.",
                "Niega parcialmente una suposición.",
                "委婉否定某种推测或绝对判断，表示部分否定。"
            ),
            politeForm = "日本人が全員すしが好きなわけではありません。", casualForm = "嫌いなわけじゃない。",
            positiveForm = "〜わけではない", negativeForm = "〜ないわけではない",
            conjugations = listOf(
                conj("Verb", "行かないわけではありません", "行かないわけじゃない"),
                conj("Na-adj / Noun", "簡単なわけではない", "プロなわけではない")
            ),
            examples = listOf(
                ex("甘いものが嫌いなわけではないが、今は食べたくない。", "甘[あま]いものが嫌[きら]いなわけではないが、今[いま]は食[た]べたくない。",
                    mt("It's not that I dislike sweets; I just don't want any right now.", "ليس أنني أكره الحلويات، لكنني لا أريدها الآن.", "Ce n'est pas que je n'aime pas le sucré.", "Ich mag Süßes nicht ungern, will nur gerade nichts.", "No es que odie los dulces, ahora no quiero.", "倒不是讨厌甜食，只是现在不想吃。"),
                    "Amai mono ga kirai na wake de wa nai ga, ima wa tabetakunai.")
            ),
            usageSituations = mt("Correcting misunderstandings politely, nuanced opinions.", "تصحيح سوء الفهم بلطف والتعبير عن آراء دقيقة.", "Nuancer une opinion.", "Missverständnisse klären.", "Matizar opiniones.", "委婉澄清误会、部分否定。"),
            commonMistakes = "Confusing 〜わけではない (not necessarily) with 〜わけにはいかない (cannot due to duty).",
            exceptions = "With な-adjectives, use な (嫌いなわけではない); with nouns, use の or という (学生というわけではない).",
            similarPatterns = listOf("〜わけにはいかない", "〜というわけではない"),
            detailedComparison = "わけ = logical conclusion/reason. わけではない denies the sweeping conclusion.",
            memoryTip = "'Not (ではない) to the extent of that conclusion (わけ)!'.",
            exercise = exercise("「高いからといって、必ずいい（＿＿＿）。」",
                listOf("わけではない", "わけにはいかない", "はずだ", "に違いない"), 0,
                mt("Partial denial: just because it's expensive doesn't mean it's good.", "نفي جزئي: غلاء السعر لا يعني الجودة حتماً.", "Négation partielle → わけではない.", "Teilweise Verneinung → わけではない.", "Negación parcial → わけではない.", "并非贵就一定好，用わけではない。")),
            prerequisites = listOf("g_n5_003", "g_n5_014"),
            relatedIds = listOf("g_n3_002", "g_n2_012")
        ),
        lesson(
            id = "g_n3_002", orderIndex = 2, level = JlptLevel.N3,
            name = "〜わけにはいかない (Cannot Due to Duty)", structure = "V(dict. / ない) + わけにはいかない",
            formation = "V(辞書形 / ない) + わけにはいかない", topic = "Modality",
            meaning = mt("cannot (due to social/moral obligation or circumstances)", "لا يمكن (بدافع المسؤولية أو الظروف)", "ne pas pouvoir (raison morale/sociale)", "nicht können (aus Pflicht/Umstand)", "no poder (por obligación)", "不能（出于情理或责任）"),
            explanation = mt(
                "Used when something is physically possible, yet common sense, duty, or social norms prevent you from doing it. With ない + わけにはいかない, it means 'cannot afford NOT to'.",
                "تُستخدم حين يكون الفعل ممكناً جسدياً لكن المسؤولية أو العرف تمنعه. ومع النفي تعني 'لا مفر من فعله'.",
                "Impossible moralement ou socialement, même si faisable.",
                "Aus Vernunft oder Pflicht nicht möglich.",
                "Imposible por deber o circunstancias.",
                "虽然客观上能做，但情理/责任上不能做。"
            ),
            politeForm = "休むわけにはいきません", casualForm = "休むわけにはいかない",
            positiveForm = "〜わけにはいかない", negativeForm = "〜ないわけにはいかない",
            conjugations = listOf(
                conj("Cannot do", "行くわけにはいかない", "行けないわけではない"),
                conj("Must do", "行かないわけにはいかない", "行かざるを得ない")
            ),
            examples = listOf(
                ex("大切なプレゼンがあるので、今日は遅刻するわけにはいかない。", "大切[たいせつ]なプレゼンがあるので、今日[きょう]は遅刻[ちこく]するわけにはいかない。",
                    mt("I have an important presentation, so I can't afford to be late today.", "لدي عرض مهم اليوم لذا لا يمكنني التأخر.", "J'ai une présentation importante, impossible d'être en retard.", "Ich habe eine wichtige Präsentation und kann nicht zu spät kommen.", "Tengo una presentación clave, no puedo llegar tarde.", "今天有重要演示，绝不能迟到。"),
                    "Taisetsu na purezen ga aru no de, kyō wa chikoku suru wake ni wa ikanai.")
            ),
            usageSituations = mt("Obligations, professional responsibility, strong commitments.", "الالتزامات المهنية والاجتماعية.", "Obligations professionnelles.", "Berufliche Pflichten.", "Responsabilidades.", "职场责任、社会约束。"),
            commonMistakes = "Confusing with 〜わけではない (does not necessarily mean).",
            exceptions = "Can soften with 〜も (行くわけにもいかない).",
            similarPatterns = listOf("〜ざるを得ない", "〜わけではない"),
            detailedComparison = "〜わけにはいかない = constrained by duty/conscience. 〜ことができない = physically/technically impossible.",
            memoryTip = "'It cannot go (いかない) in the direction of that reason (わけ).'",
            exercise = exercise("「お世話になった先生の頼みだから、（＿＿＿）。」",
                listOf("断るわけにはいかない", "断るわけではない", "断ってもかまわない", "断るはずがない"), 0,
                mt("Social gratitude prevents refusing the teacher's request.", "الامتنان يمنعك من رفض طلب الأستاذ.", "La reconnaissance empêche de refuser.", "Aus Dankbarkeit kann man nicht ablehnen.", "Por gratitud no se puede rechazar.", "出于情理不能拒绝恩师的请求。")),
            prerequisites = listOf("g_n3_001"),
            relatedIds = listOf("g_n3_016", "g_n2_011")
        ),
        lesson(
            id = "g_n3_003", orderIndex = 3, level = JlptLevel.N3,
            name = "〜はずだ (Expected / Supposed To)", structure = "Plain clause + はずだ / はずがない",
            formation = "V/い-adj + はずだ | な-adj(な) / N(の) + はずだ", topic = "Expectation",
            meaning = mt("is supposed to; should logically be", "من المفترض أن؛ لا بد أن", "être censé; devrait logiquement", "müsste eigentlich", "se supone que", "应该；按理说"),
            explanation = mt(
                "Expresses logical expectation based on prior evidence, schedules, or calculations. 〜はずがない means 'there's no way that...'.",
                "يعبّر عن توقع منطقي مبني على دليل أو جدول زمني. و〜はずがない تعني (يستحيل أن).",
                "Attente logique fondée sur des indices ou un horaire.",
                "Logische Erwartung aufgrund von Fakten.",
                "Expectativa lógica basada en hechos.",
                "基于依据或日程的合乎逻辑的推测。はずがない表示不可能。"
            ),
            politeForm = "もう着いているはずです。", casualForm = "もう着いているはずだ。",
            positiveForm = "〜はずだ", negativeForm = "〜はずがない",
            conjugations = listOf(
                conj("Expected", "届くはずです", "届くはず"),
                conj("Impossible", "忘れるはずがない", "そんなはずない")
            ),
            examples = listOf(
                ex("彼は日本に十年住んでいるから、漢字が読めるはずだ。", "彼[かれ]は日本[にほん]に十年[じゅうねん]住[す]んでいるから、漢字[かんじ]が読[よ]めるはずだ。",
                    mt("He's lived in Japan for ten years, so he should be able to read kanji.", "لقد عاش في اليابان عشر سنوات، لذا من المفترض أن يقرأ الكانجي.", "Il vit au Japon depuis 10 ans, il doit savoir lire les kanji.", "Er lebt seit 10 Jahren in Japan, also müsste er Kanji lesen.", "Lleva 10 años en Japón, debería leer kanji.", "他在日本住了十年，应该能读汉字。"),
                    "Kare wa Nihon ni jūnen sunde iru kara, kanji ga yomeru hazu da.")
            ),
            usageSituations = mt("Checking schedules, logical deductions, expressing disbelief (はずがない).", "التحقق من الجداول والاستنتاج المنطقي والتشكيك.", "Horaires, déductions.", "Zeitpläne, Logik.", "Horarios y lógica.", "核对日程、逻辑推断。"),
            commonMistakes = "Don't use 〜はずだ for purely random guesses without evidence (use かもしれない).",
            exceptions = "Use 〜はずだった for expectations that turned out wrong ('was supposed to, but didn't').",
            similarPatterns = listOf("〜に違いない", "〜わけがない"),
            detailedComparison = "はずだ = calm logical expectation. に違いない = strong confident conviction.",
            memoryTip = "はず = 'notch of a bowstring' — everything lines up logically!",
            exercise = exercise("「鍵をかけたから、開いている（＿＿＿）。」",
                listOf("はずがない", "はずだ", "わけだ", "らしい"), 0,
                mt("Because I locked it, there's no way it's open → はずがない.", "لأنني أغلقتها بالمفتاح فلا يعقل أن تكون مفتوحة.", "Impossible qu'elle soit ouverte.", "Kann unmöglich offen sein.", "Es imposible que esté abierta.", "已经锁好了，不可能开着。")),
            prerequisites = listOf("g_n5_003", "g_n4_009"),
            relatedIds = listOf("g_n3_004", "g_n2_011")
        ),
        lesson(
            id = "g_n3_004", orderIndex = 4, level = JlptLevel.N3,
            name = "〜に違いない (Must Be / No Doubt)", structure = "Plain clause + に違いない",
            formation = "V/い-adj/な-adj/N (NO だ!) + に違いない", topic = "Certainty",
            meaning = mt("must be; I'm sure that; without a doubt", "لا شك أن؛ بالتأكيد", "sans aucun doute", "zweifellos; sicher", "sin duda; debe ser", "肯定；毫无疑问"),
            explanation = mt(
                "Strong personal conviction grounded in intuition or clear clues. Stronger and more subjective than 〜はずだ.",
                "قناعة شخصية قوية مبنية على حدس أو قرائن واضحة. أقوى وأكثر ذاتية من 〜はずだ.",
                "Forte conviction personnelle fondée sur des indices.",
                "Starke Überzeugung aufgrund von Indizien.",
                "Fuerte convicción personal.",
                "强烈的个人确信，语气比はずだ更肯定。"
            ),
            politeForm = "犯人は彼に違いありません。", casualForm = "彼に違いない。",
            positiveForm = "〜に違いない", negativeForm = "〜ないに違いない",
            conjugations = listOf(
                conj("Noun / な-adj", "本物に違いない", "大変に違いない"),
                conj("Verb", "成功するに違いない", "来ないに違いない")
            ),
            examples = listOf(
                ex("あの列の長さを見ると、美味しい店に違いない。", "あの列[れつ]の長[なが]さを見[み]ると、美味[おい]しい店[みせ]に違[ちが]いない。",
                    mt("Judging by that long line, it must be a delicious shop.", "من طول هذا الطابور لا بد أن المطعم لذيذ.", "Vu la file d'attente, ce restaurant doit être délicieux.", "Bei dieser Schlange muss das Lokal lecker sein.", "Por la cola, debe ser un sitio delicioso.", "看排这么长的队，肯定很好吃。"),
                    "Ano retsu no nagasa o miru to, oishii mise ni chigai nai.")
            ),
            usageSituations = mt("Confident deductions, detective reasoning, praising/assuming.", "الاستنتاجات الواثقة والتوقعات القوية.", "Déductions confiantes.", "Sichere Vermutungen.", "Deducciones seguras.", "自信推断、肯定判断。"),
            commonMistakes = "Adding だ before に違いない (*本当だに違いない → 本当に違いない).",
            exceptions = "Formal equivalent in N1 is 〜に相違ない.",
            similarPatterns = listOf("〜はずだ", "〜に相違ない"),
            detailedComparison = "〜に違いない = speaker's strong hunch/certainty. 〜はずだ = objective expectation based on rules/schedules.",
            memoryTip = "違い (difference/mistake) + ない (none) = 'no mistake about it!'",
            exercise = exercise("「毎日十時間も勉強しているから、合格する（＿＿＿）。」",
                listOf("に違いない", "はずがない", "わけではない", "ばかりだ"), 0,
                mt("Studying 10 hours a day leads to strong certainty → に違いない.", "قناعة قوية بالنجاح ← に違いない.", "Certitude → に違いない.", "Überzeugung → に違いない.", "Certeza → に違いない.", "强烈确信会通过，用に違いない。")),
            prerequisites = listOf("g_n3_003"),
            relatedIds = listOf("g_n1_002")
        ),
        lesson(
            id = "g_n3_005", orderIndex = 5, level = JlptLevel.N3,
            name = "〜らしい (Seems / Typical Of)", structure = "Plain clause (NO だ) + らしい",
            formation = "V/い-adj + らしい | N/な-adj(NO だ) + らしい", topic = "Conjecture",
            meaning = mt("it seems / I heard that; very typical of", "يبدو أن / سمعت أن؛ نموذجي لـ", "il paraît que; typique de", "anscheinend; typisch für", "parece que; típico de", "好像；听说；典型的……"),
            explanation = mt(
                "Two uses: (1) Objective conjecture or secondhand info ('it seems/I hear it's going to rain'). (2) Ideal/typical qualities (男らしい = manly, 春らしい = spring-like).",
                "استخدامان: تخمين موضوعي أو سماع خبر (يبدو أن)، أو وصف صفة نموذجية لشيء (ربيعيّ، أصيل).",
                "Conjecture/ouï-dire ou qualité typique.",
                "Vermutung/Hörensagen oder typische Eigenschaft.",
                "Suposición/rumor o cualidad típica.",
                "一是基于传闻/客观迹象的推测；二是表示“典型的、符合……气质的”。"
            ),
            politeForm = "明日は雪らしいです。", casualForm = "明日雪らしいよ。",
            positiveForm = "〜らしい", negativeForm = "〜らしくない",
            conjugations = listOf(
                conj("Hearsay/Conjecture", "休みらしいです", "閉まっているらしい"),
                conj("Typical of", "春らしい天気", "彼女らしくない")
            ),
            examples = listOf(
                ex("天気予報によると、午後は雨が降るらしい。", "天気予報[てんきよほう]によると、午後[ごご]は雨[あめ]が降[ふ]るらしい。",
                    mt("According to the forecast, it seems it will rain this afternoon.", "وفقاً لنشرة الطقس يبدو أنها ستمطر بعد الظهر.", "Selon la météo, il va pleuvoir cet après-midi.", "Laut Wetterbericht soll es nachmittags regnen.", "Según el pronóstico, parece que lloverá.", "据天气预报说，下午好像会下雨。"),
                    "Tenkiyohō ni yoru to, gogo wa ame ga furu rashii.")
            ),
            usageSituations = mt("Quoting indirect news, commenting on someone acting out of character (らしくない).", "نقل الأخبار غير المباشرة والتعليق على السمات.", "Rumeurs et traits typiques.", "Hörensagen und Typisches.", "Rumores y rasgos típicos.", "间接消息、评价是否符合某人风格。"),
            commonMistakes = "Adding だ before らしい after a noun (*雨だらしい → 雨らしい).",
            exceptions = "Conjugates like an い-adjective (らしくない, らしかった).",
            similarPatterns = listOf("〜ようだ / 〜みたいだ", "〜そうだ"),
            detailedComparison = "〜らしい = based on secondhand info or objective facts. 〜ようだ = based on your own sensory observation.",
            memoryTip = "らしい = 'Rather reliable rumors' or 'Really acts like one!'",
            exercise = exercise("「今日は暖かくて、本当に春（＿＿＿）ですね。」",
                listOf("らしい", "そうだ", "わけだ", "ばかりだ"), 0,
                mt("N + らしい describes qualities typical of spring.", "N + らしい تصف السمات النموذجية للربيع.", "春らしい = typique du printemps.", "春らしい = frühlingshaft.", "春らしい = primaveral.", "春らしい表示典型的春天感觉。")),
            prerequisites = listOf("g_n5_012", "g_n4_013"),
            relatedIds = listOf("g_n3_006", "g_n3_007")
        ),
        lesson(
            id = "g_n3_006", orderIndex = 6, level = JlptLevel.N3,
            name = "〜ようだ / 〜みたいだ (Appears Like)", structure = "Clause + ようだ (formal) / みたいだ (casual)",
            formation = "V/い-adj + ようだ | N(の)/な-adj(な) + ようだ | N/な-adj(NO だ) + みたいだ", topic = "Conjecture",
            meaning = mt("it appears that; looks/feels like (sensory deduction)", "يبدو وكأنه (بناءً على ملاحظة مباشرة)", "il semble que; comme", "scheint, als ob; wie", "parece que; como", "好像；仿佛（亲身观察推断）"),
            explanation = mt(
                "Used for personal judgment from what you see, hear, or feel, or for similes ('like a dream' = 夢のようだ). みたいだ is the spoken casual twin of ようだ.",
                "تُستخدم للحكم الشخصي بناءً على الحواس أو للتشبيه (مثل الحلم). وみたいだ هي الصيغة العامية المطابقة لـ ようだ.",
                "Jugement sensoriel ou comparaison (みたいだ = familier).",
                "Sinneseindruck oder Vergleich (みたいだ = umgangssprachlich).",
                "Juicio sensorial o símil (みたいだ = coloquial).",
                "基于感官观察的主观判断或比喻。みたいだ是ようだ的口语形式。"
            ),
            politeForm = "雨が降っているようです。", casualForm = "雨降ってるみたい。",
            positiveForm = "〜ようだ / 〜みたいだ", negativeForm = "〜ないようだ / 〜ないみたいだ",
            conjugations = listOf(
                conj("Formal", "風邪をひいたようです", "子供のようだ"),
                conj("Casual", "風邪ひいたみたい", "子供みたい")
            ),
            examples = listOf(
                ex("部屋が暗いから、誰もいないようだ。", "部屋[へや]が暗[くら]いから、誰[だれ]もいないようだ。",
                    mt("Since the room is dark, it looks like nobody is in.", "بما أن الغرفة مظلمة فيبدو أنه لا يوجد أحد.", "La pièce est sombre, il semble n'y avoir personne.", "Das Zimmer ist dunkel, wohl niemand da.", "El cuarto está oscuro, parece vacío.", "房间很黑，好像没人在。"),
                    "Heya ga kurai kara, dare mo inai yō da.")
            ),
            usageSituations = mt("Guessing from clues, polite indirect statements, similes.", "الاستنتاج من القرائن والتشبيه.", "Indices visuels et comparaisons.", "Hinweise und Vergleiche.", "Indicios y comparaciones.", "观察推断、委婉表达、比喻。"),
            commonMistakes = "Saying *子供ようだ (forgot の!) — write 子供のようだ or 子供みたいだ.",
            exceptions = "Before a noun, use ような / みたいな (夢のような一日).",
            similarPatterns = listOf("〜らしい", "〜そうだ"),
            detailedComparison = "ようだ (written/polite) = みたいだ (spoken/casual). Both require your direct impression, unlike らしい (hearsay).",
            memoryTip = "よう uses の/な like a formal noun; みたい attaches clean and casual!",
            exercise = exercise("「彼は日本人の（＿＿＿）に日本語を話す。」",
                listOf("よう", "そう", "はず", "わけ"), 0,
                mt("N + のようだ creates a simile 'like a native Japanese'.", "N + のようだ للتشبيه.", "N + のようだ pour comparer.", "N + のようだ als Vergleich.", "N + のようだ para comparar.", "名词＋のよう表示“像……一样”。")),
            prerequisites = listOf("g_n3_005"),
            relatedIds = listOf("g_n3_005", "g_n3_007")
        ),
        lesson(
            id = "g_n3_007", orderIndex = 7, level = JlptLevel.N3,
            name = "〜そうだ (Appearance vs. Hearsay)", structure = "Stem + そうだ (looks like) | Plain + そうだ (I heard)",
            formation = "Appearance: V(ます-stem)/い・な-adj stem + そうだ | Hearsay: Plain clause + そうだ", topic = "Conjecture",
            meaning = mt("looks about to/seems (stem) vs. I heard that (plain)", "يبدو (مع الجذر) مقابل سمعت أن (مع الجملة العادية)", "avoir l'air de vs j'ai entendu que", "sieht aus wie vs. man sagt", "parece vs. he oído que", "看起来（接词干）/ 听说（接简体）"),
            explanation = mt(
                "One grammar word, two attachments! Attach to verb/adj STEM for visual appearance (美味しそう = looks tasty, 降りそう = about to rain). Attach to PLAIN form for hearsay (降るそうだ = I heard it will rain).",
                "كلمة واحدة بوجهين: مع جذر الفعل/الصفة تعني (يبدو من شكله)، ومع الصيغة العادية الكاملة تعني (سمعت أن).",
                "Sur le radical = apparence ; sur la forme neutre = ouï-dire.",
                "Am Stamm = Aussehen; an Grundform = Hörensagen.",
                "Con raíz = apariencia; con forma plana = rumor.",
                "接词干表视觉样态（“看起来……”）；接简体句表传闻（“听说……”）。"
            ),
            politeForm = "美味しそうですね。 / 明日雨だそうです。", casualForm = "美味しそう！ / 雨だって。",
            positiveForm = "〜そうだ", negativeForm = "〜なさそうだ / 〜くないそうだ",
            conjugations = listOf(
                conj("Appearance", "美味しそう / 降りそう", "よさそう (exc. いい→よさそう)"),
                conj("Hearsay", "美味しいそうだ", "降るそうだ / 雨だそうだ")
            ),
            examples = listOf(
                ex("空が暗くなってきた。もうすぐ雨が降りそうだ。", "空[そら]が暗[くら]くなってきた。もうすぐ雨[あめ]が降[ふ]りそうだ。",
                    mt("The sky is getting dark. It looks like it's about to rain soon.", "أصبحت السماء مظلمة، يبدو أنها ستمطر قريباً.", "Le ciel s'assombrit, il va bientôt pleuvoir.", "Der Himmel wird dunkel, es sieht nach Regen aus.", "El cielo se oscurece, parece que va a llover.", "天暗下来了，眼看就要下雨了。"),
                    "Sora ga kuraku natte kita. Mō sugu ame ga furisō da.")
            ),
            usageSituations = mt("Commenting on food/weather/expressions (appearance) or relaying news (hearsay).", "التعليق على المظهر والطعام والطقس، أو نقل الأخبار.", "Apparence et rumeurs.", "Aussehen und Gerüchte.", "Apariencia y rumores.", "评价外观样态或转述消息。"),
            commonMistakes = "Saying *いいそう instead of よさそう, or *ないそう instead of なさそう for appearance.",
            exceptions = "いい → よさそう, ない → なさそう when expressing visual appearance!",
            similarPatterns = listOf("〜ようだ", "〜らしい"),
            detailedComparison = "美味しそう (looks yummy from seeing it) vs. 美味しいそうだ (I heard it's yummy from someone).",
            memoryTip = "Short stem = quick glance (looks like). Full sentence = full quote (I heard).",
            exercise = exercise("「そのケーキ、とても（＿＿＿）ですね！」（見た目）",
                listOf("美味しそう", "美味しいそう", "美味しいらしい", "美味しいようだ"), 0,
                mt("Visual impression drops い: 美味しい → 美味しそう.", "نحذف い للانطباع البصري: 美味しそう.", "Apparence : 美味しそう.", "Aussehen: 美味しそう.", "Apariencia: 美味しそう.", "样态接法去掉い：美味しそう。")),
            prerequisites = listOf("g_n5_012", "g_n3_006"),
            relatedIds = listOf("g_n3_005", "g_n3_006")
        ),
        lesson(
            id = "g_n3_008", orderIndex = 8, level = JlptLevel.N3,
            name = "〜おかげで / 〜せいで (Thanks To / Due To)", structure = "Plain(な/の) + おかげで / せいで",
            formation = "Positive result: おかげで | Negative result: せいで", topic = "Cause",
            meaning = mt("thanks to (positive) vs. because of / fault of (negative)", "بفضل (إيجابي) مقابل بسبب (سلبي)", "grâce à vs à cause de", "dank vs. wegen (Schuld)", "gracias a vs. por culpa de", "多亏了…… / 都怪……"),
            explanation = mt(
                "Japanese clearly separates credit from blame: use おかげで for grateful/good outcomes, and せいで for bad/unwanted outcomes.",
                "تفرّق اليابانية بوضوح بين الفضل واللوم: おかげで للنتائج الإيجابية، وせいで للنتائج السلبية.",
                "おかげで pour une cause positive ; せいで pour une cause négative.",
                "おかげで für Positives; せいで für Negatives.",
                "おかげで para resultados buenos; せいで para malos.",
                "おかげで用于积极感谢的原因；せいで用于消极归咎的原因。"
            ),
            politeForm = "先生のおかげで合格しました。", casualForm = "雨のせいで中止だ。",
            positiveForm = "〜おかげで", negativeForm = "〜せいで",
            conjugations = listOf(
                conj("Positive", "努力のおかげで", "薬を飲んだおかげで"),
                conj("Negative", "渋滞のせいで", "寝不足のせいで")
            ),
            examples = listOf(
                ex("友達が手伝ってくれたおかげで、早く終わりました。", "友達[ともだち]が手伝[てつだ]ってくれたおかげで、早[はや]く終[お]わりました。",
                    mt("Thanks to my friend helping me, I finished early.", "بفضل مساعدة صديقي انتهيت مبكراً.", "Grâce à l'aide de mon ami, j'ai fini tôt.", "Dank meines Freundes bin ich früh fertig.", "Gracias a mi amigo terminé pronto.", "多亏朋友帮忙，我早早完成了。"),
                    "Tomodachi ga tetsudatte kureta okage de, hayaku owarimashita.")
            ),
            usageSituations = mt("Thank-you speeches, blaming delays/weather/bugs.", "خطابات الشكر أو تبرير التأخير والمشكلات.", "Remerciements et reproches.", "Dank und Schuld.", "Agradecimientos y quejas.", "表达感谢或说明负面起因。"),
            commonMistakes = "Forgetting の after nouns (*雨おかげで → 雨のおかげで, *雨せいで → 雨のせいで).",
            exceptions = "Sarcastic おかげで can occasionally blame someone playfully ('thanks to you, we missed it!').",
            similarPatterns = listOf("〜から / ので", "〜ために"),
            detailedComparison = "おかげで = credit/gratitude. せいで = blame/regret. ために = neutral formal cause.",
            memoryTip = "おかげ (shade/protection from sun = blessing). せい (fault/blame).",
            exercise = exercise("「台風（＿＿＿）、飛行機が欠航になってしまった。」",
                listOf("のせいで", "のおかげで", "のために", "のばかりで"), 0,
                mt("A canceled flight is negative → 台風のせいで.", "إلغاء الرحلة نتيجة سلبية ← のせいで.", "Résultat négatif → のせいで.", "Negativ → のせいで.", "Negativo → のせいで.", "航班取消是负面结果，用せいで。")),
            prerequisites = listOf("g_n5_026"),
            relatedIds = listOf("g_n3_012", "g_n2_009")
        ),
        lesson(
            id = "g_n3_009", orderIndex = 9, level = JlptLevel.N3,
            name = "〜ばかり (Only / Just Did)", structure = "N + ばかり | V(て) + ばかりいる | V(た) + ばかりだ",
            formation = "Nばかり (nothing but) | V(た)ばかり (just did) | V(て)ばかり (always doing)", topic = "Focus",
            meaning = mt("nothing but; always doing; have just finished doing", "فقط / لا يفعل سوى / انتهى للتو من", "rien que; ne faire que; venir de", "nur; ständig tun; gerade erst", "solo; no hacer más que; acabar de", "光……；老是……；刚刚……"),
            explanation = mt(
                "Three high-frequency meanings: (1) N + ばかり = nothing but (often critical). (2) V(て) + ばかりいる = keeps doing X repeatedly. (3) V(た) + ばかり = just finished X (subjective recency).",
                "ثلاثة معانٍ شائعة: مع الاسم (لا شيء سوى)، مع V(て) (يكرر الفعل دائماً)، مع V(た) (انتهى للتو من الفعل).",
                "Trois emplois : ne faire que, toujours faire, venir de faire.",
                "Drei Bedeutungen: nur, ständig, gerade eben.",
                "Tres usos: solo, siempre, acabar de.",
                "名词＋ばかり表尽是；Vてばかり表老是；Vたばかり表刚刚。"
            ),
            politeForm = "日本に来たばかりです。", casualForm = "ゲームばっかりしてる。",
            positiveForm = "〜ばかり", negativeForm = "N/A",
            conjugations = listOf(
                conj("Just did", "食べたばかりだ", "買ったばかり"),
                conj("Too much / Always", "漫画ばかり読んでいる", "文句ばかり言う")
            ),
            examples = listOf(
                ex("さっきお昼を食べたばかりなのに、もうお腹が空いた。", "さっきお昼[ひる]を食[た]べたばかりなのに、もうお腹[なか]が空[す]いた。",
                    mt("Even though I just ate lunch a moment ago, I'm already hungry.", "رغم أنني تناولت الغداء للتو إلا أنني جائع بالفعل.", "Je viens de déjeuner et j'ai déjà faim.", "Obwohl ich gerade gegessen habe, habe ich schon Hunger.", "Acabo de almorzar y ya tengo hambre.", "明明刚才刚吃过午饭，现在又饿了。"),
                    "Sakki ohiru o tabeta bakari nanoni, mō onaka ga suita.")
            ),
            usageSituations = mt("New arrivals (来たばかり), teasing habits (スマホばかり), complaints.", "القادمون الجدد ونقد العادات المفرطة.", "Arrivée récente et habitudes excessives.", "Gerade angekommen / Gewohnheit.", "Recién llegado / hábitos.", "表达刚刚完成或抱怨总是做某事。"),
            commonMistakes = "Remember 〜たばかり is subjective — even 1 year ago can be 'just arrived in Japan'!",
            exceptions = "In casual speech, ばかり becomes ばっかり / ばっか.",
            similarPatterns = listOf("〜ところだ", "〜だけ"),
            detailedComparison = "〜たばかり = feels recent to the speaker (minutes to months). 〜たところ = literally just seconds/minutes ago.",
            memoryTip = "ばかり = 'overloaded with JUST that!'",
            exercise = exercise("「先月（＿＿＿）ばかりのパソコンがもう壊れた。」（買う）",
                listOf("買った", "買う", "買って", "買わない"), 0,
                mt("V(た) + ばかり means 'just bought'.", "V(た) + ばかり تعني اشتريته للتو.", "Forme -ta + ばかり.", "ta-Form + ばかり.", "Forma -ta + ばかり.", "表示刚买的，用買ったばかり。")),
            prerequisites = listOf("g_n5_015", "g_n5_016"),
            relatedIds = listOf("g_n2_009", "g_n3_018")
        ),
        lesson(
            id = "g_n3_010", orderIndex = 10, level = JlptLevel.N3,
            name = "〜うちに (While / Before Change)", structure = "V(dict./ている/ない) / い-adj / な-adj(な) / N(の) + うちに",
            formation = "Do B while state A lasts, or before A changes", topic = "Time",
            meaning = mt("while (before conditions change); during", "بينما / قبل أن يتغير الحال", "pendant que; tant que", "solange noch; bevor", "mientras aún", "趁着……；在……期间"),
            explanation = mt(
                "Captures a fleeting window of opportunity ('while it's hot', 'while you're young', 'before it gets dark' = 暗くならないうちに).",
                "تلتقط فرصة عابرة قبل تغيّر الحال (وهو ساخن، قبل أن يحلّ الظلام).",
                "Saisir une occasion avant un changement.",
                "Eine Gelegenheit nutzen, bevor sich etwas ändert.",
                "Aprovechar antes de que cambie la situación.",
                "表示趁着某状态还未变化之前赶紧做某事。"
            ),
            politeForm = "温かいうちに食べてください。", casualForm = "明るいうちに帰ろう。",
            positiveForm = "〜うちに", negativeForm = "〜ないうちに (before ~ happens)",
            conjugations = listOf(
                conj("Opportunity", "若いうちに旅行しよう", "覚えているうちに書く"),
                conj("Before negative change", "雨が降らないうちに帰る", "忘れないうちにメモする")
            ),
            examples = listOf(
                ex("忘れないうちに、ノートにメモしておきます。", "忘[わす]れないうちに、ノートにメモしておきます。",
                    mt("I'll jot it down in my notebook while I don't forget (before I forget).", "سأدوّنها في دفتري قبل أن أنسى.", "Je le note avant d'oublier.", "Ich schreibe es auf, bevor ich es vergesse.", "Lo apunto antes de olvidarlo.", "趁还没忘，我先记在笔记本上。"),
                    "Wasurenai uchi ni, nōto ni memo shite okimasu.")
            ),
            usageSituations = mt("Food, deadlines, youth advice, weather changes.", "الطعام الساخن ونصائح الشباب وتقلبات الطقس.", "Conseils, opportunités.", "Gelegenheit, Frist.", "Oportunidades.", "趁热、趁早、趁没忘。"),
            commonMistakes = "Saying *暗くなるうちに帰る — use negative (暗くならないうちに = before it gets dark).",
            exceptions = "Second use: 'while doing A, B unconsciously happened' (本を読んでいるうちに寝てしまった).",
            similarPatterns = listOf("〜間に", "〜ながら"),
            detailedComparison = "間に = neutral timeframe. うちに = urgency before a condition ends!",
            memoryTip = "Act while you're still INSIDE (内) that golden window!",
            exercise = exercise("「料理が（＿＿＿）うちに、どうぞ召し上がってください。」（冷める）",
                listOf("冷めない", "冷める", "冷めた", "冷めて"), 0,
                mt("Before it gets cold → 冷めないうちに.", "قبل أن يبرد ← 冷めないうちに.", "Avant que ça refroidisse → 冷めないうちに.", "Bevor es kalt wird → 冷めないうちに.", "Antes de que se enfríe → 冷めないうちに.", "趁还没凉，用冷めないうちに。")),
            prerequisites = listOf("g_n5_014", "g_n4_002"),
            relatedIds = listOf("g_n4_008")
        ),
        lesson(
            id = "g_n3_011", orderIndex = 11, level = JlptLevel.N3,
            name = "〜ように (So That / In Order To)", structure = "Potential / Intransitive / ない V + ように",
            formation = "V(non-volitional / potential / ない) + ように + main action", topic = "Purpose",
            meaning = mt("so that; in order that (aimed outcome)", "لكي / بحيث (نتيجة مرجوّة)", "afin que; de sorte que", "damit; sodass", "para que", "为了……；以便……"),
            explanation = mt(
                "Used for goals outside direct instant control — potential verbs (聞こえるように), negatives (忘れないように), and intransitive outcomes (間に合うように).",
                "تُستخدم للأهداف التي لا تخضع للسيطرة المباشرة الفورية — مع أفعال القدرة والنفي والأفعال اللازمة.",
                "But indirect (verbe potentiel, négatif ou intransitif).",
                "Zweck bei nicht direkt steuerbaren Verben.",
                "Finalidad con verbos potenciales o negativos.",
                "前接可能态、否定形、自动词等非意志动词，表示预期达成的目的。"
            ),
            politeForm = "後ろの人にも聞こえるように大きく話します。", casualForm = "忘れないように書いておく。",
            positiveForm = "〜ように", negativeForm = "〜ないように",
            conjugations = listOf(
                conj("Potential", "漢字が読めるように練習する", "間に合うように出る"),
                conj("Negative", "遅刻しないように起きる", "風邪をひかないように")
            ),
            examples = listOf(
                ex("忘れないように、スマホにアラームをかけました。", "忘[わす]れないように、スマホにアラームをかけました。",
                    mt("I set an alarm on my phone so that I won't forget.", "ضبطت منبهاً على هاتفي لكي لا أنسى.", "J'ai mis une alarme pour ne pas oublier.", "Ich habe einen Wecker gestellt, um es nicht zu vergessen.", "Puse una alarma para no olvidar.", "为了不忘记，我在手机上定了闹钟。"),
                    "Wasurenai yō ni, sumaho ni arāmu o kakemashita.")
            ),
            usageSituations = mt("Explaining precautions, study goals, speaking clearly.", "توضيح الاحتياطات وأهداف الدراسة.", "Précautions et objectifs.", "Vorsorge und Ziele.", "Precauciones y metas.", "说明目的、预防措施。"),
            commonMistakes = "Using 〜ように with volitional verbs for the same subject (*日本へ行くように貯金する → use ために!).",
            exceptions = "Also functions as indirect request/wish (晴れますように!).",
            similarPatterns = listOf("〜ために"),
            detailedComparison = "Volitional verb (same subject) → ために. Non-volitional / potential / negative → ように.",
            memoryTip = "Potential / ない / automatic → always pair with ように!",
            exercise = exercise("「テストに合格（＿＿＿）ように、毎日復習している。」",
                listOf("できる", "する", "した", "して"), 0,
                mt("Use potential できる before ように.", "نستخدم صيغة القدرة できる قبل ように.", "Potentiel できる devant ように.", "Potenzial できる vor ように.", "Potencial できる ante ように.", "接可能态できる＋ように。")),
            prerequisites = listOf("g_n4_009", "g_n4_019"),
            relatedIds = listOf("g_n3_012")
        ),
        lesson(
            id = "g_n3_012", orderIndex = 12, level = JlptLevel.N3,
            name = "〜ために (In Order To / Because Of)", structure = "V(dict.) / N(の) + ために",
            formation = "Purpose: volitional V(dict.) + ために | Cause: N(の)/plain + ために", topic = "Purpose",
            meaning = mt("in order to (purpose) / due to (formal cause)", "من أجل (هدف) / بسبب (رسمي)", "afin de / à cause de", "um zu / aufgrund von", "para / debido a", "为了……（目的）；因为……（原因）"),
            explanation = mt(
                "Has two formal roles: (1) Purpose with volitional verbs (same subject) or nouns (健康のために). (2) Objective cause in written Japanese (事故のために電車が遅れた).",
                "دوران رسميان: هدف مع الأفعال الإرادية والأسماء، أو سبب موضوعي في اللغة المكتوبة.",
                "But volontaire (même sujet) ou cause formelle.",
                "Absicht (gleiches Subjekt) oder formelle Ursache.",
                "Propósito voluntario o causa formal.",
                "一是表意志目的（同主语）；二是书面语表客观原因。"
            ),
            politeForm = "健康のために毎朝走っています。", casualForm = "夢のために頑張る。",
            positiveForm = "〜ために", negativeForm = "N/A",
            conjugations = listOf(
                conj("Purpose (Verb)", "車を買うために貯金する", "留学するために勉強する"),
                conj("Purpose (Noun)", "家族のために働く", "将来のために"),
                conj("Cause", "雪のために遅れた", "故障のために中止")
            ),
            examples = listOf(
                ex("自分の店を開くために、お金を貯めています。", "自分[じぶん]の店[みせ]を開[ひら]くために、お金[かね]を貯[た]めています。",
                    mt("I'm saving money in order to open my own shop.", "أدّخر المال من أجل فتح متجري الخاص.", "J'économise pour ouvrir ma boutique.", "Ich spare, um einen Laden zu eröffnen.", "Ahorro para abrir mi tienda.", "为了开自己的店，我正在存钱。"),
                    "Jibun no mise o hiraku tame ni, okane o tamete imasu.")
            ),
            usageSituations = mt("Career goals, formal notices of delays/cancellations.", "الأهداف المهنية والإشعارات الرسمية.", "Objectifs et communiqués.", "Ziele und Meldungen.", "Metas y avisos.", "人生目标、正式事故/延迟通告。"),
            commonMistakes = "Don't pair 〜ために with negative purpose (*忘れないために → 忘れないように).",
            exceptions = "With cause meaning, 〜ために cannot end with commands or requests.",
            similarPatterns = listOf("〜ように", "〜おかげで / せいで"),
            detailedComparison = "Deliberate same-subject action → ために. Desired state / potential / negative → ように.",
            memoryTip = "ために = targeted laser beam toward a concrete goal!",
            exercise = exercise("「留学する（＿＿＿）、一生懸命貯金しています。」",
                listOf("ために", "ように", "せいで", "ばかりに"), 0,
                mt("Saving money is a deliberate step for the volitional goal 留学する → ために.", "هدف إرادي لنفس الفاعل ← ために.", "But volontaire → ために.", "Ziel mit gleichem Subjekt → ために.", "Meta voluntaria → ために.", "同一主语的意志目的用ために。")),
            prerequisites = listOf("g_n3_011", "g_n5_026"),
            relatedIds = listOf("g_n3_011", "g_n3_008")
        ),
        lesson(
            id = "g_n3_013", orderIndex = 13, level = JlptLevel.N3,
            name = "〜ても (Even If)", structure = "V/い-adj(て-form) + も | N/な-adj + でも",
            formation = "V(て) + も | い-adj(くて) + も | N/な-adj + でも", topic = "Contrast",
            meaning = mt("even if; even though (hypothetical contrast)", "حتى لو / رغم ذلك", "même si", "selbst wenn; auch wenn", "aunque; incluso si", "即使……也……"),
            explanation = mt(
                "States that B stays true regardless of whether A happens. Combine with question words for 'whatever/whoever' (何をしても, どこに行っても).",
                "تثبت أن النتيجة ب تظل قائمة مهما حدث أ. ومع أدوات الاستفهام تعني (مهما/أينما).",
                "Indique que B reste vrai malgré A.",
                "B gilt unabhängig davon, ob A eintritt.",
                "B ocurre sin importar A.",
                "无论前项发生与否，后项依然成立。搭配疑问词表“无论什么”。"
            ),
            politeForm = "雨が降っても行きます。", casualForm = "高くても買うよ。",
            positiveForm = "〜ても / 〜でも", negativeForm = "〜なくても (even if not)",
            conjugations = listOf(
                conj("Verb", "待っても来ない", "調べても分からない"),
                conj("Adjective / Noun", "忙しくても", "雨でも / 静かでも")
            ),
            examples = listOf(
                ex("何度説明しても、彼は納得しなかった。", "何度[なんど]説明[せつめい]しても、彼[かれ]は納得[なっとく]しなかった。",
                    mt("No matter how many times I explained, he wasn't convinced.", "مهما شرحت له مراراً لم يقتنع.", "J'ai beau expliquer, il n'était pas convaincu.", "Egal wie oft ich es erklärte, er blieb skeptisch.", "Por más que expliqué, no se convenció.", "不管解释多少次，他都不信服。"),
                    "Nando setsumei shite mo, kare wa nattoku shinakatta.")
            ),
            usageSituations = mt("Determination, hypothetical objections, 'no matter what'.", "العزيمة والافتراضات المتناقضة.", "Détermination et concessions.", "Entschlossenheit.", "Determinación.", "表达决心或让步条件。"),
            commonMistakes = "Using 〜ても for factual annoyance (prefer 〜のに for 'even though it actually happened!').",
            exceptions = "With question words: いくら〜ても (no matter how much), 誰が〜ても (whoever).",
            similarPatterns = listOf("〜のに", "〜にもかかわらず"),
            detailedComparison = "〜ても = hypothetical/unemotional ('even if'). 〜のに = factual surprise/frustration ('even though!').",
            memoryTip = "Build off て-form and tack on も ('EVEN doing that!').",
            exercise = exercise("「いくら（＿＿＿）ても、あきらめません。」（難しい）",
                listOf("難しく", "難しい", "難しかった", "難しいな"), 0,
                mt("い-adjective て-form is 〜くて → 難しくても.", "صفة い في صيغة て هي 〜くて ← 難しくても.", "Adjectif -i + くて + も.", "i-Adjektiv + くて + も.", "Adjetivo -i + くて + も.", "い形容词让步接法为〜くても。")),
            prerequisites = listOf("g_n5_015", "g_n5_012"),
            relatedIds = listOf("g_n3_014", "g_n2_001")
        ),
        lesson(
            id = "g_n3_014", orderIndex = 14, level = JlptLevel.N3,
            name = "〜のに (Even Though / Frustration)", structure = "Plain(な) + のに",
            formation = "V/い-adj + のに | な-adj(な) / N(な) + のに", topic = "Contrast",
            meaning = mt("even though; despite (with surprise or disappointment)", "رغم أن (مع دهشة أو خيبة أمل)", "bien que; alors que (déception)", "obwohl (mit Enttäuschung)", "a pesar de que (frustración)", "明明……却……"),
            explanation = mt(
                "Used when a REAL fact produces an unexpected, frustrating, or regrettable contrast (約束したのに来なかった = He promised, yet didn't come!).",
                "تُستخدم حين تؤدي حقيقة واقعية إلى نتيجة مخالفة تبعث على الدهشة أو الاستياء.",
                "Contraste factuel teinté de surprise ou regret.",
                "Tatsächlicher Gegensatz mit Enttäuschung.",
                "Contraste real con frustración.",
                "表示实际事实与预期不符，常含惊讶、遗憾或抱怨情绪。"
            ),
            politeForm = "勉強したのに落ちました。", casualForm = "約束したのに。",
            positiveForm = "〜のに", negativeForm = "〜ないのに",
            conjugations = listOf(
                conj("Verb / い-adj", "高いのにすぐ壊れた", "練習したのに"),
                conj("Noun / な-adj", "日曜日なのに仕事だ", "便利なはずなのに")
            ),
            examples = listOf(
                ex("一生懸命練習したのに、試合に負けてしまった。", "一生懸命[いっしょうけんめい]練習[れんしゅう]したのに、試合[しあい]に負[ま]けてしまった。",
                    mt("Even though we practiced so hard, we lost the match.", "رغم أننا تدربنا بجد إلا أننا خسرنا المباراة.", "Malgré tous nos efforts, nous avons perdu.", "Obwohl wir hart trainiert haben, verloren wir.", "Aunque entrenamos duro, perdimos.", "明明拼命练习了，却输掉了比赛。"),
                    "Isshōkenmei renshū shita noni, shiai ni makete shimatta.")
            ),
            usageSituations = mt("Complaints, regrets, surprises, expressing unmet expectations.", "الشكوى وخيبة الأمل والمفاجأة.", "Regrets et surprises.", "Enttäuschung, Überraschung.", "Quejas y decepciones.", "抱怨、遗憾、出乎意料。"),
            commonMistakes = "Don't put requests/commands after 〜のに (*雨なのに傘を持ってください → use から).",
            exceptions = "Nouns take な before のに (休日なのに, NOT *休日のに).",
            similarPatterns = listOf("〜ても", "〜にもかかわらず"),
            detailedComparison = "〜のに = emotional, spoken factual contrast. 〜にもかかわらず = formal, objective written contrast.",
            memoryTip = "Hear the sigh in '〜のに...' — 'I did all that, AND YET...'",
            exercise = exercise("「今日は休み（＿＿＿）、会社に行かなければならない。」",
                listOf("なのに", "だのに", "のに", "てのに"), 0,
                mt("Nouns require な before のに → 休みなのに.", "الأسماء تأخذ な قبل のに ← 休みなのに.", "Nom + な + のに.", "Nomen + な + のに.", "Sustantivo + な + のに.", "名词后接のに须加な：休みなのに。")),
            prerequisites = listOf("g_n3_013"),
            relatedIds = listOf("g_n2_001", "g_n2_002")
        ),
        lesson(
            id = "g_n3_015", orderIndex = 15, level = JlptLevel.N3,
            name = "〜ていく / 〜てくる (Direction & Time)", structure = "V(て-form) + いく / くる",
            formation = "V(て) + いく (away / into future) | V(て) + くる (toward / up to now)", topic = "Aspect",
            meaning = mt("go on doing / change toward the future vs. come to / change up to now", "الاستمرار نحو المستقبل مقابل التطور حتى الآن", "continuer vers le futur vs jusqu'à présent", "fortfahren vs. bis heute geworden", "seguir hacia el futuro vs. venir haciendo", "逐渐下去（未来）/ 逐渐起来（迄今）"),
            explanation = mt(
                "Shows movement in space OR time relative to the speaker. 〜てくる = approaching speaker or gradual change up to NOW (暖かくなってきた). 〜ていく = moving away or continuing into the FUTURE (これからも頑張っていく).",
                "تدل على اتجاه الحركة مكانياً أو زمنياً: 〜てくる نحوك أو حتى الآن، و〜ていく مبتعداً أو نحو المستقبل.",
                "Direction spatiale ou temporelle : てくる vers soi/maintenant, ていく vers l'avenir.",
                "Räumliche oder zeitliche Bewegung: てくる her, ていく fort.",
                "Movimiento espacial o temporal hacia ahora (くる) o el futuro (いく).",
                "てくる表朝向现在/说话人的变化；ていく表朝向未来/远离的变化。"
            ),
            politeForm = "日本語が少しずつ分かってきました。", casualForm = "これから寒くなっていく。",
            positiveForm = "〜ていく / 〜てくる", negativeForm = "〜ていかない / 〜てこない",
            conjugations = listOf(
                conj("Past → Now", "増えてきました", "慣れてきた"),
                conj("Now → Future", "増えていきます", "続けていく")
            ),
            examples = listOf(
                ex("これからだんだん寒くなっていきますね。", "これからだんだん寒[さむ]くなっていきますね。",
                    mt("From now on it will gradually get colder, won't it?", "من الآن فصاعداً سيصبح الطقس أبرد تدريجياً.", "Il va faire de plus en plus froid.", "Von nun an wird es allmählich kälter.", "De ahora en adelante irá haciendo frío.", "从今往后会渐渐冷起来呢。"),
                    "Kore kara dandan samuku natte ikimasu ne.")
            ),
            usageSituations = mt("Seasons, trends, personal growth, carrying things, returning ('buy and come back' = 買ってくる).", "تغير الفصول والنمو الشخصي والتوجهات.", "Tendances, saisons, progrès.", "Trends, Jahreszeiten.", "Tendencias y progreso.", "季节演变、趋势发展、去买来。"),
            commonMistakes = "Using 〜ていく for past trends up to today (say 増えてきた, not *増えていった).",
            exceptions = "Also physical motion: 買ってきます (I'll go buy it and come back).",
            similarPatterns = listOf("〜ている"),
            detailedComparison = "PAST ──[てくる]──> NOW ──[ていく]──> FUTURE.",
            memoryTip = "くる = Coming right at NOW. いく = Going off into TOMORROW.",
            timelineNote = "PAST ────[ 〜てくる ]────▶ NOW ────[ 〜ていく ]────▶ FUTURE",
            exercise = exercise("「最近は環境問題に関心を持つ人が（＿＿＿）きました。」",
                listOf("増えて", "増える", "増えた", "増え"), 0,
                mt("Always pair て-form with くる/いく: 増えてきました.", "صيغة て تسبق くる/いく دائماً.", "Forme -te + くる.", "te-Form + くる.", "Forma -te + くる.", "て形＋くる表示变化延续至今。")),
            prerequisites = listOf("g_n5_015", "g_n4_018"),
            relatedIds = listOf("g_n5_017")
        ),
        lesson(
            id = "g_n3_016", orderIndex = 16, level = JlptLevel.N3,
            name = "〜ざるを得ない (Have No Choice But)", structure = "V(ない-stem) + ざるを得ない",
            formation = "V(ない-stem) + ざるを得ない (する → せざるを得ない)", topic = "Obligation",
            meaning = mt("have no choice but to; cannot help doing", "لا خيار أمامه سوى أن؛ مضطر إلى", "ne pas avoir le choix que de", "gar nicht anders können als", "no tener más remedio que", "不得不；只好"),
            explanation = mt(
                "Formal expression for reluctantly doing something because circumstances leave zero alternatives. Note irregular する → せざるを得ない.",
                "تعبير رسمي للقيام بفعل على مضض لعدم وجود أي بديل آخر. انتبه للشذوذ: する ← せざるを得ない.",
                "Expression formelle indiquant qu'on n'a aucune alternative.",
                "Formeller Ausdruck für fehlende Alternative.",
                "Expresión formal cuando no hay alternativa.",
                "书面语，表示客观上别无选择、不得不做。注意する变せざるを得ない。"
            ),
            politeForm = "計画を延期せざるを得ません。", casualForm = "認める→認めざるを得ない。",
            positiveForm = "〜ざるを得ない", negativeForm = "N/A",
            conjugations = listOf(
                conj("General", "行かざるを得ない", "認めざるを得ない"),
                conj("Irregular する", "中止せざるを得ない", "同意せざるを得ない")
            ),
            examples = listOf(
                ex("証拠があるので、彼の話を信じざるを得ない。", "証拠[しょうこ]があるので、彼[かれ]の話[はなし]を信[しん]じざるを得[え]ない。",
                    mt("Since there is proof, I have no choice but to believe his story.", "نظراً لوجود دليل، لا خيار لي سوى تصديق كلامه.", "Vu la preuve, je suis forcé de le croire.", "Bei diesen Beweisen muss ich ihm glauben.", "Con pruebas, no queda más remedio que creerle.", "既然有证据，我不得不相信他说的话。"),
                    "Shōko ga aru no de, kare no hanashi o shinjizaru o enai.")
            ),
            usageSituations = mt("Reports, reluctant concessions, business/news analysis.", "التقارير والقرارات الاضطرارية وتحليل الأخبار.", "Rapports et décisions forcées.", "Berichte, Zwang.", "Informes y obligación.", "报告、新闻、无奈妥协。"),
            commonMistakes = "Saying *しざるを得ない instead of せざるを得ない.",
            exceptions = "する → せざるを得ない (NOT *しざる). 来る → 来ざるを得ない.",
            similarPatterns = listOf("〜わけにはいかない", "〜を余儀なくされる"),
            detailedComparison = "〜ざるを得ない = reluctant necessity ('forced by logic/situation'). 〜なければならない = neutral duty.",
            memoryTip = "ざる (archaic 'not') + を得ない ('cannot obtain') = 'can't get out of doing it!'",
            exercise = exercise("「資金不足のため、プロジェクトを中止（＿＿＿）。」",
                listOf("せざるを得ない", "しざるを得ない", "するを得ない", "させざるを得ない"), 0,
                mt("Irregular する becomes せざるを得ない.", "الفعل الشاذ する يصبح せざるを得ない.", "する devient せざるを得ない.", "する wird zu せざるを得ない.", "する cambia a せざるを得ない.", "する的特殊变形是せざるを得ない。")),
            prerequisites = listOf("g_n5_014", "g_n3_002"),
            relatedIds = listOf("g_n1_001", "g_n1p_010")
        ),
        lesson(
            id = "g_n3_017", orderIndex = 17, level = JlptLevel.N3,
            name = "〜ことにしている (Personal Rule)", structure = "V(dict. / ない) + ことにしている",
            formation = "V(dict. / ない) + ことにしている", topic = "Habits",
            meaning = mt("make it a rule to; have decided as a habit", "يجعل من عادته / يلتزم بقاعدة شخصية", "avoir pour règle de", "es sich zur Regel machen", "tener por costumbre", "规定自己；养成……习惯"),
            explanation = mt(
                "Combines ことにする (decision) + ている (ongoing state) to state a strict personal rule you actively keep every day.",
                "تجمع بين ことにする (قرار) وている (استمرارية) للتعبير عن قاعدة شخصية ثابتة.",
                "Règle personnelle que l'on s'efforce de maintenir.",
                "Persönliche Regel, die man einhält.",
                "Regla personal mantenida.",
                "表示自己定下并一直坚持的个人规则或习惯。"
            ),
            politeForm = "寝る前に本を読むことにしています。", casualForm = "毎日歩くことにしてる。",
            positiveForm = "〜ことにしている", negativeForm = "〜ないことにしている",
            conjugations = listOf(
                conj("Habit", "朝ジョギングすることにしている", "お酒は飲まないことにしている")
            ),
            examples = listOf(
                ex("健康のために、毎日八時間寝ることにしています。", "健康[けんこう]のために、毎日八時間[まいにちはちじかん]寝[ね]ることにしています。",
                    mt("For my health, I make it a rule to sleep eight hours every day.", "من أجل صحتي أحرص على النوم ثماني ساعات يومياً.", "Pour ma santé, je dors 8h par jour.", "Für meine Gesundheit schlafe ich täglich 8 Stunden.", "Por salud, duermo 8 horas diarias.", "为了健康，我规定自己每天睡八小时。"),
                    "Kenkō no tame ni, mainichi hachijikan neru koto ni shite imasu.")
            ),
            usageSituations = mt("Personal discipline, diets, study schedules, routines.", "الانضباط الشخصي والحمية والروتين.", "Discipline et routine.", "Disziplin, Alltag.", "Disciplina y rutina.", "自律习惯、作息规定。"),
            commonMistakes = "Remember 〜ことにしている (fixed personal rule) is firmer than 〜ようにしている (ongoing effort).",
            exceptions = "For company/external rules, use 〜ことになっている.",
            similarPatterns = listOf("〜ようにする", "〜ことにする / ことになる"),
            detailedComparison = "ようにしている = trying my best to keep it up. ことにしている = firm personal policy.",
            memoryTip = "A decision (こと) kept alive (ている) becomes your rule!",
            exercise = exercise("「ダイエット中なので、夜九時以降は何も（＿＿＿）ことにしている。」",
                listOf("食べない", "食べなかった", "食べて", "食べよう"), 0,
                mt("V(ない) + ことにしている expresses a rule against doing something.", "V(ない) + ことにしている للالتزام بعدم فعل شيء.", "V(ない) + ことにしている.", "V(ない) + ことにしている.", "V(ない) + ことにしている.", "否定习惯用ないことにしている。")),
            prerequisites = listOf("g_n4_020", "g_n4_019"),
            relatedIds = listOf("g_n4_020")
        ),
        lesson(
            id = "g_n3_018", orderIndex = 18, level = JlptLevel.N3,
            name = "〜ばかりか (Not Only... But Also)", structure = "Plain(な/である) + ばかりか",
            formation = "V/い-adj + ばかりか | N / な-adj(な/である) + ばかりか 〜まで・さえ", topic = "Emphasis",
            meaning = mt("not only... but also (even more surprisingly)", "ليس فقط... بل حتى أيضاً", "non seulement… mais en plus", "nicht nur …, sondern sogar", "no solo… sino incluso", "不仅……而且甚至……"),
            explanation = mt(
                "Emphasizes an unexpected escalation — 'not just A, even B happened!'. Usually paired with も, まで, or さえ in the second clause.",
                "تُبرز تصاعداً مفاجئاً (ليس أ فحسب بل حتى ب!). وغالباً تُرافقها も أو まで أو さえ في الجملة الثانية.",
                "Souligne une escalade surprenante.",
                "Betont eine überraschende Steigerung.",
                "Enfatiza una escalada sorprendente.",
                "强调程度递进，后半句常呼应も、まで、さえ。"
            ),
            politeForm = "彼は英語ばかりか中国語も話せます。", casualForm = "雨ばかりか風まで強い。",
            positiveForm = "〜ばかりか", negativeForm = "N/A",
            conjugations = listOf(
                conj("Positive escalation", "優秀なばかりか親切だ", "歌ばかりかダンスも"),
                conj("Negative escalation", "遅れたばかりか謝りもしない", "雨ばかりか雪まで降った")
            ),
            examples = listOf(
                ex("彼は日本語ばかりか、韓国語まで流暢に話せる。", "彼[かれ]は日本語[にほんご]ばかりか、韓国語[かんこくご]まで流暢[りゅうちょう]に話[はな]せる。",
                    mt("He speaks not only Japanese, but even Korean fluently.", "لا يتحدث اليابانية فحسب، بل الكورية أيضاً بطلاقة.", "Il parle non seulement japonais, mais aussi coréen couramment.", "Er spricht nicht nur Japanisch, sondern sogar fließend Koreanisch.", "Habla no solo japonés, sino incluso coreano con fluidez.", "他不仅日语说得流利，连韩语也很流利。"),
                    "Kare wa Nihongo bakari ka, Kankokugo made ryūchō ni hanaseru.")
            ),
            usageSituations = mt("Praises, complaints, surprising news escalations.", "المديح والشكاوى وتصاعد الأحداث.", "Éloges, critiques, escalade.", "Lob, Kritik.", "Elogios y quejas.", "赞扬、批评或强调递进。"),
            commonMistakes = "Using ばかりか neutrally for flat lists (use だけでなく for simple neutral lists).",
            exceptions = "Also written as 〜ばかりでなく.",
            similarPatterns = listOf("〜ばかりに", "〜だけでなく"),
            detailedComparison = "ばかりか emphasizes surprise/excess. だけでなく is neutral 'not only A but also B'.",
            memoryTip = "Just when you thought it stopped at ばかり (only), か kicks it even further!",
            exercise = exercise("「今日は電車が遅れた（＿＿＿）、定期まで忘れてしまった。」",
                listOf("ばかりか", "おかげで", "ものの", "つつ"), 0,
                mt("Escalation from delayed train to forgotten pass → ばかりか.", "تصاعد المفاجآت ← ばかりか.", "Escalade → ばかりか.", "Steigerung → ばかりか.", "Escalada → ばかりか.", "电车晚点甚至还忘带月票，用ばかりか。")),
            prerequisites = listOf("g_n3_009"),
            relatedIds = listOf("g_n2_009")
        ),
        lesson(
            id = "g_n3_019", orderIndex = 19, level = JlptLevel.N3,
            name = "〜ことはない (No Need To)", structure = "V(dict.) + ことはない",
            formation = "V(dictionary form) + ことはない / ことはありません", topic = "Advice",
            meaning = mt("there is no need to", "لا داعي لأن / لا حاجة لأن", "inutile de / pas besoin de", "kein Grund zu / nicht nötig", "no hay necesidad de", "没必要……；用不着……"),
            explanation = mt(
                "Used to reassure someone that an effort, worry, or action is unnecessary ('You don't have to rush').",
                "تُستخدم لطمأنة شخص بأنه لا حاجة للقلق أو فعل شيء معين.",
                "Rassure qu'une action est inutile.",
                "Beruhigt, dass etwas nicht nötig ist.",
                "Tranquiliza indicando que no hace falta.",
                "用于安慰对方“没必要担心或特地去做”。"
            ),
            politeForm = "そんなに急ぐことはありません。", casualForm = "心配することはないよ。",
            positiveForm = "〜ことはない", negativeForm = "N/A",
            conjugations = listOf(
                conj("Reassuring", "慌てることはない", "謝ることはありません")
            ),
            examples = listOf(
                ex("まだ時間があるので、急ぐことはありません。", "まだ時間[じかん]があるので、急[いそ]ぐことはありません。",
                    mt("We still have time, so there is no need to rush.", "ما زال لدينا وقت، فلا داعي للعجلة.", "Nous avons encore le temps, inutile de se presser.", "Wir haben noch Zeit, keine Eile nötig.", "Aún hay tiempo, no hace falta correr.", "还有时间，没必要着急。"),
                    "Mada jikan ga aru node, isogu koto wa arimasen.")
            ),
            usageSituations = mt("Reassuring friends, calming nervousness, giving practical advice.", "الطمأنة وتهدئة التوتر.", "Rassurer quelqu'un.", "Beruhigen, Rat.", "Tranquilizar.", "安慰他人、缓和焦虑。"),
            commonMistakes = "Do not confuse with 〜たことがない (never experienced).",
            exceptions = "Also means 'never happens' in statements of habit/fact (遅れることはない).",
            similarPatterns = listOf("〜なくてもいい"),
            detailedComparison = "急がなくてもいい = permission not to rush. 急ぐことはない = strong reassurance it's pointless to rush.",
            memoryTip = "Literally: 'The act (こと) of rushing does not exist (ない).'",
            exercise = exercise("「私が手伝いますから、一人で悩む（＿＿＿）。」",
                listOf("ことはありません", "ことがありません", "わけではありません", "はずがありません"), 0,
                mt("No need to worry alone → V(dict.) + ことはありません.", "لا داعي للقلق وحدك ← ことはありません.", "Inutile de s'inquiéter seul → ことはありません.", "Nicht nötig → ことはありません.", "No hace falta → ことはありません.", "表示没必要用ことはありません。")),
            prerequisites = listOf("g_n5_010", "g_n5_024"),
            relatedIds = listOf("g_n3_001")
        ),
        lesson(
            id = "g_n3_020", orderIndex = 20, level = JlptLevel.N3,
            name = "〜によって / 〜による (Depending On / By / Due To)", structure = "N + によって / による + N",
            formation = "N + によって (adv.) | による + N (mod.) | によっては (sometimes)", topic = "Formal Expressions",
            meaning = mt("depending on; by means of; due to; created by", "حسب / اعتماداً على / بسبب / من قِبل", "selon; par; à cause de", "je nach; durch; wegen", "según; por; debido a", "根据……；由于……；由……"),
            explanation = mt(
                "Extremely versatile N3/N2 connector: (1) depending on (人によって違う), (2) passive creator/agent (夏目漱石によって書かれた), (3) cause (地震による被害), (4) means/method.",
                "أداة ربط شديدة الأهمية تعني: حسب، أو بواسطة، أو بسبب، أو من تأليف.",
                "Multi-usage : selon, par (agent), à cause de, grâce à.",
                "Vielseitig: je nach, durch, infolge von.",
                "Multiuso: según, por, debido a.",
                "高频多义表达：根据/因人而异、被动施动者、原因、手段。"
            ),
            politeForm = "文化は国によって違います。", casualForm = "場合によっては中止になる。",
            positiveForm = "〜によって / 〜による", negativeForm = "N/A",
            conjugations = listOf(
                conj("Adverbial", "努力によって成功した", "人によって異なる"),
                conj("Modifier", "台風による被害", "話し合いによる解決")
            ),
            examples = listOf(
                ex("同じ言葉でも、場面によって意味が変わります。", "同[おな]じ言葉[ことば]でも、場面[ばめん]によって意味[いみ]が変[か]わります。",
                    mt("Even the same word changes meaning depending on the context.", "حتى الكلمة نفسها يتغيّر معناها حسب السياق.", "Un même mot change de sens selon le contexte.", "Dasselbe Wort ändert je nach Kontext die Bedeutung.", "La misma palabra cambia según el contexto.", "即使是同一个词，含义也会因语境而异。"),
                    "Onaji kotoba demo, bamen ni yotte imi ga kawarimasu.")
            ),
            usageSituations = mt("Explanations, news, academic writing, cultural comparisons.", "الشروحات والأخبار والمقالات.", "Articles, presse, analyses.", "Berichte, Vergleiche.", "Análisis y noticias.", "新闻、说明文、文化对比。"),
            commonMistakes = "Use による (NOT によって) when directly modifying a noun (台風による被害).",
            exceptions = "〜によっては narrows down to 'depending on the case, sometimes...'",
            similarPatterns = listOf("〜に応じて", "〜に基づいて"),
            detailedComparison = "〜によって = broad (cause/creator/depends on). 〜に応じて = tailored/proportional response.",
            memoryTip = "依/因 = 'resting/relying upon'!",
            exercise = exercise("「大雨（＿＿＿）電車の遅れが発生しています。」",
                listOf("による", "によって", "について", "に対して"), 0,
                mt("Directly modifying the noun 遅れ requires による.", "لتعديل الاسم مباشرة نستخدم による.", "Devant un nom → による.", "Vor einem Nomen → による.", "Antes de sustantivo → による.", "修饰名词遅れ必须用による。")),
            prerequisites = listOf("g_n4_021"),
            relatedIds = listOf("g_n2_006", "g_n2_007")
        ),
        lesson(
            id = "g_n3_021", orderIndex = 21, level = JlptLevel.N3,
            name = "〜に対して / 〜について (Toward / Regarding)", structure = "N + に対して / について",
            formation = "N + に対して (contrast or attitude toward) | N + について (about/regarding)", topic = "Formal Expressions",
            meaning = mt("toward / in contrast to | about / regarding", "تجاه / في مقابل | حول / بشأن", "envers / par contre | au sujet de", "gegenüber / im Gegensatz zu | über", "hacia / en contraste | sobre", "对于……／与……相对 | 关于……"),
            explanation = mt(
                "Compare clearly: について introduces the topic you talk/study about (歴史について調べる); に対して directs an attitude/action toward someone OR contrasts two things (兄が静かなのに対して、弟は賑やかだ).",
                "توضح について موضوع الحديث أو الدراسة، بينما تُظهر に対して اتجاهاً نحو شخص أو مقارنة متباينة بين شيئين.",
                "について = sujet ; に対して = attitude envers ou contraste.",
                "について = Thema; に対して = Haltung oder Kontrast.",
                "について = tema; に対して = actitud o contraste.",
                "について表“关于……”；に対して表“对待……”或前后对比。"
            ),
            politeForm = "日本の文化について研究しています。", casualForm = "客に対して丁寧に対応する。",
            positiveForm = "〜について / 〜に対して", negativeForm = "N/A",
            conjugations = listOf(
                conj("Topic", "計画について話し合う", "環境についての本"),
                conj("Contrast", "夏が暑いのに対して冬は寒い", "先輩に対する礼儀")
            ),
            examples = listOf(
                ex("都会が便利な反面、自然が豊かな田舎に対して憧れを持つ人も多い。", "都会[とかい]が便利[べんり]な反面[はんめん]、自然[しぜん]が豊[ゆた]かな田舎[いなか]に対[たい]して憧[あこが]れを持[も]つ人[ひと]も多[おお]い。",
                    mt("While cities are convenient, many also hold admiration toward the nature-rich countryside.", "بينما المدن مريحة، يحمل كثيرون إعجاباً وتوقاً تجاه الريف الغني بالطبيعة.", "Beaucoup admirent la campagne riche en nature.", "Viele sehnen sich nach dem naturreichen Land.", "Muchos sienten admiración por el campo natural.", "城市固然便利，也有许多人向往自然丰富的乡村。"),
                    "Tokai ga benri na hanmen, shizen ga yutaka na inaka ni taishite akogare o motsu hito mo ōi.")
            ),
            usageSituations = mt("Presentations, debates, polite emails, comparing viewpoints.", "العروض والنقاشات والمراسلات.", "Présentations, débats.", "Vorträge, Debatten.", "Presentaciones, debates.", "演讲、讨论、商务邮件、对比论述。"),
            commonMistakes = "Before a noun, use についての and に対する (NOT *について本).",
            exceptions = "に対して can pair with の for verbs/adjectives: 静かなのに対して.",
            similarPatterns = listOf("〜に関して"),
            detailedComparison = "について = neutral 'about'. に関して = more formal 'concerning'. に対して = directed attitude or contrast.",
            memoryTip = "対 = face-to-face (toward / opposite)!",
            exercise = exercise("「お客様（＿＿＿）いつも笑顔で挨拶します。」",
                listOf("に対して", "について", "によって", "ばかりに"), 0,
                mt("Directing polite attitude toward customers → に対して.", "توجيه السلوك تجاه العملاء ← に対して.", "Attitude envers → に対して.", "Verhalten gegenüber → に対して.", "Actitud hacia → に対して.", "对待顾客用に対して。")),
            prerequisites = listOf("g_n5_006"),
            relatedIds = listOf("g_n3_020")
        ),
        lesson(
            id = "g_n3_022", orderIndex = 22, level = JlptLevel.N3,
            name = "〜ば〜ほど (The More ... The More)", structure = "A(ば-form) A(dict.) + ほど",
            formation = "V(ば) V(dict.) + ほど | い-adj(ければ) い-adj + ほど | な-adj(なら) な-adj(な) + ほど", topic = "Conditionals",
            meaning = mt("the more A, the more B", "كلما ازداد A، ازداد B", "plus A, plus B", "je mehr A, desto mehr B", "cuanto más A, más B", "越……越……"),
            explanation = mt(
                "Shows proportional correlation: repeating the same verb or adjective in ば-form and plain form followed by ほど expresses 'the more you do/are X, the more Y happens'.",
                "تعبّر عن العلاقة الطردية: كلما تكرر الفعل أو الصفة زادت النتيجة.",
                "Exprime une corrélation proportionnelle.",
                "Zeigt einen proportionalen Zusammenhang.",
                "Expresa una relación proporcional.",
                "前后重复同一动词/形容词表示递进比例关系“越……越……”。"
            ),
            politeForm = "練習すればするほど上手になります。", casualForm = "聞けば聞くほど面白い。",
            positiveForm = "〜ば〜ほど", negativeForm = "N/A",
            conjugations = listOf(
                conj("Verb", "読めば読むほど", "使えば使うほど"),
                conj("Adjective", "安ければ安いほど", "静かなら静かなほど")
            ),
            examples = listOf(
                ex("日本語は勉強すればするほど面白くなります。", "日本語[にほんご]は勉強[べんきょう]すればするほど面白[おもしろ]くなります。",
                    mt("The more you study Japanese, the more interesting it becomes.", "كلما درست اليابانية أكثر، أصبحت أكثر تشويقاً.", "Plus on étudie le japonais, plus c'est intéressant.", "Je mehr man Japanisch lernt, desto interessanter wird es.", "Cuanto más estudias japonés, más interesante se vuelve.", "日语越学越有趣。"),
                    "Nihongo wa benkyō sureba suru hodo omoshiroku narimasu.")
            ),
            usageSituations = mt("Motivation, tips, describing skills, prices, and growth.", "التحفيز ووصف التقدم.", "Motivation, progression.", "Motivation, Entwicklung.", "Motivación y progreso.", "鼓励学习、描述成长规律。"),
            commonMistakes = "With な-adjectives use なら〜なほど (便利なら便利なほど).",
            exceptions = "The first half may be omitted in casual speech (読むほど面白い).",
            similarPatterns = listOf("〜につれて", "〜にしたがって"),
            detailedComparison = "〜ば〜ほど = universal rule/correlation. 〜につれて = gradual change over time.",
            memoryTip = "Repeat the mirror: 食べれば + 食べる + ほど!",
            exercise = exercise("「この本は（＿＿＿）ほど理解が深まります。」",
                listOf("読めば読む", "読んだら読む", "読んで読む", "読むと読む"), 0,
                mt("Repeat V(ば) + V(dict.) before ほど → 読めば読む.", "تكرار صيغة ば ثم المضارع ← 読めば読む.", "V(ば) + V(dict.) → 読めば読む.", "V(ば) + V → 読めば読む.", "V(ば) + V → 読めば読む.", "固定句型：読めば読むほど。")),
            prerequisites = listOf("g_n4_015"),
            relatedIds = listOf("g_n4_018")
        ),
        lesson(
            id = "g_n3_023",
            orderIndex = 23,
            level = JlptLevel.N3,
            name = "〜たとたん (The Moment / Just As)",
            structure = "V(た-form) + とたん(に)",
            formation = "Verb た-form + とたん (or とたんに) + unexpected/sudden event",
            topic = "Time & Sequence",
            meaning = mt(
                "The instant; just as; no sooner than (followed by an abrupt, involuntary change).",
                "في اللحظة التي؛ بمجرّد أن (يتبعها حدث مفاجئ وغير مقصود).",
                "À l'instant où ; dès que (suivi d'un événement soudain).",
                "In dem Moment, als; kaum hatte (plötzliches Ereignis).",
                "En el instante en que; apenas (seguido de algo inesperado).",
                "一……就……；刚……就（紧接突发或意外变化）。"
            ),
            explanation = mt(
                "Use V(た) + とたん(に) to show that the moment action A finished, unexpected event B occurred instantaneously. The second clause cannot be a deliberate request, command, or volitional action.",
                "تُستخدم V(た) + とたん(に) للدلالة على وقوع الحدث (ب) فجأة في نفس اللحظة التي انتهى فيها الحدث (أ)، ولا يجوز أن تكون الجملة الثانية أمراً أو إرادةً مقصودة.",
                "V(た) + とたん(に) indique qu'un fait soudain se produit immédiatement après A. La seconde partie ne peut pas être une volonté ou un ordre.",
                "V(た) + とたん(に) drückt ein plötzliches Ereignis direkt nach A aus. Teil B darf keine Absicht oder Aufforderung sein.",
                "V(た) + とたん(に) señala un cambio inmediato e inesperado tras A; B no puede ser volitivo.",
                "V(た)＋とたん(に)表示A动作刚发生，紧接着就突然发生B。后句不能是意志、命令或请求。"
            ),
            politeForm = "家を出たとたん、雨が降り出しました。",
            casualForm = "家を出たとたん、雨が降り出した。",
            positiveForm = "立ち上がったとたんに、めまいがしました。",
            negativeForm = "N/A (used with affirmative completed triggers).",
            conjugations = listOf(
                conj("Sudden weather", "ドアを開けたとたん、風が入った", "開けたとたん、風が入った"),
                conj("Body reaction", "薬を飲んだとたん、眠くなった", "飲んだとたん、眠くなった"),
                conj("Change of state", "春になったとたん、暖かくなった", "なったとたん、暖かくなった"),
                conj("Short variant", "見たとたんに", "見たとたん")
            ),
            examples = listOf(
                ex("窓を開けたとたん、冷たい風が吹き込んできた。", "窓[まど]を開[あ]けたとたん、冷[つめ]たい風[かぜ]が吹[ふ]き込[こ]んできた。",
                    mt("The instant I opened the window, a cold wind blew in.", "في اللحظة التي فتحت فيها النافذة هبّت ريح باردة إلى الداخل.", "À peine ai-je ouvert la fenêtre qu'un vent froid est entré.", "Kaum öffnete ich das Fenster, wehte kalter Wind herein.", "En cuanto abrí la ventana, entró viento frío.", "我一打开窗户，冷风就吹了进来。"),
                    "Mado o aketa totan, tsumetai kaze ga fukikonde kita."),
                ex("席に着いたとたんに、電話が鳴り始めた。", "席[せき]に着[つ]いたとたんに、電話[でんわ]が鳴[な]り始[はじ]めた。",
                    mt("The moment I sat down, the phone started ringing.", "بمجرد أن جلست بدأ الهاتف يرنّ.", "Dès que je me suis assis, le téléphone a sonné.", "Kaum saß ich, klingelte das Telefon.", "Apenas me senté, empezó a sonar el teléfono.", "我刚坐下，电话就响了起来。"),
                    "Seki ni tsuita totan ni, denwa ga narihajimeta.")
            ),
            usageSituations = mt("Storytelling, unexpected moments, sudden weather or physical reactions.", "سرد القصص واللحظات المفاجئة وردود الفعل.", "Récits, imprévus.", "Erzählungen, Überraschungen.", "Relatos e imprevistos.", "叙事描写突发事件、天气骤变或身体反应。"),
            commonMistakes = "Do NOT say *家に着いたとたん、シャワーを浴びてください (cannot end with a command/request — use 〜たら instead).",
            exceptions = "Both 〜とたん and 〜とたんに are natural; 〜とたんに feels slightly more emphatic.",
            similarPatterns = listOf("〜たら", "〜たばかり", "〜が早いか"),
            detailedComparison = "〜とたん emphasizes sudden, involuntary surprise. 〜たら handles planned next steps too.",
            memoryTip = "とたん = trigger snapped! The instant A hits, B pops unexpectedly.",
            exercise = exercise("「電車を降りた（＿＿＿）、急に雨が降り出した。」",
                listOf("とたん", "あとで", "ために", "ように"), 0,
                mt("Sudden involuntary event immediately after exiting → とたん.", "حدث مفاجئ فور النزول ← とたん.", "Événement soudain → とたん.", "Plötzliches Ereignis → とたん.", "Evento súbito → とたん.", "刚下车就突然下雨，用とたん。")),
            prerequisites = listOf("g_n5_016", "g_n4_014"),
            relatedIds = listOf("g_n4_014", "g_n1_011")
        ),
        lesson(
            id = "g_n3_024",
            orderIndex = 24,
            level = JlptLevel.N3,
            name = "〜たとえ〜ても (Even If)",
            structure = "たとえ + Clause(て-form) + も / N・な-adj + でも",
            formation = "たとえ + V(て)/い-adj(くて)/N・な-adj(で) + も",
            topic = "Conditionals",
            meaning = mt(
                "Even if; no matter if (hypothetical extreme scenario that doesn't change the outcome).",
                "حتى لو؛ مهما يكن (افتراض متطرف لا يغيّر النتيجة).",
                "Même si ; quand bien même.",
                "Selbst wenn; auch wenn.",
                "Aunque; incluso si.",
                "即使……也……；就算……也……（强调极端假设）。"
            ),
            explanation = mt(
                "Placing たとえ at the start of a 〜ても clause reinforces that the condition is strongly hypothetical and that your resolve or conclusion holds regardless.",
                "وضع たとえ في بداية جملة 〜ても يؤكّد أن الشرط افتراضي تماماً وأن النتيجة أو العزم لن يتغيّرا مهما حدث.",
                "Placer たとえ devant 〜ても renforce le caractère hypothétique et souligne que le résultat ne changera pas.",
                "たとえ vor 〜ても verstärkt die hypothetische Bedingung: Das Ergebnis bleibt trotzdem gleich.",
                "Colocar たとえ antes de 〜ても refuerza la hipótesis y asegura que la conclusión no varía.",
                "在〜ても前加上たとえ，强调极端假设，突出无论发生什么结论都不变。"
            ),
            politeForm = "たとえ雨が降っても、試合は行われます。",
            casualForm = "たとえ雨が降っても、試合は行われる。",
            positiveForm = "たとえ難しくても、諦めません。",
            negativeForm = "たとえ誰にも分からなくても、続けます。",
            conjugations = listOf(
                conj("Verb", "たとえ失敗しても", "たとえ失敗しても"),
                conj("Neg. verb", "たとえ行かなくても", "たとえ行かなくても"),
                conj("i-adj", "たとえ高くても", "たとえ高くても"),
                conj("N / na-adj", "たとえ雨でも / どんなに大変でも", "たとえ雨でも")
            ),
            examples = listOf(
                ex("たとえ時間がかかっても、丁寧に仕上げたいです。", "たとえ時間[じかん]がかかっても、丁寧[ていねい]に仕上[しあ]げたいです。",
                    mt("Even if it takes time, I want to finish it carefully.", "حتى لو استغرق الأمر وقتاً، أريد إنجازه بإتقان.", "Même si cela prend du temps, je veux soigner le travail.", "Selbst wenn es dauert, möchte ich es sorgfältig beenden.", "Aunque lleve tiempo, quiero terminarlo con esmero.", "即使花费时间，我也想细致完成。"),
                    "Tatoe jikan ga kakatte mo, teinei ni shiagetai desu."),
                ex("たとえ失敗しても、貴重な経験になります。", "たとえ失敗[しっぱい]しても、貴重[きちょう]な経験[けいけん]になります。",
                    mt("Even if you fail, it will become valuable experience.", "حتى لو فشلت، ستكون تجربة قيّمة.", "Même en cas d'échec, ce sera une expérience précieuse.", "Selbst bei einem Misserfolg ist es eine wertvolle Erfahrung.", "Aunque falles, será una experiencia valiosa.", "即使失败了，也会成为宝贵的经验。"),
                    "Tatoe shippai shite mo, kichō na keiken ni narimasu.")
            ),
            usageSituations = mt("Encouragement, strong vows, hypothetical debates, business contingency statements.", "التشجيع والتعهّد والافتراضات القوية.", "Encouragements, promesses.", "Ermutigung, Hypothesen.", "Ánimo, promesas.", "鼓励、坚定表态、假设讨论。"),
            commonMistakes = "Don't pair たとえ with plain non-concessive endings like 〜たら or 〜ば; always close with 〜ても / 〜でも.",
            exceptions = "Can be paired with たとえ〜たとしても for an even stronger hypothetical nuance.",
            similarPatterns = listOf("〜ても", "〜たとしても", "〜どんなに〜ても"),
            detailedComparison = "〜ても states a general concession. Adding たとえ highlights a dramatic hypothetical 'even in the worst case'.",
            memoryTip = "Pair the bookends: たとえ ⟶ 〜ても!",
            exercise = exercise("「（＿＿＿）反対されても、自分の信じる道を進む。」",
                listOf("たとえ", "もし", "せっかく", "まさか"), 0,
                mt("たとえ pairs directly with 〜ても to mean 'even if'.", "たとえ تقترن مع 〜ても بمعنى حتى لو.", "たとえ se marie avec 〜ても.", "たとえ + 〜ても.", "たとえ + 〜ても.", "たとえ常与〜ても呼应，表示“即使……也”。")),
            prerequisites = listOf("g_n3_013"),
            relatedIds = listOf("g_n3_013", "g_n1p_008")
        ),
        lesson(
            id = "g_n3_025",
            orderIndex = 25,
            level = JlptLevel.N3,
            name = "〜をはじめ (Starting With / Including)",
            structure = "Noun + をはじめ / をはじめとする + Noun",
            formation = "Representative Noun + をはじめ (or をはじめとして / をはじめとする + N)",
            topic = "Examples",
            meaning = mt(
                "Starting with; including; not only X but also others in the group.",
                "بدءاً بـ؛ بما في ذلك (إبراز مثال رئيسي تتبعه أمثلة أخرى).",
                "À commencer par ; y compris.",
                "Angefangen bei; darunter auch.",
                "Empezando por; incluyendo.",
                "以……为首；包括……在内。"
            ),
            explanation = mt(
                "Use N + をはじめ to spotlight one prime representative of a group while indicating there are many others. Before a noun, use をはじめとする.",
                "تُستخدم N + をはじめ لإبراز أبرز مثال داخل مجموعة مع الإشارة إلى وجود أمثلة أخرى كثيرة. قبل الاسم نستخدم をはじめとする.",
                "N + をはじめ met en avant un exemple majeur parmi d'autres. Devant un nom, on emploie をはじめとする.",
                "N + をはじめ hebt ein Hauptbeispiel hervor. Vor einem Nomen steht をはじめとする.",
                "N + をはじめ destaca un ejemplo principal entre muchos; antes de sustantivo usa をはじめとする.",
                "N＋をはじめ突出列举最具代表性的一项，暗示还有许多同类。修饰名词时用をはじめとする。"
            ),
            politeForm = "東京をはじめ、多くの都市を訪れました。",
            casualForm = "東京をはじめ、多くの都市を訪れた。",
            positiveForm = "校長先生をはじめとする先生方に感謝します。",
            negativeForm = "N/A (typically affirmative representative listing).",
            conjugations = listOf(
                conj("Clause link", "日本をはじめ、アジア各国で", "日本をはじめ、〜"),
                conj("Before noun", "富士山をはじめとする名山", "〜をはじめとするN"),
                conj("Formal", "社長をはじめとして全員が参加した", "〜をはじめとして")
            ),
            examples = listOf(
                ex("京都をはじめ、日本の古都には美しい寺院が多い。", "京都[きょうと]をはじめ、日本[にほん]の古都[こと]には美[うつく]しい寺院[じいん]が多[おお]い。",
                    mt("Starting with Kyoto, Japan's ancient capitals have many beautiful temples.", "بدءاً بكيوتو، تضم العواصم القديمة في اليابان معابد جميلة كثيرة.", "À commencer par Kyoto, les anciennes capitales du Japon comptent de beaux temples.", "Angefangen bei Kyoto haben Japans alte Hauptstädte viele Tempel.", "Empezando por Kioto, las antiguas capitales tienen hermosos templos.", "以京都为首，日本的古都有许多美丽的寺院。"),
                    "Kyōto o hajime, Nihon no koto ni wa utsukushii jiin ga ōi."),
                ex("田中さんをはじめとする開発チームに感謝します。", "田中[たなか]さんをはじめとする開発[かいはつ]チームに感謝[かんしゃ]します。",
                    mt("I thank the development team, starting with Mr./Ms. Tanaka.", "أشكر فريق التطوير وعلى رأسه تاناكا.", "Je remercie l'équipe de développement, Tanaka en tête.", "Ich danke dem Entwicklerteam rund um Tanaka.", "Agradezco al equipo de desarrollo, liderado por Tanaka.", "感谢以田中为首的开发团队。"),
                    "Tanaka-san o hajime to suru kaihatsu chīmu ni kansha shimasu.")
            ),
            usageSituations = mt("Speeches, news articles, tourism brochures, formal thank-you notes.", "الخطابات الرسمية والأخبار ورسائل الشكر.", "Discours, presse, brochures.", "Reden, Nachrichten, Broschüren.", "Discursos, noticias, folletos.", "演讲致辞、新闻报道、旅游介绍、致谢信。"),
            commonMistakes = "The noun before をはじめ should be the most famous or representative example, not a minor detail.",
            exceptions = "Also written in kanji as 〜を始め / 〜を始めとして.",
            similarPatterns = listOf("〜を中心に", "〜だけでなく", "〜など"),
            detailedComparison = "〜など lists examples neutrally. 〜をはじめ puts the spotlight on the #1 flagship example first.",
            memoryTip = "はじめ = start/beginning — start the list with the biggest star!",
            exercise = exercise("「東京（＿＿＿）、全国の主要都市でイベントが開かれます。」",
                listOf("をはじめ", "にかけて", "について", "にとって"), 0,
                mt("Spotlight Tokyo as the flagship example → をはじめ.", "إبراز طوكيو كأول وأبرز مثال ← をはじめ.", "Exemple phare → をはじめ.", "Hauptbeispiel → をはじめ.", "Ejemplo principal → をはじめ.", "突出东京为首例用をはじめ。")),
            prerequisites = listOf("g_n5_007", "g_n3_021"),
            relatedIds = listOf("g_n1_013")
        ),
        lesson(
            id = "g_n3_026",
            orderIndex = 26,
            level = JlptLevel.N3,
            name = "〜おそれがある (There Is a Risk Of)",
            structure = "V(dict.) / Noun + の + おそれがある",
            formation = "Attach おそれがある to dictionary-form verbs or Noun + の",
            topic = "Conjecture",
            meaning = mt(
                "There is a fear / risk / danger that something bad will happen.",
                "هناك خشية أو خطر من حدوث أمر سيء.",
                "Il y a un risque / une crainte que.",
                "Es besteht die Gefahr / Sorge, dass.",
                "Existe el riesgo / temor de que.",
                "恐怕会……；有……的危险（正式警示表达）。"
            ),
            explanation = mt(
                "Used in news reports, weather warnings, and formal advisories to express objective concern about a negative outcome.",
                "تُستخدم في الأخبار وتحذيرات الطقس والبيانات الرسمية للتعبير عن خطر محتمل لحدوث نتيجة سلبية.",
                "Employé dans les médias et alertes officielles pour signaler un risque objectif.",
                "In Nachrichten und Warnungen für objektive Risiken.",
                "Usado en noticias y alertas para advertir de un riesgo objetivo.",
                "多用于新闻报道、气象预警等正式场合，表示存在发生不良后果的风险。"
            ),
            politeForm = "台風が上陸するおそれがあります。",
            casualForm = "台風が上陸するおそれがある。",
            positiveForm = "停電のおそれがあります。",
            negativeForm = "現時点で問題が発生するおそれはありません。",
            conjugations = listOf(
                conj("Verb", "崩れるおそれがある", "崩れるおそれがある"),
                conj("Noun", "火災のおそれがある", "火災のおそれがある"),
                conj("Negative", "遅れるおそれはない", "遅れるおそれはない"),
                conj("Past", "漏れるおそれがあった", "漏れるおそれがあった")
            ),
            examples = listOf(
                ex("大雨の影響で、電車が止まるおそれがあります。", "大雨[おおあめ]の影響[えいきょう]で、電車[でんしゃ]が止[と]まるおそれがあります。",
                    mt("Due to heavy rain, trains may stop running.", "بسبب الأمطار الغزيرة هناك خطر من توقف القطارات.", "En raison des fortes pluies, les trains risquent de s'arrêter.", "Wegen Starkregens besteht die Gefahr von Zugausfällen.", "Debido a la lluvia intensa, existe riesgo de que se detengan los trenes.", "受大雨影响，电车有停运的风险。"),
                    "Ōame no eikyō de, densha ga tomaru osore ga arimasu."),
                ex("このままだと、情報が漏れるおそれがある。", "このままだと、情報[じょうほう]が漏[も]れるおそれがある。",
                    mt("If things continue like this, information could leak.", "إذا استمر الوضع هكذا فقد تتسرب المعلومات.", "Si cela continue, des données risquent de fuir.", "So besteht die Gefahr, dass Daten durchsickern.", "De seguir así, existe el riesgo de que se filtre información.", "照这样下去，恐怕会有信息泄露的风险。"),
                    "Kono mama da to, jōhō ga moreru osore ga aru.")
            ),
            usageSituations = mt("Weather alerts, safety notices, journalism, and risk reports.", "تحذيرات الطقس والسلامة والصحافة وتقارير المخاطر.", "Alertes météo, presse, sécurité.", "Wetterwarnungen, Nachrichten, Sicherheit.", "Alertas, prensa, seguridad.", "气象预警、安全提示、新闻及风险报告。"),
            commonMistakes = "Only use for undesirable events (never say 合格するおそれがある).",
            exceptions = "Also written in kanji as 恐れがある.",
            similarPatterns = listOf("〜かねない", "〜かもしれない"),
            detailedComparison = "〜おそれがある = formal objective warning (news). 〜かねない = highlights human carelessness leading to danger.",
            memoryTip = "恐(fear) + れ + がある = 'there is fear/risk of…'.",
            exercise = exercise("「今夜は河川が氾濫（＿＿＿）おそれがあります。」",
                listOf("する", "して", "した", "し"), 0,
                mt("Use dictionary form する before おそれがある.", "استخدم صيغة القاموس する قبل おそれがある.", "Forme dictionnaire する.", "Wörterbuchform する.", "Forma diccionario する.", "おそれがある前需接动词辞书形：する。")),
            prerequisites = listOf("g_n4_031"),
            relatedIds = listOf("g_n2_019")
        ),
        lesson(
            id = "g_n3_027",
            orderIndex = 27,
            level = JlptLevel.N3,
            name = "〜にとって (For / To Someone)",
            structure = "Noun + にとって / にとっては / にとっての + Noun",
            formation = "Attach にとって directly to a person, group, or organization noun",
            topic = "Perspective",
            meaning = mt(
                "For; to; from the standpoint of (evaluating something relative to someone).",
                "بالنسبة إلى؛ من وجهة نظر (تقييم أمر لشخص أو جهة).",
                "Pour ; aux yeux de ; du point de vue de.",
                "Für; aus Sicht von.",
                "Para; desde el punto de vista de.",
                "对……来说；从……的角度看。"
            ),
            explanation = mt(
                "Marks the person or group whose perspective or values determine the following judgment (usually adjectives or evaluative nouns like 大切, 難しい, 良い経験).",
                "يحدّد الشخص أو الجهة التي يُقاس بالنسبة لها التقييم أو الحكم اللاحق.",
                "Indique la personne ou le groupe selon lequel le jugement s'applique.",
                "Bezeichnet die Person/Gruppe, aus deren Sicht bewertet wird.",
                "Marca la persona o grupo desde cuya perspectiva se evalúa algo.",
                "提示评价或判断所立足的人物、群体或立场。"
            ),
            politeForm = "私にとって、家族が一番大切です。",
            casualForm = "僕にとっていい経験だった。",
            positiveForm = "外国人にとって分かりやすい地図です。",
            negativeForm = "今の私にとっては、まだ早すぎる。",
            conjugations = listOf(
                conj("Basic", "学生にとって", "学生にとって"),
                conj("Contrast", "私にとっては", "私にとっては"),
                conj("Modifier", "彼にとっての夢", "彼にとっての夢"),
                conj("Polite", "当社にとりまして", "当社にとりまして")
            ),
            examples = listOf(
                ex("私にとって、この一年はとても貴重な経験でした。", "私[わたし]にとって、この一年[いちねん]はとても貴重[きちょう]な経験[けいけん]でした。",
                    mt("For me, this past year was a very valuable experience.", "بالنسبة لي كانت هذه السنة تجربة قيّمة جداً.", "Pour moi, cette année a été une expérience précieuse.", "Für mich war dieses Jahr eine sehr wertvolle Erfahrung.", "Para mí, este año fue una experiencia muy valiosa.", "对我来说，这一年是非常宝贵的经历。"),
                    "Watashi ni totte, kono ichinen wa totemo kichō na keiken deshita."),
                ex("初心者にとって、漢字を覚えるのは大変です。", "初心者[しょしんしゃ]にとって、漢字[かんじ]を覚[おぼ]えるのは大変[たいへん]です。",
                    mt("For beginners, memorizing kanji is challenging.", "بالنسبة للمبتدئين، حفظ الكانجي أمر شاق.", "Pour les débutants, retenir les kanji est difficile.", "Für Anfänger ist das Kanji-Lernen anstrengend.", "Para principiantes, memorizar kanji es difícil.", "对初学者来说，记汉字很不容易。"),
                    "Shoshinsha ni totte, kanji o oboeru no wa taihen desu.")
            ),
            usageSituations = mt("Essays, self-introductions, opinions, and product usability reviews.", "المقالات والتعريف بالنفس والآراء وتقييم سهولة الاستخدام.", "Essais, présentations, avis.", "Aufsätze, Vorstellungen, Bewertungen.", "Ensayos, opiniones, reseñas.", "作文、自我介绍、表达观点及体验评价。"),
            commonMistakes = "Use 〜にとっての (not 〜にとって) when modifying a following noun: みんなにとっての目標.",
            exceptions = "Very formal business variant: 〜にとりまして.",
            similarPatterns = listOf("〜に対して", "〜について"),
            detailedComparison = "〜にとって = 'in someone's eyes / evaluation'. 〜に対して = action directed toward someone.",
            memoryTip = "Stand in their shoes (にとって) and judge how it feels!",
            exercise = exercise("「留学は、私（＿＿＿）人生を変える大きな出来事だった。」",
                listOf("にとって", "について", "によって", "に対して"), 0,
                mt("Express 'for me / from my standpoint' with 〜にとって.", "استخدم 〜にとって للتعبير عن (بالنسبة لي).", "Point de vue → にとって.", "Sichtweise → にとって.", "Perspectiva → にとって.", "表达“对我来说”用〜にとって。")),
            prerequisites = listOf("g_n3_021"),
            relatedIds = listOf("g_n3_028")
        ),
        lesson(
            id = "g_n3_028",
            orderIndex = 28,
            level = JlptLevel.N3,
            name = "〜として (As / In the Capacity Of)",
            structure = "Noun + として / としての + Noun",
            formation = "Attach として directly to a role, status, category, or identity noun",
            topic = "Role & Identity",
            meaning = mt(
                "As; in the role/capacity of; regarded as.",
                "بوصفه؛ بصفته؛ باعتباره.",
                "En tant que ; au titre de.",
                "Als; in der Funktion als.",
                "Como; en calidad de.",
                "作为……；以……的身份。"
            ),
            explanation = mt(
                "Defines the role, status, or category under which someone or something acts or is recognized. Add の when modifying a noun (教師としての責任).",
                "تحدّد الدور أو الصفة أو الفئة التي يتصرف بها الشخص أو يُعرف بها.",
                "Définit le rôle, le statut ou la catégorie d'action.",
                "Legt Rolle, Status oder Kategorie fest.",
                "Define el rol, estatus o categoría.",
                "用于标明某人或某物的身份、立场、资格或分类。"
            ),
            politeForm = "彼は通訳として会議に参加しました。",
            casualForm = "お土産としてお茶を買った。",
            positiveForm = "ここを集合場所として使いましょう。",
            negativeForm = "学生としてふさわしくない態度だ。",
            conjugations = listOf(
                conj("Role", "医師として働く", "医師として働く"),
                conj("Category", "観光地として有名", "観光地として有名"),
                conj("Noun mod.", "親としての役割", "親としての役割"),
                conj("Negative (zero)", "一人としていない", "一人としていない")
            ),
            examples = listOf(
                ex("京都は歴史的な観光地として世界中で有名です。", "京都[きょうと]は歴史的[れきしてき]な観光地[かんこうち]として世界中[せかいじゅう]で有名[ゆうめい]です。",
                    mt("Kyoto is famous worldwide as a historic tourist destination.", "كيوتو مشهورة عالمياً كوجهة سياحية تاريخية.", "Kyoto est célèbre dans le monde comme destination historique.", "Kyoto ist weltweit als historisches Reiseziel bekannt.", "Kioto es famoso mundialmente como destino turístico histórico.", "京都作为历史旅游胜地闻名世界。"),
                    "Kyōto wa rekishiteki na kankōchi toshite sekaijū de yūmei desu."),
                ex("大学を卒業して、エンジニアとして働いています。", "大学[だいがく]を卒業[そつぎょう]して、エンジニアとして働[はたら]いています。",
                    mt("After graduating from university, I am working as an engineer.", "بعد تخرجي من الجامعة أعمل كمهندس.", "Après l'université, je travaille en tant qu'ingénieur.", "Nach dem Studium arbeite ich als Ingenieur.", "Tras graduarme trabajo como ingeniero.", "大学毕业后，我作为工程师工作。"),
                    "Daigaku o sotsugyō shite, enjinia toshite hataraite imasu.")
            ),
            usageSituations = mt("Job titles, city descriptions, travel souvenirs, and defining criteria.", "المسميات الوظيفية ووصف المدن والهدايا وتحديد المعايير.", "Métiers, descriptions, critères.", "Berufe, Beschreibungen, Kriterien.", "Profesiones, descripciones, criterios.", "介绍职业身份、景点特色、用途定位。"),
            commonMistakes = "Use 〜としての before a noun (リーダーとしての責任), not bare 〜として.",
            exceptions = "Paired with 一…として + negative: 一日として忘れたことはない (not even a single day).",
            similarPatterns = listOf("〜にとって", "〜において"),
            detailedComparison = "〜として states objective role/status. 〜にとって states subjective standpoint/evaluation.",
            memoryTip = "として = 'in the hat/role of'!",
            exercise = exercise("「プロ（＿＿＿）、最後までベストを尽くします。」",
                listOf("として", "にとって", "について", "によって"), 0,
                mt("State your capacity/role as a professional → として.", "بيان الصفة والدور (بصفتي محترفاً) ← として.", "En tant que pro → として.", "In der Rolle als Profi → として.", "Como profesional → として.", "表示“作为职业选手”用として。")),
            prerequisites = listOf("g_n3_020"),
            relatedIds = listOf("g_n3_027")
        ),
        lesson(
            id = "g_n3_029",
            orderIndex = 29,
            level = JlptLevel.N3,
            name = "〜たびに (Whenever / Every Time)",
            structure = "V(dict.) / Noun + の + たびに",
            formation = "Attach たびに to dictionary-form verbs or Noun + の",
            topic = "Time & Frequency",
            meaning = mt(
                "Whenever; every time A happens, B also happens.",
                "كلما؛ في كل مرة يحدث فيها (أ) يحدث (ب).",
                "Chaque fois que ; à chaque fois que.",
                "Jedes Mal, wenn.",
                "Cada vez que; siempre que.",
                "每当……的时候；每次……都……。"
            ),
            explanation = mt(
                "Emphasizes a repeatable pairing: every single time event A occurs, event B reliably follows or changes step by step.",
                "تؤكد على تلازم حدثين: كلما وقع الحدث (أ) تلاه الحدث (ب) بانتظام.",
                "Souligne la répétition systématique : à chaque A correspond B.",
                "Betont die regelmäßige Wiederholung von A und B.",
                "Destaca que siempre que ocurre A se repite B.",
                "强调反复出现的联动关系：每当A发生，B也必定随之发生或变化。"
            ),
            politeForm = "この曲を聴くたびに、学生時代を思い出します。",
            casualForm = "会うたびに成長しているね。",
            positiveForm = "練習のたびに上手くなります。",
            negativeForm = "失敗するたびに、諦める必要はない。",
            conjugations = listOf(
                conj("Verb", "行くたびに", "行くたびに"),
                conj("Noun", "旅行のたびに", "旅行のたびに"),
                conj("With change", "読むたびに発見がある", "読むたびに発見がある"),
                conj("Kanji", "〜度に", "〜度に")
            ),
            examples = listOf(
                ex("京都に行くたびに、新しいお店を見付けます。", "京都[きょうと]に行[い]くたびに、新[あたら]しいお店[みせ]を見付[みつ]けます。",
                    mt("Every time I go to Kyoto, I discover a new shop.", "في كل مرة أذهب إلى كيوتو أكتشف متجراً جديداً.", "Chaque fois que je vais à Kyoto, je découvre une nouvelle boutique.", "Jedes Mal, wenn ich nach Kyoto gehe, entdecke ich ein neues Geschäft.", "Cada vez que voy a Kioto descubro una tienda nueva.", "每次去京都，我都会发现一家新店。"),
                    "Kyōto ni iku tabi ni, atarashii omise o mitsukemasu."),
                ex("試合のたびに、チームは強くなっている。", "試合[しあい]のたびに、チームは強[つよ]くなっている。",
                    mt("With every match, the team is getting stronger.", "مع كل مباراة يزداد الفريق قوة.", "À chaque match, l'équipe devient plus forte.", "Mit jedem Spiel wird das Team stärker.", "Con cada partido el equipo se hace más fuerte.", "每打一场比赛，球队都在变强。"),
                    "Shiai no tabi ni, chīmu wa tsuyoku natte iru.")
            ),
            usageSituations = mt("Nostalgia, skill progress, recurring habits, and travel reflections.", "الحنين للماضي وتطور المهارات والعادات المتكررة.", "Nostalgie, progrès, habitudes.", "Erinnerungen, Fortschritt, Gewohnheiten.", "Nostalgia, progreso, hábitos.", "怀旧、进步变化、反复习惯。"),
            commonMistakes = "Use the dictionary form (NEVER past た-form) before たびに.",
            exceptions = "Do not use for one-time or strictly inevitable natural laws (use 〜と instead for pressing a button).",
            similarPatterns = listOf("〜時", "〜と"),
            detailedComparison = "〜と handles instant mechanical triggers. 〜たびに focuses on repeated human experiences and gradual change.",
            memoryTip = "度 (tabi = count/occasion) + に = 'on every single occasion!'.",
            exercise = exercise("「この写真を（＿＿＿）、あの日の楽しさを思い出します。」",
                listOf("見るたびに", "見たたびに", "見てたびに", "見ればたびに"), 0,
                mt("Use dictionary form 見る + たびに.", "استخدم صيغة القاموس 見る + たびに.", "Forme dictionnaire 見る + たびに.", "Wörterbuchform 見る + たびに.", "Forma diccionario 見る + たびに.", "たびに前接动词辞书形：見るたびに。")),
            prerequisites = listOf("g_n5_032", "g_n4_016"),
            relatedIds = listOf("g_n3_022")
        ),
        lesson(
            id = "g_n3_030", orderIndex = 30, level = JlptLevel.N3,
            name = "〜に決まっている (Bound To / Definitely)",
            structure = "Plain form (N・な-Adj no だ) + に決まっている",
            formation = "Attach に決まっている directly to plain verbs, い-adj, な-adj stems, or nouns (polite: に決まっています).",
            topic = "Probability & Certainty",
            meaning = mt("is definitely / bound to be", "لا بد أن / مؤكد تماماً", "c'est certain que", "es ist bestimmt / sicher", "seguro que sí", "肯定是…… / 一定……"),
            explanation = mt("Expresses strong, subjective conviction based on common sense or emotion — often slightly more conversational and emotional than 〜に違いない.", "تعبر عن قناعة شخصية جازمة تستند إلى المنطق السليم أو العاطفة.", "Conviction forte et naturelle.", "Starke subjektive Überzeugung.", "Convicción fuerte y natural.", "基于常识或情绪的强烈断定，语气比に違いない更口语。"),
            politeForm = "おいしいに決まっています", casualForm = "おいしいに決まってる",
            positiveForm = "勝つに決まっている", negativeForm = "来ないに決まっている",
            conjugations = listOf(conj("Verb", "成功するに決まっています", "成功するに決まってる"), conj("Noun", "嘘に決まっています", "嘘に決まってる")),
            examples = listOf(
                ex("そんなに練習したんだから、合格するに決まっているよ。", "そんなに練習[れんしゅう]したんだから、合格[ごうかく]するに決[き]まっているよ。", mt("Since you practiced that much, you're bound to pass!", "بما أنك تدربت كثيراً فمن المؤكد أنك ستنجح!", "Vu ton entraînement, tu vas forcément réussir !", "Bei so viel Übung bestehst du sicher!", "Con tanta práctica, seguro que apruebas.", "你练了那么多，肯定能通过的！")),
                ex("そんな安い話、嘘に決まっている。", "そんな安[やす]い話[はなし]、嘘[うそ]に決[き]まっている。", mt("A deal that cheap has to be a lie.", "عرض بهذا الرخص لا بد أنه كذب.", "Une telle offre est sûrement fausse.", "So ein billiges Angebot ist bestimmt gelogen.", "Eso tan barato seguro es mentira.", "那么便宜的事肯定是骗人的。"))
            ),
            usageSituations = mt("Encouraging friends, expressing confident common-sense guesses.", "تشجيع الأصدقاء والتوقع الواثق.", "Encourager, affirmer.", "Ermutigen, sicher vermuten.", "Animar, suponer con certeza.", "鼓励朋友或表示当然如此。"),
            commonMistakes = "Never insert だ before に決まっている (*嘘だに決まっている×).",
            exceptions = "In casual speech ている often contracts to てる.",
            similarPatterns = listOf("〜に違いない", "〜はずだ"),
            detailedComparison = "はずだ leans on objective proof; に違いない is formal deduction; に決まっている is passionate everyday certainty.",
            memoryTip = "Already decided (決まっている) in the universe!",
            exercise = exercise("It's raining heavily, so the game is definitely canceled: 雨だから試合は（　）に決まっている。", listOf("中止", "中止だ", "中止な", "中止の"), 0, mt("Nouns attach directly without だ/な/の.", "تتصل الأسماء مباشرة بدون だ أو な أو の.", "Le nom s'attache directement.", "Nomen direkt ohne だ.", "Sustantivo directo.", "名词直接接に決まっている，不加だ/な/の。")),
            prerequisites = listOf("g_n3_003", "g_n3_004"),
            relatedIds = listOf("g_n3_004")
        ),
        lesson(
            id = "g_n3_031", orderIndex = 31, level = JlptLevel.N3,
            name = "〜にわたって (Throughout / Spanning)",
            structure = "N (time / space / count) + にわたって / にわたる N",
            formation = "Attach にわたって before a verb/clause, or にわたる before a noun.",
            topic = "Scope & Duration",
            meaning = mt("over / throughout / spanning", "على مدى / طوال / عبر", "tout au long de / sur", "über ... hinweg", "a lo largo de", "长达…… / 遍及……"),
            explanation = mt("Highlights the impressive breadth or continuous span of time, distance, or categories involved in an event.", "تبرز اتساع النطاق أو طول المدة الزمنية أو المساحة التي يغطيها حدث ما.", "Souligne l'ampleur d'une durée ou d'un espace.", "Betont die Länge oder Breite einer Zeit-/Raumspanne.", "Destaca la extensión o duración.", "强调时间、空间、范围或数量之长之广。"),
            politeForm = "三日間にわたって開催されました", casualForm = "三日間にわたって開かれた",
            positiveForm = "全国にわたる調査", negativeForm = "N/A",
            conjugations = listOf(conj("Clause", "十年間にわたって研究した", "広範囲にわたって"), conj("Modifier", "三時間にわたる会議", "全国にわたる放送")),
            examples = listOf(
                ex("その祭りは三日間にわたって行われた。", "その祭[まつ]りは三日間[みっかかん]にわたって行[おこな]われた。", mt("The festival was held over three days.", "أقيم المهرجان على مدى ثلاثة أيام.", "Le festival s'est déroulé sur trois jours.", "Das Fest fand über drei Tage hinweg statt.", "El festival duró tres días.", "那个节庆活动连续举办了三天。")),
                ex("長年にわたる努力がようやく実を結んだ。", "長年[ながねん]にわたる努力[どりょく]がようやく実[み]を結[むす]んだ。", mt("Years of sustained effort finally bore fruit.", "أثمرت سنوات طويلة من الجهد أخيراً.", "Des années d'efforts ont enfin porté leurs fruits.", "Jahrelange Mühe trug endlich Früchte.", "Años de esfuerzo por fin dieron frutos.", "多年的努力终于结出了硕果。"))
            ),
            usageSituations = mt("News reports, biographies, academic summaries, weather advisories.", "الأخبار والسير والتقارير العلمية.", "Actualités, résumés.", "Nachrichten, Berichte.", "Noticias, informes.", "新闻报道、总结报告、持续时间说明。"),
            commonMistakes = "Use にわたる (not にわたって) when directly modifying a noun.",
            exceptions = "Short spans usually use 間 or 中 instead of にわたって.",
            similarPatterns = listOf("〜を通じて", "〜にかけて"),
            detailedComparison = "にわたって stresses the entire unbroken span; にかけて stresses a fuzzy start-to-end window.",
            memoryTip = "渡る (cross over) spans the whole bridge from end to end!",
            exercise = exercise("The research lasted over ten years: 十年（　）研究を続けた。", listOf("にわたる", "にわたって", "にかけて", "によって"), 0, mt("Directly modifying the noun 研究 takes にわたる.", "قبل الاسم مباشرة نستخدم にわたる.", "Devant un nom : にわたる.", "Vor Nomen: にわたる.", "Antes de sustantivo: にわたる.", "直接修饰名词研究用にわたる。")),
            prerequisites = listOf("g_n5_029", "g_n3_020"),
            relatedIds = listOf("g_n3_020")
        ),
        lesson(
            id = "g_n3_032", orderIndex = 32, level = JlptLevel.N3,
            name = "〜さえ〜ば (If Only / As Long As)",
            structure = "N + さえ + V(ば) / V(ます-stem) + さえすれば",
            formation = "Mark the single essential condition with さえ, then put the following predicate into conditional ば-form.",
            topic = "Conditions",
            meaning = mt("if only / as long as", "فقط لو / طالما أن", "pourvu que / il suffit que", "solange nur / wenn nur", "con tal de que / si solo", "只要……就……"),
            explanation = mt("Pinpoints the ONE indispensable requirement needed for a desired outcome: nothing else matters if that condition is met.", "تحدد الشرط الوحيد الكافي لتحقيق النتيجة المنشودة.", "Isole la condition unique suffisante.", "Hebt die eine entscheidende Bedingung hervor.", "Marca la única condición necesaria.", "突出唯一必备条件：只要满足这一条，其余都不在话下。"),
            politeForm = "時間さえあれば行けます", casualForm = "時間さえあれば行ける",
            positiveForm = "健康でありさえすればいい", negativeForm = "無理さえしなければ大丈夫",
            conjugations = listOf(conj("Noun", "お金さえあれば", "やる気さえあれば"), conj("Verb", "努力しさえすれば", "練習しさえすれば")),
            examples = listOf(
                ex("毎日少しずつ練習しさえすれば、必ず上達します。", "毎日[まいにち]少[すこ]しずつ練習[れんしゅう]しさえすれば、必[かなら]ず上達[じょうたつ]します。", mt("As long as you practice a little every day, you will definitely improve.", "طالما تتدرب قليلاً كل يوم، فستتقدم حتماً.", "Pourvu que vous pratiquiez chaque jour, vous progresserez.", "Solange Sie täglich üben, verbessern Sie sich sicher.", "Con que practiques cada día, mejorarás.", "只要每天坚持练习一点，就一定会进步。")),
                ex("健康でありさえすれば、他に何もいりません。", "健康[けんこう]でありさえすれば、他[ほか]に何[なに]もいりません。", mt("As long as I have my health, I need nothing else.", "طالما أنني بصحة جيدة لا أحتاج لشيء آخر.", "Tant que j'ai la santé, je n'ai besoin de rien d'autre.", "Solange ich gesund bin, brauche ich nichts weiter.", "Mientras tenga salud, no necesito nada más.", "只要身体健康，别的什么都不要。"))
            ),
            usageSituations = mt("Setting minimum criteria, offering encouragement, expressing priorities.", "وضع الحد الأدنى والتشجيع وترتيب الأولويات.", "Critère minimal, priorité.", "Mindestbedingung.", "Prioridad mínima.", "强调唯一核心条件。"),
            commonMistakes = "Don't forget the conditional ば/なら ending after さえ.",
            exceptions = "With い-adj: 安くさえあれば; な-adj/N: 静かでさえあれば.",
            similarPatterns = listOf("〜ば", "〜だけ"),
            detailedComparison = "Simple 〜ば states a condition neutrally; 〜さえ〜ば emphasizes it is the sole condition required.",
            memoryTip = "さえ zooms a spotlight onto the ONE requirement.",
            exercise = exercise("As long as there is time, I want to go: 時間（　）あれば行きたいです。", listOf("さえ", "しか", "だけ", "まで"), 0, mt("Pair さえ with 〜ば for 'as long as'.", "اقتران さえ بـ 〜ば يعطي معنى «طالما أن».", "さえ + 〜ば = pourvu que.", "さえ + 〜ば = solange nur.", "さえ + 〜ば = con tal de que.", "固定搭配さえ〜ば。")),
            prerequisites = listOf("g_n4_015"),
            relatedIds = listOf("g_n4_015", "g_n3_022")
        ),
        lesson(
            id = "g_n3_033", orderIndex = 33, level = JlptLevel.N3,
            name = "〜てたまらない (Unbearably / Dying To)",
            structure = "Adj(て-form) / V(て-form) + たまらない",
            formation = "Attach たまらない (polite: たまりません) to the て-form of feelings, bodily sensations, or 〜たい desires.",
            topic = "Emotions & Degree",
            meaning = mt("unbearably / terribly / dying to", "لا يُطاق / بشدة لا تُوصف", "terriblement / insupportablement", "unerträglich / unbändig", "insoportablemente / morir por", "……得受不了；非常想……"),
            explanation = mt("Expresses an overwhelming natural emotion or physical urge that the speaker simply cannot hold back (usually first-person).", "تعبّر عن شعور أو رغبة جارفة لا يستطيع المتكلم كبحها.", "Émotion ou sensation irrépressible.", "Überwältigendes Gefühl oder Verlangen.", "Sensación abrumadora.", "表示难以忍受的强烈感情、生理感觉或迫切愿望。"),
            politeForm = "会いたくてたまりません", casualForm = "会いたくてたまらない",
            positiveForm = "眠くてたまらない", negativeForm = "N/A",
            conjugations = listOf(conj("い-Adj", "暑くてたまらない", "嬉しくてたまらない"), conj("な-Adj", "残念でたまらない", "心配でたまらない"), conj("Desire", "行きたくてたまらない", "食べたくてたまらない")),
            examples = listOf(
                ex("試験に受かって、嬉しくてたまらない。", "試験[しけん]に受[う]かって、嬉[うれ]しくてたまらない。", mt("I passed the exam and I'm unbelievably happy!", "نجحت في الاختبار وأنا سعيد إلى أبعد حد!", "J'ai réussi et je suis fou de joie !", "Ich habe bestanden und bin überglücklich!", "Aprobé y estoy feliz a más no poder.", "考试通过了，高兴得不得了！")),
                ex("家族に会いたくてたまりません。", "家族[かぞく]に会[あ]いたくてたまりません。", mt("I'm dying to see my family.", "أشتاق لرؤية عائلتي بشدة لا توصف.", "J'ai terriblement hâte de revoir ma famille.", "Ich vermisse meine Familie wahnsinnig.", "Me muero por ver a mi familia.", "我想见家人想得受不了。"))
            ),
            usageSituations = mt("Strong first-person feelings, cravings, longing, heat/cold/exhaustion.", "المشاعر الشخصية القوية والشوق والإرهاق.", "Émotions fortes, envie.", "Starke Gefühle.", "Emociones intensas.", "表达极度开心、担心、想念或冷热困倦。"),
            commonMistakes = "Avoid describing third-person feelings directly unless quoting or adding 〜ようだ / 〜そうだ.",
            exceptions = "Slightly softer cousin: 〜てしかたがない.",
            similarPatterns = listOf("〜てしかたがない", "〜すぎる"),
            detailedComparison = "〜すぎる judges something negatively as excessive; 〜てたまらない captures raw personal overwhelm.",
            memoryTip = "たまらない = cannot endure/contain it anymore!",
            exercise = exercise("I'm so sleepy I can't stand it: 今日は（　）たまらない。", listOf("眠くて", "眠いで", "眠かった", "眠いなら"), 0, mt("い-adjective 眠い converts to て-form 眠くて.", "صفة い تتحول إلى 眠くて.", "Adjectif い → 眠くて.", "い-Adjektiv → 眠くて.", "Adjetivo い → 眠くて.", "い形容词接たまらない需用て形眠くて。")),
            prerequisites = listOf("g_n5_015", "g_n5_022"),
            relatedIds = listOf("g_n5_030")
        )
    )
}
