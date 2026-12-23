package com.example.data.curriculum.reading

import com.example.domain.ComprehensionQuestion
import com.example.domain.JlptLevel
import com.example.domain.ReadingPassage
import com.example.domain.ReadingSentence
import com.example.domain.ReadingVocabToken

internal val readingN4Passages: List<ReadingPassage> = listOf(
    ReadingPassage(
        id = "r_n4_001", title = "京都の約束", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Travel", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("来月、友達と京都へ旅行する約束をしました。", "来月[らいげつ]、友達[ともだち]と京都[きょうと]へ旅行[りょこう]する約束[やくそく]をしました。",
                rMt("Next month, I promised to travel to Kyoto with a friend.", "الشهر القادم وعدت صديقاً بالسفر إلى كيوتو.", "Le mois prochain, je vais à Kyoto avec un ami.", "Nächsten Monat reise ich mit einem Freund nach Kyoto.", "El próximo mes viajaré a Kioto con un amigo.", "下个月我和朋友约定去京都旅行。")),
            ReadingSentence("先週から少しずつ準備を続けています。", "先週[せんしゅう]から少[すこ]しずつ準備[じゅんび]を続[つづ]けています。",
                rMt("Since last week, I've been preparing little by little.", "منذ الأسبوع الماضي وأنا أواصل التحضير شيئاً فشيئاً.", "Je prépare petit à petit depuis la semaine dernière.", "Seit letzter Woche bereite ich mich vor.", "Desde la semana pasada preparo poco a poco.", "从上周起我一直在一点点做准备。")),
            ReadingSentence("いい経験になると思います。", "いい経験[けいけん]になると思[おも]います。",
                rMt("I think it will be a wonderful experience.", "أعتقد أنها ستكون تجربة رائعة.", "Je pense que ce sera une belle expérience.", "Es wird sicher eine tolle Erfahrung.", "Creo que será una gran experiencia.", "我觉得这会是一段很好的经历。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("約束", "やくそく", "promise / plan", "وعد / موعد", linkedVocabId = "v_n4_002"),
            ReadingVocabToken("準備", "じゅんび", "preparation", "تحضير", linkedVocabId = "v_n4_003"),
            ReadingVocabToken("続ける", "つづける", "to continue", "يواصل", linkedVocabId = "v_n4_007"),
            ReadingVocabToken("経験", "けいけん", "experience", "خبرة / تجربة", linkedVocabId = "v_n4_001")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("When did the writer start preparing?", "متى بدأ الكاتب بالتحضير؟", "Quand la préparation a-t-elle commencé ?", "Wann begannen die Vorbereitungen?", "¿Cuándo empezó a prepararse?", "作者什么时候开始准备的？"),
                listOf("Yesterday", "Last week", "Last year", "Tomorrow"), 1,
                rMt("先週から means 'since last week'.", "先週から تعني منذ الأسبوع الماضي.", "先週から = depuis la semaine dernière.", "先週から = seit letzter Woche.", "先週から = desde la semana pasada.", "先週から＝从上周起。")
            ),
            ComprehensionQuestion(
                rMt("Who is the writer traveling with?", "مع من سيسافر الكاتب؟", "Avec qui voyage-t-il ?", "Mit wem reist der Autor?", "¿Con quién viaja?", "作者和谁一起去旅行？"),
                listOf("Family", "Alone", "A friend", "A teacher"), 2,
                rMt("友達と means with a friend.", "友達と تعني مع صديق.", "友達と = avec un ami.", "友達と = mit einem Freund.", "友達と = con un amigo.", "友達と＝和朋友一起。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_002", title = "レストランの予約", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Listening · Phone Call", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("お電話ありがとうございます。さくらレストランでございます。", "お電話[でんわ]ありがとうございます。さくらレストランでございます。",
                rMt("Thank you for calling. This is Sakura Restaurant.", "شكراً لاتصالك. هذا مطعم ساكورا.", "Merci de votre appel. Restaurant Sakura.", "Danke für Ihren Anruf. Restaurant Sakura.", "Gracias por llamar. Restaurante Sakura.", "感谢来电，这里是樱花餐厅。")),
            ReadingSentence("金曜日の夜七時に、四人で予約したいのですが。", "金曜日[きんようび]の夜七時[よるしちじ]に、四人[よにん]で予約[よやく]したいのですが。",
                rMt("I would like to make a reservation for four at 7 PM on Friday.", "أودّ الحجز لأربعة أشخاص الساعة السابعة مساء الجمعة.", "Je voudrais réserver pour quatre vendredi à 19h.", "Ich möchte Freitag um 19 Uhr für vier reservieren.", "Quisiera reservar para cuatro el viernes a las 7.", "我想预订周五晚上七点四个人的座位。")),
            ReadingSentence("かしこまりました。禁煙席でよろしいでしょうか。", "かしこまりました。禁煙席[きんえんせき]でよろしいでしょうか。",
                rMt("Certainly. Would a non-smoking table be alright?", "بكل سرور. هل تناسبكم طاولة لغير المدخنين؟", "Très bien. Une table non-fumeur convient ?", "Sehr gern. Ist ein Nichtrauchertisch recht?", "Muy bien. ¿Mesa para no fumadores?", "好的，请问安排无烟席可以吗？")),
            ReadingSentence("はい、お願いします。あと、窓の近くがいいです。", "はい、お願[ねが]いします。あと、窓[まど]の近[ちか]くがいいです。",
                rMt("Yes, please. Also, near the window would be nice.", "نعم من فضلك، ويفضّل قرب النافذة أيضاً.", "Oui s'il vous plaît, et près de la fenêtre.", "Ja bitte, gerne am Fenster.", "Sí, y cerca de la ventana si es posible.", "好的，另外希望能靠窗。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("予約", "よやく", "reservation", "حجز"),
            ReadingVocabToken("禁煙席", "きんえんせき", "non-smoking seat", "مقعد لغير المدخنين"),
            ReadingVocabToken("かしこまりました", "かしこまりました", "certainly (polite)", "بكل سرور (رسمي)"),
            ReadingVocabToken("窓", "まど", "window", "نافذة")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How many people is the reservation for?", "لكم شخصاً الحجز؟", "Pour combien de personnes ?", "Für wie viele Personen?", "¿Para cuántas personas?", "一共预订了几个人？"),
                listOf("Two", "Three", "Four", "Six"), 2,
                rMt("四人で予約したい = reserve for four people.", "四人で تعني أربعة أشخاص.", "四人で = pour quatre.", "四人で = für vier.", "四人で = para cuatro.", "四人で＝四个人。")
            ),
            ComprehensionQuestion(
                rMt("What seating preference did the caller request?", "ما المكان الذي فضّله المتصل للجلوس؟", "Quelle place souhaite-t-il ?", "Welchen Sitzplatz möchte der Anrufer?", "¿Qué asiento pidió?", "来电者希望坐在哪里？"),
                listOf("By the kitchen", "Near the window", "Outdoor patio", "Counter seat"), 1,
                rMt("窓の近くがいいです = near the window would be good.", "قرب النافذة.", "Près de la fenêtre.", "Am Fenster.", "Cerca de la ventana.", "靠窗的位置。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_003", title = "電車のアナウンス", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Listening · Announcement", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("まもなく渋谷、渋谷です。お出口は左側です。", "まもなく渋谷[しぶや]、渋谷[しぶや]です。お出口[でぐち]は左側[ひだりがわ]です。",
                rMt("We will soon arrive at Shibuya. The doors on the left will open.", "سنصل حالاً إلى شيبويا. المخرج على الجهة اليسرى.", "Arrivée imminente à Shibuya. Sortie à gauche.", "Wir erreichen bald Shibuya. Ausstieg links.", "Próxima parada Shibuya. Salida a la izquierda.", "即将到达涩谷，请从左侧车门下车。")),
            ReadingSentence("銀座線と井の頭線はお乗り換えください。", "銀座線[ぎんざせん]と井[い]の頭線[かしらせん]はお乗[の]り換[か]えください。",
                rMt("Please transfer here for the Ginza Line and the Inokashira Line.", "يرجى التحويل هنا لخطي غينزا وإينوكاشيرا.", "Correspondance pour les lignes Ginza et Inokashira.", "Bitte hier in die Ginza- und Inokashira-Linie umsteigen.", "Haga transbordo a las líneas Ginza e Inokashira.", "换乘银座线和井之头线的乘客请在本站下车。")),
            ReadingSentence("お降りの際は、お忘れ物にご注意ください。", "お降[お]りの際[さい]は、お忘[わす]れ物[もの]にご注意[ちゅうい]ください。",
                rMt("When getting off, please be careful not to leave any belongings behind.", "عند النزول يرجى الانتباه لعدم نسيان متعلقاتكم.", "N'oubliez aucun effet personnel en descendant.", "Bitte achten Sie beim Aussteigen auf Ihre Sachen.", "Al bajar, no olvide sus pertenencias.", "下车时请注意不要遗忘随身物品。")),
            ReadingSentence("駆け込み乗車は危険ですので、おやめください。", "駆[か]け込[こ]み乗車[じょうしゃ]は危険[きけん]ですので、おやめください。",
                rMt("Rushing onto the train is dangerous, so please refrain from doing so.", "الجري للحاق بالقطار عند إغلاق الأبواب خطير، يرجى تجنبه.", "Courir pour monter est dangereux, merci d'éviter.", "Aufspringen ist gefährlich, bitte unterlassen.", "Correr para subir es peligroso, evítelo.", "冲刺上车非常危险，请勿这样做。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("まもなく", "まもなく", "soon / shortly", "قريباً / حالاً"),
            ReadingVocabToken("乗り換える", "のりかえる", "to transfer trains", "يبدّل القطار"),
            ReadingVocabToken("忘れ物", "わすれもの", "lost/forgotten item", "مفقودات / شيء منسي"),
            ReadingVocabToken("危険", "きけん", "dangerous", "خطير")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("On which side do the doors open at Shibuya?", "على أي جهة تُفتح الأبواب في شيبويا؟", "De quel côté sont les portes ?", "Auf welcher Seite öffnet die Tür?", "¿De qué lado se abre la puerta?", "涩谷站哪一侧车门会开？"),
                listOf("Left side", "Right side", "Both sides", "Back only"), 0,
                rMt("お出口は左側です = exit is on the left side.", "المخرج على اليسار.", "Sortie à gauche.", "Ausstieg links.", "Salida a la izquierda.", "左侧下车。")
            ),
            ComprehensionQuestion(
                rMt("What does the announcement ask passengers NOT to do?", "ما الذي يطلب الإعلان من الركاب عدم فعله؟", "Que ne faut-il pas faire ?", "Was sollen Fahrgäste unterlassen?", "¿Qué pide evitar el anuncio?", "广播提醒乘客不要做什么？"),
                listOf("Stand near windows", "Rush onto the closing train", "Transfer lines", "Sit down"), 1,
                rMt("駆け込み乗車はおやめください = please don't rush onto the train.", "عدم الجري للحاق بالقطار.", "Ne pas courir pour monter.", "Nicht aufspringen.", "No correr para subir.", "请不要冲刺上车。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_004", title = "お医者さんとの会話", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Health · Dialogue", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("今日はどうされましたか。 — 昨日から喉が痛くて、少し熱があります。", "今日[きょう]はどうされましたか。 — 昨日[きのう]から喉[のど]が痛[いた]くて、少[すこ]し熱[ねつ]があります。",
                rMt("What brings you in today? — Since yesterday my throat hurts and I have a slight fever.", "ممّ تشكو اليوم؟ — منذ أمس يؤلمني حلقي ولدي حرارة خفيفة.", "Qu'avez-vous ? — Mal de gorge et légère fièvre depuis hier.", "Was fehlt Ihnen? — Seit gestern Halsschmerzen und leichtes Fieber.", "¿Qué le pasa? — Dolor de garganta y fiebre leve desde ayer.", "今天哪里不舒服？——从昨天起喉咙痛，有点发烧。")),
            ReadingSentence("分かりました。軽い風邪のようですね。", "分[わ]かりました。軽[かる]い風邪[かぜ]のようですね。",
                rMt("I see. It looks like a mild cold.", "فهمت. يبدو أنه نزلة برد خفيفة.", "Je vois. C'est un léger rhume.", "Verstehe. Eine leichte Erkältung.", "Ya veo. Parece un resfriado leve.", "明白了，看起来是轻微感冒。")),
            ReadingSentence("この薬を毎食後に飲んでください。", "この薬[くすり]を毎食後[まいしょくご]に飲[の]んでください。",
                rMt("Please take this medicine after every meal.", "يرجى تناول هذا الدواء بعد كل وجبة.", "Prenez ce médicament après chaque repas.", "Nehmen Sie die Medizin nach jeder Mahlzeit.", "Tome esta medicina después de cada comida.", "请在每次饭后服用这种药。")),
            ReadingSentence("そして、今日は暖かくして早く寝たほうがいいですよ。", "そして、今日[きょう]は暖[あたた]かくして早[はや]く寝[ね]たほうがいいですよ。",
                rMt("And today, you'd better stay warm and go to bed early.", "والأفضل اليوم أن تبقى دافئاً وتنام مبكراً.", "Restez au chaud et couchez-vous tôt.", "Halten Sie sich warm und schlafen Sie früh.", "Abríguese y duerma temprano hoy.", "而且今天最好注意保暖、早点睡觉。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("喉", "のど", "throat", "حلق"),
            ReadingVocabToken("熱", "ねつ", "fever / heat", "حمّى / حرارة"),
            ReadingVocabToken("風邪", "かぜ", "common cold", "نزلة برد"),
            ReadingVocabToken("毎食後", "まいしょくご", "after every meal", "بعد كل وجبة")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("When should the patient take the medicine?", "متى يجب على المريض تناول الدواء؟", "Quand prendre le médicament ?", "Wann soll die Medizin genommen werden?", "¿Cuándo tomar la medicina?", "病人什么时候吃药？"),
                listOf("Before breakfast only", "After every meal", "Before sleeping", "Only when feeling pain"), 1,
                rMt("毎食後に = after every meal.", "بعد كل وجبة.", "Après chaque repas.", "Nach jeder Mahlzeit.", "Después de cada comida.", "每次饭后。")
            ),
            ComprehensionQuestion(
                rMt("What did the doctor diagnose?", "ما تشخيص الطبيب؟", "Quel est le diagnostic ?", "Was ist die Diagnose?", "¿Cuál es el diagnóstico?", "医生的诊断是什么？"),
                listOf("A broken arm", "A mild cold", "Food poisoning", "Allergies"), 1,
                rMt("軽い風邪 = a mild cold.", "نزلة برد خفيفة.", "Un léger rhume.", "Leichte Erkältung.", "Resfriado leve.", "轻微感冒。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_005", title = "アルバイトの面接", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Work · Dialogue", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("週に何日ぐらい働けますか。", "週[しゅう]に何日[なんにち]ぐらい働[はたら]けますか。",
                rMt("About how many days a week can you work?", "كم يوماً تقريباً يمكنك العمل في الأسبوع؟", "Combien de jours par semaine pouvez-vous travailler ?", "Wie viele Tage pro Woche können Sie arbeiten?", "¿Cuántos días a la semana puede trabajar?", "每周大概能工作几天？")),
            ReadingSentence("月曜日と水曜日と土曜日に入ることができます。", "月曜日[げつようび]と水曜日[すいようび]と土曜日[どようび]に入[はい]ることができます。",
                rMt("I can take shifts on Mondays, Wednesdays, and Saturdays.", "أستطيع العمل أيام الإثنين والأربعاء والسبت.", "Je suis disponible lundi, mercredi et samedi.", "Ich kann montags, mittwochs und samstags arbeiten.", "Puedo lunes, miércoles y sábados.", "我可以排周一、周三和周六的班。")),
            ReadingSentence("接客の経験はありますか。", "接客[せっきゃく]の経験[けいけん]はありますか。",
                rMt("Do you have any customer service experience?", "هل لديك خبرة في خدمة العملاء؟", "Avez-vous de l'expérience en service client ?", "Haben Sie Erfahrung im Kundenservice?", "¿Tiene experiencia en atención al cliente?", "有接待顾客的经验吗？")),
            ReadingSentence("はい、去年本屋で半年ぐらい働いていました。", "はい、去年[きょねん]本屋[ほんや]で半年[はんとし]ぐらい働[はたら]いていました。",
                rMt("Yes, last year I worked at a bookstore for about half a year.", "نعم، العام الماضي عملت في مكتبة لنحو نصف عام.", "Oui, j'ai travaillé six mois en librairie l'an dernier.", "Ja, letztes Jahr ein halbes Jahr in einer Buchhandlung.", "Sí, trabajé en una librería seis meses.", "有的，去年我在书店工作了大约半年。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("面接", "めんせつ", "interview", "مقابلة عمل"),
            ReadingVocabToken("接客", "せっきゃく", "customer service", "خدمة العملاء"),
            ReadingVocabToken("半年", "はんとし", "half a year", "نصف سنة"),
            ReadingVocabToken("本屋", "ほんや", "bookstore", "مكتبة بيع كتب")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How many days a week can the applicant work?", "كم يوماً في الأسبوع يستطيع المتقدم العمل؟", "Combien de jours ?", "Wie viele Tage?", "¿Cuántos días?", "申请人每周能工作几天？"),
                listOf("Two days", "Three days", "Five days", "Every day"), 1,
                rMt("月・水・土 = three days a week.", "ثلاثة أيام أسبوعياً.", "Trois jours.", "Drei Tage.", "Tres días.", "三天（周一、周三、周六）。")
            ),
            ComprehensionQuestion(
                rMt("Where did the applicant work previously?", "أين عمل المتقدم سابقاً؟", "Où a-t-il travaillé avant ?", "Wo arbeitete er zuvor?", "¿Dónde trabajó antes?", "申请人之前在哪里工作过？"),
                listOf("A restaurant", "A convenience store", "A bookstore", "A hotel"), 2,
                rMt("本屋で半年ぐらい働いていました.", "عمل في مكتبة لنصف عام.", "Dans une librairie.", "In einer Buchhandlung.", "En una librería.", "在书店。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_006", title = "温泉旅館の案内", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Travel", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("本日は当旅館にお越しいただき、ありがとうございます。", "本日[ほんじつ]は当旅館[とうりょかん]にお越[こ]しいただき、ありがとうございます。",
                rMt("Thank you for visiting our ryokan today.", "شكراً لزيارتكم نُزلنا التقليدي اليوم.", "Merci de votre visite dans notre ryokan aujourd'hui.", "Vielen Dank für Ihren Besuch in unserem Ryokan.", "Gracias por visitar nuestro ryokan hoy.", "感谢您今天光临本旅馆。")),
            ReadingSentence("ご夕食は六時から一階の食堂でご用意いたします。", "ご夕食[ゆうしょく]は六時[ろくじ]から一階[いっかい]の食堂[しょくどう]でご用意[ようい]いたします。",
                rMt("Dinner will be served in the first-floor dining room from 6:00.", "يُقدّم العشاء في قاعة الطعام بالطابق الأول من الساعة السادسة.", "Le dîner est servi dès 18h au rez-de-chaussée.", "Abendessen gibt es ab 18 Uhr im Speisesaal im Erdgeschoss.", "La cena se sirve a las 6 en el comedor del primer piso.", "晚餐将于六点起在一楼餐厅供应。")),
            ReadingSentence("大浴場は夜十一時まで、朝は六時からご利用いただけます。", "大浴場[だいよくじょう]は夜[よる]十一時[じゅういちじ]まで、朝[あさ]は六時[ろくじ]からご利用[りよう]いただけます。",
                rMt("The large public bath is open until 11 p.m. and from 6 a.m.", "الحمّام الكبير متاح حتى الحادية عشرة ليلاً ومن السادسة صباحاً.", "Le grand bain est ouvert jusqu'à 23h et dès 6h.", "Das große Bad ist bis 23 Uhr und ab 6 Uhr geöffnet.", "El baño grande abre hasta las 23h y desde las 6h.", "大浴场开放至晚十一点，早晨六点起可用。")),
            ReadingSentence("お部屋の浴衣を着て、どうぞゆっくりお過ごしください。", "お部屋[へや]の浴衣[ゆかた]を着[き]て、どうぞゆっくりお過[す]ごしください。",
                rMt("Please wear the yukata in your room and enjoy a relaxing stay.", "ارتدوا اليوكاتا الموجودة في الغرفة واستمتعوا بإقامة هادئة.", "Portez le yukata de votre chambre et détendez-vous.", "Ziehen Sie den Yukata an und entspannen Sie sich.", "Póngase el yukata de su habitación y descanse.", "请换上房间里的浴衣，悠闲享受住宿时光。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("旅館", "りょかん", "traditional inn", "نُزل تقليدي"),
            ReadingVocabToken("夕食", "ゆうしょく", "dinner", "عشاء"),
            ReadingVocabToken("浴衣", "ゆかた", "casual cotton kimono", "يوكاتا")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Where is dinner served?", "أين يُقدّم العشاء؟", "Où le dîner est-il servi ?", "Wo gibt es Abendessen?", "¿Dónde se sirve la cena?", "晚餐在哪里供应？"),
                listOf("In the guest room", "First-floor dining room", "Next to the bath", "On the roof"), 1,
                rMt("一階の食堂 = first-floor dining room.", "قاعة الطعام في الطابق الأول.", "Au rez-de-chaussée.", "Im Erdgeschoss.", "En el primer piso.", "一階の食堂＝一楼餐厅。")
            ),
            ComprehensionQuestion(
                rMt("Until what time is the large bath open at night?", "إلى أي ساعة يبقى الحمّام الكبير مفتوحاً ليلاً؟", "Jusqu'à quelle heure le bain ouvre-t-il le soir ?", "Bis wann ist das Bad abends offen?", "¿Hasta qué hora abre el baño de noche?", "大浴场晚上开放到几点？"),
                listOf("9 p.m.", "10 p.m.", "11 p.m.", "Midnight"), 2,
                rMt("夜十一時まで = until 11 p.m.", "حتى الحادية عشرة ليلاً.", "Jusqu'à 23h.", "Bis 23 Uhr.", "Hasta las 23h.", "夜十一時まで＝晚上十一点前。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_007", title = "落とし物の連絡", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Daily Life", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("もしもし、さっき山手線に黒い傘を忘れてしまいました。", "もしもし、さっき山手線[やまのてせん]に黒[くろ]い傘[かさ]を忘[わす]れてしまいました。",
                rMt("Hello, I accidentally left a black umbrella on the Yamanote Line a moment ago.", "مرحباً، نسيت قبل قليل مظلة سوداء في خط يامانوتي.", "Allô, j'ai oublié un parapluie noir dans la ligne Yamanote.", "Hallo, ich habe vorhin einen schwarzen Schirm in der Yamanote-Linie vergessen.", "Hola, olvidé hace un momento un paraguas negro en la línea Yamanote.", "喂，我刚才把一把黑伞忘在山手线上了。")),
            ReadingSentence("何時ごろ、どの車両に乗っていましたか。", "何時[なんじ]ごろ、どの車両[しゃりょう]に乗[の]っていましたか。",
                rMt("Around what time, and which car were you riding in?", "في أي ساعة تقريباً، وفي أي عربة كنت؟", "Vers quelle heure et dans quelle voiture étiez-vous ?", "Gegen welche Uhrzeit und in welchem Wagen waren Sie?", "¿A qué hora y en qué vagón iba?", "大概几点钟，您坐在几号车厢？")),
            ReadingSentence("四時ごろ新宿で降りたので、たぶん三号車だと思います。", "四時[よじ]ごろ新宿[しんじゅく]で降[お]りたので、たぶん三号車[さんごうしゃ]だと思[おも]います。",
                rMt("I got off at Shinjuku around 4:00, so I think it was car number 3.", "نزلت في شينجوكو حوالي الرابعة، لذا أعتقد أنها العربة الثالثة.", "Je suis descendu à Shinjuku vers 16h, probablement voiture 3.", "Ich stieg gegen 16 Uhr in Shinjuku aus, vermutlich Wagen 3.", "Bajé en Shinjuku sobre las 4, creo que era el vagón 3.", "我四点左右在新宿下车，大概是三号车厢。")),
            ReadingSentence("確認して折り返しお電話いたしますので、お名前をお願いします。", "確認[かくにん]して折[お]り返[かえ]しお電話[でんわ]いたしますので、お名前[なまえ]をお願[ねが]いします。",
                rMt("We will check and call you back, so may I have your name?", "سنتحقق ونعاود الاتصال بك، هل يمكنك تزويدي باسمك؟", "Nous vérifions et vous rappelons ; quel est votre nom ?", "Wir prüfen es und rufen zurück. Wie ist Ihr Name?", "Lo comprobaremos y le devolvemos la llamada; ¿su nombre?", "我们确认后给您回电，请问您贵姓？"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("傘", "かさ", "umbrella", "مظلة"),
            ReadingVocabToken("車両", "しゃりょう", "train car", "عربة قطار"),
            ReadingVocabToken("確認", "かくにん", "confirmation", "تأكيد / تحقق")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What item was left behind?", "ما الغرض الذي نُسِيَ؟", "Quel objet a été oublié ?", "Was wurde vergessen?", "¿Qué objeto se olvidó?", "遗失了什么物品？"),
                listOf("A brown bag", "A black umbrella", "A red wallet", "A phone"), 1,
                rMt("黒い傘 = black umbrella.", "مظلة سوداء.", "Parapluie noir.", "Schwarzer Schirm.", "Paraguas negro.", "黒い傘＝黑伞。")
            ),
            ComprehensionQuestion(
                rMt("What will the staff do next?", "ماذا سيفعل الموظف بعد ذلك؟", "Que va faire l'employé ensuite ?", "Was tut der Mitarbeiter nun?", "¿Qué hará el personal ahora?", "工作人员接下来会做什么？"),
                listOf("Check and call back", "Close the station", "Send an email tomorrow", "Ask the caller to wait on the platform"), 0,
                rMt("確認して折り返しお電話いたします = check and call back.", "سيتحقق ويعاود الاتصال.", "Vérifier et rappeler.", "Prüfen und zurückrufen.", "Comprobar y devolver la llamada.", "确认后回电。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_008", title = "引っ越しの準備", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Home", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("来週の土曜日に、新しいアパートへ引っ越します。", "来週[らいしゅう]の土曜日[どようび]に、新[あたら]しいアパートへ引[ひ]っ越[こ]します。",
                rMt("Next Saturday, I am moving into a new apartment.", "يوم السبت القادم سأنتقل إلى شقة جديدة.", "Samedi prochain, j'emménage dans un nouvel appartement.", "Nächsten Samstag ziehe ich in eine neue Wohnung.", "El próximo sábado me mudo a un piso nuevo.", "下周六我要搬进新公寓。")),
            ReadingSentence("大切な書類はまとめておきましたが、本がまだ箱に入っていません。", "大切[たいせつ]な書類[しょるい]はまとめておきましたが、本[ほん]がまだ箱[はこ]に入[はい]っていません。",
                rMt("I have already organized my important documents, though the books aren't boxed yet.", "رتّبت المستندات المهمة مسبقاً، لكن الكتب لم تُوضع في الصناديق بعد.", "J'ai déjà rangé les documents, mais les livres ne sont pas en cartons.", "Wichtige Unterlagen sind sortiert, die Bücher aber noch nicht verpackt.", "Ya ordené los documentos, pero los libros aún no están en cajas.", "重要文件已经提前整理好，但书还没装箱。")),
            ReadingSentence("当日は隣の人にあいさつするための小さなお菓子も持って行くつもりです。", "当日[とうじつ]は隣[となり]の人[ひと]にあいさつするための小[ちい]さなお菓子[かし]も持[も]って行[い]くつもりです。",
                rMt("That day I also plan to bring small sweets to greet my new neighbors.", "أخطط أيضاً لجلب حلوى بسيطة لتحية الجيران الجدد.", "Je prévois d'apporter des douceurs pour saluer les voisins.", "Ich bringe auch Süßigkeiten für die neuen Nachbarn mit.", "Planeo llevar dulces para saludar a los vecinos.", "当天我还打算带点小点心去向新邻居打招呼。")),
            ReadingSentence("住所の変更手続きも忘れずに市役所でしておきます。", "住所[じゅうしょ]の変更[へんこう]手続[てつづ]きも忘[わす]れずに市役所[しやくしょ]でしておきます。",
                rMt("I will also make sure to update my address at city hall.", "ولن أنسى إتمام معاملة تغيير العنوان في البلدية.", "Je n'oublierai pas le changement d'adresse en mairie.", "Ich melde die Adresse rechtzeitig im Rathaus um.", "Tampoco olvidaré cambiar mi dirección en el ayuntamiento.", "我也会记得提前去市政厅办理住址变更手续。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("引っ越す", "ひっこす", "to move house", "ينتقل لسكن جديد"),
            ReadingVocabToken("書類", "しょるい", "documents", "مستندات"),
            ReadingVocabToken("市役所", "しやくしょ", "city hall", "مبنى البلدية")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What has NOT been packed yet?", "ما الذي لم يُحزم بعد؟", "Qu'est-ce qui n'est pas encore emballé ?", "Was ist noch nicht eingepackt?", "¿Qué falta por empaquetar?", "什么东西还没有装箱？"),
                listOf("Important documents", "Books", "Sweets for neighbors", "Clothes"), 1,
                rMt("本がまだ箱に入っていません = books aren't boxed yet.", "الكتب لم تُوضع في الصناديق بعد.", "Les livres ne sont pas en cartons.", "Die Bücher sind noch nicht verpackt.", "Los libros no están en cajas.", "书还没有装进箱子。")
            ),
            ComprehensionQuestion(
                rMt("Why will the speaker bring small sweets?", "لماذا سيحضر المتحدث حلوى صغيرة؟", "Pourquoi apporte-t-il des douceurs ?", "Warum bringt er Süßigkeiten mit?", "¿Por qué llevará dulces?", "为什么准备带小点心？"),
                listOf("To greet the neighbors", "For the moving crew", "For city hall staff", "As lunch"), 0,
                rMt("隣の人にあいさつするため = to greet the neighbors.", "لتحية الجيران الجدد.", "Pour saluer les voisins.", "Für die Nachbarn.", "Para saludar a los vecinos.", "为了向邻居打招呼。")
            )
        )
    )
)
