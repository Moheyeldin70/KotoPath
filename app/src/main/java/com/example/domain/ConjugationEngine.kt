package com.example.domain

import kotlin.random.Random

enum class VerbGroup(val labelEn: String, val labelAr: String, val shortLabel: String) {
    GODAN("Godan (u-verb)", "أفعال غودان (Group 1)", "Godan"),
    ICHIDAN("Ichidan (ru-verb)", "أفعال إيتشيدان (Group 2)", "Ichidan"),
    IRREGULAR("Irregular", "أفعال شاذة (Group 3)", "Irregular")
}

enum class ConjugationForm(val labelEn: String, val labelAr: String, val hint: String) {
    DICTIONARY("Dictionary", "صيغة القاموس", "Base plain non-past form"),
    MASU("Polite (ます)", "الصيغة المهذبة (ます)", "Standard polite present/future"),
    NEGATIVE("Negative (ない)", "صيغة النفي (ない)", "Plain non-past negative"),
    TE("Te-form (て)", "صيغة て", "Connective / request / progressive stem"),
    TA("Past (た)", "الماضي البسيط (た)", "Plain past affirmative"),
    POTENTIAL("Potential", "صيغة الاستطاعة", "Can / be able to do"),
    PASSIVE("Passive (受身)", "المبني للمجهول", "Is done by someone / affected by"),
    CAUSATIVE("Causative (使役)", "صيغة السببية", "Make or let someone do"),
    CAUSATIVE_PASSIVE("Causative-Passive", "السببية المجهولة", "Be made/forced to do"),
    VOLITIONAL("Volitional", "صيغة الإرادة", "Let's do / intend to do"),
    IMPERATIVE("Imperative", "صيغة الأمر", "Direct command"),
    CONDITIONAL_BA("Conditional (ば)", "الشرط (ば)", "If / provided that")
}

data class ConjugationVerb(
    val id: String,
    val dictionary: String,
    val reading: String,
    val furigana: String,
    val group: VerbGroup,
    val jlptLevel: JlptLevel,
    val meaning: MultiText
)

data class ConjugatedResult(
    val form: ConjugationForm,
    val value: String,
    val reading: String,
    val romaji: String
)

data class SentenceOrderItem(
    val id: String,
    val jlptLevel: JlptLevel,
    val fragments: List<String>,
    val fullSentence: String,
    val furigana: String,
    val romaji: String,
    val translation: MultiText
)

object ConjugationEngine {

    private fun mt(en: String, ar: String, fr: String, de: String, es: String, zh: String) =
        MultiText(en = en, ar = ar, fr = fr, de = de, es = es, zh = zh)

