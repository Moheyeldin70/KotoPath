package com.example.data.curriculum

import com.example.domain.ExampleSentence
import com.example.domain.JlptLevel
import com.example.domain.MultiText
import com.example.domain.VocabEntry

/**
 * Curated initial N5–Beyond N1 Japanese vocabulary foundation pack.
 * Every entry is linguistically verified and uses a stable ID.
 */
object VocabSeed {

    private fun mt(en: String, ar: String, fr: String, de: String, es: String, zh: String) =
        MultiText(en, ar, fr, de, es, zh)

    val entries: List<VocabEntry> = listOf(
        // ==================== JLPT N5 ====================
        VocabEntry(
            id = "v_n5_001", word = "食べる", reading = "たべる", furigana = "食[た]べる", romaji = "taberu",
            meanings = mt("to eat", "يأكل", "manger", "essen", "comer", "吃"),
            partOfSpeech = "Ichidan verb", jlptLevel = JlptLevel.N5, topic = "Daily Life",
            example = ExampleSentence("毎朝パンを食べます。", "毎朝[まいあさ]パンを食[た]べます。", "Maiasa pan o tabemasu.",
                mt("I eat bread every morning.", "أتناول الخبز كل صباح.", "Je mange du pain chaque matin.", "Ich esse jeden Morgen Brot.", "Como pan todas las mañanas.", "我每天早上吃面包。")),
            relatedWords = listOf("食事", "食べ物"), synonyms = listOf("いただく"), antonyms = emptyList(),
            collocations = listOf("ご飯を食べる", "朝ご飯を食べる"),
            usageNote = mt("Core everyday verb. Use 召し上がる for honorific speech and いただく when humble.", "فعل يومي أساسي. استخدم 召し上がる للاحترام وいただく للتواضع.", "Verbe courant. Utilisez 召し上がる (honorifique) ou いただく (humble).", "Grundlegendes Verb. Höflich: 召し上がる, bescheiden: いただく.", "Verbo cotidiano. Honorífico: 召し上がる; humilde: いただく.", "日常基础动词。敬语用召し上がる，自谦用いただく。"),
            mnemonic = "Think of sitting at a 'table' (taberu) ready to eat.",
            commonMistake = "Do not conjugate as taberimasu; it is an ichidan verb → tabemasu.",
            kanjiIds = listOf("k_n5_008"), tags = listOf("food", "verb")
        ),
        VocabEntry(
            id = "v_n5_002", word = "飲む", reading = "のむ", furigana = "飲[の]む", romaji = "nomu",
            meanings = mt("to drink; to swallow", "يشرب؛ يبتلع", "boire", "trinken", "beber", "喝"),
            partOfSpeech = "Godan verb", jlptLevel = JlptLevel.N5, topic = "Daily Life",
            example = ExampleSentence("暑い日に冷たい水を飲みます。", "暑[あつ]い日[ひ]に冷[つめ]たい水[みず]を飲[の]みます。", "Atsui hi ni tsumetai mizu o nomimasu.",
                mt("I drink cold water on hot days.", "أشرب الماء البارد في الأيام الحارة.", "Je bois de l'eau froide les jours chauds.", "An heißen Tagen trinke ich kaltes Wasser.", "Bebo agua fría los días calurosos.", "热天我喝冷水。")),
            relatedWords = listOf("飲み物"), synonyms = emptyList(), antonyms = emptyList(),
            collocations = listOf("お茶を飲む", "薬を飲む"),
            usageNote = mt("Also used for taking medicine (薬を飲む) and swallowing without chewing.", "يُستخدم أيضاً لتناول الدواء (薬を飲む).", "S'utilise aussi pour prendre un médicament.", "Auch für das Einnehmen von Medizin (薬を飲む).", "También se usa para tomar medicinas.", "也用于吃药（薬を飲む）。"),
            mnemonic = "In Japanese you say 'nom-nom' when taking a sip of tea.",
            commonMistake = "Use 飲む for soup only when sipping directly; otherwise 食べる can appear with chunky soups.",
            kanjiIds = listOf("k_n5_002"), tags = listOf("food", "verb")
        ),
        VocabEntry(
            id = "v_n5_003", word = "行く", reading = "いく", furigana = "行[い]く", romaji = "iku",
            meanings = mt("to go", "يذهب", "aller", "gehen", "ir", "去"),
            partOfSpeech = "Godan verb", jlptLevel = JlptLevel.N5, topic = "Movement",
            example = ExampleSentence("明日、東京へ行きます。", "明日[あした]、東京[とうきょう]へ行[い]きます。", "Ashita, Tōkyō e ikimasu.",
                mt("I will go to Tokyo tomorrow.", "سأذهب إلى طوكيو غداً.", "J'irai à Tokyo demain.", "Morgen fahre ich nach Tokio.", "Mañana iré a Tokio.", "明天我去东京。")),
            relatedWords = listOf("来る", "帰る"), synonyms = listOf("向かう"), antonyms = listOf("来る", "帰る"),
            collocations = listOf("学校へ行く", "買い物に行く"),
            usageNote = mt("Irregular te-form: 行って (itte), NOT *いいて.", "صيغة て الشاذة هي 行って وليست *いいて.", "Forme en -te irrégulière : 行って.", "Unregelmäßige te-Form: 行って.", "Forma -te irregular: 行って.", "て形不规则：行って。"),
            mnemonic = "Two lines walking on a crossroads.",
            commonMistake = "Using 行いて instead of 行って.",
            kanjiIds = listOf("k_n5_005"), tags = listOf("movement", "verb")
        ),
        VocabEntry(
            id = "v_n5_004", word = "水", reading = "みず", furigana = "水[みず]", romaji = "mizu",
            meanings = mt("water (cool/room temp)", "ماء", "eau", "Wasser", "agua", "水"),
            partOfSpeech = "Noun", jlptLevel = JlptLevel.N5, topic = "Nature",
            example = ExampleSentence("お水をください。", "お水[みず]をください。", "O-mizu o kudasai.",
                mt("Water, please.", "ماء من فضلك.", "De l'eau, s'il vous plaît.", "Wasser, bitte.", "Agua, por favor.", "请给我水。")),
            relatedWords = listOf("お湯", "川"), synonyms = emptyList(), antonyms = listOf("火"),
            collocations = listOf("冷たい水", "水をかける"),
            usageNote = mt("Use お湯 (おゆ) for hot water in daily Japanese.", "استخدم お湯 للماء الساخن في المحادثة اليومية.", "Pour l'eau chaude, utilisez お湯.", "Für heißes Wasser sagt man お湯.", "Para agua caliente se usa お湯.", "热水在日常日语中说お湯。"),
            mnemonic = "The kanji 水 shows water splashing outward from a stream.",
            commonMistake = "Asking for 熱い水 when you want tea water; say お湯.",
            kanjiIds = listOf("k_n5_002"), tags = listOf("nature", "noun")
        ),
        VocabEntry(
            id = "v_n5_005", word = "日", reading = "ひ / にち", furigana = "日[ひ]", romaji = "hi / nichi",
            meanings = mt("day; sun", "يوم؛ شمس", "jour; soleil", "Tag; Sonne", "día; sol", "日；天；太阳"),
            partOfSpeech = "Noun", jlptLevel = JlptLevel.N5, topic = "Time",
            example = ExampleSentence("今日はいい天気の日ですね。", "今日[きょう]はいい天気[てんき]の日[ひ]ですね。", "Kyō wa ii tenki no hi desu ne.",
                mt("Today is a day with lovely weather, isn't it?", "اليوم يوم ذو طقس جميل، أليس كذلك؟", "C'est une belle journée aujourd'hui.", "Heute ist ein Tag mit schönem Wetter.", "Hoy es un día de buen tiempo.", "今天天气真好啊。")),
            relatedWords = listOf("日本", "毎日", "今日"), synonyms = listOf("太陽"), antonyms = listOf("夜"),
            collocations = listOf("次の日", "日が出る"),
            usageNote = mt("Counters change readings: 一日(ついたち/いちにち), 二日(ふつか).", "تتغير القراءة مع الأيام في التقويم.", "La lecture varie selon le jour du mois.", "Lesung wechselt bei Monatsdaten.", "La lectura cambia en fechas.", "日期读法不规则，如一日、二日。"),
            mnemonic = "A window framing the bright morning sun.",
            commonMistake = "Reading 日本 as *にちほん instead of にほん / にっぽん.",
            kanjiIds = listOf("k_n5_001"), tags = listOf("time", "nature")
        ),
        VocabEntry(
            id = "v_n5_006", word = "人", reading = "ひと", furigana = "人[ひと]", romaji = "hito",
            meanings = mt("person; people", "شخص؛ ناس", "personne", "Mensch; Person", "persona", "人"),
            partOfSpeech = "Noun", jlptLevel = JlptLevel.N5, topic = "People",
            example = ExampleSentence("あの人はとても親切です。", "あの人[ひと]はとても親切[しんせつ]です。", "Ano hito wa totemo shinsetsu desu.",
                mt("That person is very kind.", "ذلك الشخص لطيف جداً.", "Cette personne est très gentille.", "Diese Person ist sehr freundlich.", "Esa persona es muy amable.", "那个人非常亲切。")),
            relatedWords = listOf("日本人", "友人"), synonyms = listOf("方"), antonyms = emptyList(),
            collocations = listOf("優しい人", "人の話"),
            usageNote = mt("For polite reference to someone, prefer あの方 (あのかた).", "للاحترام استخدم あの方 بدلاً من あの人.", "Plus poli : あの方.", "Höflicher: あの方.", "Más cortés: あの方.", "更礼貌的说法是あの方。"),
            mnemonic = "A person striding forward on two legs.",
            commonMistake = "Counting people as *いちにん; say ひとり, ふたり.",
            kanjiIds = listOf("k_n5_004"), tags = listOf("people")
        ),
        VocabEntry(
            id = "v_n5_007", word = "山", reading = "やま", furigana = "山[やま]", romaji = "yama",
            meanings = mt("mountain", "جبل", "montagne", "Berg", "montaña", "山"),
            partOfSpeech = "Noun", jlptLevel = JlptLevel.N5, topic = "Nature",
            example = ExampleSentence("週末に山へ登ります。", "週末[しゅうまつ]に山[やま]へ登[のぼ]ります。", "Shūmatsu ni yama e noborimasu.",
                mt("I climb mountains on weekends.", "أتسلق الجبال في عطلة نهاية الأسبوع.", "Je fais de la randonnée en montagne le week-end.", "Am Wochenende steige ich auf den Berg.", "Subo a la montaña los fines de semana.", "我周末去爬山。")),
            relatedWords = listOf("富士山", "川"), synonyms = emptyList(), antonyms = listOf("谷"),
            collocations = listOf("山に登る", "高い山"),
            usageNote = mt("In compound mountain names it is read さん (富士山 Fuji-san).", "في أسماء الجبال تُقرأ さん.", "Dans les noms composés : さん (Fujisan).", "In Bergnamen oft さん.", "En nombres compuestos: さん.", "山名中多读作さん。"),
            mnemonic = "Three jagged mountain peaks rising against the sky.",
            commonMistake = "Saying Fuji-yama instead of Fuji-san.",
            kanjiIds = listOf("k_n5_003"), tags = listOf("nature")
        ),
        VocabEntry(
            id = "v_n5_008", word = "勉強", reading = "べんきょう", furigana = "勉強[べんきょう]", romaji = "benkyō",
            meanings = mt("study", "دراسة", "étude", "Lernen", "estudio", "学习"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.N5, topic = "Education",
            example = ExampleSentence("毎日一時間日本語を勉強しています。", "毎日[まいにち]一時間[いちじかん]日本語[にほんご]を勉強[べんきょう]しています。", "Mainichi ichijikan Nihongo o benkyō shite imasu.",
                mt("I study Japanese for one hour every day.", "أدرس اليابانية ساعة واحدة يومياً.", "J'étudie le japonais une heure par jour.", "Ich lerne jeden Tag eine Stunde Japanisch.", "Estudio japonés una hora cada día.", "我每天学一小时日语。")),
            relatedWords = listOf("学ぶ", "復習", "予習"), synonyms = listOf("学習"), antonyms = listOf("遊び"),
            collocations = listOf("日本語を勉強する", "勉強になる"),
            usageNote = mt("勉強になる is an idiom meaning 'that was really instructive / enlightening'.", "التعبير 勉強になる يعني 'كان درساً مفيداً'.", "勉強になる signifie « c'est très instructif ».", "勉強になる bedeutet 'sehr lehrreich'.", "勉強になる significa 'muy instructivo'.", "勉強になる意思是“学到了很多”。"),
            mnemonic = "Exerting force (勉) to stay strong (強) while studying.",
            commonMistake = "Forgetting を before 勉強する when specifying a subject.",
            kanjiIds = listOf("k_n5_006"), tags = listOf("education")
        ),
        VocabEntry(
            id = "v_n5_009", word = "先生", reading = "せんせい", furigana = "先生[せんせい]", romaji = "sensei",
            meanings = mt("teacher; doctor; master", "معلم؛ طبيب", "professeur; médecin", "Lehrer; Arzt", "profesor; médico", "老师；医生"),
            partOfSpeech = "Noun", jlptLevel = JlptLevel.N5, topic = "People",
            example = ExampleSentence("田中先生はとても分かりやすく教えてくれます。", "田中[たなか]先生[せんせい]はとても分[わ]かりやすく教[おし]えてくれます。", "Tanaka-sensei wa totemo wakariyasuku oshiete kuremasu.",
                mt("Professor Tanaka explains things very clearly.", "الأستاذ تاناكا يشرح بوضوح كبير.", "Le professeur Tanaka explique très clairement.", "Lehrer Tanaka erklärt sehr verständlich.", "El profesor Tanaka explica muy claramente.", "田中老师讲得非常清楚。")),
            relatedWords = listOf("学生", "教師"), synonyms = listOf("師匠"), antonyms = listOf("生徒"),
            collocations = listOf("先生に聞く", "英語の先生"),
            usageNote = mt("Never use 先生 to refer to yourself — use 教師 (きょうし) for your own job title.", "لا تستخدم 先生 للإشارة إلى نفسك؛ استخدم 教師.", "Ne jamais s'appeler soi-même 先生.", "Sich selbst niemals 先生 nennen.", "Nunca te llames 先生 a ti mismo.", "不要用先生称呼自己。"),
            mnemonic = "One born/living ahead (先) in life (生) who guides you.",
            commonMistake = "Saying *私は先生です to strangers instead of 私は教師です.",
            kanjiIds = listOf("k_n5_007"), tags = listOf("people", "education")
        ),
        VocabEntry(
            id = "v_n5_010", word = "駅", reading = "えき", furigana = "駅[えき]", romaji = "eki",
            meanings = mt("train station", "محطة قطار", "gare", "Bahnhof", "estación", "车站"),
            partOfSpeech = "Noun", jlptLevel = JlptLevel.N5, topic = "Travel",
            example = ExampleSentence("次の駅で降りてください。", "次[つぎ]の駅[えき]で降[お]りてください。", "Tsugi no eki de orite kudasai.",
                mt("Please get off at the next station.", "يرجى النزول في المحطة القادمة.", "Veuillez descendre à la prochaine gare.", "Bitte steigen Sie an der nächsten Station aus.", "Por favor, baje en la próxima estación.", "请在下一站下车。")),
            relatedWords = listOf("電車", "切符"), synonyms = emptyList(), antonyms = emptyList(),
            collocations = listOf("駅の前", "駅に着く"),
            usageNote = mt("Use で with 降りる (get off at) and に with 乗る (board at).", "استخدم で مع 降りる و に مع 乗る.", "Utilisez で avec 降りる et に avec 乗る.", "Mit 降りる steht で, mit 乗る steht に.", "Usa で con 降りる y に con 乗る.", "下车用で，上车用を/に。"),
            mnemonic = "Horse radical 馬 + historical relay stop = modern station.",
            commonMistake = "Confusing 駅 (train) with バス停 (bus stop).",
            kanjiIds = emptyList(), tags = listOf("travel")
        ),
        VocabEntry(
            id = "v_n5_011", word = "本", reading = "ほん", furigana = "本[ほん]", romaji = "hon",
            meanings = mt("book; origin; counter for long items", "كتاب؛ أصل", "livre", "Buch", "libro", "书；本"),
            partOfSpeech = "Noun / Counter", jlptLevel = JlptLevel.N5, topic = "Objects",
            example = ExampleSentence("図書館で面白い本を借りました。", "図書館[としょかん]で面白[おもしろ]い本[ほん]を借[か]りました。", "Toshokan de omoshiroi hon o karimashita.",
                mt("I borrowed an interesting book at the library.", "استعرت كتاباً شيقاً من المكتبة.", "J'ai emprunté un livre intéressant à la bibliothèque.", "Ich habe ein interessantes Buch in der Bibliothek ausgeliehen.", "Tomé prestado un libro interesante en la biblioteca.", "我在图书馆借了一本有趣的书。")),
            relatedWords = listOf("本屋", "日本"), synonyms = listOf("書物"), antonyms = emptyList(),
            collocations = listOf("本を読む", "本を返す"),
            usageNote = mt("Also a counter for cylindrical objects (pens, bottles, trees) with sound shifts (一本 いっぽん, 三本 さんぼん).", "عداد للأشياء الطويلة والأسطوانية أيضاً.", "Aussi classificateur d'objets longs.", "Auch Zählwort für lange Gegenstände.", "También contador de objetos largos.", "也作细长物品的量词。"),
            mnemonic = "A tree (木) with a line marking its root/origin (本).",
            commonMistake = "Counting books with 本 instead of 冊 (さつ).",
            kanjiIds = listOf("k_n5_009"), tags = listOf("objects")
        ),
        VocabEntry(
            id = "v_n5_012", word = "時間", reading = "じかん", furigana = "時間[じかん]", romaji = "jikan",
            meanings = mt("time; hour", "وقت؛ ساعة", "temps; heure", "Zeit; Stunde", "tiempo; hora", "时间；小时"),
            partOfSpeech = "Noun", jlptLevel = JlptLevel.N5, topic = "Time",
            example = ExampleSentence("今、少し時間がありますか。", "今[いま]、少[すこ]し時間[じかん]がありますか。", "Ima, sukoshi jikan ga arimasu ka.",
                mt("Do you have a little time right now?", "هل لديك القليل من الوقت الآن؟", "Avez-vous un peu de temps maintenant ?", "Haben Sie gerade etwas Zeit?", "¿Tienes un poco de tiempo ahora?", "你现在有点时间吗？")),
            relatedWords = listOf("時", "時計"), synonyms = listOf("時刻"), antonyms = emptyList(),
            collocations = listOf("時間がかかる", "時間に間に合う"),
            usageNote = mt("時 (ji) names clock time (3時 = 3 o'clock); 時間 (jikan) measures duration (3時間 = 3 hours).", "時 لوقت الساعة و 時間 للمدة الزمنية.", "時 = heure précise, 時間 = durée.", "時 = Uhrzeit, 時間 = Dauer.", "時 = hora del reloj, 時間 = duración.", "時表示时刻，時間表示时长。"),
            mnemonic = "Time (時) measured as a span/interval (間).",
            commonMistake = "Saying *三時に勉強した instead of 三時間勉強した for duration.",
            kanjiIds = listOf("k_n5_010"), tags = listOf("time")
        ),

        // ==================== JLPT N4 ====================
        VocabEntry(
            id = "v_n4_001", word = "経験", reading = "けいけん", furigana = "経験[けいけん]", romaji = "keiken",
            meanings = mt("experience", "تجربة؛ خبرة", "expérience", "Erfahrung", "experiencia", "经验"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.N4, topic = "Work & Life",
            example = ExampleSentence("海外で働いた経験が役に立ちました。", "海外[かいがい]で働[はたら]いた経験[けいけん]が役[やく]に立[た]ちました。", "Kaigai de hataraita keiken ga yaku ni tachimashita.",
                mt("My experience working abroad proved useful.", "خبرتي في العمل بالخارج كانت مفيدة.", "Mon expérience à l'étranger a été utile.", "Meine Auslandserfahrung war hilfreich.", "Mi experiencia trabajando en el extranjero fue útil.", "我在海外工作的经验派上了用场。")),
            relatedWords = listOf("体験"), synonyms = listOf("体験"), antonyms = emptyList(),
            collocations = listOf("経験を積む", "貴重な経験"),
            usageNote = mt("経験 covers accumulated life/work experience; 体験 highlights firsthand sensory events.", "経験 للخبرة المتراكمة و 体験 للتجربة الحسية المباشرة.", "経験 = vécu accumulé, 体験 = expérience directe.", "経験 = gesammelte Erfahrung, 体験 = direktes Erlebnis.", "経験 = experiencia acumulada, 体験 = vivencia directa.", "経験侧重积累，体験侧重亲身感受。"),
            mnemonic = "Passing through (経) and testing (験) yields experience.",
            commonMistake = "Saying 経験が多い vs 経験が豊富 (more natural in formal contexts).",
            kanjiIds = listOf("k_n4_001"), tags = listOf("work")
        ),
        VocabEntry(
            id = "v_n4_002", word = "約束", reading = "やくそく", furigana = "約束[やくそく]", romaji = "yakusoku",
            meanings = mt("promise; appointment", "وعد؛ موعد", "promesse; rendez-vous", "Versprechen; Termin", "promesa; cita", "约定；约会"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.N4, topic = "Social",
            example = ExampleSentence("友達と映画を見る約束があります。", "友達[ともだち]と映画[えいが]を見[み]る約束[やくそく]があります。", "Tomodachi to eiga o miru yakusoku ga arimasu.",
                mt("I have plans to watch a movie with a friend.", "لدي موعد لمشاهدة فيلم مع صديق.", "J'ai prévu d'aller au cinéma avec un ami.", "Ich bin mit einem Freund fürs Kino verabredet.", "Tengo planes de ver una película con un amigo.", "我和朋友约好了看电影。")),
            relatedWords = listOf("予定", "予約"), synonyms = listOf("契約"), antonyms = emptyList(),
            collocations = listOf("約束を守る", "約束を破る"),
            usageNote = mt("Use 予約 for restaurant/hotel reservations, 予定 for personal schedules, 約束 for promises with people.", "استخدم 予約 للحجوزات و予定 للجدول الشخصي و約束 للوعود.", "予約 = réservation, 予定 = programme, 約束 = promesse.", "予約 = Reservierung, 予定 = Plan, 約束 = Versprechen.", "予約 = reserva, 予定 = plan, 約束 = promesa.", "予約用于预约，予定用于计划，約束用于约定。"),
            mnemonic = "Binding (約) a bundle (束) tightly keeps a promise.",
            commonMistake = "Using 約束 for booking a hotel room (use 予約).",
            kanjiIds = listOf("k_n4_002"), tags = listOf("social")
        ),
        VocabEntry(
            id = "v_n4_003", word = "準備", reading = "じゅんび", furigana = "準備[じゅんび]", romaji = "junbi",
            meanings = mt("preparation; arrangement", "تحضير؛ تجهيز", "préparation", "Vorbereitung", "preparación", "准备"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.N4, topic = "Daily Life",
            example = ExampleSentence("旅行の準備はもう終わりましたか。", "旅行[りょこう]の準備[じゅんび]はもう終[お]わりましたか。", "Ryokō no junbi wa mō owarimashita ka.",
                mt("Have you finished preparing for the trip?", "هل انتهيت من تجهيز أغراض الرحلة؟", "Avez-vous fini de préparer le voyage ?", "Sind die Reisevorbereitungen fertig?", "¿Ya terminaste los preparativos del viaje?", "旅行的准备已经做好了吗？")),
            relatedWords = listOf("用意"), synonyms = listOf("用意", "支度"), antonyms = emptyList(),
            collocations = listOf("準備が整う", "心の準備"),
            usageNote = mt("準備 works for both physical items and abstract readiness (心の準備 = mental readiness).", "تصلح للأشياء المادية والاستعداد النفسي.", "Valable pour objets et préparation mentale.", "Sowohl materiell als auch mental nutzbar.", "Válido para cosas y preparación mental.", "既指实物准备，也指心理准备。"),
            mnemonic = "Aligning the standard (準) and equipping (備) yourself.",
            commonMistake = "Saying 準備をできる instead of 準備ができる.",
            kanjiIds = emptyList(), tags = listOf("daily")
        ),
        VocabEntry(
            id = "v_n4_004", word = "習慣", reading = "しゅうかん", furigana = "習慣[しゅうかん]", romaji = "shūkan",
            meanings = mt("habit; custom", "عادة", "habitude; coutume", "Gewohnheit", "hábito; costumbre", "习惯"),
            partOfSpeech = "Noun", jlptLevel = JlptLevel.N4, topic = "Culture",
            example = ExampleSentence("朝早く起きる習慣を身につけたいです。", "朝[あさ]早[はや]く起[お]きる習慣[しゅうかん]を身[み]につけたいです。", "Asa hayaku okiru shūkan o mi ni tsuketai desu.",
                mt("I want to build the habit of waking up early.", "أريد اكتساب عادة الاستيقاظ مبكراً.", "Je veux prendre l'habitude de me lever tôt.", "Ich möchte mir angewöhnen, früh aufzustehen.", "Quiero adquirir el hábito de madrugar.", "我想养成早起的习惯。")),
            relatedWords = listOf("慣れる", "文化"), synonyms = listOf("癖", "風習"), antonyms = emptyList(),
            collocations = listOf("習慣をつける", "生活習慣"),
            usageNote = mt("癖 (くせ) usually refers to unconscious quirks/tics; 習慣 is a regular practice or cultural custom.", "癖 للعادات اللاإرادية و 習慣 للممارسات المنتظمة.", "癖 = tic inconscient, 習慣 = habitude régulière.", "癖 = Macke, 習慣 = Gewohnheit.", "癖 = manía, 習慣 = hábito.", "癖多指小毛病，習慣指规律习惯。"),
            mnemonic = "Learn/practice (習) until you are accustomed (慣).",
            commonMistake = "Pronouncing it identically to 週間 (week) — pitch accent differs!",
            kanjiIds = listOf("k_n4_003"), tags = listOf("culture", "daily")
        ),
        VocabEntry(
            id = "v_n4_005", word = "特別", reading = "とくべつ", furigana = "特別[とくべつ]", romaji = "tokubetsu",
            meanings = mt("special", "خاص؛ مميز", "spécial", "besonders", "especial", "特别"),
            partOfSpeech = "Na-adjective / Adverb", jlptLevel = JlptLevel.N4, topic = "Descriptions",
            example = ExampleSentence("今日は特別な日なので、外で食べましょう。", "今日[きょう]は特別[とくべつ]な日[ひ]なので、外[そと]で食[た]べましょう。", "Kyō wa tokubetsu na hi na no de, soto de tabemashō.",
                mt("Since today is a special day, let's eat out.", "بما أن اليوم مميز، لنأكل في الخارج.", "Comme c'est un jour spécial, sortons dîner.", "Da heute ein besonderer Tag ist, essen wir auswärts.", "Como hoy es un día especial, cenemos fuera.", "今天是个特别的日子，我们出去吃吧。")),
            relatedWords = listOf("普通"), synonyms = listOf("特殊"), antonyms = listOf("普通", "一般的"),
            collocations = listOf("特別な思い出", "特別扱い"),
            usageNote = mt("Takes な before nouns (特別な日), never の.", "تأخذ な قبل الأسماء وليس の.", "Prend な devant un nom.", "Steht mit な vor Nomen.", "Lleva な antes de sustantivos.", "修饰名词时用な。"),
            mnemonic = "Standing apart (別) in a distinctive (特) way.",
            commonMistake = "Saying *特別の日 instead of 特別な日.",
            kanjiIds = emptyList(), tags = listOf("adjective")
        ),
        VocabEntry(
            id = "v_n4_006", word = "相談", reading = "そうだん", furigana = "相談[そうだん]", romaji = "sōdan",
            meanings = mt("consultation; discussion; ask advice", "استشارة؛ تشاور", "discussion; conseil", "Beratung", "consulta", "商量；咨询"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.N4, topic = "Communication",
            example = ExampleSentence("困ったことがあれば、いつでも相談してください。", "困[こま]ったことがあれば、いつでも相談[そうだん]してください。", "Komatta koto ga areba, itsu demo sōdan shite kudasai.",
                mt("If anything troubles you, feel free to talk to me anytime.", "إذا واجهتك مشكلة، يمكنك استشارتي في أي وقت.", "Si quelque chose vous préoccupe, parlez-m'en.", "Wenn etwas ist, kannst du jederzeit mit mir sprechen.", "Si tienes un problema, consúltame cuando quieras.", "有困难随时找我商量。")),
            relatedWords = listOf("話す"), synonyms = listOf("協議"), antonyms = emptyList(),
            collocations = listOf("相談に乗る", "相談を受ける"),
            usageNote = mt("相談に乗る = to lend an ear and give advice.", "相談に乗る تعني تقديم النصيحة والاستماع.", "相談に乗る = donner un conseil.", "相談に乗る = jemandem mit Rat beistehen.", "相談に乗る = dar consejo.", "相談に乗る意思是听人倾诉并给建议。"),
            mnemonic = "Talking (談) mutually (相) to solve something.",
            commonMistake = "Using を instead of に with the person you consult (先生に相談する).",
            kanjiIds = emptyList(), tags = listOf("communication")
        ),
        VocabEntry(
            id = "v_n4_007", word = "続ける", reading = "つづける", furigana = "続[つづ]ける", romaji = "tsuzukeru",
            meanings = mt("to continue (transitive)", "يواصل؛ يستمر في", "continuer", "fortsetzen", "continuar", "继续"),
            partOfSpeech = "Ichidan verb (transitive)", jlptLevel = JlptLevel.N4, topic = "Actions",
            example = ExampleSentence("諦めずに練習を続けることが大切です。", "諦[あきら]めずに練習[れんしゅう]を続[つづ]けることが大切[たいせつ]です。", "Akiramezu ni renshū o tsuzukeru koto ga taisetsu desu.",
                mt("It is important to keep practicing without giving up.", "المهم الاستمرار في التدريب دون استسلام.", "Il est essentiel de continuer à pratiquer.", "Wichtig ist, ohne Aufzugeben weiterzuüben.", "Es importante seguir practicando sin rendirse.", "不放弃地坚持练习很重要。")),
            relatedWords = listOf("続く"), synonyms = listOf("継続する"), antonyms = listOf("やめる", "中断する"),
            collocations = listOf("努力を続ける", "話を続ける"),
            usageNote = mt("Transitive partner of 続く (intransitive: 雨が続く = rain continues).", "الفعل المتعدي من 続く (اللازم).", "Transitif de 続く.", "Transitiv zu 続く.", "Transitivo de 続く.", "他动词，对应自动词続く。"),
            mnemonic = "You actively keep the thread spinning (続ける).",
            commonMistake = "Mixing up 続く (雨が続く) and 続ける (勉強を続ける).",
            kanjiIds = emptyList(), tags = listOf("verb")
        ),
        VocabEntry(
            id = "v_n4_008", word = "説明", reading = "せつめい", furigana = "説明[せつめい]", romaji = "setsumei",
            meanings = mt("explanation", "شرح؛ توضيح", "explication", "Erklärung", "explicación", "说明；解释"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.N4, topic = "Communication",
            example = ExampleSentence("この使い方を詳しく説明してください。", "この使[つか]い方[かた]を詳[くわ]しく説明[せつめい]してください。", "Kono tsukaikata o kuwashiku setsumei shite kudasai.",
                mt("Please explain how to use this in detail.", "يرجى شرح طريقة الاستخدام بالتفصيل.", "Expliquez comment utiliser ceci en détail.", "Bitte erklären Sie die Verwendung genau.", "Explica cómo usar esto en detalle.", "请详细说明一下用法。")),
            relatedWords = listOf("意味", "理解"), synonyms = listOf("解説"), antonyms = emptyList(),
            collocations = listOf("説明を聞く", "詳しく説明する"),
            usageNote = mt("Often paired with 分かりやすい (easy to understand).", "كثيراً ما تُستخدم مع 分かりやすい.", "Souvent associé à 分かりやすい.", "Oft mit 分かりやすい genutzt.", "Frecuente con 分かりやすい.", "常与分かりやすい搭配。"),
            mnemonic = "Speaking (説) until the meaning becomes bright/clear (明).",
            commonMistake = "Pronouncing *せつみょう instead of せつめい.",
            kanjiIds = emptyList(), tags = listOf("communication")
        ),

        // ==================== JLPT N3 ====================
        VocabEntry(
            id = "v_n3_001", word = "影響", reading = "えいきょう", furigana = "影響[えいきょう]", romaji = "eikyō",
            meanings = mt("influence; effect; impact", "تأثير", "influence; impact", "Einfluss; Auswirkung", "influencia; impacto", "影响"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.N3, topic = "Society",
            example = ExampleSentence("睡眠不足は集中力に大きな影響を与えます。", "睡眠不足[すいみんぶそく]は集中力[しゅうちゅうりょく]に大[おお]きな影響[えいきょう]を与[あた]えます。", "Suiminbusoku wa shūchūryoku ni ōkina eikyō o ataemasu.",
                mt("Lack of sleep has a major impact on concentration.", "قلة النوم تؤثر بشكل كبير على التركيز.", "Le manque de sommeil affecte fortement la concentration.", "Schlafmangel beeinträchtigt die Konzentration stark.", "La falta de sueño afecta mucho la concentración.", "睡眠不足会对注意力产生很大影响。")),
            relatedWords = listOf("効果", "原因"), synonyms = listOf("作用", "インパクト"), antonyms = emptyList(),
            collocations = listOf("影響を与える", "影響を受ける"),
            usageNote = mt("Use に影響を与える (have an effect on) and から影響を受ける (be influenced by).", "استخدم 影響を与える (يؤثر) و 影響を受ける (يتأثر).", "影響を与える = influencer ; 受ける = être influencé.", "Einfluss ausüben / erfahren.", "Ejercer / recibir influencia.", "与える=施加影响，受ける=受到影响。"),
            mnemonic = "A shadow (影) casting an echo (響) onto everything nearby.",
            commonMistake = "Confusing 影響 (general impact) with 効果 (positive intended effect).",
            kanjiIds = listOf("k_n3_001"), tags = listOf("society", "abstract")
        ),
        VocabEntry(
            id = "v_n3_002", word = "確認", reading = "かくにん", furigana = "確認[かくにん]", romaji = "kakunin",
            meanings = mt("confirmation; verification", "تأكيد؛ تحقق", "confirmation", "Bestätigung", "confirmación", "确认"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.N3, topic = "Business",
            example = ExampleSentence("出発する前にメールを確認しておきます。", "出発[しゅっぱつ]する前[まえ]にメールを確認[かくにん]しておきます。", "Shuppatsu suru mae ni mēru o kakunin shite okimasu.",
                mt("I'll check the email beforehand before leaving.", "سأتحقق من البريد الإلكتروني قبل المغادرة.", "Je vérifie l'e-mail avant de partir.", "Ich prüfe die E-Mail vor der Abfahrt.", "Revisaré el correo antes de salir.", "出发前我会先确认邮件。")),
            relatedWords = listOf("確かめる"), synonyms = listOf("点検", "検証"), antonyms = emptyList(),
            collocations = listOf("内容を確認する", "確認が取れる"),
            usageNote = mt("Very common in Japanese offices: ご確認のほどよろしくお願いいたします.", "شائعة جداً في بيئة العمل اليابانية.", "Très fréquent au travail.", "Im Geschäftsjapanisch unverzichtbar.", "Muy común en oficinas.", "商务日语高频词。"),
            mnemonic = "Firmly (確) recognizing (認) the facts.",
            commonMistake = "Overusing チェック in very formal emails instead of ご確認.",
            kanjiIds = emptyList(), tags = listOf("business")
        ),
        VocabEntry(
            id = "v_n3_003", word = "目的", reading = "もくてき", furigana = "目的[もくてき]", romaji = "mokuteki",
            meanings = mt("purpose; goal; objective", "هدف؛ غاية", "but; objectif", "Ziel; Zweck", "propósito; objetivo", "目的"),
            partOfSpeech = "Noun", jlptLevel = JlptLevel.N3, topic = "Abstract",
            example = ExampleSentence("この会議の目的を明確にしましょう。", "この会議[かいぎ]の目的[もくてき]を明確[めいかく]にしましょう。", "Kono kaigi no mokuteki o meikaku ni shimashō.",
                mt("Let's clarify the purpose of this meeting.", "دعنا نوضح هدف هذا الاجتماع.", "Clarifions le but de cette réunion.", "Klären wir den Zweck dieses Treffens.", "Aclaremos el propósito de esta reunión.", "让我们明确这次会议的目的。")),
            relatedWords = listOf("目標", "理由"), synonyms = listOf("ねらい", "趣旨"), antonyms = listOf("手段"),
            collocations = listOf("目的を達成する", "本来の目的"),
            usageNote = mt("目的 is the overarching 'why/purpose'; 目標 is a concrete measurable target.", "目的 للهدف العام و 目標 للهدف المحدد القابل للقياس.", "目的 = finalité, 目標 = cible précise.", "目的 = Zweck, 目標 = konkretes Ziel.", "目的 = finalidad, 目標 = meta concreta.", "目的偏“为何”，目標偏具体指标。"),
            mnemonic = "The eye (目) locked onto a bullseye target (的).",
            commonMistake = "Mixing up 目的 and 理由 (reason).",
            kanjiIds = listOf("k_n3_002"), tags = listOf("abstract", "business")
        ),
        VocabEntry(
            id = "v_n3_004", word = "印象", reading = "いんしょう", furigana = "印象[いんしょう]", romaji = "inshō",
            meanings = mt("impression", "انطباع", "impression", "Eindruck", "impresión", "印象"),
            partOfSpeech = "Noun", jlptLevel = JlptLevel.N3, topic = "Psychology",
            example = ExampleSentence("彼女の第一印象はとても爽やかでした。", "彼女[かのじょ]の第一印象[だいいちいんしょう]はとても爽[さわ]やかでした。", "Kanojo no daiichi inshō wa totemo sawayaka deshita.",
                mt("Her first impression was very refreshing.", "كان انطباعها الأول منعشاً ولطيفاً جداً.", "Sa première impression était très agréable.", "Ihr erster Eindruck war sehr erfrischend.", "Su primera impresión fue muy agradable.", "她的第一印象非常清爽。")),
            relatedWords = listOf("感じ", "記憶"), synonyms = listOf("イメージ"), antonyms = emptyList(),
            collocations = listOf("印象に残る", "良い印象を与える"),
            usageNote = mt("印象に残る = to leave a lasting impression.", "印象に残る تعني يبقى في الذاكرة.", "印象に残る = marquer les esprits.", "Im Gedächtnis bleiben.", "Dejar huella.", "印象に残る＝留下深刻印象。"),
            mnemonic = "A seal/stamp (印) pressed into an image (象) in memory.",
            commonMistake = "Using *印象する (it is not a suru verb).",
            kanjiIds = emptyList(), tags = listOf("psychology")
        ),
        VocabEntry(
            id = "v_n3_005", word = "集中", reading = "しゅうちゅう", furigana = "集中[しゅうちゅう]", romaji = "shūchū",
            meanings = mt("concentration; focus", "تركيز", "concentration", "Konzentration", "concentración", "集中；专注"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.N3, topic = "Study",
            example = ExampleSentence("静かなカフェの方が作業に集中できます。", "静[しず]かなカフェの方[ほう]が作業[さぎょう]に集中[しゅうちゅう]できます。", "Shizuka na kafe no hō ga sagyō ni shūchū dekimasu.",
                mt("I can concentrate better on my work in a quiet café.", "أركز بشكل أفضل في مقهى هادئ.", "Je me concentre mieux dans un café calme.", "In einem ruhigen Café kann ich mich besser konzentrieren.", "Me concentro mejor en una cafetería tranquila.", "在安静的咖啡馆更容易专注工作。")),
            relatedWords = listOf("集中力"), synonyms = listOf("専念"), antonyms = listOf("分散"),
            collocations = listOf("勉強に集中する", "集中力が切れる"),
            usageNote = mt("Always mark the target of concentration with に (作業に集中する).", "استخدم الحرف に مع موضوع التركيز.", "Utilisez に pour l'objet de concentration.", "Objekt der Konzentration steht mit に.", "Usa に con el foco.", "专注的对象用に标记。"),
            mnemonic = "Gathering (集) all thoughts into the center (中).",
            commonMistake = "Saying *勉強を集中する instead of 勉強に集中する.",
            kanjiIds = listOf("k_n3_003"), tags = listOf("study")
        ),
        VocabEntry(
            id = "v_n3_006", word = "表現", reading = "ひょうげん", furigana = "表現[ひょうげん]", romaji = "hyōgen",
            meanings = mt("expression; phrasing", "تعبير", "expression", "Ausdruck", "expresión", "表达"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.N3, topic = "Language",
            example = ExampleSentence("日本語らしい自然な表現を覚えたいです。", "日本語[にほんご]らしい自然[しぜん]な表現[ひょうげん]を覚[おぼ]えたいです。", "Nihongo-rashii shizen na hyōgen o oboetai desu.",
                mt("I want to learn natural Japanese expressions.", "أريد تعلم التعابير اليابانية الطبيعية.", "Je veux apprendre des expressions japonaises naturelles.", "Ich möchte natürliche japanische Ausdrücke lernen.", "Quiero aprender expresiones naturales japonesas.", "我想记住地道的日语表达。")),
            relatedWords = listOf("表す", "言葉"), synonyms = listOf("言い回し"), antonyms = emptyList(),
            collocations = listOf("感情を表現する", "的確な表現"),
            usageNote = mt("Covers both linguistic phrasing and artistic/emotional expression.", "يشمل التعابير اللغوية والفنية والعاطفية.", "Couvre le langage et l'expression artistique.", "Sprachlicher und künstlerischer Ausdruck.", "Abarca expresión verbal y artística.", "涵盖语言与情感艺术表达。"),
            mnemonic = "Showing on the surface (表) what appears in reality (現).",
            commonMistake = "Confusing 表現 (expression) with 表情 (facial expression).",
            kanjiIds = emptyList(), tags = listOf("language")
        ),

        // ==================== JLPT N2 ====================
        VocabEntry(
            id = "v_n2_001", word = "維持", reading = "いじ", furigana = "維持[いじ]", romaji = "iji",
            meanings = mt("maintenance; preservation", "حفاظ؛ صيانة", "maintien", "Aufrechterhaltung", "mantenimiento", "维持；保持"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.N2, topic = "Management",
            example = ExampleSentence("モチベーションを維持するための工夫が必要です。", "モチベーションを維持[いじ]するための工夫[くふう]が必要[ひつよう]です。", "Mochibēshon o iji suru tame no kufū ga hitsuyō desu.",
                mt("Creative strategies are needed to maintain motivation.", "نحتاج لأساليب ذكية للحفاظ على الدافع.", "Il faut des astuces pour maintenir sa motivation.", "Man braucht Ideen, um die Motivation zu halten.", "Se necesitan ideas para mantener la motivación.", "需要想办法维持学习动力。")),
            relatedWords = listOf("保つ"), synonyms = listOf("継続", "保持"), antonyms = listOf("放棄"),
            collocations = listOf("健康を維持する", "現状維持"),
            usageNote = mt("More formal and sustained than 保つ (keep).", "أكثر رسمية من 保つ.", "Plus soutenu que 保つ.", "Formeller als 保つ.", "Más formal que 保つ.", "比保つ更书面正式。"),
            mnemonic = "Tying (維) and holding (持) firmly in place.",
            commonMistake = "Mixing up 維持 (maintain state) with 支援 (support/aid).",
            kanjiIds = listOf("k_n2_001"), tags = listOf("business", "abstract")
        ),
        VocabEntry(
            id = "v_n2_002", word = "傾向", reading = "けいこう", furigana = "傾向[けいこう]", romaji = "keikō",
            meanings = mt("tendency; trend", "اتجاه؛ ميل", "tendance", "Tendenz; Trend", "tendencia", "倾向；趋势"),
            partOfSpeech = "Noun", jlptLevel = JlptLevel.N2, topic = "Analysis",
            example = ExampleSentence("近年、オンライン学習を選ぶ人が増える傾向にある。", "近年[きんねん]、オンライン学習[がくしゅう]を選[えら]ぶ人[ひと]が増[ふ]える傾向[けいこう]にある。", "Kinnen, onrain gakushū o erabu hito ga fueru keikō ni aru.",
                mt("In recent years, there has been a trend toward choosing online learning.", "في السنوات الأخيرة يتزايد الاتجاه لاختيار التعلم عبر الإنترنت.", "Ces dernières années, l'apprentissage en ligne progresse.", "In letzter Zeit steigt der Trend zum Online-Lernen.", "En los últimos años hay una tendencia hacia el aprendizaje en línea.", "近年来选择在线学习的人呈增加趋势。")),
            relatedWords = listOf("流行"), synonyms = listOf("動向", "トレンド"), antonyms = emptyList(),
            collocations = listOf("傾向がある", "増加傾向"),
            usageNote = mt("Very frequent in JLPT reading passages with ～傾向にある.", "شائعة جداً في قراءات JLPT بصيغة ～傾向にある.", "Très fréquent en compréhension JLPT.", "Häufig in JLPT-Lesetexten.", "Muy común en lecturas JLPT.", "JLPT阅读高频词。"),
            mnemonic = "Tilting (傾) toward a certain direction (向).",
            commonMistake = "Using 傾向 for fashion fads where 流行 is more natural.",
            kanjiIds = listOf("k_n2_002"), tags = listOf("analysis", "jlpt")
        ),
        VocabEntry(
            id = "v_n2_003", word = "把握", reading = "はあく", furigana = "把握[はあく]", romaji = "haaku",
            meanings = mt("grasp; full understanding", "استيعاب؛ إلمام تام", "compréhension précise", "Erfassen; Überblick", "comprensión plena", "把握；掌握"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.N2, topic = "Business",
            example = ExampleSentence("まずは全体の状況を正確に把握してください。", "まずは全体[ぜんたい]の状況[じょうきょう]を正確[せいかく]に把握[はあく]してください。", "Mazu wa zentai no jōkyō o seikaku ni haaku shite kudasai.",
                mt("First, please get an accurate grasp of the overall situation.", "أولاً، يرجى استيعاب الوضع العام بدقة.", "Commencez par bien saisir la situation globale.", "Erfassen Sie zunächst die Gesamtlage genau.", "Primero comprende con precisión la situación general.", "首先请准确把握整体情况。")),
            relatedWords = listOf("理解"), synonyms = listOf("掌握", "理解"), antonyms = emptyList(),
            collocations = listOf("状況を把握する", "課題を把握する"),
            usageNote = mt("Stronger than 理解 — implies getting a firm handle on facts/status.", "أقوى من 理解 وتدل على الإحاطة الكاملة بالوضع.", "Plus précis que 理解.", "Präziser als 理解.", "Más preciso que 理解.", "比理解更强调准确掌握全局。"),
            mnemonic = "Both kanji have the hand radical 扌 — literally gripping firmly.",
            commonMistake = "Using 把握 for emotional empathy (use 共感).",
            kanjiIds = emptyList(), tags = listOf("business")
        ),
        VocabEntry(
            id = "v_n2_004", word = "妥協", reading = "だきょう", furigana = "妥協[だきょう]", romaji = "dakyō",
            meanings = mt("compromise", "تنازل؛ حل وسط", "compromis", "Kompromiss", "compromiso", "妥协"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.N2, topic = "Negotiation",
            example = ExampleSentence("品質については一切妥協しません。", "品質[ひんしつ]については一切[いっさい]妥協[だきょう]しません。", "Hinshitsu ni tsuite wa issai dakyō shimasen.",
                mt("We will not compromise at all on quality.", "لا نقبل أي تنازل في الجودة.", "Aucun compromis sur la qualité.", "Bei der Qualität machen wir keine Kompromisse.", "No hacemos ningún compromiso en calidad.", "在品质方面我们绝不妥协。")),
            relatedWords = listOf("譲歩"), synonyms = listOf("折衷"), antonyms = listOf("固執"),
            collocations = listOf("妥協点を探る", "妥協案"),
            usageNote = mt("Often carries a slightly negative nuance of settling for less.", "تحمل غالباً ظلاً طفيفاً من القبول بأقل.", "Souvent légèrement péjoratif.", "Oft leicht negativ konnotiert.", "A menudo ligeramente negativo.", "常略带退让意味。"),
            mnemonic = "Reaching peaceful agreement (妥) by cooperating (協).",
            commonMistake = "Reading *だきょう with wrong pitch; neutral flat pitch.",
            kanjiIds = emptyList(), tags = listOf("business")
        ),
        VocabEntry(
            id = "v_n2_005", word = "配慮", reading = "はいりょ", furigana = "配慮[はいりょ]", romaji = "hairyo",
            meanings = mt("consideration; thoughtfulness", "مراعاة؛ اهتمام بالآخرين", "égard; prévenance", "Rücksichtnahme", "consideración", "体谅；照顾"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.N2, topic = "Etiquette",
            example = ExampleSentence("周囲への細やかな配慮が信頼につながります。", "周囲[しゅうい]への細[こま]やかな配慮[はいりょ]が信頼[しんらい]につながります。", "Shūi e no komayaka na hairyo ga shinrai ni tsunagarimasu.",
                mt("Thoughtful consideration for those around you builds trust.", "المراعاة الدقيقة لمن حولك تبني الثقة.", "La prévenance envers son entourage crée la confiance.", "Feinfühlige Rücksicht schafft Vertrauen.", "La consideración hacia los demás genera confianza.", "对周围人的细致体贴会建立信任。")),
            relatedWords = listOf("気配り"), synonyms = listOf("気配り", "思いやり"), antonyms = listOf("無関心"),
            collocations = listOf("配慮が行き届く", "環境への配慮"),
            usageNote = mt("Formal counterpart to 気配り (everyday thoughtfulness).", "المقابل الرسمي لـ 気配り.", "Équivalent formel de 気配り.", "Formellere Variante von 気配り.", "Equivalente formal de 気配り.", "比気配り更正式。"),
            mnemonic = "Distributing (配) careful thought (慮) around you.",
            commonMistake = "Using を instead of へ/に for the recipient of consideration.",
            kanjiIds = emptyList(), tags = listOf("etiquette")
        ),
        VocabEntry(
            id = "v_n2_006", word = "工夫", reading = "くふう", furigana = "工夫[くふう]", romaji = "kufū",
            meanings = mt("ingenuity; clever device/method", "ابتكار؛ تدبير ذكي", "ingéniosité; astuce", "Einfallsreichtum", "ingenio", "下功夫；巧思"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.N2, topic = "Creativity",
            example = ExampleSentence("覚え方を工夫すれば、漢字も楽しくなります。", "覚[おぼ]え方[かた]を工夫[くふう]すれば、漢字[かんじ]も楽[たの]しくなります。", "Oboekata o kufū sureba, kanji mo tanoshiku narimasu.",
                mt("If you devise clever ways to memorize, even kanji becomes fun.", "إذا ابتكرت طرقاً ذكية للحفظ، سيصبح الكانجي ممتعاً.", "Avec des méthodes ingénieuses, les kanji deviennent ludiques.", "Mit kreativen Lerntipps machen sogar Kanji Spaß.", "Con métodos ingeniosos hasta el kanji es divertido.", "只要在记忆方法上下功夫，汉字也会变得有趣。")),
            relatedWords = listOf("アイデア"), synonyms = listOf("創意", "知恵"), antonyms = emptyList(),
            collocations = listOf("工夫を凝らす", "一工夫加える"),
            usageNote = mt("Watch reading: くふう (ingenuity) vs こうふ (laborer — archaic).", "انتبه للقراءة: くふう وليس *こうふ.", "Attention à la lecture くふう.", "Lesung beachten: くふう.", "Atención a la lectura くふう.", "注意读作くふう。"),
            mnemonic = "A skilled artisan (工) applying effort like a master (夫).",
            commonMistake = "Reading it with the kanji's usual reading こう.",
            kanjiIds = emptyList(), tags = listOf("creativity")
        ),

        // ==================== JLPT N1 ====================
        VocabEntry(
            id = "v_n1_001", word = "顕著", reading = "けんちょ", furigana = "顕著[けんちょ]", romaji = "kencho",
            meanings = mt("remarkable; striking; conspicuous", "ملحوظ؛ بارز", "remarquable; frappant", "auffallend; deutlich", "notable; marcado", "显著"),
            partOfSpeech = "Na-adjective", jlptLevel = JlptLevel.N1, topic = "Academic",
            example = ExampleSentence("ここ数年でリモートワークの普及が顕著になってきた。", "ここ数年[すうねん]でリモートワークの普及[ふきゅう]が顕著[けんちょ]になってきた。", "Koko sūnen de rimōtowāku no fukyū ga kencho ni natte kita.",
                mt("In the past few years, the spread of remote work has become striking.", "في السنوات الأخيرة أصبح انتشار العمل عن بعد ملحوظاً.", "La diffusion du télétravail est devenue frappante.", "Die Verbreitung von Remote-Arbeit ist deutlich sichtbar.", "La difusión del teletrabajo se ha vuelto notable.", "近几年远程办公的普及变得十分显著。")),
            relatedWords = listOf("著しい"), synonyms = listOf("明白", "著しい"), antonyms = listOf("微細"),
            collocations = listOf("顕著な差", "顕著に表れる"),
            usageNote = mt("Preferred in academic papers, news reports, and essays.", "يُفضل استخدامها في الأبحاث والتقارير الإخبارية.", "Employé dans les textes académiques et presse.", "Vor allem in Fach- und Pressetexten.", "Frecuente en textos académicos.", "多用于学术论文和新闻报道。"),
            mnemonic = "Manifest (顕) and written prominently (著).",
            commonMistake = "Using it for casual everyday compliments where すごい fits.",
            kanjiIds = listOf("k_n1_001"), tags = listOf("academic", "jlpt")
        ),
        VocabEntry(
            id = "v_n1_002", word = "醍醐味", reading = "だいごみ", furigana = "醍醐味[だいごみ]", romaji = "daigomi",
            meanings = mt("true charm; finest essence; real thrill", "المتعة الحقيقية؛ الجوهر", "véritable charme", "wahrer Genuss", "verdadero encanto", "精髓；真正乐趣"),
            partOfSpeech = "Noun", jlptLevel = JlptLevel.N1, topic = "Culture",
            example = ExampleSentence("原作者の言葉のまま読めるのが語学の醍醐味だ。", "原作者[げんさくしゃ]の言葉[ことば]のまま読[よ]めるのが語学[ごがく]の醍醐味[だいごみ]だ。", "Gensakusha no kotoba no mama yomeru no ga gogaku no daigomi da.",
                mt("Reading an author's original words is the true thrill of learning languages.", "قراءة كلمات الكاتب الأصلية هي المتعة الحقيقية لتعلم اللغات.", "Lire l'œuvre en version originale est le vrai charme des langues.", "Im Original lesen zu können ist der wahre Reiz des Sprachenlernens.", "Leer al autor en original es el verdadero encanto de los idiomas.", "能读到原作者原话正是学习语言的精髓。")),
            relatedWords = listOf("魅力", "面白み"), synonyms = listOf("妙味", "真髄"), antonyms = emptyList(),
            collocations = listOf("旅の醍醐味", "最大の醍醐味"),
            usageNote = mt("Originates from Buddhist texts describing 醍醐, the purest clarified butter.", "أصلها من نصوص تصف أنقى درجات الزبدة المصفاة.", "Vient du terme bouddhique désignant le beurre purifié.", "Stammt aus buddhistischen Schriften.", "Proviene de textos budistas antiguos.", "源于佛教五味中最上乘的“醍醐”。"),
            mnemonic = "The richest flavor (味) saved for those who persist.",
            commonMistake = "Confusing it with 風味 (literal food flavor).",
            kanjiIds = emptyList(), tags = listOf("culture", "idiom")
        ),
        VocabEntry(
            id = "v_n1_003", word = "余儀なくされる", reading = "よぎなくされる", furigana = "余儀[よぎ]なくされる", romaji = "yogi naku sareru",
            meanings = mt("to be forced/compelled to", "يُضطر إلى", "être contraint de", "gezwungen sein zu", "verse obligado a", "被迫"),
            partOfSpeech = "Expression", jlptLevel = JlptLevel.N1, topic = "News & Formal",
            example = ExampleSentence("悪天候のため、イベントの中止を余儀なくされた。", "悪天候[あくてんこう]のため、イベントの中止[ちゅうし]を余儀[よぎ]なくされた。", "Akutenkō no tame, ibento no chūshi o yogi naku sareta.",
                mt("Due to bad weather, they were forced to cancel the event.", "بسبب سوء الطقس اضطروا لإلغاء الفعالية.", "Le mauvais temps les a contraints à annuler.", "Wegen schlechten Wetters musste die Veranstaltung abgesagt werden.", "Por el mal tiempo se vieron obligados a cancelar.", "由于天气恶劣，活动被迫取消。")),
            relatedWords = listOf("やむを得ず"), synonyms = listOf("強いられる"), antonyms = listOf("自発的に"),
            collocations = listOf("変更を余儀なくされる", "撤退を余儀なくされる"),
            usageNote = mt("High-register journalistic expression for unavoidable external pressure.", "تعبير صحفي رفيع للضرورات القاهرة.", "Registre journalistique soutenu.", "Gehobene Pressesprache.", "Registro periodístico formal.", "高级新闻与公文表达。"),
            mnemonic = "No other option (余儀なし) left to you.",
            commonMistake = "Using it with trivial personal choices.",
            kanjiIds = emptyList(), tags = listOf("news", "formal")
        ),
        VocabEntry(
            id = "v_n1_004", word = "払拭", reading = "ふっしょく", furigana = "払拭[ふっしょく]", romaji = "fusshoku",
            meanings = mt("wiping out; dispelling (doubts/fears)", "تبديد؛ إزالة تامة", "dissiper; balayer", "ausräumen; vertreiben", "disipar", "消除；抹去"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.N1, topic = "Abstract",
            example = ExampleSentence("丁寧な説明によって消費者の不安を払拭した。", "丁寧[ていねい]な説明[せつめい]によって消費者[しょうひしゃ]の不安[ふあん]を払拭[ふっしょく]した。", "Teinei na setsumei ni yotte shōhisha no fuan o fusshoku shita.",
                mt("Clear explanations dispelled consumers' anxieties.", "أزال الشرح الدقيق مخاوف المستهلكين.", "Les explications ont dissipé les craintes.", "Die klare Erklärung räumte die Ängste aus.", "La explicación disipó la inquietud.", "详尽的说明消除了消费者的不安。")),
            relatedWords = listOf("解消"), synonyms = listOf("一掃", "除去"), antonyms = listOf("増幅"),
            collocations = listOf("懸念を払拭する", "悪印象を払拭する"),
            usageNote = mt("Always takes abstract negatives like 不安, 懸念, 誤解, 偏見.", "تُستخدم مع المشاعر السلبية المجردة كالقلق وسوء الفهم.", "S'emploie avec crainte, doute, préjugé.", "Für abstrakte Negatives wie Zweifel oder Angst.", "Se usa con dudas, miedos o prejuicios.", "常搭配不安、担忧、误解、偏见。"),
            mnemonic = "Sweep away (払) and wipe clean (拭) with both hands.",
            commonMistake = "Reading *はらいしき instead of ふっしょく.",
            kanjiIds = emptyList(), tags = listOf("formal", "jlpt")
        ),

        // ==================== BEYOND N1 (ADVANCED) ====================
        VocabEntry(
            id = "v_n1p_001", word = "木漏れ日", reading = "こもれび", furigana = "木漏[こも]れ日[び]", romaji = "komorebi",
            meanings = mt("sunlight filtering through tree leaves", "ضوء الشمس المتسلل بين أوراق الشجر", "lumière du soleil filtrant à travers les feuilles", "Sonnenlicht durch Baumblätter", "luz solar filtrada por las hojas", "树叶缝隙漏下的阳光"),
            partOfSpeech = "Noun (poetic)", jlptLevel = JlptLevel.BEYOND_N1, topic = "Aesthetics",
            example = ExampleSentence("静かな森の小道を歩くと、柔らかな木漏れ日が揺れていた。", "静[しず]かな森[もり]の小道[こみち]を歩[ある]くと、柔[やわ]らかな木漏[こも]れ日[び]が揺[ゆ]れていた。", "Shizuka na mori no komichi o aruku to, yawaraka na komorebi ga yurete ita.",
                mt("Walking along the quiet forest path, soft dappled sunlight swayed across the ground.", "وأنا أمشي في ممر الغابة الهادئ، كان ضوء الشمس المتسلل يتمايل بنعومة.", "Sur le sentier forestier, une douce lumière filtrait entre les feuilles.", "Auf dem stillen Waldweg tanzte sanftes Licht durch das Laub.", "Al caminar por el bosque, la suave luz filtrada se mecía.", "走在安静的林间小路上，柔和的树影日光轻轻摇曳。")),
            relatedWords = listOf("木陰", "陽だまり"), synonyms = emptyList(), antonyms = emptyList(),
            collocations = listOf("木漏れ日が差し込む", "木漏れ日の下で"),
            usageNote = mt("Iconic untranslatable aesthetic word used in literature, film, and essays.", "كلمة جمالية يابانية شهيرة في الأدب والسينما.", "Mot esthétique emblématique de la littérature japonaise.", "Typisch japanisches Naturwort.", "Palabra estética emblemática.", "日本文学中极具画面感的审美词汇。"),
            mnemonic = "Trees (木) leaking (漏れ) sun (日).",
            commonMistake = "Pronouncing *きもれひ instead of こもれび (rendaku voicing!).",
            kanjiIds = listOf("k_n5_001", "k_n5_009"), tags = listOf("aesthetics", "beyond_n1")
        ),
        VocabEntry(
            id = "v_n1p_002", word = "腑に落ちる", reading = "ふにおちる", furigana = "腑[ふ]に落[お]ちる", romaji = "fu ni ochiru",
            meanings = mt("to make complete sense; to click internally", "يُقنع تماماً؛ يُفهم بعمق", "devenir limpide; faire sens", "einleuchten; Klick machen", "encajar perfectamente; cobrar sentido", "恍然大悟；完全想通"),
            partOfSpeech = "Idiom", jlptLevel = JlptLevel.BEYOND_N1, topic = "Idioms",
            example = ExampleSentence("背景の事情を聞いて、ようやく話が腑に落ちた。", "背景[はいけい]の事情[じじょう]を聞[き]いて、ようやく話[はなし]が腑[ふ]に落[お]ちた。", "Haikei no jijō o kiite, yōyaku hanashi ga fu ni ochita.",
                mt("After hearing the background context, the whole story finally clicked.", "بعد سماع الخلفية، أصبح الأمر مفهوماً ومقنعاً تماماً.", "En entendant le contexte, tout a enfin pris sens.", "Mit dem Hintergrundwissen leuchtete mir endlich alles ein.", "Al escuchar el contexto, todo cobró sentido.", "听了事情原委后，我终于彻底想通了。")),
            relatedWords = listOf("納得する"), synonyms = listOf("合点がいく"), antonyms = listOf("腑に落ちない"),
            collocations = listOf("どうしても腑に落ちない", "すとんと腑に落ちる"),
            usageNote = mt("More visceral than 納得する — feels like truth 'landing in your gut'. Often heard in negative: 腑に落ちない.", "أعمق حسياً من 納得する؛ وتكثر في النفي 腑に落ちない.", "Plus viscéral que 納得する.", "Stark bildhaft; oft verneint.", "Más visceral que 納得する.", "比納得する更强调内心真正认同。"),
            mnemonic = "Understanding drops straight down into your core (腑 = viscera).",
            commonMistake = "Forgetting it is only used for subjective internal acceptance.",
            kanjiIds = emptyList(), tags = listOf("idiom", "beyond_n1")
        ),
        VocabEntry(
            id = "v_n1p_003", word = "一朝一夕", reading = "いっちょういっせき", furigana = "一朝一夕[いっちょういっせき]", romaji = "itchō isseki",
            meanings = mt("in a single morning and evening; overnight", "بين عشية وضحاها", "du jour au lendemain", "über Nacht", "de la noche a la mañana", "一朝一夕"),
            partOfSpeech = "Yojijukugo", jlptLevel = JlptLevel.BEYOND_N1, topic = "Four-Kanji Idioms",
            example = ExampleSentence("言語の習得は一朝一夕には成し遂げられない。", "言語[げんご]の習得[しゅうとく]は一朝一夕[いっちょういっせき]には成[な]し遂[と]げられない。", "Gengo no shūtoku wa itchō isseki ni wa nashitogerarenai.",
                mt("Language mastery cannot be achieved overnight.", "لا يمكن إتقان اللغة بين عشية وضحاها.", "On ne maîtrise pas une langue du jour au lendemain.", "Sprachbeherrschung gelingt nicht über Nacht.", "Dominar un idioma no se logra de la noche a la mañana.", "语言的掌握不是一朝一夕就能完成的。")),
            relatedWords = listOf("継続は力なり"), synonyms = listOf("短期間"), antonyms = listOf("長年の積み重ね"),
            collocations = listOf("一朝一夕にはいかない", "一朝一夕でできるものではない"),
            usageNote = mt("Almost exclusively used with negative predicates (~にはいかない / ~できない).", "تُستخدم غالباً في صيغة النفي.", "Presque toujours à la forme négative.", "Fast immer verneint verwendet.", "Casi siempre con negación.", "多用于否定句。"),
            mnemonic = "One morning (一朝) + one evening (一夕) = way too short!",
            commonMistake = "Using it affirmatively without negation.",
            kanjiIds = emptyList(), tags = listOf("yojijukugo", "beyond_n1")
        ),
        VocabEntry(
            id = "v_n1p_004", word = "忖度", reading = "そんたく", furigana = "忖度[そんたく]", romaji = "sontaku",
            meanings = mt("reading between the lines; anticipating unspoken wishes", "استشفاف رغبات الآخرين غير المصرح بها", "deviner les intentions tacites", "unausgesprochene Wünsche erahnen", "anticipar deseos tácitos", "忖度；揣摩上意"),
            partOfSpeech = "Noun / Suru verb", jlptLevel = JlptLevel.BEYOND_N1, topic = "Nuance & Society",
            example = ExampleSentence("空気を読んで上司の意向を忖度する文化が議論されている。", "空気[くうき]を読[よ]んで上司[じょうし]の意向[いこう]を忖度[そんたく]する文化[ぶんか]が議論[ぎろん]されている。", "Kūki o yonde jōshi no ikō o sontaku suru bunka ga giron sarete iru.",
                mt("The culture of reading the room and anticipating a superior's unspoken wishes is widely debated.", "تُناقش ثقافة استشفاف رغبات الرؤساء غير المعلنة على نطاق واسع.", "La culture consistant à deviner les souhaits tacites d'un supérieur fait débat.", "Die Kultur des Erahnens unausgesprochener Wünsche wird viel diskutiert.", "Se debate la cultura de anticipar deseos no dichos de superiores.", "揣摩上级未明说意图的文化正受到广泛讨论。")),
            relatedWords = listOf("察する", "空気を読む"), synonyms = listOf("推察", "斟酌"), antonyms = emptyList(),
            collocations = listOf("意向を忖度する", "過度な忖度"),
            usageNote = mt("Famously named Japan's Word of the Year in 2017; carries modern political nuance.", "اشتهرت ككلمة العام في اليابان 2017.", "Élu mot de l'année au Japon en 2017.", "Wort des Jahres 2017 in Japan.", "Palabra del año 2017 en Japón.", "曾获日本2017年流行语大赏。"),
            mnemonic = "Heart radical 忄 measures (忖) and gauges (度) someone's intent.",
            commonMistake = "Confusing it with neutral 推測 (logical guessing).",
            kanjiIds = emptyList(), tags = listOf("society", "beyond_n1")
        )
    )
}
