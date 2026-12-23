package com.example.data.curriculum.reading

import com.example.domain.ComprehensionQuestion
import com.example.domain.JlptLevel
import com.example.domain.MultiText
import com.example.domain.ReadingPassage
import com.example.domain.ReadingSentence
import com.example.domain.ReadingVocabToken

internal fun rMt(en: String, ar: String, fr: String, de: String, es: String, zh: String) =
    MultiText(en, ar, fr, de, es, zh)

internal val readingN5Passages: List<ReadingPassage> = listOf(
    ReadingPassage(
        id = "r_n5_001", title = "朝のカフェで", jlptLevel = JlptLevel.N5,
        difficulty = "Gentle", topic = "Daily Life", estimatedMinutes = 2,
        sentences = listOf(
            ReadingSentence("毎朝、駅の近くのカフェへ行きます。", "毎朝[まいあさ]、駅[えき]の近[ちか]くのカフェへ行[い]きます。",
                rMt("Every morning, I go to a café near the station.", "كل صباح أذهب إلى مقهى قريب من المحطة.", "Chaque matin je vais dans un café près de la gare.", "Jeden Morgen gehe ich in ein Café am Bahnhof.", "Cada mañana voy a una cafetería cerca de la estación.", "每天早上我都会去车站附近的咖啡馆。")),
            ReadingSentence("そこで熱いお茶とパンを食べます。", "そこで熱[あつ]いお茶[ちゃ]とパンを食[た]べます。",
                rMt("There, I have hot tea and bread.", "هناك أتناول الشاي الساخن والخبز.", "Là-bas je prends du thé chaud et du pain.", "Dort trinke ich heißen Tee und esse Brot.", "Allí tomo té caliente y pan.", "在那里我喝热茶、吃面包。")),
            ReadingSentence("窓からきれいな山が見えます。", "窓[まど]からきれいな山[やま]が見[み]えます。",
                rMt("From the window, I can see a beautiful mountain.", "من النافذة أستطيع رؤية جبل جميل.", "De la fenêtre je vois une belle montagne.", "Vom Fenster aus sieht man einen schönen Berg.", "Desde la ventana veo una bonita montaña.", "从窗户可以看到美丽的山。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("駅", "えき", "train station", "محطة قطار", linkedVocabId = "v_n5_010"),
            ReadingVocabToken("行く", "いく", "to go", "يذهب", linkedVocabId = "v_n5_003", linkedKanjiId = "k_n5_005"),
            ReadingVocabToken("食べる", "たべる", "to eat", "يأكل", linkedVocabId = "v_n5_001", linkedKanjiId = "k_n5_008"),
            ReadingVocabToken("山", "やま", "mountain", "جبل", linkedVocabId = "v_n5_007", linkedKanjiId = "k_n5_003")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Where is the café located?", "أين يقع المقهى؟", "Où est le café ?", "Wo liegt das Café?", "¿Dónde está el café?", "咖啡馆在哪里？"),
                listOf("Near the station", "Inside a library", "On top of a mountain", "At school"), 0,
                rMt("駅の近く means near the station.", "駅の近く تعني بالقرب من المحطة.", "駅の近く = près de la gare.", "駅の近く = am Bahnhof.", "駅の近く = cerca de la estación.", "駅の近く＝车站附近。")
            ),
            ComprehensionQuestion(
                rMt("What can be seen from the window?", "ماذا يمكن رؤيته من النافذة؟", "Que voit-on de la fenêtre ?", "Was sieht man vom Fenster?", "¿Qué se ve desde la ventana?", "从窗户能看到什么？"),
                listOf("The sea", "A big park", "A beautiful mountain", "A busy highway"), 2,
                rMt("きれいな山が見えます = you can see a beautiful mountain.", "きれいな山が見えます = يُرى جبل جميل.", "きれいな山 = belle montagne.", "きれいな山 = schöner Berg.", "きれいな山 = montaña bonita.", "きれいな山＝美丽的山。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n5_002", title = "駅での会話", jlptLevel = JlptLevel.N5,
        difficulty = "Gentle", topic = "Listening · Dialogue", estimatedMinutes = 2,
        sentences = listOf(
            ReadingSentence("すみません、新宿行きの電車は何番線ですか。", "すみません、新宿行[しんじゅくゆ]きの電車[でんしゃ]は何番線[なんばんせん]ですか。",
                rMt("Excuse me, which platform is the train bound for Shinjuku?", "عذراً، من أي رصيف ينطلق القطار المتجه إلى شينجوكو؟", "Excusez-moi, quel quai pour le train vers Shinjuku ?", "Entschuldigung, welches Gleis fährt nach Shinjuku?", "Disculpe, ¿qué andén sale hacia Shinjuku?", "请问去新宿的电车在几号站台？")),
            ReadingSentence("新宿行きは三番線です。もうすぐ来ますよ。", "新宿行[しんじゅくゆ]きは三番線[さんばんせん]です。もうすぐ来[き]ますよ。",
                rMt("The train for Shinjuku is on platform 3. It's coming soon.", "قطار شينجوكو على الرصيف الثالث وسيصل قريباً.", "Le train pour Shinjuku est au quai 3. Il arrive bientôt.", "Der Zug nach Shinjuku fährt auf Gleis 3. Er kommt gleich.", "El tren a Shinjuku está en el andén 3. Llega pronto.", "去新宿的电车在三号站台，马上就到了。")),
            ReadingSentence("ありがとうございます。切符はどこで買いますか。", "ありがとうございます。切符[きっぷ]はどこで買[か]いますか。",
                rMt("Thank you. Where can I buy a ticket?", "شكراً لك. من أين أشتري التذكرة؟", "Merci. Où puis-je acheter un billet ?", "Danke. Wo kaufe ich eine Fahrkarte?", "Gracias. ¿Dónde compro el billete?", "谢谢，请问在哪里买票？")),
            ReadingSentence("あそこの青い機械で買えます。急いでくださいね。", "あそこの青[あお]い機械[きかい]で買[か]えます。急[いそ]いでくださいね。",
                rMt("You can buy one at that blue machine over there. Please hurry!", "يمكنك شراؤها من الآلة الزرقاء هناك. أسرع من فضلك!", "Vous pouvez l'acheter à cette machine bleue là-bas. Dépêchez-vous !", "Am blauen Automaten dort drüben. Beeilen Sie sich bitte!", "En esa máquina azul de allí. ¡Date prisa!", "可以在那边蓝色的机器买，请快一点哦。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("電車", "でんしゃ", "train", "قطار كهربائي"),
            ReadingVocabToken("番線", "ばんせん", "platform number", "رقم الرصيف"),
            ReadingVocabToken("切符", "きっぷ", "ticket", "تذكرة"),
            ReadingVocabToken("機械", "きかい", "machine", "آلة / جهاز"),
            ReadingVocabToken("急ぐ", "いそぐ", "to hurry", "يسرع")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Which platform goes to Shinjuku?", "أي رصيف يتجه إلى شينجوكو؟", "Quel quai va à Shinjuku ?", "Welches Gleis geht nach Shinjuku?", "¿Qué andén va a Shinjuku?", "去新宿的电车在几号站台？"),
                listOf("Platform 1", "Platform 2", "Platform 3", "Platform 5"), 2,
                rMt("三番線 means platform 3.", "三番線 تعني الرصيف الثالث.", "三番線 = quai 3.", "三番線 = Gleis 3.", "三番線 = andén 3.", "三番線＝三号站台。")
            ),
            ComprehensionQuestion(
                rMt("Where should the traveler buy a ticket?", "من أين يشتري المسافر التذكرة؟", "Où acheter le billet ?", "Wo soll das Ticket gekauft werden?", "¿Dónde se compra el billete?", "在哪里买车票？"),
                listOf("At the blue machine", "Inside the train", "At a café", "At the exit gate"), 0,
                rMt("あそこの青い機械 = that blue machine over there.", "الآلة الزرقاء هناك.", "La machine bleue.", "Der blaue Automat.", "La máquina azul.", "那边的蓝色机器。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n5_003", title = "新しいクラスメート", jlptLevel = JlptLevel.N5,
        difficulty = "Gentle", topic = "Introductions", estimatedMinutes = 2,
        sentences = listOf(
            ReadingSentence("はじめまして。私はカリムです。エジプトから来ました。", "はじめまして。私[わたし]はカリムです。エジプトから来[き]ました。",
                rMt("Nice to meet you. I am Karim. I came from Egypt.", "تشرّفت بمعرفتكم. أنا كريم، جئت من مصر.", "Enchanté. Je suis Karim. Je viens d'Égypte.", "Freut mich. Ich bin Karim aus Ägypten.", "Mucho gusto. Soy Karim, vengo de Egipto.", "初次见面，我是卡里姆，来自埃及。")),
            ReadingSentence("今、東京の大学でコンピューターを勉強しています。", "今[いま]、東京[とうきょう]の大学[だいがく]でコンピューターを勉強[べんきょう]しています。",
                rMt("Right now, I'm studying computers at a university in Tokyo.", "أدرس حالياً علوم الحاسوب في جامعة بطوكيو.", "J'étudie l'informatique à l'université à Tokyo.", "Ich studiere Informatik an einer Uni in Tokio.", "Estudio informática en una universidad de Tokio.", "现在我在东京的大学学习计算机。")),
            ReadingSentence("趣味は写真を撮ることと、日本料理を作ることです。", "趣味[しゅみ]は写真[しゃしん]を撮[と]ることと、日本料理[にほんりょうり]を作[つく]ることです。",
                rMt("My hobbies are taking photos and cooking Japanese food.", "هوايتي التقاط الصور وطهي الطعام الياباني.", "Mes passe-temps sont la photo et la cuisine japonaise.", "Meine Hobbys sind Fotografieren und japanisch Kochen.", "Mis aficiones son fotografiar y cocinar comida japonesa.", "我的爱好是拍照和做日本料理。")),
            ReadingSentence("これからよろしくお願いします。", "これからよろしくお願[ねが]いします。",
                rMt("I look forward to getting along with you from now on.", "أتطلع للتعاون والتعرّف عليكم من الآن فصاعداً.", "Ravi de travailler avec vous.", "Ich freue mich auf die Zusammenarbeit.", "Encantado de conocerlos.", "今后请多多关照。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("大学", "だいがく", "university", "جامعة"),
            ReadingVocabToken("勉強する", "べんきょうする", "to study", "يدرس", linkedVocabId = "v_n5_008"),
            ReadingVocabToken("趣味", "しゅみ", "hobby", "هواية"),
            ReadingVocabToken("写真", "しゃしん", "photo", "صورة"),
            ReadingVocabToken("料理", "りょうり", "cooking / cuisine", "طبخ / طعام")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What is Karim studying in Tokyo?", "ماذا يدرس كريم في طوكيو؟", "Qu'étudie Karim ?", "Was studiert Karim?", "¿Qué estudia Karim?", "卡里姆在东京学什么？"),
                listOf("History", "Medicine", "Computers", "Music"), 2,
                rMt("コンピューターを勉強しています = studying computers.", "يدرس الحاسوب.", "Il étudie l'informatique.", "Er studiert Informatik.", "Estudia informática.", "他在学计算机。")
            ),
            ComprehensionQuestion(
                rMt("Which two hobbies does Karim mention?", "ما الهوايتان اللتان ذكرهما كريم؟", "Quels deux loisirs cite Karim ?", "Welche zwei Hobbys nennt er?", "¿Qué dos aficiones menciona?", "他提到了哪两个爱好？"),
                listOf("Soccer and reading", "Taking photos and cooking Japanese food", "Swimming and gaming", "Drawing and singing"), 1,
                rMt("写真を撮ることと、日本料理を作ること.", "التصوير وطهي الطعام الياباني.", "Photo et cuisine japonaise.", "Fotos und japanisches Kochen.", "Fotografía y cocina japonesa.", "拍照和做日本料理。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n5_004", title = "スーパーで買い物", jlptLevel = JlptLevel.N5,
        difficulty = "Gentle", topic = "Listening · Shopping", estimatedMinutes = 2,
        sentences = listOf(
            ReadingSentence("いらっしゃいませ。袋はいりますか。", "いらっしゃいませ。袋[ふくろ]はいりますか。",
                rMt("Welcome. Do you need a bag?", "أهلاً بك. هل تحتاج إلى كيس؟", "Bienvenue. Avez-vous besoin d'un sac ?", "Willkommen. Brauchen Sie eine Tüte?", "Bienvenido. ¿Necesita bolsa?", "欢迎光临，需要袋子吗？")),
            ReadingSentence("いいえ、大丈夫です。マイバッグを持っています。", "いいえ、大丈夫[だいじょうぶ]です。マイバッグを持[も]っています。",
                rMt("No, I'm fine. I have my own reusable bag.", "لا، شكراً. لدي حقيبتي الخاصة.", "Non merci, j'ai mon propre sac.", "Nein danke, ich habe eine eigene Tasche.", "No gracias, traigo mi bolsa.", "不用了，我自带了购物袋。")),
            ReadingSentence("りんごが三つと牛乳が一つで、全部で八百五十円です。", "りんごが三[みっ]つと牛乳[ぎゅうにゅう]が一[ひと]つで、全部[ぜんぶ]で八百五十円[はっぴゃくごじゅうえん]です。",
                rMt("Three apples and one milk come to 850 yen in total.", "ثلاث تفاحات وعلبة حليب واحدة، المجموع 850 يناً.", "Trois pommes et un lait, cela fait 850 yens.", "Drei Äpfel und eine Milch kosten zusammen 850 Yen.", "Tres manzanas y una leche, son 850 yenes.", "三个苹果和一盒牛奶，一共850日元。")),
            ReadingSentence("カードで払ってもいいですか。 — はい、どうぞ。", "カードで払[はら]ってもいいですか。 — はい、どうぞ。",
                rMt("May I pay by card? — Yes, go ahead.", "هل يمكنني الدفع بالبطاقة؟ — نعم، تفضل.", "Puis-je payer par carte ? — Oui, allez-y.", "Darf ich mit Karte zahlen? — Ja, bitte.", "¿Puedo pagar con tarjeta? — Sí, adelante.", "可以刷卡吗？——可以，请。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("袋", "ふくろ", "bag", "كيس"),
            ReadingVocabToken("牛乳", "ぎゅうにゅう", "milk", "حليب"),
            ReadingVocabToken("全部で", "ぜんぶで", "in total", "في المجموع"),
            ReadingVocabToken("払う", "はらう", "to pay", "يدفع")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How much is the total bill?", "كم يبلغ إجمالي الفاتورة؟", "Quel est le montant total ?", "Wie hoch ist der Gesamtbetrag?", "¿Cuánto es el total?", "一共多少钱？"),
                listOf("580 yen", "750 yen", "850 yen", "950 yen"), 2,
                rMt("八百五十円 = 850 yen.", "八百五十円 تعني 850 يناً.", "850 yens.", "850 Yen.", "850 yenes.", "八百五十円＝850日元。")
            ),
            ComprehensionQuestion(
                rMt("Why did the customer decline the bag?", "لماذا رفض الزبون الكيس؟", "Pourquoi le client refuse-t-il le sac ?", "Warum lehnt der Kunde die Tüte ab?", "¿Por qué rechaza la bolsa?", "顾客为什么不要袋子？"),
                listOf("They bought nothing", "They brought their own bag", "It was too expensive", "They were in a hurry"), 1,
                rMt("マイバッグを持っています = has their own reusable bag.", "لدي حقيبتي الخاصة.", "Il a son propre sac.", "Hat eigene Tasche.", "Lleva su propia bolsa.", "自带了环保购物袋。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n5_005", title = "週末の予定", jlptLevel = JlptLevel.N5,
        difficulty = "Gentle", topic = "Daily Life · Message", estimatedMinutes = 2,
        sentences = listOf(
            ReadingSentence("土曜日、一緒に映画を見に行きませんか。", "土曜日[どようび]、一緒[いっしょ]に映画[えいが]を見[み]に行[い]きませんか。",
                rMt("Would you like to go see a movie together on Saturday?", "هل ترغب أن نذهب لمشاهدة فيلم معاً يوم السبت؟", "Veux-tu aller voir un film ensemble samedi ?", "Wollen wir am Samstag zusammen ins Kino gehen?", "¿Vamos juntos al cine el sábado?", "周六要不要一起去看电影？")),
            ReadingSentence("ごめんなさい、土曜日は少し忙しいです。", "ごめんなさい、土曜日[どようび]は少[すこ]し忙[いそが]しいです。",
                rMt("Sorry, I'm a little busy on Saturday.", "آسف، يوم السبت سأكون مشغولاً قليلاً.", "Désolé, je suis un peu occupé samedi.", "Tut mir leid, Samstag bin ich beschäftigt.", "Perdón, estoy ocupado el sábado.", "不好意思，我周六有点忙。")),
            ReadingSentence("でも、日曜日の午後なら暇ですよ。", "でも、日曜日[にちようび]の午後[ごご]なら暇[ひま]ですよ。",
                rMt("But if it's Sunday afternoon, I'm free!", "لكن بعد ظهر الأحد سأكون متفرغاً!", "Mais dimanche après-midi je suis libre !", "Aber Sonntagnachmittag habe ich Zeit!", "Pero el domingo por la tarde estoy libre.", "不过周日下午我有空哦。")),
            ReadingSentence("いいですね！二時に駅の前で会いましょう。", "いいですね！二時[にじ]に駅[えき]の前[まえ]で会[あ]いましょう。",
                rMt("Sounds great! Let's meet in front of the station at 2 o'clock.", "رائع! فلنلتقِ أمام المحطة الساعة الثانية.", "Super ! Rendez-vous devant la gare à 14h.", "Super! Treffen wir uns um 14 Uhr vor dem Bahnhof.", "¡Genial! Quedamos a las 2 frente a la estación.", "太好了！两点在车站前见吧。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("一緒", "いっしょ", "together", "معاً"),
            ReadingVocabToken("映画", "えいが", "movie", "فيلم"),
            ReadingVocabToken("忙しい", "いそがしい", "busy", "مشغول"),
            ReadingVocabToken("暇", "ひま", "free (not busy)", "متفرّغ"),
            ReadingVocabToken("会う", "あう", "to meet", "يلتقي")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("When did they agree to meet?", "متى اتفقا على اللقاء؟", "Quand ont-ils rendez-vous ?", "Wann treffen sie sich?", "¿Cuándo quedan?", "他们约定什么时候见面？"),
                listOf("Saturday at 2 PM", "Sunday at 2 PM", "Sunday morning", "Friday evening"), 1,
                rMt("日曜日の午後、二時に = Sunday afternoon at 2 o'clock.", "بعد ظهر الأحد الساعة الثانية.", "Dimanche à 14h.", "Sonntag 14 Uhr.", "Domingo a las 2.", "周日下午两点。")
            ),
            ComprehensionQuestion(
                rMt("Where will they meet?", "أين سيلتقيان؟", "Où se retrouvent-ils ?", "Wo treffen sie sich?", "¿Dónde se encuentran?", "他们在哪里见面？"),
                listOf("Inside the cinema", "In front of the station", "At a restaurant", "At home"), 1,
                rMt("駅の前で = in front of the station.", "أمام المحطة.", "Devant la gare.", "Vor dem Bahnhof.", "Frente a la estación.", "在车站前面。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n5_006", title = "郵便局で", jlptLevel = JlptLevel.N5,
        difficulty = "Gentle", topic = "Daily Life", estimatedMinutes = 2,
        sentences = listOf(
            ReadingSentence("今日、郵便局へ手紙を出しに行きました。", "今日[きょう]、郵便局[ゆうびんきょく]へ手紙[てがみ]を出[だ]しに行[い]きました。",
                rMt("Today I went to the post office to send a letter.", "اليوم ذهبت إلى مكتب البريد لإرسال رسالة.", "Aujourd'hui je suis allé à la poste envoyer une lettre.", "Heute ging ich zur Post, um einen Brief zu schicken.", "Hoy fui a correos a enviar una carta.", "今天我去邮局寄了一封信。")),
            ReadingSentence("窓口で切手を五枚買いました。", "窓口[まどぐち]で切手[きって]を五枚[ごまい]買[か]いました。",
                rMt("I bought five stamps at the counter.", "اشتريت خمسة طوابع من الشباك.", "J'ai acheté cinq timbres au guichet.", "Am Schalter kaufte ich fünf Briefmarken.", "Compré cinco sellos en la ventanilla.", "我在窗口买了五张邮票。")),
            ReadingSentence("この荷物は船便なら安いですが、一か月ぐらいかかります。", "この荷物[にもつ]は船便[ふなびん]なら安[やす]いですが、一[いっ]か月[げつ]ぐらいかかります。",
                rMt("This parcel is cheap by surface mail, though it takes about a month.", "هذا الطرد رخيص بالبريد البحري لكنه يستغرق قرابة شهر.", "Ce colis est moins cher par bateau mais met environ un mois.", "Per Schiff ist das Paket günstig, dauert aber etwa einen Monat.", "Este paquete es barato por barco, pero tarda un mes.", "这个包裹走海运很便宜，但大约需要一个月。")),
            ReadingSentence("急ぎなので、航空便で送ることにしました。", "急[いそ]ぎなので、航空便[こうくうびん]で送[おく]ることにしました。",
                rMt("Since it is urgent, I decided to send it by airmail.", "لأنه عاجل، قررت إرساله بالبريد الجوي.", "Comme c'est urgent, j'ai choisi l'envoi par avion.", "Da es eilt, schicke ich es per Luftpost.", "Como es urgente, decidí enviarlo por correo aéreo.", "因为比较急，我决定走航空邮件。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("郵便局", "ゆうびんきょく", "post office", "مكتب بريد"),
            ReadingVocabToken("手紙", "てがみ", "letter", "رسالة"),
            ReadingVocabToken("切手", "きって", "stamp", "طابع بريدي"),
            ReadingVocabToken("荷物", "にもつ", "parcel / luggage", "طرد / أمتعة")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How many stamps did the speaker buy?", "كم طابعاً اشترى المتحدث؟", "Combien de timbres a-t-il achetés ?", "Wie viele Marken kaufte er?", "¿Cuántos sellos compró?", "说话人买了几张邮票？"),
                listOf("Three", "Five", "Eight", "Ten"), 1,
                rMt("五枚 = five flat items/stamps.", "五枚 تعني خمس قطع مسطحة (طوابع).", "五枚 = cinq timbres.", "五枚 = fünf Marken.", "五枚 = cinco sellos.", "五枚＝五张。")
            ),
            ComprehensionQuestion(
                rMt("Why did they choose airmail?", "لماذا اختار البريد الجوي؟", "Pourquoi a-t-il choisi l'avion ?", "Warum wählte er Luftpost?", "¿Por qué eligió correo aéreo?", "为什么选择航空邮件？"),
                listOf("Because it is urgent", "Because it is cheaper", "Because it is heavier", "Because surface mail was closed"), 0,
                rMt("急ぎなので = because it is urgent.", "急ぎなので = لأنه عاجل.", "急ぎなので = car c'est urgent.", "Weil es eilt.", "Porque es urgente.", "急ぎなので＝因为很着急。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n5_007", title = "図書館のカード", jlptLevel = JlptLevel.N5,
        difficulty = "Gentle", topic = "Study", estimatedMinutes = 2,
        sentences = listOf(
            ReadingSentence("駅の横に新しい図書館ができました。", "駅[えき]の横[よこ]に新[あたら]しい図書館[としょかん]ができました。",
                rMt("A new library opened next to the station.", "افتُتحت مكتبة جديدة بجانب المحطة.", "Une nouvelle bibliothèque a ouvert à côté de la gare.", "Neben dem Bahnhof hat eine neue Bibliothek eröffnet.", "Abrieron una nueva biblioteca junto a la estación.", "车站旁边新开了一家图书馆。")),
            ReadingSentence("私は今日、初めて本を借りるカードを作りました。", "私[わたし]は今日[きょう]、初[はじ]めて本[ほん]を借[か]りるカードを作[つく]りました。",
                rMt("Today I made a library card for the first time.", "اليوم أصدرت بطاقة استعارة الكتب لأول مرة.", "Aujourd'hui j'ai fait ma première carte de bibliothèque.", "Heute habe ich erstmals einen Bibliotheksausweis gemacht.", "Hoy hice mi primer carné de biblioteca.", "今天我第一次办了借书卡。")),
            ReadingSentence("一人五冊まで、二週間借りることができます。", "一人[ひとり]五冊[ごさつ]まで、二週間[にしゅうかん]借[か]りることができます。",
                rMt("Each person can borrow up to five books for two weeks.", "يمكن لكل شخص استعارة ما يصل إلى خمسة كتب لمدة أسبوعين.", "On peut emprunter jusqu'à cinq livres pendant deux semaines.", "Pro Person bis zu fünf Bücher für zwei Wochen.", "Se pueden sacar hasta cinco libros por dos semanas.", "每人最多可以借五本书，借期两周。")),
            ReadingSentence("日本語のやさしい小説を二冊借りました。", "日本語[にほんご]のやさしい小説[しょうせつ]を二冊[にさつ]借[か]りました。",
                rMt("I borrowed two easy Japanese novels.", "استعرت روايتين سهلتين باليابانية.", "J'ai emprunté deux romans japonais faciles.", "Ich habe zwei leichte japanische Romane ausgeliehen.", "Saqué dos novelas fáciles en japonés.", "我借了两本简单的日语小说。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("図書館", "としょかん", "library", "مكتبة عامة"),
            ReadingVocabToken("借りる", "かりる", "to borrow", "يستعير"),
            ReadingVocabToken("小説", "しょうせつ", "novel", "رواية")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How long can you keep borrowed books?", "ما مدة الاستعارة المسموحة؟", "Combien de temps peut-on garder les livres ?", "Wie lange darf man Bücher behalten?", "¿Cuánto tiempo se pueden guardar?", "书可以借多久？"),
                listOf("One week", "Two weeks", "One month", "Three days"), 1,
                rMt("二週間 = two weeks.", "二週間 تعني أسبوعين.", "二週間 = deux semaines.", "二週間 = zwei Wochen.", "二週間 = dos semanas.", "二週間＝两周。")
            ),
            ComprehensionQuestion(
                rMt("How many novels did the speaker borrow today?", "كم رواية استعار المتحدث اليوم؟", "Combien de romans a-t-il empruntés ?", "Wie viele Romane lieh er aus?", "¿Cuántas novelas sacó hoy?", "说话人今天借了几本小说？"),
                listOf("One", "Two", "Five", "None"), 1,
                rMt("二冊借りました = borrowed two books.", "二冊 تعني كتابين.", "二冊 = deux livres.", "二冊 = zwei Bücher.", "二冊 = dos libros.", "二冊＝两本。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n5_008", title = "家族の写真", jlptLevel = JlptLevel.N5,
        difficulty = "Gentle", topic = "Family", estimatedMinutes = 2,
        sentences = listOf(
            ReadingSentence("これは去年撮った家族の写真です。", "これは去年[きょねん]撮[と]った家族[かぞく]の写真[しゃしん]です。",
                rMt("This is a family photo taken last year.", "هذه صورة عائلية التُقطت العام الماضي.", "Voici une photo de famille prise l'an dernier.", "Das ist ein Familienfoto vom letzten Jahr.", "Esta es una foto familiar del año pasado.", "这是去年拍的全家福。")),
            ReadingSentence("父は病院で働いていますが、母は料理教室の先生です。", "父[ちち]は病院[びょういん]で働[はたら]いていますが、母[はは]は料理教室[りょうりきょうしつ]の先生[せんせい]です。",
                rMt("My father works at a hospital, and my mother is a cooking class teacher.", "أبي يعمل في مستشفى وأمي معلمة طبخ.", "Mon père travaille à l'hôpital et ma mère enseigne la cuisine.", "Mein Vater arbeitet im Krankenhaus, meine Mutter unterrichtet Kochen.", "Mi padre trabaja en un hospital y mi madre enseña cocina.", "父亲在医院工作，母亲是料理教室的老师。")),
            ReadingSentence("兄は大学生で、今東京に住んでいます。", "兄[あに]は大学生[だいがくせい]で、今[いま]東京[とうきょう]に住[す]んでいます。",
                rMt("My older brother is a university student and lives in Tokyo now.", "أخي الأكبر طالب جامعي ويعيش الآن في طوكيو.", "Mon grand frère est étudiant et vit à Tokyo.", "Mein älterer Bruder studiert und wohnt in Tokio.", "Mi hermano mayor es universitario y vive en Tokio.", "哥哥是大学生，现在住在东京。")),
            ReadingSentence("お正月にみんなが集まるのをとても楽しみにしています。", "お正月[しょうがつ]にみんなが集[あつ]まるのをとても楽[たの]しみにしています。",
                rMt("I am really looking forward to everyone gathering at New Year's.", "أتطلع بشوق إلى اجتماع الجميع في رأس السنة.", "J'ai hâte que tout le monde se réunisse au Nouvel An.", "Ich freue mich sehr auf das Treffen an Neujahr.", "Tengo muchas ganas de reunirnos en Año Nuevo.", "我非常期待新年大家团聚。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("家族", "かぞく", "family", "عائلة"),
            ReadingVocabToken("病院", "びょういん", "hospital", "مستشفى"),
            ReadingVocabToken("集まる", "あつまる", "to gather", "يجتمع")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What is the mother's job?", "ما عمل الأم؟", "Quel est le métier de la mère ?", "Was arbeitet die Mutter?", "¿A qué se dedica la madre?", "母亲的工作是什么？"),
                listOf("Doctor", "Cooking class teacher", "University professor", "Chef at a hotel"), 1,
                rMt("料理教室の先生 = cooking class teacher.", "معلمة في صف لتعليم الطبخ.", "Professeure de cuisine.", "Kochlehrerin.", "Profesora de cocina.", "料理教室の先生＝烹饪课老师。")
            ),
            ComprehensionQuestion(
                rMt("When will the whole family gather together?", "متى ستجتمع العائلة كلها؟", "Quand la famille va-t-elle se réunir ?", "Wann trifft sich die ganze Familie?", "¿Cuándo se reunirá la familia?", "全家什么时候团聚？"),
                listOf("In summer", "Next weekend", "At New Year's", "Last year"), 2,
                rMt("お正月にみんなが集まる = gather at New Year's.", "في رأس السنة اليابانية.", "Au Nouvel An.", "An Neujahr.", "En Año Nuevo.", "お正月に＝在新年时。")
            )
        )
    )
)
