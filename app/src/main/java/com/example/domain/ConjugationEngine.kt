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
            mt("to prepare", "يحضّر", "préparer", "vorbereiten", "preparar", "准备")),
        ConjugationVerb("cv_80", "信じる", "しんじる", "信[しん]じる", VerbGroup.ICHIDAN, JlptLevel.N3,
            mt("to believe / trust", "يؤمن؛ يثق", "croire", "glauben", "creer", "相信")),
        ConjugationVerb("cv_81", "感じる", "かんじる", "感[かん]じる", VerbGroup.ICHIDAN, JlptLevel.N3,
            mt("to feel / sense", "يشعر", "ressentir", "fühlen", "sentir", "感觉")),
        ConjugationVerb("cv_82", "諦める", "あきらめる", "諦[あきら]める", VerbGroup.ICHIDAN, JlptLevel.N3,
            mt("to give up", "يستسلم", "abandonner", "aufgeben", "rendirse", "放弃")),
        ConjugationVerb("cv_83", "確かめる", "たしかめる", "確[たし]かめる", VerbGroup.ICHIDAN, JlptLevel.N3,
            mt("to verify / confirm", "يتحقق من", "vérifier", "prüfen", "verificar", "确认")),
        ConjugationVerb("cv_84", "認める", "みとめる", "認[みと]める", VerbGroup.ICHIDAN, JlptLevel.N3,
            mt("to admit / recognize", "يعترف بـ", "reconnaître", "anerkennen", "reconocer", "承认")),
        ConjugationVerb("cv_85", "求める", "もとめる", "求[もと]める", VerbGroup.ICHIDAN, JlptLevel.N3,
            mt("to seek / request", "يطلب؛ يسعى إلى", "demander", "fordern", "pedir", "寻求")),
        ConjugationVerb("cv_86", "避ける", "さける", "避[さ]ける", VerbGroup.ICHIDAN, JlptLevel.N3,
            mt("to avoid", "يتجنب", "éviter", "meiden", "evitar", "避免")),
        ConjugationVerb("cv_87", "越える", "こえる", "越[こ]える", VerbGroup.ICHIDAN, JlptLevel.N3,
            mt("to cross / exceed", "يتجاوز", "dépasser", "überschreiten", "superar", "跨越")),
        ConjugationVerb("cv_88", "進める", "すすめる", "進[すす]める", VerbGroup.ICHIDAN, JlptLevel.N3,
            mt("to advance / proceed", "يدفع قُدماً", "avancer", "vorantreiben", "avanzar", "推进")),
        ConjugationVerb("cv_89", "助ける", "たすける", "助[たす]ける", VerbGroup.ICHIDAN, JlptLevel.N3,
            mt("to save / help", "يساعد؛ ينقذ", "aider", "retten", "ayudar", "救助")),
        ConjugationVerb("cv_90", "支える", "ささえる", "支[ささ]える", VerbGroup.ICHIDAN, JlptLevel.N3,
            mt("to support", "يدعم؛ يساند", "soutenir", "stützen", "apoyar", "支撑")),
        ConjugationVerb("cv_91", "防ぐ", "ふせぐ", "防[ふせ]ぐ", VerbGroup.GODAN, JlptLevel.N3,
            mt("to prevent", "يمنع؛ يقي من", "empêcher", "verhindern", "prevenir", "防止")),
        ConjugationVerb("cv_92", "稼ぐ", "かせぐ", "稼[かせ]ぐ", VerbGroup.GODAN, JlptLevel.N3,
            mt("to earn", "يكسب مالاً", "gagner", "verdienen", "ganar", "挣钱")),
        ConjugationVerb("cv_93", "悩む", "なやむ", "悩[なや]む", VerbGroup.GODAN, JlptLevel.N3,
            mt("to worry / be troubled", "يحتار؛ يقلق", "se soucier", "sorgen", "preocuparse", "烦恼")),
        ConjugationVerb("cv_94", "囲む", "かこむ", "囲[かこ]む", VerbGroup.GODAN, JlptLevel.N3,
            mt("to surround", "يحيط بـ", "entourer", "umgeben", "rodear", "围绕")),
        ConjugationVerb("cv_95", "含む", "ふくむ", "含[ふく]む", VerbGroup.GODAN, JlptLevel.N3,
            mt("to include / contain", "يتضمن", "contenir", "enthalten", "incluir", "包含")),
        ConjugationVerb("cv_96", "断る", "ことわる", "断[ことわ]る", VerbGroup.GODAN, JlptLevel.N3,
            mt("to refuse / decline", "يرفض؛ يعتذر عن", "refuser", "ablehnen", "rechazar", "拒绝")),
        ConjugationVerb("cv_97", "守る", "まもる", "守[まも]る", VerbGroup.GODAN, JlptLevel.N3,
            mt("to protect / keep", "يحمي؛ يلتزم بـ", "protéger", "schützen", "proteger", "守护")),
        ConjugationVerb("cv_98", "残す", "のこす", "残[のこ]す", VerbGroup.GODAN, JlptLevel.N3,
            mt("to leave behind", "يُبقي؛ يترك", "laisser", "übrig lassen", "dejar", "留下")),
        ConjugationVerb("cv_99", "試す", "ためす", "試[ため]す", VerbGroup.GODAN, JlptLevel.N3,
            mt("to try out / test", "يجرّب؛ يختبر", "essayer", "testen", "probar", "尝试")),
        ConjugationVerb("cv_100", "伸ばす", "のばす", "伸[の]ばす", VerbGroup.GODAN, JlptLevel.N3,
            mt("to extend / develop", "يمدّ؛ يطوّر", "allonger", "erweitern", "extender", "伸展；提升")),
        ConjugationVerb("cv_101", "倒す", "たおす", "倒[たお]す", VerbGroup.GODAN, JlptLevel.N3,
            mt("to knock down / defeat", "يُسقط؛ يهزم", "renverser", "umwerfen", "derribar", "打倒")),
        ConjugationVerb("cv_102", "許す", "ゆるす", "許[ゆる]す", VerbGroup.GODAN, JlptLevel.N3,
            mt("to forgive / permit", "يسامح؛ يسمح", "pardonner", "verzeihen", "perdonar", "原谅；允许")),
        ConjugationVerb("cv_103", "疑う", "うたがう", "疑[うたが]う", VerbGroup.GODAN, JlptLevel.N3,
            mt("to doubt / suspect", "يشكّ في", "douter", "zweifeln", "dudar", "怀疑")),
        ConjugationVerb("cv_104", "奪う", "うばう", "奪[うば]う", VerbGroup.GODAN, JlptLevel.N3,
            mt("to snatch / take away", "ينتزع؛ يسلب", "arracher", "rauben", "arrebatar", "夺走")),
        ConjugationVerb("cv_105", "救う", "すくう", "救[すく]う", VerbGroup.GODAN, JlptLevel.N3,
            mt("to rescue / save", "ينقذ", "sauver", "retten", "rescatar", "拯救")),
        ConjugationVerb("cv_106", "気づく", "きづく", "気[き]づく", VerbGroup.GODAN, JlptLevel.N3,
            mt("to notice / realize", "يلاحظ؛ يدرك", "remarquer", "bemerken", "notar", "察觉")),
        ConjugationVerb("cv_107", "近づく", "ちかづく", "近[ちか]づく", VerbGroup.GODAN, JlptLevel.N3,
            mt("to approach", "يقترب من", "s'approcher", "sich nähern", "acercarse", "接近")),
        ConjugationVerb("cv_108", "描く", "えがく", "描[えが]く", VerbGroup.GODAN, JlptLevel.N3,
            mt("to draw / depict", "يرسم؛ يصوّر", "dessiner", "zeichnen", "dibujar", "描绘")),
        ConjugationVerb("cv_109", "解決する", "かいけつする", "解決[かいけつ]する", VerbGroup.IRREGULAR, JlptLevel.N3,
            mt("to solve / resolve", "يحلّ (مشكلة)", "résoudre", "lösen", "resolver", "解决")),
        ConjugationVerb("cv_110", "確認する", "かくにんする", "確認[かくにん]する", VerbGroup.IRREGULAR, JlptLevel.N3,
            mt("to confirm / check", "يتحقق؛ يؤكد", "confirmer", "bestätigen", "confirmar", "确认")),
        ConjugationVerb("cv_111", "集中する", "しゅうちゅうする", "集中[しゅうちゅう]する", VerbGroup.IRREGULAR, JlptLevel.N3,
            mt("to concentrate", "يركّز", "se concentrer", "sich konzentrieren", "concentrarse", "集中")),
        ConjugationVerb("cv_112", "参加する", "さんかする", "参加[さんか]する", VerbGroup.IRREGULAR, JlptLevel.N3,
            mt("to participate", "يشارك", "participer", "teilnehmen", "participar", "参加")),
        ConjugationVerb("cv_113", "影響する", "えいきょうする", "影響[えいきょう]する", VerbGroup.IRREGULAR, JlptLevel.N3,
            mt("to influence / affect", "يؤثر على", "influencer", "beeinflussen", "influir", "影响")),
        ConjugationVerb("cv_114", "改善する", "かいぜんする", "改善[かいぜん]する", VerbGroup.IRREGULAR, JlptLevel.N3,
            mt("to improve", "يحسّن", "améliorer", "verbessern", "mejorar", "改善")),
        ConjugationVerb("cv_115", "掲げる", "かかげる", "掲[かか]げる", VerbGroup.ICHIDAN, JlptLevel.N2,
            mt("to put up / hold high (a goal)", "يرفع / يتبنّى هدفاً", "afficher / brandir", "aufstellen / hissen", "enarbolar / plantear", "举起；提出（目标）")),
        ConjugationVerb("cv_116", "妨げる", "さまたげる", "妨[さまた]げる", VerbGroup.ICHIDAN, JlptLevel.N2,
            mt("to obstruct / hinder", "يعيق / يمنع", "entraver", "behindern", "obstaculizar", "妨碍")),
        ConjugationVerb("cv_117", "整える", "ととのえる", "整[ととの]える", VerbGroup.ICHIDAN, JlptLevel.N2,
            mt("to arrange / put in order", "يرتّب / ينظّم", "mettre en ordre", "in Ordnung bringen", "ordenar / preparar", "整理；调整")),
        ConjugationVerb("cv_118", "備える", "そなえる", "備[そな]える", VerbGroup.ICHIDAN, JlptLevel.N2,
            mt("to prepare / equip", "يستعدّ / يجهّز", "se préparer / équiper", "vorsorgen / ausstatten", "preparar / equipar", "准备；具备")),
        ConjugationVerb("cv_119", "抑える", "おさえる", "抑[おさ]える", VerbGroup.ICHIDAN, JlptLevel.N2,
            mt("to suppress / keep down", "يكبح / يضبط", "maîtriser / contenir", "unterdrücken / bremsen", "contener / frenar", "抑制；控制")),
        ConjugationVerb("cv_120", "抱える", "かかえる", "抱[かか]える", VerbGroup.ICHIDAN, JlptLevel.N2,
            mt("to carry / bear (a problem)", "يحمل / يواجه عبئاً", "porter / avoir sur les bras", "tragen / belasten", "cargar / afrontar", "抱着；面临（问题）")),
        ConjugationVerb("cv_121", "重ねる", "かさねる", "重[かさ]ねる", VerbGroup.ICHIDAN, JlptLevel.N2,
            mt("to pile up / repeat", "يراكم / يكرّر", "empiler / répéter", "häufen / wiederholen", "apilar / repetir", "重叠；反复")),
        ConjugationVerb("cv_122", "訴える", "うったえる", "訴[うった]える", VerbGroup.ICHIDAN, JlptLevel.N2,
            mt("to appeal / sue / complain", "يناشد / يقاضي / يشكو", "en appeler / poursuivre", "appellieren / klagen", "apelar / demandar", "诉说；起诉")),
        ConjugationVerb("cv_123", "恵まれる", "めぐまれる", "恵[めぐ]まれる", VerbGroup.ICHIDAN, JlptLevel.N2,
            mt("to be blessed with", "يُرزَق بـ / يحظى بـ", "être béni / favorisé", "gesegnet sein mit", "tener la suerte de", "蒙受；得天独厚")),
        ConjugationVerb("cv_124", "優れる", "すぐれる", "優[すぐ]れる", VerbGroup.ICHIDAN, JlptLevel.N2,
            mt("to excel / be superior", "يتفوق / يتميز", "exceller", "überragen", "sobresalir", "优秀；卓越")),
        ConjugationVerb("cv_125", "応じる", "おうじる", "応[おう]じる", VerbGroup.ICHIDAN, JlptLevel.N2,
            mt("to respond / comply", "يستجيب / يلبي", "répondre / accéder", "eingehen auf", "responder / acceder", "响应；配合")),
        ConjugationVerb("cv_126", "生じる", "しょうじる", "生[しょう]じる", VerbGroup.ICHIDAN, JlptLevel.N2,
            mt("to arise / occur", "ينشأ / يحدث", "survenir / naître", "entstehen", "surgir", "产生；发生")),
        ConjugationVerb("cv_127", "講じる", "こうじる", "講[こう]じる", VerbGroup.ICHIDAN, JlptLevel.N2,
            mt("to take (measures)", "يتخذ إجراءات", "prendre des mesures", "ergreifen (Maßnahmen)", "tomar (medidas)", "采取（措施）")),
        ConjugationVerb("cv_128", "促す", "うながす", "促[うなが]す", VerbGroup.GODAN, JlptLevel.N2,
            mt("to urge / encourage", "يحثّ / يشجع", "inciter / encourager", "drängen / fördern", "instar / fomentar", "促使；敦促")),
        ConjugationVerb("cv_129", "及ぼす", "およぼす", "及[およ]ぼす", VerbGroup.GODAN, JlptLevel.N2,
            mt("to exert (influence)", "يُلقي أثراً", "exercer (une influence)", "ausüben (Einfluss)", "ejercer (influencia)", "产生（影响）")),
        ConjugationVerb("cv_130", "省く", "はぶく", "省[はぶ]く", VerbGroup.GODAN, JlptLevel.N2,
            mt("to omit / save (effort)", "يختصر / يحذف / يوفّر", "omettre / économiser", "auslassen / sparen", "omitir / ahorrar", "省略；节省")),
        ConjugationVerb("cv_131", "築く", "きずく", "築[きず]く", VerbGroup.GODAN, JlptLevel.N2,
            mt("to build / establish", "يبني / يرسي", "bâtir / fonder", "aufbauen / gründen", "construir / forjar", "建立；筑起")),
        ConjugationVerb("cv_132", "導く", "みちびく", "導[みちび]く", VerbGroup.GODAN, JlptLevel.N2,
            mt("to guide / lead", "يرشد / يقود", "guider / mener", "führen / leiten", "guiar / conducir", "引导；带领")),
        ConjugationVerb("cv_133", "注ぐ", "そそぐ", "注[そそ]ぐ", VerbGroup.GODAN, JlptLevel.N2,
            mt("to pour / devote (effort)", "يسكب / يكرّس جهداً", "verser / consacrer", "gießen / widmen", "verter / dedicar", "倾注；倒")),
        ConjugationVerb("cv_134", "覆う", "おおう", "覆[おお]う", VerbGroup.GODAN, JlptLevel.N2,
            mt("to cover / conceal", "يغطي", "couvrir / recouvrir", "bedecken", "cubrir", "覆盖；遮盖")),
        ConjugationVerb("cv_135", "補う", "おぎなう", "補[おぎな]う", VerbGroup.GODAN, JlptLevel.N2,
            mt("to compensate / supplement", "يعوّض / يكمل", "compenser / compléter", "ausgleichen / ergänzen", "compensar / suplir", "弥补；补充")),
        ConjugationVerb("cv_136", "扱う", "あつかう", "扱[あつか]う", VerbGroup.GODAN, JlptLevel.N2,
            mt("to handle / treat", "يتعامل مع / يعالج", "traiter / manipuler", "behandeln / umgehen", "tratar / manejar", "处理；对待")),
        ConjugationVerb("cv_137", "保つ", "たもつ", "保[たも]つ", VerbGroup.GODAN, JlptLevel.N2,
            mt("to maintain / preserve", "يحافظ على", "maintenir / garder", "bewahren / halten", "mantener / conservar", "保持；维持")),
        ConjugationVerb("cv_138", "挑む", "いどむ", "挑[いど]む", VerbGroup.GODAN, JlptLevel.N2,
            mt("to challenge / tackle", "يتحدّى / يخوض", "défier / relever", "herausfordern", "desafiar / afrontar", "挑战")),
        ConjugationVerb("cv_139", "望む", "のぞむ", "望[のぞ]む", VerbGroup.GODAN, JlptLevel.N2,
            mt("to hope for / desire", "يرغب / يأمل", "souhaiter / espérer", "wünschen / hoffen", "desear / esperar", "希望；期望")),
        ConjugationVerb("cv_140", "図る", "はかる", "図[はか]る", VerbGroup.GODAN, JlptLevel.N2,
            mt("to aim for / attempt", "يسعى إلى / يخطط لـ", "viser / tenter", "anstreben", "procurar / buscar", "谋求；企图")),
        ConjugationVerb("cv_141", "誇る", "ほこる", "誇[ほこ]る", VerbGroup.GODAN, JlptLevel.N2,
            mt("to boast / be proud of", "يفخر بـ", "se targuer / être fier", "stolz sein auf", "enorgullecerse", "引以为傲")),
        ConjugationVerb("cv_142", "誤る", "あやまる", "誤[あやま]る", VerbGroup.GODAN, JlptLevel.N2,
            mt("to make a mistake / err", "يخطئ", "se tromper / commettre", "sich irren", "equivocarse", "弄错；失误")),
        ConjugationVerb("cv_143", "陥る", "おちいる", "陥[おちい]る", VerbGroup.GODAN, JlptLevel.N2,
            mt("to fall into (a state/trap)", "يقع في (أزمة أو فخ)", "tomber dans", "geraten in", "caer en", "陷入")),
        ConjugationVerb("cv_144", "確立する", "かくりつする", "確立[かくりつ]する", VerbGroup.IRREGULAR, JlptLevel.N2,
            mt("to establish firmly", "يرسّخ / يثبت", "établir solidement", "fest etablieren", "establecer firmemente", "确立")),
        ConjugationVerb("cv_145", "拡大する", "かくだいする", "拡大[かくだい]する", VerbGroup.IRREGULAR, JlptLevel.N2,
            mt("to expand / enlarge", "يوسّع / يكبّر", "élargir / étendre", "erweitern / ausbauen", "ampliar / expandir", "扩大")),
        ConjugationVerb("cv_146", "維持する", "いじする", "維持[いじ]する", VerbGroup.IRREGULAR, JlptLevel.N2,
            mt("to maintain / sustain", "يحافظ على / يديم", "maintenir / préserver", "aufrechterhalten", "mantener", "维持")),
        ConjugationVerb("cv_147", "普及する", "ふきゅうする", "普及[ふきゅう]する", VerbGroup.IRREGULAR, JlptLevel.N2,
            mt("to spread widely", "ينتشر / يشيع", "se répandre", "sich verbreiten", "difundirse", "普及")),
        ConjugationVerb("cv_148", "軽減する", "けいげんする", "軽減[けいげん]する", VerbGroup.IRREGULAR, JlptLevel.N2,
            mt("to reduce / alleviate", "يخفف / يقلل", "alléger / réduire", "lindern / mindern", "aliviar / reducir", "减轻")),
        ConjugationVerb("cv_149", "発揮する", "はっきする", "発揮[はっき]する", VerbGroup.IRREGULAR, JlptLevel.N2,
            mt("to demonstrate / exert (ability)", "يُظهر / يبرز (قدرة)", "déployer / démontrer", "entfalten / zeigen", "demostrar / desplegar", "发挥")),
        ConjugationVerb("cv_150", "謳う", "うたう", "謳[うた]う", VerbGroup.GODAN, JlptLevel.N1,
            mt("to extol / proclaim", "يشيد بـ / يعلن", "proclamer", "preisen", "proclamar", "颂扬")),
        ConjugationVerb("cv_151", "諭す", "さとす", "諭[さと]す", VerbGroup.GODAN, JlptLevel.N1,
            mt("to admonish gently", "يرشد بلطف", "exhorter", "ermahnen", "amonestar", "开导")),
        ConjugationVerb("cv_152", "貶す", "けなす", "貶[けな]す", VerbGroup.GODAN, JlptLevel.N1,
            mt("to disparage", "ينتقص / يذم", "dénigrer", "abwerten", "menospreciar", "贬低")),
        ConjugationVerb("cv_153", "嘲る", "あざける", "嘲[あざけ]る", VerbGroup.GODAN, JlptLevel.N1,
            mt("to scoff at / mock", "يسخر / يستهزئ", "railler", "verspotten", "burlarse", "嘲笑")),
        ConjugationVerb("cv_154", "慕う", "したう", "慕[した]う", VerbGroup.GODAN, JlptLevel.N1,
            mt("to yearn for / adore", "يشتاق / يقدّر", "vénérer", "verehren", "añorar", "仰慕")),
        ConjugationVerb("cv_155", "凌ぐ", "しのぐ", "凌[しの]ぐ", VerbGroup.GODAN, JlptLevel.N1,
            mt("to endure / surpass", "يتحمّل / يفوق", "surpasser", "überstehen", "superar", "凌驾；忍受")),
        ConjugationVerb("cv_156", "庇う", "かばう", "庇[かば]う", VerbGroup.GODAN, JlptLevel.N1,
            mt("to shield / defend", "يدافع عن", "protéger", "schützen", "amparar", "袒护")),
        ConjugationVerb("cv_157", "労う", "ねぎらう", "労[ねぎ]らう", VerbGroup.GODAN, JlptLevel.N1,
            mt("to thank for effort", "يشكر على الجهد", "remercier", "würdigen", "agradecer", "慰劳")),
        ConjugationVerb("cv_158", "憤る", "いきどおる", "憤[いきどお]る", VerbGroup.GODAN, JlptLevel.N1,
            mt("to be indignant", "يستشيط غضباً", "s'indigner", "entrüsten", "indignarse", "愤慨")),
        ConjugationVerb("cv_159", "嘆く", "なげく", "嘆[なげ]く", VerbGroup.GODAN, JlptLevel.N1,
            mt("to lament / grieve", "يرثي / يتحسّر", "déplorer", "beklagen", "lamentar", "哀叹")),
        ConjugationVerb("cv_160", "漂う", "ただよう", "漂[ただよ]う", VerbGroup.GODAN, JlptLevel.N1,
            mt("to drift / linger", "يطفو / يفوح", "flotter", "treiben", "flotar", "漂浮")),
        ConjugationVerb("cv_161", "滲む", "にじむ", "滲[にじ]む", VerbGroup.GODAN, JlptLevel.N1,
            mt("to ooze / blur", "يتسرّب / يمتزج", "baver", "durchscheinen", "correr", "渗出")),
        ConjugationVerb("cv_162", "揺らぐ", "ゆらぐ", "揺[ゆ]らぐ", VerbGroup.GODAN, JlptLevel.N1,
            mt("to waver", "يتزعزع", "vaciller", "schwanken", "flaquear", "动摇")),
        ConjugationVerb("cv_163", "蘇る", "よみがえる", "蘇[よみがえ]る", VerbGroup.GODAN, JlptLevel.N1,
            mt("to revive", "يبعث من جديد", "renaître", "aufleben", "revivir", "复苏")),
        ConjugationVerb("cv_164", "育む", "はぐくむ", "育[はぐく]む", VerbGroup.GODAN, JlptLevel.N1,
            mt("to nurture / foster", "يرعى / ينشّئ", "nourrir", "hegen", "fomentar", "孕育")),
        ConjugationVerb("cv_165", "遡る", "さかのぼる", "遡[さかのぼ]る", VerbGroup.GODAN, JlptLevel.N1,
            mt("to trace back", "يرتدّ للخلف", "remonter", "zurückgehen", "remontar", "追溯")),
        ConjugationVerb("cv_166", "阻む", "はばむ", "阻[はば]む", VerbGroup.GODAN, JlptLevel.N1,
            mt("to block / thwart", "يعرقل / يصدّ", "entraver", "hindern", "impedir", "阻碍")),
        ConjugationVerb("cv_167", "損なう", "そこなう", "損[そこ]なう", VerbGroup.GODAN, JlptLevel.N1,
            mt("to damage / impair", "يُلحق ضرراً", "nuire", "schädigen", "dañar", "损害")),
        ConjugationVerb("cv_168", "委ねる", "ゆだねる", "委[ゆだ]ねる", VerbGroup.ICHIDAN, JlptLevel.N1,
            mt("to entrust / commit", "يفوّض / يوكل", "confier", "anvertrauen", "encomendar", "委托")),
        ConjugationVerb("cv_169", "貶める", "おとしめる", "貶[おとし]める", VerbGroup.ICHIDAN, JlptLevel.N1,
            mt("to degrade / belittle", "يحطّ من قدر", "rabaisser", "herabwürdigen", "degradar", "贬损")),
        ConjugationVerb("cv_170", "咎める", "とがめる", "咎[とが]める", VerbGroup.ICHIDAN, JlptLevel.N1,
            mt("to reproach / blame", "يلوم / يؤاخذ", "blâmer", "tadeln", "reprochar", "责备")),
        ConjugationVerb("cv_171", "窘める", "たしなめる", "窘[たしな]める", VerbGroup.ICHIDAN, JlptLevel.N1,
            mt("to reprove gently", "يعاتب بلطف", "réprimander", "zurechtweisen", "reprender", "规劝")),
        ConjugationVerb("cv_172", "呆れる", "あきれる", "呆[あき]れる", VerbGroup.ICHIDAN, JlptLevel.N1,
            mt("to be dumbfounded", "يذهل استغراباً", "être sidéré", "fassungslos sein", "pasmarse", "惊呆")),
        ConjugationVerb("cv_173", "怯える", "おびえる", "怯[おび]える", VerbGroup.ICHIDAN, JlptLevel.N1,
            mt("to be frightened", "يرتعب", "s'effrayer", "fürchten", "atemorizarse", "害怕")),
        ConjugationVerb("cv_174", "朽ちる", "くちる", "朽[く]ちる", VerbGroup.ICHIDAN, JlptLevel.N1,
            mt("to rot / decay", "يبلى / يتعفّن", "pourrir", "vermodern", "pudrirse", "腐朽")),
        ConjugationVerb("cv_175", "芽生える", "めばえる", "芽生[めば]える", VerbGroup.ICHIDAN, JlptLevel.N1,
            mt("to sprout / bud", "ينبت / يتكوّن", "germer", "keimen", "brotar", "萌芽")),
        ConjugationVerb("cv_176", "虐げる", "しいたげる", "虐[しいた]げる", VerbGroup.ICHIDAN, JlptLevel.N1,
            mt("to oppress", "يضطهد / يظلم", "opprimer", "unterdrücken", "oprimir", "压迫")),
        ConjugationVerb("cv_177", "捉える", "とらえる", "捉[とら]える", VerbGroup.ICHIDAN, JlptLevel.N1,
            mt("to grasp / capture", "يمسك / يدرك", "saisir", "ergreifen", "captar", "捕捉")),
        ConjugationVerb("cv_178", "刷新する", "さっしんする", "刷新[さっしん]する", VerbGroup.IRREGULAR, JlptLevel.N1,
            mt("to overhaul / renovate", "يجدّد بالكامل", "rénover", "erneuern", "renovar", "彻底革新")),
        ConjugationVerb("cv_179", "締結する", "ていけつする", "締結[ていけつ]する", VerbGroup.IRREGULAR, JlptLevel.N1,
            mt("to conclude a treaty", "يبرم معاهدة", "conclure", "abschließen", "celebrar", "缔结")),
        ConjugationVerb("cv_180", "網羅する", "もうらする", "網羅[もうら]する", VerbGroup.IRREGULAR, JlptLevel.N1,
            mt("to cover exhaustively", "يحيط بكل جوانب", "couvrir tout", "abdecken", "abarcar", "网罗；涵盖")),
        ConjugationVerb("cv_181", "踏襲する", "とうしゅうする", "踏襲[とうしゅう]する", VerbGroup.IRREGULAR, JlptLevel.N1,
            mt("to follow precedent", "يتّبع نهجاً سابقاً", "suivre", "fortführen", "seguir", "沿袭")),
        ConjugationVerb("cv_182", "隠蔽する", "いんぺいする", "隠蔽[いんぺい]する", VerbGroup.IRREGULAR, JlptLevel.N1,
            mt("to cover up", "يتستّر / يخفي", "dissimuler", "vertuschen", "encubrir", "隐瞒")),
        ConjugationVerb("cv_183", "緩和する", "かんわする", "緩和[かんわ]する", VerbGroup.IRREGULAR, JlptLevel.N1,
            mt("to ease / mitigate", "يخفف / يلطف", "atténuer", "lindern", "mitigar", "缓解")),
        ConjugationVerb("cv_184", "醸成する", "じょうせいする", "醸成[じょうせい]する", VerbGroup.IRREGULAR, JlptLevel.N1,
            mt("to foster / cultivate", "ينمّي / يرسّخ", "cultiver", "fördern", "fomentar", "培育")),
        ConjugationVerb("cv_185", "培う", "つちかう", "培[つちか]う", VerbGroup.GODAN, JlptLevel.BEYOND_N1,
            mt("to cultivate / nurture", "يرعى / يغرس", "cultiver", "pflegen", "cultivar", "培养")),
        ConjugationVerb("cv_186", "貫く", "つらぬく", "貫[つらぬ]く", VerbGroup.GODAN, JlptLevel.BEYOND_N1,
            mt("to carry through / pierce", "يخترق / يثابر على", "persévérer", "durchhalten", "sostener", "贯彻")),
        ConjugationVerb("cv_187", "欺く", "あざむく", "欺[あざむ]く", VerbGroup.GODAN, JlptLevel.BEYOND_N1,
            mt("to deceive / outwit", "يخدع / يغش", "tromper", "täuschen", "engañar", "欺骗")),
        ConjugationVerb("cv_188", "紡ぐ", "つむぐ", "紡[つむ]ぐ", VerbGroup.GODAN, JlptLevel.BEYOND_N1,
            mt("to spin (yarn / words)", "يغزل (خيوطاً أو كلاماً)", "filer", "spinnen", "hilar", "编织；纺")),
        ConjugationVerb("cv_189", "蠢く", "うごめく", "蠢[うごめ]く", VerbGroup.GODAN, JlptLevel.BEYOND_N1,
            mt("to wriggle / lurk", "يتلوى / يتحرّك خفية", "grouiller", "wimmeln", "bullir", "蠢动")),
        ConjugationVerb("cv_190", "慈しむ", "いつくしむ", "慈[いつく]しむ", VerbGroup.GODAN, JlptLevel.BEYOND_N1,
            mt("to cherish tenderly", "يرعى بحنان", "chérir", "zärtlich hegen", "apreciar", "慈爱；珍爱")),
        ConjugationVerb("cv_191", "忌む", "いむ", "忌[い]む", VerbGroup.GODAN, JlptLevel.BEYOND_N1,
            mt("to abhor / shun as taboo", "يمقت / يتجنّب", "abhorrer", "meiden", "abominar", "忌讳")),
        ConjugationVerb("cv_192", "悟る", "さとる", "悟[さと]る", VerbGroup.GODAN, JlptLevel.BEYOND_N1,
            mt("to realize / awaken", "يدرك / يتبصّر", "réaliser", "erkennen", "comprender", "领悟")),
        ConjugationVerb("cv_193", "覆す", "くつがえす", "覆[くつがえ]す", VerbGroup.GODAN, JlptLevel.BEYOND_N1,
            mt("to overturn / refute", "يقلب / يدحض", "renverser", "widerlegen", "derrocar", "推翻")),
        ConjugationVerb("cv_194", "携わる", "たずさわる", "携[たずさ]わる", VerbGroup.GODAN, JlptLevel.BEYOND_N1,
            mt("to engage in / take part", "ينخرط في / يشارك", "s'impliquer", "mitwirken", "participar", "从事")),
        ConjugationVerb("cv_195", "軋む", "きしむ", "軋[きし]む", VerbGroup.GODAN, JlptLevel.BEYOND_N1,
            mt("to creak / grate", "يصرّ / يحتك", "grincer", "knarren", "chirriar", "吱嘎响；摩擦")),
        ConjugationVerb("cv_196", "漲る", "みなぎる", "漲[みなぎ]る", VerbGroup.GODAN, JlptLevel.BEYOND_N1,
            mt("to overflow / brim with", "يفيض / يمتلئ", "déborder", "überströmen", "rebosar", "洋溢")),
        ConjugationVerb("cv_197", "顧みる", "かえりみる", "顧[かえり]みる", VerbGroup.ICHIDAN, JlptLevel.BEYOND_N1,
            mt("to reflect on / look back", "يراجع / يلتفت إلى", "réfléchir", "zurückblicken", "reflexionar", "回顾；反省")),
        ConjugationVerb("cv_198", "湛える", "たたえる", "湛[たた]える", VerbGroup.ICHIDAN, JlptLevel.BEYOND_N1,
            mt("to brim with / wear (smile)", "يمتلئ بـ / يحمل", "être empreint de", "erfüllt sein", "albergar", "蕴含；洋溢")),
        ConjugationVerb("cv_199", "萎える", "なえる", "萎[な]える", VerbGroup.ICHIDAN, JlptLevel.BEYOND_N1,
            mt("to wither / lose vigor", "يذبل / يخور", "se flétrir", "erschlaffen", "marchitarse", "萎靡")),
        ConjugationVerb("cv_200", "癒える", "いえる", "癒[い]える", VerbGroup.ICHIDAN, JlptLevel.BEYOND_N1,
            mt("to heal / recover", "يشفى / يلتئم", "guérir", "heilen", "sanar", "痊愈")),
        ConjugationVerb("cv_201", "途絶える", "とだえる", "途絶[とだ]える", VerbGroup.ICHIDAN, JlptLevel.BEYOND_N1,
            mt("to cease / break off", "ينقطع / يتوقف", "cesser", "abreißen", "cesar", "断绝")),
        ConjugationVerb("cv_202", "見据える", "みすえる", "見据[みす]える", VerbGroup.ICHIDAN, JlptLevel.BEYOND_N1,
            mt("to stare steadily / foresee", "يحدّق بثبات / يستشرف", "scruter", "fixieren", "ojear fijo", "凝视；着眼")),
        ConjugationVerb("cv_203", "見極める", "みきわめる", "見極[みきわ]める", VerbGroup.ICHIDAN, JlptLevel.BEYOND_N1,
            mt("to discern / ascertain", "يستبين / يتبيّن بدقة", "discerner", "erkennen", "discernir", "看清；辨明")),
        ConjugationVerb("cv_204", "突き止める", "つきとめる", "突[つ]き止[と]める", VerbGroup.ICHIDAN, JlptLevel.BEYOND_N1,
            mt("to track down / pinpoint", "يتقصى / يحدد بدقة", "identifier", "ermitteln", "rastrear", "查明")),
        ConjugationVerb("cv_205", "褪せる", "あせる", "褪[あ]せる", VerbGroup.ICHIDAN, JlptLevel.BEYOND_N1,
            mt("to fade / discolor", "يبهت / يزول لونه", "pâlir", "verblassen", "decolorarse", "褪色")),
        ConjugationVerb("cv_206", "綻びる", "ほころびる", "綻[ほころ]びる", VerbGroup.ICHIDAN, JlptLevel.BEYOND_N1,
            mt("to unravel / smile warmly", "ينفتق / تنفرج أساريره", "s'effiler", "aufgehen", "descoserse", "绽开；破绽")),
        ConjugationVerb("cv_207", "廃れる", "すたれる", "廃[すた]れる", VerbGroup.ICHIDAN, JlptLevel.BEYOND_N1,
            mt("to fall into disuse", "يبلى / يندثر", "tomber en désuétude", "veralten", "caer en desuso", "衰微；废弃")),
        ConjugationVerb("cv_208", "秀でる", "ひいでる", "秀[ひい]でる", VerbGroup.ICHIDAN, JlptLevel.BEYOND_N1,
            mt("to excel / surpass", "يتفوّق / يبرع", "exceller", "herausragen", "sobresalir", "出众；卓越")),
        ConjugationVerb("cv_209", "涵養する", "かんようする", "涵養[かんよう]する", VerbGroup.IRREGULAR, JlptLevel.BEYOND_N1,
            mt("to cultivate gradually", "يغذّي بالتدريج", "cultiver", "heranbilden", "cultivar", "涵养")),
        ConjugationVerb("cv_210", "闡明する", "せんめいする", "闡明[せんめい]する", VerbGroup.IRREGULAR, JlptLevel.BEYOND_N1,
            mt("to elucidate / clarify", "يجلو / يوضح بجلاء", "élucider", "erhellen", "esclarecer", "阐明")),
        ConjugationVerb("cv_211", "敷衍する", "ふえんする", "敷衍[ふえん]する", VerbGroup.IRREGULAR, JlptLevel.BEYOND_N1,
            mt("to elaborate / expound", "يسهب في شرح", "développer", "ausführen", "ampliar", "敷衍；详述")),
        ConjugationVerb("cv_212", "凌駕する", "りょうがする", "凌駕[りょうが]する", VerbGroup.IRREGULAR, JlptLevel.BEYOND_N1,
            mt("to surpass / eclipse", "يفوق / يتجاوز بمراحل", "surpasser", "übertreffen", "superar", "凌驾；超越")),
        ConjugationVerb("cv_213", "払拭する", "ふっしょくする", "払拭[ふっしょく]する", VerbGroup.IRREGULAR, JlptLevel.BEYOND_N1,
            mt("to wipe out / dispel", "يمحو / يبدّد", "dissiper", "beseitigen", "disipar", "拂拭；消除")),
        ConjugationVerb("cv_214", "顕現する", "けんげんする", "顕現[けんげん]する", VerbGroup.IRREGULAR, JlptLevel.BEYOND_N1,
            mt("to manifest clearly", "يتجلى بوضوح", "se manifester", "sich zeigen", "manifestarse", "显现")),
        ConjugationVerb("cv_215", "帰結する", "きけつする", "帰結[きけつ]する", VerbGroup.IRREGULAR, JlptLevel.BEYOND_N1,
            mt("to culminate / result in", "يفضي إلى / ينتهي بـ", "aboutir à", "münden in", "desembocar", "归结")),
        ConjugationVerb("cv_216", "収斂する", "しゅうれんする", "収斂[しゅうれん]する", VerbGroup.IRREGULAR, JlptLevel.BEYOND_N1,
            mt("to converge / consolidate", "يتقارب / يتجمع", "converger", "konvergieren", "converger", "收敛")),
        ConjugationVerb("cv_217", "乖離する", "かいりする", "乖離[かいり]する", VerbGroup.IRREGULAR, JlptLevel.BEYOND_N1,
            mt("to diverge / deviate", "يتباعد / ينفصل", "diverger", "abweichen", "divergir", "背离；偏离")),
        ConjugationVerb("cv_218", "形骸化する", "けいがいかする", "形骸化[けいがいか]する", VerbGroup.IRREGULAR, JlptLevel.BEYOND_N1,
            mt("to become hollowed out", "يتفرّغ من مضمونه", "se vider de son sens", "aushöhlen", "vaciarse", "形式化；空洞化")),
        ConjugationVerb("cv_219", "具現化する", "ぐげんかする", "具現化[ぐげんか]する", VerbGroup.IRREGULAR, JlptLevel.BEYOND_N1,
            mt("to embody / materialize", "يجسّد واقعياً", "concrétiser", "verkörpern", "materializar", "具现化")),
        ConjugationVerb("cv_220", "斟酌する", "しんしゃくする", "斟酌[しんしゃく]する", VerbGroup.IRREGULAR, JlptLevel.BEYOND_N1,
            mt("to take into account", "يراعي الظروف", "tenir compte", "berücksichtigen", "ponderar", "斟酌；酌情"))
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
        ),
        SentenceOrderItem(
            "so_47", JlptLevel.N3,
            listOf("雨が", "降り出した", "おかげで、", "涼しく", "なりました。"),
            "雨が降り出したおかげで、涼しくなりました。", "雨[あめ]が降[ふ]り出[だ]したおかげで、涼[すず]しくなりました。",
            "Ame ga furidashita okage de, suzushiku narimashita.",
            mt("Thanks to the rain starting, it became cool.", "بفضل بدء المطر أصبح الجو منعشاً.", "Grâce à la pluie, il fait frais.", "Dank des Regens wurde es kühl.", "Gracias a la lluvia refrescó.", "多亏下雨了，天气变凉快了。")
        ),
        SentenceOrderItem(
            "so_48", JlptLevel.N3,
            listOf("毎日", "走る", "ことに", "して", "います。"),
            "毎日走ることにしています。", "毎日走[まいにちはし]ることにしています。",
            "Mainichi hashiru koto ni shite imasu.",
            mt("I make it a rule to run every day.", "أحرص على الجري كل يوم.", "Je cours tous les jours par principe.", "Ich jogge jeden Tag.", "Me propongo correr a diario.", "我坚持每天跑步。")
        ),
        SentenceOrderItem(
            "so_49", JlptLevel.N3,
            listOf("ここでは", "靴を", "脱ぐことに", "なって", "います。"),
            "ここでは靴を脱ぐことになっています。", "ここでは靴[くつ]を脱[ぬ]ぐことになっています。",
            "Koko de wa kutsu o nugu koto ni natte imasu.",
            mt("The rule here is to take off your shoes.", "القاعدة هنا هي خلع الحذاء.", "Ici, il faut retirer ses chaussures.", "Hier zieht man Schuhe aus.", "Aquí se quitan los zapatos.", "这里规定要脱鞋。")
        ),
        SentenceOrderItem(
            "so_50", JlptLevel.N3,
            listOf("窓を", "開けた", "とたん、", "冷たい風が", "入った。"),
            "窓を開けたとたん、冷たい風が入った。", "窓[まど]を開[あ]けたとたん、冷[つめ]たい風[かぜ]が入[はい]った。",
            "Mado o aketa totan, tsumetai kaze ga haitta.",
            mt("The moment I opened the window, cold wind came in.", "ما إن فتحت النافذة حتى دخل هواء بارد.", "Dès la fenêtre ouverte, un vent froid entra.", "Kaum geöffnet, wehte kalter Wind herein.", "Al abrir la ventana entró viento frío.", "刚一打开窗户，冷风就吹了进来。")
        ),
        SentenceOrderItem(
            "so_51", JlptLevel.N3,
            listOf("この店は", "安い", "わりに、", "味が", "いい。"),
            "この店は安いわりに、味がいい。", "この店[みせ]は安[やす]いわりに、味[あじ]がいい。",
            "Kono mise wa yasui wari ni, aji ga ii.",
            mt("Considering how cheap it is, this shop tastes great.", "بالنظر لرخص هذا المتجر فطعمه لذيذ.", "Bon marché mais très bon.", "Günstig und trotzdem lecker.", "Barato pero sabroso.", "这家店虽然便宜，味道却很好。")
        ),
        SentenceOrderItem(
            "so_52", JlptLevel.N3,
            listOf("初心者", "にしては、", "発音が", "とても", "綺麗です。"),
            "初心者にしては、発音がとても綺麗です。", "初心者[しょしんしゃ]にしては、発音[はつおん]がとても綺麗[きれい]です。",
            "Shoshinsha ni shite wa, hatsuon ga totemo kirei desu.",
            mt("For a beginner, your pronunciation is very clear.", "بالنسبة لمبتدئ، نطقك واضح جداً.", "Très bonne prononciation pour un débutant.", "Tolle Aussprache für einen Anfänger.", "Muy buena pronunciación para ser novato.", "作为初学者，发音非常标准。")
        ),
        SentenceOrderItem(
            "so_53", JlptLevel.N3,
            listOf("忙しくて", "野菜が", "不足", "しがちに", "なる。"),
            "忙しくて野菜が不足しがちになる。", "忙[いそが]しくて野菜[やさい]が不足[ふそく]しがちになる。",
            "Isogashikute yasai ga fusoku shigachi ni naru.",
            mt("When busy, I tend to lack vegetables.", "مع الانشغال أميل لإهمال الخضار.", "Occupé, on manque souvent de légumes.", "Bei Stress fehlt oft Gemüse.", "Ocupado suelo olvidar verduras.", "一忙起来就容易蔬菜不足。")
        ),
        SentenceOrderItem(
            "so_54", JlptLevel.N3,
            listOf("買い物の", "ついでに、", "郵便局にも", "寄って", "きた。"),
            "買い物のついでに、郵便局にも寄ってきた。", "買[か]い物[もの]のついでに、郵便局[ゆうびんきょく]にも寄[よ]ってきた。",
            "Kaimono no tsuide ni, yūbinkyoku ni mo yotte kita.",
            mt("While shopping, I also stopped by the post office.", "أثناء التسوق مررتُ بمكتب البريد أيضاً.", "En faisant les courses, je suis passé à la poste.", "Beim Einkauf ging ich auch zur Post.", "Al comprar pasé por correos.", "买东西时顺便去了趟邮局。")
        ),
        SentenceOrderItem(
            "so_55", JlptLevel.N3,
            listOf("時間が", "たつ", "につれて、", "不安が", "消えた。"),
            "時間がたつにつれて、不安が消えた。", "時間[じかん]がたつにつれて、不安[ふあん]が消[き]えた。",
            "Jikan ga tatsu ni tsurete, fuan ga kieta.",
            mt("As time passed, my anxiety disappeared.", "مع مرور الوقت تلاشى قلقي.", "Avec le temps, mon stress a disparu.", "Mit der Zeit schwand die Sorge.", "Con el tiempo se fue la duda.", "随着时间推移，不安消散了。")
        ),
        SentenceOrderItem(
            "so_56", JlptLevel.N3,
            listOf("去年", "に比べて、", "今年は", "雪が", "少ない。"),
            "去年に比べて、今年は雪が少ない。", "去年[きょねん]に比[くら]べて、今年[ことし]は雪[ゆき]が少[すく]ない。",
            "Kyonen ni kurabete, kotoshi wa yuki ga sukunai.",
            mt("Compared to last year, there is less snow this year.", "مقارنة بالعام الماضي، الثلوج أقل هذا العام.", "Moins de neige que l'an dernier.", "Weniger Schnee als letztes Jahr.", "Menos nieve que el año pasado.", "和去年相比，今年雪很少。")
        ),
        SentenceOrderItem(
            "so_57", JlptLevel.N3,
            listOf("努力を", "続ける", "限り、", "チャンスは", "来る。"),
            "努力を続ける限り、チャンスは来る。", "努力[どりょく]を続[つづ]ける限[かぎ]り、チャンスは来[く]る。",
            "Doryoku o tsuzukeru kagiri, chansu wa kuru.",
            mt("As long as you keep trying, opportunities will come.", "طالما واصلت الاجتهاد فستأتي الفرصة.", "Tant que tu persévères, ta chance viendra.", "Solange du kämpfst, kommt die Chance.", "Mientras sigas, llegará la oportunidad.", "只要坚持努力，机会就会到来。")
        ),
        SentenceOrderItem(
            "so_58", JlptLevel.N3,
            listOf("約束", "した", "以上は、", "最後まで", "守ります。"),
            "約束した以上は、最後まで守ります。", "約束[やくそく]した以上[いじょう]は、最後[さいご]まで守[まも]ります。",
            "Yakusoku shita ijō wa, saigo made mamorimasu.",
            mt("Once I've promised, I will keep it to the end.", "بما أنني وعدت فسأفي به للنهاية.", "Une fois promis, je tiens parole.", "Ein Versprechen halte ich bis zuletzt.", "Si lo prometí, lo cumplo.", "既然答应了，就要坚持到底。")
        ),
        SentenceOrderItem(
            "so_59", JlptLevel.N3,
            listOf("駅前の", "計画を", "めぐって、", "議論が", "続いている。"),
            "駅前の計画をめぐって、議論が続いている。", "駅前[えきまえ]の計画[けいかく]をめぐって、議論[ぎろん]が続[つづ]いている。",
            "Ekimae no keikaku o megutte, giron ga tsuzuite iru.",
            mt("Debate continues over the plan in front of the station.", "يتواصل النقاش حول مشروع أمام المحطة.", "Le débat continue autour du projet.", "Die Debatte über den Plan dauert an.", "Sigue el debate sobre el plan.", "围绕车站前的计划，争论仍在继续。")
        ),
        SentenceOrderItem(
            "so_60", JlptLevel.N3,
            listOf("スポーツを", "通して、", "多くの", "友達が", "できた。"),
            "スポーツを通して、多くの友達ができた。", "スポーツを通[とお]して、多[おお]くの友達[ともだち]ができた。",
            "Supōtsu o tōshite, ōku no tomodachi ga dekita.",
            mt("Through sports, I made many friends.", "من خلال الرياضة كوّنت العديد من الأصدقاء.", "Grâce au sport, je me suis fait des amis.", "Durch Sport fand ich viele Freunde.", "A través del deporte hice amigos.", "通过运动我交到了很多朋友。")
        ),
        SentenceOrderItem(
            "so_61", JlptLevel.N3,
            listOf("今日は", "涼しい", "というより、", "もう", "寒い。"),
            "今日は涼しいというより、もう寒い。", "今日[きょう]は涼[すず]しいというより、もう寒[さむ]い。",
            "Kyō wa suzushii to iu yori, mō samui.",
            mt("Rather than cool, today is already cold.", "اليوم بارد بالفعل أكثر من كونه منعشاً.", "Plutôt que frais, il fait froid.", "Heute ist es eher kalt als kühl.", "Más que fresco, hace frío.", "今天与其说凉爽，不如说冷了。")
        ),
        SentenceOrderItem(
            "so_62", JlptLevel.N3,
            listOf("実話を", "もとに", "書かれた", "有名な", "小説です。"),
            "実話をもとに書かれた有名な小説です。", "実話[じつわ]をもとに書[か]かれた有名[ゆうめい]な小説[しょうせつ]です。",
            "Jitsuwa o moto ni kakareta yūmei na shōsetsu desu.",
            mt("It is a famous novel written based on a true story.", "رواية مشهورة كُتبت استناداً لقصة حقيقية.", "Un roman célèbre inspiré d'un fait réel.", "Ein berühmter Roman nach wahrer Begebenheit.", "Una novela basada en hechos reales.", "这是根据真实故事改编的著名小说。")
        ),
        SentenceOrderItem(
            "so_63", JlptLevel.N3,
            listOf("秋", "といえば、", "やっぱり", "紅葉が", "楽しみだ。"),
            "秋といえば、やっぱり紅葉が楽しみだ。", "秋[あき]といえば、やっぱり紅葉[こうよう]が楽[たの]しみだ。",
            "Aki to ieba, yappari kōyō ga tanoshimi da.",
            mt("Speaking of autumn, I look forward to the autumn leaves.", "بالحديث عن الخريف، أترقّب أوراقه الملونة.", "Qui dit automne dit érables rouges.", "Apropos Herbst: Ich freue mich aufs Laub.", "Hablando de otoño, espero las hojas rojas.", "说起秋天，还是最期待红叶。")
        ),
        SentenceOrderItem(
            "so_64", JlptLevel.N3,
            listOf("ご契約に", "関して", "ご質問が", "あれば", "ご連絡ください。"),
            "ご契約に関してご質問があればご連絡ください。", "ご契約[けいやく]に関[かん]してご質問[しつもん]があればご連絡[れんらく]ください。",
            "Gokeiyaku ni kanshite goshitsumon ga areba gorenraku kudasai.",
            mt("If you have questions regarding your contract, please contact us.", "إن كان لديك سؤال بشأن العقد فيرجى التواصل معنا.", "Pour toute question sur le contrat, contactez-nous.", "Bei Fragen zum Vertrag melden Sie sich bitte.", "Si tiene dudas sobre el contrato, avísenos.", "如对合同有任何疑问，请联系我们。")
        ),
        SentenceOrderItem(
            "so_65", JlptLevel.N2,
            listOf("彼は", "プロだけ", "あって、", "演奏が", "素晴らしい。"),
            "彼はプロだけあって、演奏が素晴らしい。", "彼[かれ]はプロだけあって、演奏[えんそう]が素晴[すば]らしい。",
            "Kare wa puro dake atte, ensō ga subarashii.",
            mt("As expected of a pro, his performance is wonderful.", "كما هو متوقع من محترف، أداؤه رائع.", "Digne d'un pro, son jeu est superbe.", "Wie bei einem Profi erwartet, spielt er großartig.", "Como buen profesional, toca de maravilla.", "不愧是专业人士，演奏非常出色。")
        ),
        SentenceOrderItem(
            "so_66", JlptLevel.N2,
            listOf("期待して", "いただけに、", "落選は", "とても", "ショックだった。"),
            "期待していただけに、落選はとてもショックだった。", "期待[きたい]していただけに、落選[らくせん]はとてもショックだった。",
            "Kitai shite ita dake ni, rakusen wa totemo shokku datta.",
            mt("Precisely because I had high hopes, losing was a huge shock.", "لأنني كنت متفائلاً بشدة، كانت الخسارة صادمة.", "Avec autant d'espoir, l'échec fut un choc.", "Gerade bei der großen Hoffnung schockte die Niederlage.", "Con tanta expectativa, perder fue un golpe.", "正因为寄予厚望，落选才格外受打击。")
        ),
        SentenceOrderItem(
            "so_67", JlptLevel.N2,
            listOf("散々", "迷ったあげく、", "何も", "買わずに", "帰った。"),
            "散々迷ったあげく、何も買わずに帰った。", "散々[さんざん]迷[まよ]ったあげく、何[なに]も買[か]わずに帰[かえ]った。",
            "Sanzan mayotta ageku, nani mo kawazu ni kaetta.",
            mt("After agonizing endlessly, I went home without buying anything.", "بعد حيرة طويلة عدت إلى البيت دون شراء شيء.", "Après avoir longuement hésité, je suis rentré bredouille.", "Nach langem Zögern ging ich ohne Kauf heim.", "Tras tanto dudar, volví sin comprar nada.", "纠结了半天，结果什么都没买就回去了。")
        ),
        SentenceOrderItem(
            "so_68", JlptLevel.N2,
            listOf("議論の", "すえに、", "新しい", "方針が", "決定した。"),
            "議論のすえに、新しい方針が決定した。", "議論[ぎろん]のすえに、新[あたら]しい方針[ほうしん]が決定[けってい]した。",
            "Giron no sue ni, atarashii hōshin ga kettei shita.",
            mt("After long debate, a new policy was decided.", "بعد نقاش مستفيض تقررت السياسة الجديدة.", "Après débat, une nouvelle politique fut adoptée.", "Nach langer Debatte wurde der neue Kurs beschlossen.", "Tras debatir, se decidió la nueva política.", "经过讨论，最终决定了新方针。")
        ),
        SentenceOrderItem(
            "so_69", JlptLevel.N2,
            listOf("ご契約に", "際して、", "規約を", "よく", "お読みください。"),
            "ご契約に際して、規約をよくお読みください。", "ご契約[けいやく]に際[さい]して、規約[きやく]をよくお読[よ]みください。",
            "Gokeiyaku ni saishite, kiyaku o yoku oyomi kudasai.",
            mt("Upon signing the contract, please read the terms carefully.", "عند توقيع العقد يرجى قراءة الشروط بعناية.", "Lors de la signature, lisez attentivement les conditions.", "Lesen Sie beim Vertragsabschluss bitte die Bedingungen.", "Al firmar el contrato, lea bien las condiciones.", "签约之际，请仔细阅读条款。")
        ),
        SentenceOrderItem(
            "so_70", JlptLevel.N2,
            listOf("都会は", "便利な反面、", "家賃が", "高くて", "騒がしい。"),
            "都会は便利な反面、家賃が高くて騒がしい。", "都会[とかい]は便利[べんり]な反面[はんめん]、家賃[やちん]が高[たか]くて騒[さわ]がしい。",
            "Tokai wa benri na hanmen, yachin ga takakute sawagashii.",
            mt("Cities are convenient, yet on the flip side rent is high and noisy.", "المدن مريحة لكنها في المقابل باهظة الإيجار وصاخبة.", "La ville est pratique mais chère et bruyante.", "Städte sind praktisch, aber teuer und laut.", "La ciudad es útil pero cara y ruidosa.", "城市虽然方便，但反过来房租高且吵闹。")
        ),
        SentenceOrderItem(
            "so_71", JlptLevel.N2,
            listOf("詳細が", "決まり次第、", "メールで", "ご連絡", "いたします。"),
            "詳細が決まり次第、メールでご連絡いたします。", "詳細[しょうさい]が決[き]まり次第[しだい]、メールでご連絡[れんらく]いたします。",
            "Shōsai ga kimari shidai, mēru de gorenraku itashimasu.",
            mt("As soon as details are finalized, I will notify you by email.", "فور اعتماد التفاصيل سأتواصل معكم عبر البريد الإلكتروني.", "Dès les détails fixés, je vous écrirai.", "Sobald Details feststehen, melde ich mich per E-Mail.", "En cuanto se fijen detalles, le aviso por correo.", "细节一经确定，我会立刻发邮件通知您。")
        ),
        SentenceOrderItem(
            "so_72", JlptLevel.N2,
            listOf("高齢化に", "伴い、", "医療費が", "増え", "続けている。"),
            "高齢化に伴い、医療費が増え続けている。", "高齢化[こうれいか]に伴[ともな]い、医療費[いりょうひ]が増[ふ]え続[つづ]けている。",
            "Kōreika ni tomonai, iryōhi ga fue tsuzukete iru.",
            mt("Along with the aging population, medical costs keep rising.", "مع شيخوخة المجتمع تستمر تكاليف العلاج في الارتفاع.", "Avec le vieillissement, les dépenses médicales grimpent.", "Mit der Alterung steigen die Gesundheitskosten weiter.", "Con el envejecimiento suben los gastos médicos.", "随着老龄化，医疗费用持续上涨。")
        ),
        SentenceOrderItem(
            "so_73", JlptLevel.N2,
            listOf("アンケートの", "結果を", "踏まえて、", "計画を", "見直した。"),
            "アンケートの結果を踏まえて、計画を見直した。", "アンケートの結果[けっか]を踏[ふ]まえて、計画[けいかく]を見直[みなお]した。",
            "Ankēto no kekka o fumaete, keikaku o minaoshita.",
            mt("Taking the survey results into account, we revised the plan.", "استناداً لنتائج الاستبيان أعدنا النظر في الخطة.", "Vu les résultats du sondage, nous avons revu le plan.", "Basierend auf der Umfrage überarbeiteten wir den Plan.", "Según la encuesta, revisamos el plan.", "结合问卷调查结果，我们重新审视了计划。")
        ),
        SentenceOrderItem(
            "so_74", JlptLevel.N2,
            listOf("全員の", "協力を", "抜きにしては、", "成功は", "なかった。"),
            "全員の協力を抜きにしては、成功はなかった。", "全員[ぜんいん]の協力[きょうりょく]を抜[ぬ]きにしては、成功[せいこう]はなかった。",
            "Zen'in no kyōryoku o nuki ni shite wa, seikō wa nakatta.",
            mt("Without everyone's cooperation, there would have been no success.", "دون تعاون الجميع لما كان هناك نجاح.", "Sans l'aide de tous, pas de succès.", "Ohne aller Hilfe gäbe es keinen Erfolg.", "Sin la ayuda de todos no habría éxito.", "没有全员的合作，就没有这场成功。")
        ),
        SentenceOrderItem(
            "so_75", JlptLevel.N2,
            listOf("開幕に", "先立って、", "会場で", "リハーサルが", "行われた。"),
            "開幕に先立って、会場でリハーサルが行われた。", "開幕[かいまく]に先立[さきだ]って、会場[かいじょう]でリハーサルが行[おこな]われた。",
            "Kaimaku ni sakidatte, kaijō de rihāsaru ga okonawareta.",
            mt("Prior to opening, a rehearsal was held at the venue.", "قبل الافتتاح أُجريت بروفة في القاعة.", "Avant l'ouverture, une répétition eut lieu.", "Vor der Eröffnung gab es eine Probe.", "Antes de abrir hubo un ensayo.", "在开幕之前，会场举行了彩排。")
        ),
        SentenceOrderItem(
            "so_76", JlptLevel.N2,
            listOf("備えは", "多いに", "越した", "ことは", "ない。"),
            "備えは多いに越したことはない。", "備[そな]えは多[おお]いに越[こ]したことはない。",
            "Sonae wa ōi ni koshita koto wa nai.",
            mt("When it comes to preparation, more is always best.", "الاستعداد الإضافي هو الخيار الأفضل دائماً.", "Plus on est préparé, mieux c'est.", "Mehr Vorsorge ist immer besser.", "Más prevención siempre es mejor.", "准备再充分也不过分。")
        ),
        SentenceOrderItem(
            "so_77", JlptLevel.N2,
            listOf("傘を", "忘れた", "日に限って、", "激しい雨が", "降る。"),
            "傘を忘れた日に限って、激しい雨が降る。", "傘[かさ]を忘[わす]れた日[ひ]に限[かぎ]って、激[はげ]しい雨[あめ]が降[ふ]る。",
            "Kasa o wasureta hi ni kagitte, hageshii ame ga furu.",
            mt("Of all days, it pours heavily when I forget my umbrella.", "في اليوم الذي أنسى فيه المظلة يهطل المطر بغزارة.", "Il pleut à verse justement sans parapluie.", "Ausgerechnet ohne Schirm gießt es.", "Llueve fuerte justo sin paraguas.", "偏偏在我忘带伞的那天下大雨。")
        ),
        SentenceOrderItem(
            "so_78", JlptLevel.N2,
            listOf("国内", "のみならず、", "海外からも", "大きな注目を", "集めている。"),
            "国内のみならず、海外からも大きな注目を集めている。", "国内[こくない]のみならず、海外[かいがい]からも大[おお]きな注目[ちゅうもく]を集[あつ]めている。",
            "Kokunai nomi narazu, kaigai kara mo ōkina chūmoku o atsumete iru.",
            mt("Not only domestically, it draws great attention from abroad too.", "لا يثير الاهتمام محلياً فحسب بل عالمياً أيضاً.", "Il attire l'attention au pays comme à l'étranger.", "Nicht nur im Inland, auch weltweit erregt es Aufsehen.", "Atrae atención local e internacional.", "不仅在国内，在海外也备受瞩目。")
        ),
        SentenceOrderItem(
            "so_79", JlptLevel.N2,
            listOf("引き受けた", "上は、", "最後まで", "全力を", "尽くしたい。"),
            "引き受けた上は、最後まで全力を尽くしたい。", "引[ひ]き受[う]けた上[うえ]は、最後[さいご]まで全力[ぜんりょく]を尽[つ]くしたい。",
            "Hikiuketa ue wa, saigo made zenryoku o tsukushitai.",
            mt("Now that I accepted, I want to give it my all till the end.", "طالما قبلت المهمة فأريد بذل قصارى جهدي حتى النهاية.", "Ayant accepté, je veux tout donner jusqu'au bout.", "Da ich zugesagt habe, will ich bis zum Ende alles geben.", "Como acepté, daré todo hasta el final.", "既然接受了，就想全力以赴坚持到底。")
        ),
        SentenceOrderItem(
            "so_80", JlptLevel.N2,
            listOf("値段は", "ともかく、", "デザインが", "本当に", "気に入った。"),
            "値段はともかく、デザインが本当に気に入った。", "値段[ねだん]はともかく、デザインが本当[ほんとう]に気[き]に入[い]った。",
            "Nedan wa tomokaku, dezain ga hontō ni ki ni itta.",
            mt("Setting price aside, I really love the design.", "بصرف النظر عن السعر، أعجبني التصميم حقاً.", "Prix mis à part, j'adore le design.", "Vom Preis abgesehen gefällt mir das Design sehr.", "Precio aparte, me encanta el diseño.", "先不论价格，我是真的很喜欢这个设计。")
        ),
        SentenceOrderItem(
            "so_81", JlptLevel.N2,
            listOf("親に", "なってはじめて、", "両親の", "ありがたみが", "分かった。"),
            "親になってはじめて、両親のありがたみが分かった。", "親[おや]になってはじめて、両親[りょうしん]のありがたみが分[わ]かった。",
            "Oya ni natte hajimete, ryōshin no arigatami ga wakatta.",
            mt("Only after becoming a parent did I understand my parents' kindness.", "لم أدرك فضل والديّ إلا بعد أن أصبحت أباً.", "Devenu parent, j'ai compris la bonté des miens.", "Erst als Elternteil verstand ich meine Eltern.", "Solo al ser padre valoré a mis padres.", "直到当了父母，才体会到父母的恩情。")
        ),
        SentenceOrderItem(
            "so_82", JlptLevel.N2,
            listOf("実際に", "試してみない", "ことには、", "何も", "分からない。"),
            "実際に試してみないことには、何も分からない。", "実際[じっさい]に試[ため]してみないことには、何[なに]も分[わ]からない。",
            "Jissai ni tameshite minai koto ni wa, nani mo wakaranai.",
            mt("Unless you actually try it, you won't know a thing.", "ما لم تجرّبه فعلياً فلن تعرف شيئاً.", "Sans essayer réellement, impossible de savoir.", "Ohne es selbst zu testen, weiß man nichts.", "Sin probarlo, no sabrás nada.", "不实际试试的话，什么都不知道。")
        ),
        SentenceOrderItem(
            "so_83", JlptLevel.N2,
            listOf("星が", "多すぎて、", "とても", "数え", "きれない。"),
            "星が多すぎて、とても数えきれない。", "星[ほし]が多[おお]すぎて、とても数[かぞ]えきれない。",
            "Hoshi ga ōsugite, totemo kazoekirenai.",
            mt("There are so many stars that it's impossible to count them all.", "النجوم كثيرة جداً بحيث يستحيل عدّها.", "Trop d'étoiles pour les compter.", "Zu viele Sterne zum Zählen.", "Hay tantas estrellas que no se cuentan.", "星星多得根本数不清。")
        ),
        SentenceOrderItem(
            "so_84", JlptLevel.N2,
            listOf("参加する", "からには、", "優勝を", "目指して", "頑張ろう。"),
            "参加するからには、優勝を目指して頑張ろう。", "参加[さんか]するからには、優勝[ゆうしょう]を目指[めざ]して頑張[がんば]ろう。",
            "Sanka suru kara ni wa, yūshō o mezashite ganbarō.",
            mt("Now that we're participating, let's aim for victory!", "طالما أننا سنشارك فلنعمل معاً نحو الفوز!", "Puisqu'on participe, visons la victoire !", "Wenn wir mitmachen, peilen wir den Sieg an!", "Ya que participamos, ¡vamos a por el triunfo!", "既然参加了，就以夺冠为目标加油吧！")
        ),
        SentenceOrderItem(
            "so_85", JlptLevel.N1,
            listOf("予算削減", "により、", "計画の見直しを", "余儀なく", "された。"),
            "予算削減により、計画の見直しを余儀なくされた。", "予算削減[よさんさくげん]により、計画[けいかく]の見直[みなお]しを余儀[よぎ]なくされた。",
            "Yosan sakugen ni yori, keikaku no minaoshi o yogi naku sareta.",
            mt("Budget cuts forced a revision of the plan.", "أجبر خفض الميزانية على مراجعة الخطة.", "Les coupes ont forcé la révision.", "Kürzungen erzwangen eine Überarbeitung.", "Los recortes forzaron revisar.", "预算削减迫使计划重新调整。")
        ),
        SentenceOrderItem(
            "so_86", JlptLevel.N1,
            listOf("この発見は", "学界に", "衝撃を", "与えるに", "相違ない。"),
            "この発見は学界に衝撃を与えるに相違ない。", "この発見[はっけん]は学界[がっかい]に衝撃[しょうげき]を与[あた]えるに相違[そうい]ない。",
            "Kono hakken wa gakkai ni shōgeki o ataeru ni sōi nai.",
            mt("This discovery will unquestionably shock academia.", "لا ريب أن هذا الاكتشاف سيهزّ الوسط الأكاديمي.", "Cette découverte marquera sans doute la science.", "Zweifellos ein Schock für die Forschung.", "Sin duda impactará.", "这一发现毫无疑问将震撼学界。")
        ),
        SentenceOrderItem(
            "so_87", JlptLevel.N1,
            listOf("目標を", "達成", "すべく", "全力を", "尽くした。"),
            "目標を達成すべく全力を尽くした。", "目標[もくひょう]を達成[たっせい]すべく全力[ぜんりょく]を尽[つ]くした。",
            "Mokuhyō o tassei subeku zenryoku o tsukushita.",
            mt("We gave our all in order to reach the goal.", "بذلنا قصارى جهدنا بغية بلوغ الهدف.", "Tout donné pour atteindre le but.", "Alles gegeben für das Ziel.", "Dimos todo por la meta.", "为实现目标竭尽了全力。")
        ),
        SentenceOrderItem(
            "so_88", JlptLevel.N1,
            listOf("無責任な", "対応に", "強い怒りを", "禁じ", "得ない。"),
            "無責任な対応に強い怒りを禁じ得ない。", "無責任[むせきにん]な対応[たいおう]に強[つよ]い怒[いか]りを禁[きん]じ得[え]ない。",
            "Musekinin na taiō ni tsuyoi ikari o kinjienai.",
            mt("I cannot suppress strong anger at that irresponsibility.", "لا أستطيع كبح غضبي من ذلك الاستهتار.", "Colère incontenable face à ce laxisme.", "Wut über diese Nachlässigkeit.", "No puedo contener mi ira.", "对如此不负责任的做法禁不住愤怒。")
        ),
        SentenceOrderItem(
            "so_89", JlptLevel.N1,
            listOf("新しい", "単語を", "覚える", "そばから", "忘れる。"),
            "新しい単語を覚えるそばから忘れる。", "新[あたら]しい単語[たんご]を覚[おぼ]えるそばから忘[わす]れる。",
            "Atarashii tango o oboeru soba kara wasureru.",
            mt("No sooner do I learn new words than I forget them.", "بمجرد أن أحفظ كلمات جديدة أنساها فوراً.", "Sitôt appris, sitôt oublié.", "Kaum gelernt, schon vergessen.", "Nada más aprender, olvido.", "新单词刚背下来就忘了。")
        ),
        SentenceOrderItem(
            "so_90", JlptLevel.N1,
            listOf("事実を", "改めて", "説明する", "までも", "ない。"),
            "事実を改めて説明するまでもない。", "事実[じじつ]を改[あらた]めて説明[せつめい]するまでもない。",
            "Jijitsu o aratamete setsumei suru made mo nai.",
            mt("There is no need to explain the facts again.", "لا داعي لإعادة شرح الحقائق البديهية.", "Inutile de réexpliquer les faits.", "Die Fakten sind klar.", "No hace falta explicar.", "事实无需再次赘述。")
        ),
        SentenceOrderItem(
            "so_91", JlptLevel.N1,
            listOf("ベルが", "鳴る", "や否や、", "歓声が", "沸いた。"),
            "ベルが鳴るや否や、歓声が沸いた。", "ベルが鳴[な]るや否[いな]や、歓声[かんせい]が沸[わ]いた。",
            "Beru ga naru ya ina ya, kansei ga waita.",
            mt("The instant the bell rang, cheers erupted.", "ما إن دقّ الجرس حتى تعالى الهتاف.", "À peine la cloche sonnée, joie.", "Kaum läutete es, Jubel.", "Apenas sonó, aplausos.", "铃刚一响欢呼声便响起。")
        ),
        SentenceOrderItem(
            "so_92", JlptLevel.N1,
            listOf("厳しい", "悪天候", "をものともせず、", "隊は", "進んだ。"),
            "厳しい悪天候をものともせず、隊は進んだ。", "厳[きび]しい悪天候[あくてんこう]をものともせず、隊[たい]は進[すす]んだ。",
            "Kibishii akutenkō o mono to mo sezu, tai wa susunda.",
            mt("Undaunted by harsh weather, the team pressed ahead.", "واصل الفريق تقدمه متحدياً سوء الطقس.", "Malgré le temps rude, l'équipe avança.", "Trotzte dem Wetter und ging weiter.", "Avanzó pese al clima.", "不畏恶劣天气，队伍继续前行。")
        ),
        SentenceOrderItem(
            "so_93", JlptLevel.N1,
            listOf("確認された", "事実に", "即して", "議論を", "進める。"),
            "確認された事実に即して議論を進める。", "確認[かくにん]された事実[じじつ]に即[そく]して議論[ぎろん]を進[すす]める。",
            "Kakunin sareta jijitsu ni sokushite giron o susumeru.",
            mt("We advance debate grounded in verified facts.", "نمضي بالنقاش وفق الحقائق المؤكدة.", "Débat fondé sur les faits.", "Debatte anhand Fakten.", "Debate según hechos.", "依据确认的事实推进讨论。")
        ),
        SentenceOrderItem(
            "so_94", JlptLevel.N1,
            listOf("相互の", "信頼", "なくしては、", "提携は", "成り立たない。"),
            "相互の信頼なくしては、提携は成り立たない。", "相互[そうご]の信頼[しんらい]なくしては、提携[ていけい]は成[な]り立[た]たない。",
            "Sōgo no shinrai nakushite wa, teikei wa naritatanai.",
            mt("Without mutual trust, a partnership cannot stand.", "من دون الثقة المتبادلة لا تقوم شراكة.", "Sans confiance, point d'alliance.", "Ohne Vertrauen keine Allianz.", "Sin confianza no hay alianza.", "没有相互信任，合作便无法成立。")
        ),
        SentenceOrderItem(
            "so_95", JlptLevel.N1,
            listOf("この作品は", "専門家の", "厳しい", "鑑賞に", "堪える。"),
            "この作品は専門家の厳しい鑑賞に堪える。", "この作品[さくひん]は専門家[せんもんか]の厳[きび]しい鑑賞[かんしょう]に堪[た]える。",
            "Kono sakuhin wa senmonka no kibishii kanshō ni taeru.",
            mt("This work withstands strict expert appraisal.", "يصمد هذا العمل أمام التقييم الدقيق للخبراء.", "Résiste à l'examen exigeant.", "Hält strenger Kritik stand.", "Resiste juicio experto.", "这部作品经得起专家的严格品鉴。")
        ),
        SentenceOrderItem(
            "so_96", JlptLevel.N1,
            listOf("春", "とはいえ、", "山頂は", "まだ", "寒い。"),
            "春とはいえ、山頂はまだ寒い。", "春[はる]とはいえ、山頂[さんちょう]はまだ寒[さむ]い。",
            "Haru to wa ie, sanchō wa mada samui.",
            mt("Although it is spring, the summit is still cold.", "رغم حلول الربيع ما زالت القمة باردة.", "Quoiqu'au printemps, le sommet gèle.", "Trotz Frühling ist der Gipfel kalt.", "Aunque es primavera, hace frío.", "虽说是春天，山顶依然寒冷。")
        ),
        SentenceOrderItem(
            "so_97", JlptLevel.N1,
            listOf("国際基準", "に照らして、", "安全性を", "検査", "する。"),
            "国際基準に照らして、安全性を検査する。", "国際基準[こくさいきじゅん]に照[て]らして、安全性[あんぜんせい]を検査[けんさ]する。",
            "Kokusai kijun ni terashite, anzensei o kensa suru.",
            mt("We inspect safety in light of global standards.", "نفحص السلامة في ضوء المعايير الدولية.", "Contrôle selon normes mondiales.", "Prüfung nach Weltstandards.", "Revisión según normas.", "对照国际标准检查安全性。")
        ),
        SentenceOrderItem(
            "so_98", JlptLevel.N1,
            listOf("彼の実力", "をもって", "すれば、", "成功は", "容易だ。"),
            "彼の実力をもってすれば、成功は容易だ。", "彼[かれ]の実力[じつりょく]をもってすれば、成功[せいこう]は容易[ようい]だ。",
            "Kare no jitsuryoku o motte sureba, seikō wa yōi da.",
            mt("With his ability, success will be easy.", "بفضل قدرته سيكون النجاح ميسوراً.", "Avec son talent, succès aisé.", "Mit seinem Können leicht.", "Con su talento es fácil.", "凭他的实力，成功轻而易举。")
        ),
        SentenceOrderItem(
            "so_99", JlptLevel.N1,
            listOf("漢字は", "おろか、", "仮名も", "まだ", "読めない。"),
            "漢字はおろか、仮名もまだ読めない。", "漢字[かんじ]はおろか、仮名[かな]もまだ読[よ]めない。",
            "Kanji wa oroka, kana mo mada yomenai.",
            mt("He cannot read kana yet, let alone kanji.", "لا يجيد قراءة الكانا بعد، فضلاً عن الكانجي.", "Pas même les kana, encore moins kanji.", "Nicht mal Kana, geschweige Kanji.", "Ni kana, mucho menos kanji.", "别说汉字，连假名也还不会读。")
        ),
        SentenceOrderItem(
            "so_100", JlptLevel.N1,
            listOf("悪天候", "のため、", "式典は", "やむなく", "中止された。"),
            "悪天候のため、式典はやむなく中止された。", "悪天候[あくてんこう]のため、式典[しきてん]はやむなく中止[ちゅうし]された。",
            "Akutenkō no tame, shikiten wa yamunaku chūshi sareta.",
            mt("Due to bad weather, the ceremony was unavoidably canceled.", "بسبب الطقس السيئ أُلغي الحفل اضطراراً.", "Cérémonie annulée faute de beau temps.", "Wegen Wetters notgedrungen abgesagt.", "Cancelado por clima.", "因天气恶劣，仪式迫不得已取消。")
        ),
        SentenceOrderItem(
            "so_101", JlptLevel.N1,
            listOf("今", "にして", "思えば、", "あれが", "転機だった。"),
            "今にして思えば、あれが転機だった。", "今[いま]にして思[おも]えば、あれが転機[てんき]だった。",
            "Ima ni shite omoeba, are ga tenki datta.",
            mt("Looking back now, that was the turning point.", "حين أنظر الآن، كانت تلك نقطة التحول.", "Avec le recul, ce fut le tournant.", "Rückblickend war das die Wende.", "Mirando atrás, fue el giro.", "现在回想起来，那就是转折点。")
        ),
        SentenceOrderItem(
            "so_102", JlptLevel.N1,
            listOf("この山脈", "を境に、", "東西で", "気候が", "異なる。"),
            "この山脈を境に、東西で気候が異なる。", "この山脈[さんみゃく]を境[さかい]に、東西[とうざい]で気候[きこう]が異[こと]なる。",
            "Kono sanmyaku o sakai ni, tōzai de kikō ga kotonaru.",
            mt("With this range as boundary, east and west climates differ.", "تختلف الأجواء شرق وغرب هذه السلسلة الجبلية.", "Climats distincts de part et d'autre.", "Verschiedenes Klima dies- und jenseits.", "Climas distintos.", "以这条山脉为界，东西气候各异。")
        ),
        SentenceOrderItem(
            "so_103", JlptLevel.N1,
            listOf("あなたの", "成長を", "思えばこそ、", "厳しく", "言った。"),
            "あなたの成長を思えばこそ、厳しく言った。", "あなたの成長[せいちょう]を思[おも]えばこそ、厳[きび]しく言[い]った。",
            "Anata no seichō o omoeba koso, kibishiku itta.",
            mt("I spoke strictly precisely because I wish your growth.", "إنما قسوتُ رغبةً في نموك وتقدمك.", "Je fus strict pour te faire grandir.", "Gerade für dein Wachstum war ich streng.", "Fui firme por tu bien.", "正是为了你的成长，我才说得这么严厉。")
        ),
        SentenceOrderItem(
            "so_104", JlptLevel.N1,
            listOf("不満を", "数え", "出したら、", "きりが", "ない。"),
            "不満を数え出したら、きりがない。", "不満[ふまん]を数[かぞ]え出[だ]したら、きりがない。",
            "Fuman o kazoedashitara, kiri ga nai.",
            mt("If you start counting complaints, there's no end.", "إن بدأت إحصاء الشكاوى فلن تنتهي.", "Compter les griefs n'en finirait pas.", "Klagen zählen nimmt kein Ende.", "Quejarse no acaba nunca.", "要是开始数落不满，就没完没了。")
        ),
        SentenceOrderItem(
            "so_105", JlptLevel.N1,
            listOf("公人", "たるもの、", "高い", "倫理観が", "求められる。"),
            "公人たるもの、高い倫理観が求められる。", "公人[こうじん]たるもの、高[たか]い倫理観[りんりかん]が求[もと]められる。",
            "Kōjin taru mono, takai rinrikan ga motomerareru.",
            mt("A public figure is expected to uphold high ethics.", "يُنتظر من الشخصية العامة التحلي بأخلاق رفيعة.", "Un homme public doit être éthique.", "Amtspersonen brauchen hohe Ethik.", "Figura pública exige ética.", "身为公职人员，须具备高尚的道德观。")
        ),
        SentenceOrderItem(
            "so_106", JlptLevel.N1,
            listOf("努力の", "喜びは、", "言葉では", "想像に", "かたくない。"),
            "努力の喜びは、言葉では想像にかたくない。", "努力[どりょく]の喜[よろこ]びは、言葉[ことば]では想像[そうぞう]にかたくない。",
            "Doryoku no yorokobi wa, kotoba de wa sōzō ni katakunai.",
            mt("The joy of hard work is easy to imagine.", "يسهل تصوّر بهجة الجهد المثمر.", "La joie de l'effort s'imagine aisément.", "Freude am Fleiß ist leicht denkbar.", "Fácil imaginar la alegría.", "努力收获的喜悦不难想象。")
        ),
        SentenceOrderItem(
            "so_107", JlptLevel.BEYOND_N1,
            listOf("いかなる", "逆境に", "あろうとも、", "信念を", "貫く。"),
            "いかなる逆境にあろうとも、信念を貫く。", "いかなる逆境[ぎゃっきょう]にあろうとも、信念[しんねん]を貫[つらぬ]く。",
            "Ikanaru gyakkyō ni arō tomo, shinnen o tsuranuku.",
            mt("No matter what adversity arises, I uphold my conviction.", "مهما اشتدّت المحن سأتمسّك بقناعتي.", "Quelle que soit l'adversité, je tiens bon.", "Trotz aller Widrigkeit bleibe ich treu.", "Pese a todo, sostengo mi fe.", "无论身处何种逆境，都将贯彻信念。")
        ),
        SentenceOrderItem(
            "so_108", JlptLevel.BEYOND_N1,
            listOf("彼の", "功績は", "称賛に", "値する", "ものだ。"),
            "彼の功績は称賛に値するものだ。", "彼[かれ]の功績[こうせき]は称賛[しょうさん]に値[あたい]するものだ。",
            "Kare no kōseki wa shōsan ni atai suru mono da.",
            mt("His achievement is truly worthy of praise.", "إن إنجازه جدير حقاً بالثناء.", "Son œuvre mérite éloge.", "Seine Leistung verdient Lob.", "Su logro merece elogio.", "他的功绩着实值得称赞。")
        ),
        SentenceOrderItem(
            "so_109", JlptLevel.BEYOND_N1,
            listOf("事実は", "さておき、", "まず", "意図を", "問いたい。"),
            "事実はさておき、まず意図を問いたい。", "事実[じじつ]はさておき、まず意図[いと]を問[と]いたい。",
            "Jijitsu wa sateoki, mazu ito o toitai.",
            mt("Setting the facts aside, I want to ask about the intent first.", "بصرف النظر عن الوقائع، أود السؤال عن المقصد أولاً.", "Laissons les faits ; parlons d'intention.", "Abgesehen von Fakten frage ich nach der Absicht.", "Aparte de hechos, quiero saber la intención.", "且不论事实，先想追问意图。")
        ),
        SentenceOrderItem(
            "so_110", JlptLevel.BEYOND_N1,
            listOf("この", "問題は", "個人の", "努力では", "及ばない。"),
            "この問題は個人の努力では及ばない。", "この問題[もんだい]は個人[こじん]の努力[どりょく]では及[およ]ばない。",
            "Kono mondai wa kojin no doryoku de wa oyobanai.",
            mt("This issue lies beyond what individual effort can reach.", "تتجاوز هذه المسألة حدود الجهد الفردي.", "Cela dépasse l'effort individuel.", "Übersteigt einzelne Mühe.", "Excede el esfuerzo individual.", "这一问题非个人努力所能及。")
        ),
        SentenceOrderItem(
            "so_111", JlptLevel.BEYOND_N1,
            listOf("真理を", "究めんと", "する姿勢が", "知を", "拓く。"),
            "真理を究めんとする姿勢が知を拓く。", "真理[しんり]を究[きわ]めんとする姿勢[しせい]が知[ち]を拓[ひら]く。",
            "Shinri o kiwamen to suru shisei ga chi o hiraku.",
            mt("An attitude striving to fathom truth opens new knowledge.", "السعي الحثيث وراء الحقيقة يفتح آفاق المعرفة.", "Vouloir saisir le vrai ouvre le savoir.", "Streben nach Wahrheit öffnet Wissen.", "Buscar la verdad abre saber.", "穷究真理的姿态开拓新知。")
        ),
        SentenceOrderItem(
            "so_112", JlptLevel.BEYOND_N1,
            listOf("彼は", "批判を", "恐れることなく", "正論を", "吐いた。"),
            "彼は批判を恐れることなく正論を吐いた。", "彼[かれ]は批判[ひはん]を恐[おそ]れることなく正論[せいろん]を吐[は]いた。",
            "Kare wa hihan o osoreru koto naku seiron o haita.",
            mt("Unfazed by criticism, he voiced a sound argument.", "أطلق رأياً صائباً دون أن يخشى النقد.", "Sans craindre la critique, il parla juste.", "Ohne Kritik zu fürchten, sagte er Wahres.", "Sin temor habló con razón.", "他不惧批评，直言正论。")
        ),
        SentenceOrderItem(
            "so_113", JlptLevel.BEYOND_N1,
            listOf("法の", "理念を", "具現化する", "ことこそ", "急務だ。"),
            "法の理念を具現化することこそ急務だ。", "法[ほう]の理念[りねん]を具現化[ぐげんか]することこそ急務[きゅうむ]だ。",
            "Hō no rinen o gugenka suru koto koso kyūmu da.",
            mt("Embodying the ideal of law is precisely the urgent task.", "تجسيد مُثُل القانون هو بالذات المهمة الملحّة.", "Concrétiser le droit est urgent.", "Rechtsideen umzusetzen ist dringend.", "Materializar la ley es urgente.", "将法律理念具现化正是当务之急。")
        ),
        SentenceOrderItem(
            "so_114", JlptLevel.BEYOND_N1,
            listOf("長年の", "対立は", "対話に", "よって", "収斂した。"),
            "長年の対立は対話によって収斂した。", "長年[ながねん]の対立[たいりつ]は対話[たいわ]によって収斂[しゅうれん]した。",
            "Naganen no tairitsu wa taiwa ni yotte shūren shita.",
            mt("Years of conflict converged through sustained dialogue.", "تلاقت سنوات الصراع عبر الحوار البنّاء.", "Le conflit s'est apaisé par le dialogue.", "Jahrelanger Streit fand im Dialog zusammen.", "El diálogo unió posturas.", "长年的对立经由对话趋于收敛。")
        ),
        SentenceOrderItem(
            "so_115", JlptLevel.BEYOND_N1,
            listOf("歴史の", "教訓を", "顧みる", "ゆとりを", "失うな。"),
            "歴史の教訓を顧みるゆとりを失うな。", "歴史[れきし]の教訓[きょうくん]を顧[かえり]みるゆとりを失[うしな]うな。",
            "Rekishi no kyōkun o kaerimiru yutori o ushinau na.",
            mt("Do not lose the composure to reflect on history's lessons.", "لا تفقد سعة الصدر للتأمل في دروس التاريخ.", "Ne perds pas le recul historique.", "Verliere nicht die Rücksicht auf Geschichte.", "No olvides mirar la historia.", "莫失回顾历史教训的从容。")
        ),
        SentenceOrderItem(
            "so_116", JlptLevel.BEYOND_N1,
            listOf("議論が", "形骸化する", "前に", "刷新を", "図る。"),
            "議論が形骸化する前に刷新を図る。", "議論[ぎろん]が形骸化[けいがいか]する前[まえ]に刷新[さっしん]を図[はか]る。",
            "Giron ga keigaika suru mae ni sasshin o hakaru.",
            mt("We seek renewal before the debate turns hollow.", "نسعى للتجديد قبل أن يغدو النقاش شكلياً.", "Rénover avant que le débat ne se vide.", "Erneuern, bevor die Debatte hohl wird.", "Renovar antes del vacío.", "在讨论流于形式之前谋求革新。")
        ),
        SentenceOrderItem(
            "so_117", JlptLevel.BEYOND_N1,
            listOf("わずかな", "疑念すら", "払拭し", "信頼を", "培う。"),
            "わずかな疑念すら払拭し信頼を培う。", "わずかな疑念[ぎねん]すら払拭[ふっしょく]し信頼[しんらい]を培[つちか]う。",
            "Wazuka na ginen sura fusshoku shi shinrai o tsuchikau.",
            mt("Dispel even slight doubt and cultivate deep trust.", "بدّد أدنى شك واغرس ثقة راسخة.", "Dissiper tout doute et cultiver la confiance.", "Zweifel zerstreuen und Vertrauen pflegen.", "Disipar dudas y crear fe.", "拂拭细微疑念，培植信任。")
        ),
        SentenceOrderItem(
            "so_118", JlptLevel.BEYOND_N1,
            listOf("古今の", "知恵を", "斟酌しつつ", "未来を", "見据える。"),
            "古今の知恵を斟酌しつつ未来を見据える。", "古今[ここん]の知恵[ちえ]を斟酌[しんしゃく]しつつ未来[みらい]を見据[みす]える。",
            "Kokon no chie o shinshaku shitsutsu mirai o misueru.",
            mt("Weighing wisdom past and present, we gaze steadily ahead.", "بمراعاة حكمة الماضي والحاضر نستشرف المستقبل بثبات.", "Évaluer la sagesse et fixer l'avenir.", "Weisheit wägen und Zukunft fixieren.", "Ponderar saber y ver futuro.", "斟酌古今智慧，着眼未来。")
        ),
        SentenceOrderItem(
            "so_119", JlptLevel.BEYOND_N1,
            listOf("新しい", "発見が", "従来の", "定説を", "覆した。"),
            "新しい発見が従来の定説を覆した。", "新[あたら]しい発見[はっけん]が従来[じゅうらい]の定説[ていせつ]を覆[くつがえ]した。",
            "Atarashii hakken ga jūrai no teisetsu o kutsugaeshita.",
            mt("The new discovery overturned the conventional theory.", "قلب الاكتشاف الجديد النظرية السائدة.", "La découverte a renversé le dogme.", "Die Entdeckung widerlegte die Lehre.", "El hallazgo refutó la teoría.", "新发现推翻了既有的成说。")
        ),
        SentenceOrderItem(
            "so_120", JlptLevel.BEYOND_N1,
            listOf("彼女の", "洞察力は", "同僚を", "大きく", "凌駕する。"),
            "彼女の洞察力は同僚を大きく凌駕する。", "彼女[かのじょ]の洞察力[どうさつりょく]は同僚[どうりょう]を大[おお]きく凌駕[りょうが]する。",
            "Kanojo no dōsatsuryoku wa dōryō o ōkiku ryōga suru.",
            mt("Her insight vastly surpasses that of her peers.", "تفوق بصيرتها أقرانها بمراحل كبيرة.", "Sa clairvoyance dépasse ses pairs.", "Ihre Einsicht übertrifft Kollegen weit.", "Su agudeza supera colegas.", "她的洞察力远远凌驾于同僚之上。")
        ),
        SentenceOrderItem(
            "so_121", JlptLevel.BEYOND_N1,
            listOf("表面の", "現象から", "背後の", "要因を", "見極める。"),
            "表面の現象から背後の要因を見極める。", "表面[ひょうめん]の現象[げんしょう]から背後[はいご]の要因[よういん]を見極[みきわ]める。",
            "Hyōmen no genshō kara haigo no yōin o mikiwameru.",
            mt("We discern underlying causes from surface phenomena.", "نستبين العوامل الكامنة من خلال الظواهر.", "Discerner la cause derrière le phénomène.", "Ursachen hinter Erscheinungen erkennen.", "Discernir causas tras hechos.", "从表面现象辨明背后要因。")
        ),
        SentenceOrderItem(
            "so_122", JlptLevel.BEYOND_N1,
            listOf("理想と", "現実の", "乖離を", "静かに", "受け止める。"),
            "理想と現実の乖離を静かに受け止める。", "理想[りそう]と現実[げんじつ]の乖離[かいり]を静[しず]かに受[う]け止[と]める。",
            "Risō to genjitsu no kairi o shizuka ni uketomeru.",
            mt("Calmly accept the divergence between ideal and reality.", "تقبّل الفجوة بين المثالية والواقع بهدوء.", "Accepter l'écart entre idéal et réel.", "Die Kluft ruhig annehmen.", "Aceptar la brecha en calma.", "静心接纳理想与现实的背离。")
        ),
        SentenceOrderItem(
            "so_123", JlptLevel.BEYOND_N1,
            listOf("古典を", "読むことで", "豊かな", "感性を", "涵養する。"),
            "古典を読むことで豊かな感性を涵養する。", "古典[こてん]を読[よ]むことで豊[ゆた]かな感性[かんせい]を涵養[かんよう]する。",
            "Koten o yomu koto de yutaka na kansei o kanyō suru.",
            mt("Reading classics gradually cultivates rich sensibility.", "قراءة الكلاسيكيات تغذّي ذائقة فنية غنية.", "Lire les classiques cultive la sensibilité.", "Klassiker bilden das Gefühl.", "Leer clásicos cultiva gusto.", "通过阅读古典涵养丰厚感性。")
        ),
        SentenceOrderItem(
            "so_124", JlptLevel.BEYOND_N1,
            listOf("調査の", "末に", "事件の", "原因を", "突き止めた。"),
            "調査の末に事件の原因を突き止めた。", "調査[ちょうさ]の末[すえ]に事件[じけん]の原因[げんいん]を突[つ]き止[と]めた。",
            "Chōsa no sue ni jiken no gen'in o tsukitometa.",
            mt("After inquiry, we pinpointed the cause of the incident.", "بعد التحقيق حددنا سبب الحادثة بدقة.", "L'enquête révéla la cause.", "Nach Prüfung fanden wir den Grund.", "Tras indagar hallamos causa.", "经调查终于查明了事件原因。")
        ),
        SentenceOrderItem(
            "so_125", JlptLevel.BEYOND_N1,
            listOf("その", "説の", "妥当性を", "精密に", "闡明する。"),
            "その説の妥当性を精密に闡明する。", "その説[せつ]の妥当性[だとうせい]を精密[せいみつ]に闡明[せんめい]する。",
            "Sono setsu no datōsei o seimitsu ni senmei suru.",
            mt("We precisely elucidate the validity of that theory.", "نوضح صحة تلك النظرية بدقة متناهية.", "Élucider la validité avec précision.", "Gültigkeit genau erhellen.", "Esclarecer esa tesis.", "精密阐明该学说的妥当性。")
        ),
        SentenceOrderItem(
            "so_126", JlptLevel.BEYOND_N1,
            listOf("伝統の", "技が", "途絶える", "ことを", "深く危惧する。"),
            "伝統の技が途絶えることを深く危惧する。", "伝統[でんとう]の技[わざ]が途絶[とだ]えることを深[ふか]く危惧[きぐ]する。",
            "Dentō no waza ga todaeru koto o fukaku kigu suru.",
            mt("I deeply fear traditional craftsmanship will vanish.", "أخشى بشدة انقطاع الحرفة التقليدية.", "Je crains la perte de cet art.", "Ich fürchte den Verlust der Kunst.", "Temo perder el oficio.", "深切担忧传统技艺中断。")
        ),
        SentenceOrderItem(
            "so_127", JlptLevel.BEYOND_N1,
            listOf("芸術とは", "静寂に", "言葉を", "紡ぐ", "営みだ。"),
            "芸術とは静寂に言葉を紡ぐ営みだ。", "芸術[げいじゅつ]とは静寂[せいじゃく]に言葉[ことば]を紡[つむ]ぐ営[いとな]みだ。",
            "Geijutsu to wa seijaku ni kotoba o tsumugu itonami da.",
            mt("Art is the act of spinning words inside silence.", "الفن هو مسعى غزل الكلمات في رحاب السكينة.", "L'art file les mots dans le silence.", "Kunst spinnt Worte in Stille.", "El arte hila silencio.", "艺术是在静谧中编织言语的活动。")
        ),
        SentenceOrderItem(
            "so_128", JlptLevel.BEYOND_N1,
            listOf("年月が", "過ぎても", "名作の", "輝きは", "褪せない。"),
            "年月が過ぎても名作の輝きは褪せない。", "年月[ねんげつ]が過[す]ぎても名作[めいさく]の輝[かがや]きは褪[あ]せない。",
            "Nengetsu ga sugitemo meisaku no kagayaki wa asenai.",
            mt("Even as years pass, a masterpiece's luster never fades.", "مهما مرّت السنون لا يبهت بريق الروائع.", "L'éclat des chefs-d'œuvre reste.", "Meisterwerke verblassen nicht.", "Las obras maestras no pierden brillo.", "即便岁月流逝，名作光彩亦不褪色。")
        ),
        SentenceOrderItem(
            "so_129", JlptLevel.BEYOND_N1,
            listOf("無垢な", "祈りを", "胸の", "奥底に", "慈しむ。"),
            "無垢な祈りを胸の奥底に慈しむ。", "無垢[むく]な祈[いの]りを胸[むね]の奥底[おくそこ]に慈[いつく]しむ。",
            "Muku na inori o mune no okusoko ni itsukushimu.",
            mt("Cherish a pure prayer deep within one's heart.", "احتضن دعاءً نقياً في أعماق الفؤاد.", "Chérir une prière pure au cœur.", "Reines Gebet tief im Herzen hegen.", "Atesorar una oración pura.", "在心底深处珍藏纯净的祈愿。")
        ),
        SentenceOrderItem(
            "so_130", JlptLevel.BEYOND_N1,
            listOf("個々の", "選択が", "やがて", "時代の", "潮流に帰結する。"),
            "個々の選択がやがて時代の潮流に帰結する。", "個々[ここ]の選択[せんたく]がやがて時代[じだい]の潮流[ちょうりゅう]に帰結[きけつ]する。",
            "Koko no sentaku ga yagate jidai no chōryū ni kiketsu suru.",
            mt("Individual choices eventually culminate in the tide of an era.", "تفضي الاختيارات الفردية في النهاية إلى تيار العصر.", "Les choix forgent le courant de l'époque.", "Einzelne Wahlen formen die Zeit.", "Cada elección crea la corriente.", "个体的选择终将归结为时代的潮流。")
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

    data class ExtendedConjugationEntry(
        val label: String,
        val value: String,
        val note: String
    )

    /**
     * Returns 15 conjugation forms for the Verb Conjugation Explorer:
     * all 12 core ConjugationForm entries plus Desire (〜たい), Honorific (お〜になる), and Humble (お〜する).
     */
    fun extended15Forms(verb: ConjugationVerb): List<ExtendedConjugationEntry> {
        val core = ConjugationForm.entries.map { form ->
            val res = conjugate(verb, form)
            ExtendedConjugationEntry(form.labelEn, res.value, "${res.reading} · ${res.romaji}")
        }
        val masuStem = conjugate(verb, ConjugationForm.MASU).value.removeSuffix("ます")
        val desire = "${masuStem}たい"
        val honorific = when (verb.dictionary) {
            "する" -> "なさる"
            "来る" -> "いらっしゃる"
            "食べる", "飲む" -> "召し上がる"
            "見る" -> "ご覧になる"
            "行く" -> "いらっしゃる"
            "言う" -> "おっしゃる"
            else -> "お${masuStem}になる"
        }
        val humble = when (verb.dictionary) {
            "する" -> "いたす"
            "来る", "行く" -> "参る"
            "食べる", "飲む" -> "いただく"
            "見る" -> "拝見する"
            "言う" -> "申す"
            else -> "お${masuStem}する"
        }
        return core + listOf(
            ExtendedConjugationEntry("Desire (〜たい)", desire, "Want to do"),
            ExtendedConjugationEntry("Honorific (尊敬語)", honorific, "Respectful form"),
            ExtendedConjugationEntry("Humble (謙譲語)", humble, "Humble form")
        )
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
