package com.example.domain

/**
 * Learning Tools Hub curriculum data:
 * - 16 Core Particles with usage & comparison drills
 * - 16 Essential Counters with sound-change examples
 * - Interactive Sentence Builder patterns (N5–N1)
 * - 12 Japanese Culture & Etiquette guides (6 languages)
 * - Complete Hiragana & Katakana gojūon reference
 */
data class ParticleGuide(
    val symbol: String,
    val romaji: String,
    val roleLabel: MultiText,
    val explanation: MultiText,
    val exampleJp: String,
    val exampleReading: String,
    val exampleTranslation: MultiText,
    val contrastTip: String
)

data class CounterGuide(
    val kanji: String,
    val reading: String,
    val usage: MultiText,
    val samples: List<Pair<String, String>>, // e.g. "1本" to "いっぽん"
    val questionWord: String
)

data class SentenceTemplate(
    val id: String,
    val level: JlptLevel,
    val patternName: String,
    val targetMeaning: MultiText,
    val correctOrder: List<String>,
    val extraDistractor: String
)

data class CultureModule(
    val id: String,
    val title: MultiText,
    val category: String,
    val summary: MultiText,
    val etiquetteTip: MultiText,
    val keyPhraseJp: String,
    val keyPhraseMeaning: String
)

object JapaneseToolsData {

    private fun lt(en: String, ar: String, fr: String, de: String, es: String, zh: String) =
        MultiText(en = en, ar = ar, fr = fr, de = de, es = es, zh = zh)

