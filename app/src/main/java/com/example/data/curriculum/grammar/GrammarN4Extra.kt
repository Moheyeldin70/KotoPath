package com.example.data.curriculum.grammar

import com.example.domain.GrammarLesson
import com.example.domain.JlptLevel

/**
 * 28 additional core JLPT N4 grammar lessons (g_n4_038..g_n4_065).
 * Combined with GrammarN4 (37 lessons), brings N4 grammar coverage to 65 unique lessons
 * — matching N5's 65-lesson depth — with zero overlap with N5 or N3.
 */
object GrammarN4Extra {
    val lessons: List<GrammarLesson> = listOf(
        lesson(
            id = "g_n4_038", orderIndex = 38, level = JlptLevel.N4,
            name = "〜つもりだ (Intention / Plan)", structure = "Verb-dict / Verb-ない + つもりだ・つもりです",
            formation = "Plain dictionary form (affirmative) or ない-form (negative) + つもりだ",
            topic = "Plans & Intentions",
            meaning = mt("intend to; plan to", "أنوي أن؛ أخطط لـ", "avoir l'intention de", "vorhaben", "tener la intención de", "打算；计划"),
            explanation = mt(
                "Expresses a speaker's personal intention or firm plan. Use Verb-ない + つもりだ to say 'I plan not to do', or Verb-dict + つもりはない to emphasize having no intention at all.",
                "تعبّر عن نية المتكلم أو خطته الشخصية. نستخدم صيغة ない مع つもりだ للقول «أنوي ألا أفعل».",
                "Exprime l'intention personnelle du locuteur.",
                "Drückt eine persönliche Absicht oder einen Plan aus.",
                "Expresa la intención o plan personal del hablante.",
                "表达说话人个人的打算或计划。"
            ),
            politeForm = "来年日本へ行くつもりです。", casualForm = "来年日本へ行くつもりだ。",
            positiveForm = "V-る + つもりです", negativeForm = "V-ない + つもりです / つもりはありません",
            conjugations = listOf(
                conj("Affirmative", "買うつもりです", "買うつもりだ"),
                conj("Negative", "買わないつもりです", "買うつもりはない")
            ),
            examples = listOf(
                ex("夏休みに北海道へ行くつもりです。", "夏休[なつやす]みに北海道[ほっかいどう]へ行[い]くつもりです。",
                    mt("I plan to go to Hokkaido during summer vacation.", "أخطط للذهاب إلى هوكايدو في عطلة الصيف.", "Je compte aller à Hokkaido cet été.", "Ich plane im Sommer nach Hokkaido zu fahren.", "Planeo ir a Hokkaido en vacaciones de verano.", "我打算暑假去北海道。"),
                    "Natsuyasumi ni Hokkaidō e iku tsumori desu."),
                ex("今日はもうお酒を飲まないつもりです。", "今日[きょう]はもうお酒[さけ]を飲[の]まないつもりです。",
                    mt("I intend not to drink any more alcohol today.", "أنوي ألا أشرب الكحول بعد الآن اليوم.", "J'ai l'intention de ne plus boire aujourd'hui.", "Ich habe vor, heute keinen Alkohol mehr zu trinken.", "Pienso no beber más alcohol hoy.", "我打算今天不再喝酒了。"))
            ),
            usageSituations = mt("Talking about travel plans, study goals, and personal resolutions.", "الحديث عن خطط السفر وأهداف الدراسة والقرارات الشخصية.", "Projets personnels et objectifs.", "Reisepläne und Vorsätze.", "Planes personales y metas.", "谈论旅行计划、学习目标和个人打算。"),
            commonMistakes = "Avoid using つもりだ for a superior's plans directly; use 予定です or ask with つもりですか politely only with equals.",
            exceptions = "Can also be used with past tense 〜つもりだった ('I had intended to, but...').",
            similarPatterns = listOf("〜予定だ", "〜ようと思う"),
            detailedComparison = "つもりだ focuses on personal willpower, while 予定だ states an arranged schedule.",
            memoryTip = "TSU-MO-RI = This Is My Objective / Resolution Inside.",
            exercise = exercise("「テストがあるので、今日は早く（＿＿＿）つもりです。」",
                listOf("寝る", "寝て", "寝た", "寝ます"), 0,
                mt("Use plain dictionary form before つもりです.", "نستخدم صيغة القاموس البسيطة قبل つもりです.", "Forme du dictionnaire devant つもり.", "Wörterbuchform vor つもり.", "Forma diccionario antes de つもり.", "つもり前接动词辞书形。")),
            prerequisites = listOf("g_n4_011", "g_n5_014"),
            relatedIds = listOf("g_n4_039", "g_n4_020")
        ),
        lesson(
            id = "g_n4_039", orderIndex = 39, level = JlptLevel.N4,
            name = "〜予定だ (Schedule / Expected Plan)", structure = "Verb-dict / Noun の + 予定だ・予定です",
            formation = "V-る + 予定 / N + の予定",
            topic = "Plans & Intentions",
            meaning = mt("scheduled to; planned to; expected to", "من المقرر أن؛ مجدوَل لـ", "prévu de", "geplant; vorgesehen", "programado para", "预定；计划于"),
            explanation = mt(
                "Describes an objective schedule, event, or arrangement decided by a group, company, or fixed itinerary.",
                "تصف جدولاً زمنياً أو موعداً موضوعياً قررته شركة أو مجموعة أو خطة سفر رسمية.",
                "Décrit un horaire officiel ou un programme fixé.",
                "Beschreibt einen festen Termin oder Zeitplan.",
                "Describe un horario oficial o plan acordado.",
                "用于表示客观安排好的日程、活动或预期计划。"
            ),
            politeForm = "会議は三時に終わる予定です。", casualForm = "会議は三時に終わる予定だ。",
            positiveForm = "V-る / Nの + 予定です", negativeForm = "〜予定はありません",
            conjugations = listOf(
                conj("Verb", "出発する予定です", "来る予定だ"),
                conj("Noun", "旅行の予定です", "会議の予定はない")
            ),
            examples = listOf(
                ex("飛行機は午後四時に到着する予定です。", "飛行機[ひこうき]は午後四時[ごごよじ]に到着[とうちゃく]する予定[よてい]です。",
                    mt("The plane is scheduled to arrive at 4 p.m.", "من المقرر أن تصل الطائرة الرابعة مساءً.", "L'avion doit arriver à 16h.", "Das Flugzeug landet planmäßig um 16 Uhr.", "El avión llega a las 4 p.m. según lo previsto.", "飞机预定下午四点到达。"),
                    "Hikōki wa gogo yoji ni tōchaku suru yotei desu."),
                ex("今週の土曜日はアルバイトの予定があります。", "今週[こんしゅう]の土曜日[どようび]はアルバイトの予定[よてい]があります。",
                    mt("I have a part-time work shift scheduled this Saturday.", "لدي موعد عمل جزئي يوم السبت.", "J'ai un travail prévu ce samedi.", "Am Samstag habe ich einen Nebenjob eingeplant.", "Tengo turno de trabajo este sábado.", "这周六我有打工的安排。"),
                    "Konshū no doyōbi wa arubaito no yotei ga arimasu.")
            ),
            usageSituations = mt("Flight times, meetings, calendars, and business schedules.", "مواعيد الرحلات والاجتماعات والتقويم والعمل.", "Horaires, réunions et calendriers.", "Termine und Fahrpläne.", "Horarios, reuniones y agendas.", "航班、会议、日历和商务日程。"),
            commonMistakes = "Forgetting の between a noun and 予定 (*会議予定です -> 会議の予定です).",
            exceptions = "No exception — 予定 is simply a noun taking だ/です or がある.",
            similarPatterns = listOf("〜つもりだ", "〜ことにする"),
            detailedComparison = "つもりだ = subjective intention; 予定だ = objective schedule/calendar fact.",
            memoryTip = "予 (beforehand) + 定 (fixed) = fixed beforehand on the calendar.",
            exercise = exercise("「新しい店（＿＿＿）来月オープンの予定です。」",
                listOf("は", "を", "に", "で"), 0,
                mt("は marks the topic (the new shop) before 来月オープンの予定です.", "は تحدد موضوع الجملة قبل 予定です.", "は marque le thème.", "は markiert das Thema.", "は marca el tema.", "は提示主题。")),
            prerequisites = listOf("g_n4_038"),
            relatedIds = listOf("g_n4_020", "g_n4_040")
        ),
        lesson(
            id = "g_n4_040", orderIndex = 40, level = JlptLevel.N4,
            name = "〜ところだ (About To / In Progress / Just Did)", structure = "V-る / V-ている / V-た + ところだ",
            formation = "Dictionary = about to; て-いる = right in the middle of; た-form = just finished",
            topic = "Aspect & Timing",
            meaning = mt("about to; in the middle of; just finished doing", "على وشك؛ في منتصف؛ فرغ للتو من", "sur le point de / en train de / venir de", "gerade dabei / im Begriff / gerade erst", "a punto de / en medio de / acabar de", "正要；正在；刚刚"),
            explanation = mt(
                "Pinpoints the exact moment relative to an action. The verb tense completely changes the meaning: 食べるところ (about to eat), 食べているところ (currently eating), 食べたところ (just finished eating).",
                "تحدد اللحظة الدقيقة للفعل: صيغة القاموس تعني على وشك، وている تعني في منتصف الفعل، وた تعني انتهى للتو.",
                "Situe précisément le moment par rapport à l'action.",
                "Bestimmt den genauen Zeitpunkt einer Handlung.",
                "Indica el momento exacto respecto a una acción.",
                "精准定位动作发生的时间点：辞书形正要、ている正在、た形刚刚。"
            ),
            politeForm = "今、家を出るところです。", casualForm = "今、家を出るところだ。",
            positiveForm = "V-る / V-ている / V-た + ところです", negativeForm = "Not typically used negatively",
            conjugations = listOf(
                conj("About to", "これから出るところです", "これから出るところだ"),
                conj("In progress", "今作っているところです", "今作っているところだ"),
                conj("Just did", "さっき終わったところです", "さっき終わったところだ")
            ),
            examples = listOf(
                ex("すみません、今お風呂から出たところです。", "すみません、今[いま]お風呂[ふろ]から出[で]たところです。",
                    mt("Sorry, I just stepped out of the bath.", "عفواً، خرجت للتو من الحمّام.", "Désolé, je viens de sortir du bain.", "Entschuldigung, ich bin gerade aus dem Bad gekommen.", "Perdón, acabo de salir del baño.", "抱歉，我刚洗完澡出来。"),
                    "Sumimasen, ima ofuro kara deta tokoro desu."),
                ex("ちょうどこれから昼ご飯を食べるところです。", "ちょうどこれから昼[ひる]ご飯[はん]を食[た]べるところです。",
                    mt("I'm actually just about to eat lunch.", "أنا بالضبط على وشك تناول الغداء.", "Je suis justement sur le point de déjeuner.", "Ich will gerade zu Mittag essen.", "Estoy justo a punto de almorzar.", "我正好正要吃午饭。"),
                    "Chōdo kore kara hirugohan o taberu tokoro desu.")
            ),
            usageSituations = mt("Answering phone calls, giving real-time status updates, timing coordination.", "الرد على الهاتف وتوضيح ما تفعله في هذه اللحظة.", "Mises à jour en direct et appels.", "Statusmeldungen am Telefon.", "Actualizaciones en tiempo real.", "接电话或实时说明自己正在进行的动作。"),
            commonMistakes = "Don't confuse V-たところだ (objectively seconds/minutes ago) with V-たばかり (subjectively feels recent, even months ago).",
            exceptions = "Paired with これから (about to), 今/ちょうど (right now), or さっき/たった今 (just a moment ago).",
            similarPatterns = listOf("〜たばかり", "〜ている"),
            detailedComparison = "V-たところだ is strictly objective and immediate; V-たばかり reflects the speaker's subjective feeling of recency.",
            memoryTip = "ところ = exact 'spot' on the timeline!",
            exercise = exercise("「もう宿題をしましたか。」「ちょうど今、終わった（＿＿＿）です。」",
                listOf("ところ", "つもり", "予定", "はず"), 0,
                mt("終わったところです means 'I just finished right now.'", "終わったところです تعني انتهيت للتو الآن.", "終わったところ = je viens de finir.", "終わったところ = gerade eben fertig.", "終わったところ = acabo de terminar.", "終わったところ＝刚刚完成。")),
            prerequisites = listOf("g_n5_016", "g_n5_017"),
            relatedIds = listOf("g_n4_041", "g_n4_047")
        ),
        lesson(
            id = "g_n4_041", orderIndex = 41, level = JlptLevel.N4,
            name = "〜たばかり (Just Did — Subjective)", structure = "Verb-た + ばかりだ・ばかりです",
            formation = "Plain past た-form + ばかり (can modify nouns with の: 買ったばかりの本)",
            topic = "Aspect & Timing",
            meaning = mt("just did (feels very recent to speaker)", "فعلت للتو (شعور ذاتي بالقرب الزمني)", "venir tout juste de", "gerade erst getan", "acabar de hacer (subjetivo)", "刚刚（主观感觉时间不久）"),
            explanation = mt(
                "Used when the speaker feels an action happened very recently — whether it was five minutes ago, last week, or three months ago (e.g., moving to Japan).",
                "تُستخدم عندما يشعر المتكلم أن الحدث وقع قبل وقت قصير نسبياً، حتى لو مرّ أسبوع أو شهر.",
                "Indique qu'une action semble toute récente au locuteur.",
                "Drückt aus, dass etwas subjektiv gerade erst geschah.",
                "Expresa que algo se siente muy reciente para el hablante.",
                "表达说话人主观觉得动作发生没多久，可以是几分钟前也可以是几个月前。"
            ),
            politeForm = "日本に来たばかりです。", casualForm = "日本に来たばかりだ。",
            positiveForm = "V-たばかりです", negativeForm = "V-たばかりではありません",
            conjugations = listOf(
                conj("Predicate", "買ったばかりです", "買ったばかりだ"),
                conj("Noun modifier", "買ったばかりの靴", "始めたばかりの仕事")
            ),
            examples = listOf(
                ex("先週、新しいスマートフォンを買ったばかりです。", "先週[せんしゅう]、新[あたら]しいスマートフォンを買[か]ったばかりです。",
                    mt("I just bought a new smartphone last week.", "اشتريت للتو هاتفاً ذكياً جديداً الأسبوع الماضي.", "Je viens d'acheter un téléphone la semaine dernière.", "Ich habe erst letzte Woche ein Handy gekauft.", "Apenas compré un móvil nuevo la semana pasada.", "我上周才刚买了一部新智能手机。"),
                    "Senshū, atarashii sumātofon o katta bakari desu."),
                ex("日本語を始めたばかりなので、まだ難しいです。", "日本語[にほんご]を始[はじ]めたばかりなので、まだ難[むずか]しいです。",
                    mt("Since I just started Japanese, it's still difficult.", "بما أنني بدأت دراسة اليابانية للتو، ما زالت صعبة.", "Comme je viens de débuter, c'est encore dur.", "Da ich erst begonnen habe, ist es noch schwer.", "Como recién empiezo, aún es difícil.", "因为刚开始学日语，所以还觉得很难。"),
                    "Nihongo o hajimeta bakari nanode, mada muzukashii desu.")
            ),
            usageSituations = mt("Explaining why something is still new, why you are full, or why you are inexperienced.", "شرح سبب كون شيء جديداً أو سبب قلة الخبرة.", "Expliquer la nouveauté d'une situation.", "Erklären, dass etwas noch frisch ist.", "Explicar que algo es reciente.", "说明刚入门、刚买不久或刚吃完等主观感受。"),
            commonMistakes = "Remember ばかりの + Noun (not ばかりな + Noun!).",
            exceptions = "In casual speech, often contracted to 〜たばっか / 〜たばっかり.",
            similarPatterns = listOf("〜ところだ"),
            detailedComparison = "You can say 先月来たばかりだ (subjective), whereas *先月来たところだ is unnatural.",
            memoryTip = "ばかり = subjective 'barely' any time has passed!",
            exercise = exercise("「この靴は昨日（＿＿＿）ばかりなので、まだきれいです。」",
                listOf("買った", "買う", "買って", "買い"), 0,
                mt("Always use past た-form before ばかり for 'just did'.", "نستخدم صيغة الماضي た قبل ばかり دائماً.", "Forme た avant ばかり.", "た-Form vor ばかり.", "Forma た antes de ばかり.", "ばかり前用过去た形。")),
            prerequisites = listOf("g_n4_040", "g_n5_016"),
            relatedIds = listOf("g_n4_040", "g_n4_057")
        ),
        lesson(
            id = "g_n4_042", orderIndex = 42, level = JlptLevel.N4,
            name = "〜ていただけませんか / 〜てもらえませんか (Polite Requests)", structure = "Verb-て + いただけませんか / もらえませんか",
            formation = "V-て + いただけませんか (very polite) / V-て + もらえませんか (polite) / V-て + くれませんか (friendly-polite)",
            topic = "Polite Requests",
            meaning = mt("could you please do ~ for me?", "هل يمكنك من فضلك أن تفعل ~؟", "pourriez-vous s'il vous plaît... ?", "könnten Sie bitte...?", "¿podría por favor...?", "请问您能帮我……吗？"),
            explanation = mt(
                "Softer and more respectful ways to ask favors than 〜てください. Using negative potential questions gives the listener room to say no gracefully.",
                "صيغ ألطف وأكثر احتراماً لطلب المساعدة مقارنة بـ 〜てください لأنها تستخدم السؤال المنفي لإعطاء المخاطب حرية الرفض بلباقة.",
                "Façons très polies de demander un service.",
                "Höflichere Formen, um einen Gefallen zu bitten.",
                "Formas muy corteses de pedir un favor.",
                "比〜てください更委婉礼貌的请求表达，用否定疑问给予对方余地。"
            ),
            politeForm = "もう一度説明していただけませんか。", casualForm = "もう一回説明してくれない？",
            positiveForm = "V-て + いただけますか", negativeForm = "V-て + いただけませんか (softer)",
            conjugations = listOf(
                conj("Very polite (teacher/stranger)", "見ていただけませんか", "見ていただけますか"),
                conj("Standard polite (colleague)", "手伝ってもらえませんか", "手伝ってくれませんか")
            ),
            examples = listOf(
                ex("すみませんが、この漢字の読み方を教えていただけませんか。", "すみませんが、この漢字[かんじ]の読[よ]み方[かた]を教[おし]えていただけませんか。",
                    mt("Excuse me, could you please tell me how to read this kanji?", "عفواً، هل تتكرم بإخباري كيف يُقرأ هذا الكانجي؟", "Pourriez-vous me lire ce kanji svp ?", "Könnten Sie mir die Lesung dieses Kanji nennen?", "¿Podría decirme cómo se lee este kanji?", "不好意思，请问能告诉我这个汉字怎么读吗？"),
                    "Sumimasen ga, kono kanji no yomikata o oshiete itadakemasen ka."),
                ex("写真を一枚撮ってもらえませんか。", "写真[しゃしん]を一枚[いちまい]撮[と]ってもらえませんか。",
                    mt("Could you take a photo for me?", "هل يمكنك التقاط صورة لي؟", "Pourriez-vous prendre une photo ?", "Könnten Sie ein Foto machen?", "¿Me saca una foto?", "能帮我拍张照片吗？"),
                    "Shashin o ichimai totte moraemasen ka.")
            ),
            usageSituations = mt("Asking strangers for help, emailing teachers/bosses, customer requests.", "طلب المساعدة من الغرباء أو مراسلة الأساتذة والمديرين.", "Demandes polies aux inconnus et supérieurs.", "Höfliche Bitten im Alltag und Beruf.", "Peticiones educadas.", "向陌生人求助、给老师或上司发邮件。"),
            commonMistakes = "Don't use 〜ていただけませんか for your own actions — only for favors you ask the listener to do.",
            exceptions = "Even softer with でしょうか: 〜ていただけないでしょうか.",
            similarPatterns = listOf("〜てください", "〜てあげる・〜てくれる・〜てもらう"),
            detailedComparison = "Politeness ladder: 〜てくれない？ < 〜てくれませんか < 〜てもらえませんか < 〜ていただけませんか.",
            memoryTip = "いただける is the humble potential of もらう — double the politeness!",
            exercise = exercise("「先生、作文をチェックして（＿＿＿）ませんか。」",
                listOf("いただけ", "あげ", "ください", "くれ"), 0,
                mt("Use いただけませんか when politely asking a teacher.", "نستخدم いただけませんか عند الطلب المهذب من الأستاذ.", "いただけませんか pour un professeur.", "いただけませんか gegenüber Lehrern.", "いただけませんか para un profesor.", "对老师礼貌请求用いただけませんか。")),
            prerequisites = listOf("g_n4_023", "g_n4_009"),
            relatedIds = listOf("g_n4_059", "g_n4_054")
        ),
        lesson(
            id = "g_n4_043", orderIndex = 43, level = JlptLevel.N4,
            name = "〜がる / 〜たがる (Showing Feelings — 3rd Person)", structure = "い-Adj stem / な-Adj / V-たい stem + がる",
            formation = "Drop い / add がる (e.g., 寒い→寒がる, 欲しい→欲しがる, 行きたい→行きたがる)",
            topic = "Emotions & States",
            meaning = mt("to show signs of feeling ~; to seem to want ~", "يُظهر شعوراً بـ؛ يبدو أنه يريد", "montrer des signes de / avoir envie de", "Anzeichen zeigen / wollen (3. Person)", "mostrar ganas de / parecer sentir", "表现出……的样子；想要……（第三人称）"),
            explanation = mt(
                "In Japanese, you usually cannot state a third person's internal feelings directly as fact (*彼は悲しい). Attach がる (often がっている) to describe visible signs of emotion or desire.",
                "في اليابانية لا نعبّر مباشرة عن مشاعر الغائب كحقيقة مطلقة؛ نضيف がる لوصف ما يظهر عليه من مشاعر أو رغبة.",
                "Permet de décrire les sentiments visibles d'une tierce personne.",
                "Beschreibt sichtbare Gefühle oder Wünsche Dritter.",
                "Describe emociones o deseos observables de terceros.",
                "日语中不能直接断言他人的内心感受，加がる/たがる表示观察到对方流露出的情绪或愿望。"
            ),
            politeForm = "子供が犬をほしがっています。", casualForm = "子供が犬をほしがっている。",
            positiveForm = "〜がる / 〜がっている", negativeForm = "〜がらない / 〜がっていない",
            conjugations = listOf(
                conj("Adjective", "寒い → 寒がる", "こわい → こわがる"),
                conj("Desire", "ほしい → ほしがる", "行きたい → 行きたがる")
            ),
            examples = listOf(
                ex("弟は新しい自転車をほしがっています。", "弟[おとうと]は新[あたら]しい自転車[じてんしゃ]をほしがっています。",
                    mt("My younger brother keeps saying/showing he wants a new bicycle.", "أخي الأصغر يُظهر رغبته الشديدة في دراجة جديدة.", "Mon petit frère veut un nouveau vélo.", "Mein Bruder möchte ein neues Fahrrad.", "Mi hermano menor quiere una bici nueva.", "弟弟很想要一辆新自行车。"),
                    "Otōto wa atarashii jitensha o hoshigatte imasu."),
                ex("猫は水がきらいなので、お風呂に入りたがりません。", "猫[ねこ]は水[みず]がきらいなので、お風呂[ふろ]に入[はい]りたがりません。",
                    mt("Since cats hate water, they don't want to take a bath.", "لأن القطة تكره الماء فهي لا تبدي رغبة في الاستحمام.", "Le chat déteste l'eau et refuse le bain.", "Katzen mögen kein Wasser und wollen nicht baden.", "Al gato no le gusta el agua y no quiere bañarse.", "猫讨厌水，所以不愿意洗澡。"),
                    "Neko wa mizu ga kirai nanode, ofuro ni hairitagarimasen.")
            ),
            usageSituations = mt("Describing children, pets, friends, and other people's observable feelings/desires.", "وصف مشاعر ورغبات الأطفال والأصدقاء والحيوانات الأليفة.", "Décrire les réactions des autres.", "Gefühle anderer beschreiben.", "Describir sentimientos ajenos.", "描述孩子、朋友或宠物表现出的情绪与欲望。"),
            commonMistakes = "With がる, change the object particle from が to を (水がほしい -> 水をほしがる).",
            exceptions = "Usually conjugated in 〜ている form (〜がっている) for current states.",
            similarPatterns = listOf("〜たい", "〜ほしい"),
            detailedComparison = "Use ほしい/〜たい for yourself (1st person) and questions (2nd person); use ほしがる/〜たがる for 3rd person.",
            memoryTip = "がる turns inner feelings into outward verbs you can observe!",
            exercise = exercise("「妹はディズニーランドへ（＿＿＿）がっています。」",
                listOf("行きた", "行き", "行って", "行っ"), 0,
                mt("行きたい + がる drops い -> 行きたがる.", "نحذف い من 行きたい ونضيف がる فتصبح 行きたがる.", "行きたい → 行きたがる.", "行きたい → 行きたがる.", "行きたい → 行きたがる.", "行きたい去い加がる→行きたがる。")),
            prerequisites = listOf("g_n5_022", "g_n5_023"),
            relatedIds = listOf("g_n4_052", "g_n4_044")
        ),
        lesson(
            id = "g_n4_044", orderIndex = 44, level = JlptLevel.N4,
            name = "〜さ (Nominalizing Adjectives: -ness)", structure = "い-Adj stem / な-Adj stem + さ",
            formation = "Drop い (高い→高さ) or drop な (便利→便利さ) and add さ",
            topic = "Word Formation",
            meaning = mt("-ness; -ity; measurable degree of an adjective", "اسم مصدر الصفة (الارتفاع، الطول، الأهمية...)", "-ité / -eur (nominalisation d'adjectif)", "-heit / -keit (Substantivierung)", "-idad / -ura (grado medible)", "……度；……性（形容词名词化）"),
            explanation = mt(
                "Converts adjectives into abstract nouns expressing degree or measurable quality: 高い (high) → 高さ (height), 重い (heavy) → 重さ (weight), 大切 (important) → 大切さ (importance).",
                "تحوّل الصفات إلى أسماء معبرة عن الدرجة أو المقدار: 高い (مرتفع) ← 高さ (الارتفاع).",
                "Transforme un adjectif en nom exprimant son degré.",
                "Macht aus Adjektiven Nomen für messbare Eigenschaften.",
                "Convierte adjetivos en sustantivos de grado.",
                "将形容词转化为表示程度或可测量属性的名词。"
            ),
            politeForm = "富士山の高さは3776メートルです。", casualForm = "この箱の重さは何キロ？",
            positiveForm = "Adj stem + さ", negativeForm = "いい → よさ (irregular stem!)",
            conjugations = listOf(
                conj("い-Adjective", "長い → 長さ (length)", "速い → 速さ (speed)"),
                conj("な-Adjective", "静か → 静かさ (quietness)", "便利 → 便利さ (convenience)")
            ),
            examples = listOf(
                ex("このスーツケースの重さを測ってください。", "このスーツケースの重[おも]さを測[はか]ってください。",
                    mt("Please measure the weight of this suitcase.", "من فضلك زنْ هذه الحقيبة.", "Veuillez peser cette valise.", "Bitte wiegen Sie diesen Koffer.", "Por favor, pese esta maleta.", "请测量一下这个行李箱的重量。"),
                    "Kono sūtsukēsu no omosa o hakatte kudasai."),
                ex("健康の大切さがよく分かりました。", "健康[けんこう]の大切[たいせつ]さがよく分[わ]かりました。",
                    mt("I truly understood the importance of health.", "فهمت جيداً أهمية الصحة.", "J'ai compris l'importance de la santé.", "Ich verstand die Wichtigkeit der Gesundheit.", "Comprendí bien la importancia de la salud.", "我深刻体会到了健康的重要性。"),
                    "Kenkō no taisetsusa ga yoku wakarimashita.")
            ),
            usageSituations = mt("Measurements (height, length, weight, temperature) and expressing abstract qualities.", "القياسات والكميات والمفاهيم المجردة.", "Mesures et notions abstraites.", "Maße und abstrakte Begriffe.", "Medidas y conceptos abstractos.", "表达高度、重量、长度等测量值及抽象概念。"),
            commonMistakes = "Remember いい becomes よさ (never *いさ).",
            exceptions = "Some adjectives take み instead for emotional depth (楽しみ enjoyment, 深み depth).",
            similarPatterns = listOf("〜方（かた）", "〜のが好き / 〜のが上手・下手"),
            detailedComparison = "さ is objective/measurable; み (higher level) expresses subjective depth or feeling.",
            memoryTip = "Add さ to turn any adjective into a measurable noun!",
            exercise = exercise("「この川の（＿＿＿）はどれくらいですか。」",
                listOf("深さ", "深い", "深く", "深くて"), 0,
                mt("After の, use the noun form 深さ (depth).", "بعد の نستخدم الاسم 深さ (العمق).", "Après の, mettez le nom 深さ.", "Nach の steht das Nomen 深さ.", "Tras の va el sustantivo 深さ.", "の后接名词深さ。")),
            prerequisites = listOf("g_n5_012", "g_n5_013"),
            relatedIds = listOf("g_n4_043", "g_n5_040")
        ),
        lesson(
            id = "g_n4_045", orderIndex = 45, level = JlptLevel.N4,
            name = "〜ずに (Without Doing — Written/Formal)", structure = "Verb-ない stem + ずに (する → せずに)",
            formation = "Replace ない with ずに; する becomes せずに",
            topic = "Actions & Sequence",
            meaning = mt("without doing ~", "دون أن يفعل ~ (أسلوب مكتوب/رسمي)", "sans faire", "ohne zu tun", "sin hacer", "不……就；没有……而"),
            explanation = mt(
                "A slightly more formal or written equivalent of 〜ないで. Shows that action B happens while skipping or omitting action A.",
                "صيغة أكثر رسمية وكتابية من 〜ないで، تعني القيام بالفعل الثاني دون القيام بالفعل الأول.",
                "Équivalent plus formel et écrit de 〜ないで.",
                "Etwas formellere Variante von 〜ないで.",
                "Equivalente algo más formal de 〜ないで.",
                "〜ないで的书面/较正式表达，表示不做A而做B。"
            ),
            politeForm = "朝ご飯を食べずに会社へ行きました。", casualForm = "辞書を見ずに読んだ。",
            positiveForm = "V-ず(に) + main clause", negativeForm = "Always conveys negation of first action",
            conjugations = listOf(
                conj("Godan / Ichidan", "言わない → 言わずに", "見ない → 見ずに"),
                conj("Irregular", "する → せずに", "来る → 来ずに (こずに)")
            ),
            examples = listOf(
                ex("今朝は時間がなくて、朝ご飯を食べずに出かけました。", "今朝[けさ]は時間[じかん]がなくて、朝[あさ]ご飯[はん]を食[た]べずに出[で]かけました。",
                    mt("I didn't have time this morning, so I went out without eating breakfast.", "لم أجد وقتاً هذا الصباح فخرجت دون تناول الفطور.", "Je suis sorti sans petit-déjeuner ce matin.", "Ich ging heute ohne Frühstück los.", "Salí esta mañana sin desayunar.", "今天早上没时间，没吃早饭就出门了。"),
                    "Kesa wa jikan ga nakute, asagohan o tabezu ni dekakemashita."),
                ex("誰にも相談せずに、一人で決めないでください。", "誰[だれ]にも相談[そうだん]せずに、一人[ひとり]で決[き]めないでください。",
                    mt("Please don't decide alone without consulting anyone.", "لا تقرر وحدك دون استشارة أحد.", "Ne décidez pas seul sans consulter personne.", "Entscheiden Sie nicht allein ohne Rücksprache.", "No decida solo sin consultar a nadie.", "请不要不和任何人商量就独自决定。"),
                    "Dare ni mo sōdan sezu ni, hitori de kimenaide kudasai.")
            ),
            usageSituations = mt("Notices, written narratives, instructions, and polite spoken Japanese.", "الإرشادات والكتابات والحديث المهذب.", "Consignes, récits écrits et discours poli.", "Hinweise und gehobene Sprache.", "Avisos y lenguaje formal.", "告示、书面叙述、礼貌表达。"),
            commonMistakes = "Never write *しずに — する always becomes せずに!",
            exceptions = "In formal writing, に can be dropped (〜ず、...).",
            similarPatterns = listOf("〜ないで"),
            detailedComparison = "〜ないで is everyday spoken Japanese; 〜ずに is cleaner, more literary, and common in announcements.",
            memoryTip = "Drop ない → add ずに, and remember する→せずに!",
            exercise = exercise("「今日はかぎをかけ（＿＿＿）出てしまいました。」",
                listOf("ずに", "ない", "なく", "なくて"), 0,
                mt("かける → かけない → かけずに (without locking).", "かけずに تعني دون إقفال الباب.", "かけずに = sans verrouiller.", "かけずに = ohne abzuschließen.", "かけずに = sin cerrar con llave.", "かけずに＝没锁门就。")),
            prerequisites = listOf("g_n5_036", "g_n5_014"),
            relatedIds = listOf("g_n5_036", "g_n4_046")
        ),
        lesson(
            id = "g_n4_046", orderIndex = 46, level = JlptLevel.N4,
            name = "〜かける (Halfway / Just Started / About To)", structure = "Verb-ます stem + かける / かかる",
            formation = "V-ます stem + かける (as modifier: V-ます stem + かけの + Noun)",
            topic = "Aspect & Timing",
            meaning = mt("to start doing; halfway through; about to", "في منتصف؛ على وشك؛ شرع في", "à moitié / sur le point de", "halb fertig / im Begriff", "a medio hacer / a punto de", "刚开始；做到一半；快要"),
            explanation = mt(
                "Shows an action that has begun and is left unfinished (読みかけの本 = a half-read book), or something on the verge of happening (消えかける = about to go out).",
                "تشير إلى فعل بدأ ولم يكتمل بعد (كتاب لم يُنهَ) أو شيء على وشك الحدوث.",
                "Action entamée et inachevée, ou imminente.",
                "Begonnene, unvollendete oder bevorstehende Handlung.",
                "Acción empezada sin terminar o inminente.",
                "表示动作刚开始、做到一半未完成，或快要发生。"
            ),
            politeForm = "食べかけのりんごが机の上にあります。", casualForm = "言いかけてやめた。",
            positiveForm = "V-stem + かける / かけのN", negativeForm = "Usually not negated directly",
            conjugations = listOf(
                conj("Half-done noun", "読みかけの本", "飲みかけのコーヒー"),
                conj("Verbal", "話し始める/話しかける", "死にかける")
            ),
            examples = listOf(
                ex("テーブルに飲みかけのジュースが残っています。", "テーブルに飲[の]みかけのジュースが残[のこ]っています。",
                    mt("A half-finished glass of juice is left on the table.", "بقي كوب عصير نصف مشروب على الطاولة.", "Un verre de jus entamé reste sur la table.", "Ein halb ausgetrunkener Saft steht auf dem Tisch.", "Queda un zumo a medio beber en la mesa.", "桌上留着一杯喝了一半的果汁。"),
                    "Tēburu ni nomikake no jūsu ga nokotte imasu."),
                ex("何か言いかけて、急に黙ってしまいました。", "何[なに]か言[い]いかけて、急[きゅう]に黙[だま]ってしまいました。",
                    mt("He started to say something, then suddenly fell silent.", "بدأ يقول شيئاً ثم سكت فجأة.", "Il commença à parler puis se tut.", "Er setzte zum Sprechen an und verstummte.", "Empezó a decir algo y calló de golpe.", "他刚要说什么，却突然沉默了。"),
                    "Nanika iikakete, kyū ni damatte shimaimashita.")
            ),
            usageSituations = mt("Describing unfinished books/drinks/tasks or interrupted speech.", "وصف الأشياء غير المكتملة أو الكلام الذي انقطع.", "Objets entamés ou paroles interrompues.", "Halbfertige Dinge oder abgebrochene Sätze.", "Cosas a medias o interrumpidas.", "描述未吃完的饭、没读完的书或被打断的话。"),
            commonMistakes = "Remember to link かける to a noun as かけの + Noun (読みかけの本), not *かけるの本.",
            exceptions = "Also forms lexical verbs like 話しかける (strike up a conversation with).",
            similarPatterns = listOf("〜始める / 〜終わる", "〜ところだ"),
            detailedComparison = "〜始める focuses on starting; 〜かける highlights stopping halfway or being on the brink.",
            memoryTip = "かけ = hanging halfway between start and finish!",
            exercise = exercise("「ベッドの横に（＿＿＿）かけの小説があります。」",
                listOf("読み", "読む", "読んだ", "読んで"), 0,
                mt("Attach かける to the ます-stem (読みかけ).", "نضيف かけ إلى جذع ます (読みかけ).", "Radical ます + かけ.", "ます-Stamm + かけ.", "Raíz ます + かけ.", "ます形词干＋かけ。")),
            prerequisites = listOf("g_n4_033", "g_n5_010"),
            relatedIds = listOf("g_n4_033", "g_n4_047")
        ),
        lesson(
            id = "g_n4_047", orderIndex = 47, level = JlptLevel.N4,
            name = "〜中（ちゅう） (Currently In Progress)", structure = "Noun (Action / State) + 中（ちゅう）",
            formation = "Noun of action + 中 (pronounced ちゅう, e.g., 会議中・勉強中・工事中)",
            topic = "Aspect & Timing",
            meaning = mt("in the middle of; currently ~ing", "في أثناء؛ قيد التنفيذ الآن", "en cours de / pendant", "gerade bei / während", "en medio de / actualmente", "正在……中"),
            explanation = mt(
                "Used after action nouns to indicate an activity currently underway. Pronounced ちゅう — contrast with N5 じゅう (throughout a period or space, like 一日中・世界中).",
                "تُستخدم بعد أسماء الأفعال للدلالة على أن النشاط جارٍ الآن وتُقرأ ちゅう (بخلاف じゅう التي تعني طوال المدة أو في كامل المكان).",
                "Indique qu'une action est en cours (prononcé ちゅう).",
                "Zeigt an, dass eine Tätigkeit gerade läuft (ちゅう).",
                "Indica una acción en curso (pronunciado ちゅう).",
                "接动作性名词后表示正在进行，读作ちゅう（区别于表示“整个”的じゅう）。"
            ),
            politeForm = "ただいま会議中です。", casualForm = "今、電話中だから後でね。",
            positiveForm = "N + 中です", negativeForm = "N + 中ではありません",
            conjugations = listOf(
                conj("In progress (ちゅう)", "食事中・運転中・準備中", "旅行中・勉強中"),
                conj("Contrast: Throughout (じゅう)", "一日中・一年中", "世界中・部屋中")
            ),
            examples = listOf(
                ex("運転中はスマートフォンを見ないでください。", "運転中[うんてんちゅう]はスマートフォンを見[み]ないでください。",
                    mt("Please do not look at your smartphone while driving.", "يرجى عدم النظر إلى الهاتف أثناء القيادة.", "Ne regardez pas votre téléphone en conduisant.", "Schauen Sie beim Fahren nicht aufs Handy.", "No mire el móvil mientras conduce.", "开车时请不要看智能手机。"),
                    "Untenchū wa sumātofon o minaide kudasai."),
                ex("このレストランは今、準備中です。", "このレストランは今[いま]、準備中[じゅんびちゅう]です。",
                    mt("This restaurant is currently preparing (closed until opening).", "هذا المطعم قيد التحضير حالياً.", "Ce restaurant est en préparation.", "Dieses Restaurant bereitet sich gerade vor.", "Este restaurante está preparándose.", "这家餐厅目前正在准备中。"),
                    "Kono resutoran wa ima, junbichū desu.")
            ),
            usageSituations = mt("Signs (工事中, 営業中, 準備中), voicemail messages, and safety notices.", "اللافتات العامة ورسائل الهاتف وإرشادات السلامة.", "Panneaux publics et avis.", "Schilder und Ansagen.", "Carteles y avisos.", "标牌（施工中、营业中、准备中）和提示语。"),
            commonMistakes = "Saying *一日ちゅう (wrong) or *会議じゅう (wrong). Duration/space = じゅう; active event = ちゅう.",
            exceptions = "午前中 (during the morning) and 今月中 (within this month) are also read ちゅう!",
            similarPatterns = listOf("〜中（じゅう）", "〜ている"),
            detailedComparison = "ちゅう = active process / 'within'; じゅう = entire span / 'all throughout'.",
            memoryTip = "ちゅう = active right now (like a sign: 営業中 OPEN).",
            exercise = exercise("「課長は今、電話（＿＿＿）ですから、少々お待ちください。」",
                listOf("中 (ちゅう)", "中 (じゅう)", "間 (あいだ)", "まま"), 0,
                mt("Active ongoing action uses 中 read ちゅう.", "النشاط الجاري يستخدم 中 بقراءة ちゅう.", "Action en cours = ちゅう.", "Laufende Handlung = ちゅう.", "Acción en curso = ちゅう.", "正在进行的动作读ちゅう。")),
            prerequisites = listOf("g_n5_052"),
            relatedIds = listOf("g_n5_052", "g_n4_055")
        ),
        lesson(
            id = "g_n4_048", orderIndex = 48, level = JlptLevel.N4,
            name = "〜おきに (Every Other / At Intervals)", structure = "Number + Counter + おきに",
            formation = "Duration / Distance / Number + おきに (note: 一日おき = every other day!)",
            topic = "Frequency & Intervals",
            meaning = mt("every [interval]; every other ~", "كل فترة زمنية/مسافة؛ يوماً بعد يوم", "tous les (intervalle) / un sur deux", "alle / jeden zweiten", "cada (intervalo) / un día sí y otro no", "每隔……"),
            explanation = mt(
                "Expresses regular spacing in time, distance, or items. Watch out carefully: 一日おき means 'skipping one day in between' (Mon → Wed → Fri), whereas 二日ごと means 'every 2 days'.",
                "تدل على فاصل منتظم زمنياً أو مكانياً. انتبه: 一日おき تعني يوماً بعد يوم (إثنين ثم أربعاء).",
                "Exprime un intervalle régulier (attention : 一日おき = un jour sur deux).",
                "Gibt regelmäßige Abstände an.",
                "Expresa intervalos regulares.",
                "表示固定的时间或空间间隔。注意：一日おき意为“隔一天”。"
            ),
            politeForm = "この電車は十分おきに来ます。", casualForm = "三ページおきに写真がある。",
            positiveForm = "Quantity + おきに", negativeForm = "Not negated directly",
            conjugations = listOf(
                conj("Time interval", "十五分おきに", "一日おきに (every other day)"),
                conj("Distance / Item", "一メートルおきに", "一つおきに")
            ),
            examples = listOf(
                ex("バスは二十分おきに出発します。", "バスは二十分[にじゅっぷん]おきに出発[しゅっぱつ]します。",
                    mt("The bus departs every twenty minutes.", "ينطلق الباص كل عشرين دقيقة.", "Le bus part toutes les 20 minutes.", "Der Bus fährt alle 20 Minuten.", "El autobús sale cada 20 minutos.", "巴士每隔二十分钟发车一次。"),
                    "Basu wa nijuppun oki ni shuppatsu shimasu."),
                ex("この薬は一日おきに飲んでください。", "この薬[くすり]は一日[いちにち]おきに飲[の]んでください。",
                    mt("Please take this medicine every other day.", "يرجى تناول هذا الدواء يوماً بعد يوم.", "Prenez ce médicament un jour sur deux.", "Nehmen Sie die Medizin jeden zweiten Tag.", "Tome esta medicina un día sí y otro no.", "请每隔一天服用一次这种药。"),
                    "Kono kusuri wa ichinichi oki ni nonde kudasai.")
            ),
            usageSituations = mt("Timetables, prescriptions, planting intervals, and book layouts.", "جداول المواصلات وصفات الدواء والأنماط المنتظمة.", "Horaires, ordonnances et distances.", "Fahrpläne und Dosierungen.", "Horarios y dosis.", "时刻表、用药间隔及间距描述。"),
            commonMistakes = "Don't translate 一日おきに as 'every day' — 'every day' is 毎日; 一日おきに means every other day!",
            exceptions = "With small durations like 10分おき, Japanese speakers treat it similarly to 10分ごと.",
            similarPatterns = listOf("〜ずつ"),
            detailedComparison = "おき emphasises the gap/space placed between events (from 置く, to put aside).",
            memoryTip = "おき comes from おく (leave a gap) — leave X gap between each one!",
            exercise = exercise("「この駅には急行が三十分（＿＿＿）止まります。」",
                listOf("おきに", "ずつ", "ぶりに", "そうに"), 0,
                mt("Use おきに for regular intervals between trains.", "نستخدم おきに للفاصل المنتظم بين القطارات.", "おきに pour un intervalle régulier.", "おきに für regelmäßige Abstände.", "おきに para intervalos.", "定期时间间隔用おきに。")),
            prerequisites = listOf("g_n5_054", "g_n5_062"),
            relatedIds = listOf("g_n5_062", "g_n4_055")
        ),
        lesson(
            id = "g_n4_049", orderIndex = 49, level = JlptLevel.N4,
            name = "〜なさい (Gentle Command / Instruction)", structure = "Verb-ます stem + なさい",
            formation = "V-ます stem + なさい (never add です)",
            topic = "Commands & Advice",
            meaning = mt("do ~ (gentle firm command)", "افعل ~ (أمر لطيف من الأهل أو المعلم)", "fais... (ordre doux)", "mach... (freundlicher Befehl)", "haz... (orden suave)", "请……；……吧（温和的命令）"),
            explanation = mt(
                "Used from a parent to a child, a teacher to students, or on exam instructions. Softer than the blunt imperative, but still strictly top-down (never use it to your boss or strangers!).",
                "تُستخدم من الوالد للطفل أو المعلم للطلاب أو في تعليمات الامتحان. ألطف من الأمر المباشر لكنها لا تُستخدم مع الأكبر سناً أو الرؤساء.",
                "Ordre doux utilisé par un parent ou un professeur.",
                "Freundlicher Befehl von Eltern oder Lehrern.",
                "Orden suave de padres o profesores.",
                "家长对孩子、老师对学生或考题说明中使用的温和命令语。"
            ),
            politeForm = "次の質問に答えなさい。", casualForm = "早く寝なさい。",
            positiveForm = "V-stem + なさい", negativeForm = "No negative form (use 〜てはいけない / 〜ないで)",
            conjugations = listOf(
                conj("Godan / Ichidan", "書く → 書きなさい", "食べる → 食べなさい"),
                conj("Irregular", "する → しなさい", "来る → 来なさい (きなさい)")
            ),
            examples = listOf(
                ex("もう遅いですから、早く寝なさい。", "もう遅[おそ]いですから、早[はや]く寝[ね]なさい。",
                    mt("It's late already, so go to bed soon.", "لقد تأخر الوقت، نم مبكراً الآن.", "Il est tard, va vite te coucher.", "Es ist spät, geh schnell schlafen.", "Ya es tarde, vete a dormir.", "已经很晚了，快去睡觉吧。"),
                    "Mō osoi desu kara, hayaku nenasai."),
                ex("次の文を読んで、答えを選びなさい。", "次[つぎ]の文[ぶん]を読[よ]んで、答[こた]えを選[えら]びなさい。",
                    mt("Read the following passage and choose the answer.", "اقرأ النص التالي واختر الإجابة.", "Lisez le texte et choisissez la réponse.", "Lesen Sie den Text und wählen Sie.", "Lea el texto y elija la respuesta.", "阅读下面的文章并选择答案。"),
                    "Tsugi no bun o yonde, kotae o erabinasai.")
            ),
            usageSituations = mt("Parenting, classrooms, JLPT/school exam instructions.", "الأسرة، الفصل الدراسي، وتعليمات الاختبارات.", "Famille, classe et consignes d'examen.", "Familie, Unterricht und Prüfungen.", "Familia, clase y exámenes.", "家庭教育、课堂和考试指令。"),
            commonMistakes = "Never use なさい toward customers, bosses, or equal adult friends — it sounds condescending.",
            exceptions = "No negative form; parents say 〜てはいけません or 〜ないの.",
            similarPatterns = listOf("〜てください", "〜てはいけない vs 〜な"),
            detailedComparison = "〜てください = polite request to anyone; 〜なさい = authoritative instruction downward.",
            memoryTip = "Teachers always say 聞きなさい (listen up!) and 書きなさい (write it down!).",
            exercise = exercise("「テストの注意：名前を（＿＿＿）なさい。」",
                listOf("書き", "書く", "書いて", "書か"), 0,
                mt("Attach なさい to the ます-stem (書きなさい).", "نضيف なさい إلى جذع ます (書きなさい).", "Radical ます + なさい.", "ます-Stamm + なさい.", "Raíz ます + なさい.", "ます形词干＋なさい。")),
            prerequisites = listOf("g_n5_010", "g_n5_018"),
            relatedIds = listOf("g_n4_062", "g_n4_056")
        ),
        lesson(
            id = "g_n4_050", orderIndex = 50, level = JlptLevel.N4,
            name = "〜てすみません / 〜てありがとう (Reason for Apology / Thanks)", structure = "V-て / い-Adj く+て / な-Adj で + すみません・ありがとう",
            formation = "Cause clause in て-form followed by emotion/apology/thanks expression",
            topic = "Social Expressions",
            meaning = mt("sorry for ~; thank you for ~", "آسف على ~؛ شكراً على ~", "désolé de / merci pour", "Entschuldigung für / Danke für", "perdón por / gracias por", "抱歉……；谢谢……"),
            explanation = mt(
                "Uses the て-form to state the exact reason behind your apology, gratitude, surprise, or relief (〜てすみません, 〜てありがとう, 〜てうれしい, 〜てびっくりした).",
                "تستخدم صيغة て لتحديد سبب الاعتذار أو الشكر أو الشعور.",
                "La forme て introduit la cause d'une excuse ou d'un merci.",
                "Die て-Form nennt den Grund für Dank oder Entschuldigung.",
                "La forma て expresa el motivo de una disculpa o gracias.",
                "用て形引出道歉、感谢、惊讶等情绪的原因。"
            ),
            politeForm = "遅れてすみませんでした。", casualForm = "手伝ってくれてありがとう！",
            positiveForm = "V-て + すみません / ありがとう", negativeForm = "V-なくて + すみません (sorry for not...)",
            conjugations = listOf(
                conj("Apology", "遅れてすみません", "来られなくてすみません"),
                conj("Thanks", "教えてくれてありがとう", "お招きありがとうございます")
            ),
            examples = listOf(
                ex("お待たせして申し訳ありませんでした。", "お待[ま]たせして申[もう]し訳[わけ]ありませんでした。",
                    mt("I am very sorry for keeping you waiting.", "أعتذر بشدة لجعلك تنتظر.", "Désolé de vous avoir fait attendre.", "Entschuldigung für die Wartezeit.", "Siento mucho haberle hecho esperar.", "非常抱歉让您久等了。"),
                    "Omatase shite mōshiwake arimasen deshita."),
                ex("いつも親切にしてくださってありがとうございます。", "いつも親切[しんせつ]にしてくださってありがとうございます。",
                    mt("Thank you for always being so kind to me.", "شكراً لأنك لطيف معي دائماً.", "Merci d'être toujours si gentil.", "Danke für Ihre ständige Freundlichkeit.", "Gracias por ser siempre tan amable.", "非常感谢您一直这么照顾我。"),
                    "Itsumo shinsetsu ni shite kudasatte arigatō gozaimasu.")
            ),
            usageSituations = mt("Daily apologies, emails, customer greetings, expressing heartfelt gratitude.", "الاعتذار اليومي والرسائل الإلكترونية والشكر.", "Excuses et remerciements quotidiens.", "Dank und Entschuldigung im Alltag.", "Disculpas y agradecimientos.", "日常道歉、邮件往来及表达感谢。"),
            commonMistakes = "Use past tense ありがとうございました / すみませんでした once the favor or mistake has finished.",
            exceptions = "With な-adjectives use で: 親切でうれしいです.",
            similarPatterns = listOf("〜てよかった", "〜てあげる・〜てくれる・〜てもらう"),
            detailedComparison = "Unlike から (logical reason), て expresses a natural emotional trigger.",
            memoryTip = "て-form links the cause straight into your feeling!",
            exercise = exercise("「連絡が（＿＿＿）すみません。」",
                listOf("遅れて", "遅れる", "遅れた", "遅れ"), 0,
                mt("Use て-form (遅れて) to introduce the reason for apologizing.", "نستخدم صيغة て (遅れて) لبيان سبب الاعتذار.", "Forme て devant すみません.", "て-Form vor すみません.", "Forma て ante すみません.", "道歉原因用て形。")),
            prerequisites = listOf("g_n5_015", "g_n4_036"),
            relatedIds = listOf("g_n4_036", "g_n4_060")
        ),
        lesson(
            id = "g_n4_051", orderIndex = 51, level = JlptLevel.N4,
            name = "〜ように言う / 〜ように頼む (Telling / Asking Someone To)", structure = "Verb-dict / Verb-ない + ように + 言う・頼む・注意する",
            formation = "Plain V-る / V-ない + ように + reporting verb (言う, 頼む, 伝える)",
            topic = "Indirect Speech",
            meaning = mt("tell / ask / remind someone to (or not to) do ~", "يقول/يطلب من شخص أن يفعل (أو لا يفعل)", "dire / demander à quelqu'un de", "jemandem sagen / bitten zu", "decir / pedir a alguien que", "吩咐/请求某人做（或不做）某事"),
            explanation = mt(
                "Converts a direct request or command into indirect speech. For example, '早く寝てください' becomes '早く寝るように言いました'.",
                "تحوّل الطلب أو الأمر المباشر إلى كلام غير مباشر: «نم مبكراً» ← «قال لي أن أنام مبكراً».",
                "Rapporte indirectement une demande ou un ordre.",
                "Gibt eine Bitte oder Anweisung indirekt wieder.",
                "Reporta indirectamente una orden o petición.",
                "用于间接转述请求、吩咐或叮嘱。"
            ),
            politeForm = "医者に毎日歩くように言われました。", casualForm = "母に早く起きるように言われた。",
            positiveForm = "V-る + ように言った", negativeForm = "V-ない + ように言った",
            conjugations = listOf(
                conj("Positive order", "来るように伝えてください", "書くように頼みました"),
                conj("Negative order", "忘れないように注意した", "触らないように言われた")
            ),
            examples = listOf(
                ex("先生に、辞書を使わないように言われました。", "先生[せんせい]に、辞書[じしょ]を使[つか]わないように言[い]われました。",
                    mt("The teacher told me not to use a dictionary.", "قال لي المعلم ألا أستخدم القاموس.", "Le prof m'a dit de ne pas utiliser le dictionnaire.", "Der Lehrer sagte, ich solle kein Wörterbuch nutzen.", "El profesor me dijo que no use diccionario.", "老师吩咐我不要用词典。"),
                    "Sensei ni, jisho o tsukawanai yō ni iwaremashita."),
                ex("田中さんに、三時に会議室へ来るように伝えてください。", "田中[たなか]さんに、三時[さんじ]に会議室[かいぎしつ]へ来[く]るように伝[つた]えてください。",
                    mt("Please tell Mr. Tanaka to come to the meeting room at 3 o'clock.", "يرجى إبلاغ السيد تاناكا بالحضور لقاعة الاجتماعات الساعة الثالثة.", "Dites à M. Tanaka de venir en salle de réunion à 15h.", "Sagen Sie Herrn Tanaka, er soll um 15 Uhr kommen.", "Dile al Sr. Tanaka que venga a la sala a las 3.", "请转告田中先生三点来会议室。"),
                    "Tanaka-san ni, sanji ni kaigishitsu e kuru yō ni tsutaete kudasai.")
            ),
            usageSituations = mt("Passing messages at work, doctor's advice, reporting teacher instructions.", "نقل الرسائل في العمل وتوصيات الطبيب وتعليمات المعلم.", "Messages, conseils médicaux, consignes.", "Nachrichten weitergeben, Arztrat.", "Recados y consejos.", "职场传话、医嘱、转达老师叮嘱。"),
            commonMistakes = "Don't use 〜と言う for commands — use 〜ように言う for commands/requests and 〜と言う for statements.",
            exceptions = "Very frequently used with passive 言われる (was told to).",
            similarPatterns = listOf("〜と言う", "〜てほしい"),
            detailedComparison = "〜と言いました reports a fact ('said that...'); 〜ように言いました reports a request ('told to...').",
            memoryTip = "ように + 言う/頼む/伝える = turning 'Please do X' into reported speech!",
            exercise = exercise("「医者に無理を（＿＿＿）ように言われました。」",
                listOf("しない", "して", "する", "した"), 0,
                mt("Doctors usually tell you NOT to overdo it: 無理をしないように.", "الطبيب ينصح بعدم إرهاق النفس: 無理をしないように.", "Ne pas forcer = しないように.", "Nicht übertreiben = しないように.", "No forzarse = しないように.", "医生嘱咐不要勉强：しないように。")),
            prerequisites = listOf("g_n4_013", "g_n4_021"),
            relatedIds = listOf("g_n4_013", "g_n4_052")
        ),
        lesson(
            id = "g_n4_052", orderIndex = 52, level = JlptLevel.N4,
            name = "〜ように見える / 〜に聞こえる (Looks Like / Sounds Like)", structure = "N の + よう / い-Adj / V + ように見える・に聞こえる",
            formation = "Nに / い-Adjく / な-Adjに + 見える・聞こえる; or clause + ように見える",
            topic = "Appearance & Perception",
            meaning = mt("to look like; to appear to be; to sound like", "يبدو وكأنه؛ يُسمع وكأنه", "avoir l'air de / sembler", "aussehen wie / klingen wie", "parecer / sonar como", "看起来像；听起来像"),
            explanation = mt(
                "Describes how something appears to your eyes (見える) or ears (聞こえる) based on immediate sensory impression.",
                "تصف كيف يبدو الشيء لعينيك (見える) أو كيف يُسمع لأذنيك (聞こえる).",
                "Exprime une impression visuelle ou auditive.",
                "Beschreibt optische oder akustische Eindrücke.",
                "Describe una impresión visual o auditiva.",
                "根据视觉（見える）或听觉（聞こえる）描述事物的外观或听感。"
            ),
            politeForm = "彼は元気に見えます。", casualForm = "あの山は犬のように見える。",
            positiveForm = "〜に見える / 〜ように見える", negativeForm = "〜に見えない",
            conjugations = listOf(
                conj("Adjectives", "若い → 若く見える", "元気 → 元気に見える"),
                conj("Nouns / Verbs", "子供に見える", "泣いているように見える")
            ),
            examples = listOf(
                ex("そのジャケットを着ると、とても大人っぽく見えますね。", "そのジャケットを着[き]ると、とても大人[おとな]っぽく見[み]えますね。",
                    mt("When you wear that jacket, you look very mature.", "عندما ترتدي تلك السترة تبدو أكثر نضجاً.", "Cette veste vous donne un air très mûr.", "Mit dieser Jacke wirkst du sehr erwachsen.", "Con esa chaqueta te ves muy maduro.", "穿上那件夹克，你看起来很成熟呢。"),
                    "Sono jaketto o kiru to, totemo otonappoku miemasu ne."),
                ex("外から猫の泣き声のように聞こえました。", "外[そと]から猫[ねこ]の泣[な]き声[ごえ]のように聞[き]こえました。",
                    mt("From outside, it sounded like a cat crying.", "من الخارج بدا الصوت وكأنه مواء قطة.", "On aurait dit un chat qui miaule dehors.", "Von draußen klang es wie eine Katze.", "Desde fuera sonaba a un gato.", "从外面听起来像是猫在叫。"),
                    "Soto kara neko no nakigoe no yō ni kikoemashita.")
            ),
            usageSituations = mt("Complimenting appearances, guessing ages, describing faint sounds or shapes.", "المديح وتقدير الأعمار ووصف الأصوات والأشكال.", "Compliments, formes et sons.", "Komplimente und Sinneseindrücke.", "Cumplidos y percepciones.", "赞美外表、猜年龄及描述声音和形状。"),
            commonMistakes = "Remember い-adjectives change い → く before 見える (×赤い見える → ○赤く見える).",
            exceptions = "With な-adjectives/nouns, use に: 簡単に見える, 学生に見える.",
            similarPatterns = listOf("〜がする"),
            detailedComparison = "〜がする works for smells, tastes, sounds, feelings; 〜に見える/聞こえる focuses on likeness or impression.",
            memoryTip = "見える = to your eyes; 聞こえる = to your ears!",
            exercise = exercise("「この服を着ると、少し（＿＿＿）見えますよ。」",
                listOf("細く", "細い", "細くて", "細さ"), 0,
                mt("い-adjectives turn into adverbial く-form before 見える.", "الصفة い تتحول إلى صيغة く قبل 見える.", "Adjectif en く devant 見える.", "く-Form vor 見える.", "Forma く antes de 見える.", "い形容词接見える时变く形。")),
            prerequisites = listOf("g_n4_037", "g_n5_012"),
            relatedIds = listOf("g_n4_037", "g_n4_043")
        ),
        lesson(
            id = "g_n4_053", orderIndex = 53, level = JlptLevel.N4,
            name = "Casual Contractions (〜ちゃう / 〜とく / 〜てる)", structure = "〜てしまう→〜ちゃう, 〜ておく→〜とく, 〜ている→〜てる",
            formation = "Spoken fast-speech contractions used constantly in daily anime, drama, and conversation",
            topic = "Spoken Japanese",
            meaning = mt("natural casual spoken contractions", "اختصارات المحادثة اليومية الطبيعية", "contractions orales naturelles", "umgangssprachliche Verkürzungen", "contracciones coloquiales naturales", "日常口语自然缩略形"),
            explanation = mt(
                "Native speakers almost always contract common て-form auxiliaries in casual speech: 〜ている → 〜てる, 〜ておく → 〜とく, 〜てしまう → 〜ちゃう (〜でしまう → 〜じゃう), 〜ては → 〜ちゃ / 〜じゃ.",
                "يختصر اليابانيون دائماً صيغ て الشائعة في الحديث اليومي: 〜ている←〜てる، و〜ておく←〜とく، و〜てしまう←〜ちゃう.",
                "Les Japonais contractent presque toujours ces formes à l'oral.",
                "Muttersprachler verkürzen diese Formen im Alltag fast immer.",
                "En japonés hablado casi siempre se contraen estas formas.",
                "日语日常口语中几乎总是把常用て形助动词缩略发音。"
            ),
            politeForm = "もう食べてしまいました。", casualForm = "もう食べちゃった！",
            positiveForm = "食べてる / 買っとく / 忘れちゃう", negativeForm = "食べちゃダメ (〜てはいけない)",
            conjugations = listOf(
                conj("Progress", "読んでいる → 読んでる", "している → してる"),
                conj("Completion / Prep", "食べてしまう → 食べちゃう", "置いておく → 置いとく")
            ),
            examples = listOf(
                ex("宿題、もう全部やっちゃった！", "宿題[しゅくだい]、もう全部[ぜんぶ]やっちゃった！",
                    mt("I already finished all my homework!", "أنهيت كل واجباتي بالفعل!", "J'ai déjà fini tous mes devoirs !", "Ich habe alle Hausaufgaben schon fertig!", "¡Ya terminé toda la tarea!", "作业我已经全部做完啦！"),
                    "Shukudai, mō zenbu yatchatta!"),
                ex("明日の会議の資料、机の上に置いとくね。", "明日[あした]の会議[かいぎ]の資料[しりょう]、机[つくえ]の上[うえ]に置[お]いとくね。",
                    mt("I'll leave tomorrow's meeting handouts on your desk, okay?", "سأترك أوراق اجتماع الغد فوق مكتبك، حسناً؟", "Je laisse les documents sur ton bureau.", "Ich lege die Unterlagen auf deinen Tisch.", "Te dejo los papeles en tu mesa.", "明天会议的资料我先放你桌上哦。"),
                    "Ashita no kaigi no shiryō, tsukue no ue ni oitoku ne.")
            ),
            usageSituations = mt("Friends, family, casual texts, movies, anime, and listening comprehension!", "المحادثات مع الأصدقاء والعائلة والمسلسلات واختبار الاستماع.", "Amis, famille, séries et écoute.", "Alltagsgespräche, Filme und Hörverstehen.", "Amigos, familia y comprensión auditiva.", "朋友家人闲聊、日剧动漫及听力考试。"),
            commonMistakes = "Never use 〜ちゃう or 〜とく in formal emails, interviews, or essays — use full 〜てしまう / 〜ておく.",
            exceptions = "Voiced て (で) shifts to じゃ: 読んでしまう → 読んじゃう, 飲んでおく → 飲んどく.",
            similarPatterns = listOf("〜てしまう", "〜ておく", "〜ている"),
            detailedComparison = "Recognizing these contractions unlocks huge leaps in JLPT N4/N3 listening comprehension.",
            memoryTip = "て+お→と, て+しま→ちゃ, で+しま→じゃ, て+い→て!",
            exercise = exercise("「『忘れてしまった』のカジュアルな会話形はどれですか。」",
                listOf("忘れちゃった", "忘れじゃった", "忘れといた", "忘れてた"), 0,
                mt("てしまう contracts to ちゃう → 忘れちゃった.", "てしまう تُختصر إلى ちゃう فتصبح 忘れちゃった.", "てしまう → ちゃう.", "てしまう → ちゃう.", "てしまう → ちゃう.", "てしまう缩略为ちゃう。")),
            prerequisites = listOf("g_n4_002", "g_n4_003", "g_n5_017"),
            relatedIds = listOf("g_n4_002", "g_n4_003")
        ),
        lesson(
            id = "g_n4_054", orderIndex = 54, level = JlptLevel.N4,
            name = "〜でしょうか (Polite Question & Supposition)", structure = "N / な-Adj / い-Adj / V (plain) + でしょうか",
            formation = "Plain form (drop だ for N / な-Adj) + でしょうか",
            topic = "Polite Speech",
            meaning = mt("I wonder if ~; could it be ~? (polite)", "أتساءل إن كان؛ هل يُحتمل أن (مهذب)", "je me demande si / est-ce que (poli)", "ob wohl / dürfte es sein (höflich)", "me pregunto si / ¿será que? (formal)", "请问……吗；大概……吧（礼貌疑问/推测）"),
            explanation = mt(
                "Turns a direct question into a much softer, more polite inquiry, or expresses gentle wondering/supposition.",
                "تحوّل السؤال المباشر إلى استفسار ألطف وأكثر أدباً، أو تعبّر عن التساؤل والتخمين.",
                "Rend une question plus douce et plus polie.",
                "Macht Fragen höflicher und zurückhaltender.",
                "Hace las preguntas más suaves y formales.",
                "使疑问更加委婉礼貌，或表达温和的推测。"
            ),
            politeForm = "明日は雨でしょうか。", casualForm = "明日は雨かな。",
            positiveForm = "〜でしょうか", negativeForm = "〜ないでしょうか",
            conjugations = listOf(
                conj("Noun / な-Adj", "大丈夫でしょうか", "何時でしょうか"),
                conj("Verb / い-Adj", "間に合うでしょうか", "難しいでしょうか")
            ),
            examples = listOf(
                ex("すみません、この近くにお手洗いはないでしょうか。", "すみません、この近[ちか]くにお手洗[てあら]いはないでしょうか。",
                    mt("Excuse me, would there happen to be a restroom nearby?", "عفواً، هل يوجد دورة مياه قريبة من هنا؟", "Y aurait-il des toilettes près d'ici ?", "Gibt es hier vielleicht eine Toilette?", "¿Habría un baño cerca de aquí?", "请问这附近有洗手间吗？"),
                    "Sumimasen, kono chikaku ni otearai wa nai deshō ka."),
                ex("もうすぐ雪が降るでしょうか。", "もうすぐ雪[ゆき]が降[ふ]るでしょうか。",
                    mt("I wonder if it will snow soon.", "أتساءل إن كانت الثلوج ستتساقط قريباً.", "Est-ce qu'il va bientôt neiger ?", "Ob es bald schneit?", "¿Será que nevará pronto?", "很快会下雪吗？"),
                    "Mō sugu yuki ga furu deshō ka.")
            ),
            usageSituations = mt("Asking strangers, customer service, news weather reports, polite emails.", "سؤال الغرباء وخدمة العملاء ونشرات الطقس والرسائل الرسمية.", "Questions polies et météo.", "Kundenservice, Wetter und höfliche Fragen.", "Consultas formales y clima.", "询问陌生人、客服咨询、天气预报和商务邮件。"),
            commonMistakes = "Never attach だ before でしょうか (*雨だでしょうか -> ○雨でしょうか).",
            exceptions = "In ultra-polite speech, 〜ますでしょうか is sometimes heard, though plain + でしょうか is standard.",
            similarPatterns = listOf("〜でしょう / 〜だろう", "〜かもしれない"),
            detailedComparison = "かな is casual self-questioning; でしょうか is polite outward inquiry.",
            memoryTip = "Add でしょうか instead of ですか to sound immediately refined!",
            exercise = exercise("「すみません、駅まで歩いて何分ぐらい（＿＿＿）でしょうか。」",
                listOf("かかる", "かかります", "かかって", "かかった"), 0,
                mt("Plain dictionary form goes before でしょうか.", "صيغة القاموس البسيطة تسبق でしょうか.", "Forme neutre devant でしょうか.", "Neutralform vor でしょうか.", "Forma neutra ante でしょうか.", "でしょうか前接简体。")),
            prerequisites = listOf("g_n4_032", "g_n5_008"),
            relatedIds = listOf("g_n4_032", "g_n4_042")
        ),
        lesson(
            id = "g_n4_055", orderIndex = 55, level = JlptLevel.N4,
            name = "〜間 / 〜間に (During / While)", structure = "N の / V-ている / V-ない + 間(に)",
            formation = "間 (no に) = throughout the whole span; 間に (with に) = at one point within the span",
            topic = "Time Clauses",
            meaning = mt("while; during (all along vs. at one point)", "طوال فترة / خلال فترة (في لحظة منها)", "pendant toute la durée / au cours de", "während (gesamt / einmalig)", "mientras / durante", "在……期间（一直 / 在某刻）"),
            explanation = mt(
                "Crucial distinction: 〜間 (without に) pairs with a continuous action spanning the entire period. 〜間に (with に) marks a single event occurring sometime inside that window.",
                "فرق جوهري: 間 (دون に) لحدث مستمر طوال المدة، و間に (مع に) لحدث يقع في لحظة واحدة داخل المدة.",
                "間 = toute la durée ; 間に = à un moment précis pendant.",
                "間 = gesamte Dauer; 間に = irgendwann währenddessen.",
                "間 = todo el lapso; 間に = en un momento dentro del lapso.",
                "核心区别：間表示整个期间都在持续，間に表示在该期间的某一刻发生一次。"
            ),
            politeForm = "夏休みの間、ずっと泳いでいました。", casualForm = "留守の間に荷物が届いた。",
            positiveForm = "Nの / V-ている + 間（に）", negativeForm = "V-ない間に (before/while not)",
            conjugations = listOf(
                conj("Entire period (間)", "母が寝ている間、本を読んだ", "昼休みの間、話していた"),
                conj("Single moment (間に)", "母が寝ている間に、出かけた", "昼休みの間に、買いに行った")
            ),
            examples = listOf(
                ex("私がシャワーを浴びている間に、電話がありました。", "私[わたし]がシャワーを浴[あ]びている間[あいだ]に、電話[でんわ]がありました。",
                    mt("While I was taking a shower, there was a phone call.", "بينما كنت أستحم، وردني اتصال هاتفي.", "Pendant ma douche, on a appelé.", "Während ich duschte, rief jemand an.", "Mientras me duchaba, llamaron por teléfono.", "我洗澡期间来了一通电话。"),
                    "Watashi ga shawā o abite iru aida ni, denwa ga arimashita."),
                ex("夏休みの間、毎日ラジオ体操をしました。", "夏休[なつやす]みの間[あいだ]、毎日[まいにち]ラジオ体操[たいそう]をしました。",
                    mt("Throughout summer vacation, I did radio calisthenics every day.", "طوال عطلة الصيف مارست التمارين الصباحية كل يوم.", "Pendant tout l'été, j'ai fait de la gym.", "In den ganzen Ferien machte ich Morgengymnastik.", "Durante todo el verano hice ejercicio.", "整个暑假期间我每天都做广播体操。"),
                    "Natsuyasumi no aida, mainichi rajio taisō o shimashita.")
            ),
            usageSituations = mt("Storytelling, scheduling tasks during breaks, explaining missed calls.", "سرد القصص وتحديد أوقات الأحداث خلال العطل أو الاستراحات.", "Raconter des événements simultanés.", "Gleichzeitige Abläufe schildern.", "Narrar hechos simultáneos.", "叙述同时发生的事件或趁空闲办事。"),
            commonMistakes = "Don't add に when the main verb spans the whole duration (×寝ている間にずっと本を読んだ).",
            exceptions = "With Nouns, always connect via の: 休みの間 / 会議の間に.",
            similarPatterns = listOf("〜ながら", "〜中（ちゅう）"),
            detailedComparison = "ながら requires the same subject for both actions; 間/間に allows two different subjects!",
            memoryTip = "Add に to pinpoint a single moment inside 間!",
            exercise = exercise("「赤ちゃんが寝ている（＿＿＿）、急いで掃除をしました。」",
                listOf("間に", "間", "ながら", "まで"), 0,
                mt("Because two subjects (baby & I) act and cleaning happens within sleep time, use 間に.", "وجود فاعلين مختلفين وحدوث التنظيف خلال النوم يتطلب 間に.", "Deux sujets et action ponctuelle → 間に.", "Zwei Subjekte während eines Zeitraums → 間に.", "Dos sujetos dentro de un lapso → 間に.", "不同主语且在期间内完成→間に。")),
            prerequisites = listOf("g_n4_008", "g_n5_032"),
            relatedIds = listOf("g_n4_047", "g_n4_008")
        ),
        lesson(
            id = "g_n4_056", orderIndex = 56, level = JlptLevel.N4,
            name = "〜ことだ (Advice / What One Should Do)", structure = "Verb-dict / Verb-ない + ことだ",
            formation = "Plain V-る (do!) / V-ない (don't!) + ことだ",
            topic = "Commands & Advice",
            meaning = mt("should; the best thing is to ~", "ينبغي؛ الأفضل أن", "il faut / le mieux est de", "man sollte / am besten", "conviene / lo mejor es", "应该；最好是……"),
            explanation = mt(
                "Used to give general, wise advice or explain the key rule for achieving a goal (like improving Japanese or staying healthy).",
                "تُستخدم لتقديم نصيحة عامة أو قاعدة ذهبية لتحقيق هدف ما (مثل إتقان اللغة أو الحفاظ على الصحة).",
                "Donne un conseil général ou une règle clé.",
                "Gibt einen allgemeinen Ratschlag oder Tipp.",
                "Da un consejo general o clave.",
                "用于给出一般性建议或达成目标的关键做法。"
            ),
            politeForm = "毎日少しずつ練習することです。", casualForm = "無理をしないことだ。",
            positiveForm = "V-る + ことだ", negativeForm = "V-ない + ことだ",
            conjugations = listOf(
                conj("Advice (do)", "よく復習することです", "声に出して読むことだ"),
                conj("Advice (don't)", "あきらめないことです", "夜更かししないことだ")
            ),
            examples = listOf(
                ex("日本語が上手になりたければ、毎日話すことです。", "日本語[にほんご]が上手[じょうず]になりたければ、毎日[まいにち]話[はな]すことです。",
                    mt("If you want to become good at Japanese, you should speak every day.", "إذا أردت إتقان اليابانية فعليك التحدث يومياً.", "Pour progresser en japonais, il faut parler chaque jour.", "Um gut Japanisch zu lernen, sollte man täglich sprechen.", "Si quieres mejorar, habla japonés cada día.", "如果想学好日语，就应该每天开口说。"),
                    "Nihongo ga jōzu ni naritakereba, mainichi hanasu koto desu."),
                ex("風邪をひいた時は、ゆっくり休むことですね。", "風邪[かぜ]をひいた時[とき]は、ゆっくり休[やす]むことですね。",
                    mt("When you catch a cold, the best thing is to rest well.", "عند الإصابة بالبرد، الأفضل أن ترتاح جيداً.", "En cas de rhume, le mieux est de bien se reposer.", "Bei Erkältung ruht man sich am besten aus.", "Con resfriado, lo mejor es descansar.", "感冒的时候，最好好好休息。"),
                    "Kaze o hiita toki wa, yukkuri yasumu koto desu ne.")
            ),
            usageSituations = mt("Giving study advice, health tips, and sharing life principles.", "تقديم نصائح الدراسة والصحة ومبادئ الحياة.", "Conseils d'étude et de santé.", "Lern- und Gesundheitstipps.", "Consejos de estudio y salud.", "提供学习建议、健康贴士和经验之谈。"),
            commonMistakes = "Don't confuse with 〜たことがある (experience) or 〜ことができる (ability).",
            exceptions = "At the end of written rules, こと alone works like an official bullet point (e.g., 遅刻しないこと).",
            similarPatterns = listOf("〜たほうがいい", "〜なさい"),
            detailedComparison = "〜たほうがいい fits a specific situation right now; 〜ことだ states general timeless advice.",
            memoryTip = "Xする + ことだ = 'The key thing is to X!'",
            exercise = exercise("「健康のために大切なのは、夜（＿＿＿）ことです。」",
                listOf("遅くまで起きない", "遅くまで起きなかった", "遅くまで起きて", "遅くまで起き"), 0,
                mt("Use plain negative non-past (〜ない) before ことだ for advice.", "نستخدم النفي البسيط (〜ない) قبل ことだ للنصيحة.", "Forme ない devant ことだ.", "ない-Form vor ことだ.", "Forma ない ante ことだ.", "建议用简体否定ない＋ことだ。")),
            prerequisites = listOf("g_n4_005", "g_n4_015"),
            relatedIds = listOf("g_n4_005", "g_n4_049")
        ),
        lesson(
            id = "g_n4_057", orderIndex = 57, level = JlptLevel.N4,
            name = "〜てばかりいる (Always / Nothing But Doing)", structure = "Verb-て + ばかりいる",
            formation = "V-て + ばかりいる (noun form: N + ばかり)",
            topic = "Habits & Criticism",
            meaning = mt("does nothing but ~; always keeps ~ing", "لا يفعل شيئاً سوى ~؛ يفعل ~ باستمرار", "ne faire que... tout le temps", "immer nur ... tun", "no hacer más que...", "总是……；光顾着……"),
            explanation = mt(
                "Used to comment critically or exasperatedly that someone repeats one action excessively (playing games all day, complaining, forgetting things).",
                "تُستخدم للانتقاد أو التذمر من تكرار شخص لفعل معين بشكل مفرط طوال الوقت.",
                "Critique quelqu'un qui répète sans cesse la même action.",
                "Kritisiert übermäßiges Wiederholen einer Tätigkeit.",
                "Critica hacer lo mismo en exceso.",
                "用于带有抱怨或批评语气地表示某人总是反复做同一件事。"
            ),
            politeForm = "兄はゲームをしてばかりいます。", casualForm = "スマホを見てばかりいないで！",
            positiveForm = "V-てばかりいる", negativeForm = "V-てばかりいないで (stop always ~ing!)",
            conjugations = listOf(
                conj("Complaint", "遊んでばかりいる", "文句を言ってばかりいる"),
                conj("Request to stop", "食べてばかりいないで", "寝てばかりいないで")
            ),
            examples = listOf(
                ex("弟は勉強しないで、テレビを見てばかりいます。", "弟[おとうと]は勉強[べんきょう]しないで、テレビを見[み]てばかりいます。",
                    mt("My brother doesn't study; he just watches TV all the time.", "أخي لا يدرس، بل يشاهد التلفاز طوال الوقت.", "Mon frère ne fait que regarder la télé.", "Mein Bruder sieht immer nur fern.", "Mi hermano solo ve la tele.", "弟弟不学习，光顾着看电视。"),
                    "Otōto wa benkyō shinaide, terebi o mite bakari imasu."),
                ex("お菓子を食べてばかりいると、歯が悪くなりますよ。", "お菓子[かし]を食[た]べてばかりいると、歯[は]が悪[わる]くなりますよ。",
                    mt("If you do nothing but eat sweets, your teeth will get bad.", "إذا كنت تأكل الحلوى طوال الوقت فستتضرر أسنانك.", "Si tu manges sans cesse des bonbons, gare aux caries.", "Ständig Süßes essen schadet den Zähnen.", "Si solo comes dulces, te dañará los dientes.", "光吃零食的话，牙齿会变坏哦。"),
                    "Okashi o tabete bakari iru to, ha ga waruku narimasu yo.")
            ),
            usageSituations = mt("Mild complaints about habits, screen time, diet, or laziness.", "عتاب لطيف حول العادات السيئة والهاتف والأكل.", "Reproches légers sur les habitudes.", "Kritik an schlechten Gewohnheiten.", "Quejas sobre hábitos.", "温和地抱怨坏习惯、沉迷手机或饮食。"),
            commonMistakes = "Don't confuse V-たばかり (just did!) with V-てばかりいる (does nothing but!).",
            exceptions = "In casual speech, pronounced 〜てばっかりいる.",
            similarPatterns = listOf("〜たばかり"),
            detailedComparison = "V-たばかり = timing (recent past); V-てばかりいる = excessive habit.",
            memoryTip = "て + ばかり = stuck in a loop doing ONLY that verb!",
            exercise = exercise("「一日中、携帯を（＿＿＿）ばかりいます。」",
                listOf("いじって", "いじった", "いじる", "いじり"), 0,
                mt("Always pair ばかりいる with the て-form.", "تُقرن ばかりいる بصيغة て دائماً.", "Forme て avec ばかりいる.", "て-Form mit ばかりいる.", "Forma て con ばかりいる.", "ばかりいる前必须用て形。")),
            prerequisites = listOf("g_n4_041", "g_n5_017"),
            relatedIds = listOf("g_n4_041", "g_n5_017")
        ),
        lesson(
            id = "g_n4_058", orderIndex = 58, level = JlptLevel.N4,
            name = "〜尊敬語 (Honorific Basics: お〜になる・いらっしゃる)", structure = "お + V-ます stem + になる / Special honorific verbs",
            formation = "Respectful verbs elevating the OTHER person's actions (never your own!)",
            topic = "Keigo (Honorifics)",
            meaning = mt("honorific speech raising the listener/subject", "لغة التبجيل لرفع شأن المخاطب أو الشخص المعني", "langage honorifique (élever l'interlocuteur)", "Respektsprache für andere", "lenguaje honorífico", "尊敬语（抬高对方或他人的行为）"),
            explanation = mt(
                "Used exclusively for actions of teachers, bosses, clients, and honored guests. Regular pattern: お + V-ます stem + になります (e.g. お読みになります). Plus core irregulars: 行く/来る/いる → いらっしゃる, 食べる/飲む → 召し上がる, 言う → おっしゃる, 見る → ご覧になる, する → なさる.",
                "تُستخدم حصراً لأفعال الأساتذة والمديرين والضيوف. الصيغة القياسية: お + جذع ます + になります، بالإضافة إلى أفعال خاصة مثل いらっしゃる و召し上がる وおっしゃる.",
                "Élève les actions d'un supérieur ou d'un client.",
                "Hebt Handlungen von Vorgesetzten oder Kunden hervor.",
                "Eleva las acciones de clientes o superiores.",
                "专门用于抬高老师、上司、客人等对方的动作。"
            ),
            politeForm = "先生はもうお帰りになりました。", casualForm = "(Not used casually)",
            positiveForm = "お + V-stem + になります", negativeForm = "お + V-stem + になりません",
            conjugations = listOf(
                conj("行く/来る/いる", "いらっしゃいます", "—"),
                conj("食べる/飲む", "召し上がります", "—"),
                conj("言う / 見る / する", "おっしゃいます / ご覧になります / なさいます", "—")
            ),
            examples = listOf(
                ex("社長は今、会議室にいらっしゃいます。", "社長[しゃちょう]は今[いま]、会議室[かいぎしつ]にいらっしゃいます。",
                    mt("The company president is in the conference room right now.", "رئيس الشركة موجود الآن في قاعة الاجتماعات.", "Le président est actuellement en salle de réunion.", "Der Geschäftsführer ist jetzt im Besprechungsraum.", "El presidente está ahora en la sala de reuniones.", "社长现在在会议室里。"),
                    "Shachō wa ima, kaigishitsu ni irasshaimasu."),
                ex("どうぞ温かいうちに召し上がってください。", "どうぞ温[あたた]かいうちに召[め]し上[あ]がってください。",
                    mt("Please go ahead and enjoy it while it's warm.", "تفضل بتناوله بينما هو دافئ.", "Dégustez-le pendant qu'il est chaud.", "Bitte genießen Sie es, solange es warm ist.", "Disfrútelo mientras esté caliente.", "请趁热享用。"),
                    "Dōzo atatakai uchi ni meshiagatte kudasai.")
            ),
            usageSituations = mt("Customer service, emails to teachers/bosses, formal greetings.", "خدمة العملاء ومراسلة الأساتذة والمديرين والترحيب الرسمي.", "Service client et milieu professionnel.", "Kundenkontakt und Beruf.", "Atención al cliente y oficina.", "客户接待、联系老师上司及正式问候。"),
            commonMistakes = "NEVER use honorifics for yourself or your own family when speaking to outsiders (*私は召し上がります is wrong!).",
            exceptions = "Passive form (お書きになる / 書かれる) is also a lighter honorific option.",
            similarPatterns = listOf("〜謙譲語 (Humble Basics)", "〜丁寧語・美化語"),
            detailedComparison = "尊敬語 raises THEM up; 謙譲語 lowers YOURSELF down.",
            memoryTip = "Keep an arrow UP for them: お + stem + になる!",
            exercise = exercise("「課長は何時ごろ（＿＿＿）ますか。」",
                listOf("いらっしゃい", "まいり", "いただき", "いたし"), 0,
                mt("When asking when the manager will come/arrive, use honorific いらっしゃいます.", "نستخدم صيغة التبجيل いらっしゃいます للسؤال عن المدير.", "Honorifique pour un supérieur → いらっしゃいます.", "Respektsprache für den Chef → いらっしゃいます.", "Honorífico para el jefe → いらっしゃいます.", "询问上司的动作用尊敬语いらっしゃいます。")),
            prerequisites = listOf("g_n4_021", "g_n4_042"),
            relatedIds = listOf("g_n4_059", "g_n4_060")
        ),
        lesson(
            id = "g_n4_059", orderIndex = 59, level = JlptLevel.N4,
            name = "〜謙譲語 (Humble Basics: お〜する・伺う)", structure = "お + V-ます stem + する / Special humble verbs",
            formation = "Humble verbs lowering YOUR OWN actions (or your in-group) toward someone respected",
            topic = "Keigo (Honorifics)",
            meaning = mt("humble speech lowering one's own action out of respect", "لغة التواضع لخفض شأن فعلك احتراماً للمخاطب", "langage humble (s'abaisser par respect)", "Bescheidenheitssprache für eigene Handlungen", "lenguaje humilde", "谦让语（谦称自己一方的行为以表敬意）"),
            explanation = mt(
                "Used for YOUR actions that affect a teacher, boss, or customer. Pattern: お + V-ます stem + します / いたします. Core irregulars: 行く/来る → 参る (まいる), 言う → 申す (もうす), 食べる/飲む/もらう → いただく, 聞く/尋ねる/訪問する → 伺う (うかがう), する → いたす.",
                "تُستخدم لأفعالك أنت عند مخاطبة معلم أو عميل أو مدير: お + جذع ます + します/いたします، مع أفعال التواضع الخاصة مثل 参る و申す وいただく و伺う.",
                "Abaisse poliment vos propres actions envers autrui.",
                "Macht eigene Handlungen gegenüber Respektpersonen bescheiden.",
                "Humilla cortésmente la propia acción.",
                "用于涉及对方时谦称自己或己方的动作。"
            ),
            politeForm = "明日、お宅に伺います。", casualForm = "(Not used casually)",
            positiveForm = "お + V-stem + します / いたします", negativeForm = "お + V-stem + いたしません",
            conjugations = listOf(
                conj("行く / 来る / いる", "参ります / おります", "—"),
                conj("言う / する / 訪問・聞く", "申します / いたします / 伺います", "—")
            ),
            examples = listOf(
                ex("お荷物をお持ちしましょうか。", "お荷物[にもつ]をお持[も]ちしましょうか。",
                    mt("Shall I carry your luggage for you?", "هل أحمل عنك أمتعتك؟", "Puis-je porter vos bagages ?", "Darf ich Ihr Gepäck tragen?", "¿Le llevo su equipaje?", "我来帮您拿行李吧？"),
                    "Onimotsu o omochi shimashō ka."),
                ex("私は田中と申します。よろしくお願いいたします。", "私[わたし]は田中[たなか]と申[もう]します。よろしくお願[ねが]いいたします。",
                    mt("My name is Tanaka. Pleased to meet you.", "اسمي تاناكا. تشرفت بمعرفتك.", "Je m'appelle Tanaka. Enchanté.", "Mein Name ist Tanaka. Sehr erfreut.", "Me llamo Tanaka. Mucho gusto.", "我叫田中，请多关照。"),
                    "Watashi wa Tanaka to mōshimasu. Yoroshiku onegai itashimasu.")
            ),
            usageSituations = mt("Self-introductions in business, offering help, writing formal emails.", "تقديم النفس رسمياً وعرض المساعدة ومراسلة العمل.", "Présentations pro et aide aux clients.", "Vorstellung im Beruf und Service.", "Presentaciones formales.", "商务自我介绍、主动帮忙及正式邮件。"),
            commonMistakes = "Never use humble verbs (参る・伺う・申す) to describe your boss's or client's actions!",
            exceptions = "For Sino-Japanese する nouns, use ご + Noun + します (ご連絡します, ご案内いたします).",
            similarPatterns = listOf("〜尊敬語", "〜丁寧語・美化語"),
            detailedComparison = "お＋stem＋になる (THEM) vs お＋stem＋する (ME for THEM).",
            memoryTip = "Keep an arrow DOWN for yourself: お + stem + する / いたす!",
            exercise = exercise("「私が駅まで（＿＿＿）いたします。」",
                listOf("ご案内", "お帰り", "召し上がり", "ご覧"), 0,
                mt("ご + する-noun + いたします is the humble way to offer guiding.", "ご + اسم + いたします هي صيغة التواضع لعرض الإرشاد.", "Forme humble : ご案内いたします.", "Bescheidenheitsform: ご案内いたします.", "Forma humilde: ご案内いたします.", "谦让语：ご案内いたします。")),
            prerequisites = listOf("g_n4_058"),
            relatedIds = listOf("g_n4_058", "g_n4_060")
        ),
        lesson(
            id = "g_n4_060", orderIndex = 60, level = JlptLevel.N4,
            name = "〜丁寧語・美化語 (Polite Prefixes お〜 / ご〜 & ございます)", structure = "お + Japanese-origin noun / ご + Sino-Japanese noun; です → でございます",
            formation = "お for kunyomi nouns (お金, お茶, お仕事); ご for onyomi compound nouns (ご飯 exception, ご家族, ご住所, ご予約)",
            topic = "Keigo (Honorifics)",
            meaning = mt("polite prefixes & refined copula", "بادئات الأدب والتجميل (お / ご) وصيغة ございます", "préfixes polis お/ご et ございます", "Höflichkeitspräfixe お/ご & ございます", "prefijos corteses お/ご y ございます", "礼貌/美化前缀お/ご及ございます"),
            explanation = mt(
                "Adds elegance and courtesy to everyday nouns without referring to a specific hierarchy. Generally, お attaches to native Japanese words (お茶, お水, お名前) and ご attaches to kanji compound (漢語) words (ご案内, ご家族, ご連絡).",
                "تضيف أناقة واحتراماً إلى الأسماء اليومية: お مع الكلمات اليابانية الأصلية وご مع الكلمات المركبة ذات القراءة الصينية غالباً.",
                "Ajoute de la politesse aux noms courants.",
                "Verleiht Alltagsnomen einen höflichen Ton.",
                "Añade elegancia y cortesía a sustantivos cotidianos.",
                "为日常名词增添礼貌与文雅感：和语词多用お，汉语词多用ご。"
            ),
            politeForm = "お名前とご住所をご記入ください。", casualForm = "名前と住所を書いて。",
            positiveForm = "〜でございます", negativeForm = "〜ではございません",
            conjugations = listOf(
                conj("お (Native / common)", "お茶・お金・お天気・お仕事", "お電話 (exception)"),
                conj("ご (Sino-Japanese)", "ご家族・ご旅行・ご予約・ご意見", "ご飯 (exception)")
            ),
            examples = listOf(
                ex("本日はご来店いただきありがとうございます。", "本日[ほんじつ]はご来店[らいてん]いただきありがとうございます。",
                    mt("Thank you very much for visiting our store today.", "شكراً جزيلاً لزيارتكم متجرنا اليوم.", "Merci beaucoup de votre visite aujourd'hui.", "Vielen Dank für Ihren heutigen Besuch.", "Muchas gracias por visitarnos hoy.", "非常感谢您今天光临本店。"),
                    "Honjitsu wa goraiten itadaki arigatō gozaimasu."),
                ex("こちらが本日のおすすめメニューでございます。", "こちらが本日[ほんじつ]のおすすめメニューでございます。",
                    mt("This is today's recommended menu.", "هذه هي قائمة الأطباق الموصى بها اليوم.", "Voici le menu recommandé du jour.", "Dies ist unser heutiges Empfehlungsmenü.", "Este es el menú recomendado de hoy.", "这是今天为您推荐的菜单。"),
                    "Kochira ga honjitsu no osusume menyū de gozaimasu.")
            ),
            usageSituations = mt("Shops, restaurants, announcements, hotels, and polite daily conversation.", "المتاجر والمطاعم والإعلانات والفنادق والمحادثة المهذبة.", "Magasins, hôtels, restaurants.", "Geschäfte, Hotels und Durchsagen.", "Tiendas, hoteles y anuncios.", "商店、餐厅、广播、酒店及日常礼貌用语。"),
            commonMistakes = "Memorize the common exceptions: お電話, お時間, お仕事, お天気 take お even though they are kanji compounds!",
            exceptions = "Never attach お/ご to katakana loanwords (except very rare おビール jokingly) or plain negative things.",
            similarPatterns = listOf("〜尊敬語", "〜謙譲語"),
            detailedComparison = "ございます is simply the ultra-polite cousin of あります and です (でございます).",
            memoryTip = "Native/short word → お; 2-kanji onyomi noun → ご!",
            exercise = exercise("「（＿＿＿）予約のお名前を確認いたします。」",
                listOf("ご", "お", "の", "は"), 0,
                mt("予約 (よやく) is a Sino-Japanese compound noun → ご予約.", "予約 اسم مركب (قراءة صينية) لذا يأخذ ご.", "予約 prend ご.", "予約 nimmt ご.", "予約 lleva ご.", "预约是汉语词，前缀用ご。")),
            prerequisites = listOf("g_n5_003", "g_n4_058"),
            relatedIds = listOf("g_n4_058", "g_n4_059")
        ),
        lesson(
            id = "g_n4_061", orderIndex = 61, level = JlptLevel.N4,
            name = "〜てもかまわない / 〜なくてもかまわない (Don't Mind If)", structure = "V-て / V-なく+て + もかまわない",
            formation = "Same conjugation as 〜てもいい, replacing いい with かまわない / かまいません",
            topic = "Permission & Concession",
            meaning = mt("it's fine if ~; I don't mind if ~", "لا بأس إن؛ لا أمانع أن", "peu importe si / cela ne me dérange pas", "es macht nichts, wenn", "no importa si / no me molesta", "……也没关系；不介意"),
            explanation = mt(
                "Slightly more polite or formal than 〜てもいい. Often used to grant permission generously ('You may leave early if you'd like') or express indifference.",
                "أكثر رسمية ولباقة قليلاً من 〜てもいい، وتُستخدم لمنح الإذن برحابة صدر أو إظهار عدم الممانعة.",
                "Plus formel que 〜てもいい pour donner une permission.",
                "Etwas formeller als 〜てもいい.",
                "Algo más formal que 〜てもいい.",
                "比〜てもいい更礼貌正式，用来大方许可或表示不介意。"
            ),
            politeForm = "お座りになってもかまいません。", casualForm = "遅くなってもかまわないよ。",
            positiveForm = "V-てもかまいません", negativeForm = "V-なくてもかまいません",
            conjugations = listOf(
                conj("Permission", "開けてもかまいません", "使ってもかまわない"),
                conj("Not required", "書かなくてもかまいません", "来なくてもかまわない")
            ),
            examples = listOf(
                ex("ペンがなければ、鉛筆で書いてもかまいません。", "ペンがなければ、鉛筆[えんぴつ]で書[か]いてもかまいません。",
                    mt("If you don't have a pen, it's fine to write in pencil.", "إن لم يكن معك قلم حبر، فلا بأس بالكتابة بقلم الرصاص.", "Sans stylo, vous pouvez écrire au crayon.", "Ohne Stift können Sie auch mit Bleistift schreiben.", "Si no tiene bolígrafo, puede escribir a lápiz.", "如果没有钢笔，用铅笔写也没关系。"),
                    "Pen ga nakereba, enpitsu de kaite mo kamaimasen."),
                ex("急いでいないので、明日送っていただいてもかまいません。", "急[いそ]いでいないので、明日[あした]送[おく]っていただいてもかまいません。",
                    mt("I'm not in a hurry, so it's totally fine if you send it tomorrow.", "لست مستعجلاً، لذا لا بأس إن أرسلته غداً.", "Rien ne presse, vous pouvez l'envoyer demain.", "Es eilt nicht, Sie können es morgen schicken.", "No hay prisa, puede enviarlo mañana.", "我不着急，明天发过来也没关系。"),
                    "Isoide inai node, ashita okutte itadaite mo kamaimasen.")
            ),
            usageSituations = mt("Polite flexibility in exams, office emails, and welcoming guests.", "إبداء المرونة المهذبة في الاختبارات والرسائل والضيافة.", "Flexibilité polie dans les mails et examens.", "Höfliche Erlaubnis im Büro.", "Permisos educados.", "考试、办公邮件及招待时礼貌表示都可以。"),
            commonMistakes = "Remember かまう means 'to mind/care', so かまわない (negative) means 'I don't mind' (= OK!).",
            exceptions = "Can also be used with な-adjectives/nouns via でも: 簡単でもかまいません.",
            similarPatterns = listOf("〜てもいい", "〜なくてもいい"),
            detailedComparison = "〜てもいい = standard everyday; 〜てもかまいません = gracious/professional.",
            memoryTip = "かまわない literally = 'it doesn't bother me'!",
            exercise = exercise("「名前は漢字でなく、ひらがなで（＿＿＿）もかまいません。」",
                listOf("書いて", "書く", "書いた", "書か"), 0,
                mt("Always use て-form before もかまいません.", "نستخدم صيغة て دائماً قبل もかまいません.", "Forme て devant もかまいません.", "て-Form vor もかまいません.", "Forma て ante もかまいません.", "もかまいません前接て形。")),
            prerequisites = listOf("g_n5_019", "g_n5_038"),
            relatedIds = listOf("g_n5_019", "g_n4_050")
        ),
        lesson(
            id = "g_n4_062", orderIndex = 62, level = JlptLevel.N4,
            name = "〜てはいけない vs 〜な (Negative Imperative / Prohibition)", structure = "Verb-dict + な",
            formation = "Dictionary form + な (plain abrupt 'Don't!')",
            topic = "Commands & Advice",
            meaning = mt("don't ~! (strong prohibition)", "لا تفعل ~! (نهي قوي ومباشر)", "ne fais pas ! (interdiction forte)", "tu das nicht! (starkes Verbot)", "¡no hagas eso! (prohibición)", "不许……！禁止……！"),
            explanation = mt(
                "The strongest direct negative command in Japanese. Common on strict warning signs (入るな Do Not Enter, 触るな Do Not Touch), sports cheers, or very close male/urgent speech. Contrast with polite 〜てはいけません / 〜ないでください.",
                "أقوى صيغة نهي مباشر في اليابانية، شائعة في لوحات التحذير الصارمة (ممنوع الدخول، لا تلمس) أو المواقف العاجلة.",
                "Interdiction très directe, courante sur les panneaux d'avertissement.",
                "Stärkstes Verbot, oft auf Warnschildern.",
                "Prohibición fuerte en señales de aviso.",
                "日语中最强烈的直接禁止形，常见于警示牌或紧急情况。"
            ),
            politeForm = "ここには入らないでください。", casualForm = "ここに入るな！",
            positiveForm = "V-る + な (prohibition)", negativeForm = "Always negative command",
            conjugations = listOf(
                conj("Signs", "走るな (No running)", "触るな (Do not touch)"),
                conj("Irregular", "するな (Don't do it)", "来るな (Don't come)")
            ),
            examples = listOf(
                ex("危ないから、線路の近くで遊ぶな。", "危[あぶ]ないから、線路[せんろ]の近[ちか]くで遊[あそ]ぶな。",
                    mt("It's dangerous, so don't play near the train tracks!", "خطير، لا تلعب قرب سكة الحديد!", "C'est dangereux, ne joue pas près des rails !", "Gefährlich! Spiel nicht an den Gleisen!", "¡Es peligroso, no juegues cerca de las vías!", "太危险了，别在铁轨附近玩！"),
                    "Abunai kara, senro no chikaku de asobu na."),
                ex("ドアに『押すな』と書いてありました。", "ドアに『押[お]すな』と書[か]いてありました。",
                    mt("It said 'Do not push' on the door.", "كان مكتوباً على الباب «لا تدفع».", "Il était écrit « Ne pas pousser » sur la porte.", "Auf der Tür stand „Nicht drücken“.", "En la puerta ponía 'No empujar'.", "门上写着“请勿推”。"),
                    "Doa ni 'osu na' to kaite arimashita.")
            ),
            usageSituations = mt("Warning signs, emergencies, coaches shouting advice, reading manga/novels.", "لوحات التحذير وحالات الطوارئ وتوجيهات المدربين وقراءة الروايات.", "Panneaux, urgences et récits.", "Warnschilder und Notfälle.", "Señales de peligro y urgencias.", "警示牌、紧急提醒及漫画小说对话。"),
            commonMistakes = "Don't confuse V-dict + な (strong prohibition: 行くな! Don't go!) with feminine sentence-ending particle な/なぁ (いいなぁ how nice).",
            exceptions = "For する, attach directly to dictionary form: するな (never *しな).",
            similarPatterns = listOf("〜なさい", "〜てはいけない"),
            detailedComparison = "〜ないでください (polite) < 〜ないで (casual) < 〜てはいけない (rule) < 〜な (strict/urgent warning).",
            memoryTip = "V-る + NA = 'NAw, don't do that!'",
            exercise = exercise("「危険！このボタンには絶対に（＿＿＿）な。」",
                listOf("触る", "触って", "触らない", "触れ"), 0,
                mt("Negative imperative attaches な directly to the plain dictionary form.", "النهي المباشر يضيف な مباشرة لصيغة القاموس.", "Forme du dictionnaire + な.", "Wörterbuchform + な.", "Forma diccionario + な.", "禁止形直接接在辞书形后。")),
            prerequisites = listOf("g_n5_020", "g_n4_049"),
            relatedIds = listOf("g_n4_049", "g_n5_020")
        ),
        lesson(
            id = "g_n4_063", orderIndex = 63, level = JlptLevel.N4,
            name = "〜のと同じ / 〜と違う (Same As / Different From)", structure = "N / V-plain + の + と同じだ / と違う",
            formation = "Noun + と同じ・と違う; or Verb/Adj clause + の + と同じ・と違う",
            topic = "Comparisons",
            meaning = mt("the same as ~; different from ~", "نفس ~؛ مختلف عن ~", "le même que / différent de", "genauso wie / anders als", "igual que / diferente de", "和……一样；和……不同"),
            explanation = mt(
                "Compares identity, opinion, or method directly using the particle と. To compare two clauses/verbs, wrap the clause in の (e.g., 私が買ったのと同じ).",
                "تقارن الهوية أو الطريقة أو الرأي مباشرة باستخدام الحرف と، وتستخدم の قبلها عند مقارنة الأفعال والجمل.",
                "Compare deux éléments ou actions avec と.",
                "Vergleicht Dinge oder Handlungen mit と.",
                "Compara cosas o acciones con と.",
                "用助词と直接对比异同；对比动作或从句时先用の将其名词化。"
            ),
            politeForm = "私の意見は田中さんと同じです。", casualForm = "思ったのと全然違う。",
            positiveForm = "N + と同じ / と違う", negativeForm = "〜と同じではない",
            conjugations = listOf(
                conj("Nouns", "昨日と同じ店", "写真と色が違う"),
                conj("Clauses", "聞いたのと違う", "買ったのと同じバッグ")
            ),
            examples = listOf(
                ex("これは写真で見たのと同じ色のコートです。", "これは写真[しゃしん]で見[み]たのと同[おな]じ色[いろ]のコートです。",
                    mt("This is a coat of the exact same color as the one I saw in the photo.", "هذا المعطف بنفس لون المعطف الذي رأيته في الصورة.", "C'est un manteau de la même couleur que sur la photo.", "Das ist die gleiche Mantelfarbe wie auf dem Foto.", "Este abrigo es del mismo color que el de la foto.", "这件外套的颜色和我在照片里看到的一模一样。"),
                    "Kore wa shashin de mita no to onaji iro no kōto desu."),
                ex("日本の夏は私の国と湿度が違います。", "日本[にほん]の夏[なつ]は私[わたし]の国[くに]と湿度[しつど]が違[ちが]います。",
                    mt("Japan's summer has different humidity from my country.", "صيف اليابان تختلف رطوبته عن بلدي.", "L'humidité de l'été japonais diffère de mon pays.", "Die Luftfeuchtigkeit im Sommer unterscheidet sich.", "La humedad del verano japonés es distinta.", "日本夏天的湿度和我的国家不同。"),
                    "Nihon no natsu wa watashi no kuni to shitsudo ga chigaimasu.")
            ),
            usageSituations = mt("Shopping comparisons, reviewing expectations vs reality, sharing cultural differences.", "المقارنة أثناء التسوق ومقارنة التوقعات بالواقع والفروقات الثقافية.", "Comparaisons et attentes.", "Vergleiche im Alltag und Kultur.", "Comparaciones culturales.", "购物对比、比较预期与现实及文化差异。"),
            commonMistakes = "Remember 同じ does NOT take な before a noun (*同じな車 -> ○同じ車).",
            exceptions = "同じ is an unusual pre-noun word: 同じ + Noun (no な), 同じです at the end.",
            similarPatterns = listOf("より / いちばん"),
            detailedComparison = "より compares degree (bigger/better); と同じ/と違う compares identity (same/different).",
            memoryTip = "同じ (no な before noun!) + と = exact match; 違う + と = mismatch!",
            exercise = exercise("「私が注文した（＿＿＿）と違う料理が来ました。」",
                listOf("の", "な", "に", "で"), 0,
                mt("Nominalize the clause 私が注文した with の before と違う.", "نحوّل الجملة 私が注文した إلى اسم بـ の قبل と違う.", "Nominalisez avec の devant と違う.", "Nominalisieren mit の vor と違う.", "Nominaliza con の ante と違う.", "动词从句后加の名词化再接と違う。")),
            prerequisites = listOf("g_n5_027", "g_n5_063"),
            relatedIds = listOf("g_n5_027", "g_n5_059")
        ),
        lesson(
            id = "g_n4_064", orderIndex = 64, level = JlptLevel.N4,
            name = "〜に合う / 〜に間に合う (Match / Be In Time For)", structure = "N + に合う / N + に間に合う / V-stem + 合う",
            formation = "N + に合う (suit/match/fit); N + に間に合う (make it in time); V-stem + 合う (do mutually)",
            topic = "Useful N4 Patterns",
            meaning = mt("to suit/match; to make it in time; to do ~ together/mutually", "يناسب/يلائم؛ يلحق بالموعد؛ يفعل بشكل متبادل", "convenir / arriver à temps / mutuellement", "passen / rechtzeitig schaffen / gegenseitig", "quedar bien / llegar a tiempo / mutuamente", "适合；赶得上；互相……"),
            explanation = mt(
                "One of Japanese's most versatile N4 verb clusters: に合う means 'suits/fits' (color, schedule, taste), に間に合う means 'be in time for' (train, deadline), and V-stem + 合う means 'do to each other' (助け合う help each other, 話し合う discuss together).",
                "من أكثر أفعال N4 مرونة: に合う تعني يلائم/يناسب، وに間に合う تعني يلحق بالموعد، وV-stem + 合う تعني الفعل المتبادل مثل 助け合う.",
                "Trois emplois essentiels de 合う : convenir, arriver à temps, agir ensemble.",
                "Drei zentrale Verwendungen von 合う.",
                "Tres usos clave de 合う.",
                "N4高频万能动词组合：适合、赶得上、互相……。"
            ),
            politeForm = "終電に間に合いました。", casualForm = "みんなで話し合おう。",
            positiveForm = "Nに間に合う / 助け合う", negativeForm = "Nに間に合わない",
            conjugations = listOf(
                conj("Fit / Time", "サイズが合う", "電車に間に合う"),
                conj("Mutual action", "助け合う (help each other)", "話し合う (discuss together)")
            ),
            examples = listOf(
                ex("急いだおかげで、最後の電車に間に合いました。", "急[いそ]いだおかげで、最後[さいご]の電車[でんしゃ]に間[ま]に合[あ]いました。",
                    mt("Thanks to hurrying, I made it in time for the last train.", "بفضل الاستعجال لحقتُ بالقطار الأخير.", "En me dépêchant, j'ai eu le dernier train.", "Weil ich mich beeilte, bekam ich den letzten Zug.", "Por darme prisa, alcancé el último tren.", "幸亏赶快跑了，赶上了末班电车。"),
                    "Isoida okage de, saigo no densha ni maniai mashita."),
                ex("問題があれば、お互いに話し合いましょう。", "問題[もんだい]があれば、お互[たが]いに話[はな]し合[あ]いましょう。",
                    mt("If there's a problem, let's talk it over with each other.", "إذا كانت هناك مشكلة، فلنتناقش بشأنها معاً.", "En cas de souci, discutons-en ensemble.", "Bei Problemen reden wir miteinander.", "Si hay un problema, hablémoslo juntos.", "如果有问题，我们互相商量一下吧。"),
                    "Mondai ga areba, otagai ni hanashiaimashō.")
            ),
            usageSituations = mt("Shopping for clothes, catching trains, teamwork, and meetings.", "التسوق واللحاق بالقطارات والعمل الجماعي والاجتماعات.", "Shopping, transports et travail d'équipe.", "Einkaufen, Zug erwischen, Teamarbeit.", "Compras, trenes y equipo.", "买衣服合身、赶车、团队互助与讨论。"),
            commonMistakes = "Remember 間に合う uses に (train に 間に合う), never を.",
            exceptions = "Mutual 〜合う pairs often take お互いに (mutually / each other).",
            similarPatterns = listOf("〜までに"),
            detailedComparison = "合う expresses coming together in harmony — sizes, schedules, or two people's actions.",
            memoryTip = "合 = fit together (time fits = 間に合う, people fit = 助け合う).",
            exercise = exercise("「渋滞で、約束の時間に（＿＿＿）ませんでした。」",
                listOf("間に合い", "似合い", "出し合い", "話し合い"), 0,
                mt("間に合う means 'to make it in time for a scheduled moment'.", "間に合う تعني الوصول في الوقت المناسب للموعد.", "間に合う = arriver à temps.", "間に合う = rechtzeitig schaffen.", "間に合う = llegar a tiempo.", "間に合う＝赶上约定时间。")),
            prerequisites = listOf("g_n4_034"),
            relatedIds = listOf("g_n4_034", "g_n4_055")
        ),
        lesson(
            id = "g_n4_065", orderIndex = 65, level = JlptLevel.N4,
            name = "〜という (Called / Named / That Says)", structure = "Noun / Clause + という + Noun",
            formation = "Name or explanation + という + category noun (人, 店, 映画, 意味, ニュース)",
            topic = "Nouns & Explanations",
            meaning = mt("called ~; named ~; saying that ~", "يُدعى ~؛ باسم ~؛ القائل إن ~", "appelé / nommé / disant que", "namens / genannt / dass", "llamado / que dice que", "叫做……；名为……；所谓……"),
            explanation = mt(
                "Links a specific name, title, quote, or definition directly to a noun. Super frequent in N4 reading & listening: さくらという花 (a flower called sakura), 日本へ行くという話 (the story that X is going to Japan), どういう意味 (what meaning?).",
                "تربط اسماً أو عنواناً أو اقتباساً أو تعريفاً باسم عام يليها: さくらという花 (زهرة تسمى ساكورا).",
                "Relie un nom propre, un titre ou une info à un nom général.",
                "Verbindet einen Namen oder eine Aussage mit einem Nomen.",
                "Une un nombre propio o frase a un sustantivo.",
                "将名称、标题、引述或解释与后面的名词连接起来，N4阅读听力高频词。"
            ),
            politeForm = "渋谷という駅で降りてください。", casualForm = "それはどういう意味？",
            positiveForm = "N / Clause + という + N", negativeForm = "〜という意味ではない",
            conjugations = listOf(
                conj("Naming", "『雪国』という小説", "佐藤さんという方"),
                conj("Content / Quote", "明日休みだというメール", "遅れるという連絡")
            ),
            examples = listOf(
                ex("駅の近くに『みどり』というおいしいラーメン屋があります。", "駅[えき]の近[ちか]くに『みどり』というおいしいラーメン屋[や]があります。",
                    mt("Near the station, there is a delicious ramen shop called 'Midori'.", "قرب المحطة يوجد مطعم رامن لذيذ يُدعى «ميدوري».", "Près de la gare, il y a un ramen appelé « Midori ».", "Nahe dem Bahnhof gibt es einen Ramenladen namens „Midori“.", "Cerca de la estación hay un ramen llamado 'Midori'.", "车站附近有一家叫“绿”的美味拉面店。"),
                    "Eki no chikaku ni 'Midori' to iu oishii rāmen-ya ga arimasu."),
                ex("電車が止まったというニュースを聞きました。", "電車[でんしゃ]が止[と]まったというニュースを聞[き]きました。",
                    mt("I heard the news that the train stopped.", "سمعت خبراً مفاده أن القطار توقف.", "J'ai appris que le train s'est arrêté.", "Ich hörte die Nachricht, dass der Zug steht.", "Oí la noticia de que el tren se detuvo.", "我听到了电车停运的消息。"),
                    "Densha ga tomatta to iu nyūsu o kikimashita.")
            ),
            usageSituations = mt("Introducing names/places, asking definitions (どういう意味), quoting news/emails.", "تعريف الأسماء والأماكن والسؤال عن المعاني ونقل الأخبار والرسائل.", "Présenter des noms, news et définitions.", "Namen, Bedeutungen und Nachrichten nennen.", "Presentar nombres y noticias.", "介绍人名地名、询问含义、转述新闻邮件内容。"),
            commonMistakes = "Even for nouns, never insert だ before という when naming something (×さくらだという花 -> ○さくらという花).",
            exceptions = "In casual speech, という often contracts to って (さくらって花, 行くって話).",
            similarPatterns = listOf("〜と言う"),
            detailedComparison = "〜と言う (kanji) reports speech verb 'said'; 〜という (kana) labels or defines the noun right after it.",
            memoryTip = "X + という + Y = 'a Y called / meaning X'!",
            exercise = exercise("「これは『ありがとう』（＿＿＿）意味の言葉です。」",
                listOf("という", "と言った", "のように", "らしい"), 0,
                mt("Use という to link a phrase directly to 意味 (meaning).", "نستخدم という لربط العبارة بكلمة 意味 (المعنى).", "という relie une phrase à 意味.", "という verbindet einen Ausdruck mit 意味.", "という une una frase a 意味.", "という将词语与意味连接起来。")),
            prerequisites = listOf("g_n4_013", "g_n4_012"),
            relatedIds = listOf("g_n4_013", "g_n4_051")
        )
    )
}
