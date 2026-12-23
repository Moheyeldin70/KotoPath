package com.example.data.curriculum.grammar

import com.example.domain.GrammarLesson
import com.example.domain.JlptLevel

/**
 * 22 prerequisite-ordered JLPT N4 grammar lessons building directly on N5 foundations.
 */
object GrammarN4 {
    val lessons: List<GrammarLesson> = listOf(
        lesson(
            id = "g_n4_001", orderIndex = 1, level = JlptLevel.N4,
            name = "〜てみる (Try Doing)", structure = "V(て-form) + みる",
            formation = "V(て) + みる / みます", topic = "Aspect",
            meaning = mt("try doing something (to see how it is)", "يجرّب فعل شيء ليرى النتيجة", "essayer de faire", "etwas ausprobieren", "probar a hacer", "试着做某事"),
            explanation = mt(
                "Used when testing an action to see what happens or how it feels — trying a dish, wearing a shirt, calling someone.",
                "تُستخدم عند تجربة فعل لاكتشاف نتيجته أو شعوره — كتذوّق طعام أو قياس قميص.",
                "Indique qu'on teste une action pour voir le résultat.",
                "Man probiert etwas aus, um zu sehen, wie es ist.",
                "Indica probar una acción para ver qué pasa.",
                "表示尝试去做某事以看结果如何。"
            ),
            politeForm = "食べてみます", casualForm = "食べてみる",
            positiveForm = "〜てみる", negativeForm = "〜てみない",
            conjugations = listOf(
                conj("Non-past", "使ってみます", "使ってみる"),
                conj("Past", "使ってみました", "使ってみた"),
                conj("Polite suggestion", "聞いてみてください", "聞いてみて")
            ),
            examples = listOf(
                ex("このジャケットを着てみてもいいですか。", "このジャケットを着[き]てみてもいいですか。",
                    mt("May I try on this jacket?", "هل يمكنني قياس هذه السترة؟", "Puis-je essayer cette veste ?", "Darf ich diese Jacke anprobieren?", "¿Puedo probarme esta chaqueta?", "我可以试穿这件夹克吗？"),
                    "Kono jaketto o kite mite mo ii desu ka.")
            ),
            usageSituations = mt("Trying food, clothes, apps, or new approaches.", "تجربة الطعام والملابس والتطبيقات.", "Essayer plats, vêtements, idées.", "Ausprobieren von Neuem.", "Probar comidas o ropa.", "试吃、试穿、尝试新方法。"),
            commonMistakes = "Using 〜てみる for 'attempting with effort' — that is 〜ようとする.",
            exceptions = "みる conjugates as an Ichidan verb (みます, みて, みた).",
            similarPatterns = listOf("〜ようとする"),
            detailedComparison = "〜てみる = casually try it out. 〜ようとする = make an effort/attempt to achieve something.",
            memoryTip = "みる = 'see': 'do it and SEE what happens!'",
            exercise = exercise("「新しいラーメン屋に（＿＿＿）。」（行く・試す）",
                listOf("行ってみます", "行ってみあります", "行っておきます", "行ってしまいます"), 0,
                mt("行く → 行って + みる = try going to see how it is.", "行く تصبح 行ってみます.", "行ってみる = essayer d'y aller.", "行ってみる = mal hingehen.", "行ってみる = probar a ir.", "行ってみる表示试着去看看。")),
            prerequisites = listOf("g_n5_015"),
            relatedIds = listOf("g_n4_002", "g_n4_003")
        ),
        lesson(
            id = "g_n4_002", orderIndex = 2, level = JlptLevel.N4,
            name = "〜ておく (Do in Advance)", structure = "V(て-form) + おく",
            formation = "V(て) + おく (colloq. 〜とく / でおく→どく)", topic = "Preparation",
            meaning = mt("do something in advance; leave as is", "يفعل مسبقاً استعداداً؛ يترك على حاله", "faire à l'avance; laisser tel quel", "im Voraus tun; belassen", "hacer de antemano", "提前做好；保持原样"),
            explanation = mt(
                "Indicates performing an action in preparation for the future (予約しておく) or deliberately leaving a state unchanged (開けておく).",
                "يدل على إنجاز فعل مسبقاً استعداداً للمستقبل أو ترك شيء على حاله عن قصد.",
                "Action effectuée par anticipation ou état laissé tel quel.",
                "Handlung zur Vorbereitung oder bewusstes Belassen.",
                "Acción hecha con anticipación o dejar algo así.",
                "表示为将来提前准备，或刻意保持当前状态。"
            ),
            politeForm = "準備しておきます", casualForm = "準備しとく",
            positiveForm = "〜ておく", negativeForm = "〜ておかない / 〜ないでおく",
            conjugations = listOf(
                conj("Polite", "調べておきます", "調べておく"),
                conj("Colloquial", "調べときます", "調べとく"),
                conj("Leave undone", "買わないでおきます", "買わないでおく")
            ),
            examples = listOf(
                ex("ホテルは早めに予約しておいた方がいいですよ。", "ホテルは早[はや]めに予約[よやく]しておいた方[ほう]がいいですよ。",
                    mt("You'd better book the hotel early in advance.", "من الأفضل حجز الفندق مبكراً.", "Il vaut mieux réserver l'hôtel à l'avance.", "Buche das Hotel lieber frühzeitig.", "Mejor reserva el hotel con antelación.", "最好提前把酒店订好。"),
                    "Hoteru wa hayame ni yoyaku shite oita hō ga ii desu yo.")
            ),
            usageSituations = mt("Travel planning, work handoffs, leaving doors/lights on.", "التخطيط للسفر وتجهيز العمل.", "Voyage, préparation.", "Reiseplanung, Vorbereitung.", "Viajes, preparación.", "旅行、会议准备、保留状态。"),
            commonMistakes = "Using 〜てある when emphasizing the action itself (ておく = do it; てある = it is already done).",
            exceptions = "In casual speech, ておく contracts to とく and でおく to どく.",
            similarPatterns = listOf("〜てある"),
            detailedComparison = "ておく highlights the purposeful action of preparing. てある highlights the resulting prepared state.",
            memoryTip = "おく = 'put' — do it and put it ready for later.",
            exercise = exercise("「お客さんが来るから、部屋を掃除し（＿＿＿）。」",
                listOf("ておこう", "てあろう", "てみよう", "ていこう"), 0,
                mt("ておこう expresses 'let's clean in advance' for the guest.", "ておこう تعبر عن التنظيف مسبقاً لقدوم الضيف.", "ておこう exprime la préparation préalable.", "ておこう = im Voraus aufräumen.", "ておこう = limpiar de antemano.", "ておこう表示提前打扫好。")),
            prerequisites = listOf("g_n5_015"),
            relatedIds = listOf("g_n4_004", "g_n4_003")
        ),
        lesson(
            id = "g_n4_003", orderIndex = 3, level = JlptLevel.N4,
            name = "〜てしまう (Completion / Regret)", structure = "V(て-form) + しまう",
            formation = "V(て) + しまう (colloq. 〜ちゃう / 〜じゃう)", topic = "Aspect",
            meaning = mt("do completely; do by accident / regrettably", "إتمام الفعل تماماً أو وقوعه سهواً/بأسف", "finir complètement; faire par regret", "vollständig tun; leider tun", "terminar por completo; lamentablemente", "做完；遗憾地/不小心……"),
            explanation = mt(
                "Adds two nuances: (1) complete finish of an action (本を読んでしまった = finished the whole book), or (2) accidental/regrettable outcome (財布を忘れてしまった = accidentally left my wallet).",
                "يحمل معنيين: إتمام الفعل كلياً، أو وقوعه عن طريق الخطأ والندم.",
                "Exprime l'achèvement total ou le regret/l'accident.",
                "Drückt vollständigen Abschluss oder Bedauern aus.",
                "Expresa finalización total o descuido/arrepentimiento.",
                "表示动作彻底完成，或带有遗憾、不小心之意。"
            ),
            politeForm = "忘れてしまいました", casualForm = "忘れちゃった",
            positiveForm = "〜てしまう", negativeForm = "〜てしまわない",
            conjugations = listOf(
                conj("Full form", "食べてしまいました", "食べてしまった"),
                conj("Colloquial ては", "食べちゃいました", "食べちゃった"),
                conj("Colloquial では", "飲んじゃいました", "飲んじゃった")
            ),
            examples = listOf(
                ex("電車の中に傘を忘れてしまいました。", "電車[でんしゃ]の中[なか]に傘[かさ]を忘[わす]れてしまいました。",
                    mt("I accidentally left my umbrella on the train.", "نسيت مظلتي في القطار للأسف.", "J'ai malheureusement oublié mon parapluie dans le train.", "Ich habe leider meinen Schirm im Zug vergessen.", "Olvidé mi paraguas en el tren.", "我不小心把伞忘在电车上了。"),
                    "Densha no naka ni kasa o wasurete shimaimashita.")
            ),
            usageSituations = mt("Apologizing for mistakes, finishing tasks, everyday regret (〜ちゃった).", "الاعتذار عن الأخطاء وإنهاء المهام.", "Excuses, achèvement.", "Fehler, Abschluss.", "Disculpas, finalización.", "表达遗憾、失误或彻底完成。"),
            commonMistakes = "Forgetting the colloquial contraction: 〜てしまう → 〜ちゃう, 〜でしまう → 〜じゃう.",
            exceptions = "With non-past (宿題をやってしまう), it usually means 'get it completely done', NOT regret.",
            similarPatterns = listOf("〜ておく", "〜きる"),
            detailedComparison = "Context decides completion vs. regret. Past + negative event (忘れる, 遅れる, 壊す) almost always signals regret.",
            memoryTip = "しま = 'put away for good' — completely finished or irreversibly done!",
            exercise = exercise("「大事なファイルを消（＿＿＿）。」（後悔）",
                listOf("してしまった", "ておいた", "てみた", "てあった"), 0,
                mt("消す → 消して + しまった expresses regrettably deleting a file.", "消してしまった تعبّر عن الندم لحذف الملف.", "消してしまった = effacé par erreur.", "消してしまった = leider gelöscht.", "消してしまった = borrado por error.", "消してしまった表示不小心删掉了。")),
            prerequisites = listOf("g_n5_015", "g_n5_016"),
            relatedIds = listOf("g_n4_001", "g_n4_002")
        ),
        lesson(
            id = "g_n4_004", orderIndex = 4, level = JlptLevel.N4,
            name = "〜てある (Prepared State)", structure = "Transitive V(て-form) + ある",
            formation = "Noun が + Transitive V(て) + ある", topic = "State",
            meaning = mt("is in a state done purposefully by someone", "حالة قائمة ناتجة عن فعل مقصود", "état résultant d'une action volontaire", "absichtlich herbeigeführter Zustand", "estado dejado hecho a propósito", "处于（某人刻意做完的）状态"),
            explanation = mt(
                "Used with TRANSITIVE verbs to describe the visible result of an intentional prior action (窓が開けてある = someone opened the window on purpose and left it open).",
                "يُستخدم مع الأفعال المتعدية لوصف حالة ناتجة عن فعل مقصود سابق.",
                "Avec un verbe transitif, décrit un état résultant d'une action intentionnelle.",
                "Beschreibt den gewollten Zustand nach einer Handlung.",
                "Describe el estado dejado tras una acción intencional.",
                "接在他动词后，表示某人刻意做完后留存的状态。"
            ),
            politeForm = "予約してあります。", casualForm = "予約してある。",
            positiveForm = "〜てある", negativeForm = "〜ていない",
            conjugations = listOf(
                conj("Prepared state", "書いてあります", "書いてある"),
                conj("Past", "置いてありました", "置いてあった")
            ),
            examples = listOf(
                ex("テーブルの上に料理が並べてあります。", "テーブルの上[うえ]に料理[りょうり]が並[なら]べてあります。",
                    mt("Food is laid out (ready) on the table.", "الطعام مرتب وجاهز على الطاولة.", "Les plats sont disposés sur la table.", "Essen steht bereit auf dem Tisch.", "La comida está dispuesta en la mesa.", "桌上摆好了饭菜。"),
                    "Tēburu no ue ni ryōri ga narabete arimasu.")
            ),
            usageSituations = mt("Notices written on boards, travel bookings confirmed, rooms prepared.", "اللافتات والحجوزات المؤكدة والغرف المجهزة.", "Notes, réservations, préparation.", "Hinweise, Reservierungen.", "Avisos y reservas.", "备忘、预订完成、房间布置好。"),
            commonMistakes = "Using 〜てある with intransitive verbs like 開く (use 開いている for intransitive, 開けてある for transitive).",
            exceptions = "Both が and を can appear with 〜てある (メモを書いてある / メモが書いてある).",
            similarPatterns = listOf("〜ている", "〜ておく"),
            detailedComparison = "開いている (intransitive) = neutral observation 'the window is open'. 開けてある (transitive) = someone intentionally opened it.",
            memoryTip = "Someone did it in advance (〜ておく), so now it IS prepared (〜てある)!",
            exercise = exercise("「ホワイトボードに予定が（＿＿＿）あります。」（書く）",
                listOf("書いて", "書きて", "書かれて", "書って"), 0,
                mt("Transitive 書く → 書いてあります (is written there).", "書く تصبح 書いてあります.", "書いてあります = est écrit.", "書いてあります = steht geschrieben.", "書いてあります = está escrito.", "書いてあります表示已经写好了。")),
            prerequisites = listOf("g_n5_017", "g_n4_002"),
            relatedIds = listOf("g_n4_002")
        ),
        lesson(
            id = "g_n4_005", orderIndex = 5, level = JlptLevel.N4,
            name = "〜たほうがいい (Had Better)", structure = "V(た-form / ない-form) + ほうがいい",
            formation = "Affirmative advice: V(た) + ほうがいい | Negative advice: V(ない) + ほうがいい",
            topic = "Advice",
            meaning = mt("had better; it would be better to", "من الأفضل أن", "il vaudrait mieux", "es wäre besser zu", "sería mejor que", "最好……"),
            explanation = mt(
                "Gives concrete, strong advice for a specific situation. Affirmative advice always uses た-form (NOT dictionary form, which sounds detached/general). Negative advice uses ない-form.",
                "تُستخدم لتقديم نصيحة قوية ومحددة. النصيحة الإيجابية تأخذ صيغة た دائماً، والسلبية تأخذ صيغة ない.",
                "Donne un conseil fort : forme -ta (faire) ou -nai (ne pas faire).",
                "Konkreter Ratschlag: ta-Form oder nai-Form.",
                "Consejo concreto: forma -ta o -nai.",
                "给出具体建议：肯定用た形，否定用ない形。"
            ),
            politeForm = "早く寝たほうがいいですよ。", casualForm = "早く寝たほうがいいよ。",
            positiveForm = "V(た) + ほうがいい", negativeForm = "V(ない) + ほうがいい",
            conjugations = listOf(
                conj("Do it", "病院へ行ったほうがいい", "行った方がいい"),
                conj("Don't do it", "無理をしないほうがいい", "しない方がいい")
            ),
            examples = listOf(
                ex("雨が降りそうだから、傘を持って行ったほうがいいよ。", "雨[あめ]が降[ふ]りそうだから、傘[かさ]を持[も]って行[い]ったほうがいいよ。",
                    mt("It looks like rain, so you'd better bring an umbrella.", "يبدو أنها ستمطر، فمن الأفضل أن تأخذ مظلة.", "Il va pleuvoir, prends plutôt un parapluie.", "Es sieht nach Regen aus, nimm lieber einen Schirm mit.", "Parece que lloverá, mejor lleva paraguas.", "好像要下雨了，最好带把伞。"),
                    "Ame ga furisō dakara, kasa o motte itta hō ga ii yo.")
            ),
            usageSituations = mt("Health tips, warnings, friendly recommendations (soften with よ).", "النصائح الصحية والتوصيات.", "Conseils santé, recommandations.", "Ratschläge, Gesundheit.", "Consejos y recomendaciones.", "健康提醒、实用建议。"),
            commonMistakes = "Using 〜たほうがいい with bosses (sounds too commanding — soften with 〜たらどうですか).",
            exceptions = "Can also follow い-adj/な-adj when comparing options (静かなほうがいい).",
            similarPatterns = listOf("〜べきだ", "〜たらどうですか"),
            detailedComparison = "〜たほうがいい is practical advice. 〜べきだ is moral duty ('should').",
            memoryTip = "The side (方) where it's already done (た) is better (いい)!",
            exercise = exercise("「熱があるなら、今日は（＿＿＿）ほうがいいですよ。」",
                listOf("休んだ", "休む", "休んで", "休み"), 0,
                mt("Always use た-form for positive advice with ほうがいい.", "تستخدم صيغة た مع النصيحة الإيجابية.", "Forme -ta pour un conseil positif.", "ta-Form für positiven Rat.", "Forma -ta para consejo positivo.", "肯定建议用た形＋ほうがいい。")),
            prerequisites = listOf("g_n5_016", "g_n5_014", "g_n5_027"),
            relatedIds = listOf("g_n4_006")
        ),
        lesson(
            id = "g_n4_006", orderIndex = 6, level = JlptLevel.N4,
            name = "〜たあとで (After Doing)", structure = "V(た-form) / Noun の + あとで",
            formation = "V(た) + あとで | N + の + あとで", topic = "Time",
            meaning = mt("after doing; after (an event)", "بعد أن أفعل / بعد (حدث)", "après avoir fait", "nachdem", "después de", "……之后"),
            explanation = mt(
                "Shows that Action B happens after Action A is completely finished. Always uses た-form even if the entire sentence is in the future!",
                "تدل على أن الفعل الثاني يقع بعد انتهاء الأول تماماً. وتُستخدم صيغة た حتى لو كانت الجملة للمستقبل.",
                "Action B après achèvement de A (toujours en forme -ta).",
                "Handlung B nach Abschluss von A (immer ta-Form).",
                "Acción B tras completar A (siempre forma -ta).",
                "表示前项动作完成后再做后项，无论时态前项都用た形。"
            ),
            politeForm = "食事のあとで散歩します。", casualForm = "食べたあとで散歩する。",
            positiveForm = "〜たあとで", negativeForm = "N/A",
            conjugations = listOf(
                conj("With Verb", "終わったあとで", "終わったあと"),
                conj("With Noun", "授業のあとで", "会議のあとで")
            ),
            examples = listOf(
                ex("宿題をしたあとで、ゲームをします。", "宿題[しゅくだい]をしたあとで、ゲームをします。",
                    mt("After doing my homework, I'll play games.", "بعد أداء الواجب سألعب الألعاب.", "Après les devoirs, je jouerai.", "Nach den Hausaufgaben spiele ich.", "Después de la tarea jugaré.", "做完作业后我再玩游戏。"),
                    "Shukudai o shita ato de, gēmu o shimasu.")
            ),
            usageSituations = mt("Schedules, cooking steps, daily routines.", "الجداول الزمنية وخطوات الطهي والروتين.", "Planning, routines, recettes.", "Zeitpläne, Alltag.", "Rutinas y horarios.", "日程安排、做饭步骤。"),
            commonMistakes = "Forgetting の after a noun (*授業あとで → 授業のあとで).",
            exceptions = "Can drop で casually (食べたあと). Opposite is 前に.",
            similarPatterns = listOf("〜てから", "〜前に"),
            detailedComparison = "〜たあとで emphasizes a gap/completion after A. 〜てから emphasizes A as a direct prerequisite step before B.",
            memoryTip = "あと (after) looks backward at a completed た-form!",
            exercise = exercise("「シャワーを（＿＿＿）あとで、ビールを飲みます。」",
                listOf("浴びた", "浴びる", "浴びて", "浴びない"), 0,
                mt("V(た) + あとで — even for future plans.", "صيغة た تسبق あとで دائماً.", "Toujours la forme -ta devant あとで.", "Immer ta-Form vor あとで.", "Siempre forma -ta ante あとで.", "あとで前必须接た形。")),
            prerequisites = listOf("g_n5_016"),
            relatedIds = listOf("g_n4_007")
        ),
        lesson(
            id = "g_n4_007", orderIndex = 7, level = JlptLevel.N4,
            name = "〜前に (Before Doing)", structure = "V(dictionary) / Noun の + 前に",
            formation = "V(dict.) + 前に | N + の + 前に | Time period + 前に", topic = "Time",
            meaning = mt("before doing; before (an event)", "قبل أن أفعل / قبل", "avant de faire", "bevor", "antes de", "……之前"),
            explanation = mt(
                "Always uses DICTIONARY form — even when the whole sentence is in the past (日本に来る前に勉強した = I studied before coming to Japan).",
                "تأخذ دائماً صيغة القاموس حتى لو كانت الجملة في الماضي.",
                "Prend toujours la forme dictionnaire, même au passé.",
                "Nutzt immer die Wörterbuchform, auch in der Vergangenheit.",
                "Usa siempre forma diccionario, incluso en pasado.",
                "无论主句什么时态，前に前一律用动词辞书形。"
            ),
            politeForm = "寝る前に本を読みます。", casualForm = "寝る前に本を読む。",
            positiveForm = "〜前に", negativeForm = "N/A",
            conjugations = listOf(
                conj("Verb", "食べる前に", "来る前に"),
                conj("Noun / Time", "会議の前に", "三年前に")
            ),
            examples = listOf(
                ex("出かける前に、鍵を閉めてください。", "出[で]かける前[まえ]に、鍵[かぎ]を閉[し]めてください。",
                    mt("Please lock the door before going out.", "من فضلك أغلق الباب بالمفتاح قبل الخروج.", "Fermez à clé avant de sortir.", "Schließ ab, bevor du gehst.", "Cierra con llave antes de salir.", "出门前请锁好门。"),
                    "Dekakeru mae ni, kagi o shimete kudasai.")
            ),
            usageSituations = mt("Safety reminders, routines, historical timelines.", "تذكيرات السلامة والروتين اليومي.", "Routines et rappels.", "Alltag und Erinnerungen.", "Rutinas y recordatorios.", "安全提醒、生活习惯。"),
            commonMistakes = "Putting the verb before 前に in past tense (*日本に来た前に勉強した).",
            exceptions = "With durations (3年前に), omit の.",
            similarPatterns = listOf("〜たあとで"),
            detailedComparison = "たあとで = completed (た). 前に = not yet happened at that point (dictionary form).",
            memoryTip = "Before it happens, it hasn't been done yet → Dictionary form!",
            exercise = exercise("「ご飯を（＿＿＿）前に、手を洗いました。」",
                listOf("食べる", "食べた", "食べて", "食べます"), 0,
                mt("前に always takes the plain dictionary form.", "前に تأخذ دائماً صيغة القاموس.", "Forme dictionnaire avant 前に.", "Wörterbuchform vor 前に.", "Forma diccionario ante 前に.", "前に前永远接辞书形。")),
            prerequisites = listOf("g_n5_010", "g_n4_006"),
            relatedIds = listOf("g_n4_006")
        ),
        lesson(
            id = "g_n4_008", orderIndex = 8, level = JlptLevel.N4,
            name = "〜ながら (While Doing)", structure = "V(ます-stem) + ながら",
            formation = "V1(ます-stem) + ながら + V2 (main action)", topic = "Simultaneous",
            meaning = mt("while doing A, do B (same subject)", "أثناء فعل أ، يفعل ب (نفس الفاعل)", "tout en faisant", "während man etwas tut", "mientras se hace", "一边……一边……"),
            explanation = mt(
                "Shows two simultaneous actions by the SAME person. The main action comes at the end (V2), and V1 is the background activity.",
                "تعبّر عن فعلين متزامنين يقوم بهما نفس الشخص. الفعل الرئيسي يأتي في النهاية (V2).",
                "Deux actions simultanées par le même sujet (V2 principale).",
                "Zwei gleichzeitige Handlungen derselben Person.",
                "Dos acciones simultáneas del mismo sujeto.",
                "同一主语同时进行两个动作，主要动作放在后面。"
            ),
            politeForm = "音楽を聴きながら勉強します。", casualForm = "聴きながら勉強する。",
            positiveForm = "〜ながら", negativeForm = "N/A",
            conjugations = listOf(
                conj("Everyday", "歩きながら話す", "食べながら見る"),
                conj("Long-term", "働きながら大学に通う", "働きながら勉強している")
            ),
            examples = listOf(
                ex("コーヒーを飲みながら新聞を読んでいます。", "コーヒーを飲[の]みながら新聞[しんぶん]を読[よ]んでいます。",
                    mt("I'm reading the newspaper while drinking coffee.", "أقرأ الجريدة أثناء شرب القهوة.", "Je lis le journal en buvant du café.", "Ich lese Zeitung, während ich Kaffee trinke.", "Leo el periódico mientras tomo café.", "我边喝咖啡边看报纸。"),
                    "Kōhī o nominagara shinbun o yonde imasu.")
            ),
            usageSituations = mt("Multitasking, lifestyle descriptions, background habits.", "تعدد المهام وأنماط الحياة.", "Actions simultanées.", "Multitasking.", "Multitarea.", "同时做事、生活方式。"),
            commonMistakes = "Using ながら with two different subjects (use 〜ている間に instead).",
            exceptions = "In N2+, ながら can also mean 'although/despite' with adjectives/nouns (残念ながら).",
            similarPatterns = listOf("〜ている間に"),
            detailedComparison = "ながら = same subject doing both. 間に = one action occurs during another (different subjects allowed).",
            memoryTip = "Keep the focus on the SECOND verb — the first is just background music.",
            exercise = exercise("「アルバイトを（＿＿＿）ながら、大学で勉強しています。」",
                listOf("し", "する", "して", "した"), 0,
                mt("ます-stem of する is し → しながら.", "جذر ます من する هو し ← しながら.", "Radical en ます de する : し.", "ます-Stamm von する ist し.", "Raíz de する es し.", "する的ます词干是し。")),
            prerequisites = listOf("g_n5_010"),
            relatedIds = listOf("g_n3_010")
        ),
        lesson(
            id = "g_n4_009", orderIndex = 9, level = JlptLevel.N4,
            name = "Potential Form (Can Do)", structure = "G1: u→e+る | G2: る→られる | G3: できる・こられる",
            formation = "読む→読める | 食べる→食べられる (colloq. 食べれる) | する→できる | 来る→こられる",
            topic = "Ability",
            meaning = mt("can / be able to do", "يستطيع أن يفعل / قادر على", "pouvoir / être capable de", "können", "poder", "能；会（可能态）"),
            explanation = mt(
                "Transforms a verb into its 'can' form. All potential verbs conjugate as Group 2 (Ichidan) verbs! The object particle を very often changes to が.",
                "تحوّل الفعل إلى صيغة القدرة (يستطيع). جميع أفعال القدرة تُصرّف كمجموعة ثانية، وغالباً تتحول を إلى が.",
                "Forme potentielle (tous se conjuguent comme le groupe 2).",
                "Können-Form (alle werden wie Gruppe 2 konjugiert).",
                "Forma potencial (todos se conjugan como grupo 2).",
                "表示能力或可能性；所有可能态都按二类动词变形，宾语多用が。"
            ),
            politeForm = "日本語が話せます。", casualForm = "日本語が話せる。",
            positiveForm = "〜られる / 〜える", negativeForm = "〜られない / 〜えない",
            conjugations = listOf(
                conj("Godan", "書きます→書けます", "飲む→飲める"),
                conj("Ichidan", "食べます→食べられます", "見る→見られる"),
                conj("Irregular", "できます / こられます", "できる / こられる")
            ),
            examples = listOf(
                ex("ひらがなは全部読めますが、漢字はまだ難しいです。", "ひらがなは全部[ぜんぶ]読[よ]めますが、漢字[かんじ]はまだ難[むずか]しいです。",
                    mt("I can read all hiragana, but kanji is still hard.", "أستطيع قراءة كل الهيراغانا لكن الكانجي لا يزال صعباً.", "Je sais lire tous les hiragana, mais les kanji restent durs.", "Ich kann alle Hiragana lesen, Kanji sind noch schwer.", "Puedo leer todo el hiragana, pero los kanji son difíciles.", "平假名我全能读，但汉字还很难。"),
                    "Hiragana wa zenbu yomemasu ga, kanji wa mada muzukashii desu.")
            ),
            usageSituations = mt("Skills, availability, physical possibility, restaurant orders.", "المهارات والإمكانية والتوفر.", "Compétences et possibilités.", "Fähigkeiten, Möglichkeit.", "Habilidades y posibilidad.", "技能、条件允许的可能性。"),
            commonMistakes = "Using potential form with 分かる or ある (*分かれる for 'can understand' is wrong).",
            exceptions = "In casual speech, ら-omission (ら抜き言葉) like 食べれる/見れる is very common; avoid it in formal writing.",
            similarPatterns = listOf("〜ことができる"),
            detailedComparison = "Potential form is concise and natural in speech. 〜ことができる sounds more formal and objective.",
            memoryTip = "Shift Godan u→e and add る (kaku → kakeru!).",
            exercise = exercise("「私は泳ぐ（ことができる）」を可能形一語にしてください。",
                listOf("泳げる", "泳がる", "泳ぎれる", "泳がれる"), 0,
                mt("泳ぐ (gu) → 泳げる (geru).", "泳ぐ ← 泳げる.", "泳ぐ → 泳げる.", "泳ぐ → 泳げる.", "泳ぐ → 泳げる.", "泳ぐ的可能态是泳げる。")),
            prerequisites = listOf("g_n5_011", "g_n5_002"),
            relatedIds = listOf("g_n4_010")
        ),
        lesson(
            id = "g_n4_010", orderIndex = 10, level = JlptLevel.N4,
            name = "〜ことができる (Able To)", structure = "V(dictionary) + ことができる",
            formation = "V(dict.) + ことができる / できません", topic = "Ability",
            meaning = mt("be able to; it is possible to (formal/clear)", "يستطيع أن / من الممكن أن", "être capable de", "in der Lage sein zu", "ser capaz de", "能够；可以"),
            explanation = mt(
                "Nominalizes a verb with こと and says 'doing V is possible (できる)'. Longer but slightly clearer and more formal than potential form.",
                "تحوّل الفعل إلى مصدر بـ こと ثم تضيف できる. أطول لكنها أوضح وأكثر رسمية من صيغة القدرة المختصرة.",
                "Plus formel et clair que la forme potentielle.",
                "Formeller und klarer als die Potenzialform.",
                "Más formal y claro que la forma potencial.",
                "比可能态更正式、书面，常用于规章与说明。"
            ),
            politeForm = "ここでカードを使うことができます。", casualForm = "カードを使うことができる。",
            positiveForm = "〜ことができる", negativeForm = "〜ことができない",
            conjugations = listOf(
                conj("Non-past", "見ることができます", "見ることができる"),
                conj("Negative", "入ることができません", "入ることができない")
            ),
            examples = listOf(
                ex("インターネットで切符を予約することができます。", "インターネットで切符[きっぷ]を予約[よやく]することができます。",
                    mt("You can reserve tickets online.", "يمكنك حجز التذاكر عبر الإنترنت.", "On peut réserver ses billets en ligne.", "Man kann Tickets online reservieren.", "Se pueden reservar billetes en línea.", "可以在网上预订车票。"),
                    "Intānetto de kippu o yoyaku suru koto ga dekimasu.")
            ),
            usageSituations = mt("Signs, instructions, policies, beginner-friendly speaking.", "اللافتات والتعليمات واللوائح.", "Instructions, règlements.", "Hinweise, Regeln.", "Instrucciones, normas.", "标牌说明、规则介绍。"),
            commonMistakes = "Using *食べることができるよう (mixing verb tenses inside) — always use dictionary form before こと.",
            exceptions = "No exception — works uniformly on every verb.",
            similarPatterns = listOf("Potential form", "〜ようになる"),
            detailedComparison = "Use Potential form for personal skills (泳げる) in chat; use ことができる for rules/services (予約できる / 予約することができる).",
            memoryTip = "Just plug ANY dictionary verb into the slot: [ V ] + ことができる!",
            exercise = exercise("「このアプリでは無料で動画を見る（＿＿＿）。」",
                listOf("ことができます", "ることがいます", "てができます", "たができます"), 0,
                mt("V(dict.) + ことができます.", "صيغة القاموس + ことができます.", "Forme dict. + ことができます.", "Wörterbuchform + ことができます.", "Forma dict. + ことができます.", "辞书形＋ことができます。")),
            prerequisites = listOf("g_n5_010", "g_n4_009"),
            relatedIds = listOf("g_n4_009", "g_n4_018")
        ),
        lesson(
            id = "g_n4_011", orderIndex = 11, level = JlptLevel.N4,
            name = "Volitional Form (〜よう)", structure = "G1: u→o+う | G2: る→よう | G3: しよう・こよう",
            formation = "行く→行こう | 食べる→食べよう | する→しよう | 来る→こよう", topic = "Volition",
            meaning = mt("let's do / I think I'll do (casual 〜ましょう)", "هيا بنا / أنوي أن (الصيغة العادية)", "allons / je vais faire", "lass uns / ich werde", "hagamos / voy a", "意向形（……吧；打算）"),
            explanation = mt(
                "Casual equivalent of 〜ましょう. Also pairs with と思う to state a speaker's intention (行こうと思う) and with とする to show 'about to / trying to'.",
                "الصيغة العادية المقابلة لـ 〜ましょう. ومع と思う تعبّر عن النية، ومع とする تعبّر عن المحاولة أو الوشك.",
                "Équivalent familier de ましょう ; base de l'intention (ようと思う).",
                "Lockeres Gegenstück zu ましょう; Basis für Absicht.",
                "Equivalente casual de ましょう; base de intención.",
                "ます形ましょう的简体，后接と思う表打算，接とする表试图/即将。"
            ),
            politeForm = "食べましょう", casualForm = "食べよう",
            positiveForm = "〜よう / 〜おう", negativeForm = "〜ないでおこう",
            conjugations = listOf(
                conj("Godan", "書こう", "飲もう / 行こう"),
                conj("Ichidan", "食べよう", "見よう"),
                conj("Irregular", "しよう", "こよう")
            ),
            examples = listOf(
                ex("来年から日本語をもっと勉強しようと思う。", "来年[らいねん]から日本語[にほんご]をもっと勉強[べんきょう]しようと思[おも]う。",
                    mt("I'm thinking of studying Japanese more starting next year.", "أنوي دراسة اليابانية أكثر بدءاً من العام القادم.", "Je compte étudier davantage le japonais l'an prochain.", "Ab nächstem Jahr will ich mehr Japanisch lernen.", "Pienso estudiar más japonés el próximo año.", "我打算从明年开始更努力地学日语。"),
                    "Rainen kara Nihongo o motto benkyō shiyō to omou.")
            ),
            usageSituations = mt("Casual suggestions, New Year plans, 〜ようとする attempts.", "الاقتراحات العادية والخطط والمحاولات.", "Propositions et intentions.", "Vorschläge und Absichten.", "Planes e intenciones.", "简体提议、计划打算。"),
            commonMistakes = "Using *行こうと言いました for someone else's plans — use 〜ようと思っている for ongoing intention.",
            exceptions = "No negative volitional form (use 〜ないでおこう / 〜まい in literary Japanese).",
            similarPatterns = listOf("〜ましょう", "〜つもり"),
            detailedComparison = "〜ようと思う = leaning toward/planning to. 〜つもり = firmer settled intention.",
            memoryTip = "Shift Godan u → O + u (Let's gO → 行こう!).",
            exercise = exercise("「帰る」の正しい意向形はどれですか。",
                listOf("帰ろう", "帰よう", "帰らう", "帰るよう"), 0,
                mt("帰る is a deceptive Group 1 (Godan) verb → 帰ろう.", "帰る من المجموعة 1 ← 帰ろう.", "帰る est du groupe 1 → 帰ろう.", "帰る ist Gruppe 1 → 帰ろう.", "帰る es grupo 1 → 帰ろう.", "帰る是一类动词，意向形为帰ろう。")),
            prerequisites = listOf("g_n5_011", "g_n5_025"),
            relatedIds = listOf("g_n4_012")
        ),
        lesson(
            id = "g_n4_012", orderIndex = 12, level = JlptLevel.N4,
            name = "〜と思う / 〜と思っている", structure = "Plain clause + と思う vs. と思っている",
            formation = "Personal opinion: 〜と思う | Ongoing / 3rd person: 〜と思っている", topic = "Quotation",
            meaning = mt("think (momentary vs. ongoing / third-person belief)", "أعتقد (للمتكلم الآن) مقابل أعتقد باستمرار/يعتقد هو", "penser (ponctuel vs durable)", "denken (aktuell vs. anhaltend)", "pensar (momentáneo vs continuo)", "认为（当下想法与持续看法）"),
            explanation = mt(
                "Extends N5's 〜と思う: use 〜と思っている when describing someone ELSE's opinion, or a long-held belief of your own (including volitional 〜ようと思っている = 'I've been planning to').",
                "توسّع قاعدة N5: استخدم 〜と思っている لوصف رأي شخص آخر أو قناعة راسخة مستمرة.",
                "と思っている s'utilise pour la 3e personne ou une opinion durable.",
                "と思っている gilt für Dritte oder anhaltende Überzeugungen.",
                "と思っている para terceros o creencias sostenidas.",
                "と思っている用于第三人称观点或持续已久的想法。"
            ),
            politeForm = "彼は正しいと思っています。", casualForm = "彼は正しいと思ってる。",
            positiveForm = "〜と思っている", negativeForm = "〜とは思っていない",
            conjugations = listOf(
                conj("1st person now", "いいと思います", "いいと思う"),
                conj("3rd person / lasting", "いいと思っています", "いいと思ってる")
            ),
            examples = listOf(
                ex("将来、自分で店を開こうと思っています。", "将来[しょうらい]、自分[じぶん]で店[みせ]を開[ひら]こうと思[おも]っています。",
                    mt("I'm planning to open my own shop in the future.", "أخطط لفتح متجري الخاص في المستقبل.", "J'envisage d'ouvrir ma propre boutique.", "Ich plane, später einen eigenen Laden zu eröffnen.", "Planeo abrir mi propia tienda.", "我打算将来自己开一家店。"),
                    "Shōrai, jibun de mise o hirakō to omotte imasu.")
            ),
            usageSituations = mt("Reporting what colleagues/friends believe, sharing long-term goals.", "نقل آراء الآخرين ومشاركة الأهداف.", "Rapporter l'avis d'autrui.", "Meinungen Dritter wiedergeben.", "Opiniones de terceros.", "表达持续想法和他人观点。"),
            commonMistakes = "Saying *父は行くと思います (sounds like your guess, not dad's belief — use と思っています).",
            exceptions = "In polite questions to the listener, どう思いますか is standard.",
            similarPatterns = listOf("〜と言う"),
            detailedComparison = "と思う = current thought (1st person). と思っている = held belief (1st or 3rd person).",
            memoryTip = "Add 〜ている to make a thought stay alive over time!",
            exercise = exercise("「兄は医者になりたい（＿＿＿）。」（継続的な考え）",
                listOf("と思っています", "と思います", "と言われます", "と決まります"), 0,
                mt("For a third person's ongoing belief/wish, use と思っています.", "لرأي الغائب المستمر نستخدم と思っています.", "3e personne : と思っています.", "3. Person: と思っています.", "3ª persona: と思っています.", "第三人称想法用と思っています。")),
            prerequisites = listOf("g_n5_028", "g_n5_017"),
            relatedIds = listOf("g_n4_013")
        ),
        lesson(
            id = "g_n4_013", orderIndex = 13, level = JlptLevel.N4,
            name = "〜と言う (Direct & Indirect Quotes)", structure = "「Quote」と言う / Plain clause + と言う",
            formation = "Direct: 「…」と言う | Indirect: plain form (N/な-adj + だ) + と言う", topic = "Quotation",
            meaning = mt("to say that; to be called", "يقول إن / يُسمى بـ", "dire que; s'appeler", "sagen, dass; heißen", "decir que; llamarse", "说……；叫做……"),
            explanation = mt(
                "Quotes exact words inside 「」 or reports them indirectly with plain form + と. Also names things (これは〜と言います = 'This is called ~').",
                "تقتبس الكلام المباشر داخل 「」 أو غير المباشر بالصيغة العادية + と. وتُستخدم أيضاً لتسمية الأشياء.",
                "Rapporte des paroles directes ou indirectes, ou nomme un objet.",
                "Direkte und indirekte Rede sowie Benennungen.",
                "Estilo directo/indirecto y denominaciones.",
                "引用直接或间接引语，也用于称谓“叫做……”。"
            ),
            politeForm = "彼は来ると言いました。", casualForm = "来ると言ってた。",
            positiveForm = "〜と言う", negativeForm = "〜と言わない",
            conjugations = listOf(
                conj("Reported now", "行くと 言っています", "行くって言ってる"),
                conj("Naming", "日本語で〜と言います", "〜って言う")
            ),
            examples = listOf(
                ex("先生は「明日テストがあります」と言いました。", "先生[せんせい]は「明日[あした]テストがあります」と言[い]いました。",
                    mt("The teacher said, 'There is a test tomorrow.'", "قال المعلم: «هناك اختبار غداً».", "Le professeur a dit : « Il y a un test demain. »", "Der Lehrer sagte: ‚Morgen ist ein Test.‘", "El profesor dijo: 'Mañana hay examen'.", "老师说：“明天有测验。”"),
                    "Sensei wa \"Ashita tesuto ga arimasu\" to iimashita.")
            ),
            usageSituations = mt("Passing on messages, asking Japanese names of objects, hearsay.", "نقل الرسائل والسؤال عن أسماء الأشياء.", "Transmettre des messages.", "Nachrichten weitergeben.", "Transmitir mensajes.", "转述他人话语、询问名称。"),
            commonMistakes = "Forgetting to change です/ます to plain form in indirect quotes.",
            exceptions = "In casual speech, と becomes って (来るって言ってた!).",
            similarPatterns = listOf("〜と思う", "〜そうだ (hearsay)"),
            detailedComparison = "〜と言っていた reports what someone personally told you. 〜そうだ (hearsay) reports rumors/news generally.",
            memoryTip = "と acts like invisible quotation marks closing the spoken phrase.",
            exercise = exercise("「母は今晩カレーを作る（＿＿＿）言っていました。」",
                listOf("と", "を", "に", "が"), 0,
                mt("Always mark quoted content with と (or casual って).", "يُحدد المحتوى المقتبس دائماً بـ と.", "Citation marquée par と.", "Zitate mit と.", "Citas con と.", "引用内容用と标示。")),
            prerequisites = listOf("g_n5_028"),
            relatedIds = listOf("g_n4_012", "g_n3_007")
        ),
        lesson(
            id = "g_n4_014", orderIndex = 14, level = JlptLevel.N4,
            name = "〜たら (Conditional 'If / When')", structure = "Plain Past (た/かった/だった) + ら",
            formation = "V(た)+ら | い-adj(かった)+ら | な-adj/N(だった)+ら", topic = "Conditionals",
            meaning = mt("if / when (after X happens)", "إذا / عندما (بعد حدوث أ)", "si / quand (une fois fait)", "wenn / sobald", "si / cuando", "如果；……之后就……"),
            explanation = mt(
                "The most versatile Japanese conditional! Works for hypothetical 'if', future 'when (once X happens)', and unexpected past discoveries (ドアを開けたら猫がいた).",
                "أكثر صيغ الشرط مرونة في اليابانية؛ تصلح لـ (إذا) الافتراضية، و(عندما) المستقبلية، والاكتشاف المفاجئ في الماضي.",
                "Conditionnel le plus polyvalent : si, quand, découverte passée.",
                "Vielseitigstes Konditional: wenn, sobald, Überraschung.",
                "El condicional más versátil: si, cuando, hallazgo.",
                "日语最通用的条件形，可用于假设、将来“……之后”及意外发现。"
            ),
            politeForm = "駅に着いたら電話してください。", casualForm = "着いたら電話して。",
            positiveForm = "〜たら", negativeForm = "〜なかったら",
            conjugations = listOf(
                conj("Verb", "行ったら", "行かなかったら"),
                conj("い-adj", "安かったら", "安くなかったら"),
                conj("Noun / な-adj", "雨だったら", "雨じゃなかったら")
            ),
            examples = listOf(
                ex("日本に行ったら、温泉に入りたいです。", "日本[にほん]に行[い]ったら、温泉[おんせん]に入[はい]りたいです。",
                    mt("When I go to Japan, I want to soak in a hot spring.", "عندما أذهب إلى اليابان، أريد تجربة الينابيع الساخنة.", "Quand j'irai au Japon, j'irai aux sources chaudes.", "Wenn ich nach Japan reise, möchte ich in ein Onsen.", "Cuando vaya a Japón, quiero ir a un onsen.", "去了日本后我想泡温泉。"),
                    "Nihon ni ittara, onsen ni hairitai desu.")
            ),
            usageSituations = mt("Invitations, promises, instructions, surprises, advice.", "الوعود والدعوات والإرشادات والمفاجآت.", "Promesses, conseils, surprises.", "Versprechen, Rat, Überraschung.", "Promesas y sorpresas.", "假设、约定、请求、意外发现。"),
            commonMistakes = "Using 〜と for requests/commands (say 着いたら電話して, NOT *着くと電話して).",
            exceptions = "No restrictions on the second clause — commands, requests, wishes, and past events all work!",
            similarPatterns = listOf("〜ば", "〜と", "〜なら"),
            detailedComparison = "たら allows commands/requests/wishes freely and stresses 'once A happens, then B'. 最 safest default conditional.",
            memoryTip = "た (completed) + ら → 'Once A is done, then B!'",
            exercise = exercise("「家に（＿＿＿）、連絡してください。」（帰る）",
                listOf("帰ったら", "帰れば", "帰ると", "帰るなら"), 0,
                mt("Future 'once you get home' + polite request → 帰ったら.", "عند الوصول مستقبلاً مع طلب نستخدم 帰ったら.", "Action future + demande → 帰ったら.", "Zukünftige Bedingung + Bitte → 帰ったら.", "Acción futura + petición → 帰ったら.", "动作完成后请求对方，用帰ったら。")),
            prerequisites = listOf("g_n5_016", "g_n5_018"),
            relatedIds = listOf("g_n4_015", "g_n4_016", "g_n4_017")
        ),
        lesson(
            id = "g_n4_015", orderIndex = 15, level = JlptLevel.N4,
            name = "〜ば (Hypothetical 'If')", structure = "G1: u→e+ば | G2: る→れば | い-adj: ければ",
            formation = "書く→書けば | 食べる→食べれば | 安い→安ければ | ない→なければ", topic = "Conditionals",
            meaning = mt("if (general/hypothetical condition)", "إذا (شرط عام أو افتراضي)", "si (condition générale/hypothétique)", "wenn (allgemeine Bedingung)", "si (condición general)", "如果……（假定条件）"),
            explanation = mt(
                "Focuses on the condition needed to produce a logical result ('if you push this button, it turns on'). Ideal for proverbs and 〜ばいい ('all you need to do is').",
                "تركّز على الشرط اللازم لتحقيق نتيجة منطقية. ممتازة للأمثال وصيغة 〜ばいい.",
                "Met l'accent sur la condition menant au résultat.",
                "Betont die Voraussetzung für ein Ergebnis.",
                "Enfatiza la condición necesaria para el resultado.",
                "侧重成立条件本身，常用于一般规律、谚语和ばいい。"
            ),
            politeForm = "安ければ買います。", casualForm = "安ければ買う。",
            positiveForm = "〜ば / 〜れば / 〜ければ", negativeForm = "〜なければ",
            conjugations = listOf(
                conj("Godan", "行けば", "読めば"),
                conj("Ichidan", "食べれば", "見れば"),
                conj("い-adj / Neg.", "大きければ", "来なければ")
            ),
            examples = listOf(
                ex("毎日練習すれば、必ず上手になります。", "毎日[まいにち]練習[れんしゅう]すれば、必[かなら]ず上手[じょうず]になります。",
                    mt("If you practice every day, you will surely improve.", "إذا تمرنت كل يوم فستتحسن حتماً.", "Si tu t'entraînes chaque jour, tu progresseras.", "Wenn du täglich übst, wirst du besser.", "Si practicas cada día, mejorarás.", "只要每天练习，一定会进步。"),
                    "Mainichi renshū sureba, kanarazu jōzu ni narimasu.")
            ),
            usageSituations = mt("Advice, general truths, asking 'what should I do?' (どうすればいい？).", "النصائح والحقائق العامة وسؤال (ماذا أفعل؟).", "Conseils et vérités générales.", "Ratschläge und Regeln.", "Consejos y reglas.", "提出条件、规律、询问怎么办。"),
            commonMistakes = "Adding a personal action command in Clause 2 when Clause 1 is an action verb (prefer たら for one-off commands).",
            exceptions = "With いい/ある/できる or stative verbs in Clause 1, Clause 2 can be anything (暇があれば来てください).",
            similarPatterns = listOf("〜たら", "〜と", "〜なら"),
            detailedComparison = "〜ば highlights the prerequisite condition ('as long as A holds'). 〜たら highlights sequence ('after A happens').",
            memoryTip = "Just remember どうすればいい？ ('If I do what, is it good?')",
            exercise = exercise("「もっと（＿＿＿）、間に合いますよ。」（急ぐ）",
                listOf("急げば", "急がれば", "急ぎば", "急ぐれば"), 0,
                mt("Godan 急ぐ → u→e+ば = 急げば.", "急ぐ تصبح 急げば.", "急ぐ → 急げば.", "急ぐ → 急げば.", "急ぐ → 急げば.", "急ぐ是五段动词，假定形为急げば。")),
            prerequisites = listOf("g_n5_011", "g_n4_014"),
            relatedIds = listOf("g_n4_014", "g_n4_016", "g_n4_017")
        ),
        lesson(
            id = "g_n4_016", orderIndex = 16, level = JlptLevel.N4,
            name = "〜と (Natural Consequence)", structure = "Plain non-past + と",
            formation = "V(dict./ない) + と | い-adj + と | N/な-adj + だと", topic = "Conditionals",
            meaning = mt("whenever; if (automatic/inevitable result)", "كلما / إذا (نتيجة تلقائية حتمية)", "dès que; à chaque fois que", "immer wenn; sobald", "siempre que; en cuanto", "一……就……（必然/自然结果）"),
            explanation = mt(
                "Used when B happens automatically and inevitably after A — directions, machines, natural laws, habits, and surprising past discoveries.",
                "تُستخدم عندما تكون النتيجة ب تلقائية وحتمية بعد أ — في الاتجاهات والآلات والقوانين الطبيعية.",
                "Exprime une conséquence automatique ou inévitable.",
                "Drückt automatische oder unvermeidbare Folgen aus.",
                "Expresa una consecuencia automática.",
                "表示前项引发必然、自然的后项结果（指路、机械、自然规律）。"
            ),
            politeForm = "右に曲がると駅があります。", casualForm = "右に曲がると駅がある。",
            positiveForm = "〜と", negativeForm = "〜ないと",
            conjugations = listOf(
                conj("Machine / Law", "ボタンを押すと動きます", "冬になると寒い"),
                conj("Directions", "まっすぐ行くと見えます", "角を曲がるとある")
            ),
            examples = listOf(
                ex("春になると、桜が咲きます。", "春[はる]になると、桜[さくら]が咲[さ]きます。",
                    mt("When spring comes, cherry blossoms bloom.", "عندما يحلّ الربيع تتفتح أزهار الكرز.", "Quand vient le printemps, les cerisiers fleurissent.", "Wenn der Frühling kommt, blühen die Kirschblüten.", "Cuando llega la primavera, florecen los cerezos.", "一到春天，樱花就开了。"),
                    "Haru ni naru to, sakura ga sakimasu.")
            ),
            usageSituations = mt("Giving street directions, operating machines, describing seasons.", "وصف الاتجاهات وتشغيل الآلات والفصول.", "Directions, machines, saisons.", "Wegbeschreibung, Maschinen.", "Direcciones y máquinas.", "指路、说明机器操作、季节变化。"),
            commonMistakes = "Ending Clause 2 with a command, invitation, request, or volition (*ボタンを押すとください).",
            exceptions = "No volition/command/request allowed after 〜と!",
            similarPatterns = listOf("〜たら", "〜ば", "〜なら"),
            detailedComparison = "と = automatic machine/nature rule. たら = flexible, allows requests & wishes.",
            memoryTip = "A → B like a vending machine: press button (と), drink drops out!",
            exercise = exercise("「この角を左に曲がる（＿＿＿）、郵便局が見えます。」",
                listOf("と", "なら", "のに", "ても"), 0,
                mt("Directions describe an inevitable visual outcome → 〜と.", "وصف الاتجاهات يأخذ 〜と.", "Directions → 〜と.", "Wegbeschreibung → 〜と.", "Direcciones → 〜と.", "指路描述必然结果用と。")),
            prerequisites = listOf("g_n4_014", "g_n4_015"),
            relatedIds = listOf("g_n4_014", "g_n4_017")
        ),
        lesson(
            id = "g_n4_017", orderIndex = 17, level = JlptLevel.N4,
            name = "〜なら (Contextual 'If')", structure = "Plain clause / Noun / な-adj + なら",
            formation = "V/い-adj (plain) + なら | N/な-adj (NO だ!) + なら", topic = "Conditionals",
            meaning = mt("if (assuming/based on what was just said)", "إذا كان الأمر كذلك / بالنسبة لـ", "si (selon le contexte)", "falls; wenn es um … geht", "si (según lo dicho)", "如果是……的话；要是……"),
            explanation = mt(
                "Picks up a topic or assumption introduced by the listener ('If you're going to Kyoto, try matcha!'). Unlike たら, Clause 2 can happen BEFORE Clause 1!",
                "تلتقط موضوعاً أو افتراضاً طرحه المخاطب. وعلى خلاف たら، يمكن أن يقع الفعل الثاني قبل الأول.",
                "Reprend un contexte donné ; B peut précéder A.",
                "Greift einen Kontext auf; B darf vor A stattfinden.",
                "Retoma una premisa; B puede ocurrir antes que A.",
                "承接对方话题或前提提出建议，后项可先于前项发生。"
            ),
            politeForm = "日本へ行くなら、春がおすすめです。", casualForm = "京都なら春がいいよ。",
            positiveForm = "〜なら", negativeForm = "〜ないなら",
            conjugations = listOf(
                conj("Noun", "寿司ならあの店がいい", "時間がないならまた今度"),
                conj("Verb", "行くなら教えて", "買うなら今がいい")
            ),
            examples = listOf(
                ex("北海道に行くなら、冬より夏の方がいいと思います。", "北海道[ほっかいどう]に行[い]くなら、冬[ふゆ]より夏[なつ]の方[ほう]がいいと思[おも]います。",
                    mt("If you're going to Hokkaido, I think summer is better than winter.", "إذا كنت ستذهب إلى هوكايدو فأعتقد أن الصيف أفضل من الشتاء.", "Si tu vas à Hokkaido, l'été est mieux que l'hiver.", "Wenn du nach Hokkaido fährst, ist der Sommer besser.", "Si vas a Hokkaido, mejor en verano.", "如果要去北海道，我觉得夏天比冬天好。"),
                    "Hokkaidō ni iku nara, fuyu yori natsu no hō ga ii to omoimasu.")
            ),
            usageSituations = mt("Travel tips, recommendations, replying to someone's plans.", "نصائح السفر والتوصيات والرد على خطط الآخرين.", "Recommandations et conseils.", "Tipps und Empfehlungen.", "Recomendaciones.", "根据对方打算给出建议。"),
            commonMistakes = "Adding だ before なら after nouns (*京都だなら → 京都なら).",
            exceptions = "Can use のなら / んなら with verbs/adjectives for softer nuance.",
            similarPatterns = listOf("〜たら", "〜ば", "〜と"),
            detailedComparison = "Going to Kyoto: buy a map BEFORE going → 行くなら. Arrive in Kyoto: send me a photo AFTER arriving → 行ったら.",
            memoryTip = "なら = 'As for that scenario...' (perfect for advice!).",
            exercise = exercise("「美味しいラーメンを食べたい（＿＿＿）、駅の北口のお店がいいよ。」",
                listOf("なら", "と", "ながら", "あとで"), 0,
                mt("Offering a recommendation based on someone's stated wish → なら.", "تقديم توصية بناءً على رغبة المخاطب ← なら.", "Recommandation selon un souhait → なら.", "Empfehlung auf Wunsch → なら.", "Recomendación → なら.", "承接对方愿望给建议用なら。")),
            prerequisites = listOf("g_n4_014", "g_n4_015", "g_n4_016"),
            relatedIds = listOf("g_n4_014")
        ),
        lesson(
            id = "g_n4_018", orderIndex = 18, level = JlptLevel.N4,
            name = "〜ようになる (Come to / Change)", structure = "V(potential / dict. / ない) + ようになる",
            formation = "V(dict. / ない) + ようになる / なりました", topic = "Change",
            meaning = mt("to come to be able to; reach a state of", "يصبح قادراً على / يبدأ بالاعتياد على", "finir par pouvoir; arriver à", "dazu kommen; allmählich können", "llegar a poder", "变得能够……；开始养成……"),
            explanation = mt(
                "Describes a gradual change in ability or habit over time (e.g., 漢字が読めるようになった = I've become able to read kanji).",
                "تصف تغيّراً تدريجياً في القدرة أو العادة بمرور الوقت.",
                "Décrit un changement progressif de capacité ou d'habitude.",
                "Beschreibt eine allmähliche Entwicklung.",
                "Describe un cambio gradual en habilidad o hábito.",
                "表示能力或习惯随时间逐渐变化。"
            ),
            politeForm = "日本語が話せるようになりました。", casualForm = "話せるようになった。",
            positiveForm = "〜ようになる", negativeForm = "〜なくなる / 〜ないようになる",
            conjugations = listOf(
                conj("New ability", "泳げるようになりました", "泳げるようになった"),
                conj("Lost habit", "食べなくなりました", "食べなくなった")
            ),
            examples = listOf(
                ex("最近は朝早く起きられるようになりました。", "最近[さいきん]は朝早[あさはや]く起[お]きられるようになりました。",
                    mt("Lately I've become able to wake up early.", "أصبحت مؤخراً قادراً على الاستيقاظ مبكراً.", "Récemment j'arrive à me lever tôt.", "Seit kurzem kann ich früh aufstehen.", "Últimamente logro despertarme temprano.", "最近我变得能够早起了。"),
                    "Saikin wa asa hayaku okirareru yō ni narimashita.")
            ),
            usageSituations = mt("Tracking learning progress, lifestyle shifts, children growing up.", "متابعة تقدم التعلم وتغير العادات.", "Progrès et évolutions.", "Fortschritt und Wandel.", "Progreso y cambios.", "学习进步、生活习惯转变。"),
            commonMistakes = "Using 〜ようにする (effort) when describing a natural result (ようになった).",
            exceptions = "With negative past change, 〜なくなる (won't do anymore) is often shorter and more natural.",
            similarPatterns = listOf("〜ようにする", "〜ことになる"),
            detailedComparison = "ようになる = gradual natural shift (result). ようにする = conscious ongoing effort.",
            memoryTip = "なる = 'become': you gradually BECAME able to!",
            exercise = exercise("「毎日練習して、やっと自転車に（＿＿＿）ようになりました。」",
                listOf("乗れる", "乗る", "乗って", "乗ろう"), 0,
                mt("Use potential form (乗れる) + ようになる for gaining a new skill.", "مع اكتساب مهارة نستخدم صيغة القدرة + ようになる.", "Potentiel + ようになる.", "Potenzialform + ようになる.", "Potencial + ようになる.", "表示变得会做某事，接可能态＋ようになる。")),
            prerequisites = listOf("g_n4_009"),
            relatedIds = listOf("g_n4_019", "g_n4_020")
        ),
        lesson(
            id = "g_n4_019", orderIndex = 19, level = JlptLevel.N4,
            name = "〜ようにする (Make an Effort)", structure = "V(dict. / ない) + ようにする",
            formation = "V(dict. / ない) + ようにする / ようにしている", topic = "Habits",
            meaning = mt("make an effort to; make a habit of", "يحرص على / يحاول أن يعتاد على", "s'efforcer de", "sich bemühen zu", "esforzarse por", "尽量做到；养成习惯"),
            explanation = mt(
                "Shows conscious, ongoing effort toward a behavior or habit. With 〜ようにしている, it expresses an established routine.",
                "يدل على جهد واعٍ ومستمر لتكوين عادة. وصيغة 〜ようにしている تدل على عادة راسخة.",
                "Montre un effort conscient et régulier vers une habitude.",
                "Zeigt bewusste Anstrengung für eine Gewohnheit.",
                "Muestra esfuerzo consciente para crear un hábito.",
                "表示有意识地努力做到；〜ようにしている表示已成为习惯。"
            ),
            politeForm = "運動するようにしています", casualForm = "運動するようにしてる",
            positiveForm = "〜ようにする", negativeForm = "〜ないようにする",
            conjugations = listOf(
                conj("Effort", "食べるようにします", "食べるようにする"),
                conj("Habit", "食べるようにしています", "食べるようにしている"),
                conj("Avoidance", "食べないようにしています", "食べないようにしている")
            ),
            examples = listOf(
                ex("毎日少しは漢字を書くようにしています。", "毎日[まいにち]少[すこ]しは漢字[かんじ]を書[か]くようにしています。",
                    mt("I make a habit of writing a little kanji every day.", "أحرص على كتابة بعض الكانجي يومياً.", "Je m'efforce d'écrire quelques kanji chaque jour.", "Ich schreibe täglich ein paar Kanji.", "Procuro escribir algo de kanji cada día.", "我尽量每天都写点汉字。"),
                    "Mainichi sukoshi wa kanji o kaku yō ni shite imasu.")
            ),
            usageSituations = mt("New Year's resolutions, health advice, study routines.", "القرارات الشخصية والنصائح الصحية وعادات الدراسة.", "Résolutions, santé, routine.", "Vorsätze, Gesundheit.", "Propósitos y rutinas.", "用于个人目标、健康习惯、学习计划。"),
            commonMistakes = "Confusing 〜ようにする (ongoing effort) with 〜ことにする (one-time decision).",
            exceptions = "Use potential verb form with ようになる, NOT ようにする.",
            similarPatterns = listOf("〜ことにする", "〜ようになる"),
            detailedComparison = "ようにする = ongoing effort to shape a behavior. ことにする = deciding to do a concrete action.",
            memoryTip = "Aim your compass toward the habit you want to build.",
            exercise = exercise("「寝る前にスマホを見（＿＿＿）にしています。」",
                listOf("ないよう", "るよう", "たよう", "ないこと"), 0,
                mt("V(ない) + ようにする means making an effort NOT to do something.", "صيغة النفي V(ない) + ようにする تعني الحرص على تجنب الفعل.", "V(ない) + ようにする = éviter.", "V(ない) + ようにする = vermeiden.", "V(ない) + ようにする = evitar.", "Vない＋ようにする表示尽量不做某事。")),
            prerequisites = listOf("g_n5_014", "g_n4_018"),
            relatedIds = listOf("g_n4_020")
        ),
        lesson(
            id = "g_n4_020", orderIndex = 20, level = JlptLevel.N4,
            name = "〜ことにする / 〜ことになる", structure = "V(dict. / ない) + ことにする / ことになる",
            formation = "My decision: ことにする | External rule/outcome: ことになる", topic = "Decisions",
            meaning = mt("decide to (personal) vs. it has been decided (external)", "يقرر شخصياً مقابل تقرر خارجياً", "décider de vs il est décidé que", "entscheiden vs. es wurde entschieden", "decidir vs. se decidió", "决定（主观）与决定下来（客观）"),
            explanation = mt(
                "ことにする expresses a choice YOU actively make. ことになる expresses a decision or outcome imposed by external rules, your company, or circumstances.",
                "ことにする للقرار الشخصي الذي تتخذه بنفسك. ことになる لقرار فرضته الظروف أو جهة خارجية.",
                "ことにする = choix personnel ; ことになる = décision extérieure.",
                "ことにする = eigene Entscheidung; ことになる = äußere Entscheidung.",
                "ことにする = decisión propia; ことになる = decisión externa.",
                "ことにする表自己决定；ことになる表客观安排或他人决定。"
            ),
            politeForm = "日本へ留学することにしました / なりました。", casualForm = "留学することにした / なった。",
            positiveForm = "ことにする / ことになる", negativeForm = "ないことにする / ないことになる",
            conjugations = listOf(
                conj("Personal choice", "毎日走ることにしました", "走ることにした"),
                conj("External decision", "転勤することになりました", "転勤することになった")
            ),
            examples = listOf(
                ex("来月から大阪で働くことになりました。", "来月[らいげつ]から大阪[おおさか]で働[はたら]くことになりました。",
                    mt("It has been decided that I will work in Osaka starting next month.", "تقرر أن أعمل في أوساكا بدءاً من الشهر القادم.", "Il a été décidé que je travaillerai à Osaka.", "Es steht fest, dass ich ab nächstem Monat in Osaka arbeite.", "Se ha decidido que trabajaré en Osaka.", "定下来我从下个月起在大阪工作了。"),
                    "Raigetsu kara Ōsaka de hataraku koto ni narimashita.")
            ),
            usageSituations = mt("Announcing job transfers, diet decisions, event rules.", "إعلان قرارات العمل والنظام الغذائي والقواعد.", "Annonces, règles, choix.", "Jobwechsel, Entscheidungen.", "Anuncios y decisiones.", "宣布工作变动、个人决定、规则。"),
            commonMistakes = "Using ことにしました for a company transfer — that sounds like you unilaterally chose it!",
            exceptions = "In polite customer/business announcements, Japanese often softens personal decisions into 〜ことになりました.",
            similarPatterns = listOf("〜ようにする", "〜ことにしている"),
            detailedComparison = "する = I chose it. なる = it ended up that way / someone else decided.",
            memoryTip = "する = active 'I do it'. なる = passive 'it becomes so'.",
            exercise = exercise("「会社の決定で、来週出張する（＿＿＿）。」",
                listOf("ことになりました", "ことにしました", "ようになりました", "ようにしました"), 0,
                mt("Company decision (external) → ことになりました.", "قرار الشركة الخارجي ← ことになりました.", "Décision externe → ことになりました.", "Äußere Entscheidung → ことになりました.", "Decisión externa → ことになりました.", "公司决定属于客观安排，用ことになりました。")),
            prerequisites = listOf("g_n4_019"),
            relatedIds = listOf("g_n3_017")
        ),
        lesson(
            id = "g_n4_021", orderIndex = 21, level = JlptLevel.N4,
            name = "Passive Form (受身形)", structure = "G1: u→a+れる | G2: る→られる | G3: される・こられる",
            formation = "叱る→叱られる | 褒める→褒められる | する→される | 来る→こられる", topic = "Voice",
            meaning = mt("passive voice (including 'suffering passive')", "المبني للمجهول (بما فيه التضرر)", "voix passive", "Passiv", "voz pasiva", "被动形（含受害被动）"),
            explanation = mt(
                "Marks the person affected by someone else's action (agent takes に). Uniquely, Japanese also uses 'suffering passive' with intransitive verbs (雨に降られた = I got rained on).",
                "يُستخدم حين يتأثر الفاعل بفعل الآخرين (ويُسبق الفاعل بـ に). وتنفرد اليابانية بصيغة التضرر (雨に降られた).",
                "Voix passive, incluant le passif de désagrément (雨に降られた).",
                "Passiv inklusive Leidenspassiv.",
                "Pasiva, incluida la pasiva de perjuicio.",
                "表示动作承受者；日语特有“受害被动”（如被雨淋）。"
            ),
            politeForm = "先生に褒められました。", casualForm = "先生に褒められた。",
            positiveForm = "〜れる / 〜られる", negativeForm = "〜れない / 〜られない",
            conjugations = listOf(
                conj("Godan", "叱られる / 踏まれる", "言われる"),
                conj("Ichidan", "褒められる", "食べられる"),
                conj("Irregular", "される", "こられる")
            ),
            examples = listOf(
                ex("帰りに急に雨に降られて、びしょ濡れになった。", "帰[かえ]りに急[きゅう]に雨[あめ]に降[ふ]られて、びしょ濡[ぬ]れになった。",
                    mt("On the way home I got caught in sudden rain and was soaked.", "فاجأني المطر في طريق العودة وابتللت تماماً.", "Je me suis fait tremper par la pluie.", "Ich wurde auf dem Heimweg vom Regen durchnässt.", "Me cayó un aguacero de vuelta a casa.", "回家路上突然被雨淋成了落汤鸡。"),
                    "Kaeri ni kyū ni ame ni furarete, bishonure ni natta.")
            ),
            usageSituations = mt("Being praised/scolded, crowded trains, historical facts, news.", "المدح أو التوبيخ والأخبار والحقائق التاريخية.", "Éloges, désagréments, faits.", "Lob, Kritik, Nachrichten.", "Elogios, quejas, noticias.", "被表扬/批评、遭遇不便、客观报道。"),
            commonMistakes = "Remember Group 2 passive (食べられる) looks identical to potential — rely on context & particle に!",
            exceptions = "Passive verbs all conjugate as Group 2 (Ichidan).",
            similarPatterns = listOf("Causative", "Causative-Passive"),
            detailedComparison = "Mark the doer with に (or によって for creations/inventions: この本は夏目漱石によって書かれた).",
            memoryTip = "G1 'a-れる' (same stem as ない-form!). G2 'られる'.",
            exercise = exercise("「満員電車で足を（＿＿＿）。」（踏む・受身）",
                listOf("踏まれました", "踏ませました", "踏みました", "踏めました"), 0,
                mt("踏む → 踏ま + れる = got my foot stepped on.", "踏む ← 踏まれました.", "踏む → 踏まれました.", "踏む → 踏まれました.", "踏む → 踏まれました.", "踏む的被动形是踏まれました。")),
            prerequisites = listOf("g_n5_014"),
            relatedIds = listOf("g_n4_022")
        ),
        lesson(
            id = "g_n4_022", orderIndex = 22, level = JlptLevel.N4,
            name = "Causative Form (使役形)", structure = "G1: u→a+せる | G2: る→させる | G3: させる・こさせる",
            formation = "行く→行かせる | 食べる→食べさせる | する→させる | 来る→こさせる", topic = "Voice",
            meaning = mt("make / let someone do something", "يجعل أو يسمح لشخص بفعل شيء", "faire faire / laisser faire", "jemanden etw. tun lassen", "hacer / dejar hacer", "使役形（让、允许、迫使）"),
            explanation = mt(
                "Used for both 'make' (obligation) and 'let' (permission). Pair with 〜ていただけますか / 〜てください to politely ask permission ('Please let me...').",
                "تُستخدم بمعنى (يُجبر/يجعل) أو (يسمح). ومع 〜てください تطلب الإذن بأدب (اسمح لي أن...).",
                "Exprime « obliger à » ou « permettre de ».",
                "Bedeutet ‚machen lassen‘ oder ‚erlauben‘.",
                "Significa 'obligar a' o 'permitir'.",
                "表示“让/使/允许某人做某事”；加てください可礼貌请求许可。"
            ),
            politeForm = "少し休ませてください。", casualForm = "休ませて。",
            positiveForm = "〜せる / 〜させる", negativeForm = "〜せない / 〜させない",
            conjugations = listOf(
                conj("Godan", "書かせる", "行かせる"),
                conj("Ichidan", "食べさせる", "見させる"),
                conj("Irregular", "させる", "こさせる")
            ),
            examples = listOf(
                ex("母は子供に毎日野菜を食べさせます。", "母[はは]は子供[こども]に毎日[まいにち]野菜[やさい]を食[た]べさせます。",
                    mt("The mother makes her child eat vegetables every day.", "تجعل الأم طفلها يأكل الخضار يومياً.", "La mère fait manger des légumes à son enfant.", "Die Mutter lässt ihr Kind täglich Gemüse essen.", "La madre hace que su hijo coma verduras.", "妈妈让孩子每天吃蔬菜。"),
                    "Haha wa kodomo ni mainichi yasai o tabesasemasu.")
            ),
            usageSituations = mt("Parenting, management, polite offers ('let me introduce myself' = 自己紹介させてください).", "التربية والإدارة وطلب الإذن المهذب.", "Autorité, permission polie.", "Erlaubnis, Auftrag.", "Permiso y autoridad.", "长辈/上司指令及礼貌请求“请允许我”。"),
            commonMistakes = "Remember Godan う→わ (笑う → 笑わせる, 買う → 買わせる).",
            exceptions = "Causative verbs conjugate as Group 2 (Ichidan). Also pairs with Passive → Causative-Passive (行かせられる = forced to go).",
            similarPatterns = listOf("Passive", "〜てくれる"),
            detailedComparison = "Mark the person doing the action with に (intransitive: に or を depending on coercion vs. permission).",
            memoryTip = "Build off the ない-stem and add せる (G1) / させる (G2)!",
            exercise = exercise("「すみません、今日は早く（＿＿＿）ください。」（帰る・許可）",
                listOf("帰らせて", "帰られて", "帰って", "帰らせてみ"), 0,
                mt("帰る (Godan) → 帰らせる → 帰らせてください (please let me go home early).", "帰る ← 帰らせてください.", "帰る → 帰らせてください.", "帰る → 帰らせてください.", "帰る → 帰らせてください.", "帰る的使役形是帰らせる。")),
            prerequisites = listOf("g_n4_021"),
            relatedIds = listOf("g_n4_021")
        ),
        lesson(
            id = "g_n4_023", orderIndex = 23, level = JlptLevel.N4,
            name = "〜てあげる・〜てくれる・〜てもらう (Favors)", structure = "V(て) + あげる / くれる / もらう",
            formation = "V(て) + あげる (I do for you) | くれる (you do for me) | もらう (I receive favor)", topic = "Giving & Receiving",
            meaning = mt("to do a favor for / have someone do a favor", "يقدّم معروفاً / يُقدَّم لي معروف / أطلب من أحد أن يفعل", "rendre service / se faire aider", "einen Gefallen tun / bekommen", "hacer / recibir un favor", "为……做 / 给我做 / 请人做"),
            explanation = mt(
                "One of Japanese's most important social frameworks. あげる points away from you; くれる points toward you (with gratitude); もらう centers the receiver ('I got X to do...').",
                "من أهم قواعد الأدب الاجتماعي في اليابانية؛ تحدد اتجاه المعروف بين المتحدث والآخرين.",
                "Exprime la direction d'un service et la gratitude.",
                "Zeigt die Richtung eines Gefallens und Dankbarkeit.",
                "Expresa la dirección del favor y gratitud.",
                "日语核心授受表达，清晰体现恩惠流向与感谢视角。"
            ),
            politeForm = "友達が荷物を運んでくれました。", casualForm = "友達が手伝ってくれた。",
            positiveForm = "〜てくれる", negativeForm = "〜てくれない",
            conjugations = listOf(
                conj("Give", "教えてあげる", "教えてあげた"),
                conj("Receive (subject=giver)", "教えてくれる", "教えてくれた"),
                conj("Receive (subject=me)", "教えてもらう", "教えてもらった")
            ),
            examples = listOf(
                ex("先生に作文を直してもらいました。", "先生[せんせい]に作文[さくぶん]を直[なお]してもらいました。",
                    mt("I had my teacher correct my essay.", "صحّح لي المعلم موضوع الإنشاء.", "Le professeur a corrigé ma rédaction.", "Der Lehrer hat meinen Aufsatz korrigiert.", "El profesor me corrigió la redacción.", "老师帮我修改了作文。"),
                    "Sensei ni sakubun o naoshite moraimashita.")
            ),
            usageSituations = mt("Thanking friends, offering help, explaining who helped whom.", "الشكر وعرض المساعدة.", "Remercier, proposer son aide.", "Danken, helfen.", "Agradecer y ayudar.", "表达感谢、主动帮忙、说明受惠。"),
            commonMistakes = "Avoid saying 〜てあげましょう to superiors (sounds patronizing); say お手伝いしましょうか.",
            exceptions = "Respectful equivalents: くださる (for くれる), いただく (for もらう).",
            similarPatterns = listOf("〜ていただけますか"),
            detailedComparison = "友達が教えてくれた (friend kindly taught me) vs 友達に教えてもらった (I got my friend to teach me).",
            memoryTip = "くれ = comes to me! もら = I got it!",
            exercise = exercise("「兄が駅まで車で送って（＿＿＿）。」",
                listOf("くれました", "あげました", "もらいました", "させました"), 0,
                mt("Subject is 兄 (doing a favor FOR me) → くれました.", "الفاعل هو الأخ وهو يقدّم معروفاً لي ← くれました.", "兄 agit pour moi → くれました.", "Bruder tut mir einen Gefallen → くれました.", "Mi hermano me hace un favor → くれました.", "哥哥为我做事，主语是哥哥，用くれました。")),
            prerequisites = listOf("g_n5_015"),
            relatedIds = listOf("g_n4_021")
        ),
        lesson(
            id = "g_n4_024", orderIndex = 24, level = JlptLevel.N4,
            name = "〜させられる (Causative-Passive)", structure = "V(causative) → Passive",
            formation = "G1: う→あせられる (or あされる) | G2: させられる | する→させられる", topic = "Conjugation",
            meaning = mt("to be forced / made to do", "أُجبر على فعل", "être forcé de faire", "gezwungen werden zu", "verse obligado a", "被迫做……"),
            explanation = mt(
                "Combines Causative (make someone do) + Passive (suffer an action) to express doing something unwillingly under someone else's authority or circumstance.",
                "تجمع السببية والمبني للمجهول للتعبير عن الإجبار على فعل شيء دون رغبة.",
                "Combine causatif et passif pour l'obligation subie.",
                "Kombiniert Kausativ und Passiv für Zwang.",
                "Combina causativo y pasivo para expresar obligación.",
                "使役＋被动，表达“被迫、不得不做某事”的无奈。"
            ),
            politeForm = "毎日残業させられています。", casualForm = "野菜を食べさせられた。",
            positiveForm = "〜させられる", negativeForm = "〜させられない",
            conjugations = listOf(
                conj("Godan", "待たされる (short)", "飲まされる"),
                conj("Ichidan", "食べさせられる", "覚えさせられる")
            ),
            examples = listOf(
                ex("部長に長い会議に出させられました。", "部長[ぶちょう]に長[なが]い会議[かいぎ]に出[で]させられました。",
                    mt("The manager made me attend a long meeting.", "أجبرني المدير على حضور اجتماع طويل.", "Le chef m'a obligé à assister à une longue réunion.", "Der Chef ließ mich an einem langen Meeting teilnehmen.", "El jefe me obligó a ir a una reunión larga.", "部长让我参加了很长的会议。"),
                    "Buchō ni nagai kaigi ni desaseraremashita.")
            ),
            usageSituations = mt("Complaints about bosses/school, childhood memories, involuntary tasks.", "الشكوى من الضغوط أو الذكريات.", "Contraintes scolaires ou pro.", "Zwang, Schule, Arbeit.", "Obligaciones.", "表达被迫加班、罚站、被父母要求等。"),
            commonMistakes = "Godan verbs NOT ending in す commonly shorten あせられる → あされる (待たされる, 走らされる).",
            exceptions = "Verbs ending in す (e.g., 話す) keep the full form 話させられる.",
            similarPatterns = listOf("Passive Form", "Causative Form"),
            detailedComparison = "先生に書かせられた = forced to write (resentful). 先生に書いてもらった = kindly helped.",
            memoryTip = "Double pain: someone makes you (させ) + you endure it (られ)!",
            exercise = exercise("「子供の頃、嫌いなピーマンを食べ（＿＿＿）。」",
                listOf("させられました", "られました", "させました", "てあげました"), 0,
                mt("Forced to eat disliked peppers → causative-passive 食べさせられました.", "أُجبرت على الأكل ← させられました.", "Forcé à manger → 食べさせられました.", "Gezwungen → 食べさせられました.", "Obligado → 食べさせられました.", "被迫吃讨厌的青椒，用させられました。")),
            prerequisites = listOf("g_n4_021", "g_n4_022"),
            relatedIds = listOf("g_n4_022")
        ),
        lesson(
            id = "g_n4_025", orderIndex = 25, level = JlptLevel.N4,
            name = "〜かどうか (Whether Or Not)", structure = "Plain clause + かどうか",
            formation = "V/い-adj (plain) + かどうか | N/な-adj (NO だ!) + かどうか", topic = "Clauses",
            meaning = mt("whether or not", "ما إذا كان ... أم لا", "si ... ou non", "ob ... oder nicht", "si ... o no", "是否……"),
            explanation = mt(
                "Embeds a yes/no question inside a larger sentence ('I don't know whether it will rain'). Always drop だ after nouns and na-adjectives before かどうか.",
                "تدمج سؤال نعم/لا داخل جملة أكبر (لا أعرف إن كان سيمطر أم لا). احذف だ مع الأسماء وصفات な.",
                "Intègre une question fermée (sans だ après nom/na).",
                "Bettet eine Ja/Nein-Frage ein (ohne だ).",
                "Inserta una pregunta de sí/no (sin だ).",
                "将一般疑问句嵌入主句中，名词/な形容词后不加だ。"
            ),
            politeForm = "本当かどうかわかりません。", casualForm = "行けるかどうか調べる。",
            positiveForm = "〜かどうか", negativeForm = "N/A",
            conjugations = listOf(
                conj("Verb / い-adj", "届くかどうか", "安いかどうか"),
                conj("Noun / な-adj", "安全かどうか", "本当かどうか")
            ),
            examples = listOf(
                ex("明日晴れるかどうか、天気予報を見ます。", "明日[あした]晴[は]れるかどうか、天気予報[てんきよほう]を見[み]ます。",
                    mt("I will check the forecast to see whether it will be sunny tomorrow.", "سأتابع النشرة الجوية لأعرف إن كان الجو صحواً غداً أم لا.", "Je regarde la météo pour voir s'il fera beau.", "Ich prüfe den Wetterbericht, ob es morgen sonnig wird.", "Miraré el pronóstico para ver si hará sol.", "我会看天气预报确认明天是否晴天。"),
                    "Ashita hareru ka dō ka, tenki yohō o mimasu.")
            ),
            usageSituations = mt("Checking schedules, verifying facts, polite indirect questions.", "التحقق من المواعيد والحقائق.", "Vérifications, doutes.", "Nachfragen, Prüfen.", "Verificaciones.", "确认信息、表达不确定。"),
            commonMistakes = "Adding だ before かどうか (*本当だかどうか is wrong!).",
            exceptions = "Can be used with an explicit opposite too: 行けるか行けないか.",
            similarPatterns = listOf("〜か（embedded wh-question）"),
            detailedComparison = "何時に始まるかわかりません (wh-question uses plain か). 始まるかどうかわかりません (yes/no uses かどうか).",
            memoryTip = "か = yes? どうか = or not?",
            exercise = exercise("「この水が安全（＿＿＿）確認してください。」",
                listOf("かどうか", "だかどうか", "なかどうか", "のかどうか"), 0,
                mt("Na-adjectives drop だ/な before かどうか: 安全かどうか.", "صفات な تحذف だ قبل かどうか.", "Sans だ/な avant かどうか.", "Ohne だ/な vor かどうか.", "Sin だ/な antes de かどうか.", "な形容词直接接かどうか。")),
            prerequisites = listOf("g_n5_008", "g_n5_010"),
            relatedIds = listOf("g_n4_012")
        ),
        lesson(
            id = "g_n4_026", orderIndex = 26, level = JlptLevel.N4,
            name = "〜やすい / 〜にくい (Easy To / Hard To)", structure = "V(ます-stem) + やすい / にくい",
            formation = "V(ます-stem) + やすい (easy) | にくい (hard) — conjugates as い-adj", topic = "Expressions",
            meaning = mt("easy to do / hard to do", "سهل (القيام به) / صعب (القيام به)", "facile à / difficile à", "leicht zu / schwer zu", "fácil de / difícil de", "容易…… / 难以……"),
            explanation = mt(
                "Attaches to the verb stem to describe inherent usability or likelihood (読みやすい = easy to read, 忘れにくい = hard to forget). Both conjugate as regular い-adjectives.",
                "تتصل بجذر الفعل لوصف سهولة أو صعوبة الفعل (مثل سهل القراءة). تُصرّف كصفة い.",
                "Décrit la facilité ou difficulté d'une action.",
                "Beschreibt, wie leicht oder schwer etwas geht.",
                "Describe facilidad o dificultad de una acción.",
                "接动词连用形，描述性质上的易/难，按い形容词变形。"
            ),
            politeForm = "このペンはとても書きやすいです。", casualForm = "この道は分かりにくい。",
            positiveForm = "〜やすい / 〜にくい", negativeForm = "〜やすくない / 〜にくくない",
            conjugations = listOf(
                conj("Easy", "使いやすい", "見やすくする"),
                conj("Hard", "割れにくい", "聞きにくかった")
            ),
            examples = listOf(
                ex("説明が丁寧で、とても理解しやすいです。", "説明[せつめい]が丁寧[ていねい]で、とても理解[りかい]しやすいです。",
                    mt("The explanation is thorough and very easy to understand.", "الشرح مفصّل وسهل الفهم جداً.", "L'explication est claire et très facile à comprendre.", "Die Erklärung ist gründlich und sehr leicht verständlich.", "La explicación es clara y muy fácil de entender.", "解释细致，非常容易理解。"),
                    "Setsumei ga teinei de, totemo rikai shiyasui desu.")
            ),
            usageSituations = mt("UI/product reviews, feedback, weather/materials ('easy to break').", "تقييم التطبيقات والمنتجات والملاحظات.", "Avis produits, UX.", "Bewertungen, Feedback.", "Reseñas y comentarios.", "产品评价、易用性描述、性质说明。"),
            commonMistakes = "Remember やすい/にくい describe inherent qualities or tendencies, not personal skill.",
            exceptions = "Can also mean 'prone to' (風邪をひきやすい = catches colds easily).",
            similarPatterns = listOf("〜ずらい", "〜やすい"),
            detailedComparison = "分かりやすい = inherently clear/easy to grasp. 簡単だ = generally simple.",
            memoryTip = "やすい = friendly/smooth (易), にくい = stubborn/resistant!",
            exercise = exercise("「このアプリは操作がとても使い（＿＿＿）です。」",
                listOf("やすい", "やさしい", "いい", "すぎる"), 0,
                mt("Verb stem 使い + やすい = easy to use.", "使い + やすい = سهل الاستخدام.", "使いやすい = facile d'usage.", "使いやすい = benutzerfreundlich.", "使いやすい = fácil de usar.", "使いやすい＝好用。")),
            prerequisites = listOf("g_n5_010", "g_n5_012"),
            relatedIds = listOf("g_n5_030")
        ),
        lesson(
            id = "g_n4_027",
            orderIndex = 27,
            level = JlptLevel.N4,
            name = "〜のに (Purpose / For Doing)",
            structure = "V(dict.) + のに + (Evaluation / Necessity / Time)",
            formation = "Dictionary-form verb + のに + 使う / かかる / 便利 / 必要 / いい",
            topic = "Purpose",
            meaning = mt(
                "For doing; in order to; for the purpose of (measuring tool use, time, or suitability).",
                "من أجل فعل كذا؛ لغرض (للاستخدام أو الوقت أو الملاءمة).",
                "Pour faire ; afin de (usage, temps, utilité).",
                "Um zu; für das Tun von (Zweck, Zeit, Eignung).",
                "Para hacer; con el fin de (uso, tiempo, utilidad).",
                "用于做……；为了……（说明用途、所需时间或合适程度）。"
            ),
            explanation = mt(
                "Unlike the N3 contrastive 〜のに ('even though'), this N4 pattern pairs V(dict.) + の with particle に to express purpose before predicates like 使う, 時間がかかる, 便利だ, 必要だ, or 役に立つ.",
                "على خلاف 〜のに التي تعني (بالرغم من)، تُستخدم هذه الصيغة مع أفعال وصفات مثل 使う و時間がかかる و便利だ لبيان الغرض أو المنفعة.",
                "À ne pas confondre avec 〜のに (« bien que ») : ici の nominalise le verbe et に indique le but avant 使う, 便利だ, etc.",
                "Nicht verwechseln mit 〜のに („obwohl“): hier steht のに für den Zweck vor 使う, 時間がかかる, 便利だ usw.",
                "No confundir con 〜のに («aunque»): aquí indica propósito antes de 使う, 時間がかかる, 便利だ.",
                "不同于表示转折“尽管”的〜のに，此处のに前接动词辞书形，后接使う、かかる、便利、必要等表示用途或目的。"
            ),
            politeForm = "このアプリは漢字を覚えるのに便利です。",
            casualForm = "このアプリは漢字を覚えるのに便利だ。",
            positiveForm = "駅まで歩くのに20分かかります。",
            negativeForm = "これは旅行に持っていくのにあまり良くないです。",
            conjugations = listOf(
                conj("Time needed", "作るのに1時間かかります", "作るのに1時間かかる"),
                conj("Suitability", "勉強するのに静かでいいです", "勉強するのに静かでいい"),
                conj("Utility", "切るのにこのハサミを使います", "切るのにこのハサミを使う"),
                conj("Necessity", "住むのに広い部屋が必要です", "住むのに広い部屋が必要だ")
            ),
            examples = listOf(
                ex("この辞書は専門用語を調べるのにとても便利です。", "この辞書[じしょ]は専門用語[せんもんようご]を調[しら]べるのにとても便利[べんり]です。",
                    mt("This dictionary is very convenient for looking up technical terms.", "هذا القاموس مفيد جداً للبحث عن المصطلحات التخصصية.", "Ce dictionnaire est très pratique pour chercher des termes techniques.", "Dieses Wörterbuch ist sehr praktisch für Fachbegriffe.", "Este diccionario es muy práctico para buscar términos técnicos.", "这本词典用来查专业术语非常方便。"),
                    "Kono jisho wa senmon yōgo o shiraberu no ni totemo benri desu."),
                ex("空港へ行くのに電車で45分かかります。", "空港[くうこう]へ行[い]くのに電車[でんしゃ]で45分[よんじゅうごふん]かかります。",
                    mt("It takes 45 minutes by train to get to the airport.", "يستغرق الوصول إلى المطار 45 دقيقة بالقطار.", "Il faut 45 minutes en train pour aller à l'aéroport.", "Es dauert 45 Minuten mit dem Zug zum Flughafen.", "Se tarda 45 minutos en tren al aeropuerto.", "坐电车去机场需要45分钟。"),
                    "Kūkō e iku no ni densha de yonjūgofun kakarimasu.")
            ),
            usageSituations = mt("Explaining tools, apps, travel durations, costs, and prerequisites.", "شرح استخدام الأدوات والمدة الزمنية والتكلفة.", "Outils, durée, utilité.", "Werkzeuge, Zeitaufwand, Nutzen.", "Herramientas, duración, utilidad.", "介绍工具用途、耗时、所需条件。"),
            commonMistakes = "Only use purpose 〜のに with non-volitional evaluative predicates (便利, かかる, 必要). Use 〜ために for volitional goals like 'I study to go to Japan'.",
            exceptions = "With nouns, omit の and simply use に (運動にいい靴).",
            similarPatterns = listOf("〜ために", "〜ように"),
            detailedComparison = "〜のに = evaluation/duration/tool ('useful for X'). 〜ために = conscious intention ('in order to achieve X').",
            memoryTip = "Check the tail: 便利 / かかる / 使う / 必要 → purpose のに!",
            exercise = exercise("「この説明書を理解する（＿＿＿）かなり時間がかかった。」",
                listOf("のに", "のが", "から", "ので"), 0,
                mt("Use のに before かかる to state the purpose of the time spent.", "استخدم のに قبل かかる لبيان الغرض من الوقت المستغرق.", "Utiliser のに devant かかる.", "のに vor かかる für den Zweck.", "のに antes de かかる.", "在かかる前用のに表示耗时做某事。")),
            prerequisites = listOf("g_n5_006", "g_n5_010"),
            relatedIds = listOf("g_n5_033", "g_n3_012")
        ),
        lesson(
            id = "g_n4_028",
            orderIndex = 28,
            level = JlptLevel.N4,
            name = "〜てみせる (Show / Prove One Can Do)",
            structure = "V(て-form) + みせる",
            formation = "Verb て-form + みせる (polite: みせます)",
            topic = "Determination",
            meaning = mt(
                "To do something for someone to see; to vow/prove that one will succeed at doing something.",
                "فعل شيء ليرى الآخرون؛ التعهّد بإثبات القدرة على النجاح.",
                "Montrer que l'on est capable de ; prouver qu'on va y arriver.",
                "Zeigen, dass man es schafft; beweisen.",
                "Demostrar que se puede; prometer lograrlo.",
                "做给……看；一定要做到（表达强烈决心）。"
            ),
            explanation = mt(
                "While 〜てみる means 'try doing', changing みる to its transitive counterpart みせる expresses doing something visibly to demonstrate a skill or declaring strong resolve ('I'll prove I can do it!').",
                "بينما تعني 〜てみる (جرّب)، فإن 〜てみせる تُستخدم لإظهار فعل ما أمام الآخرين أو لإعلان عزيمة قوية على إثبات النجاح.",
                "Contrairement à 〜てみる (« essayer »), 〜てみせる signifie montrer ou prouver sa détermination.",
                "Während 〜てみる „ausprobieren“ bedeutet, drückt 〜てみせる Entschlossenheit oder Vorführen aus.",
                "Mientras 〜てみる es «probar», 〜てみせる expresa demostración o determinación firme.",
                "〜てみる是“尝试”，而〜てみせる是“做给别人看”或下定决心“一定要做到”。"
            ),
            politeForm = "次の試験では必ず合格してみせます。",
            casualForm = "次の試験では必ず合格してみせる。",
            positiveForm = "やり方を作って見せます。",
            negativeForm = "絶対に諦めずにやり抜いてみせる。",
            conjugations = listOf(
                conj("Resolve", "成功してみせます", "成功してみせる"),
                conj("Demonstrate", "弾いて見せます", "弾いて見せる"),
                conj("Past proof", "見事に勝ってみせました", "見事に勝ってみせた"),
                conj("Request", "やってみせてください", "やってみせて")
            ),
            examples = listOf(
                ex("今度は絶対に目標を達成してみせます。", "今度[こんど]は絶対[ぜったい]に目標[もくひょう]を達成[たっせい]してみせます。",
                    mt("This time I will definitely prove I can reach the goal.", "هذه المرة سأحقق الهدف بالتأكيد أمام الجميع.", "Cette fois, je prouverai que j'atteins l'objectif.", "Diesmal werde ich das Ziel garantiert erreichen.", "Esta vez demostraré que alcanzo la meta.", "这一次我一定要达成目标给你看。"),
                    "Kondo wa zettai ni mokuhyō o tassei shite misemasu."),
                ex("もう一度、正しいやり方をやってみせてください。", "もう一度[いちど]、正[ただ]しいやり方[かた]をやってみせてください。",
                    mt("Please show me the correct way to do it one more time.", "من فضلك أرني الطريقة الصحيحة مرة أخرى.", "Montrez-moi encore une fois la bonne méthode.", "Bitte zeigen Sie es mir noch einmal richtig.", "Por favor muéstrame otra vez la forma correcta.", "请再演示一遍正确的方法。"),
                    "Mō ichido, tadashii yarikata o yatte misete kudasai.")
            ),
            usageSituations = mt("Promises, athletic/career determination, demonstrations, coaching.", "الوعود والعزيمة القوية والشرح العملي.", "Promesses, démonstrations.", "Versprechen, Vorführungen.", "Promesas, demostraciones.", "立下誓言、展示决心、现场示范。"),
            commonMistakes = "Do not use 〜てみせる with non-volitional verbs (*雨を降らせてみせる sounds unnatural except in fantasy).",
            exceptions = "Usually written in kana (みせる) for determination, and kanji (見せる) for literal visual demonstration.",
            similarPatterns = listOf("〜てみる", "〜てあげる"),
            detailedComparison = "〜てみる = try out to see what happens. 〜てみせる = do it decisively so others see the result.",
            memoryTip = "みる (I look/try) → みせる (make THEM look at my success!).",
            exercise = exercise("「みんなの期待に応えるため、必ずやり遂げて（＿＿＿）。」",
                listOf("みせます", "みます", "おきます", "しまいます"), 0,
                mt("Determination to prove success takes 〜てみせる.", "تأكيد العزيمة لإثبات النجاح يحتاج 〜てみせる.", "Détermination → 〜てみせる.", "Entschlossenheit → 〜てみせる.", "Determinación → 〜てみせる.", "表达强烈决心用〜てみせる。")),
            prerequisites = listOf("g_n4_001"),
            relatedIds = listOf("g_n4_001", "g_n4_023")
        ),
        lesson(
            id = "g_n4_029",
            orderIndex = 29,
            level = JlptLevel.N4,
            name = "〜し〜し (Listing Reasons & Qualities)",
            structure = "Plain clause + し、Plain clause + し",
            formation = "V/い-adj (plain) + し | N/な-adj + だ + し (polite: です + し)",
            topic = "Conjunctions",
            meaning = mt(
                "Not only A, but also B; listing multiple reasons or qualities supporting a conclusion.",
                "ليس (أ) فحسب، بل (ب) أيضاً؛ سرد عدة أسباب أو صفات.",
                "Non seulement A, mais aussi B ; énumérer plusieurs raisons.",
                "Nicht nur A, sondern auch B; mehrere Gründe nennen.",
                "No solo A, sino también B; enumerar varias razones.",
                "又……又……；既……而且……（列举多个理由或特征）。"
            ),
            explanation = mt(
                "Attach し after plain-form clauses (including だ after nouns and na-adjectives) to list two or more reasons or attributes leading to a single judgment. A single し at the end can imply 'among other reasons'.",
                "تُضاف し بعد الجمل العادية (مع だ بعد الاسم والصفة な) لذكر سببين أو أكثر أو عدة صفات متكاملة تدعم نتيجة واحدة.",
                "Ajoutez し après une proposition neutre (avec だ après nom/adj-na) pour cumuler plusieurs raisons ou qualités.",
                "Hänge し an Nebensätze an (mit だ nach Nomen/na-Adj.), um mehrere Gründe oder Eigenschaften zu verbinden.",
                "Añade し tras cláusulas simples (con だ tras sustantivo/adj-na) para sumar razones o cualidades.",
                "在简体句后加し（名词和な形容词后需加だ），用于列举两个或以上的理由或特点，支持同一结论。"
            ),
            politeForm = "この店は安いし、美味しいし、大好きです。",
            casualForm = "この店は安いし、美味しいし、大好きだ。",
            positiveForm = "頭もいいし、優しいし、人気があります。",
            negativeForm = "時間もないし、お金もないし、行けません。",
            conjugations = listOf(
                conj("Verb", "食べるし、飲むし", "食べるし、飲むし"),
                conj("i-adjective", "安いし、広いし", "安いし、広いし"),
                conj("na-adjective", "静かだし、便利だし", "静かだし、便利だし"),
                conj("Noun", "駅に近いし、学生だし", "駅に近いし、学生だし")
            ),
            examples = listOf(
                ex("ここは静かだし、駅からも近いし、とても住みやすいです。", "ここは静[しず]かだし、駅[えき]からも近[ちか]いし、とても住[す]みやすいです。",
                    mt("It's quiet here and close to the station too, so it's very easy to live in.", "المكان هنا هادئ وقريب من المحطة أيضاً، لذا السكن فيه مريح جداً.", "C'est calme et proche de la gare, donc très agréable à vivre.", "Es ist ruhig und nah am Bahnhof, also sehr lebenswert.", "Es tranquilo y está cerca de la estación, muy cómodo para vivir.", "这里既安静又离车站近，非常宜居。"),
                    "Koko wa shizuka da shi, eki kara mo chikai shi, totemo sumiyasui desu."),
                ex("今日は雨も降っているし、寒いし、家にいましょう。", "今日[きょう]は雨[あめ]も降[ふ]っているし、寒[さむ]いし、家[いえ]にいましょう。",
                    mt("It's raining and cold today, so let's stay home.", "السماء تمطر والجو بارد اليوم، فلنبقَ في المنزل.", "Il pleut et il fait froid, restons à la maison.", "Es regnet und ist kalt, bleiben wir zu Hause.", "Llueve y hace frío hoy, quedémonos en casa.", "今天又下雨又冷，待在家里吧。"),
                    "Kyō wa ame mo futte iru shi, samui shi, ie ni imashō.")
            ),
            usageSituations = mt("Recommending restaurants, apartments, movies, or explaining excuses.", "تزكية المطاعم والسكن أو ذكر عدة أسباب.", "Recommander, se justifier.", "Empfehlungen, Begründungen.", "Recomendar y justificar.", "推荐餐厅或住处、说明多个原因。"),
            commonMistakes = "Remember だ before し for nouns and na-adjectives (*静かし is incorrect; write 静かだし).",
            exceptions = "In polite speech, you may say 〜ですし consistently across clauses.",
            similarPatterns = listOf("〜から", "〜ので", "〜だけでなく"),
            detailedComparison = "〜から gives one primary reason. 〜し〜し stacks multiple reasons naturally (often using も).",
            memoryTip = "Keep the chain rolling with し + し — stack evidence like bricks!",
            exercise = exercise("「このパソコンは軽い（＿＿＿）、バッテリーも長持ちします。」",
                listOf("し", "で", "から", "たり"), 0,
                mt("Add し after 軽い to list stacked positive features alongside も.", "أضف し بعد 軽い لذكر عدة ميزات مع も.", "Ajouter し après 軽い.", "し nach 軽い.", "し tras 軽い.", "在軽い后加し，配合も列举多项优点。")),
            prerequisites = listOf("g_n5_026"),
            relatedIds = listOf("g_n5_026", "g_n2_017")
        ),
        lesson(
            id = "g_n4_030",
            orderIndex = 30,
            level = JlptLevel.N4,
            name = "〜てほしい (Want Someone To Do)",
            structure = "Person に + V(て-form) + ほしい / V(ないで) + ほしい",
            formation = "Attach ほしい to the て-form (positive request) or ないで-form (negative request)",
            topic = "Desire",
            meaning = mt(
                "Want someone else to do (or not do) something.",
                "الرغبة في أن يفعل شخص آخر شيئاً (أو لا يفعله).",
                "Vouloir que quelqu'un fasse (ou ne fasse pas) quelque chose.",
                "Wollen, dass jemand etwas tut (oder lässt).",
                "Querer que alguien haga (o no haga) algo.",
                "希望别人做（或不做）某事。"
            ),
            explanation = mt(
                "While 〜たい expresses what you want to do yourself, 〜てほしい expresses what you want another person (marked with に) to do. It is casual/direct, so avoid using it directly to superiors.",
                "بينما تعبّر 〜たい عن رغبتك الشخصية، تعبّر 〜てほしい عما تريد من شخص آخر (متبوع بـ に) أن يفعله.",
                "Contrairement à 〜たい, 〜てほしい exprime ce que vous souhaitez qu'une autre personne fasse.",
                "Während 〜たい eigene Wünsche ausdrückt, bezieht sich 〜てほしい auf Wünsche an andere.",
                "Mientras 〜たい expresa deseos propios, 〜てほしい expresa deseos sobre otra persona.",
                "〜たい表示自己想做，〜てほしい表示希望别人（用に标记）去做。"
            ),
            politeForm = "もう少し詳しく説明してほしいです。",
            casualForm = "もっと早く教えてほしい。",
            positiveForm = "みんなに手伝ってほしいです。",
            negativeForm = "誰にも言わないでほしい。",
            conjugations = listOf(
                conj("Positive", "来てほしい", "来てほしい"),
                conj("Negative", "怒らないでほしい", "怒らないでほしい"),
                conj("Past", "見てほしかった", "見てほしかった"),
                conj("Polite alt.", "〜てもらいたい", "〜てもらいたい")
            ),
            examples = listOf(
                ex("友達に駅まで迎えに来てほしいです。", "友達[ともだち]に駅[えき]まで迎[むか]えに来[き]てほしいです。",
                    mt("I want my friend to pick me up at the station.", "أريد من صديقي أن يستقبلني في المحطة.", "Je veux que mon ami vienne me chercher à la gare.", "Ich möchte, dass mein Freund mich am Bahnhof abholt.", "Quiero que mi amigo venga a recogerme a la estación.", "我希望朋友来车站接我。"),
                    "Tomodachi ni eki made mukae ni kite hoshii desu."),
                ex("このことはまだ他の人に言わないでほしい。", "このことはまだ他[ほか]の人[ひと]に言[い]わないでほしい。",
                    mt("I don't want you to tell anyone else about this yet.", "أرجو ألا تخبر أحداً آخر بهذا بعد.", "Je préfère que tu n'en parles encore à personne.", "Ich möchte nicht, dass du das anderen erzählst.", "No quiero que le digas esto a nadie más todavía.", "这件事希望你先别告诉别人。"),
                    "Kono koto wa mada hoka no hito ni iwanaide hoshii.")
            ),
            usageSituations = mt("Asking favors from close friends/family and stating wishes about a situation.", "طلب الأشياء من الأصدقاء والعائلة والتعبير عن الأمنيات.", "Souhaits envers des proches.", "Wünsche an Freunde/Familie.", "Deseos hacia personas cercanas.", "对亲友提出期望或表达愿望。"),
            commonMistakes = "Don't say 〜てほしくないです to ask someone not to do it; say 〜ないでほしいです.",
            exceptions = "For third-party subjects (he/she wants), use 〜てほしがっている.",
            similarPatterns = listOf("〜てもらいたい", "〜ていただきたい"),
            detailedComparison = "〜てほしい sounds personal and direct. 〜ていただきたい is far politer for bosses or customers.",
            memoryTip = "Person に + favor (て-form) + ほしい (I want it!).",
            exercise = exercise("「大切な話だから、最後まで（＿＿＿）ほしい。」",
                listOf("聞いて", "聞く", "聞いた", "聞か"), 0,
                mt("Use て-form + ほしい → 聞いてほしい.", "استخدم صيغة て + ほしい ← 聞いてほしい.", "Forme て + ほしい.", "て-Form + ほしい.", "Forma て + ほしい.", "接ほしい需用て形：聞いてほしい。")),
            prerequisites = listOf("g_n5_015", "g_n5_023"),
            relatedIds = listOf("g_n4_023")
        ),
        lesson(
            id = "g_n4_031",
            orderIndex = 31,
            level = JlptLevel.N4,
            name = "〜かもしれない (Might / Maybe)",
            structure = "Plain form (Drop だ for Noun / な-adj) + かもしれない",
            formation = "Attach かもしれない to plain verbs/い-adjectives, or directly to nouns/な-adjective stems",
            topic = "Conjecture",
            meaning = mt(
                "Maybe; might; perhaps (moderate possibility, ~30–50%).",
                "ربما؛ قد يحدث (احتمال متوسط نحو ٣٠–٥٠٪).",
                "Peut-être ; il se pourrait que.",
                "Vielleicht; möglicherweise.",
                "Tal vez; puede que.",
                "也许；可能（表示较低到中等的可能性）。"
            ),
            explanation = mt(
                "Use 〜かもしれない when something is possible but you are far from certain. In casual speech it often shortens to 〜かも.",
                "تُستخدم 〜かもしれない عند التعبير عن احتمال غير مؤكد، وتختصر في الحديث العادي إلى 〜かも.",
                "Exprime une possibilité incertaine. Souvent abrégé en 〜かも à l'oral.",
                "Drückt eine unsichere Möglichkeit aus. Umgangssprachlich oft 〜かも.",
                "Expresa una posibilidad incierta. Coloquialmente suele acortarse a 〜かも.",
                "表示不确定的可能性。口语中常简略为〜かも。"
            ),
            politeForm = "午後は雨が降るかもしれません。",
            casualForm = "午後は雨が降るかも。",
            positiveForm = "彼はもう帰ったかもしれません。",
            negativeForm = "間に合わないかもしれない。",
            conjugations = listOf(
                conj("Verb", "遅れるかもしれません", "遅れるかもしれない"),
                conj("い-Adj", "難しいかもしれません", "難しいかもしれない"),
                conj("な-Adj", "便利かもしれません", "便利かもしれない"),
                conj("Noun", "明日は休みかもしれません", "明日は休みかもしれない")
            ),
            examples = listOf(
                ex("道が混んでいるので、少し遅れるかもしれません。", "道[みち]が混[こ]んでいるので、少[すこ]し遅[おく]れるかもしれません。",
                    mt("Traffic is heavy, so I might be a little late.", "الطريق مزدحم، لذا قد أتأخر قليلاً.", "Il y a des bouchons, je risque d'avoir du retard.", "Der Verkehr ist dicht, ich komme vielleicht zu spät.", "Hay tráfico, tal vez llegue un poco tarde.", "路上很堵，我可能会晚一点到。"),
                    "Michi ga konde iru node, sukoshi okureru kamoshiremasen."),
                ex("この問題、ちょっと難しいかもしれないね。", "この問題[もんだい]、ちょっと難[むずか]しいかもしれないね。",
                    mt("This problem might be a bit tough, huh.", "قد تكون هذه المسألة صعبة بعض الشيء.", "Ce problème est peut-être un peu difficile.", "Diese Aufgabe ist vielleicht etwas schwer.", "Este problema quizá sea un poco difícil.", "这道题可能有点难呢。"),
                    "Kono mondai, chotto muzukashii kamoshirenai ne.")
            ),
            usageSituations = mt("Guessing weather, estimating arrival times, and softening opinions politely.", "توقع الطقس ووقت الوصول وتلطيف الآراء.", "Météo, retards, opinions nuancées.", "Wetter, Verspätung, vorsichtige Meinungen.", "Clima, retrasos, opiniones suaves.", "推测天气、时间以及委婉表达看法。"),
            commonMistakes = "Drop だ after nouns and な-adjectives (say 休みかもしれない, NOT 休みだかもしれない).",
            exceptions = "In past guesses, use the plain past form before かもしれない: 忘れたかもしれない.",
            similarPatterns = listOf("〜でしょう", "〜おそれがある"),
            detailedComparison = "〜かもしれない = neutral 'might' (<=50%). 〜はずだ = strong logical expectation. 〜に違いない = near certainty.",
            memoryTip = "Literal idea: 'cannot be known whether...' → 'maybe!'.",
            exercise = exercise("「彼は今日の会議に来ない（＿＿＿）。」",
                listOf("かもしれない", "はずがない", "だかもしれない", "べきだ"), 0,
                mt("Plain negative verb + かもしれない expresses 'might not come'.", "الفعل المنفي البسيط + かもしれない = قد لا يأتي.", "Forme négative + かもしれない.", "Verneinte Form + かもしれない.", "Forma negativa + かもしれない.", "普通形否定＋かもしれない表示“也许不来”。")),
            prerequisites = listOf("g_n5_010"),
            relatedIds = listOf("g_n3_003", "g_n3_026")
        ),
        lesson(
            id = "g_n4_032",
            orderIndex = 32,
            level = JlptLevel.N4,
            name = "〜でしょう / 〜だろう (Probably / Right?)",
            structure = "Plain form (Drop だ for Noun / な-adj) + でしょう / だろう",
            formation = "Attach でしょう (polite) or だろう (casual) to plain verbs, い-adjectives, な-adjective stems, or nouns",
            topic = "Conjecture",
            meaning = mt(
                "Probably; I suppose; right? (with rising intonation).",
                "على الأرجح؛ أظن ذلك؛ أليس كذلك؟ (مع نبرة استفهام).",
                "Probablement ; n'est-ce pas ?",
                "Wahrscheinlich; oder?",
                "Probablemente; ¿verdad?",
                "大概；应该（升调表示确认“……对吧？”）。"
            ),
            explanation = mt(
                "Use 〜でしょう / 〜だろう for reasoned predictions (like weather forecasts) or, with rising intonation, to seek gentle agreement from the listener.",
                "تُستخدم 〜でしょう / 〜だろう للتوقعات المرجّحة مثل نشرات الطقس، أو بطلب موافقة لطيفة من المستمع.",
                "Sert à exprimer une prédiction raisonnable ou à demander confirmation.",
                "Für begründete Vorhersagen oder zur höflichen Rückversicherung.",
                "Sirve para predicciones razonables o pedir confirmación.",
                "用于有依据的推测（如天气预报），句尾升调时用于征求对方认同。"
            ),
            politeForm = "明日は晴れるでしょう。",
            casualForm = "明日は晴れるだろう。",
            positiveForm = "きっとうまくいくでしょう。",
            negativeForm = "今日はそんなに寒くないでしょう。",
            conjugations = listOf(
                conj("Verb", "降るでしょう", "降るだろう"),
                conj("い-Adj", "美味しいでしょう", "美味しいだろう"),
                conj("な-Adj", "静かでしょう", "静かだろう"),
                conj("Noun", "日曜日でしょう", "日曜日だろう")
            ),
            examples = listOf(
                ex("天気予報によると、明日は雪が降るでしょう。", "天気[てんき]予報[よほう]によると、明日[あした]は雪[ゆき]が降[ふ]るでしょう。",
                    mt("According to the forecast, it will probably snow tomorrow.", "وفقاً لنشرة الطقس، من المحتمل أن تهطل الثلوج غداً.", "Selon la météo, il neigera probablement demain.", "Laut Wetterbericht wird es morgen wohl schneien.", "Según el pronóstico, mañana probablemente nevará.", "根据天气预报，明天大概会下雪。"),
                    "Tenki yohō ni yoru to, ashita wa yuki ga furu deshō."),
                ex("このケーキ、とても甘いでしょう？", "このケーキ、とても甘[あま]いでしょう？",
                    mt("This cake is really sweet, right?", "هذه الكعكة حلوة جداً، أليس كذلك؟", "Ce gâteau est très sucré, n'est-ce pas ?", "Dieser Kuchen ist sehr süß, oder?", "Este pastel está muy dulce, ¿verdad?", "这个蛋糕很甜吧？"),
                    "Kono kēki, totemo amai deshō?")
            ),
            usageSituations = mt("Weather forecasts, news commentary, and confirming shared facts.", "نشرات الطقس والتعليقات الإخبارية وتأكيد المعلومة مع المستمع.", "Météo, commentaires, confirmation.", "Wetterbericht, Kommentare, Rückfragen.", "Clima, comentarios, confirmación.", "天气预报、新闻预测以及确认共同认知。"),
            commonMistakes = "Do not add だ before だろう/でしょう (say 学生だろう, NOT 学生だだろう).",
            exceptions = "Can soften questions in polite Japanese: どちらへいらっしゃるのでしょうか。",
            similarPatterns = listOf("〜かもしれない", "〜はずだ"),
            detailedComparison = "〜でしょう is more confident (~70%) than 〜かもしれない (~40%). With rising tone it acts like English tag questions.",
            memoryTip = "Rising でしょう？ = 'Right?' / Falling でしょう。 = 'Probably.'",
            exercise = exercise("「今のうちに出れば、終電に間に合う（＿＿＿）。」",
                listOf("でしょう", "だでしょう", "なでしょう", "ですでしょう"), 0,
                mt("Attach でしょう directly after the plain verb 間に合う.", "أضف でしょう مباشرة بعد الفعل البسيط 間に合う.", "Ajouter でしょう après 間に合う.", "でしょう direkt nach 間に合う.", "Añadir でしょう tras 間に合う.", "普通形动词間に合う后直接接でしょう。")),
            prerequisites = listOf("g_n5_003", "g_n5_010"),
            relatedIds = listOf("g_n4_031", "g_n3_003")
        ),
        lesson(
            id = "g_n4_033",
            orderIndex = 33,
            level = JlptLevel.N4,
            name = "〜始める / 〜終わる (Start / Finish Doing)",
            structure = "V(ます-stem) + 始める / 終わる / 続ける",
            formation = "Attach 始める (start), 終わる (finish), or 続ける (continue) to the ます-stem of a verb",
            topic = "Aspect",
            meaning = mt(
                "Begin doing / finish doing / keep doing an action.",
                "بدء فعل شيء / الانتهاء منه / الاستمرار فيه.",
                "Commencer à / finir de / continuer à faire.",
                "Anfangen / aufhören / fortfahren zu tun.",
                "Empezar a / terminar de / seguir haciendo.",
                "开始做／做完／持续做某事。"
            ),
            explanation = mt(
                "Compound aspect verbs attach neatly to a verb's ます-stem. Use 始める for starting, 終わる for completing, and 続ける for continuing an ongoing action.",
                "تتصل أفعال المرحلة الزمنية مباشرة بجذع ます لتحديد بداية الفعل (始める) أو نهايته (終わる) أو استمراره (続ける).",
                "Ces verbes composés se fixent à la base ます pour marquer le début, la fin ou la continuité.",
                "Diese Verben hängen am ます-Stamm, um Beginn, Ende oder Fortdauer auszudrücken.",
                "Estos verbos compuestos se unen a la raíz ます para indicar inicio, fin o continuidad.",
                "接在ます形词干后，构成表示动作开始（始める）、结束（終わる）或持续（続ける）的复合动词。"
            ),
            politeForm = "雨が降り始めました。",
            casualForm = "本を読み終わった。",
            positiveForm = "毎日走り続けています。",
            negativeForm = "まだ食べ終わっていません。",
            conjugations = listOf(
                conj("Start", "書き始める", "書き始めた"),
                conj("Finish", "読み終わる", "読み終わった"),
                conj("Continue", "学び続ける", "学び続けた"),
                conj("Polite past", "使い始めました", "使い始めた")
            ),
            examples = listOf(
                ex("急に強い雨が降り始めました。", "急[きゅう]に強[つよ]い雨[あめ]が降[ふ]り始[はじ]めました。",
                    mt("Heavy rain suddenly started to fall.", "بدأ هطول مطر غزير فجأة.", "Une forte pluie s'est soudain mise à tomber.", "Plötzlich begann es stark zu regnen.", "De repente empezó a llover fuerte.", "突然下起了大雨。"),
                    "Kyū ni tsuyoi ame ga furihajimemashita."),
                ex("この小説を昨日の夜に読み終わりました。", "この小説[しょうせつ]を昨日[きのう]の夜[よる]に読[よ]み終[お]わりました。",
                    mt("I finished reading this novel last night.", "انتهيت من قراءة هذه الرواية الليلة الماضية.", "J'ai fini de lire ce roman hier soir.", "Ich habe diesen Roman gestern Abend zu Ende gelesen.", "Terminé de leer esta novela anoche.", "我昨晚把这本小说看完了。"),
                    "Kono shōsetsu o kinō no yoru ni yomiowarimashita.")
            ),
            usageSituations = mt("Tracking tasks, weather changes, reading books, and ongoing habits.", "تتبّع المهام وتغيّر الطقس وقراءة الكتب والعادات المستمرة.", "Tâches, météo, lecture, habitudes.", "Aufgaben, Wetter, Lesen, Gewohnheiten.", "Tareas, clima, lectura, hábitos.", "描述任务进度、天气变化、阅读及长期习惯。"),
            commonMistakes = "Remember 始める (transitive-looking) pairs cleanly with を for reading/writing, and also works with 雨が降り始める (intransitive).",
            exceptions = "〜出す also means 'suddenly start' (笑い出す, burst out laughing) with extra abruptness.",
            similarPatterns = listOf("〜出す", "〜てしまう"),
            detailedComparison = "〜始める = smooth/expected start. 〜出す = sudden, unexpected burst. 〜終わる = clean finish (vs. 〜てしまう regret).",
            memoryTip = "ます-stem + 始める (start line) · 続ける (track) · 終わる (finish line)!",
            exercise = exercise("「レポートを（＿＿＿）、先生に提出した。」",
                listOf("書き終わって", "書く終わって", "書いて終わって", "書か終わって"), 0,
                mt("Attach 終わる directly to the ます-stem 書き → 書き終わって.", "أضف 終わる مباشرة إلى جذع ます (書き).", "Base ます 書き + 終わって.", "ます-Stamm 書き + 終わって.", "Raíz ます 書き + 終わって.", "复合动词需接ます形词干：書き終わって。")),
            prerequisites = listOf("g_n5_010", "g_n4_026"),
            relatedIds = listOf("g_n4_003")
        ),
        lesson(
            id = "g_n4_034", orderIndex = 34, level = JlptLevel.N4,
            name = "〜までに (By a Deadline)",
            structure = "Time / V(dict) + までに",
            formation = "Attach までに after a noun of time (五時までに, 来週までに) or a dictionary-form verb.",
            topic = "Time & Deadlines",
            meaning = mt("by (no later than)", "بحلول / قبل الموعد", "d'ici / avant", "bis spätestens", "para antes de", "在……之前（截止期限）"),
            explanation = mt("〜までに defines a strict deadline before which a single, punctual action must be completed (submitting, returning, replying).", "تحدد 〜までに موعداً نهائياً يجب إنجاز فعل محدد قبله.", "Fixe une échéance précise pour achever une action ponctuelle.", "Nennt eine Frist für eine einzelne Handlung.", "Marca la fecha límite para completar algo.", "用于表示一次性动作必须完成的最后期限。"),
            politeForm = "五時までに帰ります", casualForm = "五時までに帰る",
            positiveForm = "金曜日までに提出する", negativeForm = "N/A",
            conjugations = listOf(conj("Noun", "明日までに", "三月までに"), conj("Verb", "帰るまでに", "始まるまでに")),
            examples = listOf(
                ex("金曜日までにレポートを出してください。", "金曜日[きんようび]までにレポートを出[だ]してください。", mt("Please submit the report by Friday.", "يرجى تسليم التقرير بحلول الجمعة.", "Rendez le rapport d'ici vendredi.", "Bitte geben Sie den Bericht bis Freitag ab.", "Entrega el informe para el viernes.", "请在周五前提交报告。")),
                ex("暗くなるまでに家へ帰りましょう。", "暗[くら]くなるまでに家[いえ]へ帰[かえ]りましょう。", mt("Let's head home before it gets dark.", "لنعد إلى البيت قبل أن يحل الظلام.", "Rentrons avant la nuit.", "Gehen wir heim, bevor es dunkel wird.", "Volvamos antes de que oscurezca.", "趁天黑前回家吧。"))
            ),
            usageSituations = mt("Homework deadlines, work submissions, reservation cutoffs.", "مواعيد تسليم الواجبات والعمل والحجوزات.", "Délais et échéances.", "Fristen im Alltag.", "Plazos y entregas.", "作业、报告、预约等截止时间。"),
            commonMistakes = "Using まで (continuous 'until') instead of までに for deadlines.",
            exceptions = "Continuous actions like 'sleep until 8' take まで, never までに.",
            similarPatterns = listOf("〜から〜まで", "〜前に"),
            detailedComparison = "まで marks the endpoint of a continuous action; までに marks the deadline for a punctual action.",
            memoryTip = "Add に to pin the deadline dot on the calendar!",
            exercise = exercise("Please reply by tomorrow: 明日（　）返事をください。", listOf("までに", "まで", "から", "ごろ"), 0, mt("A single reply deadline requires までに.", "موعد التسليم الواحد يتطلب までに.", "Échéance ponctuelle = までに.", "Frist = までに.", "Fecha límite = までに.", "截止期限用までに。")),
            prerequisites = listOf("g_n5_029", "g_n4_007"),
            relatedIds = listOf("g_n5_029")
        ),
        lesson(
            id = "g_n4_035", orderIndex = 35, level = JlptLevel.N4,
            name = "〜くする / 〜にする (Make It ~)",
            structure = "い-Adj(く)する / な-Adj・N + にする",
            formation = "Replace い with く + する for い-adjectives; add に + する after な-adjectives or nouns.",
            topic = "Change & Causation",
            meaning = mt("to make something (adjective/noun)", "يجعل الشيء كذا", "rendre (quelque chose)", "etwas ... machen", "hacer que algo esté ...", "使……变得……"),
            explanation = mt("While 〜くなる / 〜になる describes a natural change, 〜くする / 〜にする describes an intentional action where someone actively changes a state (turning the room quiet, lowering the TV volume).", "بينما تصف 〜なる التغير التلقائي، تصف 〜する فعلاً إرادياً يغيّر به الشخص الحالة.", "Alors que 〜なる décrit un changement spontané, 〜する exprime une action voulue.", "〜なる = spontan; 〜する = absichtliche Veränderung.", "〜なる = cambio natural; 〜する = cambio intencional.", "〜なる表示自然变化，而〜する表示人为刻意改变状态。"),
            politeForm = "静かにします", casualForm = "静かにする",
            positiveForm = "小さくする (make smaller)", negativeForm = "小さくしない",
            conjugations = listOf(conj("い-Adj", "安くします", "安くする"), conj("な-Adj", "きれいにします", "きれいにする"), conj("Noun", "医者にします", "医者にする")),
            examples = listOf(
                ex("音をもう少し小さくしてください。", "音[おと]をもう少[すこ]し小[ちい]さくしてください。", mt("Please turn the volume down a little more.", "يرجى خفض الصوت قليلاً.", "Baissez un peu le volume.", "Bitte machen Sie es etwas leiser.", "Baja un poco el volumen.", "请把声音调小一点。")),
                ex("部屋をきれいにしました。", "部屋[へや]をきれいにしました。", mt("I cleaned up the room (made it clean).", "نظّفتُ الغرفة وجعلتها مرتبة.", "J'ai rangé et nettoyé la pièce.", "Ich habe das Zimmer sauber gemacht.", "Limpié la habitación.", "我把房间打扫干净了。"))
            ),
            usageSituations = mt("Adjusting volume/temperature, tidying up, setting decisions.", "ضبط الصوت والحرارة والترتيب واتخاذ القرار.", "Régler, nettoyer, décider.", "Einstellen, aufräumen.", "Ajustar, limpiar.", "调音量温度、打扫卫生、改变外观。"),
            commonMistakes = "Using が instead of を: say 部屋をきれいにする (transitive!), NOT *部屋がきれいにする.",
            exceptions = "With いい → よくする (never *いくする).",
            similarPatterns = listOf("〜ようになる", "〜ことにする"),
            detailedComparison = "Use を + 〜く/にする for active changes you cause; が + 〜く/になる for changes happening on their own.",
            memoryTip = "する = DO it yourself → intentional change!",
            exercise = exercise("Please make the room warmer: 部屋を（　）してください。", listOf("暖かく", "暖かい", "暖かいに", "暖かった"), 0, mt("い-adjective 暖かい drops い → 暖かく + する.", "صفة い تُحوّل إلى く قبل する.", "Adjectif い → く + する.", "い-Adjektiv → く + する.", "Adjetivo い → く + する.", "い形容词去い加く接する。")),
            prerequisites = listOf("g_n5_012", "g_n5_013"),
            relatedIds = listOf("g_n4_018", "g_n4_020")
        ),
        lesson(
            id = "g_n4_036", orderIndex = 36, level = JlptLevel.N4,
            name = "〜てよかった (Glad That ~)",
            structure = "V(て-form) + よかった",
            formation = "Attach よかった (polite: よかったです) to the て-form (negative: 〜なくてよかった).",
            topic = "Emotions & Evaluation",
            meaning = mt("I'm glad that ~ / good thing ~", "الحمد لله أن / من الجيد أن", "je suis content que", "gut, dass ...", "qué bien que ...", "幸好……；太好了……"),
            explanation = mt("Expresses warm relief or gratitude about an outcome that already happened, whether positive (〜てよかった) or avoided trouble (〜なくてよかった).", "يعبّر عن الارتياح والامتنان لنتيجة حدثت بالفعل أو مشكلة تم تجنبها.", "Exprime le soulagement face à un résultat passé.", "Drückt Erleichterung über ein Ergebnis aus.", "Expresa alivio por un resultado.", "表达对已发生结果或侥幸避开麻烦的庆幸。"),
            politeForm = "来てよかったです", casualForm = "来てよかった",
            positiveForm = "勉強してよかった", negativeForm = "遅れなくてよかった",
            conjugations = listOf(conj("Positive", "買ってよかったです", "買ってよかった"), conj("Negative", "忘れなくてよかったです", "忘れなくてよかった")),
            examples = listOf(
                ex("傘を持ってきてよかったです。", "傘[かさ]を持[も]ってきてよかったです。", mt("I'm glad I brought an umbrella.", "من الجيد أنني أحضرت المظلة.", "Heureusement que j'ai pris mon parapluie.", "Gut, dass ich den Schirm mitnahm.", "Qué bien que traje paraguas.", "幸好带了伞。")),
                ex("日本へ来て、本当に良かったと思います。", "日本[にほん]へ来[き]て、本当[ほんとう]に良[よ]かったと思[おも]います。", mt("I truly feel glad that I came to Japan.", "أشعر حقاً أن قدومي إلى اليابان كان قراراً رائعاً.", "Je suis ravi d'être venu au Japon.", "Ich bin froh, nach Japan gekommen zu sein.", "Me alegro de haber venido a Japón.", "我觉得来日本真是太好了。"))
            ),
            usageSituations = mt("Reflecting on good decisions, feeling relieved about weather or exams.", "التأمل في القرارات الصائبة والارتياح لسلامة الموقف.", "Soulagement et gratitude.", "Erleichterung ausdrücken.", "Alivio tras una decisión.", "庆幸自己做了某事或没发生坏事。"),
            commonMistakes = "Don't confuse with 〜たほうがいい (advice for the future) or 〜ばよかった (regret).",
            exceptions = "With adjectives: 安くてよかった / 難しくなくてよかった.",
            similarPatterns = listOf("〜たほうがいい", "〜おかげで"),
            detailedComparison = "〜てよかった celebrates what happened; 〜ばよかった regrets what didn't happen.",
            memoryTip = "Did it (て) → turned out good (よかった)!",
            exercise = exercise("I'm glad I didn't forget my ticket: 切符を（　）よかったです。", listOf("忘れなくて", "忘れないで", "忘れる", "忘れた"), 0, mt("Negative relief uses 〜なくてよかった.", "الارتياح السلبي يستخدم 〜なくてよかった.", "Négatif : 〜なくてよかった.", "Verneint: 〜なくてよかった.", "Negativo: 〜なくてよかった.", "庆幸“没……”用〜なくてよかった。")),
            prerequisites = listOf("g_n5_015", "g_n4_005"),
            relatedIds = listOf("g_n4_005", "g_n3_008")
        ),
        lesson(
            id = "g_n4_037", orderIndex = 37, level = JlptLevel.N4,
            name = "〜がする (Sensory Perception)",
            structure = "N (smell/sound/taste/feeling) + がする",
            formation = "Use がする (polite: がします) after sensory nouns like におい (smell), 音 (sound), 声 (voice), 味 (taste), 気 (feeling).",
            topic = "Senses & Perception",
            meaning = mt("there is a (smell/sound/taste/feeling)", "يوجد (رائحة/صوت/طعم/إحساس)", "il y a une (odeur/voix/saveur)", "etwas riecht/klingt/schmeckt nach", "hay un (olor/sonido/sabor)", "闻到 / 听到 / 尝出 / 感觉有"),
            explanation = mt("This natural expression captures involuntary sensory impressions reaching you — without needing to name who caused them.", "تعبير طبيعي يلتقط الانطباعات الحسية اللاإرادية كالرائحة والصوت والطعم والشعور.", "Exprime une perception sensorielle involontaire.", "Beschreibt unwillkürliche Sinneseindrücke.", "Expresa una sensación involuntaria.", "描述不由自主感知到的气味、声音、味道或预感。"),
            politeForm = "いいにおいがします", casualForm = "いいにおいがする",
            positiveForm = "変な音がします", negativeForm = "何のにおいもしません",
            conjugations = listOf(conj("Smell", "いいにおいがします", "いいにおいがする"), conj("Sound", "変な音がします", "変な音がする"), conj("Feeling", "そんな気がします", "そんな気がする")),
            examples = listOf(
                ex("台所からいいにおいがしますね。", "台所[だいどころ]からいいにおいがしますね。", mt("Something smells wonderful from the kitchen!", "تفوح رائحة شهية من المطبخ!", "Ça sent bon depuis la cuisine !", "Es riecht gut aus der Küche!", "¡Huele bien desde la cocina!", "厨房飘来好香的味道啊！")),
                ex("外で誰かの声がしました。", "外[そと]で誰[だれ]かの声[こえ]がしました。", mt("I heard someone's voice outside.", "سمعت صوت أحدهم في الخارج.", "J'ai entendu une voix dehors.", "Draußen war eine Stimme zu hören.", "Oí la voz de alguien afuera.", "我听到外面有人的声音。"))
            ),
            usageSituations = mt("Cooking, noticing noises, expressing intuition (気がする).", "الطهي وملاحظة الأصوات والتعبير عن الحدس.", "Odeurs, bruits, pressentiments.", "Gerüche, Geräusche, Gefühl.", "Olores, sonidos, intuición.", "嗅觉、听觉、味觉与直觉表达。"),
            commonMistakes = "Always use が (NOT を!) because the sensation comes to you.",
            exceptions = "For tasting/listening intentionally, use を味わう or を聞く instead.",
            similarPatterns = listOf("〜ようだ", "〜気がする"),
            detailedComparison = "〜がする highlights the raw sensation entering your senses, whereas 〜と聞く/見る highlights active perception.",
            memoryTip = "Keep が fixed: におい・音・声・味・気 + がする!",
            exercise = exercise("There is a sweet smell from the bakery: パン屋から甘いにおい（　）します。", listOf("が", "を", "に", "で"), 0, mt("Sensory impressions with する always take が.", "تأخذ الانطباعات الحسية مع する الأداة が دائماً.", "Toujours が avec 〜する sensoriel.", "Immer が bei Sinneseindrücken.", "Siempre が con 〜する sensorial.", "感官表达固定搭配がする。")),
            prerequisites = listOf("g_n5_002", "g_n5_009"),
            relatedIds = listOf("g_n3_006")
        )
    )
}
