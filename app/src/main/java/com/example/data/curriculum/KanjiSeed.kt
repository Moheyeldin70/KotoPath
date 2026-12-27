package com.example.data.curriculum

import com.example.domain.ExampleSentence
import com.example.domain.JlptLevel
import com.example.domain.KanjiEntry
import com.example.domain.KanjiStroke
import com.example.domain.MultiText
import com.example.data.curriculum.kanji.KanjiBeyondN1Extra
import com.example.data.curriculum.kanji.KanjiN1Extra
import com.example.data.curriculum.kanji.KanjiN2Extra
import com.example.data.curriculum.kanji.KanjiN3Extra
import com.example.data.curriculum.kanji.KanjiN4Extra
import com.example.data.curriculum.kanji.KanjiN5Extra
import com.example.domain.StrokePoint

/**
 * Curated Kanji curriculum with normalized stroke-order polylines (0f..1f)
 * powering animated stroke playback and interactive finger-tracing validation.
 */
object KanjiSeed {

    private fun s(vararg pts: Pair<Float, Float>): KanjiStroke =
        KanjiStroke(pts.map { StrokePoint(it.first, it.second) })

    private fun mt(en: String, ar: String, fr: String, de: String, es: String, zh: String) =
        MultiText(en, ar, fr, de, es, zh)