    val verbs: List<ConjugationVerb> = listOf(
        ConjugationVerb("cv_01", "書く", "かく", "書[か]く", VerbGroup.GODAN, JlptLevel.N5,
            mt("to write", "يكتب", "écrire", "schreiben", "escribir", "写")),
        ConjugationVerb("cv_02", "読む", "よむ", "読[よ]む", VerbGroup.GODAN, JlptLevel.N5,
            mt("to read", "يقرأ", "lire", "lesen", "leer", "读")),
        ConjugationVerb("cv_03", "飲む", "のむ", "飲[の]む", VerbGroup.GODAN, JlptLevel.N5,
            mt("to drink", "يشرب", "boire", "trinken", "beber", "喝")),
        ConjugationVerb("cv_04", "泳ぐ", "およぐ", "泳[およ]ぐ", VerbGroup.GODAN, JlptLevel.N5,
            mt("to swim", "يسبح", "nager", "schwimmen", "nadar", "游泳")),
        ConjugationVerb("cv_05", "話す", "はなす", "話[はな]す", VerbGroup.GODAN, JlptLevel.N5,
            mt("to speak", "يتحدث", "parler", "sprechen", "hablar", "说；讲")),
        ConjugationVerb("cv_06", "待つ", "まつ", "待[ま]つ", VerbGroup.GODAN, JlptLevel.N5,
            mt("to wait", "ينتظر", "attendre", "warten", "esperar", "等待")),
        ConjugationVerb("cv_07", "買う", "かう", "買[か]う", VerbGroup.GODAN, JlptLevel.N5,
            mt("to buy", "يشتري", "acheter", "kaufen", "comprar", "买")),
        ConjugationVerb("cv_08", "行く", "いく", "行[い]く", VerbGroup.GODAN, JlptLevel.N5,
            mt("to go", "يذهب", "aller", "gehen", "ir", "去")),
        ConjugationVerb("cv_09", "帰る", "かえる", "帰[かえ]る", VerbGroup.GODAN, JlptLevel.N5,
            mt("to return home", "يعود للبيت", "rentrer", "heimkehren", "regresar", "回家")),
        ConjugationVerb("cv_10", "遊ぶ", "あそぶ", "遊[あそ]ぶ", VerbGroup.GODAN, JlptLevel.N5,
            mt("to play; hang out", "يلعب؛ يتنزه", "jouer", "spielen", "jugar", "玩耍")),
        ConjugationVerb("cv_11", "死ぬ", "しぬ", "死[し]ぬ", VerbGroup.GODAN, JlptLevel.N5,
            mt("to die", "يموت", "mourir", "sterben", "morir", "死")),
        ConjugationVerb("cv_12", "作る", "つくる", "作[つく]る", VerbGroup.GODAN, JlptLevel.N5,
            mt("to make", "يصنع؛ يعد", "faire; fabriquer", "machen", "hacer", "制作")),
        ConjugationVerb("cv_13", "聞く", "きく", "聞[き]く", VerbGroup.GODAN, JlptLevel.N5,
            mt("to listen; ask", "يسمع؛ يسأل", "écouter; demander", "hören; fragen", "escuchar", "听；问")),
        ConjugationVerb("cv_14", "使う", "つかう", "使[つか]う", VerbGroup.GODAN, JlptLevel.N5,
            mt("to use", "يستخدم", "utiliser", "benutzen", "usar", "使用")),
        ConjugationVerb("cv_15", "走る", "はしる", "走[はし]る", VerbGroup.GODAN, JlptLevel.N4,
            mt("to run", "يركض", "courir", "rennen", "correr", "跑")),
        ConjugationVerb("cv_16", "選ぶ", "えらぶ", "選[えら]ぶ", VerbGroup.GODAN, JlptLevel.N4,
            mt("to choose", "يختار", "choisir", "wählen", "elegir", "选择")),
        ConjugationVerb("cv_17", "食べる", "たべる", "食[た]べる", VerbGroup.ICHIDAN, JlptLevel.N5,
            mt("to eat", "يأكل", "manger", "essen", "comer", "吃")),
        ConjugationVerb("cv_18", "見る", "みる", "見[み]る", VerbGroup.ICHIDAN, JlptLevel.N5,
            mt("to see; watch", "يرى؛ يشاهد", "voir; regarder", "sehen", "ver", "看")),
        ConjugationVerb("cv_19", "起きる", "おきる", "起[お]きる", VerbGroup.ICHIDAN, JlptLevel.N5,
            mt("to wake up", "يستيقظ", "se lever", "aufstehen", "despertarse", "起床")),
        ConjugationVerb("cv_20", "寝る", "ねる", "寝[ね]る", VerbGroup.ICHIDAN, JlptLevel.N5,
            mt("to sleep", "ينام", "dormir", "schlafen", "dormir", "睡觉")),
        ConjugationVerb("cv_21", "開ける", "あける", "開[あ]ける", VerbGroup.ICHIDAN, JlptLevel.N5,
            mt("to open", "يفتح", "ouvrir", "öffnen", "abrir", "打开")),
        ConjugationVerb("cv_22", "教える", "おしえる", "教[おし]える", VerbGroup.ICHIDAN, JlptLevel.N5,
            mt("to teach; tell", "يعلم؛ يخبر", "enseigner", "lehren", "enseñar", "教；告诉")),
        ConjugationVerb("cv_23", "覚える", "おぼえる", "覚[おぼ]える", VerbGroup.ICHIDAN, JlptLevel.N5,
            mt("to memorize", "يحفظ", "mémoriser", "sich merken", "memorizar", "记住")),
        ConjugationVerb("cv_24", "調べる", "しらべる", "調[しら]べる", VerbGroup.ICHIDAN, JlptLevel.N4,
            mt("to investigate; look up", "يبحث؛ يتحقق", "rechercher", "nachschlagen", "investigar", "调查；查")),
        ConjugationVerb("cv_25", "続ける", "つづける", "続[つづ]ける", VerbGroup.ICHIDAN, JlptLevel.N4,
            mt("to continue", "يستمر", "continuer", "fortsetzen", "continuar", "继续")),
        ConjugationVerb("cv_26", "する", "する", "する", VerbGroup.IRREGULAR, JlptLevel.N5,
            mt("to do", "يفعل", "faire", "tun; machen", "hacer", "做")),
        ConjugationVerb("cv_27", "来る", "くる", "来[く]る", VerbGroup.IRREGULAR, JlptLevel.N5,
            mt("to come", "يأتي", "venir", "kommen", "venir", "来")),
        ConjugationVerb("cv_28", "勉強する", "べんきょうする", "勉強[べんきょう]する", VerbGroup.IRREGULAR, JlptLevel.N5,
            mt("to study", "يدرس", "étudier", "lernen", "estudiar", "学习")),
        ConjugationVerb("cv_29", "洗う", "あらう", "洗[あら]う", VerbGroup.GODAN, JlptLevel.N5,
            mt("to wash", "يغسل", "laver", "waschen", "lavar", "洗")),
        ConjugationVerb("cv_30", "押す", "おす", "押[お]す", VerbGroup.GODAN, JlptLevel.N5,
            mt("to push; press", "يدفع؛ يضغط", "pousser", "drücken", "empujar", "推；按")),
        ConjugationVerb("cv_31", "引く", "ひく", "引[ひ]く", VerbGroup.GODAN, JlptLevel.N5,
            mt("to pull", "يسحب", "tirer", "ziehen", "tirar", "拉")),
        ConjugationVerb("cv_32", "返す", "かえす", "返[かえ]す", VerbGroup.GODAN, JlptLevel.N5,
            mt("to return (something)", "يُعيد شيئاً", "rendre", "zurückgeben", "devolver", "归还")),
        ConjugationVerb("cv_33", "払う", "はらう", "払[はら]う", VerbGroup.GODAN, JlptLevel.N5,
            mt("to pay", "يدفع", "payer", "bezahlen", "pagar", "支付")),
        ConjugationVerb("cv_34", "出す", "だす", "出[だ]す", VerbGroup.GODAN, JlptLevel.N5,
            mt("to take out; hand in", "يُخرج؛ يسلّم", "sortir; rendre", "abgeben", "sacar", "拿出；提交")),
        ConjugationVerb("cv_35", "消す", "けす", "消[け]す", VerbGroup.GODAN, JlptLevel.N5,
            mt("to turn off; erase", "يطفئ؛ يمحو", "éteindre; effacer", "ausschalten", "apagar", "关掉；擦除")),
        ConjugationVerb("cv_36", "着く", "つく", "着[つ]く", VerbGroup.GODAN, JlptLevel.N5,
            mt("to arrive", "يصل", "arriver", "ankommen", "llegar", "到达")),
        ConjugationVerb("cv_37", "脱ぐ", "ぬぐ", "脱[ぬ]ぐ", VerbGroup.GODAN, JlptLevel.N5,
            mt("to take off (clothes)", "يخلع", "enlever", "ausziehen", "quitarse", "脱")),
        ConjugationVerb("cv_38", "立つ", "たつ", "立[た]つ", VerbGroup.GODAN, JlptLevel.N5,
            mt("to stand up", "يقف", "se lever", "aufstehen", "ponerse de pie", "站")),
        ConjugationVerb("cv_39", "座る", "すわる", "座[すわ]る", VerbGroup.GODAN, JlptLevel.N5,
            mt("to sit down", "يجلس", "s'asseoir", "sich setzen", "sentarse", "坐")),
        ConjugationVerb("cv_40", "歌う", "うたう", "歌[うた]う", VerbGroup.GODAN, JlptLevel.N5,
            mt("to sing", "يغني", "chanter", "singen", "cantar", "唱")),
        ConjugationVerb("cv_41", "乗る", "のる", "乗[の]る", VerbGroup.GODAN, JlptLevel.N5,
            mt("to ride; board", "يركب", "monter", "einsteigen", "subir", "乘坐")),
        ConjugationVerb("cv_42", "借りる", "かりる", "借[か]りる", VerbGroup.ICHIDAN, JlptLevel.N5,
            mt("to borrow", "يستعير", "emprunter", "ausleihen", "pedir prestado", "借入")),
        ConjugationVerb("cv_43", "忘れる", "わすれる", "忘[わす]れる", VerbGroup.ICHIDAN, JlptLevel.N5,
            mt("to forget", "ينسى", "oublier", "vergessen", "olvidar", "忘记")),
        ConjugationVerb("cv_44", "答える", "こたえる", "答[こた]える", VerbGroup.ICHIDAN, JlptLevel.N5,
            mt("to answer", "يجيب", "répondre", "antworten", "responder", "回答")),
        ConjugationVerb("cv_45", "入れる", "いれる", "入[い]れる", VerbGroup.ICHIDAN, JlptLevel.N5,
            mt("to put in", "يدخل؛ يضع", "mettre dedans", "hineintun", "meter", "放入")),
        ConjugationVerb("cv_46", "着る", "きる", "着[き]る", VerbGroup.ICHIDAN, JlptLevel.N5,
            mt("to wear (upper body)", "يرتدي", "porter", "anziehen", "llevar puesto", "穿")),
        ConjugationVerb("cv_47", "閉める", "しめる", "閉[し]める", VerbGroup.ICHIDAN, JlptLevel.N5,
            mt("to close", "يغلق", "fermer", "schließen", "cerrar", "关闭")),
        ConjugationVerb("cv_48", "掃除する", "そうじする", "掃除[そうじ]する", VerbGroup.IRREGULAR, JlptLevel.N5,
            mt("to clean", "ينظّف", "nettoyer", "putzen", "limpiar", "打扫")),
        ConjugationVerb("cv_49", "決める", "きめる", "決[き]める", VerbGroup.ICHIDAN, JlptLevel.N4,
            mt("to decide", "يقرر", "décider", "entscheiden", "decidir", "决定")),
        ConjugationVerb("cv_50", "変える", "かえる", "変[か]える", VerbGroup.ICHIDAN, JlptLevel.N4,
            mt("to change (tr.)", "يغيّر", "changer", "ändern", "cambiar", "改变")),
        ConjugationVerb("cv_51", "変わる", "かわる", "変[か]わる", VerbGroup.GODAN, JlptLevel.N4,
            mt("to change (intr.)", "يتغيّر", "se transformer", "sich ändern", "cambiarse", "变化")),
        ConjugationVerb("cv_52", "集める", "あつめる", "集[あつ]める", VerbGroup.ICHIDAN, JlptLevel.N4,
            mt("to collect", "يجمع", "rassembler", "sammeln", "reunir", "收集")),
        ConjugationVerb("cv_53", "集まる", "あつまる", "集[あつ]まる", VerbGroup.GODAN, JlptLevel.N4,
            mt("to gather", "يتجمع", "se réunir", "sich versammeln", "juntarse", "聚集")),
        ConjugationVerb("cv_54", "見つける", "みつける", "見[み]つける", VerbGroup.ICHIDAN, JlptLevel.N4,
            mt("to find", "يجد", "trouver", "finden", "encontrar", "找到")),
        ConjugationVerb("cv_55", "見つかる", "みつかる", "見[み]つかる", VerbGroup.GODAN, JlptLevel.N4,
            mt("to be found", "يُعثر عليه", "être trouvé", "gefunden werden", "ser hallado", "被找到")),
        ConjugationVerb("cv_56", "届ける", "とどける", "届[とど]ける", VerbGroup.ICHIDAN, JlptLevel.N4,
            mt("to deliver", "يوصّل", "livrer", "liefern", "entregar", "送达")),
        ConjugationVerb("cv_57", "届く", "とどく", "届[とど]く", VerbGroup.GODAN, JlptLevel.N4,
            mt("to arrive / reach", "يصل (طرد)", "parvenir", "ankommen", "llegar", "到达")),
        ConjugationVerb("cv_58", "運ぶ", "はこぶ", "運[はこ]ぶ", VerbGroup.GODAN, JlptLevel.N4,
            mt("to carry / transport", "يحمل؛ ينقل", "transporter", "tragen", "llevar", "搬运")),
        ConjugationVerb("cv_59", "投げる", "なげる", "投[な]げる", VerbGroup.ICHIDAN, JlptLevel.N4,
            mt("to throw", "يرمي", "jeter", "werfen", "lanzar", "扔")),
        ConjugationVerb("cv_60", "笑う", "わらう", "笑[わら]う", VerbGroup.GODAN, JlptLevel.N4,
            mt("to laugh / smile", "يضحك؛ يبتسم", "rire", "lachen", "reír", "笑")),
        ConjugationVerb("cv_61", "泣く", "なく", "泣[な]く", VerbGroup.GODAN, JlptLevel.N4,
            mt("to cry", "يبكي", "pleurer", "weinen", "llorar", "哭")),
        ConjugationVerb("cv_62", "怒る", "おこる", "怒[おこ]る", VerbGroup.GODAN, JlptLevel.N4,
            mt("to get angry", "يغضب", "se fâcher", "wütend werden", "enfadarse", "生气")),
        ConjugationVerb("cv_63", "喜ぶ", "よろこぶ", "喜[よろこ]ぶ", VerbGroup.GODAN, JlptLevel.N4,
            mt("to be delighted", "يفرح", "se réjouir", "sich freuen", "alegrarse", "高兴")),
        ConjugationVerb("cv_64", "驚く", "おどろく", "驚[おどろ]く", VerbGroup.GODAN, JlptLevel.N4,
            mt("to be surprised", "يندهش", "être surpris", "staunen", "sorprenderse", "惊讶")),
        ConjugationVerb("cv_65", "信じる", "しんじる", "信[しん]じる", VerbGroup.ICHIDAN, JlptLevel.N4,
            mt("to believe / trust", "يؤمن؛ يثق", "croire", "glauben", "creer", "相信")),
        ConjugationVerb("cv_66", "守る", "まもる", "守[まも]る", VerbGroup.GODAN, JlptLevel.N4,
            mt("to protect / obey", "يحمي؛ يلتزم", "protéger", "schützen", "proteger", "守护；遵守")),
        ConjugationVerb("cv_67", "助ける", "たすける", "助[たす]ける", VerbGroup.ICHIDAN, JlptLevel.N4,
            mt("to help / save", "يساعد؛ ينقذ", "aider", "helfen", "ayudar", "帮助；救")),
        ConjugationVerb("cv_68", "治る", "なおる", "治[なお]る", VerbGroup.GODAN, JlptLevel.N4,
            mt("to heal / recover", "يشفى", "guérir", "heilen", "curarse", "痊愈")),
        ConjugationVerb("cv_69", "直す", "なおす", "直[なお]す", VerbGroup.GODAN, JlptLevel.N4,
            mt("to fix / correct", "يصلح؛ يصحح", "réparer", "reparieren", "arreglar", "修理；改正")),
        ConjugationVerb("cv_70", "落とす", "おとす", "落[お]とす", VerbGroup.GODAN, JlptLevel.N4,
            mt("to drop / lose", "يسقط؛ يفقد", "laisser tomber", "fallen lassen", "dejar caer", "掉落")),
        ConjugationVerb("cv_71", "拾う", "ひろう", "拾[ひろ]う", VerbGroup.GODAN, JlptLevel.N4,
            mt("to pick up", "يلتقط", "ramasser", "aufheben", "recoger", "捡起")),
        ConjugationVerb("cv_72", "比べる", "くらべる", "比[くら]べる", VerbGroup.ICHIDAN, JlptLevel.N4,
            mt("to compare", "يقارن", "comparer", "vergleichen", "comparar", "比较")),
        ConjugationVerb("cv_73", "増える", "ふえる", "増[ふ]える", VerbGroup.ICHIDAN, JlptLevel.N4,
            mt("to increase", "يزداد", "augmenter", "zunehmen", "aumentar", "增加")),
        ConjugationVerb("cv_74", "減る", "へる", "減[へ]る", VerbGroup.GODAN, JlptLevel.N4,
            mt("to decrease", "يقل", "diminuer", "abnehmen", "disminuir", "减少")),
        ConjugationVerb("cv_75", "慣れる", "なれる", "慣[な]れる", VerbGroup.ICHIDAN, JlptLevel.N4,
            mt("to get used to", "يعتاد على", "s'habituer", "sich gewöhnen", "acostumbrarse", "习惯")),
        ConjugationVerb("cv_76", "遅れる", "おくれる", "遅[おく]れる", VerbGroup.ICHIDAN, JlptLevel.N4,
            mt("to be late", "يتأخر", "être en retard", "zu spät kommen", "llegar tarde", "迟到")),
        ConjugationVerb("cv_77", "予約する", "よやくする", "予約[よやく]する", VerbGroup.IRREGULAR, JlptLevel.N4,
            mt("to reserve", "يحجز", "réserver", "reservieren", "reservar", "预订")),
        ConjugationVerb("cv_78", "紹介する", "しょうかいする", "紹介[しょうかい]する", VerbGroup.IRREGULAR, JlptLevel.N4,
            mt("to introduce", "يعرّف / يقدّم", "présenter", "vorstellen", "presentar", "介绍")),
        ConjugationVerb("cv_79", "準備する", "じゅんびする", "準備[じゅんび]する", VerbGroup.IRREGULAR, JlptLevel.N4,
            mt("to prepare", "يحضّر", "préparer", "vorbereiten", "preparar", "准备"))
    ).sortedBy { it.jlptLevel.rank }