    val particles: List<ParticleGuide> = listOf(
        ParticleGuide("は", "wa", lt("Topic Marker", "أداة الموضوع", "Thème", "Thema", "Tema", "主题助词"),
            lt("Marks what the sentence is about and introduces contrast.", "تحدد موضوع الجملة وتفيد المقارنة.", "Marque le thème de la phrase.", "Markiert das Satzthema.", "Marca el tema de la oración.", "标出句子谈论的主题或对比。"),
            "私は学生です。", "わたしはがくせいです。", lt("I am a student.", "أنا طالب.", "Je suis étudiant.", "Ich bin Student.", "Soy estudiante.", "我是学生。"),
            "Use は for known topic or contrast; use が for new info or focus."),
        ParticleGuide("が", "ga", lt("Subject Marker", "أداة الفاعل", "Sujet", "Subjekt", "Sujeto", "主语助词"),
            lt("Identifies the grammatical subject, new information, or things liked/able.", "تحدد الفاعل أو المعلومة الجديدة أو ما نحبه/نستطيعه.", "Identifie le sujet ou une info nouvelle.", "Markiert das grammatische Subjekt.", "Identifica el sujeto o foco.", "标出主语、新信息或能力对象。"),
            "雨が降っています。", "あめがふっています。", lt("It is raining.", "إنها تمطر.", "Il pleut.", "Es regnet.", "Está lloviendo.", "正在下雨。"),
            "Pairs naturally with ある・いる・好き・わかる・〜たい."),
        ParticleGuide("を", "o", lt("Direct Object", "المفعول به", "Objet direct", "Akkusativobjekt", "Objeto directo", "宾语助词"),
            lt("Marks the direct object of an action verb or path moved through.", "تحدد المفعول به المباشر للفعل أو المسار.", "Marque l'objet direct du verbe.", "Markiert das direkte Objekt.", "Marca el objeto directo.", "标出动作的直接对象或经过的路线。"),
            "毎朝コーヒーを飲みます。", "まいあさコーヒーをのみます。", lt("I drink coffee every morning.", "أشرب القهوة كل صباح.", "Je bois du café chaque matin.", "Ich trinke jeden Morgen Kaffee.", "Bebo café cada mañana.", "我每天早上喝咖啡。"),
            "Also used with motion verbs: 公園を散歩する (stroll through the park)."),
        ParticleGuide("に", "ni", lt("Time / Target / Location", "الزمان/الوجهة/المكان الثابت", "Temps / Cible / Lieu", "Zeit / Ziel / Ort", "Tiempo / Destino", "时间/对象/存在点"),
            lt("Marks specific times, destinations, recipients, and where something exists.", "تدل على الوقت المحدد، الوجهة، المتلقي، ومكان الوجود.", "Indique l'heure précise, la cible ou le lieu d'existence.", "Zeigt Zeit, Ziel oder Ort an.", "Marca hora exacta, destino o existencia.", "表示具体时间、目的地、对象或存在位置。"),
            "七時に起きます。", "しちじにおきます。", lt("I wake up at seven.", "أستيقظ الساعة السابعة.", "Je me lève à 7h.", "Ich stehe um 7 Uhr auf.", "Me levanto a las 7.", "我七点起床。"),
            "Use に for static existence (いる/ある); use で for action location."),
        ParticleGuide("で", "de", lt("Action Location / Means", "مكان الفعل / الوسيلة", "Lieu d'action / Moyen", "Ort / Mittel", "Lugar de acción / Medio", "动作场所/手段"),
            lt("Marks where an action happens or the tool/transport used.", "تدل على مكان حدوث الفعل أو الأداة/الوسيلة.", "Marque le lieu de l'action ou le moyen.", "Zeigt Handlungsort oder Mittel.", "Indica lugar de acción o medio.", "表示动作发生的地点或使用的工具/交通。"),
            "図書館で勉強します。", "としょかんでべんきょうします。", lt("I study at the library.", "أدرس في المكتبة.", "J'étudie à la bibliothèque.", "Ich lerne in der Bibliothek.", "Estudio en la biblioteca.", "我在图书馆学习。"),
            "電車で行く (by train), 箸で食べる (with chopsticks)."),
        ParticleGuide("へ", "e", lt("Direction", "الاتجاه", "Direction", "Richtung", "Dirección", "方向助词"),
            lt("Emphasizes the general direction toward a destination.", "تؤكد الاتجاه العام نحو وجهة معينة.", "Souligne la direction générale.", "Betont die Richtung.", "Enfatiza la dirección.", "强调移动的大致方向。"),
            "日本へ行きます。", "にほんへいきます。", lt("I am heading to Japan.", "أنا ذاهب نحو اليابان.", "Je vais vers le Japon.", "Ich reise nach Japan.", "Voy hacia Japón.", "我要去日本。"),
            "Pronounced 'e' when used as a particle; often interchangeable with に."),
        ParticleGuide("と", "to", lt("And / With / Quote", "و / مع / الاقتباس", "Et / Avec / Citation", "Und / Mit / Zitat", "Y / Con / Cita", "并列/共同/引用"),
            lt("Connects exhaustive noun lists, companions, and quotes before 言う/思う.", "تربط الأسماء بشكل شامل، وتدل على المرافقة أو الاقتباس.", "Relie des noms, l'accompagnement ou une citation.", "Verbindet Nomen, Begleitung oder Zitat.", "Une sustantivos, compañía o cita.", "表示完全并列、共同动作或引用内容。"),
            "友達と映画を見ました。", "ともだちとえいがをみました。", lt("I watched a movie with a friend.", "شاهدت فيلماً مع صديق.", "J'ai vu un film avec un ami.", "Ich habe mit einem Freund einen Film gesehen.", "Vi una película con un amigo.", "我和朋友看了电影。"),
            "Use と for complete lists; use や for open-ended examples."),
        ParticleGuide("も", "mo", lt("Also / Too", "أيضاً", "Aussi", "Auch", "También", "也/同样"),
            lt("Replaces は/が/を to mean 'also' or 'neither' in negatives.", "تحل محل は/が/を وتعني أيضاً.", "Remplace は/が/を pour dire 'aussi'.", "Ersetzt は/が/を und bedeutet 'auch'.", "Reemplaza は/が/を por 'también'.", "替代は/が/を表示“也/都”。"),
            "私も行きます。", "わたしもいきます。", lt("I will go too.", "أنا سأذهب أيضاً.", "J'y vais aussi.", "Ich gehe auch.", "Yo también voy.", "我也要去。"),
            "Can combine after に/で/へ: 日本にも行った (went to Japan too)."),
        ParticleGuide("から", "kara", lt("From / Because", "من / لأن", "De / Parce que", "Von / Weil", "Desde / Porque", "起点/原因"),
            lt("Marks starting point in time/place, or gives a reason after a clause.", "تحدد نقطة البداية أو تذكر السبب.", "Indique le point de départ ou la cause.", "Zeigt Startpunkt oder Grund.", "Marca inicio o causa.", "表示时间空间起点或说明理由。"),
            "九時から働きます。", "くじからはたらきます。", lt("I work from nine.", "أعمل من الساعة التاسعة.", "Je travaille dès 9h.", "Ich arbeite ab 9 Uhr.", "Trabajo desde las 9.", "我从九点开始工作。"),
            "Slightly more direct than ので when stating a reason."),
        ParticleGuide("まで", "made", lt("Until / Up to", "حتى / إلى", "Jusqu'à", "Bis", "Hasta", "终点/直到"),
            lt("Marks an ending point in time, distance, or range.", "تحدد نقطة النهاية زماناً أو مكاناً.", "Marque la limite ou la fin.", "Zeigt den Endpunkt.", "Marca el límite final.", "表示时间、空间或范围的终点。"),
            "五時まで会議があります。", "ごじまでかいぎがあります。", lt("There is a meeting until five.", "يوجد اجتماع حتى الخامسة.", "Réunion jusqu'à 17h.", "Besprechung bis 17 Uhr.", "Hay reunión hasta las 5.", "会议开到五点。"),
            "Pairs cleanly with から: 月曜から金曜まで."),
        ParticleGuide("より", "yori", lt("Than (Comparison)", "مقارنة بـ", "Que (comparaison)", "Als (Vergleich)", "Que (comparación)", "比较基准（比）"),
            lt("Marks the baseline being compared against.", "تحدد الطرف المقارَن به.", "Indique la référence comparée.", "Markiert den Vergleichswert.", "Indica el término comparado.", "表示比较的基准“比……”。"),
            "夏より冬が好きです。", "なつよりふゆがすきです。", lt("I like winter more than summer.", "أحب الشتاء أكثر من الصيف.", "Je préfère l'hiver à l'été.", "Ich mag Winter lieber als Sommer.", "Prefiero el invierno al verano.", "比起夏天我更喜欢冬天。"),
            "Often used with のほうが: 冬の方が寒い."),
        ParticleGuide("の", "no", lt("Possession / Linker", "الملكية / الإضافة", "Possession / Lien", "Besitz", "Posesión", "所属/修饰"),
            lt("Connects nouns to show possession, attribution, or nominalization.", "تربط الأسماء للملكية أو الوصف أو تحويل الفعل لاسم.", "Relie les noms (possession/attribut).", "Verbindet Substantive.", "Une sustantivos.", "连接名词表示所属或修饰关系。"),
            "これは私の本です。", "これはわたしのほんです。", lt("This is my book.", "هذا كتابي.", "C'est mon livre.", "Das ist mein Buch.", "Este es mi libro.", "这是我的书。"),
            "Also turns verbs into nouns: 読むのが好き (I like reading)."),
        ParticleGuide("や", "ya", lt("And (Non-exhaustive)", "و (على سبيل المثال)", "Et (exemples)", "Und (Auswahl)", "Y (ejemplos)", "部分列举（等）"),
            lt("Lists sample nouns implying there are others.", "تسرد أمثلة غير حصرية من الأسماء.", "Énumère des exemples non exhaustifs.", "Listet Beispiele auf.", "Enumera ejemplos.", "列举部分事物，暗含还有其他。"),
            "本やペンを買いました。", "ほんやペンをかいました。", lt("I bought books, pens, etc.", "اشتريت كتباً وأقلاماً وغير ذلك.", "J'ai acheté des livres, des stylos, etc.", "Ich kaufte Bücher, Stifte usw.", "Compré libros, bolígrafos, etc.", "我买了书、笔等东西。"),
            "Often paired with など at the end of the list."),
        ParticleGuide("か", "ka", lt("Question / Or", "سؤال / أو", "Question / Ou", "Frage / Oder", "Pregunta / O", "疑问/选择"),
            lt("Turns a sentence into a question or joins alternatives ('A or B').", "تحول الجملة إلى سؤال أو تعني 'أو' بين خيارين.", "Forme une question ou signifie 'ou'.", "Bildet Fragen oder 'oder'.", "Forma preguntas o significa 'o'.", "放在句尾表疑问，放在词间表“或”。"),
            "明日来ますか？", "あしたきますか？", lt("Will you come tomorrow?", "هل ستأتي غداً؟", "Viendrez-vous demain ?", "Kommst du morgen?", "¿Vendrás mañana?", "你明天来吗？"),
            "Use rising intonation instead of か in casual speech."),
        ParticleGuide("ね", "ne", lt("Seeking Agreement", "طلب التأكيد / الموافقة", "Confirmation", "Bestätigung", "Confirmación", "确认/共鸣"),
            lt("Softens statements and invites listener agreement ('right? / isn't it?').", "تلطف الجملة وتدعو المستمع للموافقة.", "Invite l'interlocuteur à approuver.", "Bittet um Zustimmung.", "Busca acuerdo.", "缓和语气并寻求对方共鸣。"),
            "今日は寒いですね。", "きょうはさむいですね。", lt("It's cold today, isn't it?", "الجو بارد اليوم، أليس كذلك؟", "Il fait froid aujourd'hui, non ?", "Heute ist es kalt, oder?", "Hace frío hoy, ¿verdad?", "今天很冷啊，是吧？"),
            "Essential for natural, empathetic Japanese conversation."),
        ParticleGuide("よ", "yo", lt("New Info / Emphasis", "تأكيد / معلومة جديدة", "Emphase / Info neuve", "Betonung", "Énfasis", "强调/告知新信息"),
            lt("Highlights information the listener may not know yet.", "تبرز معلومة قد لا يعرفها المستمع بعد.", "Souligne une info nouvelle pour l'autre.", "Hebt neue Infos hervor.", "Resalta info nueva.", "向对方强调或告知新信息。"),
            "この店は美味しいですよ。", "このみせはおいしいですよ。", lt("This shop is delicious, you know!", "هذا المطعم لذيذ حقاً!", "Ce restaurant est vraiment bon !", "Dieses Lokal ist lecker!", "¡Este local es delicioso!", "这家店很好吃哦！"),
            "Avoid overusing bare よ with superiors to keep tone polite.")
    )

