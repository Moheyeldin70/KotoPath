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
    ),
    ReadingPassage(
        id = "r_n4_009", title = "郵便局での荷物発送", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Daily Life · Errands", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("すみません、この荷物を大阪まで送りたいんですが。", "すみません、この荷物[にもつ]を大阪[おおさか]まで送[おく]りたいんですが。",
                rMt("Excuse me, I'd like to send this package to Osaka.", "عفواً، أود إرسال هذا الطرد إلى أوساكا.", "Excusez-moi, je voudrais envoyer ce colis à Osaka.", "Entschuldigung, ich möchte dieses Paket nach Osaka senden.", "Perdón, quiero enviar este paquete a Osaka.", "不好意思，我想把这个包裹寄到大阪。")),
            ReadingSentence("かしこまりました。中身は何が入っていますか。", "かしこまりました。中身[なかみ]は何[なに]が入[はい]っていますか。",
                rMt("Certainly. What is inside the package?", "بكل سرور. ماذا يوجد بداخل الطرد؟", "Très bien. Qu'y a-t-il à l'intérieur ?", "Sehr gern. Was ist im Paket?", "Muy bien. ¿Qué contiene el paquete?", "好的，请问里面装的是什么？")),
            ReadingSentence("本とお菓子です。割れ物ではありません。", "本[ほん]とお菓子[かし]です。割[わ]れ物[もの]ではありません。",
                rMt("Books and sweets. Nothing fragile.", "كتب وحلوى، ولا توجد أشياء قابلة للكسر.", "Des livres et des bonbons. Rien de fragile.", "Bücher und Süßigkeiten. Nichts Zerbrechliches.", "Libros y dulces. Nada frágil.", "是书和点心，没有易碎品。")),
            ReadingSentence("それでしたら、明日の午前中に届く予定です。", "それでしたら、明日[あした]の午前中[ごぜんちゅう]に届[とど]く予定[よてい]です。",
                rMt("In that case, it is scheduled to arrive tomorrow morning.", "إذاً من المقرر أن يصل صباح الغد.", "Dans ce cas, il arrivera demain matin.", "Dann kommt es morgen Vormittag an.", "Entonces llegará mañana por la mañana.", "那样的话，预计明天上午送达。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("荷物", "にもつ", "package / luggage", "طرد / أمتعة"),
            ReadingVocabToken("中身", "なかみ", "contents", "محتويات"),
            ReadingVocabToken("割れ物", "われもの", "fragile item", "أغراض قابلة للكسر"),
            ReadingVocabToken("届く", "とどく", "to arrive / be delivered", "يصل (طرد/رسالة)")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Where is the package being sent?", "إلى أين سيُرسل الطرد؟", "Où est envoyé le colis ?", "Wohin geht das Paket?", "¿A dónde se envía?", "包裹要寄往哪里？"),
                listOf("Kyoto", "Tokyo", "Osaka", "Fukuoka"), 2,
                rMt("大阪まで送りたい = wants to send it to Osaka.", "大阪まで تعني إلى أوساكا.", "À Osaka.", "Nach Osaka.", "A Osaka.", "寄到大阪。")
            ),
            ComprehensionQuestion(
                rMt("When is the package scheduled to arrive?", "متى من المقرر وصول الطرد؟", "Quand arrivera-t-il ?", "Wann kommt es an?", "¿Cuándo llegará?", "包裹预计什么时候到达？"),
                listOf("Tonight", "Tomorrow morning", "Next Monday", "In three days"), 1,
                rMt("明日の午前中 = tomorrow morning.", "صباح الغد.", "Demain matin.", "Morgen Vormittag.", "Mañana por la mañana.", "明天上午。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_010", title = "天気予報のお知らせ", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Listening · Weather", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("今日の東京は朝からよく晴れていますが、夕方から雲が多くなるでしょう。", "今日[きょう]の東京[とうきょう]は朝[あさ]からよく晴[は]れていますが、夕方[ゆうがた]から雲[くも]が多[おお]くなるでしょう。",
                rMt("Tokyo is very sunny this morning, but clouds will likely increase from evening.", "طوكيو مشمسة اليوم منذ الصباح، لكن الغيوم ستكثر منذ المساء.", "Tokyo est ensoleillé ce matin, mais les nuages arrivent ce soir.", "Heute ist es sonnig, abends wird es wolkiger.", "Hoy hace sol, pero habrá más nubes por la tarde.", "今天东京早上晴空万里，但傍晚起云量可能增多。")),
            ReadingSentence("夜には所によって雨が降るかもしれません。", "夜[よる]には所[ところ]によって雨[あめ]が降[ふ]るかもしれません。",
                rMt("At night, it may rain in some areas.", "وقد تمطر في بعض المناطق ليلاً.", "Il pourrait pleuvoir par endroits cette nuit.", "Nachts regnet es stellenweise vielleicht.", "De noche quizá llueva en algunas zonas.", "晚上局部地区可能会下雨。")),
            ReadingSentence("最高気温は二十二度で、昨日より少し涼しく感じられそうです。", "最高気温[さいこうきおん]は二十二度[にじゅうにど]で、昨日[きのう]より少[すこ]し涼[すず]しく感[かん]じられそうです。",
                rMt("The high will be 22°C, so it will likely feel a bit cooler than yesterday.", "العظمى ٢٢ درجة وسيشعر الناس ببرودة ألطف من أمس.", "Maximal de 22°C, un peu plus frais qu'hier.", "Höchstwert 22°C, etwas kühler als gestern.", "Máxima de 22°C, más fresco que ayer.", "最高气温22度，体感会比昨天凉快一些。")),
            ReadingSentence("お出かけの際は、折りたたみ傘をお持ちください。", "お出[で]かけの際[さい]は、折[お]りたたみ傘[がさ]をお持[も]ちください。",
                rMt("When going out, please carry a folding umbrella.", "عند الخروج يرجى حمل مظلة قابلة للطي.", "Emportez un parapluie pliant en sortant.", "Nehmen Sie einen Taschenschirm mit.", "Lleve un paraguas plegable al salir.", "出门时请随身携带折叠伞。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("夕方", "ゆうがた", "early evening", "المساء المبكر"),
            ReadingVocabToken("最高気温", "さいこうきおん", "high temperature", "الحرارة العظمى"),
            ReadingVocabToken("涼しい", "すずしい", "cool / refreshing", "بارد لطيف"),
            ReadingVocabToken("折りたたみ傘", "おりたたみがさ", "folding umbrella", "مظلة قابلة للطي")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How will the weather change in the evening?", "كيف سيتغير الطقس في المساء؟", "Comment évolue la météo le soir ?", "Wie wird das Wetter abends?", "¿Cómo cambiará el clima?", "傍晚天气会如何变化？"),
                listOf("It will snow", "Clouds will increase", "It will get much hotter", "A typhoon arrives"), 1,
                rMt("夕方から雲が多くなるでしょう = clouds will increase.", "ستزداد الغيوم مساءً.", "Les nuages augmentent.", "Es wird wolkiger.", "Aumentarán las nubes.", "云量会增多。")
            ),
            ComprehensionQuestion(
                rMt("What item does the announcer recommend taking?", "ما الشيء الذي ينصح المذيع بأخذه؟", "Que conseille-t-on d'emporter ?", "Was soll man mitnehmen?", "¿Qué recomienda llevar?", "播音员建议随身带什么？"),
                listOf("Sunglasses", "A heavy winter coat", "A folding umbrella", "Boots"), 2,
                rMt("折りたたみ傘をお持ちください = bring a folding umbrella.", "مظلة قابلة للطي.", "Parapluie pliant.", "Taschenschirm.", "Paraguas plegable.", "折叠伞。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_011", title = "会社への遅刻メール", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Work · Email", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("佐藤部長、おはようございます。山田です。", "佐藤部長[さとうぶちょう]、おはようございます。山田[やまだ]です。",
                rMt("Good morning, Manager Sato. This is Yamada.", "صباح الخير سيد ساتو. معك يامادا.", "Bonjour M. Sato, c'est Yamada.", "Guten Morgen Herr Sato, hier ist Yamada.", "Buenos días Sr. Sato, soy Yamada.", "佐藤部长早上好，我是山田。")),
            ReadingSentence("事故で電車が止まってしまったため、今ホームで待っています。", "事故[じこ]で電車[でんしゃ]が止[と]まってしまったため、今[いま]ホームで待[ま]っています。",
                rMt("Because the train stopped due to an accident, I am waiting on the platform right now.", "بسبب توقف القطار لحادث، أنتظر حالياً على الرصيف.", "À cause d'un accident de train, j'attends sur le quai.", "Wegen eines Unfalls steht der Zug, ich warte am Gleis.", "Por un accidente se paró el tren y espero en el andén.", "因事故电车停运，我现在正在站台等候。")),
            ReadingSentence("十五分ほど遅れる予定ですが、九時十五分には着くと思います。", "十五分[じゅうごふん]ほど遅[おく]れる予定[よてい]ですが、九時十五分[くじじゅうごふん]には着[つ]くと思[おも]います。",
                rMt("I expect to be about 15 minutes late, and I think I'll arrive by 9:15.", "أتوقع التأخر قرابة ١٥ دقيقة وسأصل الساعة التاسعة والربع.", "J'aurai 15 minutes de retard et arriverai vers 9h15.", "Ich komme etwa 15 Minuten später, gegen 9:15 Uhr.", "Llegaré 15 minutos tarde, hacia las 9:15.", "预计会迟到大约十五分钟，九点十五分左右能到。")),
            ReadingSentence("ご迷惑をおかけして大変申し訳ありません。", "ご迷惑[めいわく]をおかけして大変申[たいへんもう]し訳[わけ]ありません。",
                rMt("I am terribly sorry for the inconvenience.", "أعتذر بشدة على الإزعاج.", "Toutes mes excuses pour le dérangement.", "Bitte entschuldigen Sie die Unannehmlichkeiten.", "Lamento mucho las molestias.", "给您添麻烦了，非常抱歉。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("事故", "じこ", "accident", "حادث"),
            ReadingVocabToken("遅れる", "おくれる", "to be late", "يتأخر"),
            ReadingVocabToken("迷惑", "めいわく", "trouble / inconvenience", "إزعاج / مضايقة"),
            ReadingVocabToken("申し訳ありません", "もうしわけありません", "very sorry (humble)", "أعتذر بشدة (رسمي)")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Why is Yamada going to be late?", "لماذا سيتأخر يامادا؟", "Pourquoi Yamada est-il en retard ?", "Warum verspätet sich Yamada?", "¿Por qué llega tarde Yamada?", "山田为什么会迟到？"),
                listOf("He overslept", "The train stopped due to an accident", "Traffic jam on a bus", "He forgot his keys"), 1,
                rMt("事故で電車が止まってしまった = train stopped due to accident.", "توقف القطار بسبب حادث.", "Accident sur la ligne.", "Zug steht wegen Unfall.", "Accidente del tren.", "电车因事故停运。")
            ),
            ComprehensionQuestion(
                rMt("What time does Yamada think he will arrive?", "في أي ساعة يعتقد يامادا أنه سيصل؟", "À quelle heure pense-t-il arriver ?", "Wann glaubt er anzukommen?", "¿A qué hora cree llegar?", "山田预计几点能到？"),
                listOf("8:45", "9:00", "9:15", "9:30"), 2,
                rMt("九時十五分には着くと思います = by 9:15.", "الساعة التاسعة والربع.", "À 9h15.", "Um 9:15 Uhr.", "A las 9:15.", "九点十五分。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_012", title = "銀行の口座開設", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Daily Life · Services", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("新しい銀行の口座を作りたいのですが、何が必要ですか。", "新[あたら]しい銀行[ぎんこう]の口座[こうざ]を作[つく]りたいのですが、何[なに]が必要[ひつよう]ですか。",
                rMt("I would like to open a new bank account; what do I need?", "أود فتح حساب بنكي جديد، ماذا أحتاج؟", "Je veux ouvrir un compte bancaire, que faut-il ?", "Ich möchte ein Konto eröffnen, was brauche ich?", "Quiero abrir una cuenta bancaria, ¿qué necesito?", "我想开一个新的银行账户，需要带什么？")),
            ReadingSentence("在留カードと、お名前の入ったはんこをお持ちください。", "在留[ざいりゅう]カードと、お名前[なまえ]の入[はい]ったはんこをお持[も]ちください。",
                rMt("Please bring your residence card and a personal stamp with your name on it.", "يرجى إحضار بطاقة الإقامة وختم الاسم الشخصي.", "Apportez votre carte de séjour et votre sceau personnel.", "Bitte bringen Sie Ihre Aufenthaltskarte und einen Stempel mit.", "Traiga su tarjeta de residencia y su sello.", "请携带在留卡和刻有您名字的印章。")),
            ReadingSentence("はんこがない場合は、サインでもかまいません。", "はんこがない場合[ばあい]は、サインでもかまいません。",
                rMt("If you don't have a stamp, a signature is also fine.", "إذا لم يكن لديك ختم، فلا بأس بالتوقيع.", "Sans sceau, une signature suffit.", "Ohne Stempel reicht auch eine Unterschrift.", "Si no tiene sello, basta una firma.", "如果没有印章，签名也可以。")),
            ReadingSentence("手続きは三十分ぐらいかかりますので、お時間に余裕を持ってお越しください。", "手続[てつづ]きは三十分[さんじゅっぷん]ぐらいかかりますので、お時間[じかん]に余裕[よゆう]を持[も]ってお越[こ]しください。",
                rMt("The procedure takes about 30 minutes, so please come with plenty of time.", "تستغرق الإجراءات قرابة ٣٠ دقيقة، لذا يرجى الحضور بوقت كافٍ.", "La procédure dure 30 minutes, prévoyez du temps.", "Der Vorgang dauert ca. 30 Minuten.", "El trámite tarda unos 30 minutos.", "办理手续大约需要三十分钟，请预留充足时间。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("口座", "こうざ", "bank account", "حساب بنكي"),
            ReadingVocabToken("必要", "ひつよう", "necessary", "ضروري"),
            ReadingVocabToken("手続き", "てつづき", "procedure", "إجراء / معاملة"),
            ReadingVocabToken("余裕", "よゆう", "extra room / spare time", "فائض / متسع")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What can replace a personal stamp (はんこ)?", "ما الذي يمكن أن يحلّ محل الختم الشخصي؟", "Qu'est-ce qui remplace le sceau ?", "Was ersetzt den Stempel?", "¿Qué sustituye al sello?", "没有印章的话可以用什么代替？"),
                listOf("A photo", "A handwritten signature", "A train pass", "Cash deposit"), 1,
                rMt("サインでもかまいません = a signature is also fine.", "التوقيع مقبول أيضاً.", "Une signature convient.", "Eine Unterschrift reicht.", "Una firma sirve.", "签名也可以。")
            ),
            ComprehensionQuestion(
                rMt("About how long does the procedure take?", "كم تستغرق المعاملة تقريباً؟", "Combien de temps dure la démarche ?", "Wie lange dauert der Vorgang?", "¿Cuánto tarda el trámite?", "手续大约需要多长时间？"),
                listOf("10 minutes", "30 minutes", "1 hour", "2 days"), 1,
                rMt("三十分ぐらいかかります = takes about 30 minutes.", "نحو ٣٠ دقيقة.", "Environ 30 minutes.", "Etwa 30 Minuten.", "Unos 30 minutos.", "大约三十分钟。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_013", title = "洋服屋での交換", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Shopping · Dialogue", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("昨日ここで買ったセーターなんですが、少しサイズが大きすぎたんです。", "昨日[きのう]ここで買[か]ったセーターなんですが、少[すこ]しサイズが大[おお]きすぎたんです。",
                rMt("About this sweater I bought here yesterday — the size turned out a bit too big.", "بخصوص هذه السترة التي اشتريتها أمس، مقاسها كبير قليلاً.", "Ce pull acheté hier est un peu trop grand.", "Dieser gestern gekaufte Pullover ist etwas zu groß.", "Este suéter que compré ayer me queda algo grande.", "我昨天在这里买的这件毛衣，尺码稍微大了一点。")),
            ReadingSentence("Mサイズに交換していただけませんか。", "Mサイズに交換[こうかん]していただけませんか。",
                rMt("Could you please exchange it for a size M?", "هل يمكنك استبدالها بمقاس M؟", "Pourriez-vous l'échanger contre du M ?", "Könnten Sie ihn gegen Größe M tauschen?", "¿Me lo podría cambiar por una talla M?", "能帮我换成M码吗？")),
            ReadingSentence("レシートはお持ちですか。 — はい、こちらです。", "レシートはお持[も]ちですか。 — はい、こちらです。",
                rMt("Do you have the receipt? — Yes, here it is.", "هل معك الإيصال؟ — نعم، تفضل.", "Avez-vous le ticket ? — Oui, le voici.", "Haben Sie den Bon? — Ja, hier.", "¿Tiene el recibo? — Sí, aquí está.", "请问您带小票了吗？——带了，在这里。")),
            ReadingSentence("在庫がございますので、すぐにお取りいたします。", "在庫[ざいこ]がございますので、すぐにお取[と]りいたします。",
                rMt("We have it in stock, so I will get one for you right away.", "القطعة متوفرة في المخزون، سأحضرها لك حالاً.", "Nous l'avons en stock, je vais la chercher.", "Wir haben sie auf Lager, ich hole sie sofort.", "Tenemos stock, se la traigo enseguida.", "店里有库存，我马上给您拿。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("交換", "こうかん", "exchange", "استبدال"),
            ReadingVocabToken("レシート", "れしーと", "receipt", "إيصال"),
            ReadingVocabToken("在庫", "ざいこ", "stock / inventory", "مخزون")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Why does the customer want to exchange the sweater?", "لماذا يريد العميل استبدال السترة؟", "Pourquoi échanger le pull ?", "Warum will der Kunde tauschen?", "¿Por qué quiere cambiarlo?", "顾客为什么要换这件毛衣？"),
                listOf("Wrong color", "It has a hole", "It is too big", "It is too expensive"), 2,
                rMt("サイズが大きすぎた = size was too big.", "المقاس كبير جداً.", "Trop grand.", "Zu groß.", "Demasiado grande.", "尺码太大了。")
            ),
            ComprehensionQuestion(
                rMt("What did the clerk ask to see before exchanging?", "ما الذي طلبه الموظف قبل الاستبدال؟", "Que demande le vendeur ?", "Was verlangt der Verkäufer?", "¿Qué pidió el dependiente?", "店员在退换前要看什么？"),
                listOf("A passport", "The receipt", "A membership card", "Cash"), 1,
                rMt("レシートはお持ちですか = Do you have the receipt?", "هل معك الإيصال؟", "Le ticket.", "Den Bon.", "El recibo.", "小票。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_014", title = "大学のクラブ紹介", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "School · Culture", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("私は大学に入ってから、写真クラブに入りました。", "私[わたし]は大学[だいがく]に入[はい]ってから、写真[しゃしん]クラブに入[はい]りました。",
                rMt("After entering university, I joined the photography club.", "بعد التحاقي بالجامعة انضممت إلى نادي التصوير.", "À l'université, j'ai rejoint le club photo.", "An der Uni trat ich dem Fotoclub bei.", "Al entrar a la universidad me uní al club de fotografía.", "进大学后，我加入了摄影社。")),
            ReadingSentence("毎週水曜日の放課後に集まって、お互いの写真を見せ合います。", "毎週水曜日[まいしゅうすいようび]の放課後[ほうかご]に集[あつ]まって、お互[たが]いの写真[しゃしん]を見[み]せ合[あ]います。",
                rMt("We gather every Wednesday after class and show our photos to each other.", "نجتمع كل أربعاء بعد الدوام لنعرض صورنا على بعضنا.", "On se réunit le mercredi après les cours pour partager nos photos.", "Mittwochs nach dem Unterricht zeigen wir uns unsere Fotos.", "Nos reunimos cada miércoles para mostrar nuestras fotos.", "每周三放学后聚在一起互相展示拍的照片。")),
            ReadingSentence("来月の文化祭では、みんなの作品を体育館の前に飾るつもりです。", "来月[らいげつ]の文化祭[ぶんかさい]では、みんなの作品[さくひん]を体育館[たいいくかん]の前[まえ]に飾[かざ]るつもりです。",
                rMt("At next month's cultural festival, we plan to display everyone's works in front of the gym.", "في المهرجان الثقافي القادم نخطط لعرض أعمال الجميع أمام الصالة الرياضية.", "Au festival culturel, nous exposerons nos œuvres devant le gymnase.", "Beim Schulfest stellen wir unsere Werke vor der Halle aus.", "En el festival cultural expondremos frente al gimnasio.", "下个月的文化节上，我们打算在体育馆前展出大家的作品。")),
            ReadingSentence("新しい友達もたくさんできて、とても楽しいです。", "新[あたら]しい友達[ともだち]もたくさんできて、とても楽[たの]しいです。",
                rMt("I made lots of new friends too, so it's really fun.", "وتكوّن لدي الكثير من الأصدقاء الجدد، الأمر ممتع للغاية.", "Je me suis fait plein d'amis, c'est super.", "Ich fand viele neue Freunde, es macht Spaß.", "Hice muchos amigos nuevos y es muy divertido.", "还交了很多新朋友，非常开心。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("放課後", "ほうかご", "after school", "بعد الدوام المدرسي"),
            ReadingVocabToken("文化祭", "ぶんかさい", "cultural festival", "مهرجان ثقافي"),
            ReadingVocabToken("作品", "さくひん", "work / piece of art", "عمل فني"),
            ReadingVocabToken("飾る", "かざる", "to display / decorate", "يزين / يعرض")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("When does the photography club meet?", "متى يجتمع نادي التصوير؟", "Quand le club se réunit-il ?", "Wann trifft sich der Club?", "¿Cuándo se reúne el club?", "摄影社什么时候聚会？"),
                listOf("Every Monday morning", "Every Wednesday after class", "Every Friday night", "Once a month"), 1,
                rMt("毎週水曜日の放課後 = every Wednesday after class.", "كل أربعاء بعد الدوام.", "Mercredi après les cours.", "Mittwochs nach der Schule.", "Miércoles tras clase.", "每周三放学后。")
            ),
            ComprehensionQuestion(
                rMt("Where will they display their photos next month?", "أين سيعرضون صورهم الشهر القادم؟", "Où exposeront-ils les photos ?", "Wo hängen sie die Fotos auf?", "¿Dónde expondrán las fotos?", "下个月将在哪里展出作品？"),
                listOf("Inside the library", "In front of the gym", "At the city station", "Online only"), 1,
                rMt("体育館の前に飾るつもり = in front of the gym.", "أمام الصالة الرياضية.", "Devant le gymnase.", "Vor der Sporthalle.", "Frente al gimnasio.", "体育馆前。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_015", title = "新しいアパートのルール", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Home · Rules", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("ごみの日は、燃えるごみが月曜日と木曜日です。", "ごみの日[ひ]は、燃[も]えるごみが月曜日[げつようび]と木曜日[もくようび]です。",
                rMt("For trash days, burnable garbage is collected on Mondays and Thursdays.", "أيام النفايات: القابلة للحرق يومي الإثنين والخميس.", "Les déchets brûlables sont ramassés lundi et jeudi.", "Restmüll wird montags und donnerstags abgeholt.", "La basura quemable se recoge lunes y jueves.", "垃圾回收日：可燃垃圾是周一和周四。")),
            ReadingSentence("必ず朝の八時までに指定の場所に出してください。", "必[かなら]ず朝[あさ]の八時[はちじ]までに指定[してい]の場所[ばしょ]に出[だ]してください。",
                rMt("Please be sure to put it out at the designated spot by 8 a.m.", "يرجى إخراجها دائماً قبل الثامنة صباحاً في المكان المحدد.", "Sortez-les impérativement avant 8h au lieu prévu.", "Bitte unbedingt bis 8 Uhr am Sammelplatz abstellen.", "Sáquela siempre antes de las 8 en el lugar indicado.", "请务必在早上八点前放到指定地点。")),
            ReadingSentence("夜十時以降は、大きな音や洗濯機を使わないようにしてください。", "夜十時以降[よるじゅうじいこう]は、大[おお]きな音[おと]や洗濯機[せんたくき]を使[つか]わないようにしてください。",
                rMt("After 10 p.m., please try not to make loud noises or run the washing machine.", "بعد العاشرة ليلاً يرجى تجنب الضوضاء وتشغيل الغسالة.", "Après 22h, évitez le bruit et la machine à laver.", "Nach 22 Uhr bitte leise sein und nicht waschen.", "Después de las 10 p.m. evite ruidos y lavadora.", "晚上十点以后，请尽量不要发出大声音或使用洗衣机。")),
            ReadingSentence("みんなが気持ちよく住めるように、ご協力をお願いします。", "みんなが気持[きも]ちよく住[す]めるように、ご協力[きょうりょく]をお願[ねが]いします。",
                rMt("We ask for your cooperation so that everyone can live comfortably.", "نرجو تعاونكم حتى يعيش الجميع براحة.", "Merci de coopérer pour le confort de tous.", "Danke für Ihre Rücksichtnahme.", "Gracias por cooperar por la convivencia.", "请大家多多配合，让所有人都能住得舒心。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("燃えるごみ", "もえるごみ", "burnable trash", "نفايات قابلة للحرق"),
            ReadingVocabToken("指定", "してい", "designated", "محدد / مخصص"),
            ReadingVocabToken("洗濯機", "せんたくき", "washing machine", "غسالة"),
            ReadingVocabToken("協力", "きょうりょく", "cooperation", "تعاون")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("By what time must burnable trash be put out?", "في أي وقت يجب إخراج النفايات القابلة للحرق كحد أقصى؟", "Avant quelle heure sortir les déchets ?", "Bis wann muss der Müll raus?", "¿Antes de qué hora sacar la basura?", "必须在几点前扔可燃垃圾？"),
                listOf("7 a.m.", "8 a.m.", "10 a.m.", "10 p.m."), 1,
                rMt("朝の八時までに = by 8 a.m.", "بحلول الثامنة صباحاً.", "Avant 8h.", "Bis 8 Uhr.", "Antes de las 8.", "早上八点前。")
            ),
            ComprehensionQuestion(
                rMt("What should residents avoid after 10 p.m.?", "ما الذي يجب تجنبه بعد العاشرة ليلاً؟", "Qu'éviter après 22h ?", "Was ab 22 Uhr vermeiden?", "¿Qué evitar tras las 22h?", "晚上十点后应避免做什么？"),
                listOf("Taking a walk", "Using the washing machine", "Reading books", "Throwing away mail"), 1,
                rMt("洗濯機を使わないように = try not to use the washing machine.", "عدم تشغيل الغسالة بعد العاشرة.", "Éviter la machine à laver.", "Keine Waschmaschine nutzen.", "No usar la lavadora.", "不要使用洗衣机。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_016", title = "図書館の利用案内", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Study · Announcement", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("この図書館では、一度に十冊まで二週間借りることができます。", "この図書館[としょかん]では、一度[いちど]に十冊[じゅっさつ]まで二週間[にしゅうかん]借[か]りることができます。",
                rMt("At this library, you can borrow up to ten books at a time for two weeks.", "في هذه المكتبة يمكنك استعارة حتى عشرة كتب لمدة أسبوعين.", "On peut emprunter 10 livres pour deux semaines.", "Sie können bis zu 10 Bücher für zwei Wochen leihen.", "Puede pedir hasta 10 libros por dos semanas.", "本图书馆一次最多可借十本书，借期两周。")),
            ReadingSentence("もし読み終わらない場合は、インターネットで期間をのばすこともできます。", "もし読[よ]み終[お]わらない場合[ばあい]は、インターネットで期間[きかん]をのばすこともできます。",
                rMt("If you haven't finished reading, you can also extend the period online.", "إذا لم تنهِ القراءة يمكنك تمديد المدة عبر الإنترنت.", "Vous pouvez prolonger le prêt en ligne.", "Die Frist lässt sich online verlängern.", "Puede renovar el préstamo por internet.", "如果没读完，还可以在网上延长借阅时间。")),
            ReadingSentence("ただし、次の予約が入っている本は延長できませんのでご注意ください。", "ただし、次[つぎ]の予約[よやく]が入[はい]っている本[ほん]は延長[えんちょう]できませんのでご注意[ちゅうい]ください。",
                rMt("However, please note that books with another reservation cannot be extended.", "لكن انتبه: الكتب المحجوزة من قِبل شخص آخر لا يمكن تمديدها.", "Les livres déjà réservés ne sont pas renouvelables.", "Reservierte Bücher sind nicht verlängerbar.", "Los libros reservados no se renuevan.", "不过请注意，已有他人预约的书籍不能续借。")),
            ReadingSentence("休館日は毎週月曜日です。返却ポストは夜でも使えます。", "休館日[きゅうかんび]は毎週月曜日[まいしゅうげつようび]です。返却[へんきゃく]ポストは夜[よる]でも使[つか]えます。",
                rMt("The library is closed every Monday. The return box can be used even at night.", "المكتبة مغلقة كل إثنين، ويمكن استخدام صندوق الإرجاع حتى ليلاً.", "Fermé le lundi. La boîte de retour reste ouverte la nuit.", "Montags geschlossen. Rückgabebox rund um die Uhr nutzbar.", "Cerrado los lunes. El buzón funciona de noche.", "每周一闭馆，还书箱夜间也可以正常使用。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("延長", "えんちょう", "extension", "تمديد"),
            ReadingVocabToken("休館日", "きゅうかんび", "closed day", "يوم الإغلاق"),
            ReadingVocabToken("返却", "へんきゃく", "return (item)", "إرجاع")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Which books CANNOT be extended online?", "أي الكتب لا يمكن تمديد استعارتها؟", "Quels livres ne peuvent être prolongés ?", "Welche Bücher sind nicht verlängerbar?", "¿Qué libros no se pueden renovar?", "哪些书不能在线续借？"),
                listOf("Thick novels", "Books reserved by someone else", "Old magazines", "Children's books"), 1,
                rMt("次の予約が入っている本 = books with another reservation.", "الكتب المحجوزة من شخص آخر.", "Livres réservés par autrui.", "Bereits reservierte Bücher.", "Libros ya reservados.", "已有他人预约的书。")
            ),
            ComprehensionQuestion(
                rMt("How can you return a book on Monday night?", "كيف يمكنك إعادة كتاب ليلة الإثنين؟", "Comment rendre un livre lundi soir ?", "Wie gibt man montags abends zurück?", "¿Cómo devolver un libro el lunes por la noche?", "周一晚上怎么还书？"),
                listOf("By mailing it", "Using the return box", "You cannot until Wednesday", "Giving it to a friend"), 1,
                rMt("返却ポストは夜でも使えます = return box works at night.", "باستخدام صندوق الإرجاع.", "Par la boîte de retour.", "Über die Rückgabebox.", "En el buzón de devolución.", "使用还书箱。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_017", title = "夏祭りの計画", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Culture · Diary", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("今度の土曜日に、神社の近くで夏祭りがあります。", "今度[こんど]の土曜日[どようび]に、神社[じんじゃ]の近[ちか]くで夏祭[なつまつ]りがあります。",
                rMt("This coming Saturday, there is a summer festival near the shrine.", "يوم السبت القادم يقام مهرجان الصيف قرب الضريح.", "Samedi prochain, fête d'été près du sanctuaire.", "Diesen Samstag ist Sommerfest am Schrein.", "Este sábado hay un festival de verano junto al santuario.", "这周六神社附近有夏日祭。")),
            ReadingSentence("去年は浴衣を着ていかなかったので、今年はぜひ着てみたいです。", "去年[きょねん]は浴衣[ゆかた]を着[き]ていかなかったので、今年[ことし]はぜひ着[き]てみたいです。",
                rMt("I didn't wear a yukata last year, so I'd really love to try wearing one this year.", "لم أرتدِ اليوكاتا العام الماضي، لذا أتمنى حقاً تجربتها هذا العام.", "L'an dernier je n'avais pas de yukata, cette année j'essaierai.", "Letztes Jahr trug ich keinen Yukata, heuer probiere ich es.", "El año pasado no llevé yukata, este año quiero probarlo.", "去年没穿浴衣，今年一定要试着穿一次。")),
            ReadingSentence("たこ焼きやかき氷を食べてから、八時の花火を見る予定です。", "たこ焼[や]きやかき氷[ごおり]を食[た]べてから、八時[はちじ]の花火[はなび]を見[み]る予定[よてい]です。",
                rMt("After eating takoyaki and shaved ice, we plan to watch the 8 p.m. fireworks.", "بعد أكل التاكوياكي والثلج المبروش نخطط لمشاهدة الألعاب النارية الساعة الثامنة.", "Après takoyaki et glace pilée, place aux feux d'artifice à 20h.", "Nach Takoyaki und Eis schauen wir um 20 Uhr das Feuerwerk.", "Tras comer takoyaki y granizado, veremos los fuegos a las 8.", "打算吃完章鱼烧和刨冰后，去看八点的烟花。")),
            ReadingSentence("人が多くて迷いやすいので、駅の改札で六時に待ち合わせます。", "人[ひと]が多[おお]くて迷[まよ]いやすいので、駅[えき]の改札[かいさつ]で六時[ろくじ]に待[ま]ち合[あ]わせます。",
                rMt("Since it's crowded and easy to get lost, we'll meet at the station ticket gate at 6.", "بسبب الازدحام وسهولة التوهان، سنلتقي عند بوابة المحطة السادسة.", "Comme c'est bondé, rendez-vous aux portillons à 18h.", "Wegen der Menge treffen wir uns um 18 Uhr am Gate.", "Por la multitud, quedamos en la puerta de la estación a las 6.", "人多容易走散，所以我们约好六点在车站检票口碰头。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("神社", "じんじゃ", "Shinto shrine", "ضريح شنتو"),
            ReadingVocabToken("花火", "はなび", "fireworks", "ألعاب نارية"),
            ReadingVocabToken("改札", "かいさつ", "ticket gate", "بوابة التذاكر"),
            ReadingVocabToken("待ち合わせる", "まちあわせる", "to meet up by appointment", "يلتقي في موعد محدد")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What time do the fireworks start?", "في أي ساعة تبدأ الألعاب النارية؟", "À quelle heure commencent les feux ?", "Wann startet das Feuerwerk?", "¿A qué hora empiezan los fuegos?", "烟花几点开始？"),
                listOf("6 p.m.", "7 p.m.", "8 p.m.", "9 p.m."), 2,
                rMt("八時の花火 = fireworks at 8 p.m.", "الساعة الثامنة مساءً.", "À 20h.", "Um 20 Uhr.", "A las 8 p.m.", "晚上八点。")
            ),
            ComprehensionQuestion(
                rMt("Where will they meet up?", "أين سيلتقون؟", "Où se retrouvent-ils ?", "Wo treffen sie sich?", "¿Dónde quedan?", "他们在哪里碰头？"),
                listOf("Inside the shrine", "At the station ticket gate", "At the shaved ice stall", "In front of a shop"), 1,
                rMt("駅の改札で待ち合わせます = meet at the station ticket gate.", "عند بوابة تذاكر المحطة.", "Aux portillons de la gare.", "Am Bahnhofs-Gate.", "En la puerta de la estación.", "车站检票口。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_018", title = "健康のための習慣", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Health · Essay", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("去年まで、私は運動が嫌いでほとんど歩きませんでした。", "去年[きょねん]まで、私[わたし]は運動[うんどう]が嫌[きら]いでほとんど歩[ある]きませんでした。",
                rMt("Until last year, I hated exercise and hardly walked at all.", "حتى العام الماضي كنت أكره الرياضة وبالكاد أمشي.", "Jusqu'à l'an dernier, je détestais le sport.", "Bis letztes Jahr hasste ich Sport und ging kaum.", "Hasta el año pasado odiaba el ejercicio.", "直到去年，我都很讨厌运动，几乎不走路。")),
            ReadingSentence("しかし、体が疲れやすくなったので、毎朝三十分走るようにしました。", "しかし、体[からだ]が疲[つか]れやすくなったので、毎朝三十分[まいあささんじゅっぷん]走[はし]るようにしました。",
                rMt("However, my body started getting tired easily, so I made an effort to jog 30 minutes every morning.", "لكن جسدي صار يتعب بسرعة، لذا حرصت على الجري نصف ساعة كل صباح.", "Mais comme je me fatiguais vite, j'ai couru 30 min par matin.", "Da ich schnell müde wurde, jogge ich nun morgens 30 Min.", "Como me cansaba rápido, corro 30 min cada mañana.", "但身体变得容易累，所以我开始努力每天早上跑三十分钟。")),
            ReadingSentence("最初はとても大変でしたが、三か月続けるうちに楽しくなりました。", "最初[さいしょ]はとても大変[たいへん]でしたが、三[さん]か月続[げつつづ]けるうちに楽[たの]しくなりました。",
                rMt("At first it was very hard, but while continuing for three months it became enjoyable.", "في البداية كان صعباً جداً، ولكن مع الاستمرار ثلاثة أشهر أصبح ممتعاً.", "Dur au début, puis agréable au bout de trois mois.", "Anfangs hart, nach drei Monaten machte es Spaß.", "Al principio fue duro, pero tras tres meses me gustó.", "一开始非常辛苦，但坚持三个月后就变得开心起来了。")),
            ReadingSentence("今では階段を使っても、前ほど息が切れなくなりました。", "今[いま]では階段[かいだん]を使[つか]っても、前[まえ]ほど息[いき]が切[き]れなくなりました。",
                rMt("Nowadays even when I take the stairs, I no longer run out of breath like before.", "الآن حتى عندما أصعد الدرج لم أعد أنقطع أنفاسي مثل السابق.", "Même dans les escaliers, je ne m'essouffle plus.", "Selbst auf Treppen komme ich kaum noch außer Atem.", "Incluso en escaleras ya no me falta el aire.", "现在就算走楼梯，也不会像以前那样喘不过气了。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("運動", "うんどう", "exercise", "رياضة / تمرين"),
            ReadingVocabToken("階段", "かいだん", "stairs", "درج / سلالم"),
            ReadingVocabToken("息が切れる", "いきがきれる", "to run out of breath", "ينقطع نَفَسُه")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Why did the writer start jogging every morning?", "لماذا بدأ الكاتب الجري كل صباح؟", "Pourquoi a-t-il commencé à courir ?", "Warum begann er zu joggen?", "¿Por qué empezó a correr?", "作者为什么开始每天晨跑？"),
                listOf("To join a race", "His body got tired easily", "A friend invited him", "To save train fare"), 1,
                rMt("体が疲れやすくなったので = because his body grew tired easily.", "لأن جسده أصبح يتعب بسرعة.", "Il se fatiguait vite.", "Er wurde schnell müde.", "Se cansaba fácilmente.", "身体变得容易疲劳。")
            ),
            ComprehensionQuestion(
                rMt("How did the writer feel after continuing for three months?", "كيف شعر الكاتب بعد الاستمرار ثلاثة أشهر؟", "Qu'a-t-il ressenti après 3 mois ?", "Wie fühlte er sich nach drei Monaten?", "¿Cómo se sintió tras 3 meses?", "坚持三个月后作者感觉怎样？"),
                listOf("He gave up", "It became enjoyable", "It hurt his knees", "He switched to swimming"), 1,
                rMt("楽しくなりました = it became enjoyable.", "أصبح الأمر ممتعاً.", "C'est devenu agréable.", "Es machte Spaß.", "Se volvió divertido.", "变得很开心。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_019", title = "レストランでの注文変更", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Listening · Restaurant", estimatedMinutes = 3,
        sentences = listOf(
            ReadingSentence("すみません、さっき注文したカレーの辛さを変えることはできますか。", "すみません、さっき注文[ちゅうもん]したカレーの辛[から]さを変[か]えることはできますか。",
                rMt("Excuse me, can I change the spiciness of the curry I just ordered?", "عفواً، هل يمكن تغيير درجة حرارة الكاري الذي طلبته قبل قليل؟", "Puis-je changer le piquant du curry commandé ?", "Kann ich die Schärfe des Currys noch ändern?", "¿Puedo cambiar el picante del curry que pedí?", "不好意思，请问能改一下刚才点的咖喱辣度吗？")),
            ReadingSentence("申し訳ありませんが、確認してまいります。", "申[もう]し訳[わけ]ありませんが、確認[かくにん]してまいります。",
                rMt("Certainly, let me go check in the kitchen for you.", "عذراً، سأذهب للتحقق في المطبخ وأعود.", "Un instant, je vais vérifier en cuisine.", "Ich prüfe das kurz in der Küche.", "Un momento, voy a consultarlo.", "非常抱歉，我去厨房确认一下。")),
            ReadingSentence("お待たせしました。まだ作り始める前でしたので、甘口に変更できます。", "お待[ま]たせしました。まだ作[つく]り始[はじ]める前[まえ]でしたので、甘口[あまくち]に変更[へんこう]できます。",
                rMt("Thank you for waiting. Since we hadn't started cooking yet, we can change it to mild.", "شكراً لانتظارك. لم يبدأ الطهي بعد، لذا يمكن تغييره إلى قليل التوابل.", "Merci d'avoir patienté. Nous pouvons le passer en doux.", "Es wurde noch nicht begonnen, wir ändern auf mild.", "Aún no empezaron, así que lo cambiamos a suave.", "久等了，还没开始做，所以可以改成甜口不辣的。")),
            ReadingSentence("ありがとうございます。助かりました。", "ありがとうございます。助[たす]かりました。",
                rMt("Thank you so much. That really helps!", "شكراً جزيلاً، لقد أنقذتني!", "Merci beaucoup, ça m'arrange !", "Vielen Dank, das hilft sehr!", "¡Muchas gracias, qué alivio!", "太谢谢您了，帮了大忙！"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("辛さ", "からさ", "spiciness", "درجة الحرارة/البهار"),
            ReadingVocabToken("甘口", "あまくち", "mild / sweet flavor", "طعم خفيف غير حار"),
            ReadingVocabToken("変更", "へんこう", "change / modification", "تغيير / تعديل"),
            ReadingVocabToken("助かる", "たすかる", "to be helped / relieved", "ينجو / يرتاح بمساعدة")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Why was the restaurant able to change the order?", "لماذا تمكن المطعم من تعديل الطلب؟", "Pourquoi le changement était possible ?", "Warum war die Änderung möglich?", "¿Por qué pudieron cambiarlo?", "餐厅为什么能帮顾客改辣度？"),
                listOf("It was a takeaway order", "They hadn't started making it yet", "They had an extra mild curry", "The chef recommended mild"), 1,
                rMt("まだ作り始める前でしたので = before they started making it.", "لم يبدأوا بتحضيره بعد.", "Pas encore commencé.", "Noch nicht begonnen.", "Aún no habían empezado.", "还没开始制作。")
            ),
            ComprehensionQuestion(
                rMt("What flavor did the customer change the curry to?", "إلى أي طعم غيّر العميل الكاري؟", "Quelle saveur a choisi le client ?", "Welche Schärfe wurde gewählt?", "¿A qué sabor lo cambió?", "顾客把咖喱改成了什么口味？"),
                listOf("Extra spicy", "Medium spicy", "Mild (甘口)", "Garlic flavor"), 2,
                rMt("甘口に変更できます = change to mild.", "تغييره إلى甘口 (خفيف).", "Passé en doux (甘口).", "Auf mild (甘口).", "A suave (甘口).", "改成甘口（甜口不辣）。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n4_020", title = "日本の四季と旅行", jlptLevel = JlptLevel.N4,
        difficulty = "Moderate", topic = "Culture · Travel", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("日本には春・夏・秋・冬の四つの季節があり、景色が大きく変わります。", "日本[にほん]には春[はる]・夏[なつ]・秋[あき]・冬[ふゆ]の四[よっ]つの季節[きせつ]があり、景色[けしき]が大[おお]きく変[か]わります。",
                rMt("Japan has four seasons — spring, summer, autumn, and winter — and the scenery changes dramatically.", "في اليابان أربعة فصول هي الربيع والصيف والخريف والشتاء وتتغير المناظر كثيراً.", "Le Japon a quatre saisons aux paysages changeants.", "Japan hat vier Jahreszeiten mit wechselnder Natur.", "Japón tiene cuatro estaciones con paisajes distintos.", "日本有春夏秋冬四个季节，风景变化非常大。")),
            ReadingSentence("春は公園の桜が美しく、多くの人が花見を楽しみます。", "春[はる]は公園[こうえん]の桜[さくら]が美[うつく]しく、多[おお]くの人[ひと]が花見[はなみ]を楽[たの]しみます。",
                rMt("In spring the cherry blossoms in parks are gorgeous, and many people enjoy hanami.", "في الربيع تزدهر أزهار الكرز بالحدائق ويستمتع الناس بالهانامي.", "Au printemps, les cerisiers en fleurs ravissent les visiteurs.", "Im Frühling blühen die Kirschen prächtig.", "En primavera los cerezos se llenan de flor.", "春天公园里的樱花十分美丽，许多人会去赏花。")),
            ReadingSentence("秋になると山が赤や黄色に染まって、ハイキングにぴったりの季節です。", "秋[あき]になると山[やま]が赤[あか]や黄色[きいろ]に染[そ]まって、ハイキングにぴったりの季節[きせつ]です。",
                rMt("When autumn arrives, the mountains turn red and yellow — ideal for hiking.", "في الخريف تتلون الجبال بالأحمر والأصفر، مما يجعله مثالياً للمشي الجبلي.", "En automne, les montagnes rougissent, parfait pour randonner.", "Im Herbst leuchten die Berge rot und gelb.", "En otoño las montañas se tiñen de rojo y amarillo.", "一到秋天群山染上红黄色彩，非常适合徒步旅行。")),
            ReadingSentence("みなさんはどの季節の日本へ行ってみたいですか。", "みなさんはどの季節[きせつ]の日本[にほん]へ行[い]ってみたいですか。",
                rMt("In which season would you like to try visiting Japan?", "في أي فصل تودون تجربة زيارة اليابان؟", "En quelle saison aimeriez-vous visiter le Japon ?", "In welcher Jahreszeit möchten Sie Japan besuchen?", "¿En qué estación les gustaría visitar Japón?", "大家最想在哪个季节去日本看看呢？"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("季節", "きせつ", "season", "فصل من السنة"),
            ReadingVocabToken("景色", "けしき", "scenery", "منظر طبيعي"),
            ReadingVocabToken("染まる", "そまる", "to be dyed / turn color", "يتصبغ / يتلون")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Which season is described as ideal for hiking?", "أي فصل وُصف بأنه مثالي للمشي الجبلي؟", "Quelle saison convient à la randonnée ?", "Welche Jahreszeit passt zum Wandern?", "¿Qué estación es ideal para caminar?", "文章说哪个季节最适合徒步？"),
                listOf("Spring", "Summer", "Autumn", "Winter"), 2,
                rMt("秋になると…ハイキングにぴったりの季節 = autumn is ideal for hiking.", "الخريف مثالي للمشي الجبلي.", "L'automne.", "Der Herbst.", "El otoño.", "秋天。")
            ),
            ComprehensionQuestion(
                rMt("What do many people enjoy in parks during spring?", "بماذا يستمتع كثير من الناس في الحدائق ربيعاً؟", "Qu'apprécie-t-on au printemps ?", "Was genießen viele im Frühling?", "¿Qué disfrutan en primavera?", "春天人们在公园里喜欢参加什么活动？"),
                listOf("Skiing", "Hanami (cherry blossom viewing)", "Beach swimming", "Fireworks"), 1,
                rMt("多くの人が花見を楽しみます = enjoy cherry blossom viewing.", "مشاهدة أزهار الكرز (هانامي).", "Admirer les cerisiers.", "Kirschblütenfest (Hanami).", "Ver cerezos en flor.", "赏樱花（花见）。")
            )
        )
    )
)
