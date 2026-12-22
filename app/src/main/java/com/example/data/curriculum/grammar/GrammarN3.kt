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
        )
    )
}