    val counters: List<CounterGuide> = listOf(
        CounterGuide("つ", "〜つ", lt("General objects (1–10)", "الأشياء العامة (1-10)", "Objets généraux", "Allgemeine Dinge", "Objetos generales", "通用量词(1-10)"),
            listOf("1つ" to "ひとつ", "2つ" to "ふたつ", "3つ" to "みっつ", "4つ" to "よっつ", "5つ" to "いつつ", "6つ" to "むっつ"), "いくつ"),
        CounterGuide("人", "にん", lt("People", "الأشخاص", "Personnes", "Personen", "Personas", "人"),
            listOf("1人" to "ひとり", "2人" to "ふたり", "3人" to "さんにん", "4人" to "よにん", "7人" to "ななにん/しちにん"), "なんにん"),
        CounterGuide("本", "ほん", lt("Long cylindrical items (pens, bottles, trees)", "الأشياء الطويلة الأسطوانية", "Objets longs", "Längliche Dinge", "Objetos largos", "细长物品(笔/瓶)"),
            listOf("1本" to "いっぽん", "2本" to "にほん", "3本" to "さんぼん", "6本" to "ろっぽん", "8本" to "はっぽん"), "なんぼん"),
        CounterGuide("枚", "まい", lt("Flat thin items (paper, shirts, tickets)", "الأشياء المسطحة الرقيقة", "Objets plats", "Flache Dinge", "Objetos planos", "扁平薄物(纸/票)"),
            listOf("1枚" to "いちまい", "2枚" to "にまい", "3枚" to "さんまい", "4枚" to "よんまい", "10枚" to "じゅうまい"), "なんまい"),
        CounterGuide("匹", "ひき", lt("Small animals, fish, insects", "الحيوانات الصغيرة والأسماك", "Petits animaux", "Kleine Tiere", "Animales pequeños", "小动物/鱼/虫"),
            listOf("1匹" to "いっぴき", "2匹" to "にひき", "3匹" to "さんびき", "6匹" to "ろっぴき", "8匹" to "はっぴき"), "なんびき"),
        CounterGuide("冊", "さつ", lt("Bound books & notebooks", "الكتب والدفاتر", "Livres et cahiers", "Bücher", "Libros", "书本/册"),
            listOf("1冊" to "いっさつ", "2冊" to "にさつ", "3冊" to "さんさつ", "8冊" to "はっさつ", "10冊" to "じゅっさつ"), "なんさつ"),
        CounterGuide("台", "だい", lt("Machines, cars, computers", "الآلات والسيارات والأجهزة", "Machines & véhicules", "Maschinen & Autos", "Máquinas y autos", "机器/车辆/电脑"),
            listOf("1台" to "いちだい", "2台" to "にだい", "3台" to "さんだい", "4台" to "よんだい", "10台" to "じゅうだい"), "なんだい"),
        CounterGuide("個", "こ", lt("Small round/compact items", "الأشياء الصغيرة المستديرة", "Petits objets", "Kleine Objekte", "Objetos pequeños", "小型块状/圆物"),
            listOf("1個" to "いっこ", "2個" to "にこ", "3個" to "さんこ", "6個" to "ろっこ", "10個" to "じゅっこ"), "なんこ"),
        CounterGuide("杯", "はい", lt("Cups, glasses, bowls", "الأكواب والسلطانيات", "Tasses & bols", "Tassen & Gläser", "Tazas y vasos", "杯/碗"),
            listOf("1杯" to "いっぱい", "2杯" to "にはい", "3杯" to "さんばい", "6杯" to "ろっぱい", "8杯" to "はっぱい"), "なんばい"),
        CounterGuide("回", "かい", lt("Times / occurrences", "عدد المرات", "Fois", "Male", "Veces", "次数"),
            listOf("1回" to "いっかい", "2回" to "にかい", "3回" to "さんかい", "6回" to "ろっかい", "10回" to "じゅっかい"), "なんかい"),
        CounterGuide("分", "ふん", lt("Minutes", "الدقائق", "Minutes", "Minuten", "Minutos", "分钟"),
            listOf("1分" to "いっぷん", "2分" to "にふん", "3分" to "さんぷん", "5分" to "ごふん", "10分" to "じゅっぷん"), "なんぷん"),
        CounterGuide("時間", "じかん", lt("Duration in hours", "مدة الساعات", "Heures (durée)", "Stunden (Dauer)", "Horas (duración)", "小时(时长)"),
            listOf("1時間" to "いちじかん", "2時間" to "にじかん", "4時間" to "よじかん", "9時間" to "くじかん"), "なんじかん"),
        CounterGuide("日", "にち/か", lt("Days / calendar dates", "الأيام / التواريخ", "Jours / Dates", "Tage / Daten", "Días / Fechas", "天/日期"),
            listOf("1日" to "ついたち/いちにち", "2日" to "ふつか", "3日" to "みっか", "4日" to "よっか", "10日" to "とおか"), "なんにち"),
        CounterGuide("歳", "さい", lt("Age (years old)", "العمر بالسنوات", "Âge", "Alter", "Edad", "年龄(岁)"),
            listOf("1歳" to "いっさい", "8歳" to "はっさい", "10歳" to "じゅっさい", "20歳" to "はたち"), "なんさい"),
        CounterGuide("階", "かい", lt("Building floors", "طوابق المبنى", "Étages", "Stockwerke", "Pisos", "楼层"),
            listOf("1階" to "いっかい", "2階" to "にかい", "3階" to "さんがい", "6階" to "ろっかい", "10階" to "じゅっかい"), "なんがい"),
        CounterGuide("着", "ちゃく", lt("Suits / outfits of clothing", "الملابس والبدلات", "Vêtements complets", "Kleidungsstücke", "Prendas", "套/件衣服"),
            listOf("1着" to "いっちゃく", "2着" to "にちゃく", "3着" to "さんちゃく", "8着" to "はっちゃく"), "なんちゃく")
    )

