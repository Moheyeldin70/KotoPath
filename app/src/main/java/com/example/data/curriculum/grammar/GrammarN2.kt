package com.example.data.curriculum.grammar

import com.example.domain.GrammarLesson
import com.example.domain.JlptLevel

/**
 * 14 prerequisite-ordered JLPT N2 upper-intermediate formal & nuanced grammar lessons.
 */
object GrammarN2 {
    val lessons: List<GrammarLesson> = listOf(
        lesson(
            id = "g_n2_001", orderIndex = 1, level = JlptLevel.N2,
            name = "〜にもかかわらず", structure = "Noun / Na-adj / Plain clause + にもかかわらず",
            formation = "N / な形容詞(である) / V普通形 + にもかかわらず", topic = "Contrast",
            meaning = mt("despite; in spite of", "على الرغم من", "malgré; bien que", "trotz; obwohl", "a pesar de", "尽管；虽然"),
            explanation = mt(
                "A formal concessive connector highlighting a surprising outcome that contradicts expectations.",
                "رابط رسمي للتضاد يُبرز نتيجة مفاجئة تخالف التوقعات.",
                "Connecteur formel marquant une opposition forte.",
                "Formelle Konjunktion für starken Gegensatz.",
                "Conector formal de contraste fuerte.",
                "书面语转折表达，强调与预期相反的意外结果。"
            ),
            politeForm = "雨にもかかわらず開催しました", casualForm = "雨にもかかわらずやった",
            positiveForm = "〜にもかかわらず", negativeForm = "N/A",
            conjugations = listOf(
                conj("With Noun", "悪天候にもかかわらず", "雨にもかかわらず"),
                conj("With Verb", "反対されたにもかかわらず", "反対したにもかかわらず")
            ),
            examples = listOf(
                ex("激しい雨にもかかわらず、多くの人が会場に駆けつけた。", "激[はげ]しい雨[あめ]にもかかわらず、多[おお]くの人[ひと]が会場[かいじょう]に駆[か]けつけた。",
                    mt("Despite the heavy rain, many people rushed to the venue.", "على الرغم من المطر الغزير، هرع الكثيرون إلى المكان.", "Malgré la forte pluie, beaucoup sont venus.", "Trotz starken Regens kamen viele Gäste.", "Pese a la lluvia intensa, acudió mucha gente.", "尽管下着大雨，许多人还是赶到了会场。"),
                    "Hageshii ame ni mo kakawarazu, ōku no hito ga kaijō ni kaketsuketa.")
            ),
            usageSituations = mt("Essays, journalism, speeches, formal emails.", "المقالات والخطابات والتقارير الرسمية.", "Essais, presse, discours.", "Aufsätze, Berichte, Reden.", "Ensayos, prensa.", "论文、新闻、正式发言。"),
            commonMistakes = "Adding な after nouns (say 雨にもかかわらず, NOT *雨なにもかかわらず).",
            exceptions = "Na-adjectives take な/である or bare stem (不便にもかかわらず).",
            similarPatterns = listOf("〜のに", "〜ものの"),
            detailedComparison = "More objective and formal than 〜のに; ideal for reports and speeches.",
            memoryTip = "'Without being held back/concerned (かかわる) by it.'",
            exercise = exercise("「疲れている（＿＿＿）、彼は最後まで笑顔を絶やさなかった。」",
                listOf("にもかかわらず", "にしたがって", "おかげで", "をもとに"), 0,
                mt("Despite being tired, he kept smiling.", "رغم التعب لم تفارق الابتسامة وجهه.", "Malgré sa fatigue, il souriait.", "Trotz Müdigkeit lächelte er.", "Pese al cansancio, sonrió.", "尽管很累，他依然保持微笑。")),
            prerequisites = listOf("g_n3_014"),
            relatedIds = listOf("g_n2_002")
        ),
        lesson(
            id = "g_n2_002", orderIndex = 2, level = JlptLevel.N2,
            name = "〜ものの (Although / Admittedly)", structure = "Plain(な/である) + ものの",
            formation = "V/い-adj + ものの | な-adj(な/である) + ものの", topic = "Contrast",
            meaning = mt("although; even though (admitting A, yet B)", "وإن كان... إلا أن (إقرار ثم استدراك)", "bien que (en admettant que)", "zwar …, aber", "aunque bien es cierto que", "虽然……但是……"),
            explanation = mt(
                "Acknowledges Clause A as true, then follows with a realistic limitation, disappointment, or reservation in Clause B.",
                "تُقرّ بصحة الجزء الأول ثم تُعقّب بقيد أو واقع مخالف في الجزء الثاني.",
                "Reconnaît A avant d'énoncer une réserve B.",
                "Räumt A ein und nennt dann eine Einschränkung.",
                "Admite A pero añade una reserva en B.",
                "承认前项事实，但后项引出不尽如人意的转折。"
            ),
            politeForm = "免許は取ったものの、まだ運転していません。", casualForm = "買ったものの使っていない。",
            positiveForm = "〜ものの", negativeForm = "N/A",
            conjugations = listOf(
                conj("Verb", "申し込んだものの", "春とはいうものの"),
                conj("Adj", "安いものの質が悪い", "便利なものの高い")
            ),
            examples = listOf(
                ex("車を買ったものの、駐車場が高くてほとんど乗っていない。", "車[くるま]を買[か]ったものの、駐車場[ちゅうしゃじょう]が高[たか]くてほとんど乗[の]っていない。",
                    mt("Although I bought a car, parking is so expensive I barely drive it.", "رغم أنني اشتريت سيارة، إلا أن المواقف غالية فلا أقودها كثيراً.", "J'ai acheté une voiture, mais le parking coûte cher.", "Obwohl ich ein Auto kaufte, nutze ich es kaum.", "Aunque compré coche, casi no lo uso.", "虽然买了车，但停车费太贵几乎没开过。"),
                    "Kuruma o katta mono no, chūshajō ga takakute hotondo notte inai.")
            ),
            usageSituations = mt("Essays, thoughtful admissions, journalism.", "المقالات والاعترافات الواقعية.", "Essais et nuances.", "Aufsätze, Berichte.", "Ensayos y matices.", "文章论述、客观承认后转折。"),
            commonMistakes = "Avoid using commands/requests directly after 〜ものの.",
            exceptions = "With nouns, use 〜とはいうものの ('although it is called ~').",
            similarPatterns = listOf("〜にもかかわらず", "〜のに"),
            detailedComparison = "〜ものの sounds reflective and literary ('admittedly A, yet B'). 〜にもかかわらず sounds dramatic and objective.",
            memoryTip = "'True as a fact/thing (もの), YET...'",
            exercise = exercise("「春になった（＿＿＿）、朝晩はまだ肌寒い。」",
                listOf("ものの", "からこそ", "ばかりに", "にあたって"), 0,
                mt("Admitting spring arrived, yet mornings are still chilly → ものの.", "الإقرار بقدوم الربيع مع استمرار البرودة ← ものの.", "Concession réaliste → ものの.", "Einräumung → ものの.", "Concesión → ものの.", "虽已入春但早晚仍冷，用ものの。")),
            prerequisites = listOf("g_n2_001"),
            relatedIds = listOf("g_n2_001", "g_n1_012")
        ),
        lesson(
            id = "g_n2_003", orderIndex = 3, level = JlptLevel.N2,
            name = "〜つつ (While / Although — Formal)", structure = "V(ます-stem) + つつ (も)",
            formation = "V(ます-stem) + つつ (simultaneous) | つつも (although)", topic = "Simultaneous",
            meaning = mt("while doing (formal ながら); even while knowing", "أثناء فعل (رسمي)؛ رغم إدراكه أن", "tout en faisant (soutenu); bien que", "während (gehoben); obwohl", "mientras (formal); aunque", "一边……一边……；虽然……却……"),
            explanation = mt(
                "Formal written twin of 〜ながら. With 〜つつも, it expresses inner conflict ('even while knowing it's bad, I still do it'). With 〜つつある, it marks an ongoing trend ('is currently changing').",
                "المرادف الرسمي المكتوب لـ 〜ながら. ومع も تعبّر عن صراع داخلي، ومع ある تعبّر عن تحول تدريجي مستمر.",
                "Équivalent soutenu de ながら ; つつある = évolution en cours.",
                "Gehobenes ながら; つつある = laufender Prozess.",
                "Equivalente formal de ながら; つつある = tendencia actual.",
                "书面语的ながら。つつも表矛盾心理，つつある表正在发生变化。"
            ),
            politeForm = "健康に悪いと知りつつも食べてしまいます。", casualForm = "変わりつつある。",
            positiveForm = "〜つつ", negativeForm = "N/A",
            conjugations = listOf(
                conj("Simultaneous", "景色を楽しみつつ歩く", "メモを取りつつ聞く"),
                conj("Conflict", "悪いと思いつつも", "分かりつつも"),
                conj("Ongoing trend", "回復しつつある", "減少しつつある")
            ),
            examples = listOf(
                ex("環境問題は年々深刻になりつつある。", "環境問題[かんきょうもんだい]は年々深刻[ねんねんしんこく]になりつつある。",
                    mt("Environmental problems are steadily becoming more serious year by year.", "تزداد المشكلات البيئية خطورة عاماً بعد عام.", "Les problèmes environnementaux s'aggravent peu à peu.", "Umweltprobleme verschärfen sich zusehends.", "Los problemas ambientales se agravan.", "环境问题正逐年变得严峻。"),
                    "Kankyō mondai wa nennen shinkoku ni naritsutsu aru.")
            ),
            usageSituations = mt("News reports, essays, heartfelt reflections (〜つつも).", "التقارير الإخبارية والمقالات والتأملات.", "Presse et essais.", "Berichte, Essays.", "Prensa y ensayos.", "新闻报道、书面叙述、内心矛盾。"),
            commonMistakes = "Don't use 〜つつ in casual lunch chat — use 〜ながら instead.",
            exceptions = "つつある takes change verbs (増える, 変わる, 近づく, 改善する).",
            similarPatterns = listOf("〜ながら", "〜ていく"),
            detailedComparison = "ながら = everyday spoken. つつ = formal written. つつある = gradual change in progress.",
            memoryTip = "Double つ = two tracks running smoothly in parallel!",
            exercise = exercise("「景気は少しずつ回復し（＿＿＿）ある。」",
                listOf("つつ", "ながら", "ばかり", "ものの"), 0,
                mt("〜つつある describes an ongoing formal trend.", "〜つつある تصف توجهاً مستمراً.", "つつある = évolution en cours.", "つつある = laufender Wandel.", "つつある = proceso en curso.", "つつある表示正在逐步恢复。")),
            prerequisites = listOf("g_n4_008"),
            relatedIds = listOf("g_n3_015")
        ),
        lesson(
            id = "g_n2_004", orderIndex = 4, level = JlptLevel.N2,
            name = "〜にあたって (On the Occasion Of)", structure = "V(dict.) / Noun + にあたって(は) / にあたり",
            formation = "V(dict.) / N + にあたって / にあたり", topic = "Occasion",
            meaning = mt("on the occasion of; when embarking upon", "بمناسبة / عند الشروع في", "à l'occasion de; au moment de", "anlässlich; bei Beginn von", "con motivo de; al iniciar", "值此……之际；在……之时"),
            explanation = mt(
                "Formal expression announcing preparations, greetings, or principles right before a major milestone (graduation, opening a business, starting a project).",
                "تعبير رسمي يُستخدم قبل حدث مهم أو مرحلة جديدة (التخرج، الافتتاح، بدء مشروع).",
                "Avant un événement important ou un nouveau départ.",
                "Vor einem wichtigen Anlass oder Start.",
                "Ante un evento importante o comienzo.",
                "正式场合下表示在迎来重要节点或开始新事业之际。"
            ),
            politeForm = "新年度の開始にあたり、ご挨拶申し上げます。", casualForm = "開店にあたって準備する。",
            positiveForm = "〜にあたって", negativeForm = "N/A",
            conjugations = listOf(
                conj("Noun", "開幕にあたって", "卒業にあたり"),
                conj("Verb", "出発するにあたって", "始めるにあたっては")
            ),
            examples = listOf(
                ex("新しいプロジェクトを始めるにあたって、役割分担を決めた。", "新[あたら]しいプロジェクトを始[はじ]めるにあたって、役割分担[やくわりぶんたん]を決[き]めた。",
                    mt("Upon launching the new project, we decided on the division of roles.", "عند إطلاق المشروع الجديد حددنا توزيع الأدوار.", "Au lancement du projet, nous avons réparti les rôles.", "Zum Projektstart legten wir die Rollen fest.", "Al iniciar el proyecto, repartimos roles.", "在启动新项目之际，我们确定了职责分工。"),
                    "Atarashii purojekuto o hajimeru ni atatte, yakuwari buntan o kimeta.")
            ),
            usageSituations = mt("Speeches, ceremonies, official guidelines, announcements.", "الخطب والمراسم واللوائح والإعلانات.", "Discours, cérémonies.", "Reden, Feiern.", "Discursos, actos.", "致辞、典礼、正式公告。"),
            commonMistakes = "Don't use にあたって for trivial daily tasks (*朝ごはんを食べるにあたって).",
            exceptions = "No の between Noun and にあたって (開会にあたって).",
            similarPatterns = listOf("〜に際して", "〜を契機に"),
            detailedComparison = "にあたって carries a forward-looking, milestone tone. に際して is slightly broader ('at the time of').",
            memoryTip = "当たる = 'hit/arrive at' a special milestone!",
            exercise = exercise("「留学（＿＿＿）にあたり、多くの先生にお世話になった。」",
                listOf("する", "した", "して", "し"), 0,
                mt("V(dictionary) + にあたり.", "صيغة القاموس + にあたり.", "Forme dictionnaire + にあたり.", "Wörterbuchform + にあたり.", "Forma dict. + にあたり.", "辞书形＋にあたり。")),
            prerequisites = listOf("g_n4_007"),
            relatedIds = listOf("g_n2_014")
        ),
        lesson(
            id = "g_n2_005", orderIndex = 5, level = JlptLevel.N2,
            name = "〜にかけては (When It Comes To)", structure = "Noun + にかけては / にかけても",
            formation = "N + にかけては + praise/superiority", topic = "Evaluation",
            meaning = mt("when it comes to (unmatched skill/trait)", "فيما يخص... (لا يُضاهى)", "pour ce qui est de (excellence)", "was … betrifft (unschlagbar)", "en cuanto a (excelencia)", "论及……（无人能及）"),
            explanation = mt(
                "Highlights someone's or something's standout strength in a specific field — almost always followed by positive praise (誰にも負けない, 一番だ).",
                "تُبرز تفوق شخص أو شيء في مجال محدد — وتُتبع دائماً بمدح أو إشادة.",
                "Met en valeur un talent supérieur dans un domaine précis.",
                "Betont herausragende Stärke in einem Bereich.",
                "Destaca una habilidad sobresaliente.",
                "高度评价某人/某物在某特定领域的突出优势。"
            ),
            politeForm = "料理の腕にかけては誰にも負けません。", casualForm = "スピードにかけては彼が一番だ。",
            positiveForm = "〜にかけては", negativeForm = "N/A",
            conjugations = listOf(
                conj("Praise", "交渉にかけては天才だ", "正確さにかけては世界一")
            ),
            examples = listOf(
                ex("語学力にかけては、彼女は社内で右に出る者がいない。", "語学力[ごがくりょく]にかけては、彼女[かのじょ]は社内[しゃない]で右[みぎ]に出[で]る者[もの]がいない。",
                    mt("When it comes to language ability, she has no equal in the company.", "فيما يخص اللغات، لا أحد يضاهيها في الشركة.", "En langues, personne ne l'égale dans l'entreprise.", "Bei Sprachen ist sie in der Firma unübertroffen.", "En idiomas nadie la supera.", "论语言能力，公司在无人能出其右。"),
                    "Gogakuryoku ni kakete wa, kanojo wa shanai de migi ni deru mono ga inai.")
            ),
            usageSituations = mt("Introductions, glowing reviews, sports commentary.", "التقديمات والمراجعات المشيدة والتعليق الرياضي.", "Présentations et éloges.", "Lob und Bewertung.", "Elogios.", "夸奖、推介、体育评论。"),
            commonMistakes = "Avoid using 〜にかけては for neutral topics or criticism (use については or に関しては).",
            exceptions = "Don't confuse with AからBにかけて (from A stretching to B in time/place).",
            similarPatterns = listOf("〜なら"),
            detailedComparison = "〜に関しては = neutral 'regarding'. 〜にかけては = 'unbeatable at!'",
            memoryTip = "Hang a gold medal on that noun (かける = hang)!",
            exercise = exercise("「記憶力（＿＿＿）、彼に勝てる人はいない。」",
                listOf("にかけては", "に応じて", "に沿って", "に基づいて"), 0,
                mt("Praise for unmatched memory → にかけては.", "الإشادة بتفوق الذاكرة ← にかけては.", "Éloge d'un talent → にかけては.", "Stärke betonen → にかけては.", "Elogio → にかけては.", "赞扬某方面无人能敌，用にかけては。")),
            prerequisites = listOf("g_n4_017"),
            relatedIds = listOf("g_n2_006")
        ),
        lesson(
            id = "g_n2_006", orderIndex = 6, level = JlptLevel.N2,
            name = "〜に応じて (In Accordance With)", structure = "Noun + に応じて / に応じた + N",
            formation = "N + に応じて (flexible adaptation to changing criteria)", topic = "Relation",
            meaning = mt("in accordance with; depending on; proportional to", "وفقاً لـ / بحسب / تبعاً لـ", "en fonction de; selon", "entsprechend; je nach", "según; en función de", "根据……；随着……"),
            explanation = mt(
                "Shows that the action or value flexibly adjusts to match a variable factor like budget, level, season, or demand.",
                "يدل على تكيف الإجراء أو القيمة بمرونة وفق عامل متغير كالميزانية أو المستوى أو الموسم.",
                "Adaptation flexible selon un critère variable.",
                "Flexible Anpassung an einen Faktor.",
                "Adaptación según un criterio.",
                "表示随对象、条件、程度的不同而灵活调整。"
            ),
            politeForm = "レベルに応じてクラスを分けます。", casualForm = "季節に応じたメニュー。",
            positiveForm = "〜に応じて", negativeForm = "N/A",
            conjugations = listOf(
                conj("Adverbial", "予算に応じて選ぶ", "年齢に応じて料金が違う"),
                conj("Modifier", "能力に応じた課題", "目的に応じた方法")
            ),
            examples = listOf(
                ex("参加者の人数に応じて、部屋の大きさを決めます。", "参加者[さんかしゃ]の人数[にんずう]に応じて、部屋[へや]の大[おお]きさを決[き]めます。",
                    mt("We'll decide the room size according to the number of participants.", "سنحدد حجم الغرفة وفق عدد المشاركين.", "Nous choisissons la salle selon le nombre de participants.", "Wir wählen den Raum je nach Teilnehmerzahl.", "Elegiremos la sala según los asistentes.", "我们将根据参与人数决定房间大小。"),
                    "Sankasha no ninzū ni ōjite, heya no ōkisa o kimemasu.")
            ),
            usageSituations = mt("Pricing tiers, tailored education, flexible policies.", "فئات الأسعار والتعليم المخصص والسياسات المرنة.", "Tarifs, cours adaptés.", "Preise, Anpassung.", "Tarifas, flexibilidad.", "阶梯定价、分层教学、按需定制。"),
            commonMistakes = "Don't swap 〜に応じて (adapts to variable) with 〜に基づいて (built on fixed source/law).",
            exceptions = "No verb attachment directly — use nouns (希望に応じて).",
            similarPatterns = listOf("〜に基づいて", "〜に沿って"),
            detailedComparison = "に応じて = dynamic match/respond. に基づいて = grounded on a foundation. に沿って = walking along a guideline.",
            memoryTip = "応 (respond/answer): B responds proportionally to A!",
            exercise = exercise("「お客様の予算（＿＿＿）、プランをご提案いたします。」",
                listOf("に応じて", "ばかりに", "ものの", "にあたって"), 0,
                mt("Tailoring plans to the customer's budget → に応じて.", "تخصيص الخطة بحسب الميزانية ← に応じて.", "Selon le budget → に応じて.", "Je nach Budget → に応じて.", "Según el presupuesto → に応じて.", "根据预算灵活推荐方案用に応じて。")),
            prerequisites = listOf("g_n5_006"),
            relatedIds = listOf("g_n2_007", "g_n2_008")
        ),
        lesson(
            id = "g_n2_007", orderIndex = 7, level = JlptLevel.N2,
            name = "〜に基づいて (Based On)", structure = "Noun + に基づいて / に基づき / に基づいた",
            formation = "N + に基づいて (data, facts, law, experience)", topic = "Basis",
            meaning = mt("based on; grounded in", "بناءً على / استناداً إلى", "basé sur; fondé sur", "basierend auf", "basado en", "基于……；以……为依据"),
            explanation = mt(
                "Identifies the authoritative foundation behind a decision, report, novel, or policy — surveys, laws, real events, or data.",
                "يحدد الأساس المعتمد الذي يبنى عليه قرار أو تقرير أو رواية — كالقانون أو البيانات أو الأحداث الواقعية.",
                "Fondement d'une décision, d'un rapport ou d'une œuvre.",
                "Grundlage für Daten, Gesetze oder Berichte.",
                "Base de una decisión o informe.",
                "表示以数据、事实、法律、原作等为依据开展行动。"
            ),
            politeForm = "調査結果に基づいて報告します。", casualForm = "実話に基づいた映画。",
            positiveForm = "〜に基づいて", negativeForm = "N/A",
            conjugations = listOf(
                conj("Adverbial", "事実に基づいて判断する", "法律に基づき処理する"),
                conj("Modifier", "データに基づいた分析", "経験に基づいた助言")
            ),
            examples = listOf(
                ex("この小説は実際の歴史的出来事に基づいている。", "この小説[しょうせつ]は実際[じっさい]の歴史的出来事[れきしてきできごと]に基[もと]づいている。",
                    mt("This novel is based on real historical events.", "تستند هذه الرواية إلى أحداث تاريخية حقيقية.", "Ce roman s'inspire de faits historiques réels.", "Dieser Roman basiert auf wahren Ereignissen.", "Esta novela se basa en hechos reales.", "这部小说改编自真实的历史事件。"),
                    "Kono shōsetsu wa jissai no rekishiteki dekigoto ni motozuite iru.")
            ),
            usageSituations = mt("Research papers, journalism, legal notices, adaptations.", "البحوث والصحافة والبيانات القانونية.", "Recherche, droit, médias.", "Forschung, Recht.", "Investigación, derecho.", "研究报告、法规说明、纪实作品。"),
            commonMistakes = "Avoid using with casual physical locations (not *東京に基づいて).",
            exceptions = "Formal written stem: 〜に基づき.",
            similarPatterns = listOf("〜に応じて", "〜に沿って", "〜をもとに"),
            detailedComparison = "に基づいて = formal authoritative basis. をもとに = broader creative inspiration/material.",
            memoryTip = "基 = 'foundation stone' you build upon!",
            exercise = exercise("「アンケートの結果（＿＿＿）、新商品を開発しました。」",
                listOf("に基づいて", "にかけては", "つつ", "ばかりに"), 0,
                mt("Building a product on survey results → に基づいて.", "الاستناد إلى نتائج الاستبيان ← に基づいて.", "Fondé sur l'enquête → に基づいて.", "Basierend auf Umfrage → に基づいて.", "Basado en encuesta → に基づいて.", "依据调查结果开发新产品用に基づいて。")),
            prerequisites = listOf("g_n2_006"),
            relatedIds = listOf("g_n2_006", "g_n2_008")
        ),
        lesson(
            id = "g_n2_008", orderIndex = 8, level = JlptLevel.N2,
            name = "〜に沿って (Along / Following)", structure = "Noun + に沿って / に沿い / に沿った",
            formation = "N + に沿って (physical path OR policy/guideline)", topic = "Basis",
            meaning = mt("along (a road/river); in line with (guidelines/wishes)", "على طول / وفقاً لتوجيهات", "le long de; conformément à", "entlang; gemäß", "a lo largo de; conforme a", "沿着……；遵循……"),
            explanation = mt(
                "Used both physically (川に沿って歩く = walk along the river) and abstractly (マニュアルに沿って進める = follow along the manual).",
                "تُستخدم مكانياً (على طول النهر) ومجازياً (تماشياً مع الدليل أو السياسة).",
                "Sens physique (le long de) ou figuré (suivre une ligne).",
                "Räumlich (entlang) oder übertragen (gemäß).",
                "Físico (a lo largo de) o figurado (siguiendo).",
                "既表示沿着河流/道路，也表示遵循方针、指南、意愿。"
            ),
            politeForm = "方針に沿って計画を進めます。", casualForm = "海に沿って走る。",
            positiveForm = "〜に沿って", negativeForm = "N/A",
            conjugations = listOf(
                conj("Physical", "線に沿って切る", "線路に沿って歩く"),
                conj("Abstract", "テーマに沿った発表", "ご希望に沿う")
            ),
            examples = listOf(
                ex("政府の方針に沿って、新しい規定が作成された。", "政府[せいふ]の方針[ほうしん]に沿[そ]って、新[あたら]しい規定[きてい]が作成[さくせい]された。",
                    mt("New regulations were drafted in line with government policy.", "وُضعت لوائح جديدة تماشياً مع سياسة الحكومة.", "Un nouveau règlement a été rédigé selon la politique.", "Neue Regeln entstanden gemäß der Politik.", "Se crearon normas conforme a la política.", "遵循政府方针制定了新规定。"),
                    "Seifu no hōshin ni sotte, atarashii kitei ga sakusei sareta.")
            ),
            usageSituations = mt("Manuals, cutting/navigation instructions, corporate policies.", "الأدلة الإرشادية والسياسات والتنقل.", "Guides, politique, chemins.", "Leitlinien, Wege.", "Guías y caminos.", "指南遵循、沿途行走。"),
            commonMistakes = "Don't confuse に沿う (stay aligned with a guide) with に基づく (founded on evidence).",
            exceptions = "Negative polite business phrase: ご期待に沿えず申し訳ございません ('unable to meet expectations').",
            similarPatterns = listOf("〜に基づいて", "〜に応じて"),
            detailedComparison = "沿う = walk parallel to the line/policy. 基づく = build on top of the foundation.",
            memoryTip = "沿 has the water radical 氵 — flowing faithfully along the riverbank!",
            exercise = exercise("「この川（＿＿＿）ずっと歩くと、駅に着きます。」",
                listOf("に沿って", "に基づいて", "にあたって", "からこそ"), 0,
                mt("Walking along a river → 川に沿って.", "المشي على طول النهر ← 川に沿って.", "Le long de la rivière → 川に沿って.", "Den Fluss entlang → 川に沿って.", "A lo largo del río → 川に沿って.", "沿着河走用川に沿って。")),
            prerequisites = listOf("g_n2_007"),
            relatedIds = listOf("g_n2_006", "g_n2_007")
        ),
        lesson(
            id = "g_n2_009", orderIndex = 9, level = JlptLevel.N2,
            name = "〜ばかりに (Simply Because — Regret)", structure = "Plain(な/である) + ばかりに",
            formation = "V/い-adj + ばかりに | な-adj(な) / N(である) + ばかりに", topic = "Cause",
            meaning = mt("simply because (leading to a regrettable result)", "فقط لأن... (أدى لنتيجة مؤسفة)", "uniquement parce que (regret)", "bloß weil (bedauerliche Folge)", "solo porque (lamentable)", "正因为……（导致遗憾后果）"),
            explanation = mt(
                "Pinpoints the single regrettable mistake or fact that triggered an unfortunate outcome ('just because I overslept, I missed the interview!').",
                "تحدّد السبب الوحيد المؤسف الذي جرّ نتيجة سيئة وندماً.",
                "Cause unique d'un résultat regrettable.",
                "Einzelner Grund für ein bedauerliches Ergebnis.",
                "Causa única de un resultado lamentable.",
                "强调仅仅因为某一点小失误而酿成遗憾后果。"
            ),
            politeForm = "嘘をついたばかりに、信用を失いました。", casualForm = "寝坊したばかりに遅刻だ。",
            positiveForm = "〜ばかりに", negativeForm = "〜なかったばかりに",
            conjugations = listOf(
                conj("Regret cause", "油断したばかりに", "確認しなかったばかりに")
            ),
            examples = listOf(
                ex("一言余計なことを言ったばかりに、彼を怒らせてしまった。", "一言余計[ひとことよけい]なことを言[い]ったばかりに、彼[かれ]を怒[おこ]らせてしまった。",
                    mt("Simply because I said one unnecessary thing, I ended up angering him.", "فقط لأنني قلت كلمة زائدة، أغضبته للأسف.", "Pour un mot de trop, je l'ai mis en colère.", "Bloß wegen eines falschen Wortes wurde er wütend.", "Por decir una palabra de más, lo enfadé.", "就因为多说了一句话，结果把他惹生气了。"),
                    "Hitokoto yokei na koto o itta bakari ni, kare o okorasete shimatta.")
            ),
            usageSituations = mt("Regrets, cautionary tales, mistakes.", "الندم والقصص التحذيرية والأخطاء.", "Regrets et leçons.", "Bedauern, Fehler.", "Arrepentimiento.", "懊悔、总结教训。"),
            commonMistakes = "Never use 〜ばかりに for happy outcomes (use 〜おかげで or 〜からこそ!).",
            exceptions = "Almost always ends with a regrettable negative result (〜てしまった).",
            similarPatterns = listOf("〜せいで", "〜からこそ"),
            detailedComparison = "ばかりに = intense regret ('all because of that one thing!'). からこそ = positive/emphatic reason.",
            memoryTip = "Opposite sibling of からこそ!",
            exercise = exercise("「鍵を忘れた（＿＿＿）、一時間も外で待つ羽目になった。」",
                listOf("ばかりに", "からこそ", "おかげで", "にかけては"), 0,
                mt("Regrettable mistake causing waiting outside → ばかりに.", "خطأ مؤسف سبّب الانتظار ← ばかりに.", "Regret → ばかりに.", "Bedauern → ばかりに.", "Lamento → ばかりに.", "因忘带钥匙导致苦等，用ばかりに。")),
            prerequisites = listOf("g_n3_008", "g_n3_018"),
            relatedIds = listOf("g_n2_010")
        ),
        lesson(
            id = "g_n2_010", orderIndex = 10, level = JlptLevel.N2,
            name = "〜からこそ (Precisely Because)", structure = "Plain(だ) + からこそ",
            formation = "V/い-adj + からこそ | N/な-adj + だからこそ", topic = "Emphasis",
            meaning = mt("precisely because; that is exactly why", "تحديداً لأن / لهذا السبب بالذات", "précisément parce que", "gerade weil", "precisamente porque", "正是因为……才……"),
            explanation = mt(
                "Spotlight on the ONE true driving reason behind a choice, effort, or strong belief — often uplifting or deeply motivating.",
                "تسلّط الضوء على السبب الجوهري الحقيقي وراء قرار أو جهد أو قناعة قوية.",
                "Met en lumière la vraie raison déterminante.",
                "Hebt den entscheidenden Grund hervor.",
                "Subraya la razón exacta.",
                "强烈突出某件事最根本、最重要的原因。"
            ),
            politeForm = "大変だからこそ、やりがいがあります。", casualForm = "好きだからこそ厳しいんだ。",
            positiveForm = "〜からこそ", negativeForm = "〜ないからこそ",
            conjugations = listOf(
                conj("Noun / な-adj", "プロだからこそ", "今だからこそ"),
                conj("Verb / い-adj", "失敗したからこそ学べた", "難しいからこそ面白い")
            ),
            examples = listOf(
                ex("実際に自分で経験したからこそ、彼の気持ちがわかる。", "実際[じっさい]に自分[じぶん]で経験[けいけん]したからこそ、彼[かれ]の気持[きも]ちがわかる。",
                    mt("Precisely because I experienced it myself, I understand how he feels.", "تحديداً لأنني مررت بالتجربة بنفسي أفهم شعوره.", "C'est parce que je l'ai vécu que je le comprends.", "Gerade weil ich es selbst erlebt habe, verstehe ich ihn.", "Justo porque lo viví, lo entiendo.", "正是因为亲身经历过，我才懂他的心情。"),
                    "Jissai ni jibun de keiken shita kara koso, kare no kimochi ga wakaru.")
            ),
            usageSituations = mt("Motivational speeches, heartfelt advice, defending choices.", "الخطب التحفيزية والنصائح الصادقة.", "Discours motivants.", "Motivation, Rat.", "Motivación.", "励志、真挚劝告、强调初衷。"),
            commonMistakes = "Don't forget だ before からこそ with nouns (プロだからこそ).",
            exceptions = "Pair with 〜のだ / 〜わけだ at sentence end for extra punch.",
            similarPatterns = listOf("〜ばかりに", "〜から"),
            detailedComparison = "から = simple 'because'. からこそ = 'THAT exact reason (and nothing else)!'",
            memoryTip = "こそ = the golden spotlight particle!",
            exercise = exercise("「大切な友達だ（＿＿＿）、本当のことを言うべきだ。」",
                listOf("からこそ", "ばかりに", "ものの", "にすぎない"), 0,
                mt("Precisely because they're an important friend → だからこそ.", "تحديداً لأنه صديق مهم ← だからこそ.", "Précisément parce que → だからこそ.", "Gerade weil → だからこそ.", "Precisamente porque → だからこそ.", "正因为是重要朋友，用だからこそ。")),
            prerequisites = listOf("g_n5_026", "g_n2_009"),
            relatedIds = listOf("g_n2_009")
        ),
        lesson(
            id = "g_n2_011", orderIndex = 11, level = JlptLevel.N2,
            name = "〜わけがない (Impossible That)", structure = "Plain(な/の) + わけがない / わけはない",
            formation = "V/い-adj + わけがない | な-adj(な) / N(の) + わけがない", topic = "Negation",
            meaning = mt("there is no way that; cannot possibly", "يستحيل أن / لا يعقل أن", "il est impossible que", "es ist ausgeschlossen, dass", "es imposible que", "绝不可能；怎么可能"),
            explanation = mt(
                "Strong emphatic denial based on common sense or clear logic. Stronger than 〜はずがない in expressing incredulity.",
                "نفي قاطع وقوي مبني على المنطق والبداهة؛ أقوى من 〜はずがない في التعبير عن الاستحالة.",
                "Négation catégorique fondée sur le bon sens.",
                "Starke Verneinung aus Logik.",
                "Negación rotunda por lógica.",
                "以常识或逻辑断然否定可能性，语气强于はずがない。"
            ),
            politeForm = "一日で全部覚えられるわけがありません。", casualForm = "そんなことあるわけない。",
            positiveForm = "〜わけがない", negativeForm = "〜ないわけがない (of course it is!)",
            conjugations = listOf(
                conj("Impossible", "勝てるわけがない", "本当なわけがない"),
                conj("Double neg = sure!", "知らないわけがない", "怒らないわけがない")
            ),
            examples = listOf(
                ex("練習もせずに試合に勝てるわけがない。", "練習[れんしゅう]もせずに試合[しあい]に勝[か]てるわけがない。",
                    mt("There's no way you can win the match without practicing.", "يستحيل أن تفوز بالمباراة دون تدريب.", "Impossible de gagner sans s'entraîner.", "Ohne Training kann man nicht gewinnen.", "Imposible ganar sin entrenar.", "连练习都不做，怎么可能赢比赛。"),
                    "Renshū mo sezu ni shiai ni kateru wake ga nai.")
            ),
            usageSituations = mt("Strong rebuttals, common-sense arguments, teasing disbelief.", "الرد القاطع والحجج المنطقية.", "Réfutations fortes.", "Klare Ablehnung.", "Refutaciones.", "断然反驳、常识判断。"),
            commonMistakes = "Saying *本当わけがない — remember の (for nouns) or な (for na-adj).",
            exceptions = "Double negative 〜ないわけがない means 'definitely / of course!'.",
            similarPatterns = listOf("〜はずがない", "〜わけではない"),
            detailedComparison = "わけがない = sharp logical impossibility ('No way!'). はずがない = calm expectation violated.",
            memoryTip = "'Zero reason (わけ) exists (ない) for that to happen!'",
            exercise = exercise("「彼がそんなひどいことを言う（＿＿＿）。」",
                listOf("わけがない", "わけではない", "ばかりだ", "にすぎない"), 0,
                mt("Total disbelief → わけがない.", "استنكار تام واستحالة ← わけがない.", "Impossible → わけがない.", "Ausgeschlossen → わけがない.", "Imposible → わけがない.", "断然不可能说那种话，用わけがない。")),
            prerequisites = listOf("g_n3_001", "g_n3_003"),
            relatedIds = listOf("g_n2_012")
        ),
        lesson(
            id = "g_n2_012", orderIndex = 12, level = JlptLevel.N2,
            name = "〜ないことはない (Not Impossible)", structure = "V(ない) / い-adj(くない) / N・な-adj(ではない) + ことはない",
            formation = "Double negative expressing cautious affirmation", topic = "Nuance",
            meaning = mt("it's not impossible; I can manage if needed", "ليس مستحيلاً؛ يمكنني نوعاً ما", "ce n'est pas impossible", "nicht ausgeschlossen", "no es imposible", "也不是不能……；并非没有……"),
            explanation = mt(
                "A polite, hesitant double negative that leaves the door slightly open ('It's not that I can't eat natto, it's just...').",
                "نفي مزدوج مهذب ومتحفظ يترك باب الاحتمال مفتوحاً جزئياً.",
                "Double négation prudente pour nuancer un oui.",
                "Vorsichtige doppelte Verneinung.",
                "Doble negación cautelosa.",
                "双重否定表委婉肯定，留有余地。"
            ),
            politeForm = "できないこともありませんが、時間がかかります。", casualForm = "行けないことはないよ。",
            positiveForm = "〜ないことはない", negativeForm = "N/A",
            conjugations = listOf(
                conj("Verb", "分からないことはない", "食べられないことはない"),
                conj("Adjective", "安くはないこともない", "好きじゃないことはない")
            ),
            examples = listOf(
                ex("辛い料理も食べられないことはないが、あまり得意ではない。", "辛[から]い料理[りょうり]も食[た]べられないことはないが、あまり得意[とくい]ではない。",
                    mt("It's not that I can't eat spicy food, though I'm not very fond of it.", "ليس أنني لا أستطيع أكل الطعام الحار، لكنه ليس المفضل لدي.", "Je peux manger épicé, sans en raffoler.", "Ich kann scharf essen, mag es aber nicht besonders.", "Puedo comer picante, pero no es lo mío.", "辣菜倒也不是不能吃，只是不太擅长。"),
                    "Karai ryōri mo taberarenai koto wa nai ga, amari tokui de wa nai.")
            ),
            usageSituations = mt("Polite diplomacy, hedging in business, reluctant concessions.", "الدبلوماسية المهذبة والتحفظ في الإجابة.", "Réponse nuancée.", "Diplomatische Aussage.", "Respuesta matizada.", "委婉答应、外交辞令。"),
            commonMistakes = "Don't leave out the double negative — it always needs a negative before ことはない.",
            exceptions = "Softens further with も: 〜ないこともない.",
            similarPatterns = listOf("〜わけではない", "〜なきにしもあらず"),
            detailedComparison = "〜ないことはない = reluctant 'yes, technically'. 〜わけがない = hard 'no, impossible'.",
            memoryTip = "Two minuses make a shy little plus!",
            exercise = exercise("「今から走れば、間に（＿＿＿）ことはない。」",
                listOf("合わない", "合う", "合った", "合って"), 0,
                mt("Double negative requires ない-form: 間に合わないことはない.", "النفي المزدوج يحتاج صيغة ない.", "Double négation → 合わない.", "Doppelte Verneinung → 合わない.", "Doble negación → 合わない.", "双重否定须接ない形：合わないことはない。")),
            prerequisites = listOf("g_n2_011"),
            relatedIds = listOf("g_n1p_009")
        ),
        lesson(
            id = "g_n2_013", orderIndex = 13, level = JlptLevel.N2,
            name = "〜にすぎない (Nothing More Than)", structure = "Noun / Plain clause + にすぎない",
            formation = "N / V(plain) + にすぎない", topic = "Limitation",
            meaning = mt("is nothing more than; merely", "ليس سوى / مجرد", "n'être rien d'autre que; simplement", "lediglich; nichts weiter als", "no es más que; simplemente", "只不过是……而已"),
            explanation = mt(
                "Downplays the significance or scale of something, often used objectively in essays or modestly about oneself.",
                "يقلّل من شأن أو حجم أمر ما؛ يُستخدم بموضوعية في المقالات أو بتواضع عن النفس.",
                "Minimise l'importance de quelque chose.",
                "Relativiert die Bedeutung.",
                "Minimiza la importancia de algo.",
                "书面语，表示程度有限，“只不过……罢了”。"
            ),
            politeForm = "それは単なる噂にすぎません。", casualForm = "まだ第一歩にすぎない。",
            positiveForm = "〜にすぎない", negativeForm = "N/A",
            conjugations = listOf(
                conj("Noun", "仮説にすぎない", "一例にすぎない"),
                conj("Verb", "手伝ったにすぎない", "言った通りにやったにすぎない")
            ),
            examples = listOf(
                ex("これはまだ一つの提案にすぎず、決定事項ではない。", "これはまだ一[ひと]つの提案[ていあん]にすぎず、決定事項[けっていじこう]ではない。",
                    mt("This is merely a single proposal, not a final decision.", "هذا مجرد اقتراح واحد وليس قراراً نهائياً.", "Ce n'est qu'une proposition, rien de définitif.", "Das ist nur ein Vorschlag, keine Entscheidung.", "Es solo una propuesta, no una decisión.", "这只不过是一个提议，并非最终决定。"),
                    "Kore wa mada hitotsu no teian ni sugizu, kettei jikō de wa nai.")
            ),
            usageSituations = mt("Academic papers, modest disclaimers, objective analysis.", "الأبحاث والتواضع والتحليل الموضوعي.", "Textes académiques, modestie.", "Fachartikel, Bescheidenheit.", "Textos formales.", "学术论文、谦辞、客观评价。"),
            commonMistakes = "Don't add だ before にすぎない (*噂だにすぎない).",
            exceptions = "Also connects mid-sentence as 〜にすぎず.",
            similarPatterns = listOf("〜だけ"),
            detailedComparison = "にすぎない = formal written 'merely'. だけ = neutral everyday 'only'.",
            memoryTip = "'Does not pass beyond (過ぎない) that small point!'",
            exercise = exercise("「私がしたのは、自分の仕事を（＿＿＿）にすぎない。」",
                listOf("した", "して", "し", "する"), 0,
                mt("Past plain form fits naturally before にすぎない: したにすぎない.", "الصيغة الماضية العادية تسبق にすぎない.", "Forme passée → した.", "Vergangenheit → した.", "Pasado → した.", "表示“只是做了分内事”，用したにすぎない。")),
            prerequisites = listOf("g_n3_009"),
            relatedIds = listOf("g_n3_009")
        ),
        lesson(
            id = "g_n2_014", orderIndex = 14, level = JlptLevel.N2,
            name = "〜を契機に (Triggered By / Turning Point)", structure = "Noun + を契機に(して) / を契機として",
            formation = "N(turning-point event) + を契機に", topic = "Change",
            meaning = mt("using X as a turning point / catalyst", "متخذاً من... نقطة تحوّل أو دافعاً", "à partir de; prenant … comme tournant", "als Wendepunkt / Auslöser", "como punto de inflexión", "以……为契机 / 转折点"),
            explanation = mt(
                "Formal expression describing an event that triggered a major change or new chapter in someone's life, society, or history.",
                "تعبير رسمي يصف حدثاً كان بمثابة نقطة تحوّل أو شرارة لتغيير كبير.",
                "Événement servant de déclencheur à un grand changement.",
                "Ereignis als Auslöser eines Wandels.",
                "Acontecimiento que impulsa un cambio.",
                "正式表达，指以某个事件为契机引发重大变化。"
            ),
            politeForm = "転職を契機に引っ越しました。", casualForm = "病気を契機に生活を変えた。",
            positiveForm = "〜を契機に", negativeForm = "N/A",
            conjugations = listOf(
                conj("Adverbial", "結婚を契機に", "事件を契機にして"),
                conj("Modifier", "改革を契機とした成長", "留学を契機とする変化")
            ),
            examples = listOf(
                ex("その旅行を契機に、私は日本文化に深く興味を持つようになった。", "その旅行[りょこう]を契機[けいき]に、私[わたし]は日本文化[にほんぶんか]に深[ふか]く興味[きょうみ]を持[も]つようになった。",
                    mt("That trip served as the turning point that sparked my deep interest in Japanese culture.", "كانت تلك الرحلة نقطة التحوّل التي أشعلت شغفي بالثقافة اليابانية.", "Ce voyage a déclenché ma passion pour la culture japonaise.", "Diese Reise weckte mein tiefes Interesse an Japan.", "Ese viaje despertó mi interés por la cultura japonesa.", "以那次旅行为契机，我对日本文化产生了浓厚兴趣。"),
                    "Sono ryokō o keiki ni, watashi wa Nihon bunka ni fukaku kyōmi o motsu yō ni natta.")
            ),
            usageSituations = mt("Biographies, history, news features, interviews.", "السير الذاتية والتاريخ والمقابلات.", "Biographies, presse.", "Biografien, Geschichte.", "Biografías, prensa.", "人物传记、新闻综述、历史转折。"),
            commonMistakes = "More formal than をきっかけに; use を契機に in writing/formal speeches.",
            exceptions = "Only attaches to nouns (use 〜のを契機に after a verb).",
            similarPatterns = listOf("〜をきっかけに", "〜にあたって"),
            detailedComparison = "を契機に = serious/formal turning point (social, historical, career). をきっかけに = everyday casual trigger.",
            memoryTip = "契機 = 'the catalyst trigger' that pivots the story.",
            exercise = exercise("「オリンピックの開催（＿＿＿）、街の再開発が進んだ。」",
                listOf("を契機に", "に応じて", "にかけては", "ばかりに"), 0,
                mt("Hosting the Olympics as a turning point for redevelopment → を契機に.", "استضافة الأولمبياد كنقطة تحوّل ← を契機に.", "Tournant → を契機に.", "Wendepunkt → を契機に.", "Punto de inflexión → を契機に.", "以举办奥运为契机，用を契機に。")),
            prerequisites = listOf("g_n2_004"),
            relatedIds = listOf("g_n2_004")
        ),
        lesson(
            id = "g_n2_015", orderIndex = 15, level = JlptLevel.N2,
            name = "〜とは限らない (Not Necessarily)", structure = "Plain clause + とは限らない",
            formation = "V/い-adj (plain) | N/な-adj (+ だ optional) + とは限らない", topic = "Nuance",
            meaning = mt("not necessarily; not always true that", "ليس بالضرورة أن", "pas forcément", "nicht unbedingt", "no necesariamente", "未必……；不一定……"),
            explanation = mt(
                "Used to soften or challenge broad generalizations ('Expensive doesn't necessarily mean good'). Very frequent in essays, debates, and JLPT reading.",
                "تُستخدم لتفنيد التعميمات المطلقة (ليس كل غالٍ جيداً بالضرورة).",
                "Nuance une généralisation trop absolue.",
                "Relativiert Verallgemeinerungen.",
                "Matiza generalizaciones.",
                "用于委婉否定绝对化判断，常见于议论文与阅读理解。"
            ),
            politeForm = "高いものがいいとは限りません。", casualForm = "いつも晴れるとは限らない。",
            positiveForm = "N/A (always negative)", negativeForm = "〜とは限らない",
            conjugations = listOf(
                conj("Verb", "勝てるとは限らない", "間に合うとは限らない"),
                conj("Adjective", "安いからといって悪いとは限らない", "便利とは限らない")
            ),
            examples = listOf(
                ex("有名な店がいつも美味しいとは限らない。", "有名[ゆうめい]な店[みせ]がいつも美味[おい]しいとは限[かぎ]らない。",
                    mt("A famous restaurant is not necessarily always delicious.", "المطعم المشهور ليس لذيذاً دائماً بالضرورة.", "Un restaurant célèbre n'est pas forcément bon.", "Ein berühmtes Lokal ist nicht immer gut.", "Un restaurante famoso no siempre es bueno.", "有名的店未必总是好吃。"),
                    "Yūmei na mise ga itsumo oishii to wa kagiranai.")
            ),
            usageSituations = mt("Critical thinking, balanced arguments, academic essays.", "التفكير النقدي والنقاشات المتزنة.", "Débats, essais.", "Argumentation.", "Ensayos y debates.", "议论文、客观分析、反驳绝对观点。"),
            commonMistakes = "Cannot be used in affirmative (*〜とは限る is ungrammatical).",
            exceptions = "Often pairs with 必ずしも (必ずしも正しいとは限らない).",
            similarPatterns = listOf("〜わけではない"),
            detailedComparison = "〜わけではない = clarifies a misinterpretation ('it doesn't mean X'). 〜とは限らない = allows exceptions to a rule ('not always X').",
            memoryTip = "限らない = 'not limited strictly to that!'",
            exercise = exercise("「最新技術が必ずしも最適（＿＿＿）。」",
                listOf("とは限らない", "に違いない", "べきだ", "ばかりだ"), 0,
                mt("必ずしも pairs naturally with とは限らない ('not necessarily').", "必ずしも تقترن بـ とは限らない.", "必ずしも + とは限らない.", "必ずしも + とは限らない.", "必ずしも + とは限らない.", "必ずしも常与とは限らない呼应。")),
            prerequisites = listOf("g_n3_001"),
            relatedIds = listOf("g_n3_001", "g_n2_012")
        ),
        lesson(
            id = "g_n2_016", orderIndex = 16, level = JlptLevel.N2,
            name = "〜ないわけにはいかない (Cannot Afford Not To)", structure = "V(ない-stem) + ないわけにはいかない",
            formation = "V(ない-form) + わけにはいかない", topic = "Obligation",
            meaning = mt("cannot afford not to; have no choice but to", "لا يمكنني ألا أفعل / لا مفر من أن أفعل", "ne pas pouvoir s'empêcher de / être obligé de", "nicht umhinkönnen", "no poder dejar de", "不能不……；只好……"),
            explanation = mt(
                "Double negative expressing strong social, moral, or practical obligation: 'Because I promised, I have no choice but to go' (行かないわけにはいかない).",
                "نفي مزدوج يعبّر عن التزام أخلاقي أو اجتماعي قوي (لا أستطيع ألا أذهب).",
                "Double négation exprimant une forte obligation morale ou sociale.",
                "Doppelte Verneinung für moralische/soziale Pflicht.",
                "Doble negación de obligación moral o social.",
                "双重否定，因责任、道义或情面而“不能不……”。"
            ),
            politeForm = "約束したので行かないわけにはいきません。", casualForm = "試験前だから勉強しないわけにはいかない。",
            positiveForm = "〜ないわけにはいかない", negativeForm = "〜わけにはいかない",
            conjugations = listOf(
                conj("Duty", "断らないわけにはいかない", "参加しないわけにはいかない")
            ),
            examples = listOf(
                ex("部長から頼まれた以上、引き受けないわけにはいかない。", "部長[ぶちょう]から頼[たの]まれた以上[いじょう]、引[ひ]き受[う]けないわけにはいかない。",
                    mt("Since the manager asked me, I have no choice but to accept.", "ما دام المدير طلب مني ذلك، لا مفر من قبول المهمة.", "Puisque le chef l'a demandé, impossible de refuser.", "Da der Chef mich gebeten hat, muss ich zusagen.", "Como me lo pidió el jefe, no puedo negarme.", "既然部长拜托了，我就不能不接下。"),
                    "Buchō kara tanomareta ijō, hikiukenai wake ni wa ikanai.")
            ),
            usageSituations = mt("Workplace commitments, social duty, promises.", "التزامات العمل والوعود الاجتماعية.", "Devoir social ou pro.", "Pflichtgefühl.", "Deber social.", "职场责任、承诺、情面。"),
            commonMistakes = "Verify polarity! 行かないわけにはいかない = MUST go. 行くわけにはいかない = CANNOT go.",
            exceptions = "In polite formal contexts, いきません is standard.",
            similarPatterns = listOf("〜わけにはいかない", "〜ざるを得ない"),
            detailedComparison = "〜ざるを得ない = slightly colder/literary compulsion. 〜ないわけにはいかない = emphasizes social duty/circumstance.",
            memoryTip = "Not-go is impossible = MUST go!",
            exercise = exercise("「大切な試験があるので、今日は勉強（＿＿＿）。」",
                listOf("しないわけにはいかない", "するわけにはいかない", "しないはずだ", "する必要がない"), 0,
                mt("Must study due to important exam → しないわけにはいかない.", "يجب أن أدرس ← しないわけにはいかない.", "Obligé d'étudier → しないわけにはいかない.", "Muss lernen → しないわけにはいかない.", "Debo estudiar → しないわけにはいかない.", "因重要考试不能不学习，用しないわけにはいかない。")),
            prerequisites = listOf("g_n3_002", "g_n3_016"),
            relatedIds = listOf("g_n2_011")
        ),
        lesson(
            id = "g_n2_017", orderIndex = 17, level = JlptLevel.N2,
            name = "〜上で / 〜上に (Upon / Moreover)", structure = "V(た)/Nの + 上で | Plain + 上に",
            formation = "V(た)/Nの + 上で (after doing / regarding) | Plain + 上に (moreover, stacking)", topic = "Formal Expressions",
            meaning = mt("after doing; in terms of | moreover; on top of that", "بعد أن / من حيث | علاوة على ذلك", "après / en termes de | de plus", "nachdem / hinsichtlich | überdies", "tras / en cuanto a | además", "在……基础上／在……方面 | 而且／加之"),
            explanation = mt(
                "Compare the particles! 上で sets a prerequisite step ('after confirming, proceed') or domain ('in terms of health'). 上に stacks two matching positives or two negatives ('cheap AND delicious!').",
                "قارن الحرفين: 上で تعني بعد إتمام خطوة أو من حيث مجال، و上に تضيف صفة ثانية مطابقة (رخيص وفوق ذلك لذيذ).",
                "上で = étape préalable / domaine ; 上に = en plus (addition).",
                "上で = Voraussetzung / Bereich; 上に = außerdem.",
                "上で = tras / aspecto; 上に = además.",
                "上で表“在……之后/在……方面”；上に表递进叠加“而且”。"
            ),
            politeForm = "よく考えた上で決めてください。", casualForm = "ここは静かな上に駅からも近い。",
            positiveForm = "〜上で / 〜上に", negativeForm = "N/A",
            conjugations = listOf(
                conj("Step / Aspect", "確認した上で", "健康の上で"),
                conj("Stacking", "美味しい上に安い", "雨の上に風も強い")
            ),
            examples = listOf(
                ex("規約を確認した上で、同意ボタンを押してください。", "規約[きやく]を確認[かくにん]した上[うえ]で、同意[どうい]ボタンを押[お]してください。",
                    mt("After reviewing the terms, please press the agree button.", "بعد مراجعة الشروط، يرجى الضغط على زر الموافقة.", "Après avoir lu les conditions, cliquez sur accepter.", "Bestätigen Sie nach Prüfung der Bedingungen.", "Tras revisar los términos, pulsa aceptar.", "请确认条款后再点击同意按钮。"),
                    "Kiyaku o kakunin shita ue de, dōi botan o oshite kudasai.")
            ),
            usageSituations = mt("Legal notices, onboarding flows, reviews, polite recommendations.", "الشروط والأحكام والمراجعات.", "Conditions, avis.", "AGB, Bewertungen.", "Términos y reseñas.", "协议说明、操作步骤、评价叠加。"),
            commonMistakes = "Don't mix positive and negative with 上に (*美味しい上に高い sounds unnatural; use が).",
            exceptions = "Also written in formal kana: 〜たうえで.",
            similarPatterns = listOf("〜たあとで", "〜ばかりか"),
            detailedComparison = "上で = prerequisite action or perspective. 上に = additive stacking ('and on top of that').",
            memoryTip = "で = standing ON the step before acting; に = piling more ON top!",
            exercise = exercise("「この旅館は料理が美味しい（＿＿＿）、温泉も最高だ。」",
                listOf("上に", "上で", "わりに", "ものの"), 0,
                mt("Stacking two positive qualities → 上に.", "إضافة ميزة إيجابية أخرى ← 上に.", "Addition positive → 上に.", "Aufzählung → 上に.", "Suma positiva → 上に.", "两项优点叠加用上に。")),
            prerequisites = listOf("g_n4_006", "g_n3_018"),
            relatedIds = listOf("g_n2_004")
        ),
        lesson(
            id = "g_n2_018",
            orderIndex = 18,
            level = JlptLevel.N2,
            name = "〜にかかわらず (Regardless Of)",
            structure = "N / V(dict.) V(ない) / Question + かにかかわらず",
            formation = "Noun (often pairs like 昼夜, 多少, 男女) or V/Adj opposite pair + にかかわらず",
            topic = "Formal Logic",
            meaning = mt(
                "Regardless of; irrespective of; no matter whether A or B.",
                "بغضّ النظر عن؛ سواء كان (أ) أم (ب).",
                "Indépendamment de ; quel que soit.",
                "Unabhängig von; ungeachtet.",
                "Independientemente de; sin importar.",
                "不管……；无论……（不区分条件，结果一律相同）。"
            ),
            explanation = mt(
                "Attach にかかわらず to opposing pairs (晴れるか雨かにかかわらず, 経験の有無にかかわらず) or single abstract nouns covering a spectrum (年齢, 国籍, 天候). Very common in public rules, policies, and announcements.",
                "تُلصق にかかわらず بزوج من الخيارات المتقابلة أو اسم شامل (العمر، الجنسية، الطقس) لبيان أن الحكم واحد لا يتغير. شائعة في السياسات واللوائح.",
                "Attaché à une paire opposée ou un nom global (âge, météo), にかかわらず signifie que la règle s'applique à tous sans exception.",
                "Mit Begriffspaaren oder abstrakten Nomen (Alter, Wetter) bedeutet にかかわらず, dass die Regel für alle gilt.",
                "Con pares opuestos o sustantivos generales (edad, clima), indica que la norma aplica sin distinción.",
                "接在对立选项（如是否、多少）或涵盖范围的名词（如年龄、国籍、天气）后，表示一视同仁。常见于规则与公告。"
            ),
            politeForm = "年齢にかかわらず、どなたでも応募できます。",
            casualForm = "年齢にかかわらず、誰でも応募できる。",
            positiveForm = "天候にかかわらず、予定通り開催します。",
            negativeForm = "理由のいかんにかかわらず、返金できません。",
            conjugations = listOf(
                conj("Single noun", "国籍にかかわらず", "国籍にかかわらず"),
                conj("Opposite pair", "出席するしないにかかわらず", "来る来ないにかかわらず"),
                conj("Noun modifier", "結果にかかわらない評価", "〜にかかわる問題")
            ),
            examples = listOf(
                ex("経験の有無にかかわらず、意欲のある方を歓迎します。", "経験[けいけん]の有無[うむ]にかかわらず、意欲[いよく]のある方[かた]を歓迎[かんげい]します。",
                    mt("Regardless of whether you have experience, we welcome motivated applicants.", "بغض النظر عن الخبرة، نرحّب بالمتقدمين ذوي الحماس.", "Avec ou sans expérience, nous accueillons les personnes motivées.", "Unabhängig von Erfahrung sind motivierte Bewerber willkommen.", "Sin importar la experiencia, damos la bienvenida a personas motivadas.", "无论是否有经验，都欢迎有干劲的人。"),
                    "Keiken no umu ni kakawarazu, iyoku no aru kata o kangei shimasu."),
                ex("雨天にかかわらず、運動会は実施される予定です。", "雨天[うてん]にかかわらず、運動会[うんどうかい]は実施[じっし]される予定[よてい]です。",
                    mt("Regardless of rain, the sports day is scheduled to take place.", "بغض النظر عن هطول المطر، سيُقام اليوم الرياضي في موعده.", "Qu'il pleuve ou non, la fête sportive aura lieu.", "Unabhängig vom Regen findet das Sportfest statt.", "Independientemente de la lluvia, se celebrará el día deportivo.", "无论是否下雨，运动会都将按计划举行。"),
                    "Uten ni kakawarazu, undōkai wa jisshi sareru yotei desu.")
            ),
            usageSituations = mt("Job postings, event notices, terms & conditions, formal rules.", "إعلانات الوظائف واللوائح والشروط.", "Offres d'emploi, règlements.", "Stellenanzeigen, Regeln.", "Ofertas de trabajo, normas.", "招聘启事、活动通知、规章制度。"),
            commonMistakes = "Do not confuse 〜にもかかわらず ('despite' a specific fact) with 〜にかかわらず ('regardless of' any option).",
            exceptions = "Also seen with 〜かどうかにかかわらず for yes/no clauses.",
            similarPatterns = listOf("〜にもかかわらず", "〜を問わず", "〜いかんによらず"),
            detailedComparison = "にもかかわらず = 'in spite of (known fact)'. にかかわらず = 'regardless of (range/choice)'.",
            memoryTip = "かかわる = be tied/involved → にかかわらず = NOT tied to it at all!",
            exercise = exercise("「勝つか負けるか（＿＿＿）、最後まで全力を尽くそう。」",
                listOf("にかかわらず", "にもかかわらず", "ばかりに", "ものの"), 0,
                mt("Opposite pair (win or lose) takes にかかわらず.", "الزوج المتقابل (فوز أو خسارة) يأخذ にかかわらず.", "Paire opposée → にかかわらず.", "Gegensatzpaar → にかかわらず.", "Par opuesto → にかかわらず.", "正反并列用にかかわらず。")),
            prerequisites = listOf("g_n2_001", "g_n4_025"),
            relatedIds = listOf("g_n2_001", "g_n1_010")
        ),
        lesson(
            id = "g_n2_019",
            orderIndex = 19,
            level = JlptLevel.N2,
            name = "〜かねない (Risk of Doing Something Bad)",
            structure = "V(ます-stem) + かねない",
            formation = "Verb ます-stem + かねない (always warns of an undesirable outcome)",
            topic = "Warning & Risk",
            meaning = mt(
                "Might easily; runs the risk of; could very well end up (undesirable result).",
                "قد يؤدّي بسهولة إلى؛ يُخشى أن يحدث (نتيجة غير مرغوبة).",
                "Risquer de ; être susceptible de provoquer (négatif).",
                "Könnte leicht; läuft Gefahr (negatives Ergebnis).",
                "Podría fácilmente; corre el riesgo de (resultado negativo).",
                "很有可能会……；搞不好会……（担忧不好的后果）。"
            ),
            explanation = mt(
                "Attaching かねない to a verb stem warns that a regrettable or dangerous consequence is realistically possible if caution isn't taken. Contrast with 〜かねる ('cannot bring oneself to / unable to').",
                "إضافة かねない لجذر الفعل تحذّر من احتمال حقيقي لوقوع نتيجة سلبية أو خطيرة ما لم يتم الحذر.",
                "V(stem) + かねない avertit d'un risque réaliste et regrettable si l'on ne fait pas attention.",
                "V(Stamm) + かねない warnt vor einer realistischen unerwünschten Folge.",
                "V(raíz) + かねない advierte sobre un riesgo real de consecuencia negativa.",
                "动词ます形词干＋かねない用于警示某种不好的后果很有可能发生。"
            ),
            politeForm = "このままでは大きな事故になりかねません。",
            casualForm = "このままでは大きな事故になりかねない。",
            positiveForm = "一言が誤解を招きかねない。",
            negativeForm = "N/A (かねない itself carries the warning nuance).",
            conjugations = listOf(
                conj("Warning", "故障しかねない", "故障しかねない"),
                conj("Formal", "問題に発展しかねません", "問題に発展しかねない"),
                conj("Noun modifier", "取り返しのつかない事態を招きかねない発言", "〜かねない発言")
            ),
            examples = listOf(
                ex("不注意な発言は大きな誤解を招きかねない。", "不注意[ふちゅうい]な発言[はつげん]は大[おお]きな誤解[ごかい]を招[まね]きかねない。",
                    mt("A careless remark could easily invite a huge misunderstanding.", "قد يتسبّب تصريح غير حذر في سوء فهم كبير.", "Un propos imprudent risque de créer un malentendu.", "Eine unbedachte Bemerkung kann ein Missverständnis auslösen.", "Un comentario descuidado podría causar un malentendido.", "不慎的发言搞不好会引发巨大误会。"),
                    "Fuchūi na hatsugen wa ōkina gokai o manekikanenai."),
                ex("無理を続けると体調を崩しかねませんよ。", "無理[むり]を続[つづ]けると体調[たいちょう]を崩[くず]しかねませんよ。",
                    mt("If you keep overworking, you could easily ruin your health.", "إذا واصلت إرهاق نفسك فقد تتدهور صحتك.", "Si vous forcez trop, vous risquez de tomber malade.", "Wenn Sie sich überanstrengen, leiden Sie womöglich.", "Si sigues forzándote, podrías enfermar.", "继续硬撑的话，搞不好会把身体搞垮。"),
                    "Muri o tsuzukeru to taichō o kuzushikanemasen yo.")
            ),
            usageSituations = mt("Risk assessments, news commentary, safety warnings, friendly cautions.", "تقييم المخاطر والتحذيرات الصحفية والنصائح.", "Mises en garde, presse.", "Warnungen, Risikoanalyse.", "Advertencias y análisis.", "风险提示、新闻评论、安全警告。"),
            commonMistakes = "Never use 〜かねない for happy possibilities (*合格しかねない is incorrect — only negative/risky outcomes!).",
            exceptions = "Its affirmative sibling 〜かねる means 'unable to / hesitate to' (お答えしかねます).",
            similarPatterns = listOf("〜おそれがある", "〜かもしれない"),
            detailedComparison = "〜かもしれない = neutral possibility (good or bad). 〜かねない = active danger warning (bad only).",
            memoryTip = "Double negative 'not unable to happen' → very real DANGER of happening!",
            exercise = exercise("「確認を怠ると、重大なミスにつながり（＿＿＿）。」",
                listOf("かねない", "かねる", "にすぎない", "わけがない"), 0,
                mt("Warning of a serious mistake if careless → 〜かねない.", "تحذير من خطر حدوث خطأ جسيم ← 〜かねない.", "Risque d'erreur grave → 〜かねない.", "Gefahr eines Fehlers → 〜かねない.", "Riesgo de error grave → 〜かねない.", "警告疏忽可能导致严重失误用〜かねない。")),
            prerequisites = listOf("g_n5_010", "g_n3_003"),
            relatedIds = listOf("g_n3_003", "g_n2_011")
        ),
        lesson(
            id = "g_n2_020",
            orderIndex = 20,
            level = JlptLevel.N2,
            name = "〜を問わず (Regardless Of / Irrespective Of)",
            structure = "Noun + を問わず",
            formation = "Attach を問わず directly to a noun expressing a pair, range, or category",
            topic = "Concession",
            meaning = mt(
                "Regardless of; without asking about; irrespective of.",
                "بغض النظر عن؛ دون اعتبار لـ.",
                "Indépendamment de ; sans distinction de.",
                "Unabhängig von; ungeachtet.",
                "Independientemente de; sin importar.",
                "不论……；不管……（书面正式表达）。"
            ),
            explanation = mt(
                "Formal expression common in job postings, rules, and announcements meaning a condition or category makes no difference.",
                "تعبير رسمي شائع في إعلانات الوظائف واللوائح يعني أن الشرط أو الفئة لا تشكل فرقاً.",
                "Expression formelle fréquente dans les annonces d'emploi et règlements.",
                "Formeller Ausdruck in Stellenanzeigen und Richtlinien.",
                "Expresión formal frecuente en ofertas de empleo y normas.",
                "多用于招聘启事、规章制度与通告，表示不受某种条件或类别限制。"
            ),
            politeForm = "年齢や経験を問わず、どなたでも応募できます。",
            casualForm = "昼夜を問わず営業している。",
            positiveForm = "国内外を問わず、多くのファンが訪れます。",
            negativeForm = "理由のいかんを問わず、遅刻は認めません。",
            conjugations = listOf(
                conj("Scope", "男女を問わず", "男女を問わず"),
                conj("Time", "昼夜を問わず", "昼夜を問わず"),
                conj("Origin", "国籍を問わず", "国籍を問わず"),
                conj("Formal", "理由を問わず", "理由を問わず")
            ),
            examples = listOf(
                ex("この講座は、年齢や性別を問わず誰でも参加できます。", "この講座[こうざ]は、年齢[ねんれい]や性別[せいべつ]を問[と]わず誰[だれ]でも参加[さんか]できます。",
                    mt("Anyone can join this course regardless of age or gender.", "يمكن للجميع المشاركة في هذه الدورة بغض النظر عن العمر أو الجنس.", "Tout le monde peut suivre ce cours, quel que soit l'âge ou le sexe.", "Jeder kann unabhängig von Alter oder Geschlecht teilnehmen.", "Cualquiera puede participar sin importar edad ni género.", "本课程不论年龄性别，任何人都可以参加。"),
                    "Kono kōza wa, nenrei ya seibetsu o towazu dare demo sanka dekimasu."),
                ex("そのコンビニは昼夜を問わず開いていて便利です。", "そのコンビニは昼夜[ちゅうや]を問[と]わず開[あ]いていて便利[べんり]です。",
                    mt("That convenience store is open day and night, which is convenient.", "ذلك المتجر مفتوح ليلاً ونهاراً مما يجعله مريحاً.", "Cette supérette est ouverte jour et nuit, c'est pratique.", "Dieser Laden ist Tag und Nacht geöffnet.", "Esa tienda abre día y noche, es muy práctica.", "那家便利店不分昼夜营业，非常方便。"),
                    "Sono konbini wa chūya o towazu aite ite benri desu.")
            ),
            usageSituations = mt("Job ads, public notices, eligibility criteria, and formal rules.", "إعلانات الوظائف والبيانات العامة وشروط القبول.", "Offres d'emploi, règlements.", "Stellenanzeigen, Regeln.", "Ofertas laborales, avisos.", "招聘启事、报名条件、规章通告。"),
            commonMistakes = "Only attach to nouns (not directly to verbs); pair contrasts like 晴雨を問わず or 経験の有無を問わず.",
            exceptions = "Derived from the classical negative of 問う (without asking/questioning).",
            similarPatterns = listOf("〜にかかわらず", "〜いかんによらず"),
            detailedComparison = "〜を問わず takes only nouns and means 'without asking about'. 〜にかかわらず works with verbs too (行く行かないにかかわらず).",
            memoryTip = "問わ(ask) + ず(without) = 'without even asking about it!'.",
            exercise = exercise("「この仕事は、経験の有無（＿＿＿）ご応募いただけます。」",
                listOf("を問わず", "に限らず", "に応じて", "に基づいて"), 0,
                mt("Meaning 'regardless of whether you have experience' → を問わず.", "بغض النظر عن توفر الخبرة ← を問わず.", "Sans distinction → を問わず.", "Unabhängig von → を問わず.", "Sin importar → を問わず.", "表示“不论是否有经验”用を問わず。")),
            prerequisites = listOf("g_n2_018"),
            relatedIds = listOf("g_n1_010")
        ),
        lesson(
            id = "g_n2_021",
            orderIndex = 21,
            level = JlptLevel.N2,
            name = "〜かねる (Cannot / Unable To — Polite)",
            structure = "V(ます-stem) + かねる",
            formation = "Attach かねる to the ます-stem of a verb (often in humble お〜しかねる form)",
            topic = "Polite Refusal",
            meaning = mt(
                "Be unable to; find it difficult to (polite business refusal).",
                "لا يمكن؛ يصعب عليّ (رفض رسمي ومهذب في الأعمال).",
                "Être dans l'incapacité de (refus poli).",
                "Nicht können; außerstande sein (höfliche Ablehnung).",
                "No poder; verse imposibilitado (negativa cortés).",
                "难以……；不便……（商务礼貌拒绝）。"
            ),
            explanation = mt(
                "A refined way to refuse requests in customer service, banking, or corporate emails without sounding harsh like 〜できません.",
                "أسلوب مهذب لرفض الطلبات في خدمة العملاء والشركات بدلاً من الصيغة الحادة 〜できません.",
                "Manière polie de refuser une demande en contexte professionnel.",
                "Höfliche Ablehnung im Kundenservice und Geschäftsleben.",
                "Forma cortés de rechazar peticiones en ámbitos profesionales.",
                "在客服、商务邮件中委婉拒绝请求的表达，比〜できません更得体。"
            ),
            politeForm = "そのご質問にはお答えしかねます。",
            casualForm = "ちょっと引き受けかねる。",
            positiveForm = "ご要望に沿いかねます。",
            negativeForm = "その点については同意しかねます。",
            conjugations = listOf(
                conj("Customer service", "お答えしかねます", "答えかねる"),
                conj("Refund refusal", "返品はお受けしかねます", "受けかねる"),
                conj("Disagreement", "賛成しかねます", "賛成しかねる"),
                conj("Past", "判断しかねました", "判断しかねた")
            ),
            examples = listOf(
                ex("個人情報のため、お電話ではお答えしかねます。", "個人情報[こじんじょうほう]のため、お電話[でんわ]ではお答[こた]えしかねます。",
                    mt("Due to privacy policy, we cannot answer that over the phone.", "نظراً لخصوصية البيانات، يتعذّر علينا الإجابة عبر الهاتف.", "Pour des raisons de confidentialité, nous ne pouvons répondre par téléphone.", "Aus Datenschutzgründen können wir telefonisch keine Auskunft geben.", "Por privacidad, no podemos responder por teléfono.", "因涉及个人信息，不便在电话中予以答复。"),
                    "Kojin jōhō no tame, o-denwa de wa o-kotae shikanemasu."),
                ex("条件が厳しすぎるため、この契約には同意しかねる。", "条件[じょうけん]が厳[きび]しすぎるため、この契約[けいやく]には同意[どうい]しかねる。",
                    mt("Because the terms are too strict, I cannot agree to this contract.", "نظراً لصرامة الشروط، لا أستطيع الموافقة على هذا العقد.", "Les conditions étant trop strictes, je ne peux accepter ce contrat.", "Da die Bedingungen zu streng sind, kann ich nicht zustimmen.", "Como las condiciones son demasiado estrictas, no puedo aceptar.", "由于条件过于苛刻，我难以同意这份合同。"),
                    "Jōken ga kibishisugiru tame, kono keiyaku ni wa dōi shikaneru.")
            ),
            usageSituations = mt("Customer support, formal business declines, legal notices, and polite disagreement.", "دعم العملاء واعتذارات العمل الرسمية والاختلاف المهذب.", "Support client, refus professionnels.", "Kundenservice, geschäftliche Absagen.", "Atención al cliente, negativas formales.", "客服应答、商务拒信、礼貌反对。"),
            commonMistakes = "Never confuse 〜かねる (polite refusal) with 〜かねない (danger of something bad happening)!",
            exceptions = "Almost always paired with voluntary human actions (お答えする, 同意する, 判断する).",
            similarPatterns = listOf("〜かねない", "〜がたい"),
            detailedComparison = "〜かねる = 'we regretfully cannot'. 〜かねない = 'there is a risk it might happen'.",
            memoryTip = "Affirmative 〜かねる is a polite 'NO'; negative 〜かねない is a warning 'MIGHT!'.",
            exercise = exercise("「申し訳ありませんが、返品には応じ（＿＿＿）。」",
                listOf("かねます", "かねません", "にすぎません", "ざるを得ません"), 0,
                mt("Polite business refusal uses 〜かねます.", "الرفض الرسمي المهذب يستخدم 〜かねます.", "Refus poli → 〜かねます.", "Höfliche Absage → 〜かねます.", "Negativa cortés → 〜かねます.", "商务礼貌拒绝用〜かねます。")),
            prerequisites = listOf("g_n2_019"),
            relatedIds = listOf("g_n2_019")
        ),
        lesson(
            id = "g_n2_022",
            orderIndex = 22,
            level = JlptLevel.N2,
            name = "〜つつある (Gradually Becoming / In the Process Of)",
            structure = "V(ます-stem) + つつある",
            formation = "Attach つつある to the ます-stem of a verb expressing change or progression",
            topic = "Aspect",
            meaning = mt(
                "In the process of; gradually becoming; steadily changing.",
                "في طور؛ يتجه تدريجياً نحو التغيّر.",
                "Être en train de ; évoluer progressivement vers.",
                "Im Begriff sein; sich allmählich entwickeln.",
                "Estar en proceso de; ir cambiando gradualmente.",
                "正在逐渐……；处于……的过程中。"
            ),
            explanation = mt(
                "Formal written counterpart to 〜てきている / 〜ている, describing a macro trend or slow ongoing transformation.",
                "المقابل الرسمي المكتوب لـ 〜てきている لوصف تغيّر تدريجي أو اتجاه عام مستمر.",
                "Équivalent formel de 〜てきている pour une évolution progressive.",
                "Formelles Pendant zu 〜てきている für laufende Veränderungen.",
                "Equivalente formal de 〜てきている para un cambio gradual.",
                "〜てきている的书面正式表达，常用于描述正在持续推进的宏观变化或趋势。"
            ),
            politeForm = "景気は少しずつ回復しつつあります。",
            casualForm = "状況が変わりつつある。",
            positiveForm = "再生可能エネルギーが普及しつつある。",
            negativeForm = "事態はまだ安定しつつあるとは言えない。",
            conjugations = listOf(
                conj("Recovery", "回復しつつある", "回復しつつある"),
                conj("Change", "変化しつつある", "変化しつつある"),
                conj("Disappear", "消えつつある", "消えつつある"),
                conj("Polite", "進みつつあります", "進みつつある")
            ),
            examples = listOf(
                ex("地域の伝統的な文化が、徐々に失われつつある。", "地域[ちいき]の伝統的[でんとうてき]な文化[ぶんか]が、徐々[じょじょ]に失[うしな]われつつある。",
                    mt("Local traditional culture is gradually being lost.", "تتلاشى الثقافة التقليدية المحلية تدريجياً.", "La culture traditionnelle locale disparaît peu à peu.", "Die lokale Tradition geht allmählich verloren.", "La cultura tradicional local se está perdiendo poco a poco.", "当地的传统文化正在逐渐消失。"),
                    "Chiiki no dentōteki na bunka ga, jojo ni ushinawaretsutsu aru."),
                ex("AI技術の進歩により、働き方が大きく変わりつつあります。", "AI技術[ぎじゅつ]の進歩[しんぽ]により、働[はたら]き方[かた]が大[おお]きく変[か]わりつつあります。",
                    mt("Due to advances in AI, the way we work is steadily changing.", "بفضل تقدّم تقنيات الذكاء الاصطناعي تتغير أساليب العمل تدريجياً.", "Avec les progrès de l'IA, nos méthodes de travail évoluent.", "Durch KI-Fortschritte wandelt sich die Arbeitswelt stetig.", "Gracias al avance de la IA, la forma de trabajar está cambiando.", "随着AI技术进步，工作方式正在发生深刻变化。"),
                    "AI gijutsu no shinpo ni yori, hatarakikata ga ōkiku kawaritsutsu arimasu.")
            ),
            usageSituations = mt("Economic reports, news analysis, environmental essays, and social commentary.", "التقارير الاقتصادية وتحليلات الأخبار والمقالات البيئية والاجتماعية.", "Rapports économiques, presse, essais.", "Wirtschaftsberichte, Presse, Essays.", "Informes económicos, prensa, ensayos.", "经济报告、新闻评论、环境及社会趋势分析。"),
            commonMistakes = "Use only with change-of-state verbs (変わる, 増える, 消える), never instant states (ある, 知っている).",
            exceptions = "Often paired with adverbs like 徐々 (gradually) or 少しずつ.",
            similarPatterns = listOf("〜てきている", "〜つつ"),
            detailedComparison = "〜つつ = 'while doing A, do B'. 〜つつある = 'gradually in the midst of changing'.",
            memoryTip = "つつ (ongoing) + ある (exists) = 'that change is actively underway right now!'.",
            exercise = exercise("「長い工事がようやく終わりに（＿＿＿）。」",
                listOf("近づきつつある", "近づきつつない", "近づくつつある", "近づいてつつある"), 0,
                mt("Attach つつある to the ます-stem 近づき.", "أضف つつある إلى جذع ます (近づき).", "Base ます 近づき + つつある.", "ます-Stamm 近づき + つつある.", "Raíz ます 近づき + つつある.", "接つつある需用ます形词干：近づきつつある。")),
            prerequisites = listOf("g_n2_003"),
            relatedIds = listOf("g_n3_015", "g_n2_003")
        ),
        lesson(
            id = "g_n2_023", orderIndex = 23, level = JlptLevel.N2,
            name = "〜に反して (Contrary To)",
            structure = "N + に反して / に反する N",
            formation = "Attach に反して before a clause (or に反する before a noun). Common nouns: 予想, 期待, 意志, ルール.",
            topic = "Contrast & Opposition",
            meaning = mt("contrary to / against", "على عكس / خلافاً لـ", "contrairement à", "entgegen / wider", "contrario a", "与……相反；违背……"),
            explanation = mt("Signals that reality turned out sharply opposite to expectations, forecasts, wishes, or regulations.", "تشير إلى أن الواقع جاء معاكساً تماماً للتوقعات أو الرغبات أو القواعد.", "Indique un résultat opposé aux attentes ou aux règles.", "Zeigt das Gegenteil von Erwartungen oder Regeln.", "Indica lo opuesto a expectativas o reglas.", "表示结果与预期、期待、意愿或规定截然相反。"),
            politeForm = "予想に反して晴れでした", casualForm = "予想に反して晴れた",
            positiveForm = "期待に反して失敗した", negativeForm = "N/A",
            conjugations = listOf(conj("Clause", "予想に反して成功した", "意志に反して従った"), conj("Modifier", "事実に反する記事", "法律に反する行為")),
            examples = listOf(
                ex("天気予報に反して、今日は朝から快晴だ。", "天気予報[てんきよほう]に反[はん]して、今日[きょう]は朝[あさ]から快晴[かいせい]だ。", mt("Contrary to the weather forecast, today has been clear since morning.", "على عكس النشرة الجوية، السماء صافية منذ الصباح.", "Contrairement à la météo, il fait beau.", "Entgegen der Vorhersage ist es klar.", "Al contrario del pronóstico, está despejado.", "与天气预报相反，今天从早上起一直晴朗。")),
                ex("事実に反する報道は訂正されるべきだ。", "事実[じじつ]に反[はん]する報道[ほうどう]は訂正[ていせい]されるべきだ。", mt("Reports contrary to fact should be corrected.", "يجب تصحيح التقارير المخالفة للحقيقة.", "Les informations fausses doivent être corrigées.", "Falsche Berichte müssen korrigiert werden.", "Las noticias falsas deben corregirse.", "违背事实的报道应当予以更正。"))
            ),
            usageSituations = mt("News writing, academic analysis, formal disagreement.", "الأخبار والتحليل الأكاديمي والاعتراض الرسمي.", "Presse, analyse.", "Nachrichten, Analyse.", "Prensa, análisis.", "新闻、评论及正式表述。"),
            commonMistakes = "Use に反する (not に反して) directly before a noun.",
            exceptions = "Can also express violating rules/ethics (規定に反する).",
            similarPatterns = listOf("〜にもかかわらず", "〜とは逆に"),
            detailedComparison = "〜にもかかわらず means 'despite A'; 〜に反して means 'directly opposing expectation/standard A'.",
            memoryTip = "反 (reverse/oppose) flips the expectation upside down!",
            exercise = exercise("Contrary to everyone's expectations, the rookie won: みんなの予想（　）、新人が勝った。", listOf("に反して", "に応じて", "に沿って", "に基づいて"), 0, mt("Use 〜に反して for 'contrary to'.", "استخدم 〜に反して بمعنى «على عكس».", "〜に反して = contrairement à.", "〜に反して = entgegen.", "〜に反して = contrario a.", "“与……相反”用〜に反して。")),
            prerequisites = listOf("g_n2_001"),
            relatedIds = listOf("g_n2_001", "g_n2_007")
        ),
        lesson(
            id = "g_n2_024", orderIndex = 24, level = JlptLevel.N2,
            name = "〜ぬく (See Through To The End)",
            structure = "V(ます-stem) + ぬく",
            formation = "Attach ぬく (貫く) directly to a verb's ます-stem (e.g., やりぬく, 考えぬく, 走りぬく).",
            topic = "Effort & Completion",
            meaning = mt("to carry through to the very end", "يُتمّ حتى النهاية رغم الصعاب", "mener jusqu'au bout", "bis zum Ende durchhalten", "llevar hasta el final", "坚持到底；做透"),
            explanation = mt("Highlights stubborn perseverance or thoroughness — finishing a difficult action completely despite fatigue or obstacles.", "يبرز المثابرة القوية وإتمام عمل شاق حتى نهايته رغم العقبات.", "Insiste sur la persévérance jusqu'au bout.", "Betont Durchhaltevermögen bis zum Schluss.", "Enfatiza constancia hasta el final.", "强调克服困难、彻底将某事坚持到底。"),
            politeForm = "最後まで走りぬきました", casualForm = "最後まで走りぬいた",
            positiveForm = "考えぬいた結論", negativeForm = "N/A",
            conjugations = listOf(conj("Past", "やりぬきました", "やりぬいた"), conj("Passive", "鍛えぬかれた", "選びぬかれた")),
            examples = listOf(
                ex("苦しくても最後までマラソンを走りぬいた。", "苦[くる]しくても最後[さいご]までマラソンを走[はし]りぬいた。", mt("Even though it was painful, I ran the marathon all the way to the finish.", "رغم التعب، أكملت الماراثون حتى خط النهاية.", "Malgré la douleur, j'ai fini le marathon.", "Trotz Schmerzen lief ich den Marathon zu Ende.", "Aunque dolía, terminé la maratón.", "即使很痛苦，我也坚持跑完了马拉松。")),
                ex("専門家が選びぬいた高品質な素材です。", "専門家[せんもんか]が選[えら]びぬいた高品質[こうひんしつ]な素材[そざい]です。", mt("These are high-quality materials meticulously handpicked by experts.", "إنها مواد عالية الجودة منتقاة بعناية الخبراء.", "Des matériaux sélectionnés avec soin.", "Von Experten sorgfältig ausgewählte Stoffe.", "Materiales elegidos cuidadosamente.", "这是专家们精挑细选出的高品质材料。"))
            ),
            usageSituations = mt("Sports, long projects, careful deliberation, craftsmanship.", "الرياضة والمشاريع الطويلة والإتقان.", "Sport, persévérance.", "Sport, Ausdauer.", "Deporte, esfuerzo.", "运动、攻坚、深思熟虑、精选。"),
            commonMistakes = "Don't attach to dictionary form (*走るぬく× → 走りぬく○).",
            exceptions = "Also written in kanji as 〜抜く.",
            similarPatterns = listOf("〜きる", "〜終わる"),
            detailedComparison = "〜終わる simply finishes; 〜きる emphasizes 100% completion; 〜ぬく emphasizes overcoming struggle to finish.",
            memoryTip = "抜く (pierce through) pushes right out the far side!",
            exercise = exercise("After thinking it through thoroughly, I decided: しっかり（　）決めた。", listOf("考えぬいて", "考えるぬいて", "考えたぬいて", "考えずに"), 0, mt("Attach ぬく to the ます-stem 考え → 考えぬいて.", "أضف ぬく إلى جذع ます (考え).", "Base ます 考え + ぬいて.", "ます-Stamm 考え + ぬいて.", "Raíz ます 考え + ぬいて.", "接ます形词干考え＋ぬいて。")),
            prerequisites = listOf("g_n4_033"),
            relatedIds = listOf("g_n4_033")
        ),
        lesson(
            id = "g_n2_025", orderIndex = 25, level = JlptLevel.N2,
            name = "〜を込めて (Filled With Emotion)",
            structure = "N (emotion/feeling) + を込めて / を込めた N",
            formation = "Attach を込めて (or を込めた before a noun) to nouns like 感謝, 愛, 願い, 心, 祈り.",
            topic = "Emotion & Formal Expression",
            meaning = mt("filled with / putting all one's (feeling) into", "مليء بـ / بكل (شعور)", "rempli de / avec tout son", "voller / mit viel", "lleno de / con todo", "饱含着；倾注着"),
            explanation = mt("A refined, heartfelt expression showing that an action, gift, message, or performance carries deep sincerity or emotion inside it.", "تعبير أنيق يدل على أن الهدية أو الرسالة أو العمل يحمل مشاعر صادقة في طياته.", "Expression élégante marquant la sincérité.", "Ausdruck tiefer Aufrichtigkeit.", "Expresa sinceridad profunda.", "书面及正式致意常用，表达在行动/礼物/话语中倾注真情。"),
            politeForm = "感謝を込めて贈ります", casualForm = "感謝を込めて贈る",
            positiveForm = "心を込めた料理", negativeForm = "N/A",
            conjugations = listOf(conj("Clause", "祈りを込めて歌った", "愛を込めて作った"), conj("Modifier", "感謝を込めた手紙", "願いを込めた飾り")),
            examples = listOf(
                ex("感謝の気持ちを込めて、花束を贈りました。", "感謝[かんしゃ]の気持[きも]ちを込[こ]めて、花束[はなたば]を贈[おく]りました。", mt("I presented a bouquet filled with gratitude.", "أهديت باقة زهور مليئة بالامتنان.", "J'ai offert un bouquet plein de gratitude.", "Ich überreichte einen Strauß voller Dank.", "Regalé un ramo lleno de gratitud.", "我怀着感激之情送出了一束花。")),
                ex("母が心を込めて作った料理が一番美味しい。", "母[はは]が心[こころ]を込[こ]めて作[つく]った料理[りょうり]が一番[いちばん]美味[おい]しい。", mt("Food my mother cooks with all her heart tastes the best.", "الطعام الذي تعدّه أمي من قلبها هو الألذ.", "Les plats préparés avec cœur sont les meilleurs.", "Mit Liebe gekochtes Essen schmeckt am besten.", "La comida hecha con cariño es la mejor.", "妈妈用心做的饭菜最好吃。"))
            ),
            usageSituations = mt("Speeches, gift cards, letters, culinary/artistic praise.", "الخطب والهدايا والرسائل والثناء.", "Discours, cartes, remerciements.", "Reden, Karten, Dank.", "Discursos, regalos.", "致辞、贺卡、感谢信及称赞匠心。"),
            commonMistakes = "Don't confuse with intansitive がこもる (心がこもった手紙○ vs 心を込めた手紙○).",
            exceptions = "Pair with positive, sincere nouns (感謝, 祈り, 愛情, 願い).",
            similarPatterns = listOf("〜を中心に", "〜をもって"),
            detailedComparison = "心を込めて focuses on the giver's active effort; 心がこもった focuses on the warmth felt in the finished object.",
            memoryTip = "込める = pack emotion neatly inside a gift!",
            exercise = exercise("She wrote the letter with all her heart: 心を（　）手紙を書いた。", listOf("込めて", "こもって", "反して", "抜いて"), 0, mt("With particle を, use transitive 込めて.", "مع الأداة を نستخدم الفعل المتعدي 込めて.", "Avec を : transitif 込めて.", "Mit を: transitives 込めて.", "Con を: transitivo 込めて.", "宾语心后接を，须用他动词込めて。")),
            prerequisites = listOf("g_n2_017"),
            relatedIds = listOf("g_n1p_005")
        )
    )
}