    val entries: List<KanjiEntry> = listOf(
        KanjiEntry(
            id = "k_n5_001", character = "日",
            meanings = mt("sun; day", "شمس؛ يوم", "soleil; jour", "Sonne; Tag", "sol; día", "日；太阳"),
            onyomi = listOf("ニチ", "ジツ"), kunyomi = listOf("ひ", "び", "か"),
            strokeCount = 4, radical = "日", components = listOf("日"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A square window framing the bright morning sun.", "نافذة مربعة تحيط بالشمس المشرقة.", "Une fenêtre carrée encadrant le soleil.", "Ein Fenster, das die Sonne einrahmt.", "Una ventana enmarcando el sol.", "像一扇窗框住太阳。"),
            commonConfusions = listOf("目 (eye has 2 middle lines)", "白 (white has top tick)"),
            exampleVocabIds = listOf("v_n5_005"),
            exampleSentence = ExampleSentence("今日は晴れています。", "今日[きょう]は晴[は]れています。", "Kyō wa harete imasu.",
                mt("Today is sunny.", "اليوم مشمس.", "Il fait beau aujourd'hui.", "Heute ist es sonnig.", "Hoy está soleado.", "今天天气晴朗。")),
            strokes = listOf(
                s(0.28f to 0.18f, 0.28f to 0.84f),
                s(0.28f to 0.18f, 0.72f to 0.18f, 0.72f to 0.84f),
                s(0.28f to 0.50f, 0.72f to 0.50f),
                s(0.28f to 0.82f, 0.72f to 0.82f)
            )
        ),
        KanjiEntry(
            id = "k_n5_002", character = "水",
            meanings = mt("water", "ماء", "eau", "Wasser", "agua", "水"),
            onyomi = listOf("スイ"), kunyomi = listOf("みず"),
            strokeCount = 4, radical = "水", components = listOf("水"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A central stream splashing drops left and right.", "مجرى ماء مركزي يتناثر يميناً ويساراً.", "Un ruisseau central avec des éclaboussures.", "Ein Bach mit Spritzern links und rechts.", "Un arroyo salpicando a ambos lados.", "中间水流向两侧溅起水花。"),
            commonConfusions = listOf("氷 (ice adds a dot on the left)"),
            exampleVocabIds = listOf("v_n5_004"),
            exampleSentence = ExampleSentence("水はとても大切です。", "水[みず]はとても大切[たいせつ]です。", "Mizu wa totemo taisetsu desu.",
                mt("Water is very important.", "الماء مهم جداً.", "L'eau est essentielle.", "Wasser ist sehr wichtig.", "El agua es muy importante.", "水非常重要。")),
            strokes = listOf(
                s(0.50f to 0.12f, 0.50f to 0.88f, 0.39f to 0.78f),
                s(0.18f to 0.42f, 0.38f to 0.42f, 0.17f to 0.76f),
                s(0.79f to 0.30f, 0.55f to 0.50f),
                s(0.52f to 0.48f, 0.84f to 0.78f)
            )
        ),
        KanjiEntry(
            id = "k_n5_003", character = "山",
            meanings = mt("mountain", "جبل", "montagne", "Berg", "montaña", "山"),
            onyomi = listOf("サン"), kunyomi = listOf("やま"),
            strokeCount = 3, radical = "山", components = listOf("山"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("Three peaks standing tall on a ridge.", "ثلاث قمم جبلية شامخة.", "Trois sommets montagneux.", "Drei Berggipfel.", "Tres picos de montaña.", "三座连绵的山峰。"),
            commonConfusions = listOf("出 (two stacked mountains)"),
            exampleVocabIds = listOf("v_n5_007"),
            exampleSentence = ExampleSentence("富士山は美しい山です。", "富士山[ふじさん]は美[うつく]しい山[やま]です。", "Fujisan wa utsukushii yama desu.",
                mt("Mt. Fuji is a beautiful mountain.", "جبل فوجي جبل جميل.", "Le mont Fuji est magnifique.", "Der Fuji ist ein schöner Berg.", "El monte Fuji es hermoso.", "富士山是一座美丽的山。")),
            strokes = listOf(
                s(0.50f to 0.16f, 0.50f to 0.80f),
                s(0.20f to 0.42f, 0.20f to 0.82f, 0.80f to 0.80f),
                s(0.80f to 0.38f, 0.80f to 0.85f)
            )
        ),
        KanjiEntry(
            id = "k_n5_004", character = "人",
            meanings = mt("person", "شخص؛ إنسان", "personne", "Mensch", "persona", "人"),
            onyomi = listOf("ジン", "ニン"), kunyomi = listOf("ひと"),
            strokeCount = 2, radical = "人", components = listOf("人"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("Two legs supporting each other as a person walks.", "ساقان تسند كل منهما الأخرى أثناء المشي.", "Deux jambes qui avancent.", "Zwei Beine beim Gehen.", "Dos piernas caminando.", "相互支撑的两条腿。"),
            commonConfusions = listOf("入 (enter: right stroke rises higher)"),
            exampleVocabIds = listOf("v_n5_006"),
            exampleSentence = ExampleSentence("優しい人に会いました。", "優[やさ]しい人[ひと]に会[あ]いました。", "Yasashii hito ni aimashita.",
                mt("I met a kind person.", "التقيت بشخص لطيف.", "J'ai rencontré une personne gentille.", "Ich traf einen freundlichen Menschen.", "Conocí a una persona amable.", "我遇到了一个温柔的人。")),
            strokes = listOf(
                s(0.52f to 0.14f, 0.44f to 0.46f, 0.28f to 0.72f, 0.14f to 0.86f),
                s(0.46f to 0.44f, 0.62f to 0.66f, 0.86f to 0.86f)
            )
        ),
        KanjiEntry(
            id = "k_n5_005", character = "行",
            meanings = mt("to go; line; row", "يذهب؛ صف", "aller; ligne", "gehen; Zeile", "ir; línea", "去；行"),
            onyomi = listOf("コウ", "ギョウ"), kunyomi = listOf("い.く", "おこな.う"),
            strokeCount = 6, radical = "行", components = listOf("彳", "〒"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A crossroads inviting you to step forward.", "مفترق طرق يدعوك للخطو إلى الأمام.", "Un carrefour qui invite à avancer.", "Eine Kreuzung zum Weitergehen.", "Un cruce que invita a avanzar.", "十字路口让人迈步前行。"),
            commonConfusions = listOf("待 (wait), 街 (town)"),
            exampleVocabIds = listOf("v_n5_003"),
            exampleSentence = ExampleSentence("京都へ旅行に行きます。", "京都[きょうと]へ旅行[りょこう]に行[い]きます。", "Kyōto e ryokō ni ikimasu.",
                mt("I'm going on a trip to Kyoto.", "سأسافر في رحلة إلى كيوتو.", "Je pars en voyage à Kyoto.", "Ich reise nach Kyoto.", "Voy de viaje a Kioto.", "我要去京都旅行。")),
            strokes = listOf(
                s(0.36f to 0.18f, 0.16f to 0.36f),
                s(0.38f to 0.38f, 0.14f to 0.60f),
                s(0.28f to 0.50f, 0.28f to 0.88f),
                s(0.48f to 0.24f, 0.80f to 0.24f),
                s(0.44f to 0.46f, 0.88f to 0.46f),
                s(0.68f to 0.46f, 0.68f to 0.88f, 0.56f to 0.82f)
            )
        ),
        KanjiEntry(
            id = "k_n5_006", character = "学",
            meanings = mt("study; learning; science", "دراسة؛ علم", "étude; science", "Lernen; Wissenschaft", "estudio", "学；学习"),
            onyomi = listOf("ガク"), kunyomi = listOf("まな.ぶ"),
            strokeCount = 8, radical = "子", components = listOf("⺍", "冖", "子"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A child (子) under a bright roof (冖) absorbing sparks of wisdom.", "طفل تحت سقف يستقبل شرارات المعرفة.", "Un enfant sous un toit illuminé par le savoir.", "Ein Kind unter einem Dach voller Wissen.", "Un niño bajo un techo aprendiendo.", "屋檐下勤奋学习的孩子。"),
            commonConfusions = listOf("字 (character has a single dot on top)"),
            exampleVocabIds = listOf("v_n5_008"),
            exampleSentence = ExampleSentence("日本語を学ぶのは楽しいです。", "日本語[にほんご]を学[まな]ぶのは楽[たの]しいです。", "Nihongo o manabu no wa tanoshii desu.",
                mt("Learning Japanese is fun.", "تعلم اليابانية ممتع.", "Apprendre le japonais est amusant.", "Japanisch lernen macht Spaß.", "Aprender japonés es divertido.", "学日语很有趣。")),
            strokes = listOf(
                s(0.26f to 0.14f, 0.34f to 0.26f),
                s(0.48f to 0.12f, 0.52f to 0.26f),
                s(0.74f to 0.13f, 0.62f to 0.28f),
                s(0.18f to 0.34f, 0.16f to 0.48f),
                s(0.18f to 0.34f, 0.84f to 0.34f, 0.78f to 0.46f),
                s(0.32f to 0.48f, 0.68f to 0.48f, 0.50f to 0.62f),
                s(0.50f to 0.62f, 0.50f to 0.88f, 0.40f to 0.82f),
                s(0.16f to 0.68f, 0.86f to 0.68f)
            )
        ),
        KanjiEntry(
            id = "k_n5_007", character = "先",
            meanings = mt("ahead; previous; tip", "أمام؛ سابق", "avant; précédent", "vorher; zuerst", "adelante; previo", "先；以前"),
            onyomi = listOf("セン"), kunyomi = listOf("さき"),
            strokeCount = 6, radical = "儿", components = listOf("牛", "儿"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("Walking legs stepping forward before everyone else.", "أقدام تخطو إلى الأمام قبل الجميع.", "Des jambes qui avancent devant les autres.", "Beine, die vorausgehen.", "Piernas avanzando delante.", "迈步走在前头。"),
            commonConfusions = listOf("失 (lose)"),
            exampleVocabIds = listOf("v_n5_009"),
            exampleSentence = ExampleSentence("お先に失礼します。", "お先[さき]に失礼[しつれい]します。", "Osaki ni shitsurei shimasu.",
                mt("Excuse me for leaving before you.", "عذراً لمغادرتي قبلكم.", "Excusez-moi de partir avant vous.", "Entschuldigen Sie, ich gehe schon vor.", "Perdón por irme antes.", "我先告辞了。")),
            strokes = listOf(
                s(0.34f to 0.16f, 0.20f to 0.40f),
                s(0.30f to 0.28f, 0.74f to 0.28f),
                s(0.50f to 0.12f, 0.50f to 0.52f),
                s(0.14f to 0.52f, 0.86f to 0.52f),
                s(0.40f to 0.52f, 0.34f to 0.74f, 0.16f to 0.88f),
                s(0.58f to 0.52f, 0.58f to 0.82f, 0.82f to 0.82f, 0.84f to 0.72f)
            )
        ),
        KanjiEntry(
            id = "k_n5_008", character = "食",
            meanings = mt("eat; food", "أكل؛ طعام", "manger; nourriture", "essen; Speise", "comer; comida", "吃；食"),
            onyomi = listOf("ショク"), kunyomi = listOf("た.べる"),
            strokeCount = 9, radical = "食", components = listOf("𠆢", "良"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A roof sheltering a bowl of warm, delicious rice.", "سقف يظلل وعاءً من الأرز الدافئ.", "Un toit abritant un bol de riz.", "Ein Dach über einer Schüssel Reis.", "Un techo cubriendo un tazón de arroz.", "屋顶下盛着美味的饭。"),
            commonConfusions = listOf("良 (good)"),
            exampleVocabIds = listOf("v_n5_001"),
            exampleSentence = ExampleSentence("和食が大好きです。", "和食[わしょく]が大好[だいす]きです。", "Washoku ga daisuki desu.",
                mt("I love Japanese cuisine.", "أحب الطعام الياباني كثيراً.", "J'adore la cuisine japonaise.", "Ich liebe japanisches Essen.", "Me encanta la comida japonesa.", "我非常喜欢日料。")),
            strokes = listOf(
                s(0.50f to 0.10f, 0.14f to 0.38f),
                s(0.50f to 0.10f, 0.86f to 0.38f),
                s(0.50f to 0.24f, 0.50f to 0.38f),
                s(0.30f to 0.38f, 0.70f to 0.38f, 0.68f to 0.62f),
                s(0.30f to 0.50f, 0.68f to 0.50f),
                s(0.30f to 0.62f, 0.68f to 0.62f),
                s(0.30f to 0.38f, 0.30f to 0.86f, 0.52f to 0.78f),
                s(0.76f to 0.66f, 0.58f to 0.76f),
                s(0.48f to 0.64f, 0.80f to 0.88f)
            )
        ),
        KanjiEntry(
            id = "k_n5_009", character = "本",
            meanings = mt("book; origin; real", "كتاب؛ أصل", "livre; origine", "Buch; Ursprung", "libro; origen", "书；根本"),
            onyomi = listOf("ホン"), kunyomi = listOf("もと"),
            strokeCount = 5, radical = "木", components = listOf("木", "一"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A tree (木) with a mark at its root showing the origin.", "شجرة بعلامة عند جذورها تدل على الأصل.", "Un arbre marqué à sa racine.", "Ein Baum mit Markierung an der Wurzel.", "Un árbol marcado en la raíz.", "树木根部做记号表示根本。"),
            commonConfusions = listOf("木 (tree), 末 (end: top stroke longer)"),
            exampleVocabIds = listOf("v_n5_011"),
            exampleSentence = ExampleSentence("日本にいつか行きたいです。", "日本[にほん]にいつか行[い]きたいです。", "Nihon ni itsuka ikitai desu.",
                mt("I want to visit Japan someday.", "أريد زيارة اليابان يوماً ما.", "Je veux visiter le Japon un jour.", "Ich möchte Japan eines Tages besuchen.", "Quiero ir a Japón algún día.", "我想有一天去日本。")),
            strokes = listOf(
                s(0.18f to 0.34f, 0.82f to 0.34f),
                s(0.50f to 0.12f, 0.50f to 0.88f),
                s(0.50f to 0.34f, 0.16f to 0.76f),
                s(0.50f to 0.34f, 0.84f to 0.76f),
                s(0.30f to 0.70f, 0.70f to 0.70f)
            )
        ),
        KanjiEntry(
            id = "k_n5_010", character = "心",
            meanings = mt("heart; mind; spirit", "قلب؛ روح؛ ذهن", "cœur; esprit", "Herz; Geist", "corazón; mente", "心"),
            onyomi = listOf("シン"), kunyomi = listOf("こころ"),
            strokeCount = 4, radical = "心", components = listOf("心"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A cradled heart with three rhythmic pulses around it.", "قلب تحتضنه ثلاث نبضات.", "Un cœur avec trois battements.", "Ein Herz mit drei Pulsschlägen.", "Un corazón con tres latidos.", "一颗跃动的心脏。"),
            commonConfusions = listOf("必 (must: slash crosses heart)"),
            exampleVocabIds = listOf("v_n4_003"),
            exampleSentence = ExampleSentence("心が落ち着きました。", "心[こころ]が落[お]ち着[つ]きました。", "Kokoro ga ochitsukimashita.",
                mt("My mind calmed down.", "هدأ قلبي وبالى.", "Mon esprit s'est apaisé.", "Mein Herz hat sich beruhigt.", "Mi mente se calmó.", "我的心平静了下来。")),
            strokes = listOf(
                s(0.18f to 0.52f, 0.14f to 0.74f),
                s(0.32f to 0.44f, 0.38f to 0.80f, 0.74f to 0.80f, 0.76f to 0.64f),
                s(0.50f to 0.28f, 0.58f to 0.44f),
                s(0.76f to 0.38f, 0.88f to 0.58f)
            )
        ),
        KanjiEntry(
            id = "k_n4_001", character = "力",
            meanings = mt("power; strength", "قوة؛ طاقة", "force; puissance", "Kraft; Stärke", "fuerza; poder", "力；力量"),
            onyomi = listOf("リョク", "リキ"), kunyomi = listOf("ちから"),
            strokeCount = 2, radical = "力", components = listOf("力"),
            jlptLevel = JlptLevel.N4,
            mnemonic = mt("A flexed strong arm pulling upward with vigor.", "ذراع قوية تنثني بقوة.", "Un bras musclé fléchi.", "Ein angespannter Muskelarm.", "Un brazo fuerte flexionado.", "弯曲发力的强壮手臂。"),
            commonConfusions = listOf("刀 (sword: top does not stick out)"),
            exampleVocabIds = listOf("v_n3_005"),
            exampleSentence = ExampleSentence("継続は力なり。", "継続[けいぞく]は力[ちから]なり。", "Keizoku wa chikara nari.",
                mt("Persistence is power.", "الاستمرار هو القوة.", "La persévérance est une force.", "Ausdauer ist Stärke.", "La constancia es poder.", "坚持就是力量。")),
            strokes = listOf(
                s(0.20f to 0.34f, 0.80f to 0.34f, 0.72f to 0.82f, 0.56f to 0.78f),
                s(0.50f to 0.14f, 0.44f to 0.52f, 0.18f to 0.86f)
            )
        ),
        KanjiEntry(
            id = "k_n4_002", character = "目",
            meanings = mt("eye; look; item", "عين؛ هدف", "œil", "Auge", "ojo", "目；眼睛"),
            onyomi = listOf("モク"), kunyomi = listOf("め"),
            strokeCount = 5, radical = "目", components = listOf("目"),
            jlptLevel = JlptLevel.N4,
            mnemonic = mt("An upright eye showing its eyelids and iris.", "عين عمودية تظهر الجفنين والحدقة.", "Un œil vertical.", "Ein senkrechtes Auge.", "Un ojo vertical.", "竖起来的眼睛。"),
            commonConfusions = listOf("日 (day has only 1 middle bar)"),
            exampleVocabIds = listOf("v_n3_003"),
            exampleSentence = ExampleSentence("目標に向かって進みます。", "目標[もくひょう]に向[む]かって進[すす]みます。", "Mokuhyō ni mukatte susumimasu.",
                mt("I move forward toward my goal.", "أتقدم نحو هدفي.", "J'avance vers mon objectif.", "Ich gehe auf mein Ziel zu.", "Avanzo hacia mi meta.", "我朝着目标前进。")),
            strokes = listOf(
                s(0.30f to 0.14f, 0.30f to 0.86f),
                s(0.30f to 0.14f, 0.70f to 0.14f, 0.70f to 0.86f),
                s(0.30f to 0.38f, 0.70f to 0.38f),
                s(0.30f to 0.62f, 0.70f to 0.62f),
                s(0.30f to 0.84f, 0.70f to 0.84f)
            )
        ),
        KanjiEntry(
            id = "k_n3_001", character = "中",
            meanings = mt("middle; inside; center", "وسط؛ داخل", "milieu; dedans", "Mitte; innen", "centro; dentro", "中；中间"),
            onyomi = listOf("チュウ"), kunyomi = listOf("なか"),
            strokeCount = 4, radical = "丨", components = listOf("口", "丨"),
            jlptLevel = JlptLevel.N3,
            mnemonic = mt("An arrow piercing straight through the exact center.", "سهم يخترق المنتصف بدقة.", "Une flèche traversant le centre.", "Ein Pfeil genau durch die Mitte.", "Una flecha cruzando el centro.", "一箭穿心正中中央。"),
            commonConfusions = listOf("申 (report)"),
            exampleVocabIds = listOf("v_n3_005"),
            exampleSentence = ExampleSentence("今、勉強中です。", "今[いま]、勉強中[べんきょうちゅう]です。", "Ima, benkyō-chū desu.",
                mt("I'm in the middle of studying right now.", "أنا الآن في منتصف المذاكرة.", "Je suis en train d'étudier.", "Ich bin gerade beim Lernen.", "Estoy estudiando ahora mismo.", "我现在正在学习中。")),
            strokes = listOf(
                s(0.20f to 0.32f, 0.24f to 0.64f),
                s(0.20f to 0.32f, 0.80f to 0.32f, 0.76f to 0.64f),
                s(0.24f to 0.62f, 0.76f to 0.62f),
                s(0.50f to 0.10f, 0.50f to 0.90f)
            )
        ),
        KanjiEntry(
            id = "k_n2_001", character = "持",
            meanings = mt("hold; have; maintain", "يحمل؛ يملك؛ يحافظ", "tenir; posséder", "halten; haben", "sostener; tener", "持；持有"),
            onyomi = listOf("ジ"), kunyomi = listOf("も.つ"),
            strokeCount = 9, radical = "扌", components = listOf("扌", "寺"),
            jlptLevel = JlptLevel.N2,
            mnemonic = mt("A hand (扌) faithfully holding a temple (寺) treasure.", "يد تحمل كنزاً بثبات.", "Une main tenant fermement un temple.", "Eine Hand, die einen Tempel hält.", "Una mano sosteniendo un templo.", "手稳稳托住寺庙。"),
            commonConfusions = listOf("待 (wait: uses 彳 instead of 扌)"),
            exampleVocabIds = listOf("v_n2_001"),
            exampleSentence = ExampleSentence("自分の意見を持っています。", "自分[じぶん]の意見[いけん]を持[も]っています。", "Jibun no iken o motte imasu.",
                mt("I have my own opinion.", "لدي رأيي الخاص.", "J'ai ma propre opinion.", "Ich habe meine eigene Meinung.", "Tengo mi propia opinión.", "我有自己的观点。")),
            strokes = listOf(
                s(0.12f to 0.34f, 0.38f to 0.34f),
                s(0.26f to 0.14f, 0.26f to 0.86f, 0.16f to 0.78f),
                s(0.10f to 0.62f, 0.38f to 0.48f),
                s(0.46f to 0.28f, 0.82f to 0.28f),
                s(0.64f to 0.12f, 0.64f to 0.46f),
                s(0.40f to 0.46f, 0.88f to 0.46f),
                s(0.42f to 0.62f, 0.86f to 0.62f),
                s(0.74f to 0.46f, 0.74f to 0.88f, 0.62f to 0.80f),
                s(0.48f to 0.70f, 0.56f to 0.80f)
            )
        ),
        KanjiEntry(
            id = "k_n1_001", character = "顕",
            meanings = mt("appear; manifest; prominent", "بارز؛ ظاهر بوضوح", "manifeste; évident", "deutlich; offenbar", "manifiesto", "显；显著"),
            onyomi = listOf("ケン"), kunyomi = listOf("あき.らか"),
            strokeCount = 18, radical = "頁", components = listOf("日", "业", "頁"),
            jlptLevel = JlptLevel.N1,
            mnemonic = mt("Sun (日) illuminating every head (頁) so truths stand out conspicuously.", "الشمس تضيء الرأس فتظهر الحقائق بوضوح.", "Le soleil éclaire la tête pour révéler la vérité.", "Die Sonne erhellt das Haupt.", "El sol ilumina la cabeza revelando la verdad.", "阳光照耀头顶，真相显现。"),
            commonConfusions = listOf("願 (wish), 顧 (look back)"),
            exampleVocabIds = listOf("v_n1_001"),
            exampleSentence = ExampleSentence("成果が顕著に表れた。", "成果[せいか]が顕著[けんちょ]に表[あらわ]れた。", "Seika ga kencho ni arawareta.",
                mt("The results appeared conspicuously.", "ظهرت النتائج بوضوح بارز.", "Les résultats sont apparus clairement.", "Die Ergebnisse zeigten sich deutlich.", "Los resultados fueron evidentes.", "成果显著显现。")),
            strokes = listOf(
                s(0.16f to 0.18f, 0.42f to 0.18f, 0.42f to 0.44f, 0.16f to 0.44f),
                s(0.16f to 0.30f, 0.42f to 0.30f),
                s(0.28f to 0.50f, 0.28f to 0.82f),
                s(0.12f to 0.84f, 0.46f to 0.78f),
                s(0.54f to 0.18f, 0.86f to 0.18f),
                s(0.56f to 0.30f, 0.82f to 0.30f, 0.82f to 0.72f, 0.56f to 0.72f),
                s(0.54f to 0.82f, 0.88f to 0.86f)
            )
        ),
        KanjiEntry(
            id = "k_n3_002", character = "向",
            meanings = mt("face; head toward", "يتجه نحو؛ يواجه", "se diriger vers", "sich richten auf", "dirigirse hacia", "向；面对"),
            onyomi = listOf("コウ"), kunyomi = listOf("む.く", "む.かう"),
            strokeCount = 6, radical = "口", components = listOf("丿", "冂", "口"),
            jlptLevel = JlptLevel.N3,
            mnemonic = mt("A window opening facing out toward a new horizon.", "نافذة تفتح باتجاه أفق جديد.", "Une fenêtre tournée vers l'horizon.", "Ein Fenster zum neuen Horizont.", "Una ventana mirando al horizonte.", "朝向新方向的窗口。"),
            commonConfusions = listOf("尚 (furthermore)"),
            exampleVocabIds = listOf("v_n2_002"),
            exampleSentence = ExampleSentence("前向きに考えましょう。", "前向[まえむ]きに考[かんが]えましょう。", "Maemuki ni kangaemashō.",
                mt("Let's think positively (forward-facing).", "لنفكر بإيجابية وتفاؤل.", "Pensons positivement.", "Denken wir positiv.", "Pensemos positivamente.", "让我们积极向前看。")),
            strokes = listOf(
                s(0.50f to 0.12f, 0.38f to 0.28f),
                s(0.18f to 0.30f, 0.18f to 0.84f),
                s(0.18f to 0.30f, 0.82f to 0.30f, 0.82f to 0.84f, 0.70f to 0.78f),
                s(0.36f to 0.48f, 0.36f to 0.70f),
                s(0.36f to 0.48f, 0.64f to 0.48f, 0.64f to 0.70f),
                s(0.36f to 0.68f, 0.64f to 0.68f)
            )
        ),
        KanjiEntry(
            id = "k_n5_011", character = "月",
            meanings = mt("moon; month", "قمر؛ شهر", "lune; mois", "Mond; Monat", "luna; mes", "月；月亮"),
            onyomi = listOf("ゲツ", "ガツ"), kunyomi = listOf("つき"),
            strokeCount = 4, radical = "月", components = listOf("月"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A slender crescent moon shining between two soft cloud bands.", "هلال نحيل تتوسطه سحابتان رقيقتان.", "Un croissant de lune avec deux bandes de nuages.", "Ein Halbmond mit zwei Wolkenstreifen.", "Una luna creciente con dos franjas.", "一弯明月与两道云影。"),
            commonConfusions = listOf("日 (day is boxy and closed)", "用 (use has a vertical center stroke)"),
            exampleVocabIds = listOf("v_n5_027"),
            exampleSentence = ExampleSentence("今夜の月がとてもきれいです。", "今夜[こんや]の月[つき]がとてもきれいです。", "Konya no tsuki ga totemo kirei desu.",
                mt("Tonight's moon is very pretty.", "القمر الليلة جميل جداً.", "La lune de ce soir est très belle.", "Der Mond heute Nacht ist sehr schön.", "La luna de esta noche es muy bonita.", "今晚的月亮非常美。")),
            strokes = listOf(
                s(0.32f to 0.16f, 0.32f to 0.56f, 0.20f to 0.86f),
                s(0.32f to 0.16f, 0.70f to 0.16f, 0.70f to 0.86f, 0.58f to 0.78f),
                s(0.32f to 0.40f, 0.68f to 0.40f),
                s(0.30f to 0.60f, 0.68f to 0.60f)
            )
        ),
        KanjiEntry(
            id = "k_n5_012", character = "火",
            meanings = mt("fire", "نار", "feu", "Feuer", "fuego", "火"),
            onyomi = listOf("カ"), kunyomi = listOf("ひ", "び"),
            strokeCount = 4, radical = "火", components = listOf("火"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A glowing flame leaping upward with bright sparks flying left and right.", "لهب يتصاعد وتتطاير حوله شرارتان.", "Une flamme entourée de deux étincelles.", "Eine Flamme mit zwei Funken.", "Una llama con dos chispas.", "中间火焰向左右溅出火花。"),
            commonConfusions = listOf("人 (person has no side sparks)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("火曜日に会いましょう。", "火曜日[かようび]に会[あ]いましょう。", "Kayōbi ni aimashō.",
                mt("Let's meet on Tuesday.", "لنلتقِ يوم الثلاثاء.", "Rendez-vous mardi.", "Treffen wir uns am Dienstag.", "Quedemos el martes.", "周二见吧。")),
            strokes = listOf(
                s(0.24f to 0.34f, 0.32f to 0.50f),
                s(0.76f to 0.30f, 0.64f to 0.48f),
                s(0.50f to 0.14f, 0.48f to 0.54f, 0.18f to 0.86f),
                s(0.49f to 0.50f, 0.64f to 0.70f, 0.84f to 0.86f)
            )
        ),
        KanjiEntry(
            id = "k_n5_013", character = "木",
            meanings = mt("tree; wood", "شجرة؛ خشب", "arbre; bois", "Baum; Holz", "árbol; madera", "木；树"),
            onyomi = listOf("モク", "ボク"), kunyomi = listOf("き"),
            strokeCount = 4, radical = "木", components = listOf("木"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A sturdy trunk with wide branches and roots anchored into the ground.", "جذع قوي تمتد منه فروع وجذور.", "Un tronc avec branches et racines.", "Ein Stamm mit Ästen und Wurzeln.", "Un tronco con ramas y raíces.", "树干上长枝、下扎根。"),
            commonConfusions = listOf("本 (book adds a bar at the root)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("公園に大きな木があります。", "公園[こうえん]に大[おお]きな木[き]があります。", "Kōen ni ōkina ki ga arimasu.",
                mt("There is a big tree in the park.", "توجد شجرة كبيرة في الحديقة.", "Il y a un grand arbre dans le parc.", "Im Park steht ein großer Baum.", "Hay un árbol grande en el parque.", "公园里有一棵大树。")),
            strokes = listOf(
                s(0.18f to 0.36f, 0.82f to 0.36f),
                s(0.50f to 0.12f, 0.50f to 0.88f),
                s(0.50f to 0.36f, 0.16f to 0.78f),
                s(0.50f to 0.36f, 0.84f to 0.78f)
            )
        ),
        KanjiEntry(
            id = "k_n5_014", character = "金",
            meanings = mt("gold; money; metal", "ذهب؛ مال؛ معدن", "or; argent; métal", "Gold; Geld; Metall", "oro; dinero; metal", "金；钱"),
            onyomi = listOf("キン", "コン"), kunyomi = listOf("かね"),
            strokeCount = 8, radical = "金", components = listOf("𠆢", "王"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A mountain roof sheltering gleaming gold nuggets beneath.", "سقف جبل يخفي تحته سبائك ذهب لامعة.", "Un toit abritant des pépites d'or.", "Ein Dach über glänzendem Gold.", "Un techo cubriendo pepitas de oro.", "屋顶下埋藏着闪亮的黄金。"),
            commonConfusions = listOf("全 (all omits the two bottom dots)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("金曜日は仕事が早く終わります。", "金曜日[きんようび]は仕事[しごと]が早[はや]く終[お]わります。", "Kinyōbi wa shigoto ga hayaku owarimasu.",
                mt("Work finishes early on Friday.", "ينتهي العمل مبكراً يوم الجمعة.", "Le travail finit tôt vendredi.", "Freitags endet die Arbeit früh.", "El trabajo termina pronto el viernes.", "周五工作结束得早。")),
            strokes = listOf(
                s(0.50f to 0.10f, 0.14f to 0.42f),
                s(0.50f to 0.10f, 0.86f to 0.42f),
                s(0.30f to 0.40f, 0.70f to 0.40f),
                s(0.22f to 0.56f, 0.78f to 0.56f),
                s(0.50f to 0.40f, 0.50f to 0.84f),
                s(0.28f to 0.68f, 0.36f to 0.80f),
                s(0.72f to 0.66f, 0.62f to 0.80f),
                s(0.16f to 0.84f, 0.84f to 0.84f)
            )
        ),
        KanjiEntry(
            id = "k_n5_015", character = "土",
            meanings = mt("soil; earth; ground", "تراب؛ أرض", "terre; sol", "Erde; Boden", "tierra; suelo", "土；土地"),
            onyomi = listOf("ド", "ト"), kunyomi = listOf("つち"),
            strokeCount = 3, radical = "土", components = listOf("十", "一"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A tiny plant cross sprouting out of a wide mound of earth.", "نبتة صغيرة تنمو من أرض واسعة.", "Une pousse sortant d'un sol large.", "Ein Pflänzchen auf breitem Boden.", "Un brote saliendo de la tierra.", "宽厚的土地上长出幼苗。"),
            commonConfusions = listOf("士 (samurai: top bar is longer than bottom)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("土曜日は公園を散歩します。", "土曜日[どようび]は公園[こうえん]を散歩[さんぽ]します。", "Doyōbi wa kōen o sanpo shimasu.",
                mt("On Saturday I take a walk in the park.", "أتمشى في الحديقة يوم السبت.", "Le samedi je me promène au parc.", "Samstags spaziere ich im Park.", "Los sábados paseo por el parque.", "周六我在公园散步。")),
            strokes = listOf(
                s(0.24f to 0.46f, 0.76f to 0.46f),
                s(0.50f to 0.14f, 0.50f to 0.82f),
                s(0.14f to 0.82f, 0.86f to 0.82f)
            )
        ),
        KanjiEntry(
            id = "k_n5_016", character = "川",
            meanings = mt("river; stream", "نهر؛ جدول", "rivière; fleuve", "Fluss", "río", "川；河流"),
            onyomi = listOf("セン"), kunyomi = listOf("かわ"),
            strokeCount = 3, radical = "川", components = listOf("川"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("Three flowing channels of cool river water gliding downstream.", "ثلاثة مجارٍ مائية تنساب بهدوء.", "Trois courants d'une rivière.", "Drei Wasserläufe eines Flusses.", "Tres corrientes de un río.", "三条奔流而下的河道。"),
            commonConfusions = listOf("州 (state adds islands/dots)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("町の近くにきれいな川があります。", "町[まち]の近[ちか]くにきれいな川[かわ]があります。", "Machi no chikaku ni kirei na kawa ga arimasu.",
                mt("There is a clean river near the town.", "يوجد نهر نقي بالقرب من البلدة.", "Il y a une belle rivière près de la ville.", "Nahe der Stadt gibt es einen sauberen Fluss.", "Hay un río limpio cerca del pueblo.", "城镇附近有一条清澈的河流。")),
            strokes = listOf(
                s(0.26f to 0.18f, 0.26f to 0.56f, 0.16f to 0.86f),
                s(0.50f to 0.20f, 0.50f to 0.76f),
                s(0.76f to 0.14f, 0.76f to 0.88f)
            )
        ),
        KanjiEntry(
            id = "k_n5_017", character = "大",
            meanings = mt("big; large; great", "كبير؛ عظيم", "grand", "groß", "grande", "大"),
            onyomi = listOf("ダイ", "タイ"), kunyomi = listOf("おお.きい"),
            strokeCount = 3, radical = "大", components = listOf("一", "人"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A person stretching both arms wide to show something huge!", "شخص يفتح ذراعيه على وسعهما ليصف شيئاً كبيراً.", "Une personne écartant grand les bras.", "Ein Mensch mit weit ausgebreiteten Armen.", "Una persona abriendo los brazos.", "张开双臂表示“大”。"),
            commonConfusions = listOf("犬 (dog adds a dot), 太 (thick adds a dot below)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("とても大きな夢を持っています。", "とても大[おお]きな夢[ゆめ]を持[も]っています。", "Totemo ōkina yume o motte imasu.",
                mt("I have a very big dream.", "لدي حلم كبير جداً.", "J'ai un très grand rêve.", "Ich habe einen sehr großen Traum.", "Tengo un sueño muy grande.", "我怀着一个很大的梦想。")),
            strokes = listOf(
                s(0.16f to 0.36f, 0.84f to 0.36f),
                s(0.50f to 0.12f, 0.46f to 0.50f, 0.16f to 0.86f),
                s(0.48f to 0.42f, 0.64f to 0.66f, 0.86f to 0.86f)
            )
        ),
        KanjiEntry(
            id = "k_n5_018", character = "小",
            meanings = mt("small; little", "صغير", "petit", "klein", "pequeño", "小"),
            onyomi = listOf("ショウ"), kunyomi = listOf("ちい.さい", "こ"),
            strokeCount = 3, radical = "小", components = listOf("小"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A tiny center hook flanked by two delicate drops.", "خطّاف صغير في الوسط وحوله نقطتان صغيرتان.", "Un petit crochet central entre deux gouttes.", "Ein kleiner Haken mit zwei Punkten.", "Un gancho central con dos puntos.", "中间一竖两侧各一点，小巧玲珑。"),
            commonConfusions = listOf("少 (few adds a diagonal slash below)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("小さなカフェに入りました。", "小[ちい]さなカフェに入[はい]りました。", "Chiisana kafe ni hairimashita.",
                mt("I stepped into a small café.", "دخلت إلى مقهى صغير.", "Je suis entré dans un petit café.", "Ich ging in ein kleines Café.", "Entré a una cafetería pequeña.", "我走进了一家小咖啡馆。")),
            strokes = listOf(
                s(0.50f to 0.14f, 0.50f to 0.84f, 0.38f to 0.74f),
                s(0.28f to 0.38f, 0.16f to 0.66f),
                s(0.72f to 0.38f, 0.86f to 0.66f)
            )
        ),
        KanjiEntry(
            id = "k_n5_019", character = "口",
            meanings = mt("mouth; opening; entrance", "فم؛ مدخل", "bouche; entrée", "Mund; Eingang", "boca; entrada", "口"),
            onyomi = listOf("コウ", "ク"), kunyomi = listOf("くち"),
            strokeCount = 3, radical = "口", components = listOf("口"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A simple open square representing a speaking mouth or doorway.", "مربع مفتوح يرمز للفم أو المدخل.", "Un carré simple évoquant une bouche.", "Ein offenes Quadrat wie ein Mund.", "Un cuadrado simple como una boca.", "张开的方形就是一张口。"),
            commonConfusions = listOf("日 (day has a line in the middle)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("駅の北口で待ち合わせます。", "駅[えき]の北口[きたぐち]で待[ま]ち合[あ]わせます。", "Eki no kitaguchi de machiawasemasu.",
                mt("We will meet at the north exit of the station.", "سنلتقي عند المخرج الشمالي للمحطة.", "Rendez-vous à la sortie nord de la gare.", "Treffpunkt ist der Nordausgang des Bahnhofs.", "Nos vemos en la salida norte.", "我们在车站北口碰面。")),
            strokes = listOf(
                s(0.22f to 0.24f, 0.26f to 0.78f),
                s(0.22f to 0.24f, 0.78f to 0.24f, 0.74f to 0.78f),
                s(0.26f to 0.76f, 0.74f to 0.76f)
            )
        ),
        KanjiEntry(
            id = "k_n5_020", character = "手",
            meanings = mt("hand", "يد", "main", "Hand", "mano", "手"),
            onyomi = listOf("シュ"), kunyomi = listOf("て"),
            strokeCount = 4, radical = "手", components = listOf("手"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("Outstretched fingers across a palm connected to the wrist below.", "أصابع ممدودة فوق كف يتصل بالمعصم.", "Des doigts ouverts sur la paume.", "Ausgestreckte Finger über der Handfläche.", "Dedos extendidos sobre la palma.", "横竖交错如伸开的五指手掌。"),
            commonConfusions = listOf("毛 (fur curves to the right)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("食べる前に手を洗いましょう。", "食[た]べる前[まえ]に手[て]を洗[あら]いましょう。", "Taberu mae ni te o araimashō.",
                mt("Let's wash our hands before eating.", "لنغسل أيدينا قبل الأكل.", "Lavons-nous les mains avant de manger.", "Waschen wir uns vor dem Essen die Hände.", "Lavémonos las manos antes de comer.", "饭前洗手吧。")),
            strokes = listOf(
                s(0.70f to 0.16f, 0.28f to 0.28f),
                s(0.22f to 0.44f, 0.78f to 0.44f),
                s(0.14f to 0.62f, 0.86f to 0.62f),
                s(0.50f to 0.22f, 0.50f to 0.86f, 0.36f to 0.78f)
            )
        ),
        KanjiEntry(
            id = "k_n4_003", character = "今",
            meanings = mt("now; present", "الآن؛ الحالي", "maintenant", "jetzt; heute", "ahora; hoy", "今；现在"),
            onyomi = listOf("コン", "キン"), kunyomi = listOf("いま"),
            strokeCount = 4, radical = "人", components = listOf("𠆢", "一", "フ"),
            jlptLevel = JlptLevel.N4,
            mnemonic = mt("A clock hands roof pointing right down onto this very moment!", "سقف يشير مباشرة إلى هذه اللحظة الحاضرة.", "Un toit pointant sur l'instant présent.", "Ein Dach genau über dem Jetzt.", "Un techo señalando el presente.", "屋盖罩住此时此刻。"),
            commonConfusions = listOf("令 (command adds a bottom stroke/drop)"),
            exampleVocabIds = listOf("v_n5_024"),
            exampleSentence = ExampleSentence("今、ちょうど駅に着きました。", "今[いま]、ちょうど駅[えき]に着[つ]きました。", "Ima, chōdo eki ni tsukimashita.",
                mt("I just arrived at the station right now.", "وصلتُ للتو إلى المحطة الآن.", "Je viens d'arriver à la gare.", "Ich bin gerade am Bahnhof angekommen.", "Acabo de llegar a la estación.", "我现在刚到车站。")),
            strokes = listOf(
                s(0.50f to 0.12f, 0.14f to 0.44f),
                s(0.50f to 0.12f, 0.86f to 0.44f),
                s(0.32f to 0.44f, 0.68f to 0.44f),
                s(0.24f to 0.60f, 0.74f to 0.60f, 0.52f to 0.88f)
            )
        ),
        KanjiEntry(
            id = "k_n3_003", character = "正",
            meanings = mt("correct; right; straight", "صحيح؛ مستقيم؛ عادل", "correct; juste; droit", "richtig; korrekt", "correcto; recto", "正；正确"),
            onyomi = listOf("セイ", "ショウ"), kunyomi = listOf("ただ.しい", "まさ"),
            strokeCount = 5, radical = "止", components = listOf("一", "止"),
            jlptLevel = JlptLevel.N3,
            mnemonic = mt("Stopping (止) cleanly at the single right line (一) = correct!", "الوقوف بدقة عند الخط الواحد الصحيح.", "S'arrêter (止) exactement sur la ligne droite (一).", "Genau an der richtigen Linie anhalten.", "Detenerse justo en la línea correcta.", "一横之下端正止步即为“正”。"),
            commonConfusions = listOf("止 (stop lacks the top horizontal stroke)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("正しい答えを選んでください。", "正[ただ]しい答[こた]えを選[えら]んでください。", "Tadashii kotae o erande kudasai.",
                mt("Please choose the correct answer.", "يرجى اختيار الإجابة الصحيحة.", "Choisissez la bonne réponse.", "Bitte wählen Sie die richtige Antwort.", "Elige la respuesta correcta.", "请选择正确答案。")),
            strokes = listOf(
                s(0.20f to 0.22f, 0.80f to 0.22f),
                s(0.50f to 0.22f, 0.50f to 0.82f),
                s(0.50f to 0.50f, 0.78f to 0.50f),
                s(0.28f to 0.44f, 0.28f to 0.82f),
                s(0.14f to 0.82f, 0.86f to 0.82f)
            )
        ),
        KanjiEntry(
            id = "k_n5_021", character = "上",
            meanings = mt("up; above; top; ascend", "فوق؛ أعلى؛ يصعد", "haut; dessus; monter", "oben; hinauf", "arriba; subir", "上；上面；上升"),
            onyomi = listOf("ジョウ", "ショウ"), kunyomi = listOf("うえ", "あ.がる", "のぼ.る"),
            strokeCount = 3, radical = "一", components = listOf("一", "丨"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A short branch pointing upward from the ground line.", "خط قصير يشير إلى أعلى فوق خط الأرض.", "Un repère pointant vers le haut.", "Ein Pfeil nach oben über der Linie.", "Una marca apuntando hacia arriba.", "横线之上竖起一根指针，表示“上”。"),
            commonConfusions = listOf("下 (down points below the top bar)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("机の上に本があります。", "机[つくえ]の上[うえ]に本[ほん]があります。", "Tsukue no ue ni hon ga arimasu.",
                mt("There is a book on top of the desk.", "يوجد كتاب فوق المكتب.", "Il y a un livre sur le bureau.", "Auf dem Schreibtisch liegt ein Buch.", "Hay un libro sobre el escritorio.", "桌子上面有一本书。")),
            strokes = listOf(
                s(0.50f to 0.16f, 0.50f to 0.82f),
                s(0.50f to 0.48f, 0.80f to 0.48f),
                s(0.14f to 0.82f, 0.86f to 0.82f)
            )
        ),
        KanjiEntry(
            id = "k_n5_022", character = "下",
            meanings = mt("down; below; under; descend", "تحت؛ أسفل؛ ينزل", "bas; dessous; descendre", "unten; hinunter", "abajo; bajar", "下；下面；下降"),
            onyomi = listOf("カ", "ゲ"), kunyomi = listOf("した", "さ.がる", "くだ.る"),
            strokeCount = 3, radical = "一", components = listOf("一", "丨"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A marker hanging downward underneath the ceiling bar.", "خط قصير يتدلى أسفل الخط العلوي.", "Un repère pointant vers le bas.", "Ein Marker unter der Deckenlinie.", "Una marca colgando hacia abajo.", "横线之下挂着一根指针，表示“下”。"),
            commonConfusions = listOf("上 (up stands above the bottom bar)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("椅子の下に猫がいます。", "椅子[いす]の下[した]に猫[ねこ]がいます。", "Isu no shita ni neko ga imasu.",
                mt("There is a cat under the chair.", "توجد قطة تحت الكرسي.", "Il y a un chat sous la chaise.", "Unter dem Stuhl sitzt eine Katze.", "Hay un gato debajo de la silla.", "椅子下面有一只猫。")),
            strokes = listOf(
                s(0.14f to 0.18f, 0.86f to 0.18f),
                s(0.50f to 0.18f, 0.50f to 0.86f),
                s(0.50f to 0.42f, 0.78f to 0.56f)
            )
        ),
        KanjiEntry(
            id = "k_n5_023", character = "左",
            meanings = mt("left", "يسار", "gauche", "links", "izquierda", "左；左边"),
            onyomi = listOf("サ"), kunyomi = listOf("ひだり"),
            strokeCount = 5, radical = "工", components = listOf("𠂇", "工"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("Left hand holding a carpenter's square (工) for craftwork!", "اليد اليسرى تمسك أداة النجار (工).", "La main gauche tient l'équerre 工.", "Die linke Hand hält das Werkzeug 工.", "La mano izquierda sostiene 工.", "左手拿着尺具“工”，即为“左”。"),
            commonConfusions = listOf("右 (right puts mouth 口 inside, like eating with the right hand)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("次の角を左に曲がってください。", "次[つぎ]の角[かど]を左[ひだり]に曲[ま]がってください。", "Tsugi no kado o hidari ni magatte kudasai.",
                mt("Please turn left at the next corner.", "انعطف يساراً عند الزاوية التالية.", "Tournez à gauche au prochain coin.", "An der nächsten Ecke links abbiegen.", "Gira a la izquierda en la esquina.", "请在下一个拐角向左转。")),
            strokes = listOf(
                s(0.16f to 0.30f, 0.84f to 0.30f),
                s(0.46f to 0.14f, 0.16f to 0.80f),
                s(0.40f to 0.52f, 0.78f to 0.52f),
                s(0.58f to 0.52f, 0.58f to 0.82f),
                s(0.32f to 0.82f, 0.86f to 0.82f)
            )
        ),
        KanjiEntry(
            id = "k_n5_024", character = "右",
            meanings = mt("right", "يمين", "droite", "rechts", "derecha", "右；右边"),
            onyomi = listOf("ウ", "ユウ"), kunyomi = listOf("みぎ"),
            strokeCount = 5, radical = "口", components = listOf("𠂇", "口"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("Right hand bringing food to the mouth (口).", "اليد اليمنى تقرّب الطعام من الفم (口).", "La main droite porte la nourriture à la bouche 口.", "Die rechte Hand führt zum Mund 口.", "La mano derecha lleva comida a 口.", "右手把食物送到口（口）边，即为“右”。"),
            commonConfusions = listOf("左 (left holds 工; stroke 1 & 2 order is swapped!)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("右の手で鉛筆を持ちます。", "右[みぎ]の手[て]で鉛筆[えんぴつ]を持[も]ちます。", "Migi no te de enpitsu o mochimasu.",
                mt("I hold a pencil with my right hand.", "أمسك القلم بيدي اليمنى.", "Je tiens le crayon de la main droite.", "Ich halte den Stift rechts.", "Sostengo el lápiz con la derecha.", "我用右手拿铅笔。")),
            strokes = listOf(
                s(0.48f to 0.14f, 0.16f to 0.72f),
                s(0.16f to 0.34f, 0.86f to 0.34f),
                s(0.42f to 0.54f, 0.42f to 0.84f),
                s(0.42f to 0.54f, 0.78f to 0.54f, 0.78f to 0.84f),
                s(0.42f to 0.84f, 0.78f to 0.84f)
            )
        ),
        KanjiEntry(
            id = "k_n5_025", character = "出",
            meanings = mt("exit; go out; leave; emit", "يخرج؛ يغادر؛ يُظهر", "sortir; quitter", "hinausgehen; ausfahren", "salir; sacar", "出；出去；离开"),
            onyomi = listOf("シュツ", "スイ"), kunyomi = listOf("で.る", "だ.す"),
            strokeCount = 5, radical = "凵", components = listOf("山", "凵"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("One mountain peak stepping right out of another — going out!", "قمة تخرج فوق قمة أخرى كمن يغادر للخارج.", "Un sommet qui sort d'un autre.", "Zwei Gipfel, einer tritt hinaus.", "Dos picos saliendo hacia afuera.", "一座山从另一座山中冒出来，表示“出”。"),
            commonConfusions = listOf("山 (mountain has just one row)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("毎朝八時に家を出ます。", "毎朝[まいあさ]八時[はちじ]に家[いえ]を出[で]ます。", "Maiasa hachiji ni ie o demasu.",
                mt("I leave home at eight every morning.", "أغادر المنزل في الثامنة كل صباح.", "Je sors de chez moi à 8h chaque matin.", "Ich verlasse morgens um acht das Haus.", "Salgo de casa a las ocho.", "我每天早上八点出门。")),
            strokes = listOf(
                s(0.50f to 0.14f, 0.50f to 0.84f),
                s(0.24f to 0.28f, 0.24f to 0.50f, 0.76f to 0.50f),
                s(0.76f to 0.28f, 0.76f to 0.50f),
                s(0.18f to 0.62f, 0.18f to 0.84f, 0.82f to 0.84f),
                s(0.82f to 0.62f, 0.82f to 0.86f)
            )
        ),
        KanjiEntry(
            id = "k_n5_026", character = "入",
            meanings = mt("enter; insert; put in", "يدخل؛ يُدرج", "entrer; insérer", "eintreten; hineinlegen", "entrar; meter", "入；进入"),
            onyomi = listOf("ニュウ"), kunyomi = listOf("はい.る", "い.れる"),
            strokeCount = 2, radical = "入", components = listOf("入"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A tent flap inviting you to step inside.", "مدخل خيمة يدعوك للدخول.", "Une entrée de tente qui s'ouvre.", "Ein Zelteingang zum Eintreten.", "Una entrada que invita a pasar.", "像张开的帐篷入口，表示“入”。"),
            commonConfusions = listOf("人 (person leans from left under right; 入 leans from right over left!)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("どうぞ部屋に入ってください。", "どうぞ部屋[へや]に入[はい]ってください。", "Dōzo heya ni haitte kudasai.",
                mt("Please come into the room.", "تفضل بالدخول إلى الغرفة.", "Entrez dans la pièce, je vous prie.", "Bitte treten Sie ins Zimmer ein.", "Por favor entra en la habitación.", "请进房间吧。")),
            strokes = listOf(
                s(0.46f to 0.36f, 0.16f to 0.84f),
                s(0.36f to 0.18f, 0.84f to 0.84f)
            )
        ),
        KanjiEntry(
            id = "k_n5_027", character = "見",
            meanings = mt("see; look; watch", "يرى؛ ينظر؛ يشاهد", "voir; regarder", "sehen; schauen", "ver; mirar", "见；看"),
            onyomi = listOf("ケン"), kunyomi = listOf("み.る", "み.える", "み.せる"),
            strokeCount = 7, radical = "見", components = listOf("目", "儿"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("An eye (目) walking around on two legs (儿) looking at everything!", "عين (目) تمشي على ساقين (儿) تشاهد العالم.", "Un œil (目) monté sur des jambes (儿).", "Ein Auge (目) auf Beinen (儿).", "Un ojo (目) con piernas (儿).", "眼睛（目）长出双腿（儿）到处“看”。"),
            commonConfusions = listOf("貝 (shellfish has tiny dots instead of curving legs)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("週末に家族と映画を見ました。", "週末[しゅうまつ]に家族[かぞく]と映画[えいが]を見[み]ました。", "Shūmatsu ni kazoku to eiga o mimashita.",
                mt("I watched a movie with my family on the weekend.", "شاهدت فيلماً مع عائلتي في عطلة نهاية الأسبوع.", "J'ai vu un film en famille le week-end.", "Am Wochenende sah ich einen Film mit meiner Familie.", "Vi una película con mi familia.", "周末和家人一起看了电影。")),
            strokes = listOf(
                s(0.30f to 0.14f, 0.30f to 0.56f),
                s(0.30f to 0.14f, 0.70f to 0.14f, 0.70f to 0.56f),
                s(0.30f to 0.28f, 0.70f to 0.28f),
                s(0.30f to 0.42f, 0.70f to 0.42f),
                s(0.30f to 0.56f, 0.70f to 0.56f),
                s(0.42f to 0.56f, 0.16f to 0.88f),
                s(0.58f to 0.56f, 0.58f to 0.82f, 0.84f to 0.84f, 0.84f to 0.72f)
            )
        ),
        KanjiEntry(
            id = "k_n5_028", character = "年",
            meanings = mt("year", "سنة؛ عام", "année; an", "Jahr", "año", "年"),
            onyomi = listOf("ネン"), kunyomi = listOf("とし"),
            strokeCount = 6, radical = "干", components = listOf("𠂉", "干"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A rice sheaf drying upright marking one harvest cycle — a year.", "حزمة أرز تمثل دورة حصاد واحدة أي سنة.", "Une gerbe de riz marquant une récolte annuelle.", "Eine Erntegarbe als Symbol für ein Jahr.", "Una gavilla que marca un año.", "象征一次收成周期，即一“年”。"),
            commonConfusions = listOf("午 (noon lacks the top slanted stroke and lower horizontal bar)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("今年は日本へ旅行したいです。", "今年[ことし]は日本[にほん]へ旅行[りょこう]したいです。", "Kotoshi wa Nihon e ryokō shitai desu.",
                mt("I want to travel to Japan this year.", "أريد السفر إلى اليابان هذا العام.", "Je veux voyager au Japon cette année.", "Dieses Jahr möchte ich nach Japan reisen.", "Quiero viajar a Japón este año.", "今年我想去日本旅行。")),
            strokes = listOf(
                s(0.36f to 0.12f, 0.18f to 0.40f),
                s(0.30f to 0.26f, 0.80f to 0.26f),
                s(0.28f to 0.46f, 0.76f to 0.46f),
                s(0.28f to 0.46f, 0.28f to 0.66f),
                s(0.14f to 0.66f, 0.86f to 0.66f),
                s(0.54f to 0.26f, 0.54f to 0.88f)
            )
        ),
        KanjiEntry(
            id = "k_n5_029", character = "時",
            meanings = mt("time; hour; o'clock", "وقت؛ ساعة", "temps; heure", "Zeit; Uhr", "tiempo; hora", "时；时间"),
            onyomi = listOf("ジ"), kunyomi = listOf("とき"),
            strokeCount = 10, radical = "日", components = listOf("日", "寺"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("The sun (日) moving steadily past the temple (寺) marks every hour.", "الشمس (日) تتحرك فوق المعبد (寺) معلنة مرور الوقت.", "Le soleil (日) au-dessus du temple (寺) marque l'heure.", "Die Sonne (日) über dem Tempel (寺) misst die Zeit.", "El sol (日) sobre el templo (寺) marca la hora.", "太阳（日）照过寺庙（寺），标记“时”间。"),
            commonConfusions = listOf("持 (hold replaces sun 日 with hand 扌)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("今は何時ですか。", "今[いま]は何時[なんじ]ですか。", "Ima wa nanji desu ka.",
                mt("What time is it now?", "كم الساعة الآن؟", "Quelle heure est-il ?", "Wie spät ist es?", "¿Qué hora es?", "现在几点了？")),
            strokes = listOf(
                s(0.16f to 0.22f, 0.16f to 0.76f),
                s(0.16f to 0.22f, 0.36f to 0.22f, 0.36f to 0.76f),
                s(0.16f to 0.48f, 0.36f to 0.48f),
                s(0.16f to 0.76f, 0.36f to 0.76f),
                s(0.46f to 0.26f, 0.80f to 0.26f),
                s(0.62f to 0.12f, 0.62f to 0.44f),
                s(0.42f to 0.44f, 0.86f to 0.44f),
                s(0.44f to 0.62f, 0.84f to 0.62f),
                s(0.72f to 0.46f, 0.72f to 0.88f, 0.58f to 0.80f),
                s(0.48f to 0.70f, 0.58f to 0.78f)
            )
        ),
        KanjiEntry(
            id = "k_n5_030", character = "分",
            meanings = mt("minute; divide; understand", "دقيقة؛ يقسم؛ يفهم", "minute; diviser; comprendre", "Minute; teilen; verstehen", "minuto; dividir; entender", "分；分钟；明白"),
            onyomi = listOf("ブン", "フン", "プン"), kunyomi = listOf("わ.かる", "わ.ける"),
            strokeCount = 4, radical = "刀", components = listOf("八", "刀"),
            jlptLevel = JlptLevel.N5,
            mnemonic = mt("A blade (刀) splitting things cleanly into two (八) makes you understand!", "سيف (刀) يقسم الشيء إلى نصفين (八) ليتضح المعنى.", "Un couteau (刀) sépare en deux (八).", "Ein Messer (刀) teilt sauber in zwei (八).", "Una hoja (刀) divide en dos (八).", "用刀（刀）把东西分成两份（八）。"),
            commonConfusions = listOf("公 (public has ム on bottom instead of 刀)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("駅まで十分くらいかかります。", "駅[えき]まで十分[じゅっぷん]くらいかかります。", "Eki made juppun kurai kakarimasu.",
                mt("It takes about ten minutes to reach the station.", "يستغرق الوصول للمحطة حوالي عشر دقائق.", "Il faut dix minutes jusqu'à la gare.", "Bis zum Bahnhof sind es zehn Minuten.", "Tarda diez minutos hasta la estación.", "到车站大约需要十分钟。")),
            strokes = listOf(
                s(0.40f to 0.16f, 0.16f to 0.48f),
                s(0.56f to 0.14f, 0.84f to 0.48f),
                s(0.28f to 0.48f, 0.72f to 0.48f, 0.66f to 0.86f, 0.54f to 0.78f),
                s(0.46f to 0.50f, 0.22f to 0.84f)
            )
        ),
        KanjiEntry(
            id = "k_n4_004", character = "聞",
            meanings = mt("hear; listen; ask", "يسمع؛ يصغي؛ يسأل", "entendre; écouter; demander", "hören; fragen", "oír; escuchar; preguntar", "闻；听；问"),
            onyomi = listOf("ブン", "モン"), kunyomi = listOf("き.く", "き.こえる"),
            strokeCount = 14, radical = "耳", components = listOf("門", "耳"),
            jlptLevel = JlptLevel.N4,
            mnemonic = mt("Pressing an ear (耳) right against the gate (門) to hear what's inside!", "وضع الأذن (耳) عند البوابة (門) لسماع ما بالداخل.", "Coller l'oreille (耳) à la porte (門) pour écouter.", "Das Ohr (耳) ans Tor (門) halten.", "Poner la oreja (耳) en la puerta (門).", "把耳朵（耳）贴在门（門）上细“听”。"),
            commonConfusions = listOf("間 (sun 日 in the gate = interval, not ear 耳)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("毎朝ニュースを聞きます。", "毎朝[まいあさ]ニュースを聞[き]きます。", "Maiasa nyūsu o kikimasu.",
                mt("I listen to the news every morning.", "أستمع إلى الأخبار كل صباح.", "J'écoute les nouvelles chaque matin.", "Ich höre jeden Morgen Nachrichten.", "Escucho las noticias cada mañana.", "我每天早上听新闻。")),
            strokes = listOf(
                s(0.18f to 0.14f, 0.18f to 0.88f),
                s(0.18f to 0.14f, 0.42f to 0.14f, 0.42f to 0.42f),
                s(0.18f to 0.28f, 0.42f to 0.28f),
                s(0.18f to 0.42f, 0.42f to 0.42f),
                s(0.58f to 0.14f, 0.58f to 0.42f),
                s(0.58f to 0.14f, 0.82f to 0.14f, 0.82f to 0.88f),
                s(0.58f to 0.28f, 0.82f to 0.28f),
                s(0.58f to 0.42f, 0.82f to 0.42f),
                s(0.32f to 0.52f, 0.68f to 0.52f),
                s(0.38f to 0.52f, 0.38f to 0.78f),
                s(0.38f to 0.62f, 0.62f to 0.62f),
                s(0.38f to 0.70f, 0.62f to 0.70f),
                s(0.30f to 0.80f, 0.66f to 0.74f),
                s(0.62f to 0.52f, 0.62f to 0.88f)
            )
        ),
        KanjiEntry(
            id = "k_n4_005", character = "語",
            meanings = mt("language; word; tell", "لغة؛ كلمة؛ يروي", "langue; mot; raconter", "Sprache; Wort", "idioma; palabra", "语；语言"),
            onyomi = listOf("ゴ"), kunyomi = listOf("かた.る"),
            strokeCount = 14, radical = "言", components = listOf("言", "吾"),
            jlptLevel = JlptLevel.N4,
            mnemonic = mt("Words (言) spoken by five (五) mouths (口) around the table = language!", "كلمات (言) تتناقلها خمسة (五) أفواه (口) تكوّن لغة.", "Des paroles (言) pour cinq (五) bouches (口).", "Worte (言) von fünf (五) Mündern (口).", "Palabras (言) de cinco (五) bocas (口).", "言（言语）加吾（五口相传），构成“语”言。"),
            commonConfusions = listOf("話 (talk puts tongue 舌 on the right instead of 吾)"),
            exampleVocabIds = emptyList(),
            exampleSentence = ExampleSentence("日本語の勉強はとても楽しいです。", "日本語[にほんご]の勉強[べんきょう]はとても楽[たの]しいです。", "Nihongo no benkyō wa totemo tanoshii desu.",
                mt("Studying Japanese is very enjoyable.", "دراسة اليابانية ممتعة جداً.", "Étudier le japonais est très agréable.", "Japanisch lernen macht großen Spaß.", "Estudiar japonés es muy divertido.", "学习日语非常有趣。")),
            strokes = listOf(
                s(0.24f to 0.14f, 0.30f to 0.22f),
                s(0.14f to 0.28f, 0.40f to 0.28f),
                s(0.18f to 0.40f, 0.36f to 0.40f),
                s(0.18f to 0.52f, 0.36f to 0.52f),
                s(0.18f to 0.64f, 0.18f to 0.84f),
                s(0.18f to 0.64f, 0.36f to 0.64f, 0.36f to 0.84f),
                s(0.18f to 0.84f, 0.36f to 0.84f),
                s(0.48f to 0.20f, 0.82f to 0.20f),
                s(0.64f to 0.20f, 0.56f to 0.50f),
                s(0.50f to 0.34f, 0.78f to 0.34f, 0.74f to 0.50f),
                s(0.44f to 0.50f, 0.86f to 0.50f),
                s(0.50f to 0.62f, 0.50f to 0.84f),
                s(0.50f to 0.62f, 0.80f to 0.62f, 0.80f to 0.84f),
                s(0.50f to 0.84f, 0.80f to 0.84f)
            )
        )
    ).let { base -> (base + KanjiN5Extra.entries + KanjiN4Extra.entries + KanjiN3Extra.entries + KanjiN2Extra.entries + KanjiN1Extra.entries + KanjiBeyondN1Extra.entries).sortedBy { it.jlptLevel.rank } }
}
