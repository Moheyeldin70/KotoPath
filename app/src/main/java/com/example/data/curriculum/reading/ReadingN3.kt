package com.example.data.curriculum.reading

import com.example.domain.ComprehensionQuestion
import com.example.domain.JlptLevel
import com.example.domain.ReadingPassage
import com.example.domain.ReadingSentence
import com.example.domain.ReadingVocabToken

internal val readingN3Passages: List<ReadingPassage> = listOf(
    ReadingPassage(
        id = "r_n3_001", title = "小さな習慣の力", jlptLevel = JlptLevel.N3,
        difficulty = "Balanced", topic = "Self-Improvement", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("毎日十五分だけでも勉強に集中すると、大きな影響が生まれます。", "毎日[まいにち]十五分[じゅうごふん]だけでも勉強[べんきょう]に集中[しゅうちゅう]すると、大[おお]きな影響[えいきょう]が生[う]まれます。",
                rMt("Concentrating on study for even 15 minutes daily creates a big impact.", "التركيز على الدراسة ولو لـ 15 دقيقة يومياً يصنع أثراً كبيراً.", "15 minutes de concentration par jour ont un grand impact.", "Schon 15 Minuten tägliche Konzentration wirken stark.", "15 minutos diarios generan gran impacto.", "每天哪怕只专注学习15分钟，也会带来巨大影响。")),
            ReadingSentence("目的を明確にして、自分の進捗を確認しながら続けていきましょう。", "目的[もくてき]を明確[めいかく]にして、自分[じぶん]の進捗[しんちょく]を確認[かくにん]しながら続[つづ]けていきましょう。",
                rMt("Clarify your purpose and keep going while reviewing your progress.", "وضّح هدفك وواصل مع متابعة تقدمك.", "Clarifiez votre but et continuez en suivant vos progrès.", "Klären Sie Ihr Ziel und bleiben Sie dran.", "Aclara tu objetivo y sigue revisando tu avance.", "明确目标，一边确认进度一边坚持下去吧。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("集中", "しゅうちゅう", "concentration", "تركيز", linkedVocabId = "v_n3_005", linkedKanjiId = "k_n3_001"),
            ReadingVocabToken("影響", "えいきょう", "impact / influence", "تأثير", linkedVocabId = "v_n3_001"),
            ReadingVocabToken("目的", "もくてき", "purpose", "هدف", linkedVocabId = "v_n3_003", linkedKanjiId = "k_n4_002"),
            ReadingVocabToken("確認", "かくにん", "confirmation", "تأكيد / تحقق", linkedVocabId = "v_n3_002")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What daily habit does the passage recommend?", "ما العادة اليومية التي يوصي بها النص؟", "Quelle habitude quotidienne est conseillée ?", "Welche tägliche Gewohnheit wird empfohlen?", "¿Qué hábito diario recomienda?", "文章推荐了什么日常习惯？"),
                listOf("15 minutes of focused study", "6 hours of cramming", "Skipping review", "Memorizing random lists"), 0,
                rMt("毎日十五分だけでも集中する = focusing even 15 minutes every day.", "التركيز 15 دقيقة يومياً على الأقل.", "15 min de concentration quotidienne.", "15 Minuten täglicher Fokus.", "15 minutos diarios enfocados.", "每天至少专注15分钟。")
            ),
            ComprehensionQuestion(
                rMt("What should learners check while continuing?", "ما الذي ينبغي للمتعلم متابعته أثناء الاستمرار؟", "Que vérifier en continuant ?", "Was soll überprüft werden?", "¿Qué conviene revisar?", "坚持学习时应该确认什么？"),
                listOf("Their progress", "Other people's grades", "The weather", "Social media likes"), 0,
                rMt("自分の進捗を確認する = review one's own progress.", "متابعة تقدمك الشخصي.", "Suivre sa progression.", "Den eigenen Fortschritt prüfen.", "Revisar el propio progreso.", "确认自己的学习进度。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_002", title = "職場からのメール", jlptLevel = JlptLevel.N3,
        difficulty = "Balanced", topic = "Business · Email", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("お疲れ様です。来週の火曜日に予定していた会議の日程を変更させてください。", "お疲[つか]れ様[さま]です。来週[らいしゅう]の火曜日[かようび]に予定[よてい]していた会議[かいぎ]の日程[にってい]を変更[へんこう]させてください。",
                rMt("Thank you for your hard work. Please let me reschedule the meeting planned for next Tuesday.", "شكراً لجهودكم. أرجو السماح بتغيير موعد الاجتماع المقرر الثلاثاء القادم.", "Bonjour. Je dois reporter la réunion prévue mardi prochain.", "Bitte erlauben Sie, das Meeting am Dienstag zu verschieben.", "Por favor permítame reprogramar la reunión del martes.", "辛苦了，请允许我调整原定于下周二的会议日程。")),
            ReadingSentence("新しい日程は木曜日の午後二時からを予定しております。", "新[あたら]しい日程[にってい]は木曜日[もくようび]の午後二時[ごごにじ]からを予定[よてい]しております。",
                rMt("The new time is scheduled for Thursday starting at 2 PM.", "الموعد الجديد مقرر يوم الخميس الساعة الثانية بعد الظهر.", "Le nouvel horaire est prévu jeudi à 14h.", "Neuer Termin ist Donnerstag um 14 Uhr.", "La nueva fecha es el jueves a las 2 PM.", "新的时间暂定为周四下午两点开始。")),
            ReadingSentence("ご都合が合わない場合は、今週中にご連絡いただけますと幸いです。", "ご都合[つごう]が合[あ]わない場合[ばあい]は、今週中[こんしゅうちゅう]にご連絡[れんらく]いただけますと幸[さいわ]いです。",
                rMt("If that doesn't suit your schedule, I'd appreciate it if you could contact me within this week.", "إن لم يناسبكم الموعد، أسعد بتواصلكم قبل نهاية هذا الأسبوع.", "Si cela ne convient pas, merci de me prévenir cette semaine.", "Falls es nicht passt, melden Sie sich bitte diese Woche.", "Si no le conviene, avíseme esta semana.", "如时间不便，还请在本周内联系我。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("日程", "にってい", "schedule", "جدول زمني / موعد"),
            ReadingVocabToken("変更", "へんこう", "change / modification", "تغيير / تعديل"),
            ReadingVocabToken("都合", "つごう", "convenience / schedule", "ملاءمة الموعد"),
            ReadingVocabToken("幸いです", "さいわいです", "I would be grateful", "سأكون ممتناً")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What is the new proposed meeting time?", "ما الموعد الجديد المقترح للاجتماع؟", "Quel est le nouvel horaire ?", "Wann ist der neue Termin?", "¿Cuál es el nuevo horario?", "新的会议时间是什么时候？"),
                listOf("Tuesday 2 PM", "Wednesday morning", "Thursday 2 PM", "Friday 4 PM"), 2,
                rMt("木曜日の午後二時から = Thursday from 2 PM.", "الخميس الثانية ظهراً.", "Jeudi à 14h.", "Donnerstag 14 Uhr.", "Jueves a las 2.", "周四下午两点起。")
            ),
            ComprehensionQuestion(
                rMt("By when should people reply if unavailable?", "متى ينبغي الرد إن لم يناسب الموعد؟", "Avant quand répondre ?", "Bis wann antworten?", "¿Cuándo responder?", "如果时间不合适，最晚什么时候回复？"),
                listOf("Tomorrow morning", "Within this week", "Next Thursday", "At the meeting"), 1,
                rMt("今週中に = within this week.", "خلال هذا الأسبوع.", "Cette semaine.", "Diese Woche.", "Esta semana.", "在本周内。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_003", title = "台風と防災のお知らせ", jlptLevel = JlptLevel.N3,
        difficulty = "Balanced", topic = "Listening · Weather Alert", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("今夜から明日にかけて、非常に強い台風が近づく見込みです。", "今夜[こんや]から明日[あした]にかけて、非常[ひじょう]に強[つよ]い台風[たいふう]が近[ちか]づく見込[みこ]みです。",
                rMt("From tonight into tomorrow, a very strong typhoon is expected to approach.", "من الليلة وحتى الغد، يُتوقّع اقتراب إعصار قوي جداً.", "Un très fort typhon est attendu entre ce soir et demain.", "Ein sehr starker Taifun nähert sich bis morgen.", "Se acerca un tifón muy fuerte esta noche.", "预计从今晚到明天，非常强烈的台风将接近。")),
            ReadingSentence("停電に備えて、懐中電灯や飲み水を確認しておいてください。", "停電[ていでん]に備[そな]えて、懐中電灯[かいちゅうでんとう]や飲[の]み水[みず]を確認[かくにん]しておいてください。",
                rMt("To prepare for power outages, please check your flashlights and drinking water in advance.", "استعداداً لانقطاع الكهرباء، تحقّق من المصابيح ومياه الشرب مسبقاً.", "Vérifiez lampes de poche et eau potable en cas de panne.", "Prüfen Sie Taschenlampen und Trinkwasser für einen Stromausfall.", "Revisa linternas y agua potable por posibles cortes.", "为防停电，请提前检查手电筒和饮用水。")),
            ReadingSentence("風が強くなってからは、不要な外出を控えるようお願いします。", "風[かぜ]が強[つよ]くなってからは、不要[ふよう]な外出[がいしゅつ]を控[ひか]えるようお願[ねが]いします。",
                rMt("Once the winds grow strong, please refrain from unnecessary outings.", "بعد اشتداد الرياح يرجى الامتناع عن الخروج غير الضروري.", "Évitez les sorties inutiles quand le vent se renforce.", "Vermeiden Sie unnötige Wege bei starkem Wind.", "Evite salidas innecesarias cuando arrecie el viento.", "风力增强后，请尽量避免不必要的外出。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("台風", "たいふう", "typhoon", "إعصار"),
            ReadingVocabToken("見込み", "みこみ", "forecast / expectation", "توقّع"),
            ReadingVocabToken("停電", "ていでん", "power outage", "انقطاع الكهرباء"),
            ReadingVocabToken("控える", "ひかえる", "to refrain from", "يمتنع عن")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Why should residents check flashlights and water?", "لماذا يُنصح بفحص المصابيح والمياه؟", "Pourquoi vérifier lampes et eau ?", "Warum Taschenlampe und Wasser prüfen?", "¿Por qué revisar linternas y agua?", "为什么提醒检查手电筒和饮用水？"),
                listOf("For a camping trip", "In case of power outages", "For cleaning", "For a festival"), 1,
                rMt("停電に備えて = preparing for power outages.", "استعداداً لانقطاع الكهرباء.", "En cas de coupure.", "Für Stromausfall.", "Por cortes de luz.", "为停电做准备。")
            ),
            ComprehensionQuestion(
                rMt("What should people avoid when winds pick up?", "ما الذي ينبغي تجنبه عند اشتداد الرياح؟", "Que faut-il éviter ?", "Was soll vermieden werden?", "¿Qué evitar?", "风变强后应避免什么？"),
                listOf("Drinking water", "Watching news", "Unnecessary outings", "Staying indoors"), 2,
                rMt("不要な外出を控える = avoid unnecessary going out.", "تجنّب الخروج غير الضروري.", "Éviter les sorties inutiles.", "Unnötiges Ausgehen meiden.", "Evitar salir sin necesidad.", "避免不必要的外出。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_004", title = "シェアハウスのルール", jlptLevel = JlptLevel.N3,
        difficulty = "Balanced", topic = "Society · Notice", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("夜十一時以降は、ほかの入居者の迷惑にならないよう静かにしてください。", "夜十一時以降[よるじゅういちじいこう]は、ほかの入居者[にゅうきょしゃ]の迷惑[めいわく]にならないよう静[しず]かにしてください。",
                rMt("After 11 PM, please keep quiet so as not to bother other residents.", "بعد الساعة الحادية عشرة ليلاً يرجى الهدوء كي لا نزعج بقية السكان.", "Après 23h, merci de respecter le calme pour les voisins.", "Nach 23 Uhr bitte leise sein.", "Después de las 11 PM guarde silencio.", "晚上十一点以后请保持安静，以免打扰其他住户。")),
            ReadingSentence("キッチンを使ったあとは、食器を洗って元の場所に戻しましょう。", "キッチンを使[つか]ったあとは、食器[しょっき]を洗[あら]って元[もと]の場所[ばしょ]に戻[もど]しましょう。",
                rMt("After using the kitchen, wash the dishes and put them back where they belong.", "بعد استخدام المطبخ اغسل الأواني وأعدها إلى مكانها.", "Après la cuisine, lavez et rangez la vaisselle.", "Nach dem Kochen bitte Geschirr spülen und wegräumen.", "Tras usar la cocina, lava y guarda los platos.", "使用厨房后请洗好餐具并放回原处。")),
            ReadingSentence("ゴミは分別ルールに従って、決まった曜日に出してください。", "ゴミは分別[ぶんべつ]ルールに従[したが]って、決[き]まった曜日[ようび]に出[だ]してください。",
                rMt("Sort the trash according to the separation rules and put it out on designated days.", "افرز النفايات حسب القواعد وأخرجها في الأيام المحددة.", "Triez les déchets et sortez-les les jours prévus.", "Trennen Sie den Müll nach den Regeln.", "Separa la basura y sácala el día asignado.", "请按分类规定在指定日期投放垃圾。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("入居者", "にゅうきょしゃ", "resident / tenant", "ساكن / مستأجر"),
            ReadingVocabToken("迷惑", "めいわく", "nuisance / bother", "إزعاج"),
            ReadingVocabToken("分別", "ぶんべつ", "sorting (trash)", "فرز (النفايات)"),
            ReadingVocabToken("従う", "したがう", "to follow / obey", "يتّبع / يلتزم")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("When do quiet hours begin?", "متى يبدأ وقت الهدوء؟", "Quand commence le calme ?", "Wann beginnt die Nachtruhe?", "¿Cuándo inicia el silencio?", "几点开始需要保持安静？"),
                listOf("9 PM", "10 PM", "11 PM", "Midnight"), 2,
                rMt("夜十一時以降は = from 11 PM onward.", "بعد الساعة 11 ليلاً.", "À partir de 23h.", "Ab 23 Uhr.", "Desde las 11 PM.", "晚上十一点起。")
            ),
            ComprehensionQuestion(
                rMt("What must residents do with trash?", "ماذا يجب على السكان فعله بالنفايات؟", "Que faire des déchets ?", "Was tun mit dem Müll?", "¿Qué hacer con la basura?", "住户应该怎么处理垃圾？"),
                listOf("Leave it in the hall", "Sort and put out on set days", "Throw all together daily", "Keep inside bedrooms"), 1,
                rMt("分別ルールに従って決まった曜日に出す.", "فرزها وإخراجها في الأيام المحددة.", "Trier et sortir aux jours prévus.", "Trennen und planmäßig rausbringen.", "Separar y sacar en días fijados.", "按规定分类并在指定日期投放。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_005", title = "日本のお茶文化", jlptLevel = JlptLevel.N3,
        difficulty = "Balanced", topic = "Culture · Essay", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("日本では、季節や場面に合わせていろいろなお茶が楽しまれています。", "日本[にほん]では、季節[きせつ]や場面[ばめん]に合[あ]わせていろいろなお茶[ちゃ]が楽[たの]しまれています。",
                rMt("In Japan, various teas are enjoyed according to the season and occasion.", "في اليابان يُستمتع بأنواع مختلفة من الشاي حسب الفصل والمناسبة.", "Au Japon, on savoure divers thés selon la saison.", "In Japan genießt man verschiedene Tees je nach Jahreszeit.", "En Japón se disfrutan diversos tés según la estación.", "在日本，人们会根据季节和场合享用各种不同的茶。")),
            ReadingSentence("暑い夏には冷たい麦茶が人気で、冬には温かい煎茶で体を温めます。", "暑[あつ]い夏[なつ]には冷[つめ]たい麦茶[むぎちゃ]が人気[にんき]で、冬[ふゆ]には温[あたた]かい煎茶[せんちゃ]で体[からだ]を温[あたた]めます。",
                rMt("In hot summers cold barley tea is popular, while in winter warm sencha warms the body.", "في الصيف يشتهر شاي الشعير البارد، وفي الشتاء يُدفئ شاي السينشا الجسم.", "L'été le thé d'orge glacé est prisé ; l'hiver le sencha chaud réchauffe.", "Im Sommer kalter Gerstentee, im Winter warmer Sencha.", "En verano té de cebada frío; en invierno sencha caliente.", "炎夏流行冰麦茶，冬天则喝温热煎茶暖身。")),
            ReadingSentence("お客さんが来た時にお茶を出すことも、日本の大切なおもてなしの一つです。", "お客[きゃく]さんが来[き]た時[とき]にお茶[ちゃ]を出[だ]すことも、日本[にほん]の大切[たいせつ]なおもてなしの一[ひと]つです。",
                rMt("Serving tea when guests visit is also one of Japan's cherished forms of hospitality.", "تقديم الشاي للضيوف هو أيضاً أحد مظاهر الضيافة اليابانية العريقة.", "Offrir le thé aux invités est un geste clé d'hospitalité.", "Gästen Tee zu reichen gehört zur Gastfreundschaft.", "Ofrecer té a los invitados es hospitalidad clave.", "客人来访时奉茶，也是日本珍贵的待客之道之一。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("場面", "ばめん", "situation / occasion", "موقف / مناسبة"),
            ReadingVocabToken("麦茶", "むぎちゃ", "barley tea", "شاي الشعير"),
            ReadingVocabToken("煎茶", "せんちゃ", "sencha green tea", "شاي أخضر (سينشا)"),
            ReadingVocabToken("おもてなし", "おもてなし", "hospitality", "الضيافة الراقية")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Which tea is popular in hot summer?", "أي شاي شائع في الصيف الحار؟", "Quel thé est populaire en été ?", "Welcher Tee im Sommer?", "¿Qué té en verano?", "夏天哪种茶最受欢迎？"),
                listOf("Hot sencha", "Cold barley tea", "Matcha latte", "Black coffee"), 1,
                rMt("暑い夏には冷たい麦茶が人気 = cold barley tea in summer.", "شاي الشعير البارد.", "Thé d'orge froid.", "Kalter Gerstentee.", "Té de cebada frío.", "冰凉的麦茶。")
            ),
            ComprehensionQuestion(
                rMt("What cultural value does serving tea to guests reflect?", "أي قيمة ثقافية يعكسها تقديم الشاي للضيوف؟", "Quelle valeur reflète le thé offert ?", "Welchen Wert zeigt das Teereichen?", "¿Qué valor refleja?", "奉茶体现了什么文化理念？"),
                listOf("Omotenashi (hospitality)", "Competition", "Minimalism only", "Speed"), 0,
                rMt("大切なおもてなしの一つ = a cherished form of hospitality.", "الضيافة اليابانية الأصيلة.", "L'hospitalité.", "Gastfreundschaft.", "Hospitalidad.", "待客之道（おもてなし）。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_006", title = "キャッシュレス決済の広がり", jlptLevel = JlptLevel.N3,
        difficulty = "Challenging", topic = "Society", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("近年、日本でもスマートフォンやICカードによる支払いが急速に増えています。", "近年[きんねん]、日本[にほん]でもスマートフォンやICカードによる支払[しはら]いが急速[きゅうそく]に増[ふ]えています。",
                rMt("In recent years, payments via smartphone and IC cards have rapidly grown in Japan.", "في السنوات الأخيرة زاد الدفع بالهاتف وبطاقات IC سريعاً في اليابان.", "Ces dernières années, les paiements par smartphone et carte IC augmentent vite au Japon.", "In den letzten Jahren wächst das Bezahlen per Smartphone und IC-Karte in Japan rasch.", "En los últimos años ha crecido rápido el pago con móvil y tarjeta IC en Japón.", "近年来，日本用手机和IC卡支付的现象迅速普及。")),
            ReadingSentence("小銭を探す手間が省けるだけでなく、家計簿アプリと連携して管理しやすいのが利点です。", "小銭[こぜに]を探[さが]す手間[てま]が省[はぶ]けるだけでなく、家計簿[かけいぼ]アプリと連携[れんけい]して管理[かんり]しやすいのが利点[りてん]です。",
                rMt("Not only does it save the trouble of hunting for coins, it also syncs easily with budget apps.", "لا يوفّر عناء البحث عن العملات المعدنية فحسب، بل يسهل ربطه بتطبيقات الميزانية.", "Cela évite de chercher de la monnaie et se synchronise avec les applis budget.", "Man spart das Kleingeldsuchen und verknüpft es leicht mit Haushalts-Apps.", "Evita buscar monedas y se conecta con apps de gastos.", "不仅省去翻找零钱的麻烦，还方便与记账应用联动管理。")),
            ReadingSentence("一方で、通信障害や停電が起きたときに備えて、多少の現金を持ち歩く人も少なくありません。", "一方[いっぽう]で、通信[つうしん]障害[しょうがい]や停電[ていでん]が起[お]きたときに備[そな]えて、多少[たしょう]の現金[げんきん]を持[も]ち歩[ある]く人[ひと]も少[すく]なくありません。",
                rMt("On the other hand, many people still carry some cash in case of network outages or blackouts.", "من جهة أخرى، يحمل الكثيرون بعض النقود تحسباً لانقطاع الاتصالات أو الكهرباء.", "En revanche, beaucoup gardent un peu d'espèces en cas de panne réseau.", "Viele führen dennoch etwas Bargeld für Störungen oder Stromausfälle mit.", "Por otro lado, muchos llevan efectivo por si fallan la red o la luz.", "另一方面，不少人仍随身带点现金，以防通信故障或停电。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("決済", "けっさい", "payment settlement", "تسوية / دفع"),
            ReadingVocabToken("小銭", "こぜに", "small change / coins", "فكّة / عملات"),
            ReadingVocabToken("現金", "げんきん", "cash", "نقداً")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What advantage besides saving time on coins is mentioned?", "ما الميزة الأخرى المذكورة؟", "Quel autre avantage est mentionné ?", "Welcher weitere Vorteil wird genannt?", "¿Qué otra ventaja se menciona?", "除了省去找零钱，还提到了什么优点？"),
                listOf("Higher discounts everywhere", "Easy tracking with budget apps", "Works without electricity", "Replaces bank accounts"), 1,
                rMt("家計簿アプリと連携して管理しやすい = easy to manage with budget apps.", "سهولة الإدارة عبر تطبيقات الميزانية.", "Synchronisation avec applis budget.", "Haushalts-Apps.", "Apps de gastos.", "与记账应用联动易于管理。")
            ),
            ComprehensionQuestion(
                rMt("Why do many people still carry some cash?", "لماذا لا يزال الكثيرون يحملون بعض النقود؟", "Pourquoi garde-t-on encore des espèces ?", "Warum tragen viele noch Bargeld?", "¿Por qué llevan aún efectivo?", "为什么不少人仍携带现金？"),
                listOf("In case of outages or blackouts", "Because IC cards expired", "Cash is required on trains", "Shops refuse apps"), 0,
                rMt("通信障害や停電が起きたときに備えて.", "تحسباً لانقطاع الشبكة أو الكهرباء.", "En cas de panne réseau/courant.", "Für Störungen und Stromausfälle.", "Por si hay cortes de red o luz.", "为了防范通信故障或停电。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_007", title = "ボランティア参加の体験", jlptLevel = JlptLevel.N3,
        difficulty = "Challenging", topic = "Community", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("先月、友人に誘われて初めて海岸の清掃ボランティアに参加しました。", "先月[せんげつ]、友人[ゆうじん]に誘[さそ]われて初[はじ]めて海岸[かいがん]の清掃[せいそう]ボランティアに参加[さんか]しました。",
                rMt("Last month, invited by a friend, I joined a beach cleanup volunteer event for the first time.", "الشهر الماضي شاركت لأول مرة في حملة تطوعية لتنظيف الشاطئ بدعوة من صديق.", "Le mois dernier, j'ai participé à un nettoyage de plage avec un ami.", "Letzten Monat nahm ich erstmals an einer Strandreinigung teil.", "El mes pasado participé en una limpieza de playa con un amigo.", "上个月应朋友邀请，我第一次参加了海滩清扫志愿活动。")),
            ReadingSentence("最初はプラスチックごみが多いことに驚きましたが、みんなと協力して集めるうちに達成感が生まれました。", "最初[さいしょ]はプラスチックごみが多[おお]いことに驚[おどろ]きましたが、みんなと協力[きょうりょく]して集[あつ]めるうちに達成感[たっせいかん]が生[う]まれました。",
                rMt("At first I was shocked by all the plastic waste, but working together created a real sense of accomplishment.", "في البداية صُدمت بكثرة النفايات البلاستيكية، لكن التعاون مع الجميع ولّد شعوراً بالإنجاز.", "Choqué d'abord par le plastique, l'entraide m'a donné de la fierté.", "Erst schockierte mich der Plastikmüll, doch Teamarbeit machte mich stolz.", "Al inicio me sorprendió el plástico, pero cooperar dio satisfacción.", "起初我很惊讶塑料垃圾这么多，但大家合作清理后很有成就感。")),
            ReadingSentence("世代を超えた人たちと交流できたことも、大きな収穫だったと思います。", "世代[せだい]を超[こ]えた人[ひと]たちと交流[こうりゅう]できたことも、大[おお]きな収穫[しゅうかく]だと思[おも]います。",
                rMt("Being able to interact across generations was also a great takeaway.", "كما كان التواصل مع أجيال مختلفة مكسباً كبيراً.", "Échanger entre générations a aussi été un grand enrichissement.", "Auch der Austausch zwischen Generationen war ein Gewinn.", "Interactuar entre generaciones fue un gran aporte.", "能够与不同年龄段的人交流也是一大收获。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("清掃", "せいそう", "cleaning", "تنظيف"),
            ReadingVocabToken("達成感", "たっせいかん", "sense of accomplishment", "شعور بالإنجاز"),
            ReadingVocabToken("収穫", "しゅうかく", "takeaway / harvest", "مكسب / حصاد")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What initially surprised the narrator?", "ما الذي أدهش الراوي في البداية؟", "Qu'est-ce qui a surpris le narrateur ?", "Was überraschte den Erzähler zuerst?", "¿Qué sorprendió al narrador?", "叙述者起初惊讶的是什么？"),
                listOf("The high amount of plastic trash", "Nobody came", "It started snowing", "The beach was closed"), 0,
                rMt("プラスチックごみが多いことに驚きました.", "كثرة النفايات البلاستيكية.", "Beaucoup de déchets plastiques.", "Viel Plastikmüll.", "Mucho residuo plástico.", "塑料垃圾数量很多。")
            ),
            ComprehensionQuestion(
                rMt("What additional benefit did they gain?", "ما الفائدة الإضافية التي حققها؟", "Quel autre bénéfice a-t-il tiré ?", "Welchen weiteren Gewinn gab es?", "¿Qué otro beneficio obtuvo?", "还获得了什么额外收获？"),
                listOf("Cross-generational connection", "A cash prize", "A free hotel stay", "A driving license"), 0,
                rMt("世代を超えた人たちと交流できたこと.", "التواصل عبر الأجيال.", "Échanges intergénérationnels.", "Austausch über Generationen.", "Trato entre generaciones.", "跨世代的交流互动。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_008", title = "読書クラブの感想", jlptLevel = JlptLevel.N3,
        difficulty = "Challenging", topic = "Culture", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("月に一度、仕事帰りに駅前のカフェで読書会を開いています。", "月[つき]に一度[いちど]、仕事帰[しごとがえ]りに駅前[えきまえ]のカフェで読書会[どくしょかい]を開[ひら]いています。",
                rMt("Once a month, we hold a book club at a café in front of the station after work.", "مرة كل شهر نعقد نادي قراءة في مقهى أمام المحطة بعد العمل.", "Une fois par mois, nous tenons un club de lecture près de la gare.", "Einmal im Monat treffen wir uns nach der Arbeit zum Lesekreis.", "Una vez al mes hacemos un club de lectura frente a la estación.", "每月一次，下班后我们在车站前的咖啡馆举办读书会。")),
            ReadingSentence("同じ一冊を読んでも、立場や経験によって印象に残る場面が全く違います。", "同[おな]じ一冊[いっさつ]を読[よ]んでも、立場[たちば]や経験[けいけん]によって印象[いんしょう]に残[のこ]る場面[ばめん]が全[まった]く違[ちが]います。",
                rMt("Even reading the exact same book, the memorable scenes differ completely depending on background and experience.", "حتى عند قراءة الكتاب نفسه، تختلف المشاهد العالقة بالذهن حسب الخلفية والتجربة.", "Pour un même livre, les passages marquants varient selon le vécu.", "Selbst beim selben Buch prägen andere Szenen je nach Erfahrung.", "Aunque leamos el mismo libro, las escenas clave varían según cada uno.", "就算读同一本书，因立场和经历不同，印象深刻的片段也截然不同。")),
            ReadingSentence("他人の視点に触れるたびに、自分の考え方が少しずつ広がっていくのを感じます。", "他人[たにん]の視点[してん]に触[ふ]れるたびに、自分[じぶん]の考[かんが]え方[かた]が少[すこ]しずつ広[ひろ]がっていくのを感[かん]じます。",
                rMt("Every time I encounter others' perspectives, I feel my own thinking gradually broaden.", "كلما لامست وجهات نظر الآخرين شعرت أن تفكيري يتّسع تدريجياً.", "À chaque point de vue découvert, ma vision s'élargit peu à peu.", "Mit jeder neuen Perspektive weitet sich mein Denken.", "Cada vez que conozco otras miradas, se amplía mi mente.", "每当接触他人的视角，都感觉自己的思考在逐渐开阔。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("読書会", "どくしょかい", "book club", "نادي قراءة"),
            ReadingVocabToken("立場", "たちば", "standpoint", "موقف / خلفية"),
            ReadingVocabToken("視点", "してん", "perspective", "منظور / وجهة نظر")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How often does the book club meet?", "كم مرة يجتمع نادي القراءة؟", "À quelle fréquence le club se réunit-il ?", "Wie oft trifft sich der Lesekreis?", "¿Cada cuánto se reúnen?", "读书会多久举办一次？"),
                listOf("Once a week", "Once a month", "Every day", "Twice a year"), 1,
                rMt("月に一度 = once a month.", "مرة واحدة في الشهر.", "Une fois par mois.", "Einmal im Monat.", "Una vez al mes.", "月に一度＝每月一次。")
            ),
            ComprehensionQuestion(
                rMt("What happens when the narrator hears other members' viewpoints?", "ماذا يحدث عندما يستمع لوجهات نظر الآخرين؟", "Que ressent le narrateur en écoutant les autres ?", "Was passiert durch andere Perspektiven?", "¿Qué siente al oír otras miradas?", "接触他人视角后有什么感受？"),
                listOf("Gets confused", "Feels their own thinking broaden", "Stops reading novels", "Disagrees immediately"), 1,
                rMt("自分の考え方が少しずつ広がっていく.", "يشعر بأن تفكيره يتسع تدريجياً.", "Sa réflexion s'élargit.", "Das Denken weitet sich.", "Amplía su pensamiento.", "自己的思考方式逐渐开阔。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_009", title = "在宅勤務のメリットと課題", jlptLevel = JlptLevel.N3,
        difficulty = "Balanced", topic = "Work · Essay", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("在宅勤務が増えてから、通勤時間を節約して自分の時間を確保できるようになった。", "在宅勤務[ざいたくきんむ]が増[ふ]えてから、通勤時間[つうきんじかん]を節約[せつやく]して自分[じぶん]の時間[じかん]を確保[かくほ]できるようになった。",
                rMt("Since remote work increased, I can save commuting time and secure personal time.", "منذ انتشار العمل عن بُعد أصبح بإمكاني توفير وقت المواصلات واغتنام وقتي الخاص.", "Avec le télétravail, j'économise le trajet et gagne du temps personnel.", "Durch Homeoffice spare ich Pendelzeit und gewinne Freizeit.", "Con el teletrabajo ahorro traslados y gano tiempo personal.", "远程办公增多后，我省下了通勤时间，有了更多个人时间。")),
            ReadingSentence("その一方で、同僚との雑談が減って、ちょっとした相談がしにくくなったと感じる人も多い。", "その一方[いっぽう]で、同僚[どうりょう]との雑談[ざつだん]が減[へ]って、ちょっとした相談[そうだん]がしにくくなったと感[かん]じる人[ひと]も多[おお]い。",
                rMt("On the other hand, many feel casual chats with coworkers declined, making quick consultations harder.", "في المقابل يشعر كثيرون أن الأحاديث الجانبية قلّت مما صعّب الاستشارات السريعة.", "En revanche, les échanges informels manquent pour demander conseil.", "Andererseits fehlen kurze Gespräche mit Kollegen.", "Por otro lado, faltan charlas breves con colegas.", "另一方面，不少人觉得与同事的闲聊变少，小事反而不便请教。")),
            ReadingSentence("仕事と生活のバランスを保つために、オンラインの定期的な面談を取り入れる会社も増えている。", "仕事[しごと]と生活[せいかつ]のバランスを保[たも]つために、オンラインの定期的[ていきてき]な面談[めんだん]を取[と]り入[い]れる会社[かいしゃ]も増[ふ]えている。",
                rMt("To maintain work-life balance, more companies introduce regular online check-ins.", "للحفاظ على التوازن بين العمل والحياة، تعتمد شركات أكثر لقاءات دورية عبر الإنترنت.", "Pour l'équilibre vie pro/perso, les réunions en ligne régulières se multiplient.", "Für die Work-Life-Balance führen Firmen regelmäßige Online-Gespräche ein.", "Para equilibrar vida y trabajo, aumentan reuniones en línea.", "为保持工作与生活平衡，引入定期线上沟通的公司也在增加。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("在宅勤務", "ざいたくきんむ", "remote work", "عمل عن بُعد"),
            ReadingVocabToken("通勤", "つうきん", "commuting", "الذهاب للعمل"),
            ReadingVocabToken("雑談", "ざつだん", "casual chat", "حديث ودي جانبي")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What advantage of remote work is mentioned?", "ما الميزة المذكورة للعمل عن بُعد؟", "Quel avantage est cité ?", "Welcher Vorteil wird genannt?", "¿Qué ventaja se menciona?", "提到了远程办公的什么优点？"),
                listOf("Higher bonus pay", "Saving commuting time", "Longer lunch breaks", "Free office meals"), 1,
                rMt("通勤時間を節約して自分の時間を確保できる.", "توفير وقت المواصلات.", "Économiser le temps de trajet.", "Pendelzeit sparen.", "Ahorrar tiempo de traslado.", "节省通勤时间。")
            ),
            ComprehensionQuestion(
                rMt("How are companies addressing reduced casual communication?", "كيف تعالج الشركات تراجع التواصل العفوي؟", "Comment les entreprises réagissent-elles ?", "Wie reagieren Firmen?", "¿Cómo responden las empresas?", "公司如何应对日常沟通减少？"),
                listOf("Canceling all chats", "Adding regular online check-ins", "Closing offices", "Stopping teamwork"), 1,
                rMt("オンラインの定期的な面談を取り入れる.", "اعتماد لقاءات دورية عبر الإنترنت.", "Réunions en ligne régulières.", "Regelmäßige Online-Gespräche.", "Reuniones periódicas en línea.", "引入定期线上沟通。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_010", title = "駅のアナウンスと乗り換え", jlptLevel = JlptLevel.N3,
        difficulty = "Balanced", topic = "Listening · Travel", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("お客様にお知らせいたします。先ほど発生した信号機トラブルの影響で、電車に約十分の遅れが出ております。", "お客様[きゃくさま]にお知[し]らせいたします。先[さき]ほど発生[はっせい]した信号機[しんごうき]トラブルの影響[えいきょう]で、電車[でんしゃ]に約十分[やくじゅっぷん]の遅[おく]れが出[で]ております。",
                rMt("Attention passengers. Due to a recent signal issue, trains are delayed by about 10 minutes.", "نلفت عناية الركاب: بسبب عطل في الإشارة تتأخر القطارات نحو عشر دقائق.", "Attention voyageurs : suite à un incident de signal, retard de 10 minutes.", "Wegen einer Signalstörung haben Züge ca. 10 Minuten Verspätung.", "Aviso: por fallo de señalización hay unos 10 minutos de retraso.", "各位乘客请注意，受刚才发生的信号故障影响，电车预计晚点约十分钟。")),
            ReadingSentence("お急ぎの方は、二番線から発車する急行電車をご利用ください。", "お急[いそ]ぎの方[かた]は、二番線[にばんせん]から発車[はっしゃ]する急行電車[きゅうこうでんしゃ]をご利[り]用[よう]ください。",
                rMt("Passengers in a hurry should take the express train departing from Platform 2.", "على المستعجلين استخدام القطار السريع المغادر من الرصيف الثاني.", "Les voyageurs pressés peuvent prendre l'express voie 2.", "Eilige Fahrgäste nutzen bitte den Express von Gleis 2.", "Quienes tengan prisa pueden tomar el expreso del andén 2.", "赶时间的乘客请换乘从二号站台发车的急行列车。")),
            ReadingSentence("ご迷惑をおかけいたしますが、安全確認が完了するまでしばらくお待ちください。", "ご迷惑[めいわく]をおかけいたしますが、安全確認[あんぜんかくにん]が完了[かんりょう]するまでしばらくお待[ま]ちください。",
                rMt("We apologize for the inconvenience; please wait briefly until safety checks conclude.", "نعتذر عن الإزعاج، يرجى الانتظار قليلاً حتى اكتمال فحص السلامة.", "Désolés pour la gêne, patientez jusqu'à la fin des contrôles.", "Entschuldigung für die Umstände; bitte warten Sie auf die Sicherheitsprüfung.", "Disculpen las molestias; esperen a que termine la revisión.", "给您带来不便深表歉意，请耐心等候安全确认完成。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("信号機", "しんごうき", "traffic / rail signal", "إشارة"),
            ReadingVocabToken("発車", "はっしゃ", "departure (train)", "مغادرة القطار"),
            ReadingVocabToken("急行", "きゅうこう", "express train", "قطار سريع")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How long is the train delay?", "كم تبلغ مدة تأخر القطار؟", "Quel est le retard ?", "Wie lang ist die Verspätung?", "¿Cuánto dura el retraso?", "电车晚点了多久？"),
                listOf("About 5 minutes", "About 10 minutes", "About 30 minutes", "About 1 hour"), 1,
                rMt("約十分の遅れ = about 10 minutes delay.", "نحو عشر دقائق.", "Environ 10 minutes.", "Etwa 10 Minuten.", "Unos 10 minutos.", "约十分钟。")
            ),
            ComprehensionQuestion(
                rMt("Which platform should passengers in a hurry go to?", "إلى أي رصيف يتوجه الركاب المستعجلون؟", "Quelle voie pour les pressés ?", "Welches Gleis für Eilige?", "¿Qué andén para quienes tienen prisa?", "赶时间的乘客应去几号站台？"),
                listOf("Platform 1", "Platform 2", "Platform 3", "Platform 4"), 1,
                rMt("二番線から発車する急行電車.", "الرصيف الثاني.", "Voie 2.", "Gleis 2.", "Andén 2.", "二号站台。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_011", title = "食品ロスを減らす工夫", jlptLevel = JlptLevel.N3,
        difficulty = "Challenging", topic = "Environment · Society", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("日本では、まだ食べられるのに捨てられてしまう食品ロスが大きな問題になっています。", "日本[にほん]では、まだ食[た]べられるのに捨[す]てられてしまう食品[しょくひん]ロスが大[おお]きな問題[もんだい]になっています。",
                rMt("In Japan, food loss—edible food being thrown away—has become a major issue.", "في اليابان أصبح هدر الطعام الصالح للأكل قضية كبرى.", "Au Japon, le gaspillage alimentaire est un grave problème.", "In Japan ist Lebensmittelverschwendung ein großes Problem.", "En Japón, el desperdicio alimentario es un gran problema.", "在日本，仍可食用却被丢弃的食物浪费成为一大问题。")),
            ReadingSentence("最近は賞味期限が近い商品を割引価格で販売し、アプリで知らせるサービスも広がっています。", "最近[さいきん]は賞味期限[しょうみきげん]が近[ちか]い商品[しょうひん]を割引価格[わりびきかかく]で販売[はんばい]し、アプリで知[し]らせるサービスも広[ひろ]がっています。",
                rMt("Recently, services that discount items nearing their best-by date and notify shoppers via app are growing.", "تنتشر مؤخراً تطبيقات تعلن عن خصومات للمنتجات القريبة من انتهاء صلاحيتها.", "Des applis signalent des rabais sur les produits proches de leur date.", "Apps melden Rabatte auf bald ablaufende Waren.", "Apps avisan descuentos en productos próximos a caducar.", "最近通过应用推送临期折扣商品的服务也不断普及。")),
            ReadingSentence("家庭でも買い物前に冷蔵庫の中を確認し、必要な分だけ買う習慣が大切だと言えます。", "家庭[かてい]でも買[か]い物前[ものまえ]に冷蔵庫[れいぞうこ]の中[なか]を確認[かくにん]し、必要[ひつよう]な分[ぶん]だけ買[か]う習慣[しゅうかん]が大切[たいせつ]だと言[い]えます。",
                rMt("At home too, checking the fridge before shopping and buying only what's needed is vital.", "وفي البيت أيضاً من المهم فحص الثلاجة قبل التسوق وشراء المطلوب فقط.", "Chez soi, vérifier le frigo et acheter le nécessaire est essentiel.", "Zu Hause hilft der Blick in den Kühlschrank vor dem Einkauf.", "En casa conviene revisar la nevera y comprar solo lo necesario.", "家庭里也有必要在购物前检查冰箱、按需购买。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("食品ロス", "しょくひんロス", "food loss / waste", "هدر الطعام"),
            ReadingVocabToken("賞味期限", "しょうみきげん", "best-by date", "تاريخ الصلاحية"),
            ReadingVocabToken("割引価格", "わりびきかかく", "discounted price", "سعر مخفض")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How do recent apps help reduce food waste?", "كيف تساعد التطبيقات الحديثة في تقليل الهدر؟", "Comment les applis réduisent-elles le gaspillage ?", "Wie helfen Apps?", "¿Cómo ayudan las apps?", "应用如何帮助减少食物浪费？"),
                listOf("By delivering fast food", "By alerting shoppers to discounted near-expiry items", "By freezing groceries", "By closing bakeries"), 1,
                rMt("賞味期限が近い商品を割引価格で販売しアプリで知らせる.", "تنبيه المتسوقين إلى تخفيضات المنتجات القريبة من الصلاحية.", "Rabais sur produits proches de la date.", "Rabatte auf bald ablaufende Waren.", "Avisos de descuentos.", "通知顾客临期打折商品。")
            ),
            ComprehensionQuestion(
                rMt("What habit is recommended at home?", "ما العادة الموصى بها في المنزل؟", "Quelle habitude à la maison ?", "Was hilft zu Hause?", "¿Qué hábito en casa?", "推荐家庭养成什么习惯？"),
                listOf("Check the fridge before shopping", "Buy double portions", "Skip meal planning", "Never use leftovers"), 0,
                rMt("買い物前に冷蔵庫の中を確認して必要な分だけ買う.", "فحص الثلاجة قبل التسوق وشراء اللازم فقط.", "Vérifier le frigo avant les courses.", "Vor dem Einkauf Kühlschrank prüfen.", "Revisar la nevera antes.", "购物前先看冰箱按需购买。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_012", title = "病院の予約変更の電話", jlptLevel = JlptLevel.N3,
        difficulty = "Balanced", topic = "Daily Life · Phone Call", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("お電話ありがとうございます。さくらクリニックです。本日はどのようなご用件でしょうか。", "お電話[でんわ]ありがとうございます。さくらクリニックです。本日[ほんじつ]はどのようなご用件[ようけん]でしょうか。",
                rMt("Thank you for calling Sakura Clinic. How may I help you today?", "شكراً لاتصالكم بعيادة ساكورا. كيف يمكنني مساعدتكم اليوم؟", "Bonjour, clinique Sakura. Que puis-je faire pour vous ?", "Sakura-Klinik, guten Tag. Wie kann ich helfen?", "Gracias por llamar a Clínica Sakura. ¿En qué puedo ayudarle?", "感谢致电樱花诊所，请问今天有什么需要？")),
            ReadingSentence("来週の水曜日十時に予約していた高橋ですが、急な出張が入ってしまい変更したいのですが。", "来週[らいしゅう]の水曜日十時[すいようびじゅうじ]に予約[よやく]していた高橋[たかはし]ですが、急[きゅう]な出張[しゅっちょう]が入[はい]ってしまい変更[へんこう]したいのですが。",
                rMt("This is Takahashi, booked for Wednesday at 10 AM next week, and an urgent business trip came up so I'd like to reschedule.", "أنا تاكاهاشي ولدي حجز الأربعاء القادم العاشرة صباحاً، لكن طرأ سفر عمل وأود التعديل.", "C'est Takahashi, prévu mercredi 10h ; un déplacement imprévu m'oblige à reporter.", "Hier Takahashi, Termin Mittwoch 10 Uhr; wegen einer Dienstreise möchte ich verschieben.", "Soy Takahashi, tenía cita el miércoles a las 10 y quiero cambiarla por un viaje.", "我是高桥，原本预约了周三上午十点，因临时出差想改期。")),
            ReadingSentence("かしこまりました。金曜日の午後三時でしたら空いておりますが、いかがでしょうか。", "かしこまりました。金曜日[きんようび]の午後三時[ごごさんじ]でしたら空[あ]いておりますが、いかがでしょうか。",
                rMt("Certainly. We have Friday at 3 PM available — would that work for you?", "بكل سرور. لدينا موعد متاح الجمعة الثالثة بعد الظهر، هل يناسبكم؟", "Bien sûr. Vendredi à 15h est libre, cela vous convient ?", "Gern. Freitag 15 Uhr wäre frei, passt das?", "Claro. Tenemos libre el viernes a las 3 PM, ¿le va bien?", "好的，周五下午三点有空，您看方便吗？"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("ご用件", "ごようけん", "reason for calling", "موضوع الاتصال"),
            ReadingVocabToken("出張", "しゅっちょう", "business trip", "رحلة عمل"),
            ReadingVocabToken("空く", "あく", "to be open / available", "يكون متاحاً")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Why does Takahashi want to change the appointment?", "لماذا يريد تاكاهاشي تغيير الموعد؟", "Pourquoi changer le rendez-vous ?", "Warum verschieben?", "¿Por qué cambia la cita?", "高桥为什么想改预约？"),
                listOf("Forgot the clinic address", "Urgent business trip came up", "Already recovered", "Wrong clinic"), 1,
                rMt("急な出張が入ってしまい = an urgent business trip came up.", "طرأ سفر عمل مفاجئ.", "Déplacement imprévu.", "Dringende Dienstreise.", "Viaje de negocios urgente.", "临时有了出差。")
            ),
            ComprehensionQuestion(
                rMt("What new slot does the clinic offer?", "ما الموعد الجديد الذي تقترحه العيادة؟", "Quel créneau est proposé ?", "Welcher neue Termin wird angeboten?", "¿Qué nuevo horario ofrecen?", "诊所提供了什么新时间？"),
                listOf("Thursday 10 AM", "Friday 3 PM", "Saturday morning", "Monday 2 PM"), 1,
                rMt("金曜日の午後三時.", "الجمعة الساعة الثالثة بعد الظهر.", "Vendredi 15h.", "Freitag 15 Uhr.", "Viernes 3 PM.", "周五下午三点。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_013", title = "睡眠と記憶の関係", jlptLevel = JlptLevel.N3,
        difficulty = "Challenging", topic = "Health · Science", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("試験の前日に徹夜して暗記するよりも、しっかり寝た方が記憶が定着しやすいと言われています。", "試験[しけん]の前日[ぜんじつ]に徹夜[てつや]して暗記[あんき]するよりも、しっかり寝[ね]た方[ほう]が記憶[きおく]が定着[ていちゃく]しやすいと言[い]われています。",
                rMt("It is said that sleeping well helps memory stick better than pulling an all-nighter before an exam.", "يُقال إن النوم الجيد يثبّت الذاكرة أفضل من السهر طوال الليل للحفظ قبل الامتحان.", "Bien dormir fixe mieux la mémoire qu'une nuit blanche avant l'examen.", "Guter Schlaf festigt Wissen besser als eine durchwachte Nacht.", "Dormir bien fija mejor la memoria que trasnochar.", "据说相比考前熬夜死记硬背，好好睡觉更有利于巩固记忆。")),
            ReadingSentence("寝ている間に、脳はその日学んだ情報を整理し、必要な知識を長期記憶に移します。", "寝[ね]ている間[あいだ]に、脳[のう]はその日学[ひまな]んだ情報[じょうほう]を整理[せいり]し、必要[ひつよう]な知識[ちしき]を長期記憶[ちょうききおく]に移[うつ]します。",
                rMt("While you sleep, the brain organizes what you learned that day and moves key facts into long-term memory.", "أثناء النوم ينظّم الدماغ ما تعلّمته في ذلك اليوم وينقل المعلومات المهمة للذاكرة طويلة المدى.", "Pendant le sommeil, le cerveau trie et stocke en mémoire longue.", "Im Schlaf ordnet das Gehirn Gelerntes ins Langzeitgedächtnis.", "Al dormir el cerebro organiza lo aprendido en memoria a largo plazo.", "睡眠期间，大脑会整理当天所学，将必要知识转存至长期记忆。")),
            ReadingSentence("効率よく語学を学ぶためにも、毎日の睡眠時間を削らないことが大切です。", "効率[こうりつ]よく語学[ごがく]を学[まな]ぶためにも、毎日[まいにち]の睡眠時間[すいみんじかん]を削[けず]らないことが大切[たいせつ]です。",
                rMt("To learn languages efficiently too, it matters not to cut back on daily sleep.", "لتعلّم اللغات بكفاءة أيضاً من المهم ألا نقلّص ساعات النوم اليومية.", "Pour apprendre une langue, ne négligez pas le sommeil.", "Für effizientes Sprachenlernen sollte Schlaf nicht gekürzt werden.", "Para aprender idiomas bien, no recortes horas de sueño.", "为了高效学习语言，也不要削减每天的睡眠时间。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("徹夜", "てつや", "all-nighter", "السهر طوال الليل"),
            ReadingVocabToken("定着", "ていちゃく", "taking root / retention", "رسوخ / تثبيت"),
            ReadingVocabToken("効率", "こうりつ", "efficiency", "كفاءة")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What does the brain do while sleeping?", "ماذا يفعل الدماغ أثناء النوم؟", "Que fait le cerveau endormi ?", "Was macht das Gehirn im Schlaf?", "¿Qué hace el cerebro al dormir?", "睡眠时大脑在做什么？"),
                listOf("Erases all words", "Organizes info into long-term memory", "Increases hunger", "Stops all activity"), 1,
                rMt("情報を整理して長期記憶に移す.", "ينظم المعلومات وينقلها للذاكرة طويلة المدى.", "Trie et mémorise à long terme.", "Ordnet ins Langzeitgedächtnis.", "Pasa datos a memoria larga.", "整理信息并转存至长期记忆。")
            ),
            ComprehensionQuestion(
                rMt("What advice does the text give language learners?", "ما النصيحة المقدمة لمتعلمي اللغات؟", "Quel conseil aux apprenants ?", "Welcher Rat für Sprachlerner?", "¿Qué consejo da a estudiantes?", "给语言学习者的建议是什么？"),
                listOf("Study only at 3 AM", "Don't cut daily sleep time", "Skip review days", "Pull all-nighters weekly"), 1,
                rMt("毎日の睡眠時間を削らないことが大切.", "عدم تقليص ساعات النوم اليومية.", "Ne pas réduire le sommeil.", "Schlafzeit nicht kürzen.", "No recortar el sueño.", "不要削减每天的睡眠时间。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_014", title = "中古カメラのフリマアプリ", jlptLevel = JlptLevel.N3,
        difficulty = "Balanced", topic = "Technology · Shopping", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("使わなくなった物を手軽に売買できるフリマアプリが、幅広い世代に利用されています。", "使[つか]わなくなった物[もの]を手軽[てがる]に売買[ばいばい]できるフリマアプリが、幅広[はばひろ]い世代[せだい]に利用[りよう]されています。",
                rMt("Flea-market apps that easily buy and sell unused items are used across all generations.", "تُستخدم تطبيقات بيع وشراء الأغراض المستعملة بين مختلف الأجيال.", "Les applis d'occasion séduisent toutes les générations.", "Flohmarkt-Apps werden über alle Generationen genutzt.", "Apps de segunda mano se usan en todas las edades.", "方便买卖闲置物品的二手应用受到各年龄层欢迎。")),
            ReadingSentence("購入する前には、説明文をよく読み、傷の状態や付属品の有無を確認しておくのが安心です。", "購入[こうにゅう]する前[まえ]には、説明文[せつめいぶん]をよく読[よ]み、傷[きず]の状態[じょうたい]や付属品[ふぞくひん]の有無[うむ]を確認[かくにん]しておくのが安心[あんしん]です。",
                rMt("Before buying, it's safe to read the description carefully and check scratches and included accessories.", "قبل الشراء يُستحسن قراءة الوصف جيداً والتحقق من الخدوش والملحقات.", "Lisez bien la description, l'état et les accessoires avant d'acheter.", "Vor dem Kauf Beschreibung, Kratzer und Zubehör prüfen.", "Antes de comprar revisa descripción, daños y accesorios.", "购买前仔细阅读说明，确认划痕情况和配件是否齐全更安心。")),
            ReadingSentence("出品者の評価も参考にすれば、トラブルを防いで満足できる取引ができるはずです。", "出品者[しゅっぴんしゃ]の評価[ひょうか]も参考[さんこう]にすれば、トラブルを防[ふせ]いで満足[まんぞく]できる取引[とりひき]ができるはずです。",
                rMt("If you also check seller ratings, you should avoid trouble and enjoy a satisfying transaction.", "وبالاستفادة من تقييم البائع ستتفادى المشاكل وتنجز صفقة مرضية.", "Les avis du vendeur évitent les soucis.", "Verkäuferbewertungen helfen Probleme zu vermeiden.", "Las reseñas del vendedor evitan problemas.", "参考卖家评价的话，应当能避免纠纷并顺利成交。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("手軽", "てがる", "easy / handy", "سهل وميسّر"),
            ReadingVocabToken("付属品", "ふぞくひん", "accessories", "ملحقات"),
            ReadingVocabToken("取引", "とりひき", "transaction", "صفقة / معاملة")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What should buyers check before purchasing?", "ماذا ينبغي للمشتري فحصه قبل الشراء؟", "Que vérifier avant d'acheter ?", "Was vor dem Kauf prüfen?", "¿Qué revisar antes de comprar?", "购买前应该确认什么？"),
                listOf("Only the photo background", "Description, scratches, and accessories", "The seller's birthday", "Shipping truck color"), 1,
                rMt("説明文・傷の状態・付属品の有無.", "الوصف وحالة الخدوش والملحقات.", "Description, état et accessoires.", "Beschreibung, Kratzer, Zubehör.", "Descripción y accesorios.", "说明、划痕和配件。")
            ),
            ComprehensionQuestion(
                rMt("What else helps prevent transaction trouble?", "ما الذي يساعد أيضاً في منع المشاكل؟", "Qu'est-ce qui évite les litiges ?", "Was verhindert Ärger?", "¿Qué más evita problemas?", "还有什么能避免交易纠纷？"),
                listOf("Paying outside the app", "Checking seller ratings", "Deleting messages", "Skipping descriptions"), 1,
                rMt("出品者の評価も参考にする.", "الرجوع لتقييم البائع.", "Consulter les avis du vendeur.", "Bewertungen prüfen.", "Mirar valoraciones.", "参考卖家评价。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_015", title = "京都の町家カフェ", jlptLevel = JlptLevel.N3,
        difficulty = "Balanced", topic = "Travel · Culture", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("京都の路地裏を歩いていると、古い町家を改装した落ち着いたカフェを見つけました。", "京都[きょうと]の路地裏[ろじうら]を歩[ある]いていると、古[ふる]い町家[まちや]を改装[かいそう]した落[お]ち着[つ]いたカフェを見[み]つけました。",
                rMt("While walking down a back alley in Kyoto, I found a calm café renovated from an old machiya townhouse.", "أثناء المشي في زقاق هادئ بكيوتو وجدت مقهى مريحاً مُجدّداً من منزل تقليدي قديم.", "Dans une ruelle de Kyoto, j'ai trouvé un café installé dans une vieille machiya.", "In einer Gasse Kyotos entdeckte ich ein Café in einem alten Holzhaus.", "En un callejón de Kioto hallé un café en una casa tradicional renovada.", "在京都小巷散步时，我发现了一家由老町家改造的安静咖啡馆。")),
            ReadingSentence("木の温もりが残る空間から、小さな中庭の緑を眺めるうちに、旅の疲れがすっかり消えていきました。", "木[き]の温[ぬく]もりが残[のこ]る空間[くうかん]から、小[ちい]さな中庭[なかにわ]の緑[みどり]を眺[なが]めるうちに、旅[たび]の疲[つか]れがすっかり消[き]えていきました。",
                rMt("As I gazed at the green courtyard from the warm wooden space, my travel fatigue vanished.", "بينما كنت أتأمل خضرة الفناء الداخلي من المكان الخشبي الدافئ، زال تعب السفر تماماً.", "En admirant le jardin intérieur depuis le bois chaleureux, ma fatigue s'envola.", "Beim Blick in den grünen Innenhof verschwand die Reisemüdigkeit.", "Al mirar el patio verde desde la madera cálida, se fue el cansancio.", "在充满木头温暖气息的空间里望着小庭院绿意，旅途疲劳渐渐消散。")),
            ReadingSentence("伝統を守りながら新しい形に生かす工夫に、京都らしさを感じました。", "伝統[でんとう]を守[まも]りながら新[あたら]しい形[かたち]に生[い]かす工夫[くふう]に、京都[きょうと]らしさを感[かん]じました。",
                rMt("I felt the essence of Kyoto in how tradition is preserved while breathing new life into it.", "شعرت بروح كيوتو الأصيلة في الحفاظ على التراث مع إحيائه بشكل جديد.", "J'ai ressenti l'âme de Kyoto dans ce mélange de tradition et renouveau.", "In dieser Verbindung aus Tradition und Moderne spürte ich Kyoto.", "Sentí la esencia de Kioto en unir tradición y renovación.", "在守护传统并赋予新形式的心思中，我感受到了京都的韵味。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("路地裏", "ろじうら", "back alley", "زقاق خلفي"),
            ReadingVocabToken("改装", "かいそう", "renovation", "تجديد معماري"),
            ReadingVocabToken("中庭", "なかにわ", "courtyard", "فناء داخلي")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What kind of building was the café originally?", "ما نوع المبنى الأصلي للمقهى؟", "Quel bâtiment d'origine ?", "Was war das Café früher?", "¿Qué edificio era antes?", "咖啡馆原本是什么建筑？"),
                listOf("A modern hotel", "An old machiya townhouse", "A train station", "A department store"), 1,
                rMt("古い町家を改装した = renovated old machiya townhouse.", "منزل تقليدي قديم.", "Vieille machiya.", "Altes Stadthaus.", "Casa tradicional.", "老式町家。")
            ),
            ComprehensionQuestion(
                rMt("What vanished while looking at the courtyard?", "ما الذي تلاشى أثناء تأمل الفناء؟", "Qu'est-ce qui a disparu ?", "Was verschwand?", "¿Qué desapareció?", "望着庭院时什么消失了？"),
                listOf("Travel fatigue", "Rain clouds", "The coffee aroma", "Quietness"), 0,
                rMt("旅の疲れがすっかり消えていきました.", "تعب السفر تماماً.", "La fatigue du voyage.", "Die Reisemüdigkeit.", "El cansancio del viaje.", "旅途疲劳。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_016", title = "オンライン学習の続け方", jlptLevel = JlptLevel.N3,
        difficulty = "Balanced", topic = "Education · Advice", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("オンライン講座はいつでも学べる反面、途中で挫折しやすいという課題もあります。", "オンライン講座[こうざ]はいつでも学[まな]べる反面[はんめん]、途中[とちゅう]で挫折[ざせつ]しやすいという課題[かだい]もあります。",
                rMt("While online courses let you study anytime, they also carry the risk of quitting halfway.", "رغم أن الدورات عبر الإنترنت متاحة بأي وقت، فإنها قد تؤدي إلى التوقف في المنتصف.", "Si les cours en ligne sont flexibles, on abandonne parfois en route.", "Online-Kurse sind flexibel, aber man bricht leicht ab.", "Aunque son flexibles, es fácil abandonar cursos en línea.", "网课虽然随时可学，但也有容易半途而废的难题。")),
            ReadingSentence("継続するためには、一週間の学習スケジュールを先に決めて、進捗を記録することが効果的です。", "継続[けいぞく]するためには、一週間[いっしゅうかん]の学習[がくしゅう]スケジュールを先[さき]に決[き]めて、進捗[しんちょく]を記録[きろく]することが効果的[こうかてき]です。",
                rMt("To keep going, deciding a weekly study schedule in advance and logging progress is effective.", "للاستمرار يُنصح بوضع جدول أسبوعي مسبقاً وتسجيل التقدّم بانتظام.", "Planifier sa semaine et noter ses progrès aide à tenir.", "Ein Wochenplan und Fortschrittsprotokoll helfen dranzubleiben.", "Planificar la semana y registrar avances funciona.", "要想坚持下去，提前定好每周计划并记录进度很有效。")),
            ReadingSentence("小さな達成感を積み重ねるうちに、勉強そのものが楽しい習慣へと変わっていきます。", "小[ちい]さな達成感[たっせいかん]を積[つ]み重[かさ]ねるうちに、勉強[べんきょう]そのものが楽[たの]しい習慣[しゅうかん]へと変[か]わっていきます。",
                rMt("As small wins pile up, studying itself gradually transforms into an enjoyable habit.", "ومع تراكم الإنجازات الصغيرة تتحول المذاكرة نفسها إلى عادة ممتعة.", "Les petites victoires transforment l'étude en plaisir.", "Kleine Erfolge machen Lernen zur angenehmen Gewohnheit.", "Los pequeños logros vuelven el estudio un hábito grato.", "随着微小成就感的积累，学习本身也会变成愉快的习惯。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("反面", "はんめん", "on the other hand", "من ناحية أخرى"),
            ReadingVocabToken("挫折", "ざせつ", "giving up / setback", "إحباط / توقف"),
            ReadingVocabToken("継続", "けいぞく", "continuation", "استمرارية")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What challenge comes with online courses?", "ما التحدي المصاحب للدورات عبر الإنترنت؟", "Quel défi pose le e-learning ?", "Welche Hürde haben Online-Kurse?", "¿Qué reto tienen?", "网课有什么挑战？"),
                listOf("Too expensive always", "Easy to quit halfway", "No videos exist", "Fixed at midnight"), 1,
                rMt("途中で挫折しやすい = easy to drop out halfway.", "سهولة التوقف في المنتصف.", "Abandon facile.", "Leichtes Abbrechen.", "Fácil abandonar.", "容易半途而废。")
            ),
            ComprehensionQuestion(
                rMt("What helps turn studying into a fun habit?", "ما الذي يحوّل المذاكرة إلى عادة ممتعة؟", "Qu'est-ce qui crée une habitude agréable ?", "Was macht Lernen zur Routine?", "¿Qué lo vuelve hábito grato?", "什么能让学习变成愉快习惯？"),
                listOf("Building up small wins", "Studying once a month", "Ignoring progress", "Hiding books"), 0,
                rMt("小さな達成感を積み重ねるうちに.", "تراكم الشعور بالإنجاز الصغير.", "Accumuler de petites réussites.", "Kleine Erfolge sammeln.", "Acumular pequeños logros.", "积累小小的成就感。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_017", title = "自治会からのお知らせ", jlptLevel = JlptLevel.N3,
        difficulty = "Balanced", topic = "Community · Notice", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("来月の第一日曜日に、町内の公園で春の清掃活動を行います。", "来月[らいげつ]の第一日曜日[だいいちにちようび]に、町内[ちょうない]の公園[こうえん]で春[はる]の清掃活動[せいそうかつどう]を行[おこな]います。",
                rMt("On the first Sunday of next month, we will hold a spring cleanup at the neighborhood park.", "في الأحد الأول من الشهر القادم سنقيم حملة تنظيف ربيعية في حديقة الحي.", "Le premier dimanche du mois prochain, nettoyage de printemps au parc.", "Am ersten Sonntag nächsten Monats findet im Park eine Frühjahrsputz-Aktion statt.", "El primer domingo próximo haremos limpieza en el parque.", "下个月第一个周日，将在社区公园举行春季清扫活动。")),
            ReadingSentence("軍手やゴミ袋は自治会で用意しますので、動きやすい服装でご参加ください。", "軍手[ぐんて]やゴミ袋[ぶくろ]は自治会[じちかい]で用意[ようい]しますので、動[うご]きやすい服装[ふくそう]でご参加[さんか]ください。",
                rMt("Work gloves and trash bags will be provided by the association, so please come in comfortable clothes.", "ستوفّر الجمعية القفازات وأكياس النفايات، لذا يُرجى الحضور بملابس مريحة للحركة.", "Gants et sacs sont fournis ; venez en tenue confortable.", "Handschuhe und Säcke werden gestellt; bitte bequem kleiden.", "Daremos guantes y bolsas; ven con ropa cómoda.", "手套和垃圾袋由自治会准备，请穿便于活动的衣服参加。")),
            ReadingSentence("なお、雨天の場合は翌週の日曜日に延期いたします。", "なお、雨天[うてん]の場合[ばあい]は翌週[よくしゅう]の日曜日[にちようび]に延期[えんき]いたします。",
                rMt("Note that in case of rain, the event will be postponed to the following Sunday.", "ملاحظة: في حال هطول المطر سيُؤجّل النشاط إلى الأحد التالي.", "En cas de pluie, report au dimanche suivant.", "Bei Regen wird auf den nächsten Sonntag verschoben.", "Si llueve, se pospone al siguiente domingo.", "另外，如遇雨天则顺延至下周日。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("自治会", "じちかい", "neighborhood association", "لجنة الحي"),
            ReadingVocabToken("軍手", "ぐんて", "cotton work gloves", "قفازات عمل"),
            ReadingVocabToken("延期", "えんき", "postponement", "تأجيل")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What should participants bring or wear?", "ماذا ينبغي للمشاركين ارتداؤه؟", "Que faut-il porter ?", "Was anziehen?", "¿Cómo vestirse?", "参加者需要穿什么？"),
                listOf("Formal suits", "Clothes easy to move in", "Heavy ski gear", "Beach sandals"), 1,
                rMt("動きやすい服装でご参加ください.", "ملابس مريحة للحركة.", "Tenue confortable.", "Bequeme Kleidung.", "Ropa cómoda.", "便于活动的衣服。")
            ),
            ComprehensionQuestion(
                rMt("What happens if it rains?", "ماذا يحدث إذا أمطرت السماء؟", "Que se passe-t-il s'il pleut ?", "Was bei Regen?", "¿Qué pasa si llueve?", "如果下雨会怎么样？"),
                listOf("Canceled permanently", "Moved indoors", "Postponed to the following Sunday", "Starts two hours later"), 2,
                rMt("翌週の日曜日に延期いたします.", "يؤجّل إلى الأحد التالي.", "Reporté au dimanche suivant.", "Auf nächsten Sonntag verschoben.", "Pospuesto al próximo domingo.", "顺延至下周日。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_018", title = "外国語学習で間違える勇気", jlptLevel = JlptLevel.N3,
        difficulty = "Balanced", topic = "Self-Improvement", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("完璧に話せるようになるまで黙っているより、多少間違えても口に出してみる方が早く上達します。", "完璧[かんぺき]に話[はな]せるようになるまで黙[だま]っているより、多少間違[たしょうまちが]えても口[くち]に出[だ]してみる方[ほう]が早[はや]く上達[じょうたつ]します。",
                rMt("Trying to speak even with minor mistakes helps you improve faster than staying silent until perfect.", "المحاولة بالتحدث ولو مع أخطاء بسيطة تطوّرك أسرع من الصمت انتظاراً للكمال.", "Oser parler malgré des fautes fait progresser plus vite que le silence.", "Trotz Fehlern zu sprechen hilft mehr als Schweigen.", "Hablar aun con fallos hace avanzar más rápido que callar.", "比起等到完美才开口，就算有点错误也勇敢说出来进步更快。")),
            ReadingSentence("相手が聞き返してくれたときこそ、自然な表現を覚える絶好のチャンスです。", "相手[あいて]が聞[き]き返[かえ]してくれたときこそ、自然[しぜん]な表現[ひょうげん]を覚[おぼ]える絶好[ぜっこう]のチャンスです。",
                rMt("The exact moment someone asks you to repeat is a golden chance to pick up natural phrasing.", "اللحظة التي يطلب فيها المستمع التوضيح هي فرصة ذهبية لتعلّم التعبير الطبيعي.", "Quand on vous fait répéter, c'est l'occasion d'apprendre naturel.", "Nachfragen ist die beste Chance für natürliches Japanisch.", "Cuando te piden repetir, aprendes frases naturales.", "对方反问的时候，正是记住地道表达的绝佳机会。")),
            ReadingSentence("恥ずかしがる必要はありません。失敗を恐れず、まずは一言から始めてみましょう。", "恥[は]ずかしがる必要[ひつよう]はありません。失敗[しっぱい]を恐[おそ]れず、まずは一言[ひとこと]から始[はじ]めてみましょう。",
                rMt("There is no need to feel embarrassed. Without fearing mistakes, start with just one phrase.", "لا داعي للخجل، لا تخف من الخطأ وابدأ بجملة واحدة فقط.", "Inutile d'être gêné : commencez par une seule phrase.", "Keine Scham nötig – beginnen Sie einfach mit einem Satz.", "No temas equivocarte; empieza con una frase.", "不必害羞，不要怕出错，先从一句话开始吧。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("完璧", "かんぺき", "perfection", "كمال / إتقان تام"),
            ReadingVocabToken("絶好", "ぜっこう", "ideal / golden (chance)", "مثالي / ذهبي"),
            ReadingVocabToken("上達", "じょうたつ", "improvement / progress", "تحسّن وتطوّر")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What helps you improve faster according to the essay?", "ما الذي يسرّع تطوّرك حسب النص؟", "Qu'est-ce qui fait progresser ?", "Was verbessert schneller?", "¿Qué hace mejorar más rápido?", "文章认为怎样进步更快？"),
                listOf("Waiting silently until fluent", "Speaking even with some mistakes", "Avoiding native speakers", "Only reading dictionaries"), 1,
                rMt("多少間違えても口に出してみる方が早く上達する.", "المحاولة بالتحدث رغم بعض الأخطاء.", "Parler malgré les erreurs.", "Trotz Fehlern sprechen.", "Hablar pese a fallos.", "哪怕犯点错也开口尝试。")
            ),
            ComprehensionQuestion(
                rMt("What does the author recommend starting with?", "بماذا ينصح الكاتب أن يبدأ المتعلم؟", "Par quoi commencer ?", "Womit starten?", "¿Por qué empezar?", "作者建议先从什么开始？"),
                listOf("A full speech", "Just one short phrase", "A grammar thesis", "Translating a novel"), 1,
                rMt("まずは一言から始めてみましょう.", "البدء بكلمة أو عبارة واحدة أولاً.", "Une première phrase.", "Mit einem einzigen Satz.", "Con una sola frase.", "先从一句话开始。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_019", title = "電気代の節約と工夫", jlptLevel = JlptLevel.N3,
        difficulty = "Challenging", topic = "Daily Life · Economy", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("光熱費が値上がりする中、家庭でできる無理のない節電方法に注目が集まっています。", "光熱費[こうねつひ]が値上[ねあ]がりする中[なか]、家庭[かてい]でできる無理[むり]のない節電方法[せつでんほうほう]に注目[ちゅうもく]が集[あつ]まっています。",
                rMt("As utility costs rise, attention is turning to realistic ways to save electricity at home.", "مع ارتفاع فواتير الطاقة يزداد الاهتمام بطرق واقعية لترشيد الكهرباء بالمنزل.", "Face à la hausse des factures, les éco-gestes simples attirent.", "Bei steigenden Energiekosten boomen einfache Spartipps.", "Al subir la luz, destacan trucos realistas para ahorrar.", "在电费燃气费上涨的背景下，家庭轻松节电的方法备受关注。")),
            ReadingSentence("エアコンの温度を一度調整したり、フィルターをこまめに掃除したりするだけでも効果があります。", "エアコンの温度[おんど]を一度調整[いちどちょうせい]したり、フィルターをこまめに掃除[そうじ]したりするだけでも効果[こうか]があります。",
                rMt("Even adjusting the AC temperature by 1 degree or regularly cleaning its filter makes a difference.", "حتى تعديل حرارة المكيف درجة واحدة أو تنظيف الفلتر بانتظام يصنع فرقاً.", "Régler la clim d'1 degré et nettoyer le filtre suffit déjà.", "Schon 1 Grad anders und Filter reinigen helfen.", "Ajustar 1 grado y limpiar el filtro ya ayuda.", "哪怕只是把空调温度调一度或勤洗滤网也很有效果。")),
            ReadingSentence("使っていない家電の電源プラグを抜く習慣も、長い目で見れば大きな節約につながります。", "使[つか]っていない家電[かでん]の電源[でんげん]プラグを抜[ぬ]く習慣[しゅうかん]も、長[なが]い目[め]で見[み]れば大[おお]きな節約[せつやく]につながります。",
                rMt("Unplugging unused appliances also leads to meaningful savings over the long run.", "فصل الأجهزة غير المستخدمة من الكهرباء يحقق توفيراً كبيراً على المدى الطويل.", "Débrancher les appareils inutilisés rapporte à long terme.", "Ungenutzte Geräte auszustecken spart langfristig viel.", "Desenchufar aparatos sin usar ahorra a largo plazo.", "拔掉不用电器的插头，长远来看也能省下不少钱。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("光熱費", "こうねつひ", "utility bills", "فواتير الطاقة"),
            ReadingVocabToken("節電", "せつでん", "saving electricity", "ترشيد الكهرباء"),
            ReadingVocabToken("長い目で見る", "ながいめでみる", "in the long run", "على المدى الطويل")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Which easy AC tip is mentioned?", "ما النصيحة البسيطة المذكورة للمكيف؟", "Quelle astuce pour la clim ?", "Welcher Tipp für die Klimaanlage?", "¿Qué truco del aire?", "提到了什么空调小窍门？"),
                listOf("Turn it off for a year", "Adjust by 1 degree and clean the filter", "Open windows constantly", "Cover the remote"), 1,
                rMt("温度を一度調整・フィルターをこまめに掃除.", "تعديل درجة الحرارة وتنظيف الفلتر.", "1 degré et filtre propre.", "1 Grad und Filter reinigen.", "1 grado y limpiar filtro.", "调一度温度并勤洗滤网。")
            ),
            ComprehensionQuestion(
                rMt("What habit pays off over the long run?", "ما العادة المفيدة على المدى الطويل؟", "Quelle habitude paye à terme ?", "Was spart langfristig?", "¿Qué ahorra a la larga?", "什么习惯长远来看很省钱？"),
                listOf("Buying extra TVs", "Unplugging unused appliances", "Leaving lamps on", "Running heaters daily"), 1,
                rMt("使っていない家電のプラグを抜く.", "فصل الأجهزة غير المستخدمة.", "Débrancher les appareils.", "Stecker ziehen.", "Desenchufar aparatos.", "拔掉不用电器的插头。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n3_020", title = "異文化理解と挨拶", jlptLevel = JlptLevel.N3,
        difficulty = "Challenging", topic = "Culture · Communication", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("言葉だけでなく、ジェスチャーや距離感も文化によって大きく異なります。", "言葉[ことば]だけでなく、ジェスチャーや距離感[きょりかん]も文化[ぶんか]によって大[おお]きく異[こと]なります。",
                rMt("Not only language, but gestures and personal space also differ greatly across cultures.", "لا تختلف اللغة فحسب، بل تتباين الإيماءات والمسافة الشخصية كثيراً بين الثقافات.", "Gestes et distance personnelle varient autant que la langue.", "Gesten und Distanzgefühl unterscheiden sich je nach Kultur stark.", "Gestos y espacio personal varían tanto como el idioma.", "不仅语言不同，手势和人际距离感也因文化差异很大。")),
            ReadingSentence("日本ではお辞儀をするのが一般的ですが、握手やハグで親しみを示す国もたくさんあります。", "日本[にほん]ではお辞儀[じぎ]をするのが一般的[いっぱんてき]ですが、握手[あくしゅ]やハグで親[した]しみを示[しめ]す国[くに]もたくさんあります。",
                rMt("Bowing is standard in Japan, while many countries show warmth with handshakes or hugs.", "في اليابان ينتشر الانحناء، بينما تُظهر بلدان كثيرة الود بالمصافحة أو العناق.", "Le Japon salue par révérence ; ailleurs, poignée de main ou accolade.", "In Japan verbeugt man sich, anderswo gibt es Handschlag oder Umarmung.", "En Japón se inclinan; en otros países se dan la mano o abrazos.", "日本普遍行鞠躬礼，但也有很多国家用握手或拥抱表达亲近。")),
            ReadingSentence("違いに驚いたときは否定するのではなく、「そういう考え方もあるんだ」と興味を持つことが理解の第一歩です。", "違[ちが]いに驚[おどろ]いたときは否定[ひてい]するのではなく、「そういう考[かんが]え方[かた]もあるんだ」と興味[きょうみ]を持[も]つことが理解[りかい]の第一歩[だいいっぽ]です。",
                rMt("When surprised by differences, staying curious instead of rejecting them is the first step to understanding.", "عند الدهشة من الاختلاف، فإن الفضول الإيجابي بدل الرفض هو الخطوة الأولى للتفاهم.", "Rester curieux face aux différences est le premier pas vers la compréhension.", "Neugier statt Ablehnung ist der erste Schritt zum Verständnis.", "La curiosidad ante la diferencia inicia el entendimiento.", "面对差异惊讶时，不急于否定而是保持好奇，是理解的第一步。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("距離感", "きょりかん", "personal space / sense of distance", "مسافة شخصية"),
            ReadingVocabToken("お辞儀", "おじぎ", "bowing", "انحناء التحية"),
            ReadingVocabToken("第一歩", "だいいっぽ", "first step", "الخطوة الأولى")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Besides language, what differs across cultures?", "ما الذي يختلف بين الثقافات عدا اللغة؟", "Qu'est-ce qui varie aussi ?", "Was unterscheidet sich noch?", "¿Qué más varía?", "除了语言外，文化间还有什么不同？"),
                listOf("Gestures and personal space", "Math formulas", "Days of the week count", "Gravity"), 0,
                rMt("ジェスチャーや距離感も文化によって異なる.", "الإيماءات والمسافة الشخصية.", "Gestes et distance.", "Gesten und Distanz.", "Gestos y distancia.", "手势与人际距离感。")
            ),
            ComprehensionQuestion(
                rMt("What is called the first step to cross-cultural understanding?", "ما الخطوة الأولى لفهم الثقافات؟", "Quel est le premier pas ?", "Was ist der erste Schritt?", "¿Cuál es el primer paso?", "跨文化理解的第一步是什么？"),
                listOf("Rejecting unfamiliar customs", "Showing curiosity toward differences", "Memorizing every slang word", "Never traveling abroad"), 1,
                rMt("否定せず興味を持つことが第一歩.", "الفضول والتقبل بدل الرفض.", "Rester curieux.", "Neugierig bleiben.", "Sentir curiosidad.", "不否定而是对差异保持好奇。")
            )
        )
    )
)