    val sentenceOrderItems: List<SentenceOrderItem> = listOf(
        SentenceOrderItem(
            "so_01", JlptLevel.N5,
            listOf("私は", "毎朝", "パンを", "食べます。"),
            "私は毎朝パンを食べます。", "私[わたし]は毎朝[まいあさ]パンを食[た]べます。",
            "Watashi wa maiasa pan o tabemasu.",
            mt("I eat bread every morning.", "أتناول الخبز كل صباح.", "Je mange du pain chaque matin.", "Ich esse jeden Morgen Brot.", "Como pan cada mañana.", "我每天早上吃面包。")
        ),
        SentenceOrderItem(
            "so_02", JlptLevel.N5,
            listOf("図書館で", "静かに", "本を", "読みました。"),
            "図書館で静かに本を読みました。", "図書館[としょかん]で静[しず]かに本[ほん]を読[よ]みました。",
            "Toshokan de shizuka ni hon o yomimashita.",
            mt("I read a book quietly at the library.", "قرأت كتاباً بهدوء في المكتبة.", "J'ai lu calmement à la bibliothèque.", "Ich las leise in der Bibliothek.", "Leí tranquilamente en la biblioteca.", "我在图书馆安静地看了书。")
        ),
        SentenceOrderItem(
            "so_03", JlptLevel.N5,
            listOf("電車に", "乗って", "学校へ", "行きます。"),
            "電車に乗って学校へ行きます。", "電車[でんしゃ]に乗[の]って学校[がっこう]へ行[い]きます。",
            "Densha ni notte gakkō e ikimasu.",
            mt("I take the train and go to school.", "أركب القطار وأذهب إلى المدرسة.", "Je prends le train pour l'école.", "Ich fahre mit dem Zug zur Schule.", "Tomo el tren y voy a la escuela.", "我坐电车去学校。")
        ),
        SentenceOrderItem(
            "so_04", JlptLevel.N5,
            listOf("机の", "上に", "新しい", "辞書が", "あります。"),
            "机の上に新しい辞書があります。", "机[つくえ]の上[うえ]に新[あたら]しい辞書[じしょ]があります。",
            "Tsukue no ue ni atarashii jisho ga arimasu.",
            mt("There is a new dictionary on top of the desk.", "يوجد قاموس جديد فوق المكتب.", "Il y a un nouveau dictionnaire sur le bureau.", "Auf dem Tisch liegt ein neues Wörterbuch.", "Hay un diccionario nuevo en el escritorio.", "桌子上面有一本新词典。")
        ),
        SentenceOrderItem(
            "so_05", JlptLevel.N5,
            listOf("明日", "一緒に", "映画を", "見ませんか。"),
            "明日一緒に映画を見ませんか。", "明日[あした]一緒[いっしょ]に映画[えいが]を見[み]ませんか。",
            "Ashita issho ni eiga o mimasen ka.",
            mt("Won't you watch a movie together tomorrow?", "ألا نشاهد فيلماً معاً غداً؟", "On regarde un film ensemble demain ?", "Wollen wir morgen zusammen ins Kino?", "¿Vemos una película mañana?", "明天一起看电影吗？")
        ),
        SentenceOrderItem(
            "so_06", JlptLevel.N5,
            listOf("この", "漢字の", "読み方を", "教えて", "ください。"),
            "この漢字の読み方を教えてください。", "この漢字[かんじ]の読[よ]み方[かた]を教[おし]えてください。",
            "Kono kanji no yomikata o oshiete kudasai.",
            mt("Please tell me how to read this kanji.", "من فضلك علمني قراءة هذا الكانجي.", "Dites-moi comment lire ce kanji.", "Erklären Sie mir die Lesung dieses Kanji.", "Dime cómo se lee este kanji.", "请告诉我这个汉字的读法。")
        ),
        SentenceOrderItem(
            "so_07", JlptLevel.N4,
            listOf("駅に", "着いたら", "電話して", "くださいね。"),
            "駅に着いたら電話してくださいね。", "駅[えき]に着[つ]いたら電話[でんわ]してくださいね。",
            "Eki ni tsuitara denwa shite kudasai ne.",
            mt("Please call me once you arrive at the station.", "اتصل بي عندما تصل للمحطة.", "Appelez-moi en arrivant à la gare.", "Ruf an, sobald du am Bahnhof bist.", "Llámame al llegar a la estación.", "到车站后请给我打电话哦。")
        ),
        SentenceOrderItem(
            "so_08", JlptLevel.N4,
            listOf("金曜日", "までに", "レポートを", "出さなければ", "なりません。"),
            "金曜日までにレポートを出さなければなりません。", "金曜日[きんようび]までにレポートを出[だ]さなければなりません。",
            "Kinyōbi made ni repōto o dasanakereba narimasen.",
            mt("I have to submit the report by Friday.", "يجب تسليم التقرير بحلول الجمعة.", "Je dois rendre le rapport d'ici vendredi.", "Ich muss den Bericht bis Freitag abgeben.", "Debo entregar el informe para el viernes.", "我必须在周五前提交报告。")
        ),
        SentenceOrderItem(
            "so_09", JlptLevel.N4,
            listOf("音楽を", "聞きながら", "部屋を", "掃除しました。"),
            "音楽を聞きながら部屋を掃除しました。", "音楽[おんがく]を聞[き]きながら部屋[へや]を掃除[そうじ]しました。",
            "Ongaku o kikinagara heya o sōji shimashita.",
            mt("I cleaned my room while listening to music.", "نظفت غرفتي أثناء الاستماع للموسيقى.", "J'ai rangé en écoutant de la musique.", "Ich putzte mit Musik.", "Limpié escuchando música.", "我一边听音乐一边打扫了房间。")
        ),
        SentenceOrderItem(
            "so_10", JlptLevel.N4,
            listOf("日本へ", "来る", "前に", "日本語を", "習いました。"),
            "日本へ来る前に日本語を習いました。", "日本[にほん]へ来[く]る前[まえ]に日本語[にほんご]を習[なら]いました。",
            "Nihon e kuru mae ni Nihongo o naraimashita.",
            mt("Before coming to Japan, I learned Japanese.", "تعلمت اليابانية قبل المجيء إلى اليابان.", "Avant de venir au Japon, j'ai appris le japonais.", "Vor Japan lernte ich Japanisch.", "Antes de venir a Japón estudié japonés.", "来日本之前我学了日语。")
        ),
        SentenceOrderItem(
            "so_11", JlptLevel.N4,
            listOf("雨の", "日は", "家で", "ゆっくり", "休みたいです。"),
            "雨の日は家でゆっくり休みたいです。", "雨[あめ]の日[ひ]は家[いえ]でゆっくり休[やす]みたいです。",
            "Ame no hi wa ie de yukkuri yasumitai desu.",
            mt("On rainy days I want to rest peacefully at home.", "في الأيام الممطرة أود الراحة بالمنزل.", "Les jours de pluie, je veux me reposer chez moi.", "An Regentagen will ich daheim ausruhen.", "Los días de lluvia quiero descansar en casa.", "下雨天想在家里悠闲休息。")
        ),
        SentenceOrderItem(
            "so_12", JlptLevel.N4,
            listOf("傘を", "持って", "きて", "本当に", "よかったです。"),
            "傘を持ってきて本当によかったです。", "傘[かさ]を持[も]ってきて本当[ほんとう]によかったです。",
            "Kasa o motte kite hontō ni yokatta desu.",
            mt("I'm really glad I brought an umbrella.", "من الجيد حقاً أنني أحضرت المظلة.", "Heureusement que j'ai pris le parapluie.", "Gut, dass ich den Schirm mitnahm.", "Qué bien que traje paraguas.", "幸好带了伞，真是太好了。")
        ),
        SentenceOrderItem(
            "so_13", JlptLevel.N3,
            listOf("忘れない", "ように", "手帳に", "メモして", "おきます。"),
            "忘れないように手帳にメモしておきます。", "忘[わす]れないように手帳[てちょう]にメモしておきます。",
            "Wasurenai yō ni techō ni memo shite okimasu.",
            mt("I'll jot it in my planner so I don't forget.", "سأدونه في دفتري كي لا أنساه.", "Je le note pour ne pas l'oublier.", "Ich notiere es, damit ich es nicht vergesse.", "Lo anoto para no olvidarlo.", "我会记在日程本上以免忘记。")
        ),
        SentenceOrderItem(
            "so_14", JlptLevel.N3,
            listOf("練習を", "すれば", "するほど", "上手に", "なります。"),
            "練習をすればするほど上手になります。", "練習[れんしゅう]をすればするほど上手[じょうず]になります。",
            "Renshū o sureba suru hodo jōzu ni narimasu.",
            mt("The more you practice, the better you get.", "كلما تدربت أكثر أصبحت أمهر.", "Plus on s'entraîne, meilleur on devient.", "Je mehr man übt, desto besser wird man.", "Cuanto más practicas, mejor lo haces.", "练习得越多，就会越熟练。")
        ),
        SentenceOrderItem(
            "so_15", JlptLevel.N3,
            listOf("時間さえ", "あれば", "どこへでも", "行きたい", "です。"),
            "時間さえあればどこへでも行きたいです。", "時間[じかん]さえあればどこへでも行[い]きたいです。",
            "Jikan sae areba doko e demo ikitai desu.",
            mt("As long as I have time, I want to go anywhere.", "طالما لدي وقت أريد الذهاب لأي مكان.", "Pourvu que j'aie le temps, j'irai partout.", "Solange ich Zeit habe, gehe ich überallhin.", "Con tiempo, iría a cualquier lugar.", "只要有时间，哪儿都想去。")
        ),
        SentenceOrderItem(
            "so_16", JlptLevel.N2,
            listOf("天気予報", "に反して", "朝から", "快晴に", "なりました。"),
            "天気予報に反して朝から快晴になりました。", "天気予報[てんきよほう]に反[はん]して朝[あさ]から快晴[かいせい]になりました。",
            "Tenki yohō ni han shite asa kara kaisei ni narimashita.",
            mt("Contrary to the forecast, it cleared up from morning.", "على عكس التوقعات، صفا الجو منذ الصباح.", "Contrairement à la météo, il a fait beau.", "Entgegen der Prognose war es klar.", "Al contrario del pronóstico, despejó.", "与天气预报相反，从早上起转为了晴天。")
        ),
        SentenceOrderItem(
            "so_17", JlptLevel.N2,
            listOf("調査結果を", "踏まえて", "新たな", "計画を", "立てます。"),
            "調査結果を踏まえて新たな計画を立てます。", "調査結果[ちょうさけっか]を踏[ふ]まえて新[あら]たな計画[けいかく]を立[た]てます。",
            "Chōsa kekka o fumaete arata na keikaku o tatemasu.",
            mt("Building on the survey results, we'll draw up a new plan.", "بناءً على نتائج الاستطلاع سنضع خطة جديدة.", "Sur la base de l'enquête, nous planifions.", "Auf Basis der Ergebnisse planen wir neu.", "Con los resultados, haremos otro plan.", "基于调查结果制定新的计划。")
        ),
        SentenceOrderItem(
            "so_18", JlptLevel.N3,
            listOf("薬を", "飲んだのに", "熱が", "まだ", "下がりません。"),
            "薬を飲んだのに熱がまだ下がりません。", "薬[くすり]を飲[の]んだのに熱[ねつ]がまだ下[さ]がりません。",
            "Kusuri o nonda noni netsu ga mada sagarimasen.",
            mt("Even though I took medicine, my fever hasn't dropped yet.", "رغم تناول الدواء لم تنخفض الحرارة بعد.", "Malgré le médicament, la fièvre reste.", "Trotz Medizin sinkt das Fieber nicht.", "Pese a la medicina, no baja la fiebre.", "明明吃了药，烧还没有退。")
        ),
        SentenceOrderItem(
            "so_19", JlptLevel.N5,
            listOf("すみません、", "トイレは", "どこに", "ありますか。"),
            "すみません、トイレはどこにありますか。", "すみません、トイレはどこにありますか。",
            "Sumimasen, toire wa doko ni arimasu ka.",
            mt("Excuse me, where is the restroom?", "عفواً، أين يوجد الحمام؟", "Excusez-moi, où sont les toilettes ?", "Entschuldigung, wo ist die Toilette?", "Perdón, ¿dónde está el baño?", "不好意思，洗手间在哪里？")
        ),
        SentenceOrderItem(
            "so_20", JlptLevel.N5,
            listOf("私は", "毎朝", "七時ごろ", "起きます。"),
            "私は毎朝七時ごろ起きます。", "私[わたし]は毎朝[まいあさ]七時[しちじ]ごろ起[お]きます。",
            "Watashi wa maiasa shichiji goro okimasu.",
            mt("I wake up around seven every morning.", "أستيقظ حوالي السابعة كل صباح.", "Je me lève vers 7h chaque matin.", "Ich stehe gegen 7 Uhr auf.", "Me levanto hacia las 7.", "我每天早上七点左右起床。")
        ),
        SentenceOrderItem(
            "so_21", JlptLevel.N5,
            listOf("机の", "下に", "白い", "猫が", "います。"),
            "机の下に白い猫がいます。", "机[つくえ]の下[した]に白[しろ]い猫[ねこ]がいます。",
            "Tsukue no shita ni shiroi neko ga imasu.",
            mt("There is a white cat under the desk.", "توجد قطة بيضاء تحت المكتب.", "Il y a un chat blanc sous le bureau.", "Unter dem Tisch sitzt eine weiße Katze.", "Hay un gato blanco bajo el escritorio.", "桌子下面有一只白猫。")
        ),
        SentenceOrderItem(
            "so_22", JlptLevel.N5,
            listOf("郵便局は", "銀行の", "隣に", "あります。"),
            "郵便局は銀行の隣にあります。", "郵便局[ゆうびんきょく]は銀行[ぎんこう]の隣[となり]にあります。",
            "Yūbinkyoku wa ginkō no tonari ni arimasu.",
            mt("The post office is next to the bank.", "مكتب البريد بجانب المصرف.", "La poste est à côté de la banque.", "Die Post ist neben der Bank.", "Correos está junto al banco.", "邮局在银行旁边。")
        ),
        SentenceOrderItem(
            "so_23", JlptLevel.N5,
            listOf("お水を", "二つ", "お願い", "します。"),
            "お水を二つお願いします。", "お水[みず]を二[ふた]つお願[ねが]いします。",
            "Omizu o futatsu onegai shimasu.",
            mt("Two glasses of water, please.", "كوبين من الماء من فضلك.", "Deux verres d'eau svp.", "Zwei Wasser bitte.", "Dos vasos de agua por favor.", "请给我两杯水。")
        ),
        SentenceOrderItem(
            "so_24", JlptLevel.N5,
            listOf("コーヒーと", "紅茶と", "どちらが", "好きですか。"),
            "コーヒーと紅茶とどちらが好きですか。", "コーヒーと紅茶[こうちゃ]とどちらが好[す]きですか。",
            "Kōhī to kōcha to dochira ga suki desu ka.",
            mt("Do you prefer coffee or black tea?", "هل تفضل القهوة أم الشاي الأسود؟", "Préférez-vous café ou thé ?", "Kaffee oder Tee?", "¿Prefieres café o té?", "你喜欢咖啡还是红茶？")
        ),
        SentenceOrderItem(
            "so_25", JlptLevel.N5,
            listOf("昨日は", "どこにも", "行きません", "でした。"),
            "昨日はどこにも行きませんでした。", "昨日[きのう]はどこにも行[い]きませんでした。",
            "Kinō wa doko ni mo ikimasen deshita.",
            mt("I didn't go anywhere yesterday.", "لم أذهب إلى أي مكان أمس.", "Hier je ne suis allé nulle part.", "Gestern ging ich nirgendwohin.", "Ayer no fui a ningún sitio.", "昨天我哪儿也没去。")
        ),
        SentenceOrderItem(
            "so_26", JlptLevel.N5,
            listOf("毎日", "漢字を", "五つずつ", "勉強します。"),
            "毎日漢字を五つずつ勉強します。", "毎日[まいにち]漢字[かんじ]を五[いつ]つずつ勉強[べんきょう]します。",
            "Mainichi kanji o itsutsu zutsu benkyō shimasu.",
            mt("I study five kanji each day.", "أدرس خمسة أحرف كانجي كل يوم.", "J'étudie cinq kanji par jour.", "Ich lerne jeden Tag fünf Kanji.", "Estudio cinco kanji al día.", "我每天学五个汉字。")
        ),
        SentenceOrderItem(
            "so_27", JlptLevel.N5,
            listOf("今日は", "一日中", "雨が", "降っています。"),
            "今日は一日中雨が降っています。", "今日[きょう]は一日中[いちにちじゅう]雨[あめ]が降[ふ]っています。",
            "Kyō wa ichinichijū ame ga futte imasu.",
            mt("It is raining all day today.", "تمطر طوال اليوم.", "Il pleut toute la journée.", "Es regnet den ganzen Tag.", "Llueve todo el día.", "今天下了一整天的雨。")
        ),
        SentenceOrderItem(
            "so_28", JlptLevel.N5,
            listOf("この", "りんごは", "三百円", "です。"),
            "このりんごは三百円です。", "このりんごは三百円[さんびゃくえん]です。",
            "Kono ringo wa sanbyaku en desu.",
            mt("This apple is 300 yen.", "هذه التفاحة بـ 300 ين.", "Cette pomme coûte 300 yens.", "Dieser Apfel kostet 300 Yen.", "Esta manzana cuesta 300 yenes.", "这个苹果三百日元。")
        ),
        SentenceOrderItem(
            "so_29", JlptLevel.N5,
            listOf("日曜日に", "家族と", "一緒に", "買い物します。"),
            "日曜日に家族と一緒に買い物します。", "日曜日[にちようび]に家族[かぞく]と一緒[いっしょ]に買[か]い物[もの]します。",
            "Nichiyōbi ni kazoku to issho ni kaimono shimasu.",
            mt("On Sunday I shop together with my family.", "أتسوق مع عائلتي يوم الأحد.", "Dimanche je fais les courses en famille.", "Sonntags kaufe ich mit der Familie ein.", "El domingo compro con mi familia.", "周日我和家人一起购物。")
        ),
        SentenceOrderItem(
            "so_30", JlptLevel.N5,
            listOf("テレビは", "あまり", "見ません。"),
            "テレビはあまり見ません。", "テレビはあまり見[み]ません。",
            "Terebi wa amari mimasen.",
            mt("I don't watch TV very often.", "لا أشاهد التلفاز كثيراً.", "Je ne regarde guère la télé.", "Ich sehe kaum fern.", "No veo mucho la tele.", "我不太看电视。")
        ),
        SentenceOrderItem(
            "so_31", JlptLevel.N4,
            listOf("夏休みに", "北海道へ", "行く", "つもりです。"),
            "夏休みに北海道へ行くつもりです。", "夏休[なつやす]みに北海道[ほっかいどう]へ行[い]くつもりです。",
            "Natsuyasumi ni Hokkaidō e iku tsumori desu.",
            mt("I plan to go to Hokkaido during summer vacation.", "أخطط للذهاب إلى هوكايدو في عطلة الصيف.", "Je compte aller à Hokkaido cet été.", "Ich plane im Sommer nach Hokkaido zu fahren.", "Planeo ir a Hokkaido en vacaciones.", "我打算暑假去北海道。")
        ),
        SentenceOrderItem(
            "so_32", JlptLevel.N4,
            listOf("今、", "ちょうど", "家を出る", "ところです。"),
            "今、ちょうど家を出るところです。", "今[いま]、ちょうど家[いえ]を出[で]るところです。",
            "Ima, chōdo ie o deru tokoro desu.",
            mt("I am just about to leave the house right now.", "أنا بالضبط على وشك مغادرة المنزل الآن.", "Je sors justement de chez moi.", "Ich verlasse gerade das Haus.", "Justo voy a salir de casa.", "我现在正要出门。")
        ),
        SentenceOrderItem(
            "so_33", JlptLevel.N4,
            listOf("先週", "新しい", "パソコンを", "買ったばかり", "です。"),
            "先週新しいパソコンを買ったばかりです。", "先週[せんしゅう]新[あたら]しいパソコンを買[か]ったばかりです。",
            "Senshū atarashii pasokon o katta bakari desu.",
            mt("I just bought a new computer last week.", "اشتريت للتو حاسوباً جديداً الأسبوع الماضي.", "Je viens d'acheter un PC la semaine passée.", "Ich habe letzte Woche erst einen PC gekauft.", "Acabo de comprar un ordenador.", "我上周才刚买了新电脑。")
        ),
        SentenceOrderItem(
            "so_34", JlptLevel.N4,
            listOf("この", "漢字の", "読み方を", "教えて", "いただけませんか。"),
            "この漢字の読み方を教えていただけませんか。", "この漢字[かんじ]の読[よ]み方[かた]を教[おし]えていただけませんか。",
            "Kono kanji no yomikata o oshiete itadakemasen ka.",
            mt("Could you please teach me how to read this kanji?", "هل تتكرم بتعليمي قراءة هذا الكانجي؟", "Pourriez-vous m'apprendre à lire ce kanji ?", "Könnten Sie mir dieses Kanji vorlesen?", "¿Podría enseñarme cómo leer este kanji?", "请问能教我这个汉字怎么读吗？")
        ),
        SentenceOrderItem(
            "so_35", JlptLevel.N4,
            listOf("医者に", "毎日", "歩くように", "言われ", "ました。"),
            "医者に毎日歩くように言われました。", "医者[いしゃ]に毎日[まいにち]歩[ある]くように言[い]われました。",
            "Isha ni mainichi aruku yō ni iwaremashita.",
            mt("The doctor told me to walk every day.", "نصحني الطبيب بالمشي يومياً.", "Le médecin m'a dit de marcher chaque jour.", "Der Arzt riet mir, täglich zu gehen.", "El médico me dijo que camine cada día.", "医生吩咐我每天走路。")
        ),
        SentenceOrderItem(
            "so_36", JlptLevel.N4,
            listOf("社長は", "もう", "お帰りに", "なりました。"),
            "社長はもうお帰りになりました。", "社長[しゃちょう]はもうお帰[かえ]りになりました。",
            "Shachō wa mō okaeri ni narimashita.",
            mt("The company president has already gone home.", "لقد عاد رئيس الشركة إلى منزله بالفعل.", "Le président est déjà rentré.", "Der Chef ist schon heimgegangen.", "El presidente ya se fue a casa.", "社长已经回去了。")
        ),
        SentenceOrderItem(
            "so_37", JlptLevel.N4,
            listOf("お荷物を", "駅まで", "お持ち", "しましょうか。"),
            "お荷物を駅までお持ちしましょうか。", "お荷物[にもつ]を駅[えき]までお持[も]ちしましょうか。",
            "Onimotsu o eki made omochi shimashō ka.",
            mt("Shall I carry your luggage to the station?", "هل أحمل أمتعتك إلى المحطة؟", "Puis-je porter vos bagages à la gare ?", "Soll ich Ihr Gepäck zum Bahnhof tragen?", "¿Le llevo el equipaje a la estación?", "我帮您把行李拿到车站吧？")
        ),
        SentenceOrderItem(
            "so_38", JlptLevel.N4,
            listOf("朝ご飯を", "食べずに", "学校へ", "行き", "ました。"),
            "朝ご飯を食べずに学校へ行きました。", "朝[あさ]ご飯[はん]を食[た]べずに学校[がっこう]へ行[い]きました。",
            "Asagohan o tabezu ni gakkō e ikimashita.",
            mt("I went to school without eating breakfast.", "ذهبت إلى المدرسة دون تناول الفطور.", "Je suis allé à l'école sans déjeuner.", "Ich ging ohne Frühstück zur Schule.", "Fui a la escuela sin desayunar.", "我没吃早饭就去上学了。")
        ),
        SentenceOrderItem(
            "so_39", JlptLevel.N4,
            listOf("急いだ", "おかげで", "電車に", "間に合い", "ました。"),
            "急いだおかげで電車に間に合いました。", "急[いそ]いだおかげで電車[でんしゃ]に間[ま]に合[あ]いました。",
            "Isoida okage de densha ni maniaimashita.",
            mt("Thanks to hurrying, I made it in time for the train.", "بفضل الاستعجال لحقت بالقطار.", "En me dépêchant, j'ai eu le train.", "Weil ich eilte, bekam ich den Zug.", "Por darme prisa, alcancé el tren.", "幸亏赶快了，赶上了电车。")
        ),
        SentenceOrderItem(
            "so_40", JlptLevel.N4,
            listOf("弟は", "新しい", "自転車を", "ほしがって", "います。"),
            "弟は新しい自転車をほしがっています。", "弟[おとうと]は新[あたら]しい自転車[じてんしゃ]をほしがっています。",
            "Otōto wa atarashii jitensha o hoshigatte imasu.",
            mt("My younger brother wants a new bicycle.", "أخي الأصغر يرغب بشدة في دراجة جديدة.", "Mon frère veut un nouveau vélo.", "Mein Bruder wünscht sich ein Fahrrad.", "Mi hermano quiere una bici nueva.", "弟弟很想要一辆新自行车。")
        ),
        SentenceOrderItem(
            "so_41", JlptLevel.N4,
            listOf("バスは", "十五分", "おきに", "出発", "します。"),
            "バスは十五分おきに出発します。", "バスは十五分[じゅうごふん]おきに出発[しゅっぱつ]します。",
            "Basu wa jūgofun oki ni shuppatsu shimasu.",
            mt("The bus departs every fifteen minutes.", "ينطلق الباص كل ١٥ دقيقة.", "Le bus part toutes les 15 minutes.", "Der Bus fährt alle 15 Minuten.", "El bus sale cada 15 minutos.", "巴士每十五分钟发车一次。")
        ),
        SentenceOrderItem(
            "so_42", JlptLevel.N4,
            listOf("私が", "寝ている", "間に", "電話が", "ありました。"),
            "私が寝ている間に電話がありました。", "私[わたし]が寝[ね]ている間[あいだ]に電話[でんわ]がありました。",
            "Watashi ga nete iru aida ni denwa ga arimashita.",
            mt("While I was sleeping, there was a phone call.", "بينما كنت نائماً وردني اتصال.", "Pendant mon sommeil, on a appelé.", "Während ich schlief, gab es einen Anruf.", "Mientras dormía, llamaron.", "我睡觉期间来了一通电话。")
        ),
        SentenceOrderItem(
            "so_43", JlptLevel.N4,
            listOf("日本語が", "上手になる", "ために", "毎日", "話します。"),
            "日本語が上手になるために毎日話します。", "日本語[にほんご]が上手[じょうず]になるために毎日[まいにち]話[はな]します。",
            "Nihongo ga jōzu ni naru tame ni mainichi hanashimasu.",
            mt("I speak every day in order to become good at Japanese.", "أتحدث كل يوم لأتقن اليابانية.", "Je parle chaque jour pour progresser.", "Ich spreche täglich, um besser zu werden.", "Hablo cada día para mejorar.", "为了学好日语，我每天都开口说。")
        ),
        SentenceOrderItem(
            "so_44", JlptLevel.N4,
            listOf("漢字の", "練習を", "すれば", "読むことが", "できます。"),
            "漢字の練習をすれば読むことができます。", "漢字[かんじ]の練習[れんしゅう]をすれば読[よ]むことができます。",
            "Kanji no renshū o sureba yomu koto ga dekimasu.",
            mt("If you practice kanji, you will be able to read them.", "إذا تدربت على الكانجي ستتمكن من قراءته.", "En pratiquant les kanji, vous saurez les lire.", "Wer Kanji übt, kann sie lesen.", "Si practicas kanji, podrás leerlos.", "只要练习汉字，就能够读懂。")
        ),
        SentenceOrderItem(
            "so_45", JlptLevel.N4,
            listOf("駅の前に", "みどり", "という", "店が", "あります。"),
            "駅の前にみどりという店があります。", "駅[えき]の前[まえ]にみどりという店[みせ]があります。",
            "Eki no mae ni Midori to iu mise ga arimasu.",
            mt("In front of the station there is a shop called Midori.", "أمام المحطة يوجد متجر يُدعى ميدوري.", "Devant la gare, il y a la boutique Midori.", "Vor dem Bahnhof ist der Laden Midori.", "Frente a la estación hay una tienda llamada Midori.", "车站前面有一家叫“绿”的店。")
        ),
        SentenceOrderItem(
            "so_46", JlptLevel.N4,
            listOf("もう", "遅いので、", "早く", "寝て", "ください。"),
            "もう遅いので、早く寝てください。", "もう遅[おそ]いので、早[はや]く寝[ね]てください。",
            "Mō osoi node, hayaku nete kudasai.",
            mt("Since it's already late, please go to bed early.", "بما أن الوقت تأخر، من فضلك نم مبكراً.", "Il est tard, couchez-vous tôt svp.", "Es ist spät, bitte früh schlafen gehen.", "Ya es tarde, duerma temprano.", "已经很晚了，请早点睡吧。")
        )
    ).sortedBy { it.jlptLevel.rank }

