package com.example.domain

/**
 * Interactive Japanese Conversation Academy.
 * Provides 20 structured real-world scenarios across JLPT N5–BEYOND_N1 with
 * polite/casual register variations, vocabulary hints, and a deterministic
 * linguistic reply evaluator (honestly checks key phrases and politeness markers).
 */
data class ConversationTurn(
    val speakerLabel: String,
    val speakerJapanese: String,
    val speakerFurigana: String,
    val speakerTranslation: MultiText,
    val promptHint: MultiText,
    val suggestedPolite: String,
    val suggestedCasual: String,
    val keyKeywords: List<String>,
    val targetRegister: String = "POLITE" // "POLITE", "CASUAL", "KEIGO"
)

data class ConversationScenario(
    val id: String,
    val title: MultiText,
    val category: String,
    val jlptLevel: JlptLevel,
    val contextSummary: MultiText,
    val keyVocabulary: List<Pair<String, String>>,
    val turns: List<ConversationTurn>
)

data class ConversationEvalResult(
    val matchPercent: Int,
    val matchedKeywords: List<String>,
    val missingKeywords: List<String>,
    val registerDetected: String,
    val registerMatchesTarget: Boolean,
    val feedback: MultiText
)

object ConversationEngine {

    val scenarios: List<ConversationScenario> = listOf(
        ConversationScenario(
            id = "conv_01",
            title = lt("Self-Introduction", "تقديم النفس", "Se présenter", "Vorstellung", "Presentación", "自我介绍"),
            category = "Social",
            jlptLevel = JlptLevel.N5,
            contextSummary = lt(
                "Introduce your name, country, and hobby to a new classmate.",
                "قدّم اسمك وبلدك وهوايتك لزميل دراسة جديد.",
                "Présentez votre nom, votre pays et votre loisir.",
                "Stelle Namen, Land und Hobby vor.",
                "Presenta tu nombre, país y pasatiempo.",
                "向新同学介绍姓名、国家和爱好。"
            ),
            keyVocabulary = listOf("はじめまして" to "Nice to meet you", "出身" to "hometown", "趣味" to "hobby", "よろしく" to "please treat me well"),
            turns = listOf(
                ConversationTurn(
                    "Classmate",
                    "はじめまして！お名前は何ですか？",
                    "はじめまして！おなまえはなんですか？",
                    lt("Nice to meet you! What is your name?", "تشرفنا! ما اسمك؟", "Enchanté ! Quel est votre nom ?", "Freut mich! Wie heißt du?", "¡Mucho gusto! ¿Cómo te llamas?", "初次见面！你叫什么名字？"),
                    lt("Greet back and give your name using 〜です.", "رد التحية وقل اسمك باستخدام 〜です.", "Saluez et donnez votre nom avec 〜です.", "Begrüße und nenne deinen Namen mit 〜です.", "Saluda y di tu nombre con 〜です.", "打招呼并用〜です说出名字。"),
                    "はじめまして。わたしはアレックスです。よろしくお願いします。",
                    "はじめまして！アレックスだよ。よろしくね。",
                    listOf("はじめまして", "です", "よろしく"),
                    "POLITE"
                ),
                ConversationTurn(
                    "Classmate",
                    "趣味は何ですか？",
                    "しゅみはなんですか？",
                    lt("What are your hobbies?", "ما هي هواياتك؟", "Quels sont vos loisirs ?", "Was sind deine Hobbys?", "¿Cuáles son tus pasatiempos?", "你的爱好是什么？"),
                    lt("Mention reading, music, or travel using 趣味は〜です.", "اذكر القراءة أو الموسيقى أو السفر.", "Mentionnez la lecture, la musique ou les voyages.", "Nenne Lesen, Musik oder Reisen.", "Menciona lectura, música o viajes.", "用趣味は〜です说出爱好。"),
                    "趣味は読書と日本語の勉強です。",
                    "読書とか、音楽を聴くのが好きだよ。",
                    listOf("趣味", "です"),
                    "POLITE"
                )
            )
        ),
        ConversationScenario(
            id = "conv_02",
            title = lt("Convenience Store", "في المتجر (كونبيني)", "Supérette (Konbini)", "Convenience Store", "Tienda de conveniencia", "便利店购物"),
            category = "Daily Life",
            jlptLevel = JlptLevel.N5,
            contextSummary = lt(
                "Buy a bento and answer about heating and a plastic bag.",
                "اشترِ بينتو وأجب عن تسخينه وحاجة كيس.",
                "Achetez un bento et répondez pour le chauffage et le sac.",
                "Kaufe ein Bento und antworte auf Erwärmen und Tüte.",
                "Compra un bento y responde sobre calentar y bolsa.",
                "买便当并回答是否加热和需要袋子。"
            ),
            keyVocabulary = listOf("お弁当" to "bento box", "温める" to "to warm up", "袋" to "bag", "レシート" to "receipt"),
            turns = listOf(
                ConversationTurn(
                    "Clerk",
                    "お弁当、温めますか？",
                    "おべんとう、あたためますか？",
                    lt("Would you like your bento warmed up?", "هل تريد تسخين البينتو؟", "Voulez-vous réchauffer votre bento ?", "Soll das Bento erwärmt werden?", "¿Quiere calentar el bento?", "便当需要加热吗？"),
                    lt("Say yes politely with はい、お願いします.", "قل نعم بأدب.", "Dites oui poliment.", "Sage höflich ja.", "Di sí con cortesía.", "礼貌地说好的，麻烦了。"),
                    "はい、お願いします。",
                    "うん、お願い。",
                    listOf("はい", "お願い"),
                    "POLITE"
                ),
                ConversationTurn(
                    "Clerk",
                    "レジ袋はご利用になりますか？",
                    "レジぶくろはごりようになりますか？",
                    lt("Would you like a shopping bag?", "هل تحتاج كيس تسوق؟", "Souhaitez-vous un sac ?", "Brauchen Sie eine Tüte?", "¿Desea una bolsa?", "需要购物袋吗？"),
                    lt("Decline politely with いいえ、大丈夫です.", "ارفض بأدب.", "Refusez poliment.", "Lehne höflich ab.", "Declina cortésmente.", "礼貌地婉拒。"),
                    "いいえ、大丈夫です。ありがとうございます。",
                    "大丈夫、いらないよ。",
                    listOf("いいえ", "大丈夫"),
                    "POLITE"
                )
            )
        ),
        ConversationScenario(
            id = "conv_03",
            title = lt("Ordering at a Restaurant", "الطلب في المطعم", "Commander au restaurant", "Im Restaurant bestellen", "Pedir en restaurante", "餐厅点餐"),
            category = "Food",
            jlptLevel = JlptLevel.N5,
            contextSummary = lt(
                "Order ramen and water, then ask for the bill.",
                "اطلب رامن وماء ثم اطلب الحساب.",
                "Commandez des ramens et de l'eau, puis demandez l'addition.",
                "Bestelle Ramen und Wasser und bitte um die Rechnung.",
                "Pide ramen y agua, y luego la cuenta.",
                "点拉面和水，然后买单。"
            ),
            keyVocabulary = listOf("注文" to "order", "ください" to "please give me", "お水" to "water", "お会計" to "the bill"),
            turns = listOf(
                ConversationTurn(
                    "Server",
                    "ご注文はお決まりですか？",
                    "ごちゅうもんはおきまりですか？",
                    lt("Are you ready to order?", "هل أنت مستعد للطلب؟", "Êtes-vous prêt à commander ?", "Möchten Sie bestellen?", "¿Está listo para ordenar?", "请问决定好点什么了吗？"),
                    lt("Order a dish with 〜をください or お願いします.", "اطلب طبقاً باستخدام 〜をお願いします.", "Commandez un plat avec 〜をください.", "Bestelle mit 〜をください.", "Pide usando 〜をください.", "用〜をお願いします点餐。"),
                    "ラーメンを一つと、お水をお願いします。",
                    "ラーメン一つと、水ちょうだい。",
                    listOf("ラーメン", "お願い"),
                    "POLITE"
                ),
                ConversationTurn(
                    "Server",
                    "かしこまりました。少々お待ちください。",
                    "かしこまりました。しょうしょうおまちください。",
                    lt("Certainly. Please wait a moment.", "حاضر. انتظر قليلاً من فضلك.", "Très bien. Veuillez patienter.", "Gerne. Einen Moment bitte.", "Por supuesto. Espere un momento.", "好的，请稍等。"),
                    lt("Thank the server politely.", "اشكر النادل بأدب.", "Remerciez poliment.", "Bedanke dich höflich.", "Agradece cortésmente.", "礼貌地表示感谢。"),
                    "ありがとうございます。あと、お会計をお願いします。",
                    "ありがとう！",
                    listOf("ありがとう"),
                    "POLITE"
                )
            )
        ),
        ConversationScenario(
            id = "conv_04",
            title = lt("Asking Directions", "السؤال عن الطريق", "Demander son chemin", "Nach dem Weg fragen", "Pedir direcciones", "问路"),
            category = "Travel",
            jlptLevel = JlptLevel.N5,
            contextSummary = lt(
                "Ask a passerby how to walk to the nearest train station.",
                "اسأل أحد المارة عن الطريق إلى أقرب محطة قطار.",
                "Demandez à un passant le chemin de la gare la plus proche.",
                "Frage einen Passanten nach dem Weg zum Bahnhof.",
                "Pregunta cómo llegar a la estación más cercana.",
                "向路人询问去最近车站怎么走。"
            ),
            keyVocabulary = listOf("駅" to "station", "まっすぐ" to "straight", "右" to "right", "近い" to "near"),
            turns = listOf(
                ConversationTurn(
                    "Local",
                    "はい、どうしましたか？",
                    "はい、どうしましたか？",
                    lt("Yes, how can I help you?", "نعم، كيف أساعدك؟", "Oui, puis-je vous aider ?", "Ja, wie kann ich helfen?", "Sí, ¿en qué puedo ayudarle?", "你好，有什么事吗？"),
                    lt("Ask where the station is using 駅はどこですか.", "اسأل أين المحطة.", "Demandez où se trouve la gare.", "Frage, wo der Bahnhof ist.", "Pregunta dónde está la estación.", "询问车站在哪里。"),
                    "すみません、一番近い駅はどこですか？",
                    "ごめん、この辺に駅ある？",
                    listOf("すみません", "駅", "どこ"),
                    "POLITE"
                )
            )
        ),
        ConversationScenario(
            id = "conv_05",
            title = lt("Train Ticket & Transfer", "تذكرة القطار والتحويل", "Billet de train", "Zugticket & Umstieg", "Boleto y transbordo", "购票与换乘"),
            category = "Travel",
            jlptLevel = JlptLevel.N4,
            contextSummary = lt(
                "Check which platform goes to Shinjuku and whether you need to transfer.",
                "تحقق من الرصيف المتجه إلى شينجوكو وهل تحتاج للتحويل.",
                "Vérifiez le quai pour Shinjuku et le changement.",
                "Prüfe den Bahnsteig nach Shinjuku und ob Umsteigen nötig ist.",
                "Pregunta por el andén a Shinjuku y si hay transbordo.",
                "确认去新宿的站台以及是否需要换乘。"
            ),
            keyVocabulary = listOf("乗り換え" to "transfer", "番線" to "platform #", "急行" to "express", "改札" to "ticket gate"),
            turns = listOf(
                ConversationTurn(
                    "Station Staff",
                    "いらっしゃいませ。どちらまでですか？",
                    "いらっしゃいませ。どちらまでですか？",
                    lt("Welcome. Where are you headed?", "أهلاً. إلى أين تتجه؟", "Où allez-vous ?", "Wohin möchten Sie?", "¿Adónde va?", "您好，请问您要去哪里？"),
                    lt("Ask if you need to transfer to get to Shinjuku.", "اسأل عن التحويل إلى شينجوكو.", "Demandez s'il faut changer pour Shinjuku.", "Frage nach Umsteigen nach Shinjuku.", "Pregunta si debes hacer transbordo.", "询问去新宿是否需要换乘。"),
                    "新宿まで行きたいのですが、乗り換えは必要ですか？",
                    "新宿までって、乗り換えいる？",
                    listOf("新宿", "乗り換え"),
                    "POLITE"
                )
            )
        ),
        ConversationScenario(
            id = "conv_06",
            title = lt("Hotel Check-In", "تسجيل الدخول للفندق", "Enregistrement hôtel", "Hotel-Check-in", "Registro en hotel", "酒店入住"),
            category = "Travel",
            jlptLevel = JlptLevel.N4,
            contextSummary = lt(
                "Confirm your reservation and ask about Wi-Fi and breakfast hours.",
                "أكد حجزك واسأل عن الواي فاي ووقت الإفطار.",
                "Confirmez votre réservation et demandez l'heure du petit-déjeuner.",
                "Bestätige deine Reservierung und frage nach Frühstück.",
                "Confirma tu reserva y pregunta por el desayuno.",
                "确认预订并询问Wi-Fi和早餐时间。"
            ),
            keyVocabulary = listOf("予約" to "reservation", "朝食" to "breakfast", "何時から" to "from what time", "鍵" to "key"),
            turns = listOf(
                ConversationTurn(
                    "Front Desk",
                    "ご予約のお名前を伺えますか？",
                    "ごよやくのおなまえをうかがえますか？",
                    lt("May I have the name on the reservation?", "هل يمكنني معرفة اسم الحجز؟", "Puis-je avoir le nom de la réservation ?", "Darf ich den Namen der Reservierung haben?", "¿A nombre de quién está la reserva?", "请问预订姓名是？"),
                    lt("Say you have a reservation using 予約しています.", "قل إن لديك حجزاً.", "Dites que vous avez réservé.", "Sage, dass du reserviert hast.", "Di que tienes una reserva.", "说明自己有预订。"),
                    "予約しています。名前はキムです。朝食は何時からですか？",
                    "予約したキムだよ。朝ごはん何時から？",
                    listOf("予約", "朝食"),
                    "POLITE"
                )
            )
        ),
        ConversationScenario(
            id = "conv_07",
            title = lt("Shopping for Clothes", "شراء الملابس", "Acheter des vêtements", "Kleidung kaufen", "Comprar ropa", "买衣服"),
            category = "Shopping",
            jlptLevel = JlptLevel.N4,
            contextSummary = lt(
                "Ask to try on a jacket in a larger size.",
                "اطلب تجربة سترة بمقاس أكبر.",
                "Demandez à essayer une veste plus grande.",
                "Frage nach Anprobe in einer größeren Größe.",
                "Pide probarte una chaqueta más grande.",
                "询问能否试穿大一号的外套。"
            ),
            keyVocabulary = listOf("試着" to "try on", "サイズ" to "size", "大きい" to "big", "色" to "color"),
            turns = listOf(
                ConversationTurn(
                    "Shop Staff",
                    "何かお探しですか？",
                    "なにかおさがしですか？",
                    lt("Are you looking for anything?", "هل تبحث عن شيء معين؟", "Cherchez-vous quelque chose ?", "Suchen Sie etwas Bestimmtes?", "¿Busca algo en especial?", "请问您在找什么吗？"),
                    lt("Ask if you can try it on using 試着してもいいですか.", "اسأل عن إمكانية القياس.", "Demandez si vous pouvez essayer.", "Frage nach Anprobe.", "Pregunta si puedes probártelo.", "用試着してもいいですか询问能否试穿。"),
                    "これを試着してもいいですか？もう少し大きいサイズはありますか？",
                    "これ着てみてもいい？もっと大きいのない？",
                    listOf("試着", "サイズ"),
                    "POLITE"
                )
            )
        ),
        ConversationScenario(
            id = "conv_08",
            title = lt("Visiting a Clinic", "زيارة العيادة", "Visite médicale", "Arztbesuch", "Ir a la clínica", "去诊所看病"),
            category = "Health",
            jlptLevel = JlptLevel.N4,
            contextSummary = lt(
                "Describe a fever and headache that started yesterday.",
                "صف حمى وصداعاً بدأا منذ أمس.",
                "Décrivez une fièvre et un mal de tête depuis hier.",
                "Beschreibe Fieber und Kopfschmerzen seit gestern.",
                "Describe fiebre y dolor de cabeza desde ayer.",
                "描述从昨天开始的发烧和头痛。"
            ),
            keyVocabulary = listOf("熱" to "fever", "頭痛" to "headache", "喉" to "throat", "薬" to "medicine"),
            turns = listOf(
                ConversationTurn(
                    "Doctor",
                    "今日はどうされましたか？",
                    "きょうはどうされましたか？",
                    lt("What brings you in today?", "مما تشكو اليوم؟", "Qu'est-ce qui vous amène aujourd'hui ?", "Was fehlt Ihnen heute?", "¿Qué molestias tiene hoy?", "您今天哪里不舒服？"),
                    lt("Mention fever (熱) or headache (頭が痛い).", "اذكر الحرارة أو الصداع.", "Mentionnez la fièvre ou le mal de tête.", "Nenne Fieber oder Kopfschmerzen.", "Menciona fiebre o dolor de cabeza.", "说出症状（熱/頭が痛い）。"),
                    "昨日から熱があって、頭が痛いです。",
                    "昨日から熱っぽくて頭が痛いんだ。",
                    listOf("熱", "痛"),
                    "POLITE"
                )
            )
        ),
        ConversationScenario(
            id = "conv_09",
            title = lt("Casual Cafe Chat", "دردشة في المقهى", "Discussion au café", "Gespräch im Café", "Charla en cafetería", "咖啡馆闲聊"),
            category = "Social",
            jlptLevel = JlptLevel.N4,
            contextSummary = lt(
                "Catch up with a close friend using natural casual Japanese.",
                "تحدث مع صديق مقرب باليابانية اليومية غير الرسمية.",
                "Discutez avec un ami proche en registre familier.",
                "Unterhalte dich locker mit einem Freund.",
                "Conversa en registro casual con un amigo.",
                "用自然的口语和好朋友聊天。"
            ),
            keyVocabulary = listOf("最近" to "recently", "忙しい" to "busy", "今度" to "next time", "最高" to "awesome"),
            turns = listOf(
                ConversationTurn(
                    "Friend",
                    "最近どう？仕事忙しい？",
                    "さいきんどう？しごといそがしい？",
                    lt("How have you been lately? Busy at work?", "كيف حالك مؤخراً؟ هل أنت مشغول بالعمل؟", "Comment vas-tu ? Beaucoup de travail ?", "Wie geht's? Viel zu tun?", "¿Qué tal últimamente? ¿Mucho trabajo?", "最近怎么样？工作忙吗？"),
                    lt("Answer casually without です/ます!", "أجب بأسلوب غير رسمي بدون です/ます!", "Réponds familièrement sans です/ます !", "Antworte locker ohne です/ます!", "¡Responde informalmente sin です/ます!", "用简体回答，不要用です/ます！"),
                    "最近ちょっと忙しいですけど、元気ですよ。",
                    "うん、ちょっと忙しいけど元気だよ！今度また行こうよ。",
                    listOf("忙し", "元気"),
                    "CASUAL"
                )
            )
        ),
        ConversationScenario(
            id = "conv_10",
            title = lt("School & Homework Help", "المدرسة والواجب", "Aide aux devoirs", "Schule & Hausaufgaben", "Escuela y tarea", "学校与作业"),
            category = "Education",
            jlptLevel = JlptLevel.N4,
            contextSummary = lt(
                "Ask a classmate to explain a difficult grammar point.",
                "اطلب من زميلك شرح قاعدة صعبة.",
                "Demandez à un camarade d'expliquer une règle de grammaire.",
                "Bitte einen Mitschüler, eine Grammatik zu erklären.",
                "Pide a un compañero que explique un punto gramatical.",
                "请同学帮忙解释一个难点语法。"
            ),
            keyVocabulary = listOf("宿題" to "homework", "文法" to "grammar", "意味" to "meaning", "教える" to "to teach"),
            turns = listOf(
                ConversationTurn(
                    "Classmate",
                    "宿題、もう終わった？",
                    "しゅくだい、もうおわった？",
                    lt("Did you finish the homework yet?", "هل أنهيت الواجب بعد؟", "Tu as fini les devoirs ?", "Bist du mit den Hausaufgaben fertig?", "¿Ya terminaste la tarea?", "作业做完了吗？"),
                    lt("Say not yet and ask to check the grammar together.", "قل ليس بعد واطلب مراجعة القاعدة معاً.", "Dis pas encore et demande de l'aide.", "Sage noch nicht und bitte um Hilfe.", "Di que aún no y pide ayuda.", "说还没做完并请求一起看语法。"),
                    "まだです。この文法の意味を教えてもらえますか？",
                    "まだなんだ。この文法の意味、教えてくれる？",
                    listOf("まだ", "文法", "教え"),
                    "POLITE"
                )
            )
        ),
        ConversationScenario(
            id = "conv_11",
            title = lt("Making Weekend Plans", "التخطيط لعطلة نهاية الأسبوع", "Projets du week-end", "Wochenendpläne", "Planes de fin de semana", "周末计划"),
            category = "Social",
            jlptLevel = JlptLevel.N3,
            contextSummary = lt(
                "Suggest going to an exhibition and negotiate the meeting time.",
                "اقترح زيارة معرض واتفق على موعد اللقاء.",
                "Proposez une exposition et fixez l'heure.",
                "Schlage eine Ausstellung vor und kläre die Uhrzeit.",
                "Propón ir a una exposición y acuerda la hora.",
                "提议去看展览并商量见面时间。"
            ),
            keyVocabulary = listOf("展示会" to "exhibition", "待ち合わせ" to "meeting up", "都合" to "convenience/schedule", "楽しみ" to "looking forward"),
            turns = listOf(
                ConversationTurn(
                    "Friend",
                    "今週末、どこか遊びに行かない？",
                    "こんしゅうまつ、どこかあそびにいかない？",
                    lt("Want to hang out somewhere this weekend?", "هل نخرج لمكان ما نهاية الأسبوع؟", "Tu veux sortir ce week-end ?", "Wollen wir am Wochenende etwas unternehmen?", "¿Quieres salir este fin de semana?", "这周末要不要出去玩？"),
                    lt("Suggest a place and ask about their schedule.", "اقترح مكاناً واسأل عن وقتهم.", "Propose un lieu et demande ses dispos.", "Schlage einen Ort vor.", "Propón un lugar y horario.", "提议地点并询问时间安排。"),
                    "いいですね。美術館に行きませんか？土曜日の午後は都合がいいですか？",
                    "いいね！美術館に行こうよ。土曜の午後、都合いい？",
                    listOf("いい", "都合"),
                    "POLITE"
                )
            )
        ),
        ConversationScenario(
            id = "conv_12",
            title = lt("Phone Call Rescheduling", "مكالمة لتأجيل موعد", "Reporter par téléphone", "Termin telefonisch verschieben", "Reprogramar por teléfono", "电话改期"),
            category = "Business",
            jlptLevel = JlptLevel.N3,
            contextSummary = lt(
                "Call politely to apologize and move tomorrow's appointment.",
                "اتصل بأدب للاعتذار وتغيير موعد الغد.",
                "Appelez pour vous excuser et reporter le rendez-vous.",
                "Rufe an, um dich zu entschuldigen und zu verschieben.",
                "Llama para disculparte y cambiar la cita.",
                "礼貌地致电致歉并申请改期。"
            ),
            keyVocabulary = listOf("申し訳" to "apology", "変更" to "change", "予定" to "schedule", "来週" to "next week"),
            turns = listOf(
                ConversationTurn(
                    "Receptionist",
                    "お電話ありがとうございます。ご用件を伺います。",
                    "おでんわありがとうございます。ごようけんをうかがいます。",
                    lt("Thank you for calling. How may I assist you?", "شكراً لاتصالك. كيف أخدمك؟", "Merci de votre appel. Que puis-je faire ?", "Danke für Ihren Anruf.", "Gracias por llamar. ¿En qué ayudo?", "感谢来电，请问有什么事？"),
                    lt("Apologize politely and ask to change the appointment.", "اعتذر بأدب واطلب تعديل الموعد.", "Excusez-vous et demandez à changer l'horaire.", "Entschuldige dich und bitte um Änderung.", "Discúlpate y pide cambiar la cita.", "致歉并请求变更预约时间。"),
                    "申し訳ありませんが、明日の予約を来週に変更していただくことは可能でしょうか？",
                    "すみません、明日の予約を来週に変えられますか？",
                    listOf("予約", "変更"),
                    "KEIGO"
                )
            )
        ),
        ConversationScenario(
            id = "conv_13",
            title = lt("Workplace Status Meeting", "اجتماع العمل الدوري", "Réunion de suivi", "Statusmeeting im Büro", "Reunión de seguimiento", "职场进度会议"),
            category = "Business",
            jlptLevel = JlptLevel.N3,
            contextSummary = lt(
                "Report progress clearly and raise a timeline risk.",
                "اعرض التقدم بوضوح ونبّه إلى خطر في الجدول الزمني.",
                "Présentez l'avancement et signalez un risque.",
                "Berichte den Fortschritt und nenne ein Risiko.",
                "Informa avances y señala un riesgo.",
                "清晰汇报进度并说明时间风险。"
            ),
            keyVocabulary = listOf("進捗" to "progress", "報告" to "report", "確認" to "confirmation", "予定通り" to "on schedule"),
            turns = listOf(
                ConversationTurn(
                    "Manager",
                    "今週のプロジェクトの進捗はどうですか？",
                    "こんしゅうのプロジェクトのしんちょくはどうですか？",
                    lt("How is this week's project progress?", "كيف يسير تقدم المشروع هذا الأسبوع؟", "Où en est le projet cette semaine ?", "Wie ist der Projektfortschritt?", "¿Cómo va el avance del proyecto?", "这周项目进展如何？"),
                    lt("Use 進捗 / 報告 / 確認 to give a clear update.", "استخدم 進捗 أو 報告 أو 確認.", "Utilisez 進捗 ou 報告.", "Nutze 進捗 oder 報告.", "Usa 進捗 o 報告.", "使用進捗/確認汇报进展。"),
                    "進捗をご報告します。ほぼ予定通りですが、一点ご確認いただきたいことがあります。",
                    "ほぼ予定通りだよ。一つ確認したいことがあるんだ。",
                    listOf("予定", "確認"),
                    "KEIGO"
                )
            )
        ),
        ConversationScenario(
            id = "conv_14",
            title = lt("Customer Service Return", "خدمة العملاء واسترجاع منتج", "Service client", "Kundenservice & Rückgabe", "Servicio al cliente", "客服退换货"),
            category = "Daily Life",
            jlptLevel = JlptLevel.N3,
            contextSummary = lt(
                "Explain that a delivered item arrived damaged and request an exchange.",
                "وضح أن المنتج وصل تالفاً واطلب استبداله.",
                "Expliquez que l'article est endommagé et demandez un échange.",
                "Erkläre den Schaden und bitte um Umtausch.",
                "Explica el daño y solicita cambio.",
                "说明商品受损并申请换货。"
            ),
            keyVocabulary = listOf("届いた" to "arrived", "傷" to "scratch/damage", "交換" to "exchange", "対応" to "handling"),
            turns = listOf(
                ConversationTurn(
                    "Support",
                    "どのようなトラブルでしょうか？",
                    "どのようなトラブルでしょうか？",
                    lt("What issue are you experiencing?", "ما المشكلة التي تواجهها؟", "Quel problème rencontrez-vous ?", "Welches Problem liegt vor?", "¿Qué problema tiene?", "请问遇到了什么问题？"),
                    lt("Explain the damage and politely request an exchange.", "وضح التلف واطلب الاستبدال.", "Expliquez le dommage et demandez l'échange.", "Erkläre den Schaden und bitte um Umtausch.", "Explica el daño y pide un cambio.", "说明破损情况并请求换货。"),
                    "昨日届いた商品に傷がありました。新しいものに交換していただけますか？",
                    "届いた商品に傷があったので、交換してほしいです。",
                    listOf("届", "交換"),
                    "POLITE"
                )
            )
        ),
        ConversationScenario(
            id = "conv_15",
            title = lt("Job Interview", "مقابلة العمل", "Entretien d'embauche", "Vorstellungsgespräch", "Entrevista de trabajo", "求职面试"),
            category = "Business",
            jlptLevel = JlptLevel.N2,
            contextSummary = lt(
                "Articulate your motivation and strengths in polite keigo.",
                "عبّر عن دوافعك ونقاط قوتك بلغة رسمية مهذبة.",
                "Exprimez vos motivations et points forts en keigo.",
                "Erkläre deine Motivation und Stärken in Keigo.",
                "Explica tu motivación y fortalezas en keigo.",
                "用敬语阐述求职动机和个人优势。"
            ),
            keyVocabulary = listOf("志望動機" to "motivation", "強み" to "strength", "貢献" to "contribution", "経験" to "experience"),
            turns = listOf(
                ConversationTurn(
                    "Interviewer",
                    "弊社を志望された理由を教えてください。",
                    "へいしゃをしぼうされたりゆうをおしえてください。",
                    lt("Please tell us why you applied to our company.", "أخبرنا لماذا تقدمت لشركتنا.", "Pourquoi postulez-vous chez nous ?", "Warum bewerben Sie sich bei uns?", "¿Por qué postula a nuestra empresa?", "请谈谈您应聘本公司的理由。"),
                    lt("Reference your experience (経験) and contribution (貢献).", "اذكر خبرتك ومساهمتك.", "Mentionnez votre expérience et contribution.", "Nenne Erfahrung und Beitrag.", "Menciona experiencia y aporte.", "结合经验(経験)与贡献(貢献)作答。"),
                    "これまでの経験を活かし、貴社の新規事業に貢献したいと考え、志望いたしました。",
                    "自分の経験を活かして、ここで貢献したいと思いました。",
                    listOf("経験", "貢献"),
                    "KEIGO"
                )
            )
        ),
        ConversationScenario(
            id = "conv_16",
            title = lt("Formal Keigo Email Discussion", "حديث رسمي بأسلوب الكيغو", "Conversation en keigo", "Formelles Keigo-Gespräch", "Conversación en keigo", "正式敬语交流"),
            category = "Business",
            jlptLevel = JlptLevel.N2,
            contextSummary = lt(
                "Politely ask a senior client to review a proposal document.",
                "اطلب بأدب راقٍ من عميل كبير مراجعة مسودة عرض.",
                "Demandez avec keigo à un client de relire un dossier.",
                "Bitte einen Kunden höflich um Prüfung eines Dokuments.",
                "Pide formalmente a un cliente revisar un documento.",
                "用谦让语与尊敬语请客户审阅提案资料。"
            ),
            keyVocabulary = listOf("ご高覧" to "your kind review", "資料" to "materials", "拝見" to "humble look", "ご教示" to "your guidance"),
            turns = listOf(
                ConversationTurn(
                    "Client",
                    "新しい提案書について、何か連絡はありますか？",
                    "あたらしいていあんしょについて、なにかれんらくはありますか？",
                    lt("Is there any update regarding the new proposal?", "هل هناك أي مستجدات بشأن العرض الجديد؟", "Des nouvelles de la nouvelle proposition ?", "Gibt es Neuigkeiten zum Vorschlag?", "¿Hay novedades sobre la propuesta?", "关于新提案书有什么新进展吗？"),
                    lt("Use humble/respectful expressions like お送り / ご確認.", "استخدم تعابير التواضع والاحترام.", "Employez des formes humbles/respectueuses.", "Nutze bescheidene/höfliche Formen.", "Usa formas humildes y respetuosas.", "使用お送り/ご確認等敬语。"),
                    "先ほど資料をお送りいたしました。お手数ですが、ご確認いただけますでしょうか。",
                    "さっき資料を送りました。確認してもらえますか？",
                    listOf("資料", "確認"),
                    "KEIGO"
                )
            )
        ),
        ConversationScenario(
            id = "conv_17",
            title = lt("University Seminar Discussion", "نقاش في حلقة جامعية", "Séminaire universitaire", "Universitätsseminar", "Seminario universitario", "大学研讨会"),
            category = "Academic",
            jlptLevel = JlptLevel.N2,
            contextSummary = lt(
                "Agree partially with a peer's hypothesis and propose an alternative factor.",
                "اتفق جزئياً مع فرضية زميلك واقترح عاملاً بديلاً.",
                "Nuancez l'hypothèse d'un pair et proposez une alternative.",
                "Stimme teilweise zu und nenne einen weiteren Faktor.",
                "Coincide parcialmente y plantea otro factor.",
                "部分认同同学观点并提出补充因素。"
            ),
            keyVocabulary = listOf("仮説" to "hypothesis", "一方で" to "on the other hand", "観点" to "perspective", "データ" to "data"),
            turns = listOf(
                ConversationTurn(
                    "Professor",
                    "今の発表について、意見のある人はいますか？",
                    "いまのはっぴょうについて、いけんのあるひとはいますか？",
                    lt("Does anyone have thoughts on the presentation?", "هل لدى أحد رأي حول العرض؟", "Quelqu'un a-t-il un avis ?", "Hat jemand eine Meinung dazu?", "¿Alguien tiene comentarios?", "大家对刚才的发表有什么意见？"),
                    lt("Frame a balanced academic point with 一方で or 観点.", "اعرض وجهة نظر أكاديمية متوازنة.", "Formulez une nuance académique.", "Formuliere eine sachliche Gegenperspektive.", "Presenta una perspectiva equilibrada.", "使用一方で或観点提出学术观点。"),
                    "非常に興味深い発表でしたが、一方で地域差という観点からもデータを見る必要があると思います。",
                    "面白かったけど、地域差の観点も見た方がいいかな。",
                    listOf("一方で", "観点"),
                    "POLITE"
                )
            )
        ),
        ConversationScenario(
            id = "conv_18",
            title = lt("Debate on Environment", "مناظرة حول البيئة", "Débat environnemental", "Umweltdebatte", "Debate ambiental", "环保辩论"),
            category = "Society",
            jlptLevel = JlptLevel.N2,
            contextSummary = lt(
                "Weigh economic cost against long-term sustainability.",
                "وازن بين التكلفة الاقتصادية والاستدامة طويلة المدى.",
                "Pesez le coût économique face à la durabilité.",
                "Wäge Kosten gegen Nachhaltigkeit ab.",
                "Sopesa costos económicos y sostenibilidad.",
                "权衡经济成本与长期可持续发展。"
            ),
            keyVocabulary = listOf("持続可能" to "sustainable", "課題" to "issue", "再生可能" to "renewable", "長期的" to "long-term"),
            turns = listOf(
                ConversationTurn(
                    "Panelist",
                    "環境対策には多額のコストがかかりますよね。",
                    "かんきょうたいさくにはたがくのコストがかかりますよね。",
                    lt("Environmental measures carry steep costs, don't they?", "تدابير البيئة تكلف الكثير، أليس كذلك؟", "Les mesures écologiques coûtent cher, non ?", "Umweltmaßnahmen kosten viel, oder?", "Las medidas ambientales cuestan mucho, ¿no?", "环保措施成本很高，对吧？"),
                    lt("Contrast short-term cost with long-term (長期的) benefits.", "قارن التكلفة القصيرة بالفائدة طويلة المدى.", "Opposez coût immédiat et bénéfice à long terme.", "Stelle Kosten und Langzeitnutzen gegenüber.", "Contrasta costo corto y beneficio a largo plazo.", "对比短期成本与长期(長期的)收益。"),
                    "確かに短期的には課題がありますが、長期的に見れば持続可能な社会への投資だと言えます。",
                    "確かに最初は大変だけど、長期的には必要な投資だよね。",
                    listOf("長期的", "持続可能"),
                    "POLITE"
                )
            )
        ),
        ConversationScenario(
            id = "conv_19",
            title = lt("Technology & AI Ethics", "التقنية وأخلاقيات الذكاء", "Technologie et éthique", "Technik & Ethik", "Tecnología y ética", "科技与伦理讨论"),
            category = "Technology",
            jlptLevel = JlptLevel.N1,
            contextSummary = lt(
                "Discuss balancing automation efficiency with human accountability.",
                "ناقش التوازن بين كفاءة الأتمتة والمسؤولية البشرية.",
                "Discutez de l'équilibre entre automatisation et responsabilité.",
                "Diskutiere Automatisierung und Verantwortung.",
                "Debate automatización frente a responsabilidad humana.",
                "探讨自动化效率与人类责任之间的平衡。"
            ),
            keyVocabulary = listOf("効率化" to "efficiency", "倫理" to "ethics", "責任" to "responsibility", "不可欠" to "indispensable"),
            turns = listOf(
                ConversationTurn(
                    "Colleague",
                    "自動化が進む中で、人間の役割はどう変わると思いますか？",
                    "じどうかがすすむなかで、にんげんのやくわりはどうかわるとおもいますか？",
                    lt("As automation advances, how will human roles evolve?", "مع تقدم الأتمتة، كيف سيتغير دور الإنسان؟", "Comment le rôle humain va-t-il évoluer ?", "Wie verändert sich die Rolle des Menschen?", "¿Cómo cambiará el papel humano?", "随着自动化推进，人类角色会如何演变？"),
                    lt("Address efficiency (効率化) alongside ethics (倫理) or responsibility (責任).", "ناقش الكفاءة مع الأخلاقيات والمسؤولية.", "Abordez efficacité et éthique.", "Nenne Effizienz und Ethik.", "Aborda eficiencia y ética.", "结合効率化与倫理/責任作答。"),
                    "効率化が進むからこそ、最終的な判断や倫理的な責任を負う人間の存在が不可欠です。",
                    "便利になるからこそ、最終判断と倫理的な責任は人間が取るべきだね。",
                    listOf("効率化", "倫理", "責任"),
                    "POLITE"
                )
            )
        ),
        ConversationScenario(
            id = "conv_20",
            title = lt("Cultural Exchange & Nuance", "التبادل الثقافي ودقة التعبير", "Échange culturel", "Kulturaustausch", "Intercambio cultural", "文化交流与表达"),
            category = "Culture",
            jlptLevel = JlptLevel.BEYOND_N1,
            contextSummary = lt(
                "Reflect thoughtfully on honne/tatemae and unspoken context in Japanese communication.",
                "تأمل بعمق في مفهومي هوني وتاتيماي والسياق الضمني في التواصل الياباني.",
                "Réfléchissez aux nuances honne/tatemae et au non-dit.",
                "Reflektiere über Honne/Tatemae und Kontext.",
                "Reflexiona sobre honne/tatemae y el contexto implícito.",
                "深入讨论日语交流中的本音/建前与语境留白。"
            ),
            keyVocabulary = listOf("本音" to "true feelings", "建前" to "public facade", "察する" to "to read between the lines", "調和" to "harmony"),
            turns = listOf(
                ConversationTurn(
                    "Host",
                    "日本語の「本音と建前」について、どう感じられますか？",
                    "にほんごの「ほんねとたてまえ」について、どうかんじられますか？",
                    lt("What are your thoughts on honne and tatemae in Japanese?", "ما انطباعك عن مفهومي هوني وتاتيماي في اليابانية؟", "Que pensez-vous de honne et tatemae ?", "Wie empfindest du Honne und Tatemae?", "¿Qué opinas de honne y tatemae?", "您如何看待日语中的「本音与建前」？"),
                    lt("Discuss harmony (調和) and understanding unspoken cues (察する).", "تحدث عن الانسجام وفهم التلميحات.", "Évoquez l'harmonie et l'implicite.", "Nenne Harmonie und Zwischentöne.", "Menciona armonía y lo implícito.", "谈谈和谐(調和)与察言观色(察する)。"),
                    "最初は戸惑いましたが、人間関係の調和を保ち、相手の気持ちを察するための知恵だと感じるようになりました。",
                    "最初は難しいと思ったけど、調和を保つための大事な文化だよね。",
                    listOf("調和", "察"),
                    "POLITE"
                )
            )
        )
    )