    val sentenceTemplates: List<SentenceTemplate> = listOf(
        SentenceTemplate("sb_1", JlptLevel.N5, "Topic + Time + Verb",
            lt("I wake up at 7 every morning.", "أستيقظ الساعة 7 كل صباح.", "Je me lève à 7h chaque matin.", "Ich stehe jeden Morgen um 7 auf.", "Me levanto a las 7 cada mañana.", "我每天早上七点起床。"),
            listOf("私は", "毎朝", "七時に", "起きます。"), "で"),
        SentenceTemplate("sb_2", JlptLevel.N5, "Location + Action",
            lt("I read books at the library.", "أقرأ الكتب في المكتبة.", "Je lis à la bibliothèque.", "Ich lese in der Bibliothek.", "Leo libros en la biblioteca.", "我在图书馆看书。"),
            listOf("図書館で", "本を", "読みます。"), "に"),
        SentenceTemplate("sb_3", JlptLevel.N4, "Potential Form",
            lt("I can speak a little Japanese.", "أستطيع التحدث بالقليل من اليابانية.", "Je peux parler un peu japonais.", "Ich kann etwas Japanisch sprechen.", "Puedo hablar un poco de japonés.", "我会说一点日语。"),
            listOf("日本語を", "少し", "話すことが", "できます。"), "は"),
        SentenceTemplate("sb_4", JlptLevel.N3, "Purpose (ために)",
            lt("I save money in order to study abroad.", "أدّخر المال من أجل الدراسة بالخارج.", "J'économise pour étudier à l'étranger.", "Ich spare, um im Ausland zu studieren.", "Ahorro para estudiar fuera.", "为了留学我存钱。"),
            listOf("留学する", "ために", "お金を", "貯めています。"), "のに"),
        SentenceTemplate("sb_5", JlptLevel.N2, "Contrast (一方で)",
            lt("Online study is convenient, while focus can be hard.", "الدراسة عن بُعد مريحة، بينما قد يصعب التركيز.", "L'étude en ligne est pratique mais la concentration difficile.", "Online-Lernen ist bequem, Fokus aber schwer.", "Estudiar en línea es cómodo, pero cuesta concentrarse.", "线上学习方便，但有时难以专注。"),
            listOf("オンライン学習は", "便利な", "一方で、", "集中しにくい。"), "ために"),
        SentenceTemplate("sb_6", JlptLevel.N1, "Formal Concession (にもかかわらず)",
            lt("Despite the heavy rain, the event was held as planned.", "رغم المطر الغزير، أقيمت الفعالية كما هو مخطط.", "Malgré la forte pluie, l'événement a eu lieu.", "Trotz starken Regens fand das Event statt.", "Pese a la lluvia fuerte, el evento se realizó.", "尽管下大雨，活动仍按计划举行。"),
            listOf("大雨", "にもかかわらず、", "予定通り", "開催された。"), "から")
    )

