package com.example.data.curriculum.grammar

import com.example.domain.GrammarLesson
import com.example.domain.JlptLevel

/**
 * 12 prerequisite-ordered JLPT N1 advanced formal & literary grammar lessons.
 */
object GrammarN1 {
    val lessons: List<GrammarLesson> = listOf(
        lesson(
            id = "g_n1_001", orderIndex = 1, level = JlptLevel.N1,
            name = "〜を余儀なくされる", structure = "Noun + を余儀なくされる",
            formation = "N(action/change) + を余儀なくされる / させる", topic = "Formal",
            meaning = mt("to be forced into (an unavoidable action)", "يُجبر على (ظروف قاهرة)", "être contraint à", "zu etwas gezwungen werden", "verse forzado a", "被迫做出"),
            explanation = mt(
                "High-register expression for unavoidable decisions imposed by external disasters, regulations, or crises.",
                "تعبير رسمي رفيع للقرارات الإجبارية التي تفرضها ظروف قاهرة.",
                "Expression soutenue pour une contrainte extérieure inévitable.",
                "Gehobener Ausdruck für unvermeidbaren Zwang.",
                "Expresión formal para algo inevitable.",
                "用于不可抗拒的外部因素导致被迫采取行动。"
            ),
            politeForm = "中止を余儀なくされました", casualForm = "中止を余儀なくされた",
            positiveForm = "〜を余儀なくされる", negativeForm = "N/A",
            conjugations = listOf(
                conj("Passive", "撤退を余儀なくされる", "変更を余儀なくされた"),
                conj("Active", "変更を余儀なくさせる", "中止を余儀なくさせた")
            ),
            examples = listOf(
                ex("予算削減により、計画の見直しを余儀なくされた。", "予算削減[よさんさくげん]により、計画[けいかく]の見直[みなお]しを余儀[よぎ]なくされた。",
                    mt("Budget cuts forced a revision of the plan.", "أدت تخفيضات الميزانية إلى فرض مراجعة الخطة.", "Les coupes budgétaires ont forcé la révision du plan.", "Budgetkürzungen erzwangen eine Überarbeitung.", "Los recortes obligaron a revisar el plan.", "由于削减预算，计划被迫重新调整。"),
                    "Yosan sakugen ni yori, keikaku no minaoshi o yogi naku sareta.")
            ),
            usageSituations = mt("Business news, historical narratives, official statements.", "أخبار الأعمال والبيانات الرسمية.", "Actualités économiques, communiqués.", "Wirtschaftsnachrichten.", "Noticias formales.", "新闻报道、正式声明。"),
            commonMistakes = "Attaching directly to a verb instead of a noun (use 中止を, not *中止するを).",
            exceptions = "Often paired with 〜により / 〜のため.",
            similarPatterns = listOf("〜ざるを得ない"),
            detailedComparison = "ざるを得ない attaches to verbs; を余儀なくされる attaches to action nouns and sounds even more journalistic.",
            memoryTip = "There is zero 'extra option' (余儀なし).",
            exercise = exercise("「台風の接近により、多くの便が欠航（＿＿＿）。」",
                listOf("を余儀なくされた", "に相違ない", "がてら", "かたがた"), 0,
                mt("Flights were forced to cancel due to the typhoon.", "أُجبرت الرحلات على الإلغاء بسبب الإعصار.", "Les vols ont dû être annulés.", "Flüge mussten gestrichen werden.", "Los vuelos se cancelaron forzosamente.", "受台风影响，众多航班被迫取消。")),
            prerequisites = listOf("g_n3_016", "g_n4_021"),
            relatedIds = listOf("g_n3_016")
        ),
        lesson(
            id = "g_n1_002", orderIndex = 2, level = JlptLevel.N1,
            name = "〜に相違ない (Undoubtedly)", structure = "Plain(NO だ) + に相違ない",
            formation = "V / い-adj / な-adj / N + に相違ない", topic = "Certainty",
            meaning = mt("there is no doubt that; unquestionably (literary に違いない)", "لا ريب أن / بلا أدنى شك", "sans nul doute", "zweifelsohne", "indudablemente", "毫无疑问（书面）"),
            explanation = mt(
                "Formal, authoritative written twin of 〜に違いない. Common in legal reasoning, essays, and news editorials.",
                "الصيغة الرسمية المكتوبة والأشد سلطة من 〜に違いない.",
                "Variante très soutenue de に違いない.",
                "Sehr gehobenes Gegenstück zu に違いない.",
                "Variante formal de に違いない.",
                "に違いない的高级书面语，常用于社论与论文。"
            ),
            politeForm = "成功に相違ありません。", casualForm = "誤りに相違ない。",
            positiveForm = "〜に相違ない", negativeForm = "N/A",
            conjugations = listOf(
                conj("Noun", "本物に相違ない", "重大な発見に相違ない"),
                conj("Verb", "影響を与えるに相違ない", "起こるに相違ない")
            ),
            examples = listOf(
                ex("この発見は科学界に大きな衝撃を与えるに相違ない。", "この発見[はっけん]は科学界[かがくかい]に大[おお]きな衝撃[しょうげき]を与[あた]えるに相違[そうい]ない。",
                    mt("This discovery will unquestionably send shockwaves through the scientific world.", "لا ريب أن هذا الاكتشاف سيحدث صدى هائلاً في الأوساط العلمية.", "Cette découverte bouleversera sans nul doute la science.", "Diese Entdeckung wird die Wissenschaft zweifellos erschüttern.", "Este hallazgo sacudirá sin duda a la ciencia.", "这一发现毫无疑问将震撼科学界。"),
                    "Kono hakken wa kagakukai ni ōkina shōgeki o ataeru ni sōi nai.")
            ),
            usageSituations = mt("Editorials, legal documents, formal critiques.", "الافتتاحيات والوثائق القانونية والنقد.", "Éditoriaux, textes juridiques.", "Leitartikel, Jura.", "Editoriales, textos legales.", "社论、法律文书、正式评论。"),
            commonMistakes = "Sounds overly stiff in everyday coffee-shop conversation (use に違いない).",
            exceptions = "No だ after nouns/na-adjectives before に相違ない.",
            similarPatterns = listOf("〜に違いない"),
            detailedComparison = "に違いない = everyday confident speech. に相違ない = solemn written proof.",
            memoryTip = "相違 (discrepancy) + ない (zero) = zero doubt!",
            exercise = exercise("「この文書は本物（＿＿＿）。」（極めて硬い確信）",
                listOf("に相違ない", "にすぎない", "極まりない", "ともなく"), 0,
                mt("Authoritative certainty → に相違ない.", "يقين رسمي ← に相違ない.", "Certitude soutenue → に相違ない.", "Gewissheit → に相違ない.", "Certeza formal → に相違ない.", "高度书面语确信用に相違ない。")),
            prerequisites = listOf("g_n3_004"),
            relatedIds = listOf("g_n3_004")
        ),
        lesson(
            id = "g_n1_003", orderIndex = 3, level = JlptLevel.N1,
            name = "〜べく (In Order To — Literary)", structure = "V(dict.) + べく (する → すべく)",
            formation = "V(dict.) + べく | 〜べくして (inevitably)", topic = "Purpose",
            meaning = mt("in order to; with the aim of (formal ために)", "بغية أن / سعياً إلى", "afin de (littéraire)", "um zu (gehoben)", "con el fin de (formal)", "为了……（书面语）"),
            explanation = mt(
                "Literary purpose marker. Notice する can appear as すべく (most traditional) or するべく. Pair with 〜べくして for 'was bound to happen' (勝つべくして勝った).",
                "أداة غاية أدبية رسمية. يأتي する بصيغة すべく. وصيغة 〜べくして تعني (حدث كما كان محتماً).",
                "Marqueur de but littéraire ; べくして = inévitablement.",
                "Gehobenes ‚um zu‘; べくして = zwangsläufig.",
                "Marcador formal de propósito.",
                "书面语目的表达，常见すべく及固定句型べくして。"
            ),
            politeForm = "目標を達成すべく努力しています。", casualForm = "勝つべくして勝った。",
            positiveForm = "〜べく", negativeForm = "N/A",
            conjugations = listOf(
                conj("Purpose", "改善すべく取り組む", "解決を図るべく"),
                conj("Bound to", "起きるべくして起きた", "生まれるべくして生まれた")
            ),
            examples = listOf(
                ex("地域活性化を実現すべく、様々な企画が動き出した。", "地域活性化[ちいきかっせいか]を実現[じつげん]すべく、様々[さまざま]な企画[きかく]が動[うご]き出[だ]した。",
                    mt("Various initiatives launched in order to revitalize the region.", "انطلقت مبادرات متنوعة بغية إنعاش المنطقة.", "Divers projets visent à revitaliser la région.", "Initiativen starteten, um die Region zu beleben.", "Surgieron iniciativas para revitalizar la región.", "为了实现地区振兴，各种企划启动了。"),
                    "Chiiki kasseika o jitsugen subeku, samazama na kikaku ga ugokidashita.")
            ),
            usageSituations = mt("Newspaper headlines, corporate vision statements, biographies.", "عناوين الصحف ورؤى الشركات والسير.", "Titres de presse, visions.", "Schlagzeilen, Berichte.", "Titulares y ensayos.", "新闻标题、企业愿景、传记。"),
            commonMistakes = "Never use in casual spoken conversation.",
            exceptions = "Traditional する → すべく (also するべく).",
            similarPatterns = listOf("〜ために", "〜んがために"),
            detailedComparison = "べく is concise and journalistic. んがために feels dramatic and strongly driven.",
            memoryTip = "べく comes from classical べし — heroic purpose!",
            exercise = exercise("「彼は毎日努力していたから、優勝する（＿＿＿）優勝した。」",
                listOf("べくして", "ばかりに", "ともなく", "たりとも"), 0,
                mt("V + べくして + same V = 'won as he was bound to win'.", "فاز كما كان محتماً ← べくして.", "Inévitablement → べくして.", "Zwangsläufig → べくして.", "Inevitablemente → べくして.", "同动词重复：べくして表示理所当然的结果。")),
            prerequisites = listOf("g_n3_012"),
            relatedIds = listOf("g_n1_004")
        ),
        lesson(
            id = "g_n1_004", orderIndex = 4, level = JlptLevel.N1,
            name = "〜んがために (Solely In Order To)", structure = "V(ない-stem) + んがために (する → せんがために)",
            formation = "V(ない-stem) + んがため(に / の)", topic = "Purpose",
            meaning = mt("for the sole purpose of; determinedly in order to", "فقط بغية / سعياً حثيثاً من أجل", "dans le seul but de", "einzig und allein um zu", "con el único fin de", "纯粹为了……；执意要……"),
            explanation = mt(
                "Intense literary expression emphasizing extreme determination or obsession to reach one goal (e.g., 生きんがために = solely to survive).",
                "تعبير أدبي بليغ يؤكد إصراراً شديداً أو غاية قصوى.",
                "Expression littéraire d'une détermination intense.",
                "Dramatischer Ausdruck höchster Zielstrebigkeit.",
                "Expresión literaria de gran determinación.",
                "文学性强，强调极其强烈的执念或唯一目的。"
            ),
            politeForm = "成功を得んがために全力を尽くしました。", casualForm = "勝たんがための戦略。",
            positiveForm = "〜んがために", negativeForm = "N/A",
            conjugations = listOf(
                conj("General", "真実を知らんがために", "生きんがために戦う"),
                conj("Irregular する", "支配せんがために", "実現せんがための努力")
            ),
            examples = listOf(
                ex("夢を叶えんがために、彼は故郷を離れた。", "夢[ゆめ]を叶[かな]えんがために、彼[かれ]は故郷[こきょう]を離[はな]れた。",
                    mt("Solely to fulfill his dream, he left his hometown behind.", "فقط لتحقيق حلمه غادر وطنه الأم.", "Pour accomplir son rêve, il quitta sa ville natale.", "Um seinen Traum zu erfüllen, verließ er die Heimat.", "Solo para cumplir su sueño, dejó su hogar.", "为了实现梦想，他离开了故乡。"),
                    "Yume o kanaen ga tame ni, kare wa kokyō o hanareta.")
            ),
            usageSituations = mt("Historical prose, novels, dramatic speeches.", "النثر التاريخي والروايات والخطب.", "Romans, récits historiques.", "Romane, Geschichte.", "Novelas y discursos.", "历史叙事、小说、宏大演讲。"),
            commonMistakes = "Using *しんがために instead of せんがために for する.",
            exceptions = "Irregular: する → せんがために.",
            similarPatterns = listOf("〜べく", "〜ために"),
            detailedComparison = "More passionate and single-minded than 〜べく or 〜ために.",
            memoryTip = "The archaic ん echoes old epics — 'to achieve X, no matter the cost!'",
            exercise = exercise("「独立を勝ち取（＿＿＿）、彼らは立ち上がった。」",
                listOf("らんがため", "るんがため", "りんがため", "れんがため"), 0,
                mt("勝ち取る ない-stem is 勝ち取ら → 勝ち取らんがため.", "جذر ない من 勝ち取る هو 勝ち取ら.", "勝ち取ら + んがため.", "勝ち取ら + んがため.", "勝ち取ら + んがため.", "ない形词干＋んがため：勝ち取らんがため。")),
            prerequisites = listOf("g_n1_003", "g_n5_014"),
            relatedIds = listOf("g_n1_003", "g_n1p_001")
        ),
        lesson(
            id = "g_n1_005", orderIndex = 5, level = JlptLevel.N1,
            name = "〜てやまない (Never Cease To)", structure = "V(て-form) + やまない",
            formation = "Emotion/wish V(て) + やまない (願う, 祈る, 敬愛する)", topic = "Emotion",
            meaning = mt("cannot stop doing; earnestly and endlessly", "لا يتوقف عن / يتمنى بصدق لا ينقطع", "ne jamais cesser de", "unaufhörlich; inständig", "no dejar de; anhelar sin cesar", "深切地……；一直……不已"),
            explanation = mt(
                "Formal expression for deep, unwavering heartfelt feelings — gratitude, hope, respect, prayers.",
                "تعبير رسمي للمشاعر العميقة الدائمة كالرجاء والاحترام والشكر.",
                "Sentiments profonds et durables (souhait, respect).",
                "Tiefe, anhaltende Gefühle oder Wünsche.",
                "Sentimientos profundos e incesantes.",
                "书面语，表达深沉且绵延不绝的祝愿、敬爱或期待。"
            ),
            politeForm = "ご成功を祈ってやみません。", casualForm = "敬愛してやまない。",
            positiveForm = "〜てやまない", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal ending", "期待してやみません", "願ってやまない")
            ),
            examples = listOf(
                ex("皆様のご健康とご多幸を心から祈ってやみません。", "皆様[みなさま]のご健康[けんこう]とご多幸[たこう]を心[こころ]から祈[いの]ってやみません。",
                    mt("I earnestly and ceaselessly pray for everyone's health and happiness.", "أتمنى من أعماق قلبي لكم جميعاً دوام الصحة والسعادة.", "Je souhaite de tout cœur votre santé et bonheur.", "Ich wünsche Ihnen von Herzen Gesundheit und Glück.", "Deseo de corazón su salud y felicidad.", "衷心祝愿各位身体健康、幸福安康。"),
                    "Minasama no gokenkō to gotakō o kokoro kara inotte yamimasen.")
            ),
            usageSituations = mt("Wedding toasts, closing remarks, eulogies, formal letters.", "كلمات الزفاف والختام والرسائل الرسمية.", "Discours, lettres formelles.", "Reden, Briefe.", "Discursos y cartas.", "婚礼致辞、正式信函结语。"),
            commonMistakes = "Only pairs with noble/emotional verbs (願う, 祈る, 愛する, 期待する) — not *食べてやまない.",
            exceptions = "Derived from 止む (to cease/stop).",
            similarPatterns = listOf("〜てならない"),
            detailedComparison = "〜てならない = spontaneous uncontrollable sensation. 〜てやまない = lofty enduring heartfelt wish/admiration.",
            memoryTip = "やむ (stop) + ない = feelings that never stop!",
            exercise = exercise("「貴社のさらなる発展を期待（＿＿＿）やみません。」",
                listOf("して", "し", "した", "する"), 0,
                mt("V(て-form) + やみません.", "صيغة て تسبق やみません.", "Forme -te + やみません.", "te-Form + やみません.", "Forma -te + やみません.", "て形＋やみません。")),
            prerequisites = listOf("g_n5_015"),
            relatedIds = listOf("g_n1_007")
        ),
        lesson(
            id = "g_n1_006", orderIndex = 6, level = JlptLevel.N1,
            name = "〜極まりない (Utterly / Extremely)", structure = "な-adj stem / い-adj(く) + 極まりない",
            formation = "N / な-adj(stem) + 極まりない (usually negative or stark evaluation)", topic = "Emphasis",
            meaning = mt("extremely; utterly; beyond measure", "إلى أقصى حد / بالغ السوء أو الغرابة", "extrêmement; au plus haut point", "äußerst; höchst", "sumamente; en extremo", "极其……；……至极"),
            explanation = mt(
                "Formal emphasis meaning 'reaches the ultimate limit' — commonly paired with words like 失礼, 不快, 危険, 無責任, 残念.",
                "تأكيد رسمي بمعنى (بلغ الغاية القصوى) — يكثر مع كلمات مثل 失礼 و危険 و不快.",
                "Degré extrême (souvent critique ou négatif).",
                "Höchster Grad, meist stark kritisch.",
                "Grado extremo, suele ser crítico.",
                "书面语，表示程度达到极限，多用于失礼、危险等贬义词。"
            ),
            politeForm = "失礼極まりない発言です。", casualForm = "危険極まりない。",
            positiveForm = "〜極まりない", negativeForm = "N/A",
            conjugations = listOf(
                conj("Modifier", "無責任極まりない態度", "不快極まりない"),
                conj("Adjective-like", "愉快極まりない", "残念極まりない")
            ),
            examples = listOf(
                ex("説明なしで計画を変更するとは、不誠実極まりない。", "説明[せつめい]なしで計画[けいかく]を変更[へんこう]するとは、不誠実極[ふせいじつきわ]まりない。",
                    mt("Changing the plan without explanation is utterly insincere.", "تغيير الخطة دون شرح تصرف بالغ عدم الإخلاص.", "Changer le plan sans explication est d'une mauvaise foi totale.", "Den Plan ohne Erklärung zu ändern ist äußerst unaufrichtig.", "Cambiar el plan sin aviso es sumamente deshonesto.", "不作说明就更改计划，极其缺乏诚意。"),
                    "Setsumei nashi de keikaku o henkō suru to wa, fuseijitsu kiwamari nai.")
            ),
            usageSituations = mt("Editorials, formal rebukes, strong critiques.", "المقالات النقدية والتوبيخ الرسمي.", "Critiques formelles.", "Scharfe Kritik.", "Críticas formales.", "社论批判、严厉谴责。"),
            commonMistakes = "Don't put な between na-adj and 極まりない (*失礼な極まりない → 失礼極まりない).",
            exceptions = "Can occasionally pair with positive feelings in classical tone (愉快極まりない, 感激極まりない).",
            similarPatterns = listOf("〜極まる"),
            detailedComparison = "〜極まりない and 〜極まる mean the same extreme degree; 〜極まりない is more common in modern essays.",
            memoryTip = "極 (extreme/pole) + まりない (no end/limit)!",
            exercise = exercise("「確認もせずに公開するなんて、無責任（＿＿＿）。」",
                listOf("極まりない", "にすぎない", "に相違ない", "たりとも"), 0,
                mt("Utterly irresponsible → 無責任極まりない.", "عديم المسؤولية إلى أقصى حد ← 無責任極まりない.", "Extrêmement irresponsable → 極まりない.", "Äußerst unverantwortlich → 極まりない.", "Sumamente irresponsable → 極まりない.", "极其不负责任用無責任極まりない。")),
            prerequisites = listOf("g_n5_013"),
            relatedIds = listOf("g_n1_007")
        ),
        lesson(
            id = "g_n1_007", orderIndex = 7, level = JlptLevel.N1,
            name = "〜に堪えない (Cannot Bear / Deeply Worthy)", structure = "N + に堪えない | V(dict.) + に堪えない",
            formation = "N(emotion) + に堪えない (deeply feel) | V(dict.) + に堪えない (unbearable to)", topic = "Emotion",
            meaning = mt("cannot bear to / deeply moved to (gratitude, regret)", "لا يُطاق / يفيض بـ (الشكر أو الأسف)", "ne pas supporter de; profondément", "unerträglich; zutiefst", "insoportable; profundamente", "不堪……；不胜……（感激/遗憾）"),
            explanation = mt(
                "Two distinct formal meanings: (1) With verbs of perception (見る, 聞く, 読む): 'too awful to bear watching/reading'. (2) With emotion nouns (感謝, 遺憾, 感激): 'deeply moved / endlessly grateful'.",
                "معنيان رسميان: مع أفعال الإدراك (لا يُطاق مشاهدته أو سماعه)، ومع أسماء المشاعر (بالغ الامتنان أو الأسف).",
                "Trop pénible à voir/entendre, OU profondément ému.",
                "Unerträglich zu sehen, ODER zutiefst dankbar/bedauernd.",
                "Insoportable de ver, O profundamente conmovido.",
                "接感知动词表“不堪目睹”；接情感名词表“不胜感激/遗憾”。"
            ),
            politeForm = "感謝に堪えません。", casualForm = "見るに堪えない惨状だ。",
            positiveForm = "〜に堪えない", negativeForm = "〜に堪える (worthy of)",
            conjugations = listOf(
                conj("Unbearable", "聞くに堪えない暴言", "読むに堪えない文章"),
                conj("Deep emotion", "感激に堪えない", "遺憾に堪えません")
            ),
            examples = listOf(
                ex("温かいご支援に、感謝に堪えません。", "温[あたた]かいご支援[しえん]に、感謝[かんしゃ]に堪[た]えません。",
                    mt("I am deeply moved and endlessly grateful for your warm support.", "لا تسعني كلمات الشكر على دعمكم الكريم.", "Je suis infiniment reconnaissant pour votre soutien.", "Ich bin zutiefst dankbar für Ihre Unterstützung.", "Estoy profundamente agradecido por su apoyo.", "对您温暖的支持，我不胜感激。"),
                    "Atatakai goshien ni, kansha ni taemasen.")
            ),
            usageSituations = mt("Formal condolences, gratitude speeches, harsh media critiques.", "رسائل الشكر والتعازي الرسمية والنقد.", "Remerciements officiels, critiques.", "Dank, Kritik.", "Agradecimientos y críticas.", "官方致谢、遗憾声明、严厉批评。"),
            commonMistakes = "Don't swap 〜に堪えない (cannot bear/full of) with 〜に堪える (worthy of).",
            exceptions = "Also written 耐えない for the 'cannot endure' sense.",
            similarPatterns = listOf("〜てやまない", "〜極まりない"),
            detailedComparison = "見るに堪えない = awful to look at. 鑑賞に堪える = worthy of appreciation!",
            memoryTip = "堪える = 'endure/contain' — feelings so huge you can't hold them in!",
            exercise = exercise("「皆様のご尽力に対し、感謝（＿＿＿）。」",
                listOf("に堪えません", "を余儀なくされます", "ともなく", "が早いか"), 0,
                mt("Overwhelmed with gratitude → 感謝に堪えません.", "فيض الامتنان ← 感謝に堪えません.", "Profonde gratitude → に堪えません.", "Tiefer Dank → に堪えません.", "Profunda gratitud → に堪えません.", "表达“不胜感激”用感謝に堪えません。")),
            prerequisites = listOf("g_n1_005", "g_n1_006"),
            relatedIds = listOf("g_n1_005")
        ),
        lesson(
            id = "g_n1_008", orderIndex = 8, level = JlptLevel.N1,
            name = "〜ともなく / 〜ともなしに (Casually / Without Intent)", structure = "Q-word / V(dict.) + ともなく",
            formation = "V(dict.) + ともなく | どこ/いつ/何 + ともなく", topic = "Nuance",
            meaning = mt("unconsciously; aimlessly; somehow without intending", "من حيث لا أدري / بعفوية ودون قصد", "sans intention précise; vaguement", "unabsichtlich; irgendwie", "sin intención; vagamente", "无意中；不知不觉；茫然地"),
            explanation = mt(
                "Literary phrasing for actions done absent-mindedly or things happening vaguely (見るともなく見る = gaze at absent-mindedly; どこからともなく = from out of nowhere).",
                "أسلوب أدبي يصف أفعالاً تقع بلا تركيز أو أشياء تأتي من مصدر مبهم.",
                "Action faite machinalement ou origine imprécise.",
                "Gedankenloses Tun oder unbestimmte Herkunft.",
                "Acción distraída u origen vago.",
                "表示无意识地做某事，或与疑问词搭配表来源不明。"
            ),
            politeForm = "見るともなく外を眺めていました。", casualForm = "どこからともなく音楽が聞こえた。",
            positiveForm = "〜ともなく", negativeForm = "N/A",
            conjugations = listOf(
                conj("Vague source", "いつともなく消えた", "誰ともなく拍手が起きた"),
                conj("Absent-minded", "聞くともなく聞いていた", "読むともなくめくる")
            ),
            examples = listOf(
                ex("どこからともなく、金木犀のいい香りが漂ってきた。", "どこからともなく、金木犀[きんもくせい]のいい香[かお]りが漂[ただよ]ってきた。",
                    mt("From somewhere out of nowhere, the sweet scent of osmanthus drifted over.", "من مكان غير محدد انبعث عبير زهرة الأوسمانثوس الزكي.", "De nulle part flotta un doux parfum d'osmanthus.", "Von irgendwoher wehte süßer Duft herbei.", "De la nada llegó un dulce aroma.", "不知从哪里飘来了阵阵桂花清香。"),
                    "Doko kara to mo naku, kinmokusei no ii kaori ga tadayotte kita.")
            ),
            usageSituations = mt("Fiction, essays, poetic observation.", "الروايات والمقالات والوصف الشعري.", "Littérature, essais.", "Literatur, Essays.", "Literatura.", "小说、散文、诗意描写。"),
            commonMistakes = "Keep the SAME verb before and after when using the pattern (見るともなく見る).",
            exceptions = "Paired with どこから, いつ, 誰, 何 seamlessly.",
            similarPatterns = listOf("〜ということもなく"),
            detailedComparison = "何となく = everyday 'somehow'. ともなく = refined literary vagueness.",
            memoryTip = "'Not really intending to say it's X (と) — just softly drifting!'",
            exercise = exercise("「空を（＿＿＿）眺めていたら、流れ星が見えた。」",
                listOf("見るともなく", "見んばかりに", "見るべく", "見たが早いか"), 0,
                mt("Gazing aimlessly → 見るともなく.", "التأمل بلا قصد ← 見るともなく.", "Regarder sans y penser → 見るともなく.", "Gedankenlos schauen → 見るともなく.", "Mirar distraídamente → 見るともなく.", "无意识地眺望用見るともなく。")),
            prerequisites = listOf("g_n5_008"),
            relatedIds = listOf("g_n1_009")
        ),
        lesson(
            id = "g_n1_009", orderIndex = 9, level = JlptLevel.N1,
            name = "〜たりとも (Not Even One)", structure = "Minimum unit (1 + counter) + たりとも + Neg.",
            formation = "一秒たりとも / 一歩たりとも / 一人たりとも + 〜ない", topic = "Negation",
            meaning = mt("not even (the tiniest amount / one single unit)", "ولا حتى (أصغر مقدار واحد)", "pas même (le moindre)", "nicht einmal (das Geringste)", "ni siquiera (lo más mínimo)", "即使……也绝不（极小量否定）"),
            explanation = mt(
                "Adds fierce resolve or gravity by rejecting even the smallest possible unit (一秒たりとも無駄にできない = cannot waste even a single second).",
                "تضيف عزيمة شديدة برفض حتى أصغر وحدة ممكنة.",
                "Renforce la négation sur la plus petite unité.",
                "Verstärkt die Verneinung auf die kleinste Einheit.",
                "Refuerza la negación mínima.",
                "接“一＋量词”，强调连最微小的一点也绝不允许。"
            ),
            politeForm = "一瞬たりとも油断できません。", casualForm = "一歩たりとも譲らない。",
            positiveForm = "N/A", negativeForm = "〜たりとも〜ない",
            conjugations = listOf(
                conj("Time", "一秒たりとも無駄にしない", "一瞬たりとも目を離さない"),
                conj("Space / People", "一歩たりとも動かない", "一人たりとも逃さない")
            ),
            examples = listOf(
                ex("締め切り前なので、一分たりとも無駄にはできない。", "締[し]め切[き]り前[まえ]なので、一分[いっぷん]たりとも無駄[むだ]にはできない。",
                    mt("Because the deadline is near, I cannot waste even a single minute.", "لاقتراب الموعد النهائي لا يمكنني إضاعة دقيقة واحدة.", "À l'approche du délai, pas une minute à perdre.", "Kurz vor Fristende darf keine Minute vergeudet werden.", "Antes del plazo no puedo perder ni un minuto.", "临近截止日期，连一分钟也不能浪费。"),
                    "Shimekiri mae na no de, ippun taritomo muda ni wa dekinai.")
            ),
            usageSituations = mt("High-stakes declarations, military/sports drama, strict principles.", "التصريحات الحاسمة والمواقف المصيرية.", "Déclarations fermes.", "Strenge Prinzipien.", "Declaraciones firmes.", "表达坚定决心或严苛要求。"),
            commonMistakes = "Always pair with a negative predicate and a minimal '1 + counter' phrase.",
            exceptions = "Very rarely used with 2+; almost exclusively 1 (一時, 一歩, 一人, 一滴).",
            similarPatterns = listOf("〜さえ"),
            detailedComparison = "〜さえ = neutral 'even'. 〜たりとも = solemn, uncompromising 'NOT EVEN ONE!'.",
            memoryTip = "Classical copula たり + とも ('even if it be just ONE').",
            exercise = exercise("「この作戦では、一秒（＿＿＿）遅れることは許されない。」",
                listOf("たりとも", "ともなく", "極まりなく", "が早いか"), 0,
                mt("One second + negative → 一秒たりとも.", "ولا ثانية واحدة ← 一秒たりとも.", "Pas même une seconde → 一秒たりとも.", "Nicht eine Sekunde → 一秒たりとも.", "Ni un segundo → 一秒たりとも.", "“连一秒也不允许”用一秒たりとも。")),
            prerequisites = listOf("g_n5_014", "g_n3_013"),
            relatedIds = listOf("g_n1_010")
        ),
        lesson(
            id = "g_n1_010", orderIndex = 10, level = JlptLevel.N1,
            name = "〜いかんによらず (Regardless Of)", structure = "Noun (の) + いかんによらず / いかんにかかわらず",
            formation = "N(の) + いかんによらず / いかんにかかわらず", topic = "Condition",
            meaning = mt("regardless of; irrespective of (the nature/result of)", "بغض النظر عن / أياً كان", "indépendamment de; quel que soit", "unabhängig von", "independientemente de", "不管……如何；无论……"),
            explanation = mt(
                "Formal legal/policy phrase stating a rule applies unconditionally, whatever the reason, result, or status might be.",
                "عبارة قانونية رسمية تنص على تطبيق القاعدة دون قيد أو استثناء مهما كان السبب أو النتيجة.",
                "Règle applicable quelles que soient les circonstances.",
                "Gilt unabhängig von Grund oder Ergebnis.",
                "Aplica sin importar motivo o resultado.",
                "法律或规章用语，表示无论原因/结果如何都一视同仁。"
            ),
            politeForm = "理由のいかんによらず、返品はお受けできません。", casualForm = "結果のいかんにかかわらず。",
            positiveForm = "〜いかんによらず", negativeForm = "N/A",
            conjugations = listOf(
                conj("Legal/Policy", "国籍のいかんを問わず", "理由のいかんによらず")
            ),
            examples = listOf(
                ex("理由のいかんによらず、不正行為は厳しく処罰される。", "理由[りゆう]のいかんによらず、不正行為[ふせいこうい]は厳[きび]しく処罰[しょばつ]される。",
                    mt("Regardless of the reason, misconduct will be strictly punished.", "بغض النظر عن السبب، يُعاقب السلوك المخالف بصرامة.", "Quelle que soit la raison, la fraude est sanctionnée.", "Ungeachtet des Grundes wird Fehlverhalten bestraft.", "Sea cual sea el motivo, la falta se sanciona.", "无论出于何种理由，违规行为都将受到严厉处罚。"),
                    "Riyū no ikan ni yorazu, fusei kōi wa kibishiku shobatsu sareru.")
            ),
            usageSituations = mt("Contracts, university rules, terms of service, public policy.", "العقود واللوائح والشروط والأحكام.", "Contrats, règlements.", "Verträge, Regeln.", "Contratos y normas.", "合同条款、校规、政策声明。"),
            commonMistakes = "Don't swap 〜いかんによらず (regardless) with 〜いかんでは (depending on!).",
            exceptions = "Also written 如何によらず.",
            similarPatterns = listOf("〜いかんでは", "〜にもかかわらず"),
            detailedComparison = "いかんによらず = outcome stays the SAME regardless. いかんでは = outcome CHANGES depending on X!",
            memoryTip = "よらず = 'does NOT rely on' (ignore the factor!).",
            exercise = exercise("「勝敗の（＿＿＿）によらず、最後まで全力で戦いたい。」",
                listOf("いかん", "ともなく", "べく", "まま"), 0,
                mt("Regardless of winning or losing → 勝敗のいかんによらず.", "بغض النظر عن الفوز أو الخسارة ← いかんによらず.", "Peu importe le résultat → いかんによらず.", "Unabhängig vom Ausgang → いかんによらず.", "Sin importar el resultado → いかんによらず.", "无论胜负如何，用いかんによらず。")),
            prerequisites = listOf("g_n2_001"),
            relatedIds = listOf("g_n1p_007")
        ),
        lesson(
            id = "g_n1_011", orderIndex = 11, level = JlptLevel.N1,
            name = "〜が早いか (No Sooner Than)", structure = "V(dict. / た) + が早いか",
            formation = "V1(dict./た) + が早いか + instantaneous V2(past)", topic = "Time",
            meaning = mt("no sooner had A happened than B; the instant", "ما إن... حتى فوراً", "à peine … que", "kaum … schon", "apenas … cuando", "刚一……就……"),
            explanation = mt(
                "Captures split-second literary speed: the very instant A occurs, B explodes into action (almost always past tense narration).",
                "تلتقط سرعة أدبية خاطفة: في اللحظة نفسها التي يقع فيها أ ينطلق ب فوراً.",
                "Simultanéité fulgurante dans un récit.",
                "Blitzschnelle Abfolge im Erzählstil.",
                "Inmediatez narrativa.",
                "描写两个动作紧接发生，几乎毫无间隔（多用于过去叙述）。"
            ),
            politeForm = "ベルが鳴るが早いか、生徒たちは飛び出しました。", casualForm = "起きるが早いか走り出した。",
            positiveForm = "〜が早いか", negativeForm = "N/A",
            conjugations = listOf(
                conj("Narrative", "着くが早いか連絡した", "鳴ったが早いか出た")
            ),
            examples = listOf(
                ex("終了のベルが鳴るが早いか、受験生たちはペンを置いた。", "終了[しゅうりょう]のベルが鳴[な]るが早[はや]いか、受験生[じゅけんせい]たちはペンを置[お]いた。",
                    mt("No sooner had the ending bell rung than the examinees put down their pens.", "ما إن رن جرس النهاية حتى وضع الممتحنون أقلامهم.", "À peine la cloche sonnée, les candidats posèrent leurs stylos.", "Kaum ertönte die Glocke, legten die Prüflinge die Stifte weg.", "Apenas sonó la campana, dejaron los bolígrafos.", "结束铃声刚一响，考生们就放下了笔。"),
                    "Shūryō no beru ga naru ga hayai ka, jukensei-tachi wa pen o oita.")
            ),
            usageSituations = mt("Novels, vivid storytelling, dramatic journalism.", "الروايات والسرد المشوّق.", "Récits, romans.", "Romane, Erzählungen.", "Relatos, novelas.", "小说叙事、生动描写。"),
            commonMistakes = "Don't put requests, guesses, or future plans in Clause 2 — it describes observed past facts.",
            exceptions = "Both dictionary and た-form work before が早いか (鳴るが早いか / 鳴ったが早いか).",
            similarPatterns = listOf("〜や否や", "〜なり"),
            detailedComparison = "が早いか emphasizes breathless instantaneous speed in a vivid narrative.",
            memoryTip = "'Which came earlier (早いか)? Impossible to tell — virtually simultaneous!'",
            exercise = exercise("「彼は家に（＿＿＿）が早いか、コートを脱ぎ捨てた。」",
                listOf("帰る", "帰って", "帰り", "帰ろう"), 0,
                mt("Dictionary (or た) form precedes が早いか.", "صيغة القاموس أو た تسبق が早いか.", "Forme dict. devant が早いか.", "Wörterbuchform vor が早いか.", "Forma dict. ante が早いか.", "辞书形/た形＋が早いか。")),
            prerequisites = listOf("g_n4_016"),
            relatedIds = listOf("g_n1_012")
        ),
        lesson(
            id = "g_n1_012", orderIndex = 12, level = JlptLevel.N1,
            name = "〜をよそに (Indifferent To)", structure = "Noun + をよそに",
            formation = "N(expectations/worries/criticism) + をよそに", topic = "Contrast",
            meaning = mt("ignoring; indifferent to (others' worries or rules)", "غير عابئ بـ / متجاهلاً تماماً", "indifférent à; sans se soucier de", "ungeachtet; ohne Rücksicht auf", "ajeno a; ignorando", "不顾……；对……置之不理"),
            explanation = mt(
                "Shows someone proceeding calmly or stubbornly while completely ignoring external concern, noise, criticism, or expectations.",
                "تصف شخصاً يمضي في طريقه متجاهلاً تماماً قلق الآخرين أو نقدهم أو توقعاتهم.",
                "Poursuivre sans tenir compte des avis ou inquiétudes.",
                "Unbeeindruckt von Sorgen oder Kritik handeln.",
                "Actuar sin hacer caso de críticas o preocupaciones.",
                "表示不理会周围人的担心、期待或议论，我行我素。"
            ),
            politeForm = "周囲の心配をよそに、彼は旅立ちました。", casualForm = "反対をよそに強行した。",
            positiveForm = "〜をよそに", negativeForm = "N/A",
            conjugations = listOf(
                conj("Noun", "批判をよそに", "親の心配をよそに")
            ),
            examples = listOf(
                ex("親の心配をよそに、息子は一人で世界一周に出発した。", "親[おや]の心配[しんぱい]をよそに、息子[むすこ]は一人[ひとり]で世界一周[せかいいっしゅう]に出発[しゅっぱつ]した。",
                    mt("Indifferent to his parents' worry, the son set off alone around the world.", "غير عابئ بقلق والديه، انطلق الابن وحده في رحلة حول العالم.", "Indifférent à l'inquiétude de ses parents, il partit seul.", "Ungeachtet der Sorgen der Eltern brach er allein auf.", "Ajeno a la preocupación de sus padres, partió solo.", "不顾父母的担心，儿子独自踏上了环球之旅。"),
                    "Oya no shinpai o yoso ni, musuko wa hitori de sekai isshū ni shuppatsu shita.")
            ),
            usageSituations = mt("News stories, sports comebacks, stubborn characters.", "القصص الإخبارية والرياضة والشخصيات المستقلة.", "Presse, récits.", "Presse, Berichte.", "Noticias y relatos.", "新闻报道、描写特立独行。"),
            commonMistakes = "Use with nouns (worries, expectations, criticism) — add の after verbs (心配するのをよそに).",
            exceptions = "Can praise fearless focus OR criticize cold indifference.",
            similarPatterns = listOf("〜にもかかわらず", "〜をものともせず"),
            detailedComparison = "をよそに puts others' feelings 'over elsewhere' (よそ = another place).",
            memoryTip = "よそ means 'somewhere else' — brushing others' worries off to the side!",
            exercise = exercise("「周囲の反対（＿＿＿）、新製品は予想以上のヒットとなった。」",
                listOf("をよそに", "にあたって", "に基づいて", "を契機に"), 0,
                mt("Brushing aside surrounding opposition → をよそに.", "تجاهل معارضة المحيط ← をよそに.", "Ignorant l'opposition → をよそに.", "Trotz Widerstand → をよそに.", "Ignorando la oposición → をよそに.", "不顾周围反对，用をよそに。")),
            prerequisites = listOf("g_n2_001"),
            relatedIds = listOf("g_n2_002")
        ),
        lesson(
            id = "g_n1_013", orderIndex = 13, level = JlptLevel.N1,
            name = "〜を皮切りに (Starting With)", structure = "N + を皮切りに / を皮切りにして",
            formation = "N + を皮切りに（して）", topic = "Formal Writing",
            meaning = mt("starting with; triggered first by (followed by a series)", "انطلاقاً من؛ بدءاً بـ (يتبعها سلسلة أحداث)", "à commencer par (suivi d'une série)", "beginnend mit", "a partir de", "以……为开端"),
            explanation = mt(
                "Used when one milestone event kicks off a chain of similar events (tours, expansions, releases). Originated from the first moxa cautery point on skin (皮切り).",
                "تُستخدم عندما يفتح حدث أول الباب لسلسلة من الأحداث المتتالية المشابهة (جولة، توسع، إطلاق).",
                "Un événement inaugural déclenche une série.",
                "Ein Auftakt löst eine ganze Reihe aus.",
                "Un hito inicial abre una serie.",
                "以某件事为开端，接连展开一系列类似事件。"
            ),
            politeForm = "東京公演を皮切りに全国ツアーが始まります。", casualForm = "大阪を皮切りに各地へ広がった。",
            positiveForm = "〜を皮切りに", negativeForm = "N/A",
            conjugations = listOf(
                conj("Noun", "日本を皮切りに", "この発表を皮切りにして")
            ),
            examples = listOf(
                ex("東京を皮切りに、世界十都市で展示会が開催される。", "東京[とうきょう]を皮切[かわき]りに、世界十都市[せかいじゅっとし]で展示会[てんじかい]が開催[かいさい]される。",
                    mt("Starting with Tokyo, the exhibition will be held in ten cities worldwide.", "انطلاقاً من طوكيو، سيُقام المعرض في عشر مدن حول العالم.", "À commencer par Tokyo, l'exposition aura lieu dans dix villes.", "Beginnend in Tokio findet die Ausstellung in zehn Städten statt.", "Comenzando en Tokio, la exposición recorrerá diez ciudades.", "以东京为开端，展览将在全球十座城市举办。"),
                    "Tōkyō o kawakiri ni, sekai juttoshi de tenjikai ga kaisai sareru.")
            ),
            usageSituations = mt("Press releases, tours, expansion news, cultural trends.", "البيانات الصحفية والجولات والتوسعات.", "Presse, tournées.", "Pressemeldungen, Tourneen.", "Prensa y giras.", "新闻通稿、巡演、业务扩张。"),
            commonMistakes = "Always follow with a SERIES of similar events, not a single unrelated outcome.",
            exceptions = "Can modify a noun as 〜を皮切りとした.",
            similarPatterns = listOf("〜を契機に", "〜をはじめ"),
            detailedComparison = "を契機に = major turning point causing change. を皮切りに = first event launching a series of similar ones.",
            memoryTip = "First cut of skin (皮切り) starts the whole chain!",
            exercise = exercise("「初回の成功（＿＿＿）、続々と新店舗が開業した。」",
                listOf("を皮切りに", "をよそに", "に相違ない", "が早いか"), 0,
                mt("First success triggering a chain of new store openings → を皮切りに.", "النجاح الأول يطلق سلسلة متاجر ← を皮切りに.", "Série déclenchée → を皮切りに.", "Start einer Serie → を皮切りに.", "Inicio de serie → を皮切りに.", "以首次成功为开端接连开新店，用を皮切りに。")),
            prerequisites = listOf("g_n2_014"),
            relatedIds = listOf("g_n2_014")
        ),
        lesson(
            id = "g_n1_014", orderIndex = 14, level = JlptLevel.N1,
            name = "〜に至るまで (Down To / Even)", structure = "N + に至るまで",
            formation = "N(range end / extreme detail) + に至るまで", topic = "Formal Writing",
            meaning = mt("even down to; all the way to", "وصولاً إلى؛ وحتى أدق التفاصيل", "jusqu'à (même les moindres détails)", "bis hin zu", "hasta el punto de", "甚至连……都；直到……"),
            explanation = mt(
                "Emphasizes extreme thoroughness or broad span, often paired with から (from A all the way down to B) to highlight minute details or ultimate extremes.",
                "تؤكد الشمولية القصوى أو امتداد النطاق حتى أدق التفاصيل أو أقصى الحدود.",
                "Souligne l'étendue extrême jusqu'au moindre détail.",
                "Betont die lückenlose Breite bis ins Detail.",
                "Enfatiza alcance total hasta el detalle.",
                "强调范围极广或极其周详，“连……都无一遗漏”。"
            ),
            politeForm = "細部に至るまで丁寧に作られています。", casualForm = "挨拶から礼儀に至るまで徹底している。",
            positiveForm = "〜に至るまで", negativeForm = "N/A",
            conjugations = listOf(
                conj("Detail", "細部に至るまで", "服装に至るまで"),
                conj("Range", "子供から老人に至るまで", "最初から最後に至るまで")
            ),
            examples = listOf(
                ex("建築の細部に至るまで、職人の技が息づいている。", "建築[けんちく]の細部[さいぶ]に至[いた]るまで、職人[しょくにん]の技[わざ]が息[いき]づいている。",
                    mt("Even down to the smallest architectural details, the artisans' craft lives on.", "حتى أدق تفاصيل العمارة، تنبض مهارة الحرفيين بالحياة.", "Jusque dans les moindres détails, le savoir-faire brille.", "Bis ins kleinste Detail lebt die Handwerkskunst.", "Hasta en el mínimo detalle vive la artesanía.", "甚至连建筑的细微之处，都洋溢着工匠的技艺。"),
                    "Kenchiku no saibu ni itaru made, shokunin no waza ga ikizuite iru.")
            ),
            usageSituations = mt("Critiques, formal praise, exhaustive reports, documentaries.", "التقارير التفصيلية والنقد الراقي.", "Critiques, rapports.", "Berichte, Rezensionen.", "Informes y reseñas.", "深度报道、细致评价、正式论述。"),
            commonMistakes = "More elevated than plain まで; avoid for mundane errands.",
            exceptions = "Also appears as 〜に至って (having reached the point of).",
            similarPatterns = listOf("〜から〜まで"),
            detailedComparison = "まで = simple endpoint. に至るまで = dramatic emphasis covering every nuance up to that extreme.",
            memoryTip = "至 = 'arrive at the utmost extreme'!",
            exercise = exercise("「彼は言葉遣いから立ち居振る舞い（＿＿＿）完璧だ。」",
                listOf("に至るまで", "を皮切りに", "にかかわらず", "どころか"), 0,
                mt("Spanning from speech even down to manners → に至るまで.", "من الأسلوب حتى التصرفات ← に至るまで.", "Jusque dans ses manières → に至るまで.", "Bis hin zu → に至るまで.", "Hasta en sus modales → に至るまで.", "从言辞甚至到举止都无可挑剔，用に至るまで。")),
            prerequisites = listOf("g_n5_029"),
            relatedIds = listOf("g_n1_013")
        ),
        lesson(
            id = "g_n1_015", orderIndex = 15, level = JlptLevel.N1,
            name = "〜と相まって (Coupled With)", structure = "N + と相まって",
            formation = "N1 + が/は + N2 + と相まって (synergistic effect)", topic = "Formal Writing",
            meaning = mt("coupled with; combined synergistically with", "مقترناً بـ؛ بتضافره مع", "conjugué à; combiné avec", "verbunden mit; im Zusammenspiel mit", "sumado a; junto con", "与……相辅相成；再加上……"),
            explanation = mt(
                "Formal literary expression describing two factors reinforcing each other to amplify an outcome (often positive, occasionally compounding hardship).",
                "تعبير رسمي راقٍ يصف تضافر عاملين لتعظيم النتيجة (غالباً إيجابية أو لمضاعفة الشدة).",
                "Deux facteurs se renforcent mutuellement.",
                "Zwei Faktoren verstärken sich gegenseitig.",
                "Dos factores se potencian mutuamente.",
                "两个因素相互作用、叠加，从而进一步强化结果。"
            ),
            politeForm = "努力と才能が相まって大成功を収めました。", casualForm = "円安と物価高が相まって生活が厳しい。",
            positiveForm = "〜と相まって", negativeForm = "N/A",
            conjugations = listOf(
                conj("Synergy", "季節の美しさと相まって", "経験と直感が相まって")
            ),
            examples = listOf(
                ex("優れた設計と使いやすさが相まって、利用者数が急増した。", "優[すぐ]れた設計[せっけい]と使[つか]いやすさが相[あい]まって、利用者数[りようしゃすう]が急増[きゅうぞう]した。",
                    mt("Excellent design, coupled with ease of use, drove a rapid surge in users.", "اقترن التصميم الممتاز بسهولة الاستخدام فأدى إلى زيادة سريعة في المستخدمين.", "Une conception soignée alliée à la simplicité a fait bondir les usages.", "Starkes Design gepaart mit Einfachheit ließ die Nutzerzahlen steigen.", "El gran diseño unido a la facilidad disparó los usuarios.", "出色的设计与易用性相辅相成，使用户数激增。"),
                    "Sugureta sekkei to tsukaiyasusa ga aimatte, riyōshasū ga kyūzō shita.")
            ),
            usageSituations = mt("Editorial essays, awards citations, economic & cultural analysis.", "المقالات التحليلية والاقتصاد والثقافة.", "Éditoriaux, analyses.", "Analysen, Essays.", "Ensayos y análisis.", "社论、经济分析、获奖评语。"),
            commonMistakes = "Read あいまって (NOT *そうまって!).",
            exceptions = "Can take が or は on factor 1, と on factor 2.",
            similarPatterns = listOf("〜上に"),
            detailedComparison = "上に = simply lists an extra fact. と相まって = highlights mutual reinforcement/synergy between two factors.",
            memoryTip = "相 (mutual) + 待 (wait/rely) = working hand-in-hand!",
            exercise = exercise("「景色の美しさ（＿＿＿）、その旅館は常に満室だ。」",
                listOf("と相まって", "をよそに", "たりとも", "んがために"), 0,
                mt("Synergy between scenery and quality → と相まって.", "تضافر جمال المنظر مع الجودة ← と相まって.", "Synergie → と相まって.", "Zusammenspiel → と相まって.", "Sinergia → と相まって.", "与美景相得益彰，用と相まって。")),
            prerequisites = listOf("g_n2_017"),
            relatedIds = listOf("g_n1_013", "g_n1_014")
        ),
        lesson(
            id = "g_n1_016",
            orderIndex = 16,
            level = JlptLevel.N1,
            name = "〜を禁じ得ない (Cannot Suppress / Help Feeling)",
            structure = "Emotion Noun + を禁じ得ない",
            formation = "Noun expressing strong emotion (怒り, 涙, 驚き, 同情, 哀れみ) + を禁じ得ない",
            topic = "Formal Emotion",
            meaning = mt(
                "Cannot suppress; cannot help feeling (overwhelming emotion).",
                "لا يمكن كبح / منع الشعور بـ (انفعال جارف).",
                "Ne pouvoir réprimer ; ne pouvoir s'empêcher de ressentir.",
                "Nicht unterdrücken können (starke Emotion).",
                "No poder contener / reprimir (emoción intensa).",
                "禁不住……；抑制不住……（强烈的感情）。"
            ),
            explanation = mt(
                "A refined written expression composed of 禁じる (forbid/suppress) + 得ない (cannot). Used with strong emotional nouns such as 怒り, 同情, 驚き, 失望, or 涙 to express an uncontrollable reaction.",
                "تعبير أدبي رفيع يتكوّن من 禁じる (كبح) + 得ない (لا يمكن)، يُستخدم مع أسماء المشاعر القوية مثل الغضب والدهشة والتعاطف.",
                "Expression soutenue formée de 禁じる (réprimer) + 得ない (ne pouvoir), utilisée avec des noms d'émotions fortes.",
                "Gehobener Ausdruck aus 禁じる + 得ない für überwältigende Gefühle wie Wut, Mitleid oder Staunen.",
                "Expresión formal compuesta de 禁じる + 得ない para emociones incontenibles.",
                "书面高级表达，由禁じる（禁止/抑制）＋得ない（不能）构成，常接怒り、驚き、同情等情感名词。"
            ),
            politeForm = "その報道を見て、怒りを禁じ得ません。",
            casualForm = "その報道を見て、怒りを禁じ得ない。",
            positiveForm = "被害者の話を聞き、同情を禁じ得なかった。",
            negativeForm = "N/A (already contains negative 得ない).",
            conjugations = listOf(
                conj("Present", "驚きを禁じ得ない", "驚きを禁じ得ない"),
                conj("Past", "涙を禁じ得なかった", "涙を禁じ得なかった"),
                conj("Formal polite", "失望を禁じ得ません", "失望を禁じ得ません")
            ),
            examples = listOf(
                ex("長年の努力が無駄になったと知り、同情を禁じ得ない。", "長年[ながねん]の努力[どりょく]が無駄[むだ]になったと知[し]り、同情[どうじょう]を禁[きん]じ得[え]ない。",
                    mt("Learning that years of effort went to waste, I cannot help feeling sympathy.", "عند معرفة ضياع سنوات من الجهد لا أستطيع كبح تعاطفي.", "En apprenant que des années d'efforts sont perdues, j'éprouve une profonde compassion.", "Als ich erfuhr, dass jahrelange Mühe umsonst war, empfinde ich tiefes Mitgefühl.", "Al saber que años de esfuerzo se perdieron, no puedo evitar sentir compasión.", "得知多年的努力付诸东流，不禁心生同情。"),
                    "Naganen no doryoku ga muda ni natta to shiri, dōjō o kinji enai."),
                ex("あの不公正な対応には、誰もが憤りを禁じ得なかった。", "あの不公正[ふこうせい]な対応[たいおう]には、誰[だれ]もが憤[いきどお]りを禁[きん]じ得[え]なかった。",
                    mt("No one could suppress their indignation at that unfair response.", "لم يستطع أحد كبح استيائه من ذلك التصرف غير العادل.", "Personne n'a pu retenir son indignation face à cette injustice.", "Niemand konnte seine Empörung über die Ungerechtigkeit unterdrücken.", "Nadie pudo contener su indignación ante aquel trato injusto.", "面对那不公的对待，任何人都难掩愤慨。"),
                    "Ano fukōsei na taiō ni wa, daremo ga ikidōri o kinji enakatta.")
            ),
            usageSituations = mt("Editorials, formal speeches, critical reviews, literary commentary.", "المقالات الافتتاحية والخطابات الرسمية والنقد.", "Éditoriaux, discours formels.", "Leitartikel, Reden.", "Editoriales, discursos formales.", "社论、正式演讲、评论文章。"),
            commonMistakes = "Requires a noun (怒りを禁じ得ない), NOT a verb (*怒るを禁じ得ない is incorrect).",
            exceptions = "Almost always negative emotions or surprise/tears; rarely paired with light cheerful nouns.",
            similarPatterns = listOf("〜ざるを得ない", "〜てやまない", "〜に堪えない"),
            detailedComparison = "〜てやまない = enduring heartfelt wish/gratitude. 〜を禁じ得ない = sudden, uncontrollable emotion triggered by news/events.",
            memoryTip = "禁じ (suppress) + 得ない (cannot) = literally 'cannot forbid this feeling from rising'!",
            exercise = exercise("「あまりに無責任な弁明に、呆れと怒りを（＿＿＿）。」",
                listOf("禁じ得ない", "禁じかねない", "やまない", "余儀なくされた"), 0,
                mt("Strong nouns 呆れと怒り take 〜を禁じ得ない.", "أسماء المشاعر القوية تأخذ 〜を禁じ得ない.", "Noms d'émotion → 〜を禁じ得ない.", "Gefühlsnomen → 〜を禁じ得ない.", "Sustantivos de emoción → 〜を禁じ得ない.", "强烈情感名词后接〜を禁じ得ない。")),
            prerequisites = listOf("g_n3_016", "g_n1_007"),
            relatedIds = listOf("g_n1_005", "g_n1_007")
        ),
        lesson(
            id = "g_n1_017",
            orderIndex = 17,
            level = JlptLevel.N1,
            name = "〜てからというもの (Ever Since That Turning Point)",
            structure = "V(て-form) + からというもの",
            formation = "Verb て-form + からというもの + continuing major change",
            topic = "Turning Points",
            meaning = mt(
                "Ever since (a decisive turning point that dramatically changed everything afterward).",
                "منذ أن (نقطة تحوّل فاصلة غيّرت كل ما تلاها).",
                "Depuis que (tournant décisif qui a tout changé).",
                "Seitdem (entscheidender Wendepunkt).",
                "Desde que (punto de inflexión decisivo).",
                "自从……以后（强调重大转折后的持续变化）。"
            ),
            explanation = mt(
                "Stronger and more evocative than plain 〜てから, this pattern highlights a life-changing event after which a completely new state has persisted continuously.",
                "أقوى وأبلغ من 〜てから العادية؛ تُبرز حدثاً فارقاً استمرت آثاره والتغيّرات الناتجة عنه باستمرار بعده.",
                "Plus fort que 〜てから : souligne un événement charnière suivi d'un état nouveau et durable.",
                "Stärker als 〜てから: hebt einen Wendepunkt hervor, dessen Folge dauerhaft anhält.",
                "Más enfático que 〜てから: remarca un cambio duradero tras un hito clave.",
                "比普通的〜てから语气更强，强调某个重要转折之后一直持续的显著变化。"
            ),
            politeForm = "子どもが生まれてからというもの、生活が一変しました。",
            casualForm = "子どもが生まれてからというもの、生活が一変した。",
            positiveForm = "留学してからというもの、視野が大きく広がった。",
            negativeForm = "事故に遭ってからというもの、一度も運転していない。",
            conjugations = listOf(
                conj("Ongoing state", "引っ越してからというもの、毎日歩いている", "〜てからというもの"),
                conj("Negative shift", "失敗してからというもの、話さなくなった", "〜てからというもの"),
                conj("Past realization", "出会ってからというもの、明るくなった", "〜てからというもの")
            ),
            examples = listOf(
                ex("その本を読んでからというもの、彼の考え方は大きく変わった。", "その本[ほん]を読[よ]んでからというもの、彼[かれ]の考[かんが]え方[かた]は大[おお]きく変[か]わった。",
                    mt("Ever since reading that book, his way of thinking changed dramatically.", "منذ أن قرأ ذلك الكتاب تغيّر تفكيره بشكل جذري.", "Depuis qu'il a lu ce livre, sa façon de penser a beaucoup changé.", "Seit er dieses Buch las, hat sich sein Denken stark geändert.", "Desde que leyó ese libro, su forma de pensar cambió mucho.", "自从读了那本书之后，他的想法发生了巨大变化。"),
                    "Sono hon o yonde kara to iu mono, kare no kangaekata wa ōkiku kawatta."),
                ex("一人暮らしを始めてからというもの、親のありがたみを痛感している。", "一人暮[ひとりぐ]らしを始[はじ]めてからというもの、親[おや]のありがたみを痛感[つうかん]している。",
                    mt("Ever since I started living alone, I've deeply felt gratitude for my parents.", "منذ بدأت العيش وحدي أدركت تماماً قيمة الوالدين.", "Depuis que je vis seul, je mesure tout ce que je dois à mes parents.", "Seit ich allein wohne, weiß ich meine Eltern erst recht zu schätzen.", "Desde que vivo solo, valoro profundamente a mis padres.", "自从开始独居以来，我深切体会到了父母的不易。"),
                    "Hitorigurashi o hajimete kara to iu mono, oya no arigatami o tsūkan shite iru.")
            ),
            usageSituations = mt("Memoirs, essays, interviews reflecting on turning points.", "السير الذاتية والمقالات والمقابلات التأملية.", "Récits de vie, essais.", "Biografien, Essays.", "Memorias, ensayos.", "回忆录、随笔、访谈回顾人生转折。"),
            commonMistakes = "Avoid using 〜てからというもの for tiny one-time actions (*手を洗ってからというもの食べた is unnatural).",
            exceptions = "The second clause always describes an enduring change, habit, or ongoing state.",
            similarPatterns = listOf("〜てから", "〜を契機に", "〜て以来"),
            detailedComparison = "〜を契機に = formal kickoff of a project/change. 〜てからというもの = reflective 'ever since that moment, life hasn't been the same'.",
            memoryTip = "から (since) + というもの (that very thing!) → spotlights the unforgettable turning point.",
            exercise = exercise("「留学から帰国し（＿＿＿）、彼は驚くほど積極的になった。」",
                listOf("てからというもの", "るやいなや", "んがために", "ながらも"), 0,
                mt("Describing a lasting personal transformation since returning → てからというもの.", "وصف تغيّر جذري مستمر منذ العودة ← てからというもの.", "Changement durable → てからというもの.", "Dauerhafte Veränderung → てからというもの.", "Cambio duradero → てからというもの.", "描写回国后一直持续的转变用〜てからというもの。")),
            prerequisites = listOf("g_n4_006", "g_n2_014"),
            relatedIds = listOf("g_n2_014")
        ),
        lesson(
            id = "g_n1_018",
            orderIndex = 18,
            level = JlptLevel.N1,
            name = "〜ともなると / 〜ともなれば (Once It Reaches the Level Of)",
            structure = "Noun / V(dict.) + ともなると / ともなれば",
            formation = "Attach ともなると or ともなれば to a notable milestone, rank, or season noun",
            topic = "Condition",
            meaning = mt(
                "Once it reaches the level/stage of; when it comes to something as big as.",
                "حين يصل الأمر إلى مستوى؛ عندما يتعلق الأمر بشيء بهذا الحجم.",
                "Une fois arrivé au niveau de ; dès qu'il s'agit de.",
                "Sobald es das Ausmaß von … erreicht.",
                "Una vez que alcanza el nivel de.",
                "一旦到了……的地步；如果是……（那么理所当然会……）。"
            ),
            explanation = mt(
                "Emphasizes that reaching a major milestone, high status, or peak season naturally brings corresponding demands, difficulty, or grandeur.",
                "تؤكد أن بلوغ مرحلة كبرى أو مكانة رفيعة يستتبع بطبيعته متطلبات أو ظروفاً مختلفة تماماً.",
                "Souligne qu'un stade élevé entraîne naturellement des exigences particulières.",
                "Hebt hervor, dass ein hohes Niveau besondere Folgen mit sich bringt.",
                "Destaca que un nivel alto conlleva naturalmente ciertas exigencias.",
                "强调一旦达到较高阶段、地位或特定时节，自然会伴随相应的难度、规模或变化。"
            ),
            politeForm = "部長ともなると、責任の重さが違います。",
            casualForm = "十二月ともなれば、朝晩かなり冷える。",
            positiveForm = "世界大会ともなると、選手のレベルが違う。",
            negativeForm = "プロともなると、ミスは許されない。",
            conjugations = listOf(
                conj("Rank", "社長ともなると", "社長ともなると"),
                conj("Season", "真夏ともなれば", "真夏ともなれば"),
                conj("Event", "全国規模ともなると", "全国規模ともなると"),
                conj("Verb", "独立するともなれば", "独立するともなれば")
            ),
            examples = listOf(
                ex("部長ともなると、日々の判断に大きな責任が伴う。", "部長[ぶちょう]ともなると、日々[ひび]の判断[はんだん]に大[おお]きな責任[せきにん]が伴[ともな]う。",
                    mt("Once you reach department head, daily decisions carry heavy responsibility.", "حين تصبح رئيس قسم، تحمل قراراتك اليومية مسؤولية جسيمة.", "Une fois directeur de service, chaque décision pèse lourd.", "Als Abteilungsleiter trägt jede Entscheidung großes Gewicht.", "Al llegar a jefe de departamento, cada decisión conlleva gran responsabilidad.", "一旦当上部长，每天的判断都伴随着重大责任。"),
                    "Buchō to mo naru to, hibi no handan ni ōkina sekinin ga tomonau."),
                ex("十二月ともなれば、北海道では一面の銀世界になる。", "十二月[じゅうにがつ]ともなれば、北海道[ほっかいどう]では一面[いちめん]の銀世界[ぎんせかい]になる。",
                    mt("By the time December arrives, Hokkaido turns into a blanket of snow.", "مع حلول ديسمبر تتحول هوكايدو إلى عالم أبيض من الثلج.", "En décembre, Hokkaido se couvre de neige.", "Im Dezember versinkt Hokkaido im Schnee.", "Al llegar diciembre, Hokkaido se cubre de nieve.", "一到十二月，北海道就变成一片银装素裹的世界。"),
                    "Jūnigatsu to mo nareba, Hokkaidō de wa ichimen no ginsekai ni naru.")
            ),
            usageSituations = mt("Career discussions, seasonal essays, and describing major events.", "مناقشات المناصب والمقالات الموسمية ووصف الفعاليات الكبرى.", "Carrière, saisons, grands événements.", "Karriere, Jahreszeiten, Großereignisse.", "Carrera, estaciones, grandes eventos.", "讨论职位责任、季节风物及重大赛事。"),
            commonMistakes = "Don't use for mundane, ordinary states (avoid 学生ともなると for simple basics unless emphasizing maturity).",
            exceptions = "ともなると and ともなれば are largely interchangeable; ともなれば leans slightly more literary.",
            similarPatterns = listOf("〜になると", "〜に至っては"),
            detailedComparison = "〜になると = neutral 'when it becomes'. 〜ともなると adds weight: 'when it reaches something as big/high as X!'.",
            memoryTip = "と + も + なる + と = 'when it even becomes X, of course things change!'",
            exercise = exercise("「国家プロジェクト（＿＿＿）、予算の規模も桁違いだ。」",
                listOf("ともなると", "に至っては", "をよそに", "たりとも"), 0,
                mt("Emphasize the grand scale of a national project → ともなると.", "إبراز حجم المشروع الوطني ← ともなると.", "Grande échelle → ともなると.", "Großes Ausmaß → ともなると.", "Gran escala → ともなると.", "强调“一旦上升到国家项目级别”用ともなると。")),
            prerequisites = listOf("g_n2_014"),
            relatedIds = listOf("g_n1_019")
        ),
        lesson(
            id = "g_n1_019",
            orderIndex = 19,
            level = JlptLevel.N1,
            name = "〜に至っては (When It Comes To — Extreme Case)",
            structure = "Noun + に至っては / に至っても",
            formation = "Attach に至っては to a noun highlighting an extreme or worst-case example",
            topic = "Emphasis",
            meaning = mt(
                "When it comes to; as for (singling out an extreme, usually negative case).",
                "أما فيما يتعلق بـ (إبراز حالة قصوى أو أسوأ مثال).",
                "En ce qui concerne (cas extrême, souvent négatif).",
                "Was … betrifft (Extremfall, meist negativ).",
                "En cuanto a (caso extremo, generalmente negativo).",
                "至于……；说到……（举出极端或最严重的例子）。"
            ),
            explanation = mt(
                "Used after mentioning general problems to spotlight one extreme case that stands out—almost always in a critical or shocked tone.",
                "تُستخدم بعد ذكر مشكلات عامة لتسليط الضوء على حالة متطرفة لافتة بنبرة نقدية غالباً.",
                "Met en relief un cas extrême après un constat général.",
                "Hebt nach allgemeinen Beispielen einen Extremfall hervor.",
                "Destaca un caso extremo tras mencionar ejemplos generales.",
                "在前文列举一般情况后，进一步点出最为极端或令人吃惊的个例（多含批评语气）。"
            ),
            politeForm = "彼は返事もせず、謝罪に至っては一言もありませんでした。",
            casualForm = "部長に至っては会議に出席すらしなかった。",
            positiveForm = "今年に至っては一度も雪が降っていない。",
            negativeForm = "一部の店舗に至っては連絡すら取れない状況だ。",
            conjugations = listOf(
                conj("Extreme case", "彼に至っては", "彼に至っては"),
                conj("Extreme year", "昨年に至っては", "昨年に至っては"),
                conj("Even if (〜ても)", "今に至っても", "今に至っても"),
                conj("Up to (〜まで)", "細部に至るまで", "細部に至るまで")
            ),
            examples = listOf(
                ex("どの部署も遅れているが、営業部に至っては着手すらしていない。", "どの部署[ぶしょ]も遅[おく]れているが、営業部[えいぎょうぶ]に至[いた]っては着手[ちゃくしゅ]すらしていない。",
                    mt("Every department is behind, and as for sales, they haven't even started.", "كل الأقسام متأخرة، أما قسم المبيعات فلم يبدأ حتى.", "Tous les services sont en retard ; quant aux ventes, elles n'ont même pas commencé.", "Alle Abteilungen hinken hinterher; der Vertrieb hat nicht einmal begonnen.", "Todos los departamentos van tarde; en cuanto a ventas, ni siquiera ha empezado.", "各部门都延期了，至于销售部甚至连动手都没动。"),
                    "Dono busho mo okurete iru ga, eigyōbu ni itatte wa chakushu sura shite inai."),
                ex("最近物価が高いが、野菜に至っては去年の倍の値段だ。", "最近[さいきん]物価[ぶっか]が高[たか]いが、野菜[やさい]に至[いた]っては去年[きょねん]の倍[ばい]の値段[ねだん]だ。",
                    mt("Prices are high lately, and vegetables are double last year's price.", "الأسعار مرتفعة مؤخراً، أما الخضار فضعف سعر العام الماضي.", "Les prix sont élevés, et les légumes ont doublé par rapport à l'an dernier.", "Alles ist teuer, bei Gemüse zahlt man sogar das Doppelte.", "Los precios están altos y las verduras cuestan el doble.", "最近物价很高，说到蔬菜更是去年的两倍。"),
                    "Saikin bukka ga takai ga, yasai ni itatte wa kyonen no bai no nedan da.")
            ),
            usageSituations = mt("Editorials, formal criticism, audit reports, and highlighting extreme outliers.", "المقالات الافتتاحية والنقد الرسمي وتقارير المراجعة.", "Éditoriaux, critiques, rapports.", "Leitartikel, Kritik, Berichte.", "Editoriales, críticas, informes.", "社论、正式批评及突出极端个例。"),
            commonMistakes = "Don't confuse 〜に至っては (single extreme case, usually negative) with 〜に至るまで (all the way down to every detail).",
            exceptions = "Can appear with rare positive extremes when contrasting sheer astonishment.",
            similarPatterns = listOf("〜に至るまで", "〜ともなると"),
            detailedComparison = "〜に至るまで covers the whole range through the smallest detail. 〜に至っては zooms onto one shocking outlier.",
            memoryTip = "至る (reach) + は (contrast) = 'when it reaches THIS extreme case…!'",
            exercise = exercise("「多くの人が不満を持っているが、彼（＿＿＿）辞表を出してしまった。」",
                listOf("に至っては", "に至るまで", "を皮切りに", "と相まって"), 0,
                mt("Spotlight the single extreme case of quitting → に至っては.", "إبراز الحالة القصوى بالاستقالة ← に至っては.", "Cas extrême → に至っては.", "Extremfall → に至っては.", "Caso extremo → に至っては.", "点出“至于他更是辞职了”这一极端例子用に至っては。")),
            prerequisites = listOf("g_n1_014"),
            relatedIds = listOf("g_n1_014", "g_n1_018")
        ),
        lesson(
            id = "g_n1_020",
            orderIndex = 20,
            level = JlptLevel.N1,
            name = "〜ないものか (Can't Someone / I Wish)",
            structure = "V(ない-form) + ものか / ものだろうか",
            formation = "Attach ものか or ものだろうか to a verb's ない-form (often potential ない)",
            topic = "Desire",
            meaning = mt(
                "I wish there were a way to…; isn't it somehow possible to…?",
                "ليت هناك طريقة لـ...؛ ألا يمكن بطريقة ما...؟",
                "N'y aurait-il pas moyen de… ? / Si seulement…",
                "Gäbe es doch bloß eine Möglichkeit, zu …!",
                "Ojalá hubiera alguna manera de…",
                "难道就不能……吗？；真希望能够……。"
            ),
            explanation = mt(
                "Expresses a strong longing or wistful wish for something that currently seems difficult or out of reach.",
                "تعبّر عن أمنية قوية أو تمنٍّ ملحّ لأمر يبدو صعب المنال في الوقت الحالي.",
                "Exprime un souhait ardent pour quelque chose de difficile à atteindre.",
                "Drückt einen sehnlichen Wunsch nach etwas Schwererreichbarem aus.",
                "Expresa un fuerte deseo por algo difícil de lograr.",
                "表达对难以实现之事的强烈期盼或感叹。"
            ),
            politeForm = "もっと簡単に手続きできないものでしょうか。",
            casualForm = "何とかならないものか。",
            positiveForm = "もう一度会えないものだろうか。",
            negativeForm = "無駄な会議を減らせないものか。",
            conjugations = listOf(
                conj("Wistful", "できないものか", "できないものか"),
                conj("Polite", "ならないものでしょうか", "ならないだろうか"),
                conj("Potential", "買えないものか", "買えないものか"),
                conj("Rhetorical", "忘れられるものか", "忘れられるものか")
            ),
            examples = listOf(
                ex("もう少し通勤時間を短くできないものかと考えている。", "もう少[すこ]し通勤[つうきん]時間[じかん]を短[みじか]くできないものかと考[かんが]えている。",
                    mt("I keep wondering if there isn't a way to shorten my commute a bit.", "أتساءل دائماً إن كان بالإمكان تقصير وقت التنقل قليلاً.", "Je me demande s'il n'y aurait pas moyen de raccourcir mon trajet.", "Ich frage mich, ob ich den Arbeitsweg nicht etwas verkürzen könnte.", "Me pregunto si no habrá forma de acortar mi trayecto.", "我一直在想能不能把通勤时间再缩短一点。"),
                    "Mō sukoshi tsūkin jikan o mijikaku dekinai mono ka to kangaete iru."),
                ex("この問題を平和的に解決できないものでしょうか。", "この問題[もんだい]を平和的[へいわてき]に解決[かいけつ]できないものでしょうか。",
                    mt("Isn't there some way this issue can be resolved peacefully?", "ألا توجد طريقة لحل هذه القضية سلمياً؟", "N'est-il pas possible de résoudre ce problème pacifiquement ?", "Lässt sich dieses Problem nicht friedlich lösen?", "¿No habrá manera de resolver esto pacíficamente?", "难道就不能和平解决这个问题吗？"),
                    "Kono mondai o heiwateki ni kaiketsu dekinai mono deshō ka.")
            ),
            usageSituations = mt("Editorial longing, heartfelt wishes, problem-solving monologues, and polite proposals.", "التمنّي في المقالات والخواطر وحل المشكلات والمقترحات اللطيفة.", "Souhaits, éditoriaux, réflexion.", "Wünsche, Kommentare, Überlegungen.", "Deseos, editoriales, propuestas.", "社论期盼、内心独白及委婉建议。"),
            commonMistakes = "Watch context! Affirmative 〜るものか means fierce refusal ('As if I would!'), whereas negative 〜ないものか means heartfelt wish!",
            exceptions = "Often preceded by どうか or 何とか.",
            similarPatterns = listOf("〜てやまない", "〜たいものだ"),
            detailedComparison = "〜るものか = emphatic 'NO WAY I will!'. 〜ないものか = hopeful 'I wish it could be!'.",
            memoryTip = "Positive + ものか = angry refusal. Negative + ものか = gentle longing wish!",
            exercise = exercise("「なんとか費用を抑え（＿＿＿）と、皆で知恵を絞っている。」",
                listOf("られないものか", "るものか", "ざるものか", "かねるものか"), 0,
                mt("Wistful wish 'isn't there a way to keep costs down?' → られないものか.", "تمنّي إيجاد طريقة لخفض التكاليف ← られないものか.", "Souhait → られないものか.", "Wunsch → られないものか.", "Deseo → られないものか.", "期盼“能否控制成本”用否定＋ものか：られないものか。")),
            prerequisites = listOf("g_n1_016"),
            relatedIds = listOf("g_n1_005")
        ),
        lesson(
            id = "g_n1_021", orderIndex = 21, level = JlptLevel.N1,
            name = "〜ならいざ知らず (Maybe If X, But...)",
            structure = "N / V(plain) + ならいざ知らず",
            formation = "Attach ならいざ知らず (or はいざ知らず) after a noun or plain verb/clause.",
            topic = "Concession & Contrast",
            meaning = mt("maybe if it were X, but (for Y it's unacceptable/different)", "ربما لو كان كذا، لكن هنا الأمر مختلف", "passe encore pour X, mais", "bei X vielleicht, aber...", "quizá si fuera X, pero...", "如果是……倒还罢了，可是……"),
            explanation = mt("Concedes that something might be understandable in an extreme or past case (X), then sharply contrasts why the actual case (Y) is unreasonable or different.", "تُسلّم بأن الأمر قد يُتفهم في حالة أخرى لكنه غير مقبول في الحالة الحالية.", "Conception rhétorique soulignant le caractère déraisonnable du cas actuel.", "Hebt den Kontrast zwischen verständlichem X und unangebrachtem Y hervor.", "Contrasta un caso aceptable con el actual.", "让步对比：前项X姑且不论，后项Y则完全说不过去或截然不同。"),
            politeForm = "昔ならいざ知らず、今は違います", casualForm = "昔ならいざ知らず、今は違う",
            positiveForm = "子どもならいざ知らず", negativeForm = "N/A",
            conjugations = listOf(conj("Noun", "初心者ならいざ知らず", "昔ならいざ知らず"), conj("Particle", "都会はいざ知らず", "東京ならいざ知らず")),
            examples = listOf(
                ex("初心者ならいざ知らず、プロがそんなミスをするとは驚いた。", "初心者[しょしんしゃ]ならいざ知[し]らず、プロがそんなミスをするとは驚[おどろ]いた。", mt("I could understand if it were a beginner, but I'm stunned a pro made that mistake.", "ربما يُعذر المبتدئ، لكن خطأ المحترف صادم.", "Un débutant passe encore, mais un pro !", "Bei Anfängern okay, aber nicht bei Profis.", "Un novato pase, pero un profesional no.", "如果是新手倒也罢了，专业人士竟犯这种错令人惊讶。")),
                ex("昔ならいざ知らず、現代ではオンライン会議が当たり前だ。", "昔[むかし]ならいざ知[し]らず、現代[げんだい]ではオンライン会議[かいぎ]が当[あ]たり前[まえ]だ。", mt("Perhaps in the past, but nowadays online meetings are completely normal.", "ربما قديماً، لكن الاجتماعات عبر الإنترنت طبيعية الآن.", "Jadis peut-être, mais aujourd'hui c'est courant.", "Früher vielleicht, heute sind Online-Meetings normal.", "Antes quizá, pero hoy es normal.", "过去或许如此，但在现代线上会议已成常态。"))
            ),
            usageSituations = mt("Editorials, formal criticism, contrasting eras or skill levels.", "المقالات والنقد الرسمي والمقارنة بين الأزمنة.", "Éditoriaux, critique.", "Kommentare, Kritik.", "Editoriales, crítica.", "评论文章、指出时代变化或严厉评述。"),
            commonMistakes = "Don't omit the contrasting clause that follows — it always builds a two-part contrast.",
            exceptions = "Also seen with は: 昔はいざ知らず.",
            similarPatterns = listOf("〜とはいえ", "〜ならともかく"),
            detailedComparison = "〜ならともかく is everyday and neutral; 〜ならいざ知らず is formal, sharper, and literary.",
            memoryTip = "いざ知らず = 'I wouldn't know about that other case, BUT here...'",
            exercise = exercise("Maybe if you were a child, but as an adult: 子ども（　）、大人なら責任を持つべきだ。", listOf("ならいざ知らず", "を皮切りに", "にかかわらず", "に応じて"), 0, mt("Use 〜ならいざ知らず to contrast X with Y.", "استخدم 〜ならいざ知らず للمقابلة الحادة.", "〜ならいざ知らず marque ce contraste.", "〜ならいざ知らず kontrastiert X und Y.", "〜ならいざ知らず contrasta X e Y.", "让步对比用〜ならいざ知らず。")),
            prerequisites = listOf("g_n2_002", "g_n1_019"),
            relatedIds = listOf("g_n1_019")
        ),
        lesson(
            id = "g_n1_022", orderIndex = 22, level = JlptLevel.N1,
            name = "〜かたがた (Taking the Opportunity To)",
            structure = "N (formal action) + かたがた",
            formation = "Attach かたがた after formal verbal nouns like ご挨拶, お礼, ご報告, 散歩, お詫び.",
            topic = "Formal & Business",
            meaning = mt("while also / taking the opportunity to", "وبهذه المناسبة / وأيضاً لغرض", "tout en profitant pour", "zugleich / bei dieser Gelegenheit", "aprovechando para", "顺便；藉此机会一并"),
            explanation = mt("An elegant formal pattern (common in business emails and greetings) expressing two respectful purposes combined in a single visit or letter.", "أسلوب رسمي أنيق يجمع غرضين محترمين في زيارة أو رسالة واحدة.", "Formule soignée combinant deux objectifs.", "Formelle Wendung für zwei Zwecke.", "Expresión formal para dos propósitos.", "高雅书面语，表示一次拜访或致信兼顾两项礼节性目的。"),
            politeForm = "お礼かたがた伺います", casualForm = "お礼かたがた伺う",
            positiveForm = "ご挨拶かたがた", negativeForm = "N/A",
            conjugations = listOf(conj("Business", "お礼かたがたご連絡いたしました", "ご報告かたがたお伺いします"), conj("Everyday Formal", "散歩かたがた買い物に行く", "見物かたがた訪れる")),
            examples = listOf(
                ex("お礼かたがた、ご挨拶に伺いたいと存じます。", "お礼[れい]かたがた、ご挨拶[あいさつ]に伺[うかが]いたいと存[ぞん]じます。", mt("I would like to visit to pay my respects while also expressing my thanks.", "أود الزيارة لإلقاء التحية وتقديم الشكر معاً.", "Je souhaite vous rendre visite pour vous remercier.", "Ich möchte mich bei dieser Gelegenheit bedanken.", "Quisiera visitarle para agradecerle.", "我想借致谢之机一并登门问候。")),
                ex("散歩かたがた、近所の本屋まで歩いてみた。", "散歩[さんぽ]かたがた、近所[きんじょ]の本屋[ほんや]まで歩[ある]いてみた。", mt("Taking the chance for a walk, I strolled over to the neighborhood bookstore.", "مشيتُ إلى مكتبة الحي بغرض التنزه أيضاً.", "En profitant d'une balade, je suis allé à la librairie.", "Auf einem Spaziergang ging ich zur Buchhandlung.", "Aprovechando el paseo, fui a la librería.", "顺便散散步，走到附近的书店去了。"))
            ),
            usageSituations = mt("Business letters, New Year greetings, courteous visits.", "رسائل العمل والتحيات الرسمية.", "Lettres d'affaires, visites.", "Geschäftsbriefe.", "Cartas formales.", "商务邮件、拜访致谢、正式书信。"),
            commonMistakes = "Never attach directly to a verb (*食べるかたがた×) — always a noun!",
            exceptions = "Closely related to 〜がてら (slightly lighter/more everyday).",
            similarPatterns = listOf("〜がてら", "〜つつ"),
            detailedComparison = "〜がてら is friendly and everyday; 〜かたがた is distinctly formal and respectful.",
            memoryTip = "かたがた carries two polite errands on one shoulder.",
            exercise = exercise("I visited while taking the opportunity to apologize: お詫び（　）お伺いしました。", listOf("かたがた", "ながら", "ばかりに", "に至るまで"), 0, mt("Attach かたがた to formal noun お詫び.", "أضف かたがた بعد الاسم الرسمي お詫び.", "Nom formel + かたがた.", "Formelles Nomen + かたがた.", "Sustantivo formal + かたがた.", "正式名词お詫び后接かたがた。")),
            prerequisites = listOf("g_n2_004"),
            relatedIds = listOf("g_n2_003", "g_n2_004")
        ),
        lesson(
            id = "g_n1_023", orderIndex = 23, level = JlptLevel.N1,
            name = "〜ずじまい (Ended Up Not Doing)",
            structure = "V(ない-stem) + ずじまい",
            formation = "Attach ずじまい (〜ずじまいだった / 〜ずじまいに終わった) to the ない-stem (する → せずじまい).",
            topic = "Regret & Outcome",
            meaning = mt("ended up never doing / finished without", "انتهى الأمر دون أن أفعل", "finir par ne jamais faire", "am Ende doch nicht getan", "acabar sin hacer", "最终没能……；结果一直没……"),
            explanation = mt("Carries quiet regret that something you intended or hoped to do kept getting delayed until the chance disappeared.", "تحمل ندمًا هادئًا على تأجيل أمر كنت تنويه حتى فاتت فرصته.", "Regret discret d'une occasion manquée.", "Bedauern über etwas Nie-Erledigtes.", "Pena por algo que quedó sin hacer.", "略带遗憾地表示原本打算做却一直拖到结束都没做成。"),
            politeForm = "行かずじまいでした", casualForm = "行かずじまいだった",
            positiveForm = "会えずじまいに終わった", negativeForm = "N/A",
            conjugations = listOf(conj("Godan", "読まずじまい", "言わずじまい"), conj("Irregular", "せずじまい", "来ずじまい")),
            examples = listOf(
                ex("忙しくて、結局その映画は見ずじまいだった。", "忙[いそが]しくて、結局[けっきょく]その映画[えいが]は見[み]ずじまいだった。", mt("I was so busy that I ended up never seeing that movie.", "كنت مشغولاً فانتهى بي الأمر دون مشاهدة الفيلم.", "Trop occupé, j'ai fini par ne jamais voir ce film.", "Vor lauter Stress sah ich den Film doch nicht.", "Tan ocupado que acabé sin ver la película.", "因为太忙，结果那部电影终究还是没看成。")),
                ex("お礼を言えずじまいに別れてしまい、後悔している。", "お礼[れい]を言[い]えずじまいに別[わか]れてしまい、後悔[こうかい]している。", mt("I regret parting ways without ever getting to say thank you.", "أندم على الفراق دون أن أتمكن من قول شكراً.", "Je regrette d'être parti sans dire merci.", "Ich bedauere, ohne Dank gegangen zu sein.", "Lamento despedirme sin dar las gracias.", "一直没能说声谢谢就分别了，真遗憾。"))
            ),
            usageSituations = mt("Reflecting on missed chances, unfinished books, unspoken thanks.", "الندم على الفرص الفائتة أو الكتب غير المقروءة.", "Occasions manquées.", "Verpasste Chancen.", "Ocasiones perdidas.", "回顾遗憾、错过的机会或未完成的事。"),
            commonMistakes = "Remember irregular する → せずじまい (NOT *しずじまい).",
            exceptions = "Also written 〜ず仕舞い.",
            similarPatterns = listOf("〜ないまま", "〜ずに終わる"),
            detailedComparison = "〜ないまま notes a continuing state; 〜ずじまい closes the chapter with finality and regret.",
            memoryTip = "ず (without) + じまい (closing up shop) = closed the door without doing it!",
            exercise = exercise("In the end I never did contact him: 結局連絡（　）だった。", listOf("せずじまい", "しずじまい", "しないじまい", "せぬまじき"), 0, mt("Irregular verb する takes classical negative せず + じまい.", "الفعل الشاذ する يأخذ せず + じまい.", "する → せずじまい.", "する → せずじまい.", "する → せずじまい.", "する的文语否定为せず＋じまい。")),
            prerequisites = listOf("g_n3_016", "g_n1_016"),
            relatedIds = listOf("g_n1_016")
        )
    )
}