    /**
     * Deterministic linguistic reply evaluator (NOT a generative AI claim).
     * Evaluates keyword coverage and basic polite/casual/keigo register indicators.
     */
    fun evaluateLearnerReply(turn: ConversationTurn, input: String): ConversationEvalResult {
        val cleaned = input.trim()
        if (cleaned.isEmpty()) {
            return ConversationEvalResult(
                matchPercent = 0,
                matchedKeywords = emptyList(),
                missingKeywords = turn.keyKeywords,
                registerDetected = "NONE",
                registerMatchesTarget = false,
                feedback = lt(
                    "Type or speak a Japanese response to receive keyword and register feedback.",
                    "اكتب أو انطق رداً باليابانية للحصول على تقييم الكلمات المفتاحية والأسلوب.",
                    "Écrivez ou prononcez une réponse en japonais.",
                    "Gib eine japanische Antwort ein oder sprich sie.",
                    "Escribe o di una respuesta en japonés.",
                    "输入或说出日语回答以获得关键词与语气检查。"
                )
            )
        }
        val matched = turn.keyKeywords.filter { cleaned.contains(it) }
        val missing = turn.keyKeywords.filterNot { cleaned.contains(it) }
        val pct = if (turn.keyKeywords.isEmpty()) 100 else (matched.size * 100) / turn.keyKeywords.size

        val hasKeigo = listOf("いたします", "いただけます", "ござい", "お送り", "ご報告", "ご確認", "申し訳", "伺い", "申し上げ", "貴社").any { cleaned.contains(it) }
        val hasPolite = listOf("です", "ます", "ました", "ません", "でしょうか", "ください", "お願い").any { cleaned.contains(it) }
        val detected = when {
            hasKeigo -> "KEIGO"
            hasPolite -> "POLITE"
            else -> "CASUAL"
        }
        val registerOk = when (turn.targetRegister) {
            "KEIGO" -> detected == "KEIGO" || detected == "POLITE"
            "POLITE" -> detected == "POLITE" || detected == "KEIGO"
            else -> detected == "CASUAL"
        }

        val feedback = when {
            pct >= 80 && registerOk -> lt(
                "Strong reply! Key expressions matched and your tone fits the scenario.",
                "رد ممتاز! طابقت الكلمات الأساسية والأسلوب مناسب للموقف.",
                "Excellente réponse ! Mots-clés et registre adaptés.",
                "Starke Antwort! Schlüsselwörter und Stil passen.",
                "¡Excelente respuesta! Palabras clave y registro adecuados.",
                "回答很好！关键词准确且语气符合场景。"
            )
            pct >= 50 && !registerOk -> lt(
                "Good vocabulary, but try adjusting your tone to ${turn.targetRegister.lowercase()}.",
                "مفردات جيدة، لكن حاول تعديل الأسلوب إلى ${turn.targetRegister.lowercase()}.",
                "Bon vocabulaire, mais ajustez le registre vers ${turn.targetRegister.lowercase()}.",
                "Guter Wortschatz, passe aber den Stil an (${turn.targetRegister.lowercase()}).",
                "Buen vocabulario, pero ajusta el registro a ${turn.targetRegister.lowercase()}.",
                "词汇不错，但建议调整语气为 ${turn.targetRegister.lowercase()}。"
            )
            pct >= 50 -> lt(
                "Nice start! Consider adding: ${missing.joinToString(", ")}.",
                "بداية جيدة! جرّب إضافة: ${missing.joinToString(", ")}.",
                "Bon début ! Ajoutez : ${missing.joinToString(", ")}.",
                "Guter Anfang! Ergänze: ${missing.joinToString(", ")}.",
                "¡Buen inicio! Agrega: ${missing.joinToString(", ")}.",
                "不错的开始！建议补充：${missing.joinToString("、")}。"
            )
            else -> lt(
                "Try including key terms such as ${missing.joinToString(", ")} (or compare with the model reply).",
                "حاول تضمين مصطلحات مثل ${missing.joinToString(", ")} أو قارن بالرد النموذجي.",
                "Essayez d'inclure : ${missing.joinToString(", ")}.",
                "Nutze Begriffe wie ${missing.joinToString(", ")}.",
                "Intenta incluir: ${missing.joinToString(", ")}.",
                "建议参考范例并加入：${missing.joinToString("、")}。"
            )
        }
        return ConversationEvalResult(
            matchPercent = pct,
            matchedKeywords = matched,
            missingKeywords = missing,
            registerDetected = detected,
            registerMatchesTarget = registerOk,
            feedback = feedback
        )
    }

    private fun lt(en: String, ar: String, fr: String, de: String, es: String, zh: String) =
        MultiText(en = en, ar = ar, fr = fr, de = de, es = es, zh = zh)
}