    val cultureModules: List<CultureModule> = listOf(
        CultureModule("cul_01", lt("Bowing Etiquette (お辞儀)", "آداب الانحناء", "L'étiquette du salut", "Verbeugungsetikette", "Etiqueta de reverencia", "鞠躬礼仪"),
            "Etiquette",
            lt("Three depths convey respect: 15° casual greeting, 30° standard business, 45° deep apology or gratitude.", "ثلاث درجات للانحناء: 15 للتحية اليومية، 30 للعمل، و45 للاعتذار أو الامتنان العميق.", "Trois inclinaisons : 15°, 30° et 45°.", "Drei Neigungswinkel: 15°, 30°, 45°.", "Tres ángulos: 15°, 30° y 45°.", "鞠躬分15°点头、30°标准商务、45°深致歉。"),
            lt("Keep your back straight and lower your gaze gently.", "حافظ على استقامة الظهر وخفض النظرات بهدوء.", "Gardez le dos droit.", "Rücken gerade halten.", "Mantén la espalda recta.", "保持背部挺直，目光微垂。"),
            "よろしくお願いいたします。", "Pleased to work with you."),
        CultureModule("cul_02", lt("Removing Shoes (玄関)", "خلع الأحذية عند المدخل", "Retirer ses chaussures", "Schuhe ausziehen", "Quitarse los zapatos", "玄关脱鞋"),
            "Daily Life",
            lt("Always step out of outdoor shoes at the genkan before entering homes, traditional inns, or temples.", "اخلع الحذاء في المدخل قبل دخول البيوت أو النُزل التقليدية.", "Retirez vos chaussures au genkan.", "Schuhe immer im Genkan ausziehen.", "Quítate los zapatos en el genkan.", "进入民居、旅馆或寺庙前在玄关脱鞋。"),
            lt("Turn shoes neatly facing the exit after stepping up.", "وجّه مقدمة الحذاء نحو الباب بشكل مرتب.", "Placez-les vers la sortie.", "Schuhe zur Tür ausrichten.", "Oriéntalos hacia la salida.", "将鞋尖整齐朝向门外摆放。"),
            "お邪魔します。", "Excuse me for intruding (entering a home)."),
        CultureModule("cul_03", lt("Chopstick Manners (箸)", "آداب عيدان الطعام", "Manières avec les baguettes", "Stäbchen-Etikette", "Modales con palillos", "筷子礼仪"),
            "Dining",
            lt("Never stick chopsticks upright in rice or pass food directly from chopstick to chopstick.", "لا تغرز العيدان عمودياً في الأرز ولا تمرر الطعام بين عيدان وعيدان.", "Ne plantez jamais les baguettes dans le riz.", "Stäbchen nie senkrecht in Reis stecken.", "No claves palillos en el arroz.", "切忌将筷子竖插饭中或用筷子互传食物。"),
            lt("Use the chopstick rest (箸置き) between bites.", "استخدم حامل العيدان بين اللقمات.", "Utilisez le repose-baguettes.", "Nutze die Stäbchenablage.", "Usa el reposapalillos.", "不使用时放在筷架上。"),
            "いただきます。", "Thank you for this meal."),
        CultureModule("cul_04", lt("Business Cards (名刺交換)", "تبادل بطاقات العمل", "Cartes de visite", "Visitenkarten", "Tarjetas de presentación", "名片交换"),
            "Business",
            lt("Offer and receive business cards with both hands, reading the card carefully before placing it neatly on the table.", "قدّم واستلم البطاقة بكلتا اليدين واقرأها باهتمام.", "Donnez et recevez à deux mains.", "Mit beiden Händen übergeben und annehmen.", "Entrega y recibe con ambas manos.", "双手递接名片，仔细阅读后整齐放于桌面。"),
            lt("Never write on or shove a received card into a back pocket.", "لا تكتب على البطاقة ولا تضعها في الجيب الخلفي.", "N'écrivez pas dessus.", "Nicht darauf schreiben.", "No escribas sobre ella.", "切勿在名片上涂写或随手塞入裤袋。"),
            "頂戴いたします。", "I humbly receive (your card)."),
        CultureModule("cul_05", lt("Train Etiquette", "آداب ركوب القطار", "Étiquette dans le train", "Zug-Etikette", "Etiqueta en el tren", "电车礼仪"),
            "Travel",
            lt("Set phones to silent mode (マナーモード), avoid phone calls, and keep backpacks in front or on racks.", "اضبط الهاتف على الصامت وتجنب المكالمات واحمل الحقيبة للأمام.", "Téléphone en silencieux, sac devant soi.", "Handy lautlos, Rucksack nach vorne.", "Móvil en silencio, mochila al frente.", "手机调至静音、避免通话、背包前背。"),
            lt("Board only after exiting passengers step off.", "دع الركاب النزول قبل الصعود.", "Laissez descendre d'abord.", "Erst aussteigen lassen.", "Deja bajar primero.", "先下后上，有序排队。"),
            "降ります。", "I'm getting off here (excuse me)."),
        CultureModule("cul_06", lt("Honne & Tatemae (本音と建前)", "هوني وتاتيماي", "Honne et Tatemae", "Honne & Tatemae", "Honne y Tatemae", "本音与建前"),
            "Communication",
            lt("Honne reflects private feelings while tatemae protects group harmony in social and professional spaces.", "هوني تعبر عن المشاعر الحقيقية وتاتيماي تحافظ على انسجام الجماعة.", "Honne = ressenti privé ; tatemae = façade sociale.", "Honne = wahre Meinung; Tatemae = soziale Harmonie.", "Honne = sentir real; tatemae = armonía social.", "本音为真实想法，建前为维护群体和谐的得体表达。"),
            lt("Soft refusals like ちょっと難しい often mean a polite 'no'.", "العبارات اللطيفة مثل ちょっと難しい تعني غالباً لا.", "ちょっと難しい signifie souvent non.", "ちょっと難しい heißt oft Nein.", "ちょっと難しい suele significar no.", "委婉说「ちょっと難しい」通常表示礼貌拒绝。"),
            "検討してみます。", "I'll consider it (often polite deferral)."),
        CultureModule("cul_07", lt("Gift Giving (お土産)", "إهداء الهدايا التذكارية", "Offrir un souvenir", "Geschenke (Omiyage)", "Regalos (Omiyage)", "伴手礼文化"),
            "Social",
            lt("Returning from trips, coworkers and friends often bring neatly wrapped local snacks to share.", "بعد السفر، يُحضر الزملاء وجبات خفيفة محلية مغلفة.", "On rapporte des spécialités locales emballées.", "Man bringt lokale Snacks mit.", "Se traen dulces locales.", "旅行归来常带包装精美的当地特产分给大家。"),
            lt("Say a modest phrase like つまらないものですが when handing gifts.", "استخدم عبارة متواضعة عند الإهداء.", "Présentez humblement le cadeau.", "Bescheiden überreichen.", "Entrega con modestia.", "赠礼时常谦虚表示只是点小小心意。"),
            "つまらないものですが。", "It's a small token, but please accept it."),
        CultureModule("cul_08", lt("Onsen Bathing (温泉)", "آداب الينابيع الساخنة", "Bains thermaux", "Onsen-Etikette", "Baños termales", "温泉礼仪"),
            "Travel",
            lt("Wash and rinse thoroughly at seated showers before entering the shared hot spring water.", "اغتسل جيداً قبل النزول في حوض المياه الساخنة المشترك.", "Lavez-vous avant d'entrer dans le bain.", "Vor dem Baden gründlich waschen.", "Lávate bien antes de entrar.", "泡汤前必须先在淋浴区彻底清洗干净。"),
            lt("Keep small modesty towels out of the bath water.", "لا تضع المنشفة الصغيرة داخل ماء الحوض.", "Ne trempez pas la serviette.", "Handtuch nicht ins Wasser tauchen.", "No metas la toalla en el agua.", "毛巾不要浸入温泉池中。"),
            "いいお湯ですね。", "What wonderful hot water!"),
        CultureModule("cul_09", lt("Four Seasons & Greetings", "الفصول الأربعة والتحيات", "Les quatre saisons", "Vier Jahreszeiten", "Cuatro estaciones", "四季与问候"),
            "Culture",
            lt("Seasonal cues (sakura, rainy season, autumn leaves, winter cold) shape emails, art, and small talk.", "تؤثر الفصول الأربعة في التحيات والرسائل والحديث اليومي.", "Les saisons rythment salutations et courriels.", "Jahreszeiten prägen Grüße und Briefe.", "Las estaciones marcan saludos y correos.", "樱花、梅雨、红叶等季节意象贯穿书信与寒暄。"),
            lt("Open conversations with brief weather remarks.", "ابدأ المحادثات بملاحظة لطيفة عن الطقس.", "Commencez par la météo.", "Beginne mit dem Wetter.", "Abre con el clima.", "以天气寒暄自然开启对话。"),
            "桜がきれいですね。", "The cherry blossoms are lovely."),
        CultureModule("cul_10", lt("Indirect Apology & Sumimasen", "استخدامات سوميماسن", "Usages de sumimasen", "Sumimasen im Alltag", "Usos de sumimasen", "すみません的多重用法"),
            "Communication",
            lt("すみません functions as 'excuse me', 'thank you for the trouble', and a light apology.", "تستخدم سوميماسن للاستئذان والشكر مع الامتنان والاعتذار الخفيف.", "Sert à s'excuser, interpeller et remercier.", "Heißt Entschuldigung und Danke zugleich.", "Sirve para disculparse y agradecer.", "兼具“不好意思”“麻烦您谢谢”“抱歉”三层意思。"),
            lt("For serious mistakes, switch to 申し訳ございません.", "للأخطاء الجسيمة استخدم اعتذاراً رسمياً.", "Pour une faute grave : 申し訳ございません.", "Bei Fehlern formell entschuldigen.", "En errores graves usa disculpa formal.", "正式致歉请用申し訳ございません。"),
            "すみません、ありがとうございます。", "Sorry to trouble you, and thank you!"),
        CultureModule("cul_11", lt("Keigo Social Distance (敬語)", "المسافة الاجتماعية في الكيغو", "Distance sociale (keigo)", "Soziale Distanz (Keigo)", "Distancia social (keigo)", "敬语与人际距离"),
            "Language",
            lt("Using 尊敬語 raises the listener; 謙譲語 lowers your own action to show respect.", "ترفع لغة الاحترام المخاطب وتخفض لغة التواضع فعلك احتراماً.", "尊敬語 élève l'autre ; 謙譲語 abaisse son action.", "Sonkeigo erhöht, Kenjōgo bescheidet.", "Sonkeigo eleva; kenjōgo humilla la acción.", "尊敬语抬高对方，谦让语放低己方动作。"),
            lt("Always treat your own company as the in-group (ウチ) when speaking to clients.", "عامل شركتك كمجموعة داخلية عند مخاطبة العملاء.", "Votre entreprise reste 'uchi' face au client.", "Eigene Firma ist 'Uchi' gegenüber Kunden.", "Tu empresa es 'uchi' ante clientes.", "对外部客户时己方公司视为“内(ウチ)”。"),
            "少々お待ちいただけますか。", "Could you kindly wait a moment?"),
        CultureModule("cul_12", lt("Uchi & Soto (内と外)", "مفهوم الداخل والخارج", "Uchi et Soto", "Uchi & Soto", "Uchi y Soto", "内(ウチ)与外(ソト)"),
            "Society",
            lt("Japanese grammar and politeness shift dynamically depending on who belongs to your in-group (uchi) vs out-group (soto).", "تتغير درجة الأدب حسب انتماء المخاطب لمجموعتك الداخلية أو الخارجية.", "Le registre varie selon uchi/soto.", "Höflichkeit richtet sich nach Uchi/Soto.", "El registro cambia según uchi/soto.", "日语礼貌层级随“内(自己人)/外(他人)”动态切换。"),
            lt("Never add さん to your own boss's name when talking to an external client.", "لا تضف さん لاسم مديرك عند الحديث مع عميل خارجي.", "Pas de さん pour son chef face à un client.", "Kein さん für den Chef vor Kunden.", "Sin さん para tu jefe ante clientes.", "向客户提及本公司上司时不加さん。"),
            "うちの社長は席を外しております。", "Our president is currently away from his desk (uchi framing).")
    )

