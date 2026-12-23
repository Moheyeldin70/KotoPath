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
    )
)
