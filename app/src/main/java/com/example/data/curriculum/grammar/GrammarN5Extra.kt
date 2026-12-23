package com.example.data.curriculum.grammar

import com.example.domain.GrammarClassification
import com.example.domain.GrammarLesson
import com.example.domain.JlptLevel

/**
 * 24 additional core JLPT N5 grammar lessons (g_n5_042..g_n5_065).
 * Combined with GrammarN5 (41 lessons), brings N5 grammar coverage to 65 unique lessons
 * and total curriculum coverage to 200 lessons across N5..BEYOND_N1.
 */
object GrammarN5Extra {
    val lessons: List<GrammarLesson> = listOf(
        lesson(
            id = "g_n5_042", orderIndex = 42, level = JlptLevel.N5,
            name = "ここ・そこ・あそこ・どこ", structure = "ここ / そこ / あそこ / どこ (+ は / に / で)",
            formation = "ここ (here) / そこ (there, near you) / あそこ (over there) / どこ (where)",
            topic = "Demonstratives",
            meaning = mt("here, there, over there, where", "هنا، هناك، هناك البعيد، أين", "ici, là, là-bas, où", "hier, dort, da drüben, wo", "aquí, allí, allá, dónde", "这里、那里、那边、哪里"),
            explanation = mt(
                "Place demonstratives follow the same こ-そ-あ-ど pattern as これ・それ・あれ: ここ is where the speaker is, そこ is near the listener, あそこ is far from both, and どこ asks 'where?'.",
                "تتبع أسماء الإشارة المكانية نفس نظام こ-そ-あ-ど: ここ عند المتكلم، そこ عند المخاطب، あそこ بعيد عنهما، وどこ تعني أين.",
                "Les démonstratifs de lieu suivent le système こ-そ-あ-ど.",
                "Ortsdemonstrativa folgen dem こ-そ-あ-ど-Muster.",
                "Los demostrativos de lugar siguen el patrón こ-そ-あ-ど.",
                "地点指示代词遵循こ・そ・あ・ど体系。"
            ),
            politeForm = "トイレはどこですか。", casualForm = "トイレはどこ？",
            positiveForm = "ここは駅です。", negativeForm = "ここは駅ではありません。",
            conjugations = listOf(
                conj("Speaker side", "ここは静かです", "ここが静かだ"),
                conj("Listener / Far", "そこ／あそこにあります", "どこにありますか")
            ),
            examples = listOf(
                ex("ここは私の学校です。", "ここは私[わたし]の学校[がっこう]です。",
                    mt("This place is my school.", "هذا المكان هو مدرستي.", "C'est mon école ici.", "Hier ist meine Schule.", "Este lugar es mi escuela.", "这里是我的学校。"),
                    "Koko wa watashi no gakkō desu."),
                ex("銀行はあそこにあります。", "銀行[ぎんこう]はあそこにあります。",
                    mt("The bank is over there.", "المصرف هناك.", "La banque est là-bas.", "Die Bank ist dort drüben.", "El banco está allá.", "银行在那边。"),
                    "Ginkō wa asoko ni arimasu.")
            ),
            usageSituations = mt("Giving directions, locating rooms/buildings, and introducing places.", "وصف الأماكن وتحديد الاتجاهات والغرف.", "Indiquer des lieux.", "Orte beschreiben.", "Indicar lugares.", "指明地点和方向。"),
            commonMistakes = "Saying *ここは本があります instead of ここに本があります for simple existence.",
            exceptions = "In very polite speech, replace ここ/そこ/あそこ/どこ with こちら/そちら/あちら/どちら.",
            similarPatterns = listOf("これ・それ・あれ・どれ", "こちら・そちら・あちら・どちら"),
            detailedComparison = "Use ここに + ある/いる for location of things, and ここを/ここで for actions taking place here.",
            memoryTip = "KoKo = close, SoKo = near someone, ASoKo = afar, DoKo = where?",
            exercise = exercise("「すみません、エレベーターは（＿＿＿）ですか。」",
                listOf("どこ", "どれ", "どの", "だれ"), 0,
                mt("Use どこ to ask where a place or facility is.", "نستخدم どこ للسؤال عن المكان.", "Utilisez どこ pour le lieu.", "どこ fragt nach dem Ort.", "Usa どこ para preguntar dónde.", "询问地点用どこ。")),
            prerequisites = listOf("g_n5_004", "g_n5_009"),
            relatedIds = listOf("g_n5_043", "g_n5_044")
        ),
        lesson(
            id = "g_n5_043", orderIndex = 43, level = JlptLevel.N5,
            name = "この・その・あの・どの", structure = "この / その / あの / どの + Noun",
            formation = "Always followed immediately by a noun (never stands alone)",
            topic = "Demonstratives",
            meaning = mt("this [noun], that [noun], that [noun] over there, which [noun]", "هذا/ذلك/ذاك/أيّ + اسم", "ce/cet/cette/quel + nom", "dieser/jener/welcher + Nomen", "este/ese/aquel/qué + sustantivo", "这个/那个/哪个 + 名词"),
            explanation = mt(
                "Unlike これ・それ・あれ・どれ, these words directly modify a noun placed right after them: この本 (this book), どの人 (which person). They also refer politely to people (あの方).",
                "بخلاف これ・それ・あれ، تأتي هذه الكلمات قبل الاسم مباشرة لتحديده: この本 (هذا الكتاب).",
                "Contrairement à これ, ils modifient directement un nom.",
                "Sie stehen immer direkt vor einem Nomen.",
                "Siempre van seguidos directamente por un sustantivo.",
                "不能单用，后面必须紧接名词。"
            ),
            politeForm = "この時計は日本製です。", casualForm = "この時計、日本製だ。",
            positiveForm = "このNは〜です", negativeForm = "このNは〜じゃありません",
            conjugations = listOf(
                conj("Near / Far", "この本 / あの店", "どの車？"),
                conj("People (polite)", "あの方は先生です", "どの方ですか")
            ),
            examples = listOf(
                ex("どのシャツが一番好きですか。", "どのシャツが一番[いちばん]好[す]きですか。",
                    mt("Which shirt do you like best?", "أي قميص تحب أكثر؟", "Quelle chemise préférez-vous ?", "Welches Hemd magst du am liebsten?", "¿Qué camisa te gusta más?", "你最喜欢哪件衬衫？"),
                    "Dono shatsu ga ichiban suki desu ka."),
                ex("あの店はいつも人が多いです。", "あの店[みせ]はいつも人[ひと]が多[おお]いです。",
                    mt("That shop over there is always crowded.", "ذلك المحل مزدحم دائماً.", "Ce magasin est toujours plein.", "Der Laden dort ist immer voll.", "Esa tienda siempre está llena.", "那家店总是人很多。"),
                    "Ano mise wa itsumo hito ga ōi desu.")
            ),
            usageSituations = mt("Shopping, pointing out specific items, and identifying people in conversation.", "التسوق والإشارة إلى أشياء أو أشخاص محددين.", "Shopping et désignation précise.", "Einkaufen und Zeigen.", "Compras y señalar objetos.", "购物和特指某人某物。"),
            commonMistakes = "Saying *このは高いです without a noun. If omitting the noun, switch to これは高いです.",
            exceptions = "No extra の is ever added after この/その/あの/どの (*このの本 is wrong).",
            similarPatterns = listOf("これ・それ・あれ・どれ"),
            detailedComparison = "この + Noun vs これ alone; どの + Noun (3+ choices) vs どれ (standalone pronoun).",
            memoryTip = "Ends in NO → needs a NOun right after!",
            exercise = exercise("「（＿＿＿）電車は新宿に行きますか。」",
                listOf("どの", "どれ", "どこ", "どう"), 0,
                mt("Because 電車 (noun) follows directly, use どの.", "لأن الاسم 電車 يليها مباشرة نستخدم どの.", "Devant un nom, on met どの.", "Vor dem Nomen steht どの.", "Antes del sustantivo va どの.", "名词前用どの。")),
            prerequisites = listOf("g_n5_004"),
            relatedIds = listOf("g_n5_042", "g_n5_044")
        ),
        lesson(
            id = "g_n5_044", orderIndex = 44, level = JlptLevel.N5,
            name = "こちら・そちら・あちら・どちら", structure = "こちら / そちら / あちら / どちら",
            formation = "Polite direction, place, person, or 'which of two'",
            topic = "Demonstratives",
            meaning = mt("this way / that way / which way (polite); which of two", "هذا الاتجاه / ذاك الاتجاه / أيهما (مهذب)", "par ici / par là / lequel (poli)", "hier entlang / dort / welcher von beiden", "por aquí / por allá / cuál (formal)", "这边/那边/哪边（礼貌）；二者选一"),
            explanation = mt(
                "Serves two major N5 roles: (1) polite equivalent of ここ・そこ・あそこ・どこ and introducing people (こちらは田中さんです); (2) asking 'which one?' between two options (コーヒーと紅茶とどちらが好きですか).",
                "لها دوران رئيسيان: صيغة مهذبة لـ ここ/どこ ولتقديم الأشخاص، وكذلك للاختيار بين شيئين.",
                "Forme polie de lieu/présentation et choix entre deux éléments.",
                "Höfliche Richtungs-/Ortsform sowie Wahl zwischen zwei Dingen.",
                "Forma educada de dirección/presentación y elección entre dos.",
                "表示礼貌的方向/场所/介绍人，以及二者选一。"
            ),
            politeForm = "お国はどちらですか。", casualForm = "どっちがいい？",
            positiveForm = "こちらです", negativeForm = "こちらではありません",
            conjugations = listOf(
                conj("Polite", "こちら / そちら / あちら / どちら", "こっち / そっち / あっち / どっち (casual)")
            ),
            examples = listOf(
                ex("改札口はあちらです。", "改札口[かいさつぐち]はあちらです。",
                    mt("The ticket gate is that way.", "بوابة التذاكر في ذلك الاتجاه.", "Les portiques sont par là.", "Die Sperre ist dort drüben.", "La puerta de boletos está por allá.", "检票口在那边。"),
                    "Kaisatsuguchi wa achira desu."),
                ex("こちらは新しい先生の山本さんです。", "こちらは新[あたら]しい先生[せんせい]の山本[やまもと]さんです。",
                    mt("This is our new teacher, Ms. Yamamoto.", "هذه هي معلمتنا الجديدة السيدة ياماموتو.", "Voici notre nouvelle professeure, Mme Yamamoto.", "Das ist unsere neue Lehrerin, Frau Yamamoto.", "Esta es nuestra nueva profesora, la Sra. Yamamoto.", "这位是新来的老师山本女士。"),
                    "Kochira wa atarashii sensei no Yamamoto-san desu.")
            ),
            usageSituations = mt("Customer service, asking nationality/company politely, introducing guests, and binary comparisons.", "الخدمة الرسمية والسؤال عن البلد وتقديم الضيوف والمقارنة الثنائية.", "Politesse et choix binaire.", "Höflichkeit und Zweierwahl.", "Cortesía y elección binaria.", "礼貌指路、介绍他人、询问国籍与二者比较。"),
            commonMistakes = "Using どれ for a choice between exactly two items when どちら is more natural.",
            exceptions = "In casual speech, the contracted forms こっち/そっち/あっち/どっち are universal.",
            similarPatterns = listOf("ここ・そこ・あそこ・どこ", "〜と〜とどちらが"),
            detailedComparison = "どれ = 3+ items; どちら = 2 items (or polite direction/company/person).",
            memoryTip = "〜ちら = polite arrow pointing gently toward a direction, person, or choice.",
            exercise = exercise("「お客様、レジは（＿＿＿）でございます。」",
                listOf("あちら", "あれ", "あの", "あした"), 0,
                mt("あちら is the polite direction form matching でございます.", "あちら هي الصيغة المهذبة للاتجاه.", "あちら est la direction polie.", "あちら ist die höfliche Richtungsform.", "あちら es la forma cortés.", "礼貌指路使用あちら。")),
            prerequisites = listOf("g_n5_042"),
            relatedIds = listOf("g_n5_059")
        ),
        lesson(
            id = "g_n5_045", orderIndex = 45, level = JlptLevel.N5,
            name = "〜ね / 〜よ", structure = "Sentence + ね / よ / よね",
            formation = "Attaches directly to the end of polite or plain sentences",
            topic = "Particles",
            meaning = mt("sentence-ending particles: right?/isn't it? (ね) vs. you know/I tell you (よ)", "حرفا ختام الجملة: أليس كذلك؟ (ね) و للتأكيد/الإخبار (よ)", "particules finales : n'est-ce pas (ね) / tu sais (よ)", "Satzendpartikeln: oder? (ね) / doch (よ)", "partículas finales: ¿verdad? (ね) / te digo (よ)", "句末语气助词：呢/是吧（ね）与哦/告诉你（よ）"),
            explanation = mt(
                "ね seeks agreement or shares empathy when both people know something (今日は暑いですね). よ delivers new information, gentle warning, or emphasis the listener doesn't know yet (明日は雨ですよ).",
                "ね لطلب الموافقة أو مشاركة الشعور. よ لإيصال معلومة جديدة أو تأكيد ما لا يعرفه المخاطب.",
                "ね cherche l'accord ; よ apporte une information nouvelle.",
                "ね sucht Zustimmung, よ gibt neue Information.",
                "ね busca acuerdo; よ aporta información nueva.",
                "ね寻求共鸣确认；よ告知对方不知道的新信息。"
            ),
            politeForm = "おいしいですね。 / おいしいですよ。", casualForm = "おいしいね。 / おいしいよ。",
            positiveForm = "〜ね / 〜よ", negativeForm = "〜ないですね / 〜ないですよ",
            conjugations = listOf(
                conj("Agreement", "寒いですね", "寒いね"),
                conj("New info", "バスが来ましたよ", "バスが来たよ"),
                conj("Combined", "明日テストですよね", "明日テストだよね")
            ),
            examples = listOf(
                ex("今日はとてもいい天気ですね。", "今日[きょう]はとてもいい天気[てんき]ですね。",
                    mt("The weather is really nice today, isn't it?", "الطقس جميل جداً اليوم، أليس كذلك؟", "Il fait très beau aujourd'hui, n'est-ce pas ?", "Heute ist wirklich schönes Wetter, oder?", "Hace muy buen tiempo hoy, ¿verdad?", "今天天气真好啊。"),
                    "Kyō wa totemo ii tenki desu ne."),
                ex("この道は夜、暗いですよ。", "この道[みち]は夜[よる]、暗[くら]いですよ。",
                    mt("This road is dark at night, you know.", "هذا الطريق مظلم ليلاً، انتبه.", "Cette route est sombre la nuit.", "Diese Straße ist nachts dunkel.", "Esta calle es oscura de noche.", "这条路晚上很黑哦。"),
                    "Kono michi wa yoru, kurai desu yo.")
            ),
            usageSituations = mt("Almost every natural Japanese conversation ends sentences with ね or よ to sound warm and human.", "يُستخدمان يومياً لجعل الحديث الياباني طبيعياً ودافئاً.", "Conversations quotidiennes.", "Alltagsgespräche.", "Conversación diaria.", "日常会话中使语气自然亲切。"),
            commonMistakes = "Using よ when both speakers can already see the same obvious fact (use ね for shared observation).",
            exceptions = "よね combines both: confirming something you believe is true while slightly informing.",
            similarPatterns = listOf("か", "なあ"),
            detailedComparison = "Shared info → ね. Only speaker knows → よ. Checking memory together → よね.",
            memoryTip = "NE = NEed your agreement! YO = YO, listen up, new info!",
            exercise = exercise("一緒に空を見ながら：「今日は星がきれい（＿＿＿）。」",
                listOf("ですね", "ですか", "では", "でも"), 0,
                mt("Both speakers share the view, so use ね for agreement.", "كلاكما ترى النجوم معاً فنستخدم ね للمشاركة.", "Information partagée → ね.", "Geteilte Beobachtung → ね.", "Observación compartida → ね.", "双方共同看到的景象用ね。")),
            prerequisites = listOf("g_n5_003", "g_n5_008"),
            relatedIds = listOf("g_n5_047")
        ),
        lesson(
            id = "g_n5_046", orderIndex = 46, level = JlptLevel.N5,
            name = "〜けど / 〜が", structure = "Clause1 + けど / が、Clause2",
            formation = "Polite: 〜ますが / 〜ですが | Casual: 〜けど / 〜んだけど",
            topic = "Conjunctions",
            meaning = mt("but, although, however (soft connector / lead-in)", "لكن / على الرغم من (ربط لطيف)", "mais / bien que (transition douce)", "aber / obwohl (sanfter Übergang)", "pero / aunque (conector suave)", "但是/虽然（委婉转折与引出下文）"),
            explanation = mt(
                "Connects two clauses with contrast ('but') or serves as a gentle background lead-in before making a request (すみませんが、トイレはどこですか). が is slightly more formal; けど is everyday conversation.",
                "تربط جملتين بالتناقض (لكن) أو تُستخدم كمقدمة مهذبة قبل الطلب. が أكثر رسمية وけど أكثر استخداماً في الكلام اليومي.",
                "Relie deux propositions (contraste ou introduction polie).",
                "Verbindet zwei Sätze als Kontrast oder höfliche Einleitung.",
                "Une dos cláusulas como contraste o introducción cortés.",
                "表示转折“但是”，也常用于在请求前委婉铺垫背景。"
            ),
            politeForm = "日本料理は好きですが、納豆は食べません。", casualForm = "好きだけど、これは苦手。",
            positiveForm = "〜ですが / 〜けど", negativeForm = "〜ないけど / 〜ませんが",
            conjugations = listOf(
                conj("Noun/な-Adj", "静かですが / 静かだけど", "静かだけど"),
                conj("Verb/い-Adj", "高いですが / 高いけど", "高いけど")
            ),
            examples = listOf(
                ex("すみませんが、もう一度言ってください。", "すみませんが、もう一度[いちど]言[い]ってください。",
                    mt("Excuse me, could you say that one more time?", "عذراً، هل يمكنك إعادة ذلك مرة أخرى؟", "Excusez-moi, répétez s'il vous plaît.", "Entschuldigung, bitte noch einmal.", "Perdón, repita por favor.", "不好意思，请再说一遍。"),
                    "Sumimasen ga, mō ichido itte kudasai."),
                ex("この部屋は狭いけど、駅に近いです。", "この部屋[へや]は狭[せま]いけど、駅[えき]に近[ちか]いです。",
                    mt("This room is small, but it's close to the station.", "هذه الغرفة ضيقة لكنها قريبة من المحطة.", "Cette chambre est petite mais proche de la gare.", "Das Zimmer ist klein, aber nah am Bahnhof.", "El cuarto es pequeño pero cerca de la estación.", "这间房虽然小，但离车站近。"),
                    "Kono heya wa semai kedo, eki ni chikai desu.")
            ),
            usageSituations = mt("Balancing pros and cons, softening requests, and opening polite conversations.", "الموازنة بين الإيجابيات والسلبيات وتلطيف الطلبات.", "Nuancer et adoucir une demande.", "Höfliches Einleiten und Kontrast.", "Contraste y peticiones suaves.", "表达转折及礼貌引出请求。"),
            commonMistakes = "Adding だ before が (*学生だが is plain/literary); in polite speech use 学生ですが, or drop が for 学生だけど.",
            exceptions = "In casual speech, speakers often trail off with けど… to stay polite and indirect.",
            similarPatterns = listOf("でも", "けれども", "のに"),
            detailedComparison = "でも starts a new sentence; 〜が / 〜けど joins two clauses inside one sentence.",
            memoryTip = "が/けど is a soft cushion placed between statement A and statement B.",
            exercise = exercise("「高いです（＿＿＿）、とてもおいしいケーキです。」",
                listOf("が", "から", "ので", "まで"), 0,
                mt("Expensive, BUT delicious — use が for contrast.", "غالية لكنها لذيذة — نستخدم が للتعارض.", "Contraste : が.", "Kontrast: が.", "Contraste: が.", "转折关系用が。")),
            prerequisites = listOf("g_n5_003", "g_n5_010"),
            relatedIds = listOf("g_n5_026", "g_n5_047")
        ),
        lesson(
            id = "g_n5_047", orderIndex = 47, level = JlptLevel.N5,
            name = "〜んです / 〜のです", structure = "Plain Form (+ な for Noun/な-Adj) + んです / のです",
            formation = "V/い-Adj plain + んです | Noun/な-Adj + なんです",
            topic = "Nuance & Explanation",
            meaning = mt("explanatory tone: it's that..., the thing is...", "صيغة التوضيح والتفسير (الأمر هو أن...)", "c'est que... / en fait (explication)", "es ist so, dass... (Erklärung)", "es que... (matiz explicativo)", "解释说明语气（其实是……/因为……）"),
            explanation = mt(
                "Signals that the sentence explains a situation, asks for an explanation (どうしたんですか), or provides context behind a request. んです is spoken; のです is written/formal.",
                "تُستخدم لتقديم سبب أو توضيح موقف أو سؤال شخص عن سبب ما يبدو عليه. んです للكلام وのです للكتابة.",
                "Explique une situation ou demande une explication.",
                "Erklärt Hintergründe oder fragt nach Gründen.",
                "Explica una situación o pide explicación.",
                "用于说明理由、背景或询问对方发生了什么。"
            ),
            politeForm = "頭が痛いんです。", casualForm = "頭が痛いんだ。",
            positiveForm = "〜んです", negativeForm = "〜ないんです",
            conjugations = listOf(
                conj("Verb / い-Adj", "遅れたんです / 寒いんです", "遅れたんだ / 寒いんだ"),
                conj("Noun / な-Adj", "学生なんです / 好きなんです", "学生なんだ / 好きなんだ")
            ),
            examples = listOf(
                ex("どうしたんですか。 — おなかが痛いんです。", "どうしたんですか。 — おなかが痛[いた]いんです。",
                    mt("What happened? — My stomach hurts (explaining).", "ماذا حدث؟ — بطني يؤلمني.", "Qu'y a-t-il ? — J'ai mal au ventre.", "Was ist los? — Mein Bauch tut weh.", "¿Qué pasa? — Me duele el estómago.", "怎么了？——我肚子疼。"),
                    "Dō shita n desu ka. — Onaka ga itai n desu."),
                ex("日本に住みたいので、日本語を勉強しているんです。", "日本[にほん]に住[す]みたいので、日本語[にほんご]を勉強[べんきょう]しているんです。",
                    mt("The thing is, I'm studying Japanese because I want to live in Japan.", "أدرس اليابانية لأنني أريد العيش في اليابان.", "J'étudie le japonais car je veux vivre au Japon.", "Ich lerne Japanisch, weil ich dort leben will.", "Estudio japonés porque quiero vivir en Japón.", "因为想住在日本，所以我正在学日语。"),
                    "Nihon ni sumitai node, Nihongo o benkyō shite iru n desu.")
            ),
            usageSituations = mt("Answering 'why?', explaining lateness/sickness, and asking curiously about visible facts.", "شرح سبب التأخر أو المرض أو الاستفسار بلطف عن موقف ظاهر.", "Justifications et curiosité polie.", "Begründungen und Nachfragen.", "Justificaciones y preguntas.", "说明原委、请假理由或关心询问。"),
            commonMistakes = "Forgetting な before んです after nouns/na-adjectives (*学生んです is wrong — say 学生なんです).",
            exceptions = "In polite questions before か, avoid overusing んです with strangers if a plain question sounds softer.",
            similarPatterns = listOf("から / ので", "わけだ"),
            detailedComparison = "Plain です states a neutral fact; んです connects it to shared context ('Ah, THAT's why!').",
            memoryTip = "Nouns & Na-adjectives need a little NA-bridge before んです (学生・な・んです).",
            exercise = exercise("「実は明日、テスト（＿＿＿）んです。」",
                listOf("な", "の", "だ", "で"), 0,
                mt("テスト is a noun, so insert な before んです.", "テスト اسم، لذا نضع な قبل んです.", "Après un nom, ajoutez な avant んです.", "Nach Nomen steht な vor んです.", "Tras sustantivo va な antes de んです.", "名词后接んです须加な。")),
            prerequisites = listOf("g_n5_012", "g_n5_013", "g_n5_017"),
            relatedIds = listOf("g_n5_026", "g_n5_045")
        ),
        lesson(
            id = "g_n5_048", orderIndex = 48, level = JlptLevel.N5,
            name = "〜くなる / 〜になる", structure = "い-Adj(drop い) + くなる / な-Adj・Noun + になる",
            formation = "い-Adj: 寒くなる | な-Adj: 静かになる | Noun: 医者になる",
            topic = "Change of State",
            meaning = mt("to become (natural change)", "يصبح / يتحوّل إلى", "devenir", "werden", "llegar a ser / volverse", "变得……（状态变化）"),
            explanation = mt(
                "Expresses a change into a new condition, age, season, profession, or quality. Drop い and add くなる for い-adjectives; add になる for な-adjectives and nouns.",
                "تعبّر عن التحول إلى حالة جديدة (الطقس، العمر، المهنة). صفات い تأخذ くなる، والأسماء وصفات な تأخذ になる.",
                "Exprime un changement d'état : くなる ou になる.",
                "Drückt eine Zustandsänderung aus.",
                "Expresa un cambio de estado.",
                "表示状态、季节、职业等的变化。"
            ),
            politeForm = "暖かくなりました。 / 先生になりたいです。", casualForm = "暖かくなった。",
            positiveForm = "〜くなる / 〜になる", negativeForm = "〜くならない / 〜にならない",
            conjugations = listOf(
                conj("い-Adjective", "高くなります", "高くなる"),
                conj("な-Adj / Noun", "元気になります / 20歳になります", "元気になる")
            ),
            examples = listOf(
                ex("最近、とても涼しくなりましたね。", "最近[さいきん]、とても涼[すず]しくなりましたね。",
                    mt("It has become very cool recently, hasn't it?", "أصبح الجو لطيفاً وبارداً مؤخراً.", "Il fait bien plus frais récemment.", "Es ist zuletzt sehr kühl geworden.", "Se ha puesto muy fresco últimamente.", "最近变得很凉快了呢。"),
                    "Saikin, totemo suzushiku narimashita ne."),
                ex("将来、医師になりたいと思っています。", "将来[しょうらい]、医師[いし]になりたいと思[おも]っています。",
                    mt("I want to become a doctor in the future.", "أرغب في أن أصبح طبيباً في المستقبل.", "Je veux devenir médecin.", "Ich möchte Arzt werden.", "Quiero ser médico en el futuro.", "我想将来成为一名医生。"),
                    "Shōrai, ishi ni naritai to omotte imasu.")
            ),
            usageSituations = mt("Weather, health recovery, goals/careers, and comparing before vs. after.", "تغيّر الطقس والتعافي والأهداف المستقبلية.", "Météo, santé, objectifs.", "Wetter, Gesundheit, Ziele.", "Clima, salud y metas.", "描写天气变化、恢复健康、职业梦想。"),
            commonMistakes = "Saying *きれいになります with く (*きれいくなる is wrong — きれい is a な-adjective!).",
            exceptions = "いい (good) conjugates from よ: よくなる (becomes better).",
            similarPatterns = listOf("〜くする / 〜にする"),
            detailedComparison = "なる = happens naturally / change of state. する = someone intentionally makes it so.",
            memoryTip = "い-adj uses く (like くない). Everything else uses に!",
            exercise = exercise("「薬を飲んで、体が（＿＿＿）なりました。」",
                listOf("よく", "いいく", "いいに", "よに"), 0,
                mt("いい always shifts to よ- before く: よくなる.", "الصفة いい تتحول إلى よく مع なる.", "いい devient よく.", "いい wird zu よく.", "いい cambia a よく.", "いい的变化形为よく。")),
            prerequisites = listOf("g_n5_012", "g_n5_013"),
            relatedIds = listOf("g_n4_035")
        ),
        lesson(
            id = "g_n5_049", orderIndex = 49, level = JlptLevel.N5,
            name = "〜か〜か", structure = "Noun A + か + Noun B (+ か)",
            formation = "N1 か N2 (or Clause1 か Clause2 か)",
            topic = "Conjunctions",
            meaning = mt("or (choosing between alternatives)", "أو (الاختيار بين بديلين أو أكثر)", "ou (choix entre options)", "oder (Auswahl)", "o (elección entre opciones)", "或者 / 还是"),
            explanation = mt(
                "Lists alternatives meaning 'A or B'. When attaching to two nouns, the second か is optional (コーヒーかお茶). It can also link short yes/no questions ('whether A or B').",
                "تُستخدم للربط بين خيارات بمعنى (أو). مع الأسماء يمكن الاكتفاء بـ か الأولى بين الاسمين.",
                "Exprime l'alternative : A ou B.",
                "Nennt Alternativen: A oder B.",
                "Expresa alternativa: A o B.",
                "列举选项表示“A或者B”。"
            ),
            politeForm = "水かお茶をお願いします。", casualForm = "水かお茶にする。",
            positiveForm = "A か B", negativeForm = "A も B も 〜ない (neither)",
            conjugations = listOf(
                conj("Nouns", "電車かバスで行きます", "土曜か日曜に会おう")
            ),
            examples = listOf(
                ex("朝ごはんはパンかごはんを食べます。", "朝[あさ]ごはんはパンかごはんを食[た]べます。",
                    mt("For breakfast I eat bread or rice.", "أتناول الخبز أو الأرز على الفطور.", "Je mange du pain ou du riz le matin.", "Zum Frühstück esse ich Brot oder Reis.", "Desayuno pan o arroz.", "早饭我吃面包或米饭。"),
                    "Asagohan wa pan ka gohan o tabemasu."),
                ex("夏休みは海か山に行きたいです。", "夏休[なつやす]みは海[うみ]か山[やま]に行[い]きたいです。",
                    mt("During summer vacation I want to go to the beach or mountains.", "في عطلة الصيف أود الذهاب للبحر أو الجبل.", "En été je veux aller à la mer ou à la montagne.", "Im Sommer will ich ans Meer oder in die Berge.", "En verano quiero ir al mar o a la montaña.", "暑假我想去海边或爬山。"),
                    "Natsuyasumi wa umi ka yama ni ikitai desu.")
            ),
            usageSituations = mt("Ordering drinks, scheduling days, and giving multiple choices.", "طلب المشروبات وتحديد المواعيد وعرض الخيارات.", "Commander et planifier.", "Bestellen und Planen.", "Pedir y planificar.", "点餐、约时间及提供选择。"),
            commonMistakes = "Using と instead of か when only one option is chosen.",
            exceptions = "With negative sentences ('neither A nor B'), use A も B も + negative instead of か.",
            similarPatterns = listOf("の・と・や・も", "それとも"),
            detailedComparison = "と = both A AND B. や = A, B, etc. か = either A OR B.",
            memoryTip = "か is the question mark particle — 'A? B?' → 'A or B!'",
            exercise = exercise("「日曜日（＿＿＿）月曜日に荷物を取りに行きます。」",
                listOf("か", "と", "を", "へ"), 0,
                mt("When picking either Sunday OR Monday, use か.", "عند الاختيار بين الأحد أو الإثنين نستخدم か.", "Choix entre deux jours → か.", "Entweder/oder → か.", "Para 'o' se usa か.", "表示“周日或周一”用か。")),
            prerequisites = listOf("g_n5_007", "g_n5_008"),
            relatedIds = listOf("g_n5_044")
        ),
        lesson(
            id = "g_n5_050", orderIndex = 50, level = JlptLevel.N5,
            name = "〜ごろ / 〜くらい", structure = "Time Point + ごろ | Duration / Quantity + くらい / ぐらい",
            formation = "Clock/Date + ごろ (around 7 o'clock) | Amount/Length + くらい (about 2 hours / 5 people)",
            topic = "Time & Quantity",
            meaning = mt("around (specific time) vs. about/approximately (duration or quantity)", "حوالي (وقت محدد) مقابل قرابة/نحو (مدة أو كمية)", "vers (heure) vs environ (quantité)", "gegen (Zeitpunkt) vs. etwa (Menge/Dauer)", "hacia (hora) vs aproximadamente (cantidad)", "……左右（时间点）与大约……（时长/数量）"),
            explanation = mt(
                "Japanese cleanly separates approximation: ごろ marks points on a clock or calendar (八時ごろ). くらい / ぐらい marks durations, distances, prices, or counts (三十分くらい, 千円ぐらい).",
                "تفرّق اليابانية بين: ごろ لنقاط الوقت والتاريخ (الساعة الثامنة تقريباً)، وくらい/ぐらい للمدة والكمية والمسافة والسعر.",
                "ごろ pour un point dans le temps ; くらい/ぐらい pour une durée ou quantité.",
                "ごろ für Zeitpunkte, くらい/ぐらい für Dauer/Mengen.",
                "ごろ para puntos de tiempo; くらい/ぐらい para duración/cantidad.",
                "ごろ用于时间点；くらい/ぐらい用于时长、距离、金额或数量。"
            ),
            politeForm = "七時ごろ起きます。 / 一時間くらい勉強します。", casualForm = "七時ごろ起きるよ。",
            positiveForm = "〜ごろ / 〜くらい", negativeForm = "〜くらいしか〜ない",
            conjugations = listOf(
                conj("Time point", "三時ごろ / 来月ごろ", "いつごろ？"),
                conj("Amount / Duration", "十分くらい / 三千円ぐらい", "どのくらい？")
            ),
            examples = listOf(
                ex("毎晩十一時ごろ寝ます。", "毎晩[まいばん]十一時[じゅういちじ]ごろ寝[ね]ます。",
                    mt("I go to sleep around 11 PM every night.", "أنام كل ليلة حوالي الساعة الحادية عشرة.", "Je me couche vers 23h.", "Ich gehe gegen 23 Uhr ins Bett.", "Me acuesto hacia las 11.", "我每晚十一点左右睡觉。"),
                    "Maiban jūichiji goro nemasu."),
                ex("家から駅まで歩いて十五分くらいかかります。", "家[いえ]から駅[えき]まで歩[ある]いて十五分[じゅうごふん]くらいかかります。",
                    mt("It takes about 15 minutes on foot from home to the station.", "يستغرق المشي من البيت للمحطة نحو 15 دقيقة.", "Il faut environ 15 minutes à pied.", "Zu Fuß dauert es etwa 15 Minuten.", "Tarda unos 15 minutos a pie.", "从家走路到车站大约需要15分钟。"),
                    "Ie kara eki made aruite jūgofun kurai kakarimasu.")
            ),
            usageSituations = mt("Scheduling meetings, describing commute times, and estimating prices or counts.", "تحديد المواعيد ووصف مدة التنقل وتقدير الأسعار والأعداد.", "Horaires, durées et estimations.", "Termine und Schätzungen.", "Horarios y estimaciones.", "约时间、估计路程时间与金额。"),
            commonMistakes = "Using *三時間ごろ for a duration — always use 三時間くらい.",
            exceptions = "Both くらい and ぐらい are completely correct and interchangeable in speech.",
            similarPatterns = listOf("〜から〜まで", "約"),
            detailedComparison = "Point on the clock (7:00) → ごろ. Span of time (7 hours) → くらい/ぐらい.",
            memoryTip = "GOro = GO at a clock time. KuRAI = count roughly (quantities & spans).",
            exercise = exercise("「ここから空港までバスで一時間（＿＿＿）です。」",
                listOf("くらい", "ごろ", "だけ", "ずつ"), 0,
                mt("一時間 is a duration (not a clock time), so use くらい/ぐらい.", "一時間 مدة زمنية وليست ساعة محددة، لذا نستخدم くらい.", "Durée → くらい.", "Zeitspanne → くらい.", "Duración → くらい.", "一小时是时长，须用くらい。")),
            prerequisites = listOf("g_n5_006", "g_n5_029"),
            relatedIds = listOf("g_n5_055", "g_n5_054")
        ),
        lesson(
            id = "g_n5_051", orderIndex = 51, level = JlptLevel.N5,
            name = "誰も・何も・どこも", structure = "Question Word + も + Negative Verb",
            formation = "誰も〜ない (nobody) / 何も〜ない (nothing) / どこも〜ない (nowhere)",
            topic = "Negation",
            meaning = mt("nobody, nothing, nowhere (with negative verbs)", "لا أحد، لا شيء، لا مكان (مع النفي)", "personne, rien, nulle part", "niemand, nichts, nirgendwo", "nadie, nada, ningún lugar", "谁也不、什么也不、哪儿也不"),
            explanation = mt(
                "Pairing a question word with も and a negative verb expresses total negation: 誰もいません (no one is here), 何も食べません (eat nothing), どこへも行かない (go nowhere). With みんな/いつも equivalents like どの〜も, positive verbs mean 'every/all'.",
                "جمع أداة استفهام مع も وفعل منفي يعطي نفياً شاملاً: لا أحد، لا شيء، لا مكان.",
                "Mot interrogatif + も + verbe négatif = négation totale.",
                "Fragewort + も + Verneinung = Totalverneinung.",
                "Interrogativo + も + negativo = negación total.",
                "疑问词＋も＋否定动词表示全面否定。"
            ),
            politeForm = "部屋には誰もいません。", casualForm = "何も食べてない。",
            positiveForm = "みんな / 全部 / どこでも", negativeForm = "誰も〜ない / 何も〜ない",
            conjugations = listOf(
                conj("People", "誰も来ませんでした", "誰も来なかった"),
                conj("Things / Place", "何もありません / どこにも行きません", "何もない")
            ),
            examples = listOf(
                ex("昨日は疲れていたので、どこにも行きませんでした。", "昨日[きのう]は疲[つか]れていたので、どこにも行[い]きませんでした。",
                    mt("Because I was tired yesterday, I didn't go anywhere.", "لأنني كنت متعباً أمس لم أذهب إلى أي مكان.", "Fatigué hier, je ne suis allé nulle part.", "Weil ich müde war, ging ich nirgendwohin.", "Como estaba cansado, no fui a ningún sitio.", "昨天因为累了，哪儿也没去。"),
                    "Kinō wa tsukarete ita node, doko ni mo ikimasen deshita."),
                ex("冷蔵庫に何もありません。", "冷蔵庫[れいぞうこ]に何[なに]もありません。",
                    mt("There is nothing in the refrigerator.", "لا يوجد شيء في الثلاجة.", "Il n'y a rien dans le frigo.", "Im Kühlschrank ist nichts.", "No hay nada en la nevera.", "冰箱里什么也没有。"),
                    "Reizōko ni nani mo arimasen.")
            ),
            usageSituations = mt("Answering 'did anyone come?', 'what did you buy?', or 'where did you go?' negatively.", "النفي الشامل للأشخاص والأشياء والأماكن.", "Négation totale quotidienne.", "Alltagsverneinung.", "Negación total.", "日常全面否定表达。"),
            commonMistakes = "Keeping が/を before も (*誰がも or *何をも). Drop が/を and use 誰も / 何も (keep に/へ before も: どこにも/どこへも).",
            exceptions = "With positive verbs, でも means 'any' (誰でも, 何でも, どこでも).",
            similarPatterns = listOf("の・と・や・も", "〜だけ / 〜しか〜ない"),
            detailedComparison = "Question + も + Neg = NO-one / NO-thing / NO-where. Question + でも + Pos = ANY-one / ANY-thing / ANY-where.",
            memoryTip = "Q-word + も + ない = absolute ZERO!",
            exercise = exercise("「朝は時間がなくて、（＿＿＿）食べませんでした。」",
                listOf("何も", "何でも", "誰も", "どこも"), 0,
                mt("Nothing (object) + negative verb → 何も.", "لا شيء مع فعل منفي = 何も.", "Rien avec négation : 何も.", "Nichts mit Verneinung: 何も.", "Nada con negativo: 何も.", "什么也没吃用何も。")),
            prerequisites = listOf("g_n5_007", "g_n5_008", "g_n5_014"),
            relatedIds = listOf("g_n5_031")
        ),
        lesson(
            id = "g_n5_052", orderIndex = 52, level = JlptLevel.N5,
            name = "〜中（じゅう）", structure = "Time / Place Noun + 中（じゅう）",
            formation = "一日中 (all day) / 世界中 (all over the world) / 日本中 (all over Japan)",
            topic = "Time & Place",
            meaning = mt("all through, throughout (time); all over (place)", "طوال (الوقت) / في جميع أنحاء (المكان)", "tout au long de / partout dans", "den ganzen... / in ganz...", "durante todo / por todo", "整个……期间 / 遍及……"),
            explanation = mt(
                "Attached to a time span, 中（じゅう） means 'throughout the entire period'. Attached to a place, it means 'all across / everywhere in'. Contrast with 中（ちゅう） meaning 'in the middle of doing'.",
                "تدل مع الزمن على استمرار الحدث طوال المدة، ومع المكان على الانتشار في كل أنحائه. تُقرأ هنا じゅう.",
                "Exprime la totalité d'une période ou d'un lieu (lu じゅう).",
                "Drückt die Gesamtheit einer Zeit oder eines Ortes aus.",
                "Indica totalidad en tiempo o lugar.",
                "接时间表示整个期间，接地点表示遍及各地，读作じゅう。"
            ),
            politeForm = "一日中雨でした。", casualForm = "一日中寝てた。",
            positiveForm = "N + 中（じゅう）", negativeForm = "N + 中（じゅう）〜ない",
            conjugations = listOf(
                conj("Time (じゅう)", "一日中 / 一年中 / 今月中", "ずっと"),
                conj("Place (じゅう)", "世界中 / 日本中 / 部屋中", "あちこち")
            ),
            examples = listOf(
                ex("今日は一日中ずっと雨が降っています。", "今日[きょう]は一日中[いちにちじゅう]ずっと雨[あめ]が降[ふ]っています。",
                    mt("It has been raining all day long today.", "المطر يهطل طوال اليوم.", "Il pleut toute la journée.", "Es regnet den ganzen Tag.", "Llueve todo el día.", "今天下了一整天的雨。"),
                    "Kyō wa ichinichijū zutto ame ga futte imasu."),
                ex("この歌は世界中で人気があります。", "この歌[うた]は世界中[せかいじゅう]で人気[にんき]があります。",
                    mt("This song is popular all over the world.", "هذه الأغنية مشهورة في جميع أنحاء العالم.", "Cette chanson est populaire dans le monde entier.", "Dieses Lied ist weltweit beliebt.", "Esta canción es popular en todo el mundo.", "这首歌在全世界都很受欢迎。"),
                    "Kono uta wa sekaijū de ninki ga arimasu.")
            ),
            usageSituations = mt("Talking about weather, travel, global trends, and cleaning the whole house (家中).", "الحديث عن الطقس والسفر والانتشار العالمي.", "Météo, durée et étendue.", "Wetter, Dauer und Verbreitung.", "Clima, duración y alcance.", "谈论全天天气、全世界流行等。"),
            commonMistakes = "Reading 一日中 as *いちにちちゅう instead of いちにちじゅう. Active actions (勉強中, 会議中) use ちゅう!",
            exceptions = "No extra に is usually needed after time words with 中 (一日中働いた).",
            similarPatterns = listOf("〜中（ちゅう）", "〜にわたって"),
            detailedComparison = "じゅう = ALL through / ALL over (scope). ちゅう = IN THE MIDDLE of (ongoing event).",
            memoryTip = "JU-U = spans the whole area/day like JUice spilled everywhere!",
            exercise = exercise("「去年の冬は一週間（＿＿＿）雪が降りました。」",
                listOf("じゅう", "だけ", "ごろ", "ずつ"), 0,
                mt("Throughout the whole week → 一週間じゅう.", "طوال الأسبوع = 一週間じゅう.", "Toute la semaine : じゅう.", "Die ganze Woche: じゅう.", "Toda la semana: じゅう.", "整个星期用じゅう。")),
            prerequisites = listOf("g_n5_006", "g_n5_029"),
            relatedIds = listOf("g_n5_055")
        ),
        lesson(
            id = "g_n5_053", orderIndex = 53, level = JlptLevel.N5,
            name = "もう〜ました", structure = "もう + Verb(た/ました)",
            formation = "もう + past verb (already did) | Answer: はい、もう〜ました / いいえ、まだです",
            topic = "Aspect & Time",
            meaning = mt("already [did] (paired with まだ〜ていません for 'not yet')", "لقد فعلت بالفعل (مقابل: ليس بعد)", "avoir déjà fait (opposé à pas encore)", "schon gemacht (vs. noch nicht)", "ya haber hecho (vs todavía no)", "已经……了（与“まだ〜ていません”对应）"),
            explanation = mt(
                "もう with a past verb signals an action is already finished. When asked もう〜ましたか, answer positively with はい、もう〜ました, or negatively with いいえ、まだです / いいえ、まだ〜ていません (NEVER *もう〜ませんでした).",
                "もう مع الماضي تدل على إنجاز الفعل بالفعل. عند النفي في الجواب نستخدم まだ〜ていません وليس もう.",
                "もう + passé = déjà fait ; réponse négative = まだです.",
                "もう + Vergangenheit = schon; verneint mit まだです.",
                "もう + pasado = ya; negativo con まだです.",
                "もう＋过去式表示已经完成；否定回答必须用まだ〜ていません。"
            ),
            politeForm = "もう宿題をしました。", casualForm = "もう宿題やったよ。",
            positiveForm = "もう〜ました", negativeForm = "まだ〜ていません (not yet)",
            conjugations = listOf(
                conj("Question", "もう食べましたか", "もう食べた？"),
                conj("Yes / No", "はい、もう食べました", "いいえ、まだ食べていません")
            ),
            examples = listOf(
                ex("もう昼ごはんを食べましたか。 — はい、もう食べました。", "もう昼[ひる]ごはんを食[た]べましたか。 — はい、もう食[た]べました。",
                    mt("Have you already eaten lunch? — Yes, I already ate.", "هل تناولت الغداء بالفعل؟ — نعم.", "As-tu déjà déjeuné ? — Oui, déjà.", "Hast du schon zu Mittag gegessen? — Ja.", "¿Ya almorzaste? — Sí, ya comí.", "你已经吃午饭了吗？——是的，已经吃了。"),
                    "Mō hirugohan o tabemashita ka. — Hai, mō tabemashita."),
                ex("レポートはもう出しましたか。 — いいえ、まだです。", "レポートはもう出[だ]しましたか。 — いいえ、まだです。",
                    mt("Have you submitted the report yet? — No, not yet.", "هل سلّمت التقرير؟ — لا، ليس بعد.", "As-tu rendu le rapport ? — Pas encore.", "Bericht schon abgegeben? — Noch nicht.", "¿Ya entregaste el informe? — Aún no.", "报告交了吗？——还没呢。"),
                    "Repōto wa mō dashimashita ka. — Iie, mada desu.")
            ),
            usageSituations = mt("Checking tasks, meals, homework, and daily milestones.", "التحقق من إنجاز المهام والواجبات والوجبات.", "Vérifier les tâches.", "Aufgaben abfragen.", "Confirmar tareas.", "确认任务、作业、吃饭是否完成。"),
            commonMistakes = "Answering もう〜ましたか with *いいえ、もう食べませんでした — always switch to まだ!",
            exceptions = "もう + negative (もう食べません) changes meaning to 'not anymore'.",
            similarPatterns = listOf("まだ〜ていません"),
            detailedComparison = "もう + past = already. もう + non-past negative = no longer / anymore. まだ + ていない = not yet.",
            memoryTip = "もう? (Already?) → YES: もう! / NO: まだ!",
            exercise = exercise("「もう宿題をしましたか。」—「いいえ、（＿＿＿）。」",
                listOf("まだです", "もうしませんでした", "まだました", "もうです"), 0,
                mt("The natural negative reply to もう〜ましたか is まだです or まだ〜ていません.", "الجواب المنفي الطبيعي هو まだです.", "Réponse négative : まだです.", "Verneinende Antwort: まだです.", "Respuesta negativa: まだです.", "否定回答用まだです。")),
            prerequisites = listOf("g_n5_016", "g_n5_041"),
            relatedIds = listOf("g_n5_041")
        ),
        lesson(
            id = "g_n5_054", orderIndex = 54, level = JlptLevel.N5,
            name = "Basic Counters (〜つ・〜枚・〜本・〜冊・〜匹・〜台・〜人・〜回)", structure = "Number + Counter + (Particle) + Verb",
            formation = "Place counters directly before the verb (りんごを三つ買いました)",
            topic = "Counters",
            meaning = mt("essential Japanese counters for objects, people, animals, and frequency", "عدادات الأسماء الأساسية في اليابانية", "classificateurs essentiels N5", "wichtige Zählwörter (N5)", "clasificadores básicos N5", "N5核心量词（个/张/根/本/只/台/人/次）"),
            explanation = mt(
                "Japanese attaches shape- or type-based counters to numbers: 〜つ (general 1–10), 〜人 (people), 〜枚 (flat), 〜本 (long/cylindrical), 〜冊 (books), 〜匹 (small animals), 〜台 (machines/cars), 〜回 (times).",
                "تستخدم اليابانية عدادات بحسب الشكل والنوع: つ للأشياء العامة، 人 للأشخاص، 枚 للمسطحات، 本 للأسطوانيات، 冊 للكتب، 匹 للحيوانات الصغيرة، 台 للآلات، و回 للمرات.",
                "Les classificateurs dépendent de la forme ou catégorie.",
                "Zählwörter richten sich nach Form oder Kategorie.",
                "Los clasificadores varían según forma o categoría.",
                "日语根据物体形状和类别使用不同量词。"
            ),
            politeForm = "りんごを三つ買いました。", casualForm = "犬が一匹いる。",
            positiveForm = "Nを Counter + V", negativeForm = "一つも〜ない (not even one)",
            conjugations = listOf(
                conj("People / General", "一人・二人・三人", "一つ・二つ・三つ・四つ"),
                conj("Shape / Type", "一枚・一本・一冊", "一匹・一台・一回")
            ),
            examples = listOf(
                ex("切手を五枚と封筒を二冊買いました。", "切手[きって]を五枚[ごまい]と封筒[ふうとう]を二冊[にさつ]買[か]いました。",
                    mt("I bought five stamps and two packs of envelopes.", "اشتريت خمسة طوابع ومجموعتين من الأظرف.", "J'ai acheté cinq timbres et deux paquets d'enveloppes.", "Ich kaufte fünf Briefmarken und zwei Hefte Umschläge.", "Compré cinco sellos y dos paquetes de sobres.", "我买了五张邮票和两本信封册。"),
                    "Kitte o gomai to fūtō o nisatsu kaimashita."),
                ex("週末に映画を二回見ました。", "週末[しゅうまつ]に映画[えいが]を二回[にかい]見[み]ました。",
                    mt("I watched a movie twice on the weekend.", "شاهدت فيلماً مرتين في عطلة نهاية الأسبوع.", "J'ai vu un film deux fois ce week-end.", "Am Wochenende sah ich zweimal einen Film.", "Vi una película dos veces el fin de semana.", "周末看了两次电影。"),
                    "Shūmatsu ni eiga o nikai mimashita.")
            ),
            usageSituations = mt("Shopping, ordering food, counting family/pets, and telling frequency.", "التسوق والطلب وعدّ أفراد العائلة والحيوانات ومرات التكرار.", "Achats, famille et fréquence.", "Einkaufen, Familie und Häufigkeit.", "Compras, familia y frecuencia.", "购物点餐、数人数动物、说次数。"),
            commonMistakes = "Watch sound changes for 1/3/6/8: いっぽん, さんぼん, ろっぽん, はっぽん; いっぴき, さんびき; ひとり, ふたり.",
            exceptions = "General native counters ひとつ〜とお stop at 10; switch to Sino-Japanese counters for 11+.",
            similarPatterns = listOf("Numbers & Money (数字・〜円)"),
            detailedComparison = "Put the counter right after を/が (本を二冊買う), or connect with の before a noun (二冊の本).",
            memoryTip = "MAI = flat paper, HON = long stick/bottle, SATSU = bound book, DAI = device/car, HIKI = furry pet!",
            exercise = exercise("「本屋で辞書を二（＿＿＿）買いました。」",
                listOf("冊", "枚", "匹", "台"), 0,
                mt("Books and dictionaries are counted with 〜冊 (さつ).", "الكتب والقواميس تُعدّ بـ 冊.", "Les livres utilisent 冊.", "Bücher zählt man mit 冊.", "Los libros se cuentan con 冊.", "书和词典用量词冊。")),
            prerequisites = listOf("g_n5_005", "g_n5_009"),
            relatedIds = listOf("g_n5_055", "g_n5_056")
        ),
        lesson(
            id = "g_n5_055", orderIndex = 55, level = JlptLevel.N5,
            name = "Time & Calendar (〜時・〜分・〜月・〜日・〜曜日)", structure = "Number + 時/分/月/日/曜日 (+ に)",
            formation = "四時 (よじ), 七時 (しちじ), 九時 (くじ) | 四月 (しがつ), 七月 (しちがつ), 九月 (くがつ)",
            topic = "Time & Quantity",
            meaning = mt("telling clock time, months, days of the month, and weekdays", "قراءة الساعة والأشهر وأيام الشهر وأيام الأسبوع", "dire l'heure et la date", "Uhrzeit und Datum", "decir la hora y la fecha", "时间、月份、日期与星期表达"),
            explanation = mt(
                "Hours use 時 (watch よじ, しちじ, くじ) and minutes use 分 (ふん/ぷん with 半 for :30). Days 1–10 have special native readings (ついたち, ふつか, みっか... とおか). Specific times/dates take に; 今日/明日/毎日 do not.",
                "الساعة تُقرأ بـ 時 والدقائق بـ 分 و半 للنصف. الأيام من 1 إلى 10 لها قراءات يابانية خاصة.",
                "Heures, minutes et lectures spéciales des jours 1–10.",
                "Uhrzeit, Monate und besondere Tageslesungen 1–10.",
                "Horas, minutos y lecturas especiales de días 1–10.",
                "小时用時、分钟用分，1–10日有固有训读。"
            ),
            politeForm = "会議は四月三日午後二時半からです。", casualForm = "明日七時に集合ね。",
            positiveForm = "〜時に / 〜曜日に", negativeForm = "今日は〜ではない",
            conjugations = listOf(
                conj("Watch hours", "四時(よじ)・七時(しちじ)・九時(くじ)", "一時半(いちじはん)"),
                conj("Special days", "一日(ついたち)・二日(ふつか)・二十日(はつか)", "十四日(じゅうよっか)")
            ),
            examples = listOf(
                ex("誕生日は九月十四日です。", "誕生日[たんじょうび]は九月[くがつ]十四日[じゅうよっか]です。",
                    mt("My birthday is September 14th.", "عيد ميلادي في الرابع عشر من سبتمبر.", "Mon anniversaire est le 14 septembre.", "Mein Geburtstag ist am 14. September.", "Mi cumpleaños es el 14 de septiembre.", "我的生日是九月十四日。"),
                    "Tanjōbi wa kugatsu jūyokka desu."),
                ex("毎朝六時十五分に起きます。", "毎朝[まいあさ]六時[ろくじ]十五分[じゅうごふん]に起[お]きます。",
                    mt("I wake up at 6:15 every morning.", "أستيقظ الساعة 6:15 كل صباح.", "Je me lève à 6h15.", "Ich stehe um 6:15 Uhr auf.", "Me levanto a las 6:15.", "我每天早上六点十五分起床。"),
                    "Maiasa rokuji jūgofun ni okimasu.")
            ),
            usageSituations = mt("Scheduling appointments, reading train timetables, birthdays, and school calendars.", "تنظيم المواعيد وقراءة جداول القطارات وأعياد الميلاد.", "Horaires et rendez-vous.", "Termine und Fahrpläne.", "Horarios y fechas.", "约时间、看时刻表、说生日。"),
            commonMistakes = "Saying *よんじ (say よじ), *きゅうじ (say くじ), or *よんがつ (say しがつ).",
            exceptions = "二十歳 (はたち) and 二十日 (はつか) are classic irregular readings worth memorizing early.",
            similarPatterns = listOf("〜ごろ / 〜くらい", "〜から〜まで"),
            detailedComparison = "〜月 (がつ) = calendar month (April); 〜か月 = duration (4 months). 〜時 (じ) = o'clock; 〜時間 = hours long.",
            memoryTip = "4/7/9 are the special trio: YO-ji / SHICHI-ji / KU-ji!",
            exercise = exercise("「今の時刻は4時30分です。」正しい読み方は？",
                listOf("よじはん", "よんじさんじゅっぷん", "しじはん", "しじさんぷん"), 0,
                mt("4 o'clock is always よじ, and :30 is はん (半).", "الساعة الرابعة تُقرأ よじ والنصف はん.", "4h30 se lit よじはん.", "4:30 heißt よじはん.", "4:30 se lee よじはん.", "4点半读作よじはん。")),
            prerequisites = listOf("g_n5_006", "g_n5_008"),
            relatedIds = listOf("g_n5_050", "g_n5_056")
        ),
        lesson(
            id = "g_n5_056", orderIndex = 56, level = JlptLevel.N5,
            name = "Numbers & Money (数字・〜円)", structure = "Number + 円 / いくらですか",
            formation = "百 (100), 三百 (さんびゃく), 六百 (ろっぴゃく), 八百 (はっぴゃく) | 千 (1000), 三千 (さんぜん), 八千 (はっせん) | 一万 (10,000)",
            topic = "Numbers & Prices",
            meaning = mt("counting numbers up to 10,000+ and reading yen prices", "الأرقام حتى 10,000 وقراءة الأسعار بالين", "nombres jusqu'à 10 000+ et prix en yens", "Zahlen bis 10.000+ und Preise", "números hasta 10.000+ y precios", "万以内数字与日元价格"),
            explanation = mt(
                "Japanese groups large numbers by 10,000 (万), not 1,000! Memorize the sound shifts for 300/600/800 and 3,000/8,000, and always say いちまん for 10,000 (never just 万).",
                "تجمع اليابانية الأرقام الكبيرة بوحدة 10,000 (万) بدلاً من الألف. تذكّر التغيرات الصوتية في 300/600/800 و3000/8000.",
                "Les grands nombres se groupent par 10 000 (万).",
                "Große Zahlen gruppieren sich nach 10.000 (万).",
                "Los números grandes se agrupan por 10.000 (万).",
                "日语大数字以“万”进位，10000须说いちまん。"
            ),
            politeForm = "これは三千八百円です。", casualForm = "いくら？ — 八百円だよ。",
            positiveForm = "〜円です", negativeForm = "〜円じゃありません",
            conjugations = listOf(
                conj("Hundreds", "三百(さんびゃく) / 六百(ろっぴゃく)", "八百(はっぴゃく)"),
                conj("Thousands / 10k", "三千(さんぜん) / 八千(はっせん)", "一万(いちまん)")
            ),
            examples = listOf(
                ex("このかばんは六千三百円です。", "このかばんは六千三百円[ろくせんさんびゃくえん]です。",
                    mt("This bag is 6,300 yen.", "هذه الحقيبة بـ 6300 ين.", "Ce sac coûte 6 300 yens.", "Diese Tasche kostet 6.300 Yen.", "Este bolso cuesta 6.300 yenes.", "这个包六千三百日元。"),
                    "Kono kaban wa rokusen sanbyaku en desu."),
                ex("全部で一万二千円になります。", "全部[ぜんぶ]で一万二千円[いちまんにせんえん]になります。",
                    mt("The total comes to 12,000 yen.", "المجموع الكلي 12,000 ين.", "Le total est de 12 000 yens.", "Zusammen sind es 12.000 Yen.", "En total son 12.000 yenes.", "一共一万二千日元。"),
                    "Zenbu de ichiman nisen en ni narimasu.")
            ),
            usageSituations = mt("Paying at stores, asking prices (いくら), phone numbers, and budgets.", "الدفع في المتاجر والسؤال عن الأسعار وأرقام الهواتف.", "Achats et prix.", "Einkaufen und Preise.", "Compras y precios.", "购物问价、结账与报电话号码。"),
            commonMistakes = "Saying *せん円 without いち? Actually 1,000 IS せん (いちせん is rare), 100 IS ひゃく, whereas 10,000 MUST be いちまん!",
            exceptions = "Phone numbers read digits one by one, separating groups with の.",
            similarPatterns = listOf("Basic Counters"),
            detailedComparison = "100 = ひゃく, 1,000 = せん, 10,000 = いちまん (never bare まん).",
            memoryTip = "3-6-8 shift! san-BYAKU, rop-PYAKU, hap-PYAKU; san-ZEN, has-SEN!",
            exercise = exercise("「800円」の正しい読み方は？",
                listOf("はっぴゃくえん", "はちひゃくえん", "はっせんえん", "はちびゃくえん"), 0,
                mt("800 uses the geminated p-sound: はっぴゃく.", "العدد 800 يُقرأ はっぴゃく.", "800 se lit はっぴゃく.", "800 heißt はっぴゃく.", "800 se lee はっぴゃく.", "800读作はっぴゃく。")),
            prerequisites = listOf("g_n5_003", "g_n5_008"),
            relatedIds = listOf("g_n5_054", "g_n5_055")
        ),
        lesson(
            id = "g_n5_057", orderIndex = 57, level = JlptLevel.N5,
            name = "Position Words (上・下・前・後ろ・中・外・隣・近く・間)", structure = "Anchor Noun + の + Position Word + に / で",
            formation = "N1 の 上に N2 があります / います",
            topic = "Location",
            meaning = mt("on top, under, in front, behind, inside, outside, next to, near, between", "فوق، تحت، أمام، خلف، داخل، خارج، بجانب، قرب، بين", "sur, sous, devant, derrière, dedans, à côté, entre", "auf, unter, vor, hinter, in, neben, zwischen", "encima, debajo, delante, detrás, dentro, al lado, entre", "上/下/前/后/里/外/旁/附近/之间"),
            explanation = mt(
                "Japanese expresses prepositions like 'on', 'under', and 'between' as nouns linked by の: 机の上 (top of the desk), 駅と銀行の間 (between the station and bank). Then add に (existence) or で (action).",
                "تُصاغ ظروف المكان كأسماء موصولة بـ の: 机の上 (فوق المكتب)، 駅と銀行の間 (بين المحطة والبنك).",
                "Les prépositions de lieu fonctionnent comme des noms reliés par の.",
                "Ortsangaben sind Nomen, die mit の verknüpft werden.",
                "Las posiciones funcionan como sustantivos unidos con の.",
                "方位词在日语中是名词，需用の连接参照物。"
            ),
            politeForm = "箱の中に猫がいます。", casualForm = "机の下にあるよ。",
            positiveForm = "A の 上に B がある", negativeForm = "A の 上に B はない",
            conjugations = listOf(
                conj("Single anchor", "机の上 / いすの下 / 家の前", "駅の近く / 銀行の隣"),
                conj("Two anchors", "AとBの間（あいだ）に", "真ん中（まんなか）に")
            ),
            examples = listOf(
                ex("郵便局は銀行と図書館の間にあります。", "郵便局[ゆうびんきょく]は銀行[ぎんこう]と図書館[としょかん]の間[あいだ]にあります。",
                    mt("The post office is between the bank and the library.", "مكتب البريد بين المصرف والمكتبة.", "La poste est entre la banque et la bibliothèque.", "Die Post liegt zwischen Bank und Bibliothek.", "Correos está entre el banco y la biblioteca.", "邮局在银行和图书馆之间。"),
                    "Yūbinkyoku wa ginkō to toshokan no aida ni arimasu."),
                ex("私の席は窓の隣です。", "私[わたし]の席[せき]は窓[まど]の隣[となり]です。",
                    mt("My seat is next to the window.", "مقعدي بجانب النافذة.", "Ma place est à côté de la fenêtre.", "Mein Platz ist neben dem Fenster.", "Mi asiento está junto a la ventana.", "我的座位在窗户旁边。"),
                    "Watashi no seki wa mado no tonari desu.")
            ),
            usageSituations = mt("Finding lost items, describing rooms, giving street directions, and arranging seating.", "العثور على الأشياء ووصف الغرف وإرشاد المارة.", "Localisation et itinéraires.", "Wegbeschreibung und Räume.", "Ubicación y direcciones.", "找东西、描述房间和问路指路。"),
            commonMistakes = "Omitting の between the noun and position word (*机上にある is overly literary for N5).",
            exceptions = "Use 隣（となり） for items right next to each other (same kind/row); 横（よこ） for generally beside.",
            similarPatterns = listOf("います / あります", "に・で・へ"),
            detailedComparison = "近く = generally nearby. 横 = to the side. 隣 = immediately adjacent neighbor.",
            memoryTip = "Anchor + の + Position Noun + に (pin) / で (action).",
            exercise = exercise("「銀行（＿＿＿）郵便局の後ろに公園があります。」",
                listOf("と", "を", "に", "へ"), 0,
                mt("Connect two anchors (bank and post office) with と.", "نربط المعلمين بـ と.", "Relier deux repères avec と.", "Zwei Bezugspunkte mit と.", "Une dos referencias con と.", "连接两个参照物用と。")),
            prerequisites = listOf("g_n5_006", "g_n5_007", "g_n5_009"),
            relatedIds = listOf("g_n5_042")
        ),
        lesson(
            id = "g_n5_058", orderIndex = 58, level = JlptLevel.N5,
            name = "Adverbs of Frequency (いつも・よく・ときどき・あまり・ぜんぜん)", structure = "Adverb + Verb (Negative for あまり / ぜんぜん)",
            formation = "Positive: いつも / よく / ときどき | Negative: あまり〜ない / ぜんぜん〜ない",
            topic = "Adverbs",
            meaning = mt("always, often, sometimes, not very/often, not at all", "دائماً، غالباً، أحياناً، نادراً، أبداً", "toujours, souvent, parfois, peu, pas du tout", "immer, oft, manchmal, kaum, gar nicht", "siempre, a menudo, a veces, poco, nunca", "总是、经常、有时、不太、完全不"),
            explanation = mt(
                "Scale of frequency from 100% to 0%: いつも (always), よく (often), ときどき (sometimes) pair with positive verbs. あまり (not very/often) and ぜんぜん (not at all) MUST pair with negative verbs.",
                "تدرج التكرار من 100% إلى 0%: いつも، よく، ときどき مع الإثبات. أما あまり وぜんぜん فتتطلبان فعلاً منفياً دائماً.",
                "いつも/よく/ときどき (positif) vs あまり/ぜんぜん (négatif).",
                "Positiv vs. negativ (あまり/ぜんぜん verlangen Verneinung).",
                "Positivo vs negativo (あまり/ぜんぜん exigen negación).",
                "いつも/よく/ときどき接肯定；あまり/ぜんぜん必须接否定。"
            ),
            politeForm = "テレビはあまり見ません。", casualForm = "ぜんぜん分からない。",
            positiveForm = "いつも / よく / ときどき + V", negativeForm = "あまり / ぜんぜん + Vない",
            conjugations = listOf(
                conj("Positive", "いつも食べます / よく行きます", "ときどき飲みます"),
                conj("Negative", "あまり買いません / ぜんぜん知りません", "ぜんぜん寒くない")
            ),
            examples = listOf(
                ex("平日はあまりゲームをしません。", "平日[へいじつ]はあまりゲームをしません。",
                    mt("I don't play games very often on weekdays.", "لا ألعب الألعاب كثيراً في أيام الأسبوع.", "Je joue rarement en semaine.", "Werktags spiele ich kaum.", "No juego mucho entre semana.", "工作日我不太玩游戏。"),
                    "Heijitsu wa amari gēmu o shimasen."),
                ex("ときどき友達とカフェへ行きます。", "ときどき友達[ともだち]とカフェへ行[い]きます。",
                    mt("Sometimes I go to a café with friends.", "أذهب أحياناً إلى المقهى مع أصدقائي.", "Je vais parfois au café avec des amis.", "Manchmal gehe ich mit Freunden ins Café.", "A veces voy a una cafetería con amigos.", "有时我和朋友去咖啡馆。"),
                    "Tokidoki tomodachi to kafe e ikimasu.")
            ),
            usageSituations = mt("Describing daily routines, hobbies, eating habits, and preferences.", "وصف الروتين اليومي والهوايات والعادات.", "Habitudes et routines.", "Gewohnheiten und Alltag.", "Hábitos y rutinas.", "描述日常习惯与爱好频率。"),
            commonMistakes = "Saying *あまり食べます or *ぜんぜん分かります (always end with negative 〜ません/〜ない!).",
            exceptions = "In modern casual slang, young speakers occasionally say ぜんぜん大丈夫, though textbooks require negative.",
            similarPatterns = listOf("〜回"),
            detailedComparison = "あまり = ~15% (not much). ぜんぜん = 0% (not at all).",
            memoryTip = "Amari & Zenzen are glued to NAI (negative)!",
            exercise = exercise("「朝ごはんは（＿＿＿）食べません。」",
                listOf("あまり", "いつも", "よく", "ときどき"), 0,
                mt("Because the verb is negative (食べません), choose あまり.", "لأن الفعل منفي نختار あまり.", "Avec négation, choisissez あまり.", "Mit Verneinung: あまり.", "Con negativo: あまり.", "否定动词前用あまり。")),
            prerequisites = listOf("g_n5_010", "g_n5_014"),
            relatedIds = listOf("g_n5_051")
        ),
        lesson(
            id = "g_n5_059", orderIndex = 59, level = JlptLevel.N5,
            name = "〜のほう / 〜と〜とどちらが", structure = "Aと Bと どちらが Adj ですか。— Aのほうが Adj です。",
            formation = "N1 と N2 と どちらが + Adj | Answer: N1 のほうが + Adj (or どちらも)",
            topic = "Comparisons",
            meaning = mt("which of the two is more ~? — X is more ~", "أيهما أكثر...؟ — X أكثر...", "lequel des deux est plus... ? — X est plus...", "was von beiden ist ...er? — X ist ...er", "¿cuál de los dos es más...? — X es más...", "A和B哪个更……？——A更……"),
            explanation = mt(
                "The classic N5 question-and-answer frame for comparing exactly two items. どちらが asks which one; のほうが points to the winning side. Use どちらも when both are equal.",
                "الصيغة القياسية للمقارنة بين خيارين: نسأل بـ どちらが ونجيب بـ のほうが. وإذا تساويا نقول どちらも.",
                "Comparaison directe entre deux choix.",
                "Vergleichsfrage und Antwort für zwei Dinge.",
                "Pregunta y respuesta para comparar dos opciones.",
                "二者比较的标准问答句型，平手用どちらも。"
            ),
            politeForm = "バスと電車とどちらが速いですか。", casualForm = "どっちが好き？ — こっちのほう。",
            positiveForm = "Aのほうが 〜です", negativeForm = "どちらも 〜です (both)",
            conjugations = listOf(
                conj("Question", "肉と魚とどちらが好きですか", "夏と冬とどっちがいい？"),
                conj("Answer", "魚のほうが好きです", "どちらも好きです")
            ),
            examples = listOf(
                ex("東京と大阪とどちらが大きいですか。 — 東京のほうが大きいです。", "東京[とうきょう]と大阪[おおさか]とどちらが大[おお]きいですか。 — 東京[とうきょう]のほうが大[おお]きいです。",
                    mt("Between Tokyo and Osaka, which is bigger? — Tokyo is bigger.", "أيهما أكبر طوكيو أم أوساكا؟ — طوكيو أكبر.", "Entre Tokyo et Osaka, laquelle est plus grande ? — Tokyo.", "Tokio oder Osaka, was ist größer? — Tokio.", "¿Qué es más grande, Tokio u Osaka? — Tokio.", "东京和大阪哪个更大？——东京更大。"),
                    "Tōkyō to Ōsaka to dochira ga ōkii desu ka. — Tōkyō no hō ga ōkii desu."),
                ex("犬と猫とどちらが好きですか。 — どちらも好きです。", "犬[いぬ]と猫[ねこ]とどちらが好[す]きですか。 — どちらも好[す]きです。",
                    mt("Do you prefer dogs or cats? — I like both.", "هل تفضل الكلاب أم القطط؟ — أحب كليهما.", "Chiens ou chats ? — J'aime les deux.", "Hunde oder Katzen? — Ich mag beide.", "¿Perros o gatos? — Me gustan ambos.", "你喜欢狗还是猫？——两个都喜欢。"),
                    "Inu to neko to dochira ga suki desu ka. — Dochira mo suki desu.")
            ),
            usageSituations = mt("Comparing cities, food, travel options, seasons, and preferences.", "المقارنة بين المدن والأطعمة ووسائل النقل والفصول.", "Comparer deux options.", "Zwei Optionen vergleichen.", "Comparar dos opciones.", "比较城市、食物、交通方式和季节。"),
            commonMistakes = "Using *もっと instead of のほうが in the direct reply (東京のほうが大きい is standard).",
            exceptions = "For 3 or more items, switch from どちら to どれ/どこ/いつ/だれ + が一番.",
            similarPatterns = listOf("より / いちばん", "こちら・そちら・あちら・どちら"),
            detailedComparison = "2 items → どちらが / のほうが. 3+ items → 一番.",
            memoryTip = "HO-u = the 'side/direction' that wins the comparison!",
            exercise = exercise("「夏と冬とどちらが寒いですか。」—「冬の（＿＿＿）寒いです。」",
                listOf("ほうが", "いちばん", "より", "ほど"), 0,
                mt("Answer どちらが with [choice]のほうが.", "نجيب على どちらが باستخدام のほうが.", "Répondez avec のほうが.", "Antwort mit のほうが.", "Responde con のほうが.", "回答どちらが时用……のほうが。")),
            prerequisites = listOf("g_n5_027", "g_n5_044"),
            relatedIds = listOf("g_n5_027")
        ),
        lesson(
            id = "g_n5_060", orderIndex = 60, level = JlptLevel.N5,
            name = "〜をください vs 〜をお願いします", structure = "Noun + をください / Noun + をお願いします",
            formation = "Counter follows を: コーヒーを一つください | Service/Ticket: 切符をお願いします",
            topic = "Requests",
            meaning = mt("please give me (tangible item) vs. please handle/provide (item or service)", "أعطني من فضلك مقابل أرجو/لو سمحت (للطلب والخدمة)", "donnez-moi svp vs s'il vous plaît (service)", "bitte geben Sie mir vs. bitte (Service)", "deme por favor vs por favor (servicio)", "请给我（物品）与拜托了（物品/服务）"),
            explanation = mt(
                "〜をください directly asks for a concrete item (お水をください). 〜をお願いします works for both items and services, phone requests, or abstract help (お会計をお願いします), sounding slightly softer and more polite.",
                "をください لطلب الأشياء الملموسة مباشرة. お願いします تصلح للأشياء والخدمات والاتصالات وتبدو أكثر لباقة.",
                "をください pour un objet ; お願いします pour un objet ou service (plus poli).",
                "をください für Dinge; お願いします für Dinge & Dienste.",
                "をください para objetos; お願いします para servicios/cortesía.",
                "をください用于要具体物品；お願いします可用于物品和服务，语气更委婉。"
            ),
            politeForm = "メニューをください。 / お会計をお願いします。", casualForm = "水、ちょうだい。",
            positiveForm = "Nをください / Nをお願いします", negativeForm = "結構です (no thank you)",
            conjugations = listOf(
                conj("Ordering items", "ラーメンを一つください", "これをください"),
                conj("Service / Polite", "領収書をお願いします", "もう一度お願いします")
            ),
            examples = listOf(
                ex("すみません、お水を二つください。", "すみません、お水[みず]を二[ふた]つください。",
                    mt("Excuse me, two glasses of water, please.", "عفواً، كوبان من الماء من فضلك.", "Deux verres d'eau, s'il vous plaît.", "Zwei Gläser Wasser, bitte.", "Dos vasos de agua, por favor.", "不好意思，请给我两杯水。"),
                    "Sumimasen, omizu o futatsu kudasai."),
                ex("お会計をお願いします。", "お会計[かいけい]をお願[ねが]いします。",
                    mt("The check/bill, please.", "الحساب من فضلك.", "L'addition, s'il vous plaît.", "Die Rechnung, bitte.", "La cuenta, por favor.", "麻烦结账。"),
                    "Okaikei o onegai shimasu.")
            ),
            usageSituations = mt("Restaurants, shops, hotels, taxis, and asking for the check or receipt.", "المطاعم والمتاجر والفنادق وسيارات الأجرة.", "Restaurants, boutiques et services.", "Restaurants und Geschäfte.", "Restaurantes y tiendas.", "餐厅点餐、商店买东西、酒店服务。"),
            commonMistakes = "Saying *タクシーをください — use タクシーをお願いします for a service/call.",
            exceptions = "With verbs, use 〜てください (never *〜をお願いします directly after a verb).",
            similarPatterns = listOf("〜てください", "〜ましょうか"),
            detailedComparison = "ください = give me (physical object). お願いします = please handle/provide (more flexible & polite).",
            memoryTip = "Concrete object → ください or お願いします. Service/bill/phone → お願いします!",
            exercise = exercise("レストランで支払う時：「すみません、お会計を（＿＿＿）。」",
                listOf("お願いします", "食べます", "見ます", "行きます"), 0,
                mt("For paying the bill (a service), say お会計をお願いします.", "لطلب الحساب نستخدم お願いします.", "Pour l'addition : お願いします.", "Für die Rechnung: お願いします.", "Para la cuenta: お願いします.", "结账服务用お願いします。")),
            prerequisites = listOf("g_n5_005", "g_n5_018"),
            relatedIds = listOf("g_n5_018", "g_n5_054")
        ),
        lesson(
            id = "g_n5_061", orderIndex = 61, level = JlptLevel.N5,
            name = "〜といっしょに", structure = "Person / Noun + と + 一緒に + Verb",
            formation = "Person + と + 一緒に (issho ni) + Action",
            topic = "Particles",
            meaning = mt("together with (someone)", "معاً / برفقة (شخص ما)", "ensemble avec", "zusammen mit", "junto con", "和……一起"),
            explanation = mt(
                "Adds 一緒に (together) after the companion particle と to emphasize doing an activity side by side. Opposite of 一人で (alone).",
                "تضيف 一緒に بعد حرف と للتأكيد على القيام بالفعل برفقة شخص معاً. عكسها 一人で (وحدي).",
                "Renforce と pour souligner une action partagée.",
                "Verstärkt と: gemeinsam mit jemandem.",
                "Refuerza と para indicar acción compartida.",
                "在と后加一緒に强调共同行动，反义表达是一人で。"
            ),
            politeForm = "家族と一緒に旅行します。", casualForm = "友達と一緒に食べる。",
            positiveForm = "Nと一緒に V", negativeForm = "一人で V (alone)",
            conjugations = listOf(
                conj("Together", "母と一緒に買い物する", "一緒に勉強しましょう"),
                conj("Alone", "一人で行きます", "一人で住んでいます")
            ),
            examples = listOf(
                ex("日曜日、友達と一緒に公園で走りました。", "日曜日[にちようび]、友達[ともだち]と一緒[いっしょ]に公園[こうえん]で走[はし]りました。",
                    mt("On Sunday I ran in the park together with a friend.", "ركضت في الحديقة مع صديق يوم الأحد.", "Dimanche j'ai couru au parc avec un ami.", "Am Sonntag lief ich mit einem Freund im Park.", "El domingo corrí en el parque con un amigo.", "周日我和朋友一起在公园跑步了。"),
                    "Nichiyōbi, tomodachi to issho ni kōen de hashirimashita."),
                ex("よかったら、一緒にお茶を飲みませんか。", "よかったら、一緒[いっしょ]にお茶[ちゃ]を飲[の]みませんか。",
                    mt("If you like, won't you have tea together?", "إذا كنت تمانع، ألا نشرب الشاي معاً؟", "Si tu veux, prenons un thé ensemble.", "Wollen wir zusammen Tee trinken?", "¿Tomamos té juntos?", "如果方便的话，一起喝杯茶吗？"),
                    "Yokattara, issho ni ocha o nomimasen ka.")
            ),
            usageSituations = mt("Inviting friends, talking about weekend activities, and family trips.", "دعوة الأصدقاء ووصف أنشطة نهاية الأسبوع والرحلات.", "Invitations et sorties.", "Einladungen und Freizeit.", "Invitaciones y planes.", "邀约朋友、介绍同行人与活动。"),
            commonMistakes = "Saying *一人と一緒に — 一人 uses で (一人で = by myself).",
            exceptions = "If the companion is already obvious from context, just say 一緒に〜ましょう.",
            similarPatterns = listOf("の・と・や・も", "〜ましょう / 〜ませんか"),
            detailedComparison = "と alone = with X. と一緒に = actively together with X.",
            memoryTip = "いっしょ (1st place / same spot) + に = doing it in the same spot together!",
            exercise = exercise("「兄（＿＿＿）一緒に映画を見ました。」",
                listOf("と", "を", "に", "へ"), 0,
                mt("Use と before 一緒に to mark the companion.", "نستخدم と قبل 一緒に لتحديد المرافق.", "Devant 一緒に, utilisez と.", "Vor 一緒に steht と.", "Antes de 一緒に va と.", "一緒に前用助词と。")),
            prerequisites = listOf("g_n5_007", "g_n5_025"),
            relatedIds = listOf("g_n5_025")
        ),
        lesson(
            id = "g_n5_062", orderIndex = 62, level = JlptLevel.N5,
            name = "〜ずつ", structure = "Counter / Quantity + ずつ",
            formation = "一つずつ (one by one) / 二枚ずつ (two each) / 少しずつ (little by little)",
            topic = "Counters",
            meaning = mt("each, apiece, at a time (equal distribution / gradual step)", "لكل واحد / بالتدريج (كل مرة بمقدار)", "chacun / petit à petit", "je / jeweils / nach und nach", "cada uno / poco a poco", "各…… / 每次……（平均分配或循序渐进）"),
            explanation = mt(
                "Indicates equal amounts distributed per person/time, or steady step-by-step progress: 毎日十個ずつ覚える (memorize 10 words each day), 少しずつ上手になる (improve little by little).",
                "تدل على التوزيع المتساوي لكل فرد أو كل مرة، أو التدرج خطوة بخطوة: 毎日少しずつ (قليلاً كل يوم).",
                "Indique une distribution égale ou progression régulière.",
                "Zeigt gleiche Verteilung oder schrittweisen Fortschritt.",
                "Indica reparto igual o avance gradual.",
                "表示均等分配，或“每次……/一点一点地”。"
            ),
            politeForm = "毎日少しずつ練習します。", casualForm = "一つずつ食べてね。",
            positiveForm = "Quantity + ずつ", negativeForm = "少しずつ進める",
            conjugations = listOf(
                conj("Step by step", "少しずつ / 一つずつ", "一人一個ずつ")
            ),
            examples = listOf(
                ex("毎日漢字を五つずつ勉強しています。", "毎日[まいにち]漢字[かんじ]を五[いつ]つずつ勉強[べんきょう]しています。",
                    mt("I study five kanji each day.", "أدرس خمسة أحرف كانجي كل يوم.", "J'étudie cinq kanji par jour.", "Ich lerne jeden Tag fünf Kanji.", "Estudio cinco kanji al día.", "我每天学五个汉字。"),
                    "Mainichi kanji o itsutsu zutsu benkyō shite imasu."),
                ex("この薬は一日に三回、一錠ずつ飲んでください。", "この薬[くすり]は一日[いちにち]に三回[さんかい]、一錠[いちじょう]ずつ飲[の]んでください。",
                    mt("Please take one tablet of this medicine at a time, three times a day.", "تناول قرصاً واحداً في كل مرة، ثلاث مرات يومياً.", "Prenez un comprimé à la fois, trois fois par jour.", "Dreimal täglich je eine Tablette einnehmen.", "Toma una pastilla cada vez, tres veces al día.", "这个药请一天三次、每次吃一片。"),
                    "Kono kusuri wa ichinichi ni sankai, ichijō zutsu nonde kudasai.")
            ),
            usageSituations = mt("Study habits, sharing snacks, medicine dosage, and steady progress.", "عادات الدراسة وتقسيم الحصص وجرعات الدواء.", "Dosage, partage et progrès.", "Dosierung und Fortschritt.", "Dosis y progreso.", "学习计划、分物品、服药说明。"),
            commonMistakes = "Adding に/を between the counter and ずつ (*五つにずつ is wrong).",
            exceptions = "Can attach directly to 少し (少しずつ = bit by bit).",
            similarPatterns = listOf("Basic Counters", "〜ごろ / 〜くらい"),
            detailedComparison = "三つ買う = buy three total. 三つずつ買う = buy three of each / three at a time.",
            memoryTip = "ZUTSU = distributed neatly in equal Z-shaped steps!",
            exercise = exercise("「みんなにりんごを二個（＿＿＿）あげました。」",
                listOf("ずつ", "ごろ", "だけ", "しか"), 0,
                mt("Two apples EACH to everyone → 二個ずつ.", "تفاحتان لكل واحد = 二個ずつ.", "Deux pommes chacun : ずつ.", "Je zwei Äpfel: ずつ.", "Dos manzanas cada uno: ずつ.", "每人两个用ずつ。")),
            prerequisites = listOf("g_n5_054"),
            relatedIds = listOf("g_n5_050")
        ),
        lesson(
            id = "g_n5_063", orderIndex = 63, level = JlptLevel.N5,
            name = "〜のは〜です", structure = "Verb(dict.) + のは + Adjective / Noun + です",
            formation = "V-plain + の + は + Adj (楽しい / 大変 / 難しい / いい)",
            topic = "Nominalization",
            meaning = mt("doing [verb] is [adjective] (turning an action into the topic)", "إن القيام بـ (فعل) هو أمر (صفة)", "faire [verbe] est [adjectif]", "[Verb] zu tun ist [Adjektiv]", "hacer [verbo] es [adjetivo]", "做某事很……（动词名词化作主语）"),
            explanation = mt(
                "Adding の right after a plain verb turns the whole action into a noun phrase so you can comment on it: 日本語を話すのは楽しいです (Speaking Japanese is fun). Extends g_n5_033 (〜のが好き).",
                "إضافة の بعد الفعل بصيغته البسيطة تحوّله إلى مصدر/اسم يمكن وصفه بصفة: التحدث باليابانية ممتع.",
                "の nominalise un verbe pour en faire le thème de la phrase.",
                "の macht ein Verb zum Nomen, das man bewerten kann.",
                "の convierte el verbo en tema para describirlo.",
                "动词简体后加の使其名词化，便于作主题并评价。"
            ),
            politeForm = "料理を作るのは楽しいです。", casualForm = "早起きするのは大変だ。",
            positiveForm = "Vるのは Adj です", negativeForm = "Vるのは Adj くないです",
            conjugations = listOf(
                conj("Present action", "泳ぐのは好きです", "書くのは難しい"),
                conj("Negative / Past", "忘れないのは大切だ", "会えたのはうれしかった")
            ),
            examples = listOf(
                ex("毎朝六時に起きるのは少し大変です。", "毎朝[まいあさ]六時[ろくじ]に起[お]きるのは少[すこ]し大変[たいへん]です。",
                    mt("Waking up at 6 every morning is a little tough.", "الاستيقاظ في السادسة كل صباح متعب قليلاً.", "Se lever à 6h est un peu dur.", "Um 6 Uhr aufzustehen ist anstrengend.", "Levantarse a las 6 es algo difícil.", "每天早上六点起床有点辛苦。"),
                    "Maiasa rokuji ni okiru no wa sukoshi taihen desu."),
                ex("日本語で手紙を書くのは面白いです。", "日本語[にほんご]で手紙[てがみ]を書[か]くのは面白[おもしろ]いです。",
                    mt("Writing letters in Japanese is interesting.", "كتابة الرسائل باليابانية ممتعة.", "Écrire en japonais est intéressant.", "Briefe auf Japanisch zu schreiben ist spannend.", "Escribir cartas en japonés es interesante.", "用日语写信很有趣。"),
                    "Nihongo de tegami o kaku no wa omoshiroi desu.")
            ),
            usageSituations = mt("Giving opinions about hobbies, tasks, studying, and daily habits.", "إبداء الرأي في الهوايات والدراسة والمهام.", "Donner son avis sur une activité.", "Meinungen zu Tätigkeiten äußern.", "Opinar sobre actividades.", "评价某种活动或习惯是否有趣、困难。"),
            commonMistakes = "Using the ます-form before の (*食べますのは wrong — always plain dictionary form 食べるのは).",
            exceptions = "With formal written definitions or at the end of a sentence (趣味は〜です), こと is preferred.",
            similarPatterns = listOf("〜のが好き / 〜のが上手・下手", "こと vs の"),
            detailedComparison = "〜のが pairs with 好き/上手/下手/速い. 〜のは introduces the action as a topic to evaluate broadly.",
            memoryTip = "Plain verb + の = '-ing' noun! 食べるの = 'eating'.",
            exercise = exercise("「漢字を（＿＿＿）のは簡単ではありません。」",
                listOf("覚える", "覚えます", "覚えて", "覚え"), 0,
                mt("Before のは, use the plain dictionary form 覚える.", "قبل のは نستخدم صيغة القاموس 覚える.", "Forme dictionnaire avant のは.", "Wörterbuchform vor のは.", "Forma diccionario antes de のは.", "のは前须接动词辞书形。")),
            prerequisites = listOf("g_n5_010", "g_n5_033"),
            relatedIds = listOf("g_n5_033")
        ),
        lesson(
            id = "g_n5_064", orderIndex = 64, level = JlptLevel.N5,
            name = "〜はどうですか / 〜はどうでしたか", structure = "Noun + はどうですか / どうでしたか",
            formation = "Present suggestion/opinion: 〜はどうですか | Past experience: 〜はどうでしたか",
            topic = "Questions",
            meaning = mt("how about ~? / how is ~? / how was ~?", "ما رأيك بـ...؟ / كيف كان...؟", "que pensez-vous de... ? / comment était... ?", "wie wäre es mit...? / wie war...?", "¿qué tal...? / ¿cómo estuvo...?", "……怎么样？（提议或询问感想）"),
            explanation = mt(
                "どうですか asks someone's impression ('how is Japanese food?') OR gently offers a suggestion ('how about coffee?'). Switch to past どうでしたか to ask about a finished trip, test, or event.",
                "تُستخدم لسؤال شخص عن رأيه أو لتقديم اقتراح لطيف (ما رأيك بالقهوة؟). صيغة الماضي どうでしたか للسؤال عن تجربة انتهت.",
                "Demande un avis ou propose quelque chose.",
                "Fragt nach Eindrücken oder macht Vorschläge.",
                "Pregunta impresiones o sugiere algo.",
                "用于询问感想或礼貌提议；过去式用どうでしたか。"
            ),
            politeForm = "日本はどうでしたか。", casualForm = "明日、映画はどう？",
            positiveForm = "Nはどうですか", negativeForm = "Nはどうでしたか (past)",
            conjugations = listOf(
                conj("Suggestion", "お茶はどうですか", "ラーメンはどう？"),
                conj("Past impression", "テストはどうでしたか", "旅行はどうだった？")
            ),
            examples = listOf(
                ex("先週の旅行はどうでしたか。 — とても楽しかったです。", "先週[せんしゅう]の旅行[りょこう]はどうでしたか。 — とても楽[たの]しかったです。",
                    mt("How was last week's trip? — It was really fun.", "كيف كانت رحلة الأسبوع الماضي؟ — ممتعة جداً.", "Comment était ton voyage ? — Très sympa.", "Wie war die Reise? — Sehr schön.", "¿Cómo estuvo el viaje? — Muy divertido.", "上周的旅行怎么样？——非常开心。"),
                    "Senshū no ryokō wa dō deshita ka. — Totemo tanoshikatta desu."),
                ex("少し疲れましたね。カフェで休みはどうですか。", "少[すこ]し疲[つか]れましたね。カフェで休[やす]みはどうですか。",
                    mt("We're a bit tired. How about a break at a café?", "تعبنا قليلاً. ما رأيك باستراحة في مقهى؟", "Un peu fatigué. Une pause au café ?", "Eine Pause im Café?", "¿Un descanso en una cafetería?", "有点累了，去咖啡馆休息一下怎么样？"),
                    "Sukoshi tsukaremashita ne. Kafe de yasumi wa dō desu ka.")
            ),
            usageSituations = mt("Small talk, offering food/drinks, making plans, and asking about past events.", "الأحاديث اليومية وعرض الضيافة والسؤال عن الرحلات والاختبارات.", "Conversations quotidiennes et offres.", "Smalltalk und Angebote.", "Charla diaria y ofertas.", "日常寒暄、招待提议、询问体验。"),
            commonMistakes = "Using *どうですか for past events (always say どうでしたか for yesterday/last week).",
            exceptions = "More polite equivalent: いかがですか / いかがでしたか.",
            similarPatterns = listOf("か & Question Words", "〜ましょう / 〜ませんか"),
            detailedComparison = "どうですか = casual-polite everyday. いかがですか = honorific/customer-service polite.",
            memoryTip = "どう？ = 'how?' → add でした for past memories!",
            exercise = exercise("「昨日のコンサートは（＿＿＿）か。」",
                listOf("どうでした", "どうです", "どれでした", "どこです"), 0,
                mt("Because 昨日 (yesterday) is past, use どうでしたか.", "لأن الكلمة 昨日 في الماضي نستخدم どうでしたか.", "Passé (昨日) → どうでしたか.", "Vergangenheit → どうでしたか.", "Pasado → どうでしたか.", "询问昨天的事须用どうでしたか。")),
            prerequisites = listOf("g_n5_003", "g_n5_008"),
            relatedIds = listOf("g_n5_025")
        ),
        lesson(
            id = "g_n5_065", orderIndex = 65, level = JlptLevel.N5,
            name = "Name Suffixes (〜さん・〜くん・〜ちゃん・〜先生)", structure = "Name + さん / くん / ちゃん / 先生",
            formation = "Never attach honorific suffixes to your OWN name!",
            topic = "Politeness & Culture",
            meaning = mt("polite address titles added to other people's names", "ألقاب الاحترام والمودة الملحقة بالأسماء", "suffixes de politesse et d'affection", "Anrede-Suffixe nach Namen", "sufijos de respeto y cariño", "日语常见人名称谓后缀"),
            explanation = mt(
                "Japanese rarely uses bare names with non-close adults. さん is universal polite (Mr./Ms.). くん is used for boys/younger male peers. ちゃん is affectionate for children, close friends, or pets. 先生 honors teachers, doctors, and lawyers.",
                "لا تُذكر أسماء الآخرين مجردة غالباً. さん للجميع باحترام، くん للأولاد أو الزملاء الشباب، ちゃん للأطفال والأصدقاء المقربين، و先生 للمعلمين والأطباء.",
                "Suffixes essentiels selon l'âge, le rôle et la proximité.",
                "Wichtige Anreden je nach Alter und Rolle.",
                "Sufijos esenciales según edad y relación.",
                "日语通常不直呼他人姓名，需按关系和职业加称谓。"
            ),
            politeForm = "田中さん、おはようございます。", casualForm = "けんたくん / さくらちゃん",
            positiveForm = "山田さん / 佐藤先生", negativeForm = "Never: *私は田中さんです",
            conjugations = listOf(
                conj("General / Work", "鈴木さん / 山田先生", "たろうくん / ゆいちゃん")
            ),
            examples = listOf(
                ex("中村先生は毎日とても親切です。", "中村[なかむら]先生[せんせい]は毎日[まいにち]とても親切[しんせつ]です。",
                    mt("Professor Nakamura is very kind every day.", "الأستاذ ناكامورا لطيف جداً كل يوم.", "Le professeur Nakamura est très gentil.", "Herr/Frau Nakamura (Lehrer) ist sehr freundlich.", "El profesor Nakamura es muy amable.", "中村老师每天都很亲切。"),
                    "Nakamura-sensei wa mainichi totemo shinsetsu desu."),
                ex("私はマイクです。田中さんの友達です。", "私[わたし]はマイクです。田中[たなか]さんの友達[ともだち]です。",
                    mt("I'm Mike. I'm Mr. Tanaka's friend.", "أنا مايك، صديق السيد تاناكا.", "Je suis Mike, l'ami de M. Tanaka.", "Ich bin Mike, ein Freund von Herrn Tanaka.", "Soy Mike, amigo del Sr. Tanaka.", "我是迈克，是田中先生的朋友。"),
                    "Watashi wa Maiku desu. Tanaka-san no tomodachi desu.")
            ),
            usageSituations = mt("Self-introductions, schools, clinics, offices, and family conversations.", "التعريف بالنفس والمدارس والعيادات والعمل.", "Présentations, école et travail.", "Vorstellungen, Schule und Beruf.", "Presentaciones, escuela y trabajo.", "自我介绍、校园、医院及职场称呼。"),
            commonMistakes = "Adding さん to your own name (*私はリサさんです is always incorrect).",
            exceptions = "When speaking about your own company's staff to an outside client, drop さん (田中は今外出中です).",
            similarPatterns = listOf("です / だ", "か & Question Words"),
            detailedComparison = "さん = default safe polite title. さま = very respectful (customers/letters). 先生 = teachers & doctors.",
            memoryTip = "Other people get さん/先生/くん/ちゃん; YOUR own name wears NO suffix!",
            exercise = exercise("病院で医者を呼ぶ時、一番自然な呼び方は？",
                listOf("山本先生", "山本ちゃん", "私先生", "私は山本さん"), 0,
                mt("Doctors and teachers are respectfully called [Surname] + 先生.", "الأطباء والمعلمون يُخاطبون بـ 先生.", "On appelle un médecin 先生.", "Ärzte spricht man mit 先生 an.", "A médicos se les dice 先生.", "称呼医生和老师用姓氏＋先生。")),
            prerequisites = listOf("g_n5_003"),
            relatedIds = listOf("g_n5_002")
        )
    )
}