    val hiraganaRows: List<Pair<String, List<Pair<String, String>>>> = listOf(
        "Vowels" to listOf("あ" to "a", "い" to "i", "う" to "u", "え" to "e", "お" to "o"),
        "K-row" to listOf("か" to "ka", "き" to "ki", "く" to "ku", "け" to "ke", "こ" to "ko"),
        "S-row" to listOf("さ" to "sa", "し" to "shi", "す" to "su", "せ" to "se", "そ" to "so"),
        "T-row" to listOf("た" to "ta", "ち" to "chi", "つ" to "tsu", "て" to "te", "と" to "to"),
        "N-row" to listOf("な" to "na", "に" to "ni", "ぬ" to "nu", "ね" to "ne", "の" to "no"),
        "H-row" to listOf("は" to "ha", "ひ" to "hi", "ふ" to "fu", "へ" to "he", "ほ" to "ho"),
        "M-row" to listOf("ま" to "ma", "み" to "mi", "む" to "mu", "め" to "me", "も" to "mo"),
        "Y-row" to listOf("や" to "ya", "ゆ" to "yu", "よ" to "yo"),
        "R-row" to listOf("ら" to "ra", "り" to "ri", "る" to "ru", "れ" to "re", "ろ" to "ro"),
        "W/N" to listOf("わ" to "wa", "を" to "wo", "ん" to "n")
    )