    private val aRow = mapOf(
        'う' to 'わ', 'く' to 'か', 'ぐ' to 'が', 'す' to 'さ',
        'つ' to 'た', 'ぬ' to 'な', 'ぶ' to 'ば', 'む' to 'ま', 'る' to 'ら'
    )
    private val iRow = mapOf(
        'う' to 'い', 'く' to 'き', 'ぐ' to 'ぎ', 'す' to 'し',
        'つ' to 'ち', 'ぬ' to 'に', 'ぶ' to 'び', 'む' to 'み', 'る' to 'り'
    )
    private val eRow = mapOf(
        'う' to 'え', 'く' to 'け', 'ぐ' to 'げ', 'す' to 'せ',
        'つ' to 'て', 'ぬ' to 'ね', 'ぶ' to 'べ', 'む' to 'め', 'る' to 'れ'
    )
    private val oRow = mapOf(
        'う' to 'お', 'く' to 'こ', 'ぐ' to 'ご', 'す' to 'そ',
        'つ' to 'と', 'ぬ' to 'の', 'ぶ' to 'ぼ', 'む' to 'も', 'る' to 'ろ'
    )

    fun conjugate(verb: ConjugationVerb, form: ConjugationForm): ConjugatedResult {
        val value = conjugateString(verb.dictionary, verb.group, isIku = verb.reading == "いく", isKuruKanji = verb.dictionary.endsWith("来る"), form = form)
        val reading = conjugateString(verb.reading, verb.group, isIku = verb.reading == "いく", isKuruKanji = false, form = form)
        return ConjugatedResult(
            form = form,
            value = value,
            reading = reading,
            romaji = HepburnRomanizer.romanizeKana(reading)
        )
    }

