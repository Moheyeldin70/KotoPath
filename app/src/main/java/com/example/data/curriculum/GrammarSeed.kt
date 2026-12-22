package com.example.data.curriculum

import com.example.domain.ConjugationRow
import com.example.domain.ExampleSentence
import com.example.domain.GrammarExercise
import com.example.domain.GrammarLesson
import com.example.domain.JlptLevel
import com.example.domain.MultiText

object GrammarSeed {

    private fun mt(en: String, ar: String, fr: String, de: String, es: String, zh: String) =
        MultiText(en, ar, fr, de, es, zh)

    val lessons: List<GrammarLesson> = listOf(
        GrammarLesson(
            id = "g_n5_001", name = "〜ている", structure = "Verb て-form + いる",
            formation = "V(て) + いる / います", jlptLevel = JlptLevel.N5, topic = "Aspect",
            meaning = mt("ongoing action or resultant state", "فعل مستمر أو حالة ناتجة", "action en cours ou état résultant", "laufende Handlung oder Zustand", "acción continua o estado", "正在进行 / 状态持续"),
            explanation = mt(
                "Marks either an action happening right now (e.g., 食べている = is eating) or a completed change whose state persists (e.g., 結婚している = is married, 知っている = knows).",
                "يُستخدم للدلالة على حدث مستمر الآن أو حالة ناتجة عن حدث سابق ما زالت قائمة (مثل 結婚している = متزوج).",
                "Indique une action en cours ou un état résultant qui perdure.",
                "Drückt laufende Handlungen oder anhaltende Zustände aus.",
                "Indica acción en curso o estado resultante persistente.",
                "表示正在进行的动作，或动作完成后持续的状态（如結婚している）。"
            ),
            politeForm = "食べています", casualForm = "食べている (colloq. 食べてる)",
            positiveForm = "ている / ています", negativeForm = "ていない / ていません",
            conjugations = listOf(
                ConjugationRow("Present", "食べています", "食べている"),
                ConjugationRow("Negative", "食べていません", "食べていない"),
                ConjugationRow("Past", "食べていました", "食べていた"),
                ConjugationRow("Past Neg.", "食べていませんでした", "食べていなかった")
            ),
            examples = listOf(
                ExampleSentence("今、音楽を聞いています。", "今[いま]、音楽[おんがく]を聞[き]いています。", "Ima, ongaku o kiite imasu.",
                    mt("I am listening to music right now.", "أستمع إلى الموسيقى الآن.", "J'écoute de la musique.", "Ich höre gerade Musik.", "Estoy escuchando música.", "我现在正在听音乐。")),
                ExampleSentence("窓が開いています。", "窓[まど]が開[あ]いています。", "Mado ga aite imasu.",
                    mt("The window is open (resultant state).", "النافذة مفتوحة.", "La fenêtre est ouverte.", "Das Fenster steht offen.", "La ventana está abierta.", "窗户开着（状态）。"))
            ),
            usageSituations = mt("Action verbs → progressive. Instant change verbs (死ぬ, 着る, 知る, 結婚する) → resultant state.", "أفعال الحركة تعني استمرارية، وأفعال التغيير اللحظي تعني حالة قائمة.", "Verbes d'action = progressif ; changement = état.", "Handlungsverben = Verlauf; Zustandswechsel = Ergebnis.", "Verbos de acción = continuo; cambio = estado.", "持续动词表进行，瞬间动词表结果状态。"),
            commonMistakes = "Saying *知ります for 'I know' instead of 知っています.",
            exceptions = "Negative of 知っている is 知らない (NOT *知っていない).",
            similarPatterns = listOf("〜てある", "〜ておく"),
            memoryTip = "Ask: 'Is it a movie (ongoing) or a snapshot (state left behind)?'",
            timelineNote = "Action: [=== NOW ===]   |   State: [change ●] ----> NOW",
            exercise = GrammarExercise(
                "田中さんを知っていますか。 — いいえ、（＿＿＿）。",
                listOf("知っていません", "知りません", "知りました", "知っています"), 1,
                mt("The natural negative of 知っている is 知りません / 知らない.", "النفي الطبيعي لـ 知っている هو 知りません.", "La négation naturelle est 知りません.", "Die korrekte Verneinung ist 知りません.", "La negación natural es 知りません.", "知っている的自然否定是知りません。")
            )
        ),
        GrammarLesson(
            id = "g_n5_002", name = "〜たい", structure = "Verb ます-stem + たい",
            formation = "V(ます-stem) + たい", jlptLevel = JlptLevel.N5, topic = "Desire",
            meaning = mt("want to do (speaker's own desire)", "أريد أن أفعل", "avoir envie de faire", "etwas tun wollen", "querer hacer", "想做某事"),
            explanation = mt(
                "Expresses the speaker's personal desire (or asks the listener directly). Conjugates just like an i-adjective. For third persons, use 〜たがっている.",
                "يعبر عن رغبة المتكلم الشخصية ويُصرّف كصفة い. للغائب نستخدم 〜たがっている.",
                "Exprime le désir du locuteur (se conjugue comme un adjectif en -i).",
                "Drückt den eigenen Wunsch aus (wie ein i-Adjektiv konjugiert).",
                "Expresa el deseo del hablante (como adjetivo -i).",
                "表达说话人自己的愿望，按い形容词变形。"
            ),
            politeForm = "行きたいです", casualForm = "行きたい",
            positiveForm = "たい", negativeForm = "たくない",
            conjugations = listOf(
                ConjugationRow("Present", "行きたいです", "行きたい"),
                ConjugationRow("Negative", "行きたくないです", "行きたくない"),
                ConjugationRow("Past", "行きたかったです", "行きたかった")
            ),
            examples = listOf(
                ExampleSentence("いつか京都に住みたいです。", "いつか京都[きょうと]に住[す]みたいです。", "Itsuka Kyōto ni sumitai desu.",
                    mt("I want to live in Kyoto someday.", "أريد العيش في كيوتو يوماً ما.", "Je veux vivre à Kyoto un jour.", "Ich möchte eines Tages in Kyoto leben.", "Quiero vivir en Kioto algún día.", "我想有一天住在京都。"))
            ),
            usageSituations = mt("1st person statements and 2nd person questions only.", "للمتكلم أو سؤال المخاطب مباشرة فقط.", "1re personne ou questions directes.", "1. Person oder direkte Fragen.", "1ª persona o preguntas directas.", "多用于第一人称陈述或第二人称提问。"),
            commonMistakes = "Saying *彼は行きたいです instead of 彼は行きたがっています.",
            exceptions = "Both を and が can mark the object of 〜たい (寿司を食べたい / 寿司が食べたい).",
            similarPatterns = listOf("〜ほしい", "〜たがる"),
            memoryTip = "Connect 'tie' — what you tie your heart to doing!",
            timelineNote = "Present desire ----> Future action",
            exercise = GrammarExercise(
                "姉はフランスへ（＿＿＿）と言っています。",
                listOf("行きたい", "行くたい", "行きほしい", "行くほしい"), 0,
                mt("Inside direct quotes (〜と言っている), the speaker's 〜たい is preserved.", "داخل الاقتباس المباشر تبقى 〜たい كما هي.", "Dans une citation directe, 〜たい reste intact.", "In direkter Rede bleibt 〜たい erhalten.", "En cita directa se mantiene 〜たい.", "直接引语中保留说话人的〜たい。")
            )
        ),
        GrammarLesson(
            id = "g_n4_001", name = "〜ようにする", structure = "Verb dictionary / ない form + ようにする",
            formation = "V(辞書形 / ない形) + ようにする", jlptLevel = JlptLevel.N4, topic = "Habits",
            meaning = mt("make an effort to; make a habit of", "يحاول جاهداً أن؛ يحرص على", "s'efforcer de", "sich bemühen zu", "esforzarse por", "尽量做到；养成习惯"),
            explanation = mt(
                "Shows conscious, ongoing effort toward a behavior or habit. With 〜ようにしている, it expresses an established routine.",
                "يدل على جهد واعٍ ومستمر لتكوين عادة. وصيغة 〜ようにしている تدل على عادة راسخة.",
                "Montre un effort conscient et régulier vers une habitude.",
                "Zeigt bewusste Anstrengung für eine Gewohnheit.",
                "Muestra esfuerzo consciente para crear un hábito.",
                "表示有意识地努力做到；〜ようにしている表示已成为习惯。"
            ),
            politeForm = "運動するようにしています", casualForm = "運動するようにしてる",
            positiveForm = "ようにする", negativeForm = "ないようにする",
            conjugations = listOf(
                ConjugationRow("Effort", "食べるようにします", "食べるようにする"),
                ConjugationRow("Habit", "食べるようにしています", "食べるようにしている"),
                ConjugationRow("Avoidance", "食べないようにしています", "食べないようにしている")
            ),
            examples = listOf(
                ExampleSentence("毎日少しは漢字を書くようにしています。", "毎日[まいにち]少[すこ]しは漢字[かんじ]を書[か]くようにしています。", "Mainichi sukoshi wa kanji o kaku yō ni shite imasu.",
                    mt("I make a habit of writing a little kanji every day.", "أحرص على كتابة بعض الكانجي يومياً.", "Je m'efforce d'écrire quelques kanji chaque jour.", "Ich schreibe täglich ein paar Kanji.", "Procuro escribir algo de kanji cada día.", "我尽量每天都写点汉字。"))
            ),
            usageSituations = mt("New Year's resolutions, health advice, study routines.", "القرارات الشخصية والنصائح الصحية وعادات الدراسة.", "Résolutions, santé, routine d'étude.", "Vorsätze, Gesundheit, Lerngewohnheiten.", "Propósitos, salud, rutinas.", "用于个人目标、健康习惯、学习计划。"),
            commonMistakes = "Confusing 〜ようにする (ongoing effort) with 〜ことにする (one-time decision).",
            exceptions = "Use potential verb form with ようになる (came to be able to), NOT ようにする.",
            similarPatterns = listOf("〜ことにする", "〜ようになる"),
            memoryTip = "Like aiming your compass toward the direction you want to live.",
            exercise = GrammarExercise(
                "寝る前にスマホを見（＿＿＿）にしています。",
                listOf("ないよう", "るよう", "たよう", "ないこと"), 0,
                mt("V(ない) + ようにする means making an effort NOT to do something.", "صيغة النفي V(ない) + ようにする تعني الحرص على تجنب الفعل.", "V(ない) + ようにする = éviter de faire.", "V(ない) + ようにする = sich bemühen, es zu lassen.", "V(ない) + ようにする = procurar no hacerlo.", "Vない＋ようにする表示尽量不做某事。")
            )
        ),
        GrammarLesson(
            id = "g_n4_002", name = "〜ておく", structure = "Verb て-form + おく",
            formation = "V(て) + おく (colloq. とく)", jlptLevel = JlptLevel.N4, topic = "Preparation",
            meaning = mt("do something in advance; leave as is", "يفعل مسبقاً؛ يترك على حاله", "faire à l'avance; laisser tel quel", "im Voraus tun", "hacer de antemano", "提前做好；保持原样"),
            explanation = mt(
                "Indicates performing an action in preparation for the future (予約しておく) or deliberately leaving a state unchanged (開けておく).",
                "يدل على إنجاز فعل مسبقاً استعداداً للمستقبل أو ترك شيء على حاله عن قصد.",
                "Action effectuée par anticipation ou état laissé tel quel.",
                "Handlung zur Vorbereitung oder bewusstes Belassen.",
                "Acción hecha con anticipación o dejar algo así.",
                "表示为将来提前准备，或刻意保持当前状态。"
            ),
            politeForm = "準備しておきます", casualForm = "準備しとく",
            positiveForm = "ておく", negativeForm = "ておかない / ないでおく",
            conjugations = listOf(
                ConjugationRow("Polite", "調べておきます", "調べておく"),
                ConjugationRow("Colloquial", "調べときます", "調べとく"),
                ConjugationRow("Leave undone", "買わないでおきます", "買わないでおく")
            ),
            examples = listOf(
                ExampleSentence("ホテルは早めに予約しておいた方がいいですよ。", "ホテルは早[はや]めに予約[よやく]しておいた方[ほう]がいいですよ。", "Hoteru wa hayame ni yoyaku shite oita hō ga ii desu yo.",
                    mt("You'd better book the hotel early in advance.", "من الأفضل حجز الفندق مبكراً.", "Il vaut mieux réserver l'hôtel à l'avance.", "Buche das Hotel lieber frühzeitig.", "Mejor reserva el hotel con antelación.", "最好提前把酒店订好。"))
            ),
            usageSituations = mt("Travel planning, work handoffs, leaving doors/lights on.", "التخطيط للسفر وتجهيز العمل.", "Voyage, préparation de réunion.", "Reiseplanung, Arbeitsvorbereitung.", "Viajes, preparación.", "旅行、会议准备、保留状态。"),
            commonMistakes = "Using 〜てある when emphasizing the action itself (ておく = do it; てある = it is already done).",
            exceptions = "In casual speech, ておく contracts to とく and でおく to どく.",
            similarPatterns = listOf("〜てある"),
            memoryTip = "Think of おく (put) — 'do it and put it ready for later'.",
            exercise = GrammarExercise(
                "お客さんが来るから、部屋を掃除し（＿＿＿）。",
                listOf("ておこう", "てあろう", "てみよう", "ていこう"), 0,
                mt("ておこう expresses 'let's clean in advance' for the incoming guest.", "ておこう تعبر عن التنظيف مسبقاً لقدوم الضيف.", "ておこう exprime la préparation préalable.", "ておこう = im Voraus aufräumen.", "ておこう = limpiar de antemano.", "ておこう表示提前打扫好。")
            )
        ),
        GrammarLesson(
            id = "g_n3_001", name = "〜わけにはいかない", structure = "Verb dictionary / ない + わけにはいかない",
            formation = "V(辞書形 / ない) + わけにはいかない", jlptLevel = JlptLevel.N3, topic = "Modality",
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
            positiveForm = "わけにはいかない", negativeForm = "ないわけにはいかない",
            conjugations = listOf(
                ConjugationRow("Cannot do", "行くわけにはいかない", "行けないわけではない"),
                ConjugationRow("Must do", "行かないわけにはいかない", "行かざるを得ない")
            ),
            examples = listOf(
                ExampleSentence("大切なプレゼンがあるので、今日は遅刻するわけにはいかない。", "大切[たいせつ]なプレゼンがあるので、今日[きょう]は遅刻[ちこく]するわけにはいかない。", "Taisetsu na purezen ga aru no de, kyō wa chikoku suru wake ni wa ikanai.",
                    mt("I have an important presentation, so I can't afford to be late today.", "لدي عرض مهم اليوم لذا لا يمكنني التأخر.", "J'ai une présentation importante, impossible d'être en retard.", "Ich habe eine wichtige Präsentation und kann nicht zu spät kommen.", "Tengo una presentación clave, no puedo llegar tarde.", "今天有重要演示，绝不能迟到。"))
            ),
            usageSituations = mt("Obligations, professional responsibility, strong commitments.", "الالتزامات المهنية والاجتماعية.", "Obligations professionnelles.", "Berufliche Pflichten.", "Responsabilidades.", "职场责任、社会约束。"),
            commonMistakes = "Confusing with 〜わけではない (does not necessarily mean).",
            exceptions = "Can soften with 〜も (行くわけにもいかない).",
            similarPatterns = listOf("〜ざるを得ない", "〜わけではない"),
            memoryTip = "'It cannot go (いかない) in the direction of that reason (わけ).'",
            exercise = GrammarExercise(
                "お世話になった先生の頼みだから、（＿＿＿）。",
                listOf("断るわけにはいかない", "断るわけではない", "断ってもかまわない", "断るはずがない"), 0,
                mt("Social gratitude prevents refusing the teacher's request.", "الامتنان يمنعك من رفض طلب الأستاذ.", "La reconnaissance empêche de refuser.", "Aus Dankbarkeit kann man nicht ablehnen.", "Por gratitud no se puede rechazar.", "出于情理不能拒绝恩师的请求。")
            )
        ),
        GrammarLesson(
            id = "g_n2_001", name = "〜にもかかわらず", structure = "Noun / Na-adj / Plain clause + にもかかわらず",
            formation = "N / な形容詞(である) / V普通形 + にもかかわらず", jlptLevel = JlptLevel.N2, topic = "Contrast",
            meaning = mt("despite; in spite of", "على الرغم من", "malgré; bien que", "trotz; obwohl", "a pesar de", "尽管；虽然"),
            explanation = mt(
                "A formal concessive connector highlighting a surprising outcome that contradicts expectations.",
                "رابط رسمي للتضاد يُبرز نتيجة مفاجئة تخالف التوقعات.",
                "Connecteur formel marquant une opposition forte.",
                "Formelle Konjunktion für starken Gegensatz.",
                "Conector formal de contraste fuerte.",
                "书面语转折表达，强调与预期相反的意外结果。"
            ),
            politeForm = "雨にもかかわらず開催しました", casualForm = "雨にもかかわらずやった",
            positiveForm = "にもかかわらず", negativeForm = "N/A",
            conjugations = listOf(
                ConjugationRow("With Noun", "悪天候にもかかわらず", "雨にもかかわらず"),
                ConjugationRow("With Verb", "反対されたにもかかわらず", "反対したにもかかわらず")
            ),
            examples = listOf(
                ExampleSentence("激しい雨にもかかわらず、多くの人が会場に駆けつけた。", "激[はげ]しい雨[あめ]にもかかわらず、多[おお]くの人[ひと]が会場[かいじょう]に駆[か]けつけた。", "Hageshii ame ni mo kakawarazu, ōku no hito ga kaijō ni kaketsuketa.",
                    mt("Despite the heavy rain, many people rushed to the venue.", "على الرغم من المطر الغزير، هرع الكثيرون إلى المكان.", "Malgré la forte pluie, beaucoup sont venus.", "Trotz starken Regens kamen viele Gäste.", "Pese a la lluvia intensa, acudió mucha gente.", "尽管下着大雨，许多人还是赶到了会场。"))
            ),
            usageSituations = mt("Essays, journalism, speeches, formal emails.", "المقالات والخطابات والتقارير الرسمية.", "Essais, presse, discours.", "Aufsätze, Berichte, Reden.", "Ensayos, prensa.", "论文、新闻、正式发言。"),
            commonMistakes = "Adding な after nouns (say 雨にもかかわらず, NOT *雨なにもかかわらず).",
            exceptions = "Na-adjectives take な/である or bare stem (不便にもかかわらず).",
            similarPatterns = listOf("〜のに", "〜ものの"),
            memoryTip = "'Without being held back/concerned (かかわる) by it.'",
            exercise = GrammarExercise(
                "疲れている（＿＿＿）、彼は最後まで笑顔を絶やさなかった。",
                listOf("にもかかわらず", "にしたがって", "おかげで", "をもとに"), 0,
                mt("Despite being tired, he kept smiling.", "رغم التعب لم تفارق الابتسامة وجهه.", "Malgré sa fatigue, il souriait.", "Trotz Müdigkeit lächelte er.", "Pese al cansancio, sonrió.", "尽管很累，他依然保持微笑。")
            )
        ),
        GrammarLesson(
            id = "g_n1_001", name = "〜を余儀なくされる", structure = "Noun + を余儀なくされる",
            formation = "N(action/change) + を余儀なくされる", jlptLevel = JlptLevel.N1, topic = "Formal",
            meaning = mt("to be forced into (an unavoidable action)", "يُجبر على", "être contraint à", "zu etwas gezwungen werden", "verse forzado a", "被迫做出"),
            explanation = mt(
                "High-register expression for unavoidable decisions imposed by external disasters, regulations, or crises.",
                "تعبير رسمي رفيع للقرارات الإجبارية التي تفرضها ظروف قاهرة.",
                "Expression soutenue pour une contrainte extérieure inévitable.",
                "Gehobener Ausdruck für unvermeidbaren Zwang.",
                "Expresión formal para algo inevitable.",
                "用于不可抗拒的外部因素导致被迫采取行动。"
            ),
            politeForm = "中止を余儀なくされました", casualForm = "中止を余儀なくされた",
            positiveForm = "を余儀なくされる", negativeForm = "N/A",
            conjugations = listOf(
                ConjugationRow("Passive", "撤退を余儀なくされる", "変更を余儀なくされた"),
                ConjugationRow("Active", "変更を余儀なくさせる", "中止を余儀なくさせた")
            ),
            examples = listOf(
                ExampleSentence("予算削減により、計画の見直しを余儀なくされた。", "予算削減[よさんさくげん]により、計画[けいかく]の見直[みなお]しを余儀[よぎ]なくされた。", "Yosan sakugen ni yori, keikaku no minaoshi o yogi naku sareta.",
                    mt("Budget cuts forced a revision of the plan.", "أدت تخفيضات الميزانية إلى فرض مراجعة الخطة.", "Les coupes budgétaires ont forcé la révision du plan.", "Budgetkürzungen erzwangen eine Überarbeitung.", "Los recortes obligaron a revisar el plan.", "由于削减预算，计划被迫重新调整。"))
            ),
            usageSituations = mt("Business news, historical narratives, official statements.", "أخبار الأعمال والبيانات الرسمية.", "Actualités économiques, communiqués.", "Wirtschaftsnachrichten.", "Noticias formales.", "新闻报道、正式声明。"),
            commonMistakes = "Attaching directly to a verb instead of a noun (use 中止を, not *中止するを).",
            exceptions = "Often paired with ～により / ～のため.",
            similarPatterns = listOf("〜ざるを得ない", "〜強いられる"),
            memoryTip = "There is zero 'extra option' (余儀なし).",
            exercise = GrammarExercise(
                "台風の接近により、多くの便が欠航（＿＿＿）。",
                listOf("を余儀なくされた", "に相違ない", "がてら", "かたがた"), 0,
                mt("Flights were forced to cancel due to the typhoon.", "أُجبرت الرحلات على الإلغاء بسبب الإعصار.", "Les vols ont dû être annulés.", "Flüge mussten gestrichen werden.", "Los vuelos se cancelaron forzosamente.", "受台风影响，众多航班被迫取消。")
            )
        ),
        GrammarLesson(
            id = "g_n1p_001", name = "〜んばかりに", structure = "Verb ない-stem + んばかりに",
            formation = "V(ない-stem) + んばかりだ / に / の (する → せんばかり)", jlptLevel = JlptLevel.BEYOND_N1, topic = "Literary",
            meaning = mt("as if about to; bursting with", "يكاد أن؛ كما لو كان على وشك", "comme sur le point de", "geradezu als ob", "como a punto de", "简直就要……似的"),
            explanation = mt(
                "Vivid literary expression describing intensity so extreme that an action seems on the brink of happening (e.g., 溢れんばかり = brimming over).",
                "تعبير أدبي بليغ يصف شدة المشهد كأن الفعل على وشك الوقوع.",
                "Expression littéraire vive pour une intensité extrême.",
                "Literarischer Ausdruck für höchste Intensität.",
                "Expresión literaria vívida.",
                "文学修辞，形容程度极深、仿佛马上就要发生某事。"
            ),
            politeForm = "泣かんばかりの様子でした", casualForm = "泣かんばかりだ",
            positiveForm = "んばかりに", negativeForm = "N/A",
            conjugations = listOf(
                ConjugationRow("Adverbial", "割れんばかりに拍手した", "溢れんばかりに注ぐ"),
                ConjugationRow("Modifier", "溢れんばかりの笑顔", "泣かんばかりの表情")
            ),
            examples = listOf(
                ExampleSentence("会場は割れんばかりの拍手に包まれた。", "会場[かいじょう]は割[わ]れんばかりの拍手[はくしゅ]に包[つつ]まれた。", "Kaijō wa waren bakari no hakushu ni tsutsumareta.",
                    mt("The hall was enveloped in applause so thunderous it felt ready to shatter the walls.", "عمّت القاعة موجة تصفيق مدوّية كأنها تكاد تصدّع الجدران.", "La salle fut remplie d'applaudissements à tout rompre.", "Der Saal bebte vor tosendem Applaus.", "La sala estalló en aplausos ensordecedores.", "会场响起了仿佛要震裂屋顶的掌声。"))
            ),
            usageSituations = mt("Novels, speeches, evocative essays, sports commentary.", "الروايات والخطب البليغة.", "Romans, discours.", "Romane, Reden.", "Novelas, discursos.", "小说、演讲、精彩评论。"),
            commonMistakes = "Saying *しばかり instead of せんばかり for する.",
            exceptions = "Irregular する becomes せんばかり (今にも爆発せんばかり).",
            similarPatterns = listOf("〜かのように", "〜今にも〜そう"),
            memoryTip = "The archaic negative ん means 'not yet, yet almost!'",
            exercise = GrammarExercise(
                "彼女は（＿＿＿）の笑顔で感謝を伝えた。",
                listOf("溢れんばかり", "溢れないばかり", "溢れたばかり", "溢れるばかり"), 0,
                mt("溢れんばかりの笑顔 = an overflowing smile.", "溢れんばかりの笑顔 = ابتسامة غامرة.", "溢れんばかり = débordant.", "Überströmendes Lächeln.", "Sonrisa desbordante.", "溢れんばかり＝洋溢着、快要满溢出来。")
            )
        )
    )
}