    val katakanaRows: List<Pair<String, List<Pair<String, String>>>> = listOf(
        "Vowels" to listOf("ア" to "a", "イ" to "i", "ウ" to "u", "エ" to "e", "オ" to "o"),
        "K-row" to listOf("カ" to "ka", "キ" to "ki", "ク" to "ku", "ケ" to "ke", "コ" to "ko"),
        "S-row" to listOf("サ" to "sa", "シ" to "shi", "ス" to "su", "セ" to "se", "ソ" to "so"),
        "T-row" to listOf("タ" to "ta", "チ" to "chi", "ツ" to "tsu", "テ" to "te", "ト" to "to"),
        "N-row" to listOf("ナ" to "na", "ニ" to "ni", "ヌ" to "nu", "ネ" to "ne", "ノ" to "no"),
        "H-row" to listOf("ハ" to "ha", "ヒ" to "hi", "フ" to "fu", "ヘ" to "he", "ホ" to "ho"),
        "M-row" to listOf("マ" to "ma", "ミ" to "mi", "ム" to "mu", "メ" to "me", "モ" to "mo"),
        "Y-row" to listOf("ヤ" to "ya", "ユ" to "yu", "ヨ" to "yo"),
        "R-row" to listOf("ラ" to "ra", "リ" to "ri", "ル" to "ru", "レ" to "re", "ロ" to "ro"),
        "W/N" to listOf("ワ" to "wa", "ヲ" to "wo", "ン" to "n")
    )
}