    fun conjugateAll(verb: ConjugationVerb): List<ConjugatedResult> =
        ConjugationForm.entries.map { conjugate(verb, it) }

    private fun conjugateString(
        raw: String,
        group: VerbGroup,
        isIku: Boolean,
        isKuruKanji: Boolean,
        form: ConjugationForm
    ): String {
        if (form == ConjugationForm.DICTIONARY) return raw

        when (group) {
            VerbGroup.IRREGULAR -> {
                if (raw.endsWith("する")) {
                    val prefix = raw.removeSuffix("する")
                    val suffix = when (form) {
                        ConjugationForm.MASU -> "します"
                        ConjugationForm.NEGATIVE -> "しない"
                        ConjugationForm.TE -> "して"
                        ConjugationForm.TA -> "した"
                        ConjugationForm.POTENTIAL -> "できる"
                        ConjugationForm.PASSIVE -> "される"
                        ConjugationForm.CAUSATIVE -> "させる"
                        ConjugationForm.CAUSATIVE_PASSIVE -> "させられる"
                        ConjugationForm.VOLITIONAL -> "しよう"
                        ConjugationForm.IMPERATIVE -> "しろ"
                        ConjugationForm.CONDITIONAL_BA -> "すれば"
                        else -> "する"
                    }
                    return prefix + suffix
                }
                if (raw.endsWith("くる") || isKuruKanji) {
                    val prefix = if (isKuruKanji) raw.removeSuffix("来る") else raw.removeSuffix("くる")
                    val kStem = if (isKuruKanji) "来" else null
                    val suffix = when (form) {
                        ConjugationForm.MASU -> (kStem ?: "き") + "ます"
                        ConjugationForm.NEGATIVE -> (kStem ?: "こ") + "ない"
                        ConjugationForm.TE -> (kStem ?: "き") + "て"
                        ConjugationForm.TA -> (kStem ?: "き") + "た"
                        ConjugationForm.POTENTIAL -> (kStem ?: "こ") + "られる"
                        ConjugationForm.PASSIVE -> (kStem ?: "こ") + "られる"
                        ConjugationForm.CAUSATIVE -> (kStem ?: "こ") + "させる"
                        ConjugationForm.CAUSATIVE_PASSIVE -> (kStem ?: "こ") + "させられる"
                        ConjugationForm.VOLITIONAL -> (kStem ?: "こ") + "よう"
                        ConjugationForm.IMPERATIVE -> (kStem ?: "こ") + "い"
                        ConjugationForm.CONDITIONAL_BA -> (kStem ?: "く") + "れば"
                        else -> if (isKuruKanji) "来る" else "くる"
                    }
                    return prefix + suffix
                }
                return raw
            }

            VerbGroup.ICHIDAN -> {
                val stem = raw.removeSuffix("る")
                val suffix = when (form) {
                    ConjugationForm.MASU -> "ます"
                    ConjugationForm.NEGATIVE -> "ない"
                    ConjugationForm.TE -> "て"
                    ConjugationForm.TA -> "た"
                    ConjugationForm.POTENTIAL -> "られる"
                    ConjugationForm.PASSIVE -> "られる"
                    ConjugationForm.CAUSATIVE -> "させる"
                    ConjugationForm.CAUSATIVE_PASSIVE -> "させられる"
                    ConjugationForm.VOLITIONAL -> "よう"
                    ConjugationForm.IMPERATIVE -> "ろ"
                    ConjugationForm.CONDITIONAL_BA -> "れば"
                    else -> "る"
                }
                return stem + suffix
            }

            VerbGroup.GODAN -> {
                if (raw.isEmpty()) return raw
                val stem = raw.dropLast(1)
                val end = raw.last()
                val a = aRow[end] ?: end
                val i = iRow[end] ?: end
                val e = eRow[end] ?: end
                val o = oRow[end] ?: end
                return when (form) {
                    ConjugationForm.DICTIONARY -> raw
                    ConjugationForm.MASU -> "$stem${i}ます"
                    ConjugationForm.NEGATIVE -> if (raw == "ある") "ない" else "$stem${a}ない"
                    ConjugationForm.TE -> when {
                        isIku -> "${stem}って"
                        end == 'う' || end == 'つ' || end == 'る' -> "${stem}って"
                        end == 'む' || end == 'ぶ' || end == 'ぬ' -> "${stem}んで"
                        end == 'く' -> "${stem}いて"
                        end == 'ぐ' -> "${stem}いで"
                        end == 'す' -> "${stem}して"
                        else -> "${stem}て"
                    }
                    ConjugationForm.TA -> when {
                        isIku -> "${stem}った"
                        end == 'う' || end == 'つ' || end == 'る' -> "${stem}った"
                        end == 'む' || end == 'ぶ' || end == 'ぬ' -> "${stem}んだ"
                        end == 'く' -> "${stem}いた"
                        end == 'ぐ' -> "${stem}いだ"
                        end == 'す' -> "${stem}した"
                        else -> "${stem}た"
                    }
                    ConjugationForm.POTENTIAL -> "$stem${e}る"
                    ConjugationForm.PASSIVE -> "$stem${a}れる"
                    ConjugationForm.CAUSATIVE -> "$stem${a}せる"
                    ConjugationForm.CAUSATIVE_PASSIVE -> if (end == 'す') "$stem${a}せられる" else "$stem${a}される"
                    ConjugationForm.VOLITIONAL -> "$stem${o}う"
                    ConjugationForm.IMPERATIVE -> "$stem$e"
                    ConjugationForm.CONDITIONAL_BA -> "$stem${e}ば"
                }
            }
        }
    }

    fun generateDistractors(verb: ConjugationVerb, targetForm: ConjugationForm, rng: Random): List<String> {
        val correct = conjugate(verb, targetForm).value
        val others = ConjugationForm.entries
            .filter { it != targetForm && it != ConjugationForm.DICTIONARY }
            .map { conjugate(verb, it).value }
            .filter { it != correct }
            .distinct()
            .shuffled(rng)
            .take(3)
        return others
    }
}
