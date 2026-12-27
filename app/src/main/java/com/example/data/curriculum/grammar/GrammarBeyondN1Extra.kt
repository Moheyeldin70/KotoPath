package com.example.data.curriculum.grammar

import com.example.domain.GrammarClassification
import com.example.domain.GrammarLesson
import com.example.domain.JlptLevel

/**
 * 65 additional Beyond-N1 literary, classical, legal & academic grammar lessons (g_n1p_018..g_n1p_082).
 * Combined with GrammarBeyondN1 (17 lessons), brings BEYOND_N1 to 82 lessons (407 total).
 * Split into lazy-loaded parts to keep JVM <clinit> safely under 64KB.
 */
object GrammarBeyondN1Extra {
    val lessons: List<GrammarLesson> by lazy {
        part1() + part2() + part3()
    }

    private fun part1(): List<GrammarLesson> = listOf(
        lesson(
            id = "g_n1p_018", orderIndex = 18, level = JlptLevel.BEYOND_N1,
            name = "〜ずば (If Not (Classical Conditional))", structure = "V(ない-stem) + ずば",
            formation = "Classical negative ず + conditional ば (する → せずば)", topic = "Classical",
            meaning = mt("unless; if one does not", "إن لم؛ ما لم", "à moins que (classique)", "wenn nicht (klassisch)", "a menos que", "若不……；除非"),
            explanation = mt("Archaic literary conditional equivalent to 〜なければ, common in proverbs, slogans, and solemn prose.", "شرط كلاسيكي يقابل 〜なければ، يكثر في الأمثال والخطب الجليلة.", "Conditionnel négatif classique.", "Klassischer negativer Konditionalsatz.", "Condicional negativo clásico.", "古语否定假定，相当于現代语的〜なければ。"),
            politeForm = "求めずば与えられません", casualForm = "求めずば与えられず",
            positiveForm = "〜ずば", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "求めずば与えられません", "求めずば与えられず")
            ),
            examples = listOf(
                ex("虎穴に入らずんば虎子を得ず。", "虎穴[こけつ]に入[い]らずんば虎子[こじ]を得[え]ず。",
                    mt("Nothing ventured, nothing gained.", "من لا يجازف لا يظفر بالمراد.", "Qui ne risque rien n'a rien.", "Wer nicht wagt, der nicht gewinnt.", "Quien no arriesga no gana.", "不入虎穴，焉得虎子。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Don't confuse with ざる (modifying noun).",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "ず = archaic not, ば = if.",
            exercise = exercise("Complete the proverb: 虎穴に入（　）虎子を得ず。",
                listOf("らずんば", "らないば", "ればこそ", "るべく"), 0,
                mt("Classical proverb uses 〜ず(ん)ば.", "المثل يستخدم 〜ず(ん)ば الكلاسيكية.", "Proverbe classique en ず(ん)ば.", "Klassisches Sprichwort.", "Proverbio clásico.", "古谚使用〜ず(ん)ば。")),
            prerequisites = listOf("g_n1p_010"),
            relatedIds = listOf("g_n1p_010"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_019", orderIndex = 19, level = JlptLevel.BEYOND_N1,
            name = "〜たる所以 (The Reason Why One Is)", structure = "N + たる所以[ゆえん]",
            formation = "Classical copula たる + 所以 (reason/origin)", topic = "Academic",
            meaning = mt("the very reason why; what makes ~ truly ~", "السبب الحقيقي وراء؛ سرّ كون", "la raison même pour laquelle", "der eigentliche Grund", "la razón por la cual", "之所以成为……的原因"),
            explanation = mt("High-register academic expression explaining the defining basis behind someone's status, reputation, or success.", "أسلوب أكاديمي رفيع يوضح جوهر السبب وراء مكانة شيء أو نجاحه.", "Expression académique soutenue.", "Gehobener wissenschaftlicher Ausdruck.", "Expresión académica elevada.", "书面高阶表达，说明某人或某事物之所以如此的根本原因。"),
            politeForm = "名作たる所以でございます", casualForm = "名作たる所以だ",
            positiveForm = "〜たる所以", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "名作たる所以でございます", "名作たる所以だ")
            ),
            examples = listOf(
                ex("それこそが、本書が古典たる所以である。", "それこそが、本書[ほんしょ]が古典[こてん]たる所以[ゆえん]である。",
                    mt("That is precisely what makes this book a classic.", "ذلك تحديدًا هو سرّ كون هذا الكتاب عملاً كلاسيكيًا.", "C'est précisément ce qui fait de ce livre un classique.", "Genau das macht dieses Buch zum Klassiker.", "Eso es lo que hace clásico a este libro.", "这正是本书之所以成为经典的原因。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Keep it for lofty nouns, not casual chatter.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "たる = being (classical), 所以 = reason.",
            exercise = exercise("Choose the formal phrase for 'what makes it a classic': 本書が古典（　）である。",
                listOf("たる所以", "の極み", "まじき", "とて"), 0,
                mt("〜たる所以 states the defining reason.", "〜たる所以 تبين العلة الجوهرية.", "〜たる所以 = raison d'être.", "〜たる所以 nennt den Kern.", "〜たる所以 da la razón.", "〜たる所以表示根本原因。")),
            prerequisites = listOf("g_n1_054"),
            relatedIds = listOf("g_n1p_014"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_020", orderIndex = 20, level = JlptLevel.BEYOND_N1,
            name = "〜べくもない (Cannot Possibly Be)", structure = "V(dict.) + べくもない",
            formation = "Classical べく + も + ない (する → すべくもない)", topic = "Classical",
            meaning = mt("there is no way to; impossible to", "مستحيل أن؛ ليس في الإمكان", "impossible de; hors de question", "unmöglich zu", "es imposible", "根本不可能……"),
            explanation = mt("Elevated literary way to say an action is utterly beyond reach or expectation, stronger than 〜できない.", "صياغة أدبية قوية لنفي إمكانية الفعل تمامًا.", "Négation littéraire de toute possibilité.", "Starke literarische Verneinung.", "Negación literaria firme.", "书面强否定，表示完全没有可能。"),
            politeForm = "比べるべくもありません", casualForm = "比べるべくもない",
            positiveForm = "〜べくもない", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "比べるべくもありません", "比べるべくもない")
            ),
            examples = listOf(
                ex("当時の技術では、現代の精密機器を再現すべくもなかった。", "当時[とうじ]の技術[ぎじゅつ]では、現代[げんだい]の精密機器[せいみつきき]を再現[さいげん]すべくもなかった。",
                    mt("With the technology of that era, reproducing modern precision devices was out of the question.", "بتقنية ذلك العصر كان يستحيل محاكاة الأجهزة الدقيقة الحديثة.", "À l'époque, il était impossible de reproduire ces appareils.", "Mit damaliger Technik war das völlig unmöglich.", "Con esa técnica era imposible reproducirlos.", "以当时的技术根本无法再现现代精密仪器。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "する becomes すべくもない (or するべくもない).",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "べく (ought/can) + もない (not even).",
            exercise = exercise("Select the literary 'cannot possibly compare': 二人の実力は比べる（　）。",
                listOf("べくもない", "のみならず", "や否や", "に足る"), 0,
                mt("〜べくもない denies all possibility.", "〜べくもない تنفي الإمكانية.", "〜べくもない = impossible.", "〜べくもない = unmöglich.", "〜べくもない = imposible.", "〜べくもない表示绝不可能。")),
            prerequisites = listOf("g_n1_020"),
            relatedIds = listOf("g_n1p_012"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_021", orderIndex = 21, level = JlptLevel.BEYOND_N1,
            name = "〜といわんばかり (As If To Say)", structure = "Plain / Imp. + といわんばかりに",
            formation = "と + 言わん (archaic volitional-neg.) + ばかりに", topic = "Literary",
            meaning = mt("as if to say; clearly implying", "وكأنه يقول؛ بنبرة توحي بأن", "comme pour dire", "als wollte man sagen", "como queriendo decir", "仿佛在说……似的"),
            explanation = mt("Vividly conveys unspoken words implied by a look, gesture, or silence.", "يصوّر ببراعة كلامًا غير منطوق توحي به النظرة أو الصمت.", "Rend une intention tacite très vive.", "Zeigt unausgesprochene Botschaften.", "Transmite un mensaje tácito.", "生动描绘神态或举动背后仿佛想说的话。"),
            politeForm = "早く帰れといわんばかりの態度でした", casualForm = "帰れといわんばかりだ",
            positiveForm = "〜といわんばかり", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "早く帰れといわんばかりの態度でした", "帰れといわんばかりだ")
            ),
            examples = listOf(
                ex("彼女は「もう聞くことはない」といわんばかりに席を立った。", "彼女[かのじょ]は「もう聞[き]くことはない」といわんばかりに席[せき]を立[た]った。",
                    mt("She stood up as if to say she had nothing more to hear.", "نهضت من مقعدها وكأنها تقول إنه لم يعد هناك ما تسمعه.", "Elle se leva comme pour dire qu'elle avait tout entendu.", "Sie stand auf, als wollte sie sagen, es sei genug.", "Se levantó como diciendo que no escucharía más.", "她起身离席，仿佛在说再也没有什么可听的了。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Requires quoting a clause or attitude before と.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "Extends 〜んばかり with 言わん.",
            exercise = exercise("Complete: 「もう十分だ」（　）席を立った。",
                listOf("といわんばかりに", "をもって", "にしかず", "なきにしもあらず"), 0,
                mt("〜といわんばかりに = as if to say.", "〜といわんばかりに = وكأنه يقول.", "〜といわんばかりに = comme pour dire.", "als wollte man sagen.", "como queriendo decir.", "表示仿佛在说。")),
            prerequisites = listOf("g_n1p_001"),
            relatedIds = listOf("g_n1p_001"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_022", orderIndex = 22, level = JlptLevel.BEYOND_N1,
            name = "〜なればこそ (Precisely Because It Is)", structure = "N / Na-adj + なればこそ",
            formation = "Classical copula なり conditional なれば + こそ", topic = "Literary",
            meaning = mt("precisely because one is ~", "تحديدًا لكونه؛ لأنها بالذات", "précisément parce qu'il est", "gerade weil man ~ ist", "precisamente por ser", "正因为是……"),
            explanation = mt("Elevated counterpart to 〜からこそ used with nouns and formal states to emphasize an honorable or weighty cause.", "صياغة أدبية أرقى من 〜からこそ لتأكيد العلة الجوهرية.", "Forme soutenue de 〜からこそ.", "Gehobenes 〜からこそ.", "Forma elevada de 〜からこそ.", "比〜からこそ更书面庄重，强调正因如此。"),
            politeForm = "盟友なればこそ申し上げます", casualForm = "盟友なればこそだ",
            positiveForm = "〜なればこそ", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "盟友なればこそ申し上げます", "盟友なればこそだ")
            ),
            examples = listOf(
                ex("真の盟友なればこそ、耳の痛い忠告もあえて口にする。", "真[しん]の盟友[めいゆう]なればこそ、耳[みみ]の痛[いた]い忠告[ちゅうこく]もあえて口[くち]にする。",
                    mt("Precisely because we are true allies, I dare offer even harsh advice.", "تحديدًا لأننا حليفان صادقان، أجرؤ على إسداء النصيحة الصريحة القاسية.", "Précisément parce que nous sommes alliés, j'ose te conseiller.", "Gerade weil wir echte Freunde sind, sage ich es offen.", "Por ser verdaderos aliados me atrevo a advertirte.", "正因为是真正的盟友，才敢直言忠告。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Do not add だ before なればこそ.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "なれば (being) + こそ (precisely).",
            exercise = exercise("Complete: 親しい間柄（　）、遠慮なく意見を交わせる。",
                listOf("なればこそ", "ごとき", "べからず", "や否や"), 0,
                mt("N + なればこそ = precisely because.", "N + なればこそ تعني بالتحديد لأنه.", "N + なればこそ.", "N + なればこそ.", "N + なればこそ.", "名词接なればこそ表正因为。")),
            prerequisites = listOf("g_n2_012"),
            relatedIds = listOf("g_n2_012"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_023", orderIndex = 23, level = JlptLevel.BEYOND_N1,
            name = "〜やれ〜やれ (Complaining About This and That)", structure = "やれ N/Clause やれ N/Clause",
            formation = "Repeated literary interjection やれ", topic = "Literary",
            meaning = mt("what with ~ and ~ (exhausting list)", "بين هذا وذاك من المتاعب", "tantôt ~ tantôt ~", "bald dies, bald das", "entre una cosa y otra", "又是……又是……（抱怨列举）"),
            explanation = mt("Expresses exasperation or exhaustion while listing repeated complaints, demands, or obligations.", "يفيد التبرم أو الإرهاق عند سرد مطالب أو أعباء متلاحقة.", "Exprime l'exaspération face aux exigences.", "Drückt Genervtheit über vieles aus.", "Expresa hartazgo al enumerar.", "带有厌烦或疲惫语气地列举种种琐事。"),
            politeForm = "やれ税金だやれ手続きだと大変でした", casualForm = "やれこれだやれそれだ",
            positiveForm = "〜やれ〜やれ", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "やれ税金だやれ手続きだと大変でした", "やれこれだやれそれだ")
            ),
            examples = listOf(
                ex("やれ締切だ、やれ会議だと、息つく暇もなく一週間が過ぎた。", "やれ締切[しめきり]だ、やれ会議[かいぎ]だと、息[いき]つく暇[ひま]もなく一週間[いっしゅうかん]が過[す]ぎた。",
                    mt("What with deadlines and meetings, the week flew by without a moment to breathe.", "بين مواعيد التسليم والاجتماعات مضى الأسبوع دون التقاط الأنفاس.", "Entre délais et réunions, la semaine s'est envolée.", "Vor lauter Fristen und Treffen verging die Woche im Flug.", "Entre plazos y reuniones voló la semana.", "又是截稿又是开会，一周喘不过气地过去了。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Usually followed by と.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "やれ... やれ... piles up complaints.",
            exercise = exercise("Which fits exasperated listing? （　）試験だ、（　）提出だ、と毎日忙しい。",
                listOf("やれ…やれ", "なり…なり", "つつ…つつ", "すら…すら"), 0,
                mt("やれ〜やれ lists tiring demands.", "やれ〜やれ لسرد المتاعب.", "やれ〜やれ = entre ci et ça.", "やれ〜やれ.", "やれ〜やれ.", "やれ〜やれ列举令人烦劳之事。")),
            prerequisites = listOf("g_n1_045"),
            relatedIds = listOf("g_n2_034"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_024", orderIndex = 24, level = JlptLevel.BEYOND_N1,
            name = "〜すら (Even (Emphatic Literary Particle))", structure = "N + すら (no が/を)",
            formation = "Literary focus particle replacing さえ", topic = "Literary",
            meaning = mt("even (extreme minimum)", "حتى (على الأقل في أقصى حد)", "même (littéraire)", "sogar (gehoben)", "incluso (literario)", "甚至……；连……都"),
            explanation = mt("More austere and forceful than 〜さえ; signals an extreme or shocking case where even the barest minimum fails or holds.", "أكثر رصانة وحدة من 〜さえ، لإبراز حالة قصوى صادمة.", "Plus incisif et soutenu que 〜さえ.", "Strenger und literarischer als 〜さえ.", "Más incisivo que 〜さえ.", "比〜さえ更凝练庄重，强调极端例子。"),
            politeForm = "名前すら知りません", casualForm = "名前すら知らない",
            positiveForm = "〜すら", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "名前すら知りません", "名前すら知らない")
            ),
            examples = listOf(
                ex("これほど重大な事実を、当事者すら把握していなかった。", "これほど重大[じゅうだい]な事実[じじつ]を、当事者[とうじしゃ]すら把握[はあく]していなかった。",
                    mt("Even the parties directly involved did not grasp so grave a fact.", "حتى الأطراف المعنية مباشرة لم تكن تدرك حقيقة بهذا الثقل.", "Même les intéressés ignoraient ce fait majeur.", "Selbst die Betroffenen kannten diese Tatsache nicht.", "Ni siquiera los implicados conocían el hecho.", "如此重大的事实，连当事人都未曾掌握。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Drops が/を directly after the noun.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "すら = stern さえ.",
            exercise = exercise("Choose the austere literary 'even': 彼に（　）解決は困難だった。",
                listOf("すら", "にて", "ゆえ", "ごとき"), 0,
                mt("すら emphasizes the extreme case.", "すら تبرز الحالة القصوى.", "すら = même (soutenu).", "すら = sogar.", "すら = incluso.", "すら强调极端事例。")),
            prerequisites = listOf("g_n3_030"),
            relatedIds = listOf("g_n1_026"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_025", orderIndex = 25, level = JlptLevel.BEYOND_N1,
            name = "〜のみか (Not Only — Literary)", structure = "Plain / N(である) + のみか",
            formation = "のみ (only) + rhetorical question か", topic = "Literary",
            meaning = mt("not only ~ (but also)", "ليس فحسب بل أيضًا", "non seulement (littéraire)", "nicht nur (gehoben)", "no solo (literario)", "不仅……而且……"),
            explanation = mt("Elevated stylistic equivalent of 〜のみならず or 〜ばかりか, frequently introducing an even stronger climax in the second clause.", "مقابل أدبي بليغ لـ〜のみならず يمهّد لتصعيد أقوى.", "Équivalent soutenu de 〜のみならず.", "Gehobenes Pendant zu 〜のみならず.", "Equivalente culto de 〜のみならず.", "比〜のみならず更简洁有力的书面表达。"),
            politeForm = "国内のみか海外からも絶賛されました", casualForm = "国内のみか海外も",
            positiveForm = "〜のみか", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "国内のみか海外からも絶賛されました", "国内のみか海外も")
            ),
            examples = listOf(
                ex("その研究は学会のみか、一般社会にも大きな波紋を広げた。", "その研究[けんきゅう]は学会[がっかい]のみか、一般社会[いっぱんしゃかい]にも大[おお]きな波紋[はもん]を広[ひろ]げた。",
                    mt("That study sent ripples not only through academia, but across society at large.", "لم تقتصر أصداء الدراسة على الأوساط العلمية بل امتدت للمجتمع بأسره.", "Cette étude a marqué non seulement la recherche, mais toute la société.", "Die Studie bewegte nicht nur die Forschung, sondern die Gesellschaft.", "El estudio sacudió no solo a la academia, sino a la sociedad.", "该研究不仅震动了学界，也在整个社会引起巨大反响。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Often pairs with も in the following clause.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "のみ (only) + か (really only?).",
            exercise = exercise("Complete: 理論（　）、実践面でも高く評価された。",
                listOf("のみか", "ばかりに", "だに", "とて"), 0,
                mt("〜のみか = not only ~.", "〜のみか = ليس فقط بل.", "〜のみか = non seulement.", "〜のみか = nicht nur.", "〜のみか = no solo.", "〜のみか表不仅……而且。")),
            prerequisites = listOf("g_n2_032"),
            relatedIds = listOf("g_n2_032"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_026", orderIndex = 26, level = JlptLevel.BEYOND_N1,
            name = "〜にして然り (Even So For — Classical)", structure = "N + にして然[しか]り",
            formation = "にして + classical 然り (thus/so)", topic = "Classical",
            meaning = mt("even for ~ it is so (let alone others)", "حتى بالنسبة لـ فالأمر كذلك", "même pour ~ il en va ainsi", "selbst bei ~ gilt dies", "incluso en ~ ocurre así", "就连……尚且如此"),
            explanation = mt("Classic rhetorical flourish saying 'if even a supreme example behaves this way, ordinary cases certainly do.'", "عبارة بلاغية كلاسيكية تعني أن حتى النموذج الأعلى يخضع لذلك.", "Tournure classique a fortiori.", "Klassischer Erst-recht-Schluss.", "Giro clásico a fortiori.", "古典修辞，意指连顶级尚且如此，何况其他。"),
            politeForm = "達人にして然りでございます", casualForm = "達人にして然りだ",
            positiveForm = "〜にして然り", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "達人にして然りでございます", "達人にして然りだ")
            ),
            examples = listOf(
                ex("百戦錬磨の指揮官にして然り、初めての局面では迷いも生じる。", "百戦錬磨[ひゃくせんれんま]の指揮官[しきかん]にして然[しか]り、初[はじ]めての局面[きょくめん]では迷[まよ]いも生[しょう]じる。",
                    mt("Even a battle-hardened commander feels hesitation in an unprecedented situation.", "حتى القائد المخضرم في المعارك يعتريه التردد أمام موقف غير مسبوق.", "Même un commandant aguerri hésite devant l'inédit.", "Selbst ein erfahrener Feldherr zögert im Unbekannten.", "Hasta un comandante experto duda ante lo inédito.", "就连身经百战的指挥官尚且如此，面对新局面也会犹豫。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Formal essays and speeches only.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "然り = 'thus it is!' in classical Japanese.",
            exercise = exercise("Complete: 熟練者（　）、油断すれば誤りを犯す。",
                listOf("にして然り", "を余儀なく", "の極み", "や否や"), 0,
                mt("〜にして然り = even for ~ it is true.", "〜にして然り = حتى لـ فهذا صحيح.", "〜にして然り.", "〜にして然り.", "〜にして然り.", "〜にして然り表尚且如此。")),
            prerequisites = listOf("g_n1_055"),
            relatedIds = listOf("g_n1p_008"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_027", orderIndex = 27, level = JlptLevel.BEYOND_N1,
            name = "〜おそるべし (How Formidable / Fearsome!)", structure = "N / V(dict.) + 恐[おそ]るべし",
            formation = "Classical auxiliary べし attached to 恐れる", topic = "Classical",
            meaning = mt("truly formidable; frighteningly impressive!", "مهولٌ يبعث على الرهبة!", "redoutable !", "wahrhaft beeindruckend!", "¡formidable!", "令人敬畏；可怕之极！"),
            explanation = mt("Exclamatory classical verdict praising terrifyingly sharp power, skill, or unexpected consequence.", "صيغة تعجب كلاسيكية للإشادة بقدرة أو أثر مذهل ومهيب.", "Exclamation classique admirative.", "Klassischer Ausruf der Ehrfurcht.", "Exclamación clásica de asombro.", "古语感叹，惊叹力量、智慧或后果之惊人。"),
            politeForm = "若手の成長力は恐るべしです", casualForm = "執念おそるべし",
            positiveForm = "〜おそるべし", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "若手の成長力は恐るべしです", "執念おそるべし")
            ),
            examples = listOf(
                ex("地道な反復が生み出す記憶力、実に恐るべし。", "地道[じみち]な反復[はんぷく]が生[う]み出[だ]す記憶力[きおくりょく]、実[じつ]に恐[おそ]るべし。",
                    mt("The power of memory forged by steady repetition is truly formidable.", "إن قوة الذاكرة التي يصنعها التكرار الدؤوب لأمرٌ مهول حقًا.", "La mémoire forgée par la répétition est redoutable.", "Die Macht beharrlicher Wiederholung ist gewaltig.", "El poder de la repetición constante es formidable.", "踏实重复所造就的记忆力，实在令人敬畏。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Keep べし uninflected at the end of a clause.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "Note 恐る (archaic) not modern 恐れる.",
            exercise = exercise("Choose the classical exclamation: 時代の変化の速さ、（　）。",
                listOf("おそるべし", "まじき", "とて", "にしかず"), 0,
                mt("恐るべし = formidable indeed.", "恐るべし للتعجب المهيب.", "恐るべし.", "恐るべし.", "恐るべし.", "恐るべし表令人惊叹。")),
            prerequisites = listOf("g_n1p_003"),
            relatedIds = listOf("g_n1p_003"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_028", orderIndex = 28, level = JlptLevel.BEYOND_N1,
            name = "〜たりし (Who/Which Once Was (Classical Past))", structure = "N / Na-stem + たりし + N",
            formation = "Classical copula たり + past adnominal し", topic = "Classical",
            meaning = mt("who/which once was ~ (nostalgic past)", "الذي كان فيما مضى", "qui fut jadis", "der einst war", "que una vez fue", "曾经是……的"),
            explanation = mt("Poetic classical modifier invoking a grand or bygone era, person, or identity.", "نعت كلاسيكي شاعري يستحضر زمنًا أو مجدًا غابرًا.", "Modificateur poétique du passé.", "Poetischer Rückblick.", "Modificador poético clásico.", "古典雅言，用于追忆昔日辉煌或旧貌。"),
            politeForm = "若かりし日の記憶です", casualForm = "全盛たりし頃",
            positiveForm = "〜たりし", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "若かりし日の記憶です", "全盛たりし頃")
            ),
            examples = listOf(
                ex("かつて都たりしこの街には、今も古い石畳が残っている。", "かつて都[みやこ]たりしこの街[まち]には、今[いま]も古[ふる]い石畳[いしだたみ]が残[のこ]っている。",
                    mt("In this town that was once the capital, old cobblestones still remain.", "في هذه المدينة التي كانت يومًا عاصمةً، لا تزال أرصفتها الحجرية باقية.", "Dans cette cité jadis capitale subsistent de vieux pavés.", "In dieser einstigen Hauptstadt liegen noch alte Pflastersteine.", "En esta ciudad otrora capital perduran adoquines.", "在这座昔日曾为都城的城市里，古旧石板路犹存。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Rare in speech; beloved in literature and inscriptions.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "たり (was/being) + し (past modifier).",
            exercise = exercise("Pick the nostalgic classical modifier: かつて帝都（　）場所。",
                listOf("たりし", "べからず", "んばかり", "ごとき"), 0,
                mt("たりし = once was.", "たりし = كان فيما مضى.", "たりし.", "たりし.", "たりし.", "たりし表曾经是。")),
            prerequisites = listOf("g_n1_046"),
            relatedIds = listOf("g_n1p_002"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_029", orderIndex = 29, level = JlptLevel.BEYOND_N1,
            name = "〜べし (Ought To / Shall (Classical Norm))", structure = "V(dict.) + べし (する → すべし)",
            formation = "Classical auxiliary べし (conclusive form)", topic = "Classical",
            meaning = mt("ought to; must; shall (maxim/edict)", "ينبغي؛ يجب (قاعدة أو وصية)", "doit; convient de (classique)", "soll; muss (klassisch)", "debe (clásico)", "应当；必须（文言）"),
            explanation = mt("The affirmative counterpart to 〜べからず; expresses moral precepts, maxims, or firm scholarly principles.", "المقابل الإثباتي لـ〜べからず في الحكم والوصايا واللوائح.", "Forme affirmative de 〜べからず.", "Bejahte Form von 〜べからず.", "Forma afirmativa de 〜べからず.", "〜べからず的肯定形，多见于格言与规则。"),
            politeForm = "期日を厳守すべし", casualForm = "まず基礎を固むべし",
            positiveForm = "〜べし", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "期日を厳守すべし", "まず基礎を固むべし")
            ),
            examples = listOf(
                ex("いかなる難局にあっても、冷静なる判断を失うべし…否、保つべし。", "いかなる難局[なんきょく]にあっても、冷静[れいせい]なる判断[はんだん]を保[たも]つべし。",
                    mt("In any crisis, one must preserve calm judgment.", "في كل أزمة عصيبة، يجب الحفاظ على هدوء البصيرة والحكم.", "En toute crise, il faut garder un jugement calme.", "In jeder Krise soll man besonnen bleiben.", "En toda crisis se debe mantener juicio sereno.", "无论身处何种危局，都应保持冷静判断。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "する often shifts to すべし.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "べし = positive, べからず = negative.",
            exercise = exercise("Complete the maxim: 学ぶ者はまず基本を尊（　）。",
                listOf("ぶべし", "びべからず", "ぶや否や", "ぶとて"), 0,
                mt("V(dict.) + べし expresses an imperative maxim.", "べし للحكم والأوامر الكلاسيكية.", "べし = doit.", "べし = soll.", "べし = debe.", "べし表示应当。")),
            prerequisites = listOf("g_n1p_003"),
            relatedIds = listOf("g_n1p_003"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_030", orderIndex = 30, level = JlptLevel.BEYOND_N1,
            name = "〜まいぞ (Will Surely Not! (Emphatic))", structure = "V(dict.) + まいぞ",
            formation = "Negative volitional/conjecture まい + emphatic ぞ", topic = "Literary",
            meaning = mt("do not dare / will certainly not!", "إياك أن؛ لن يحدث أبدًا!", "surtout ne ~ pas !", "ja nicht / sicher nicht!", "¡ni se te ocurra!", "切莫……！／绝不会……！"),
            explanation = mt("Dramatic, archaic warning or resolute pledge found in historical fiction, theater, and heightened rhetoric.", "تحذير أو عهد مسرحي وأدبي شديد الحزم.", "Avertissement solennel ou serment.", "Dramatische Warnung.", "Advertencia dramática.", "戏剧或小说中强烈的警告或决心。"),
            politeForm = "決して忘れるまいぞ", casualForm = "油断するまいぞ",
            positiveForm = "〜まいぞ", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "決して忘れるまいぞ", "油断するまいぞ")
            ),
            examples = listOf(
                ex("いかに風雨が激しくとも、この灯を消すまいぞ。", "いかに風雨[ふうう]が激[はげ]しくとも、この灯[ひ]を消[け]すまいぞ。",
                    mt("No matter how fierce the storm, I shall never let this flame go out!", "مهما اشتدت العاصفة والمطر، لن أدع هذا السراج ينطفئ أبدًا!", "Qu'importe la tempête, jamais cette flamme ne s'éteindra !", "Wie wild der Sturm auch sei, dieses Licht verlöscht nicht!", "Por fuerte que sea la tormenta, esta llama no se apagará.", "无论风雨如何猛烈，也绝不让这盏灯熄灭！"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Keep out of polite business emails.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "まい (won't) + ぞ (resolute emphasis).",
            exercise = exercise("Complete the vow: 二度と同じ過ちを繰り返す（　）。",
                listOf("まいぞ", "ごとき", "にしかず", "なきにしもあらず"), 0,
                mt("〜まいぞ seals a firm negative vow.", "〜まいぞ لتأكيد العهد بالنفي.", "〜まいぞ.", "〜まいぞ.", "〜まいぞ.", "〜まいぞ表坚决不会。")),
            prerequisites = listOf("g_n2_030"),
            relatedIds = listOf("g_n1p_003"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_031", orderIndex = 31, level = JlptLevel.BEYOND_N1,
            name = "〜せざるべからず (Cannot Fail To / Must)", structure = "V(ない-stem) + ざるべからず",
            formation = "Double classical negation: ざる (not) + べからず (must not)", topic = "Classical",
            meaning = mt("cannot help but; must strictly", "لا بد حتمًا أن؛ يتعين قطعًا", "il est impératif de", "man muss unbedingt", "es imperativo que", "不可不……；必须……"),
            explanation = mt("Ultra-formal double-negative edict found in historical proclamations, treaties, and classical jurisprudence.", "نفي مزدوج كلاسيكي شديد الرسمية في المواثيق والقوانين.", "Double négation juridique classique.", "Klassische doppelte Verneinung.", "Doble negación formal.", "极其庄重的文言双重否定，表示必须如此。"),
            politeForm = "慎重に審議せざるべからず", casualForm = "銘記せざるべからず",
            positiveForm = "〜せざるべからず", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "慎重に審議せざるべからず", "銘記せざるべからず")
            ),
            examples = listOf(
                ex("法を扱う者は、常に公平無私を期せざるべからず。", "法[ほう]を扱[あつか]う者[もの]は、常[つね]に公平無私[こうへいむし]を期[き]せざるべからず。",
                    mt("Those who administer the law must ever uphold impartiality.", "على من يتولى القانون أن يلتزم دومًا بالنزاهة والحياد التام.", "Quiconque exerce la loi doit être impartial.", "Wer Recht spricht, muss unparteiisch sein.", "Quien imparte la ley debe ser imparcial.", "执法者必须始终坚守公正无私。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Modern equivalent is 〜ざるを得ない / 〜ねばならない.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "Not (ざる) + must-not (べからず) = MUST.",
            exercise = exercise("What does 〜せざるべからず express?",
                listOf("Obligation / must", "Unlikely wish", "Mild invitation", "Completed past"), 0,
                mt("Double negative yields strict obligation.", "النفي المزدوج يُنتج الإلزام القاطع.", "Double négation = obligation.", "Doppelte Verneinung = Pflicht.", "Doble negación = obligación.", "双重否定表示必须。")),
            prerequisites = listOf("g_n1p_010"),
            relatedIds = listOf("g_n1p_003"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_032", orderIndex = 32, level = JlptLevel.BEYOND_N1,
            name = "〜にあらず (Is Not (Classical Copula Neg.))", structure = "N + にあらず",
            formation = "Classical に + あり negative あらず", topic = "Classical",
            meaning = mt("is not ~ (solemn negation)", "ليس هو؛ ليس بـ (نفي رصين)", "n'est point ~", "ist nicht ~ (klassisch)", "no es ~ (clásico)", "非……；并非……"),
            explanation = mt("Stately negation of identity used in epigrams, editorials, and classical essays (instead of 〜ではない).", "نفي جليل للهوية أو الوصف في المقالات والحكم.", "Négation solennelle d'identité.", "Feierliche Verneinung.", "Negación solemne.", "文言庄重否定，相当于〜ではない。"),
            politeForm = "偶然にあらず", casualForm = "単なる偶然にあらず",
            positiveForm = "〜にあらず", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "偶然にあらず", "単なる偶然にあらず")
            ),
            examples = listOf(
                ex("偉業とは天恵にあらず、日々の研鑽の結実なり。", "偉業[いぎょう]とは天恵[てんけい]にあらず、日々[ひび]の研鑽[けんさん]の結実[けつじつ]なり。",
                    mt("A great feat is no mere gift of heaven, but the fruit of daily discipline.", "ليس الإنجاز العظيم هبة قدرية، بل ثمرة المثابرة اليومية.", "Un exploit n'est pas un don du ciel, mais le fruit de l'effort.", "Große Taten sind kein Zufall, sondern Frucht täglicher Mühe.", "Una hazaña no es azar, sino fruto del esfuerzo.", "伟业并非天赐，而是日积月累的结晶。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Often contrasts with なり or である.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "にあらず = classical ではない.",
            exercise = exercise("Complete: この勝利は幸運（　）、戦略の賜物である。",
                listOf("にあらず", "をもって", "や否や", "にしかず"), 0,
                mt("〜にあらず negates a noun solemnly.", "〜にあらず لنفي الاسم بوقار.", "〜にあらず.", "〜にあらず.", "〜にあらず.", "〜にあらず表并非……。")),
            prerequisites = listOf("g_n1p_005"),
            relatedIds = listOf("g_n1p_008"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_033", orderIndex = 33, level = JlptLevel.BEYOND_N1,
            name = "〜をもってしても (Even Using / Despite)", structure = "N + をもってしても",
            formation = "をもって (by means of) + しても (even doing)", topic = "Academic",
            meaning = mt("even with / even by means of", "حتى باستخدام؛ رغم الاستعانة بـ", "même au moyen de", "selbst mithilfe von", "incluso valiéndose de", "即便凭借……也……"),
            explanation = mt("Emphasizes that a problem is so formidable that even the finest tool, expert, or power cannot overcome it.", "يؤكد جسامة التحدي بحيث لا يكفي أقوى وسيلة أو خبير لحله.", "Souligne l'ampleur insurmontable.", "Betont Unüberwindbarkeit.", "Subraya la dificultad extrema.", "强调即便动用最强手段或权威仍难以达成。"),
            politeForm = "最新の技術をもってしても解明できません", casualForm = "最新機器をもってしても困難だ",
            positiveForm = "〜をもってしても", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "最新の技術をもってしても解明できません", "最新機器をもってしても困難だ")
            ),
            examples = listOf(
                ex("現代最高の計算機をもってしても、その予測は容易ではない。", "現代最高[げんだいさいこう]の計算機[けいさんき]をもってしても、その予測[よそく]は容易[ようい]ではない。",
                    mt("Even with the finest modern computers, forecasting that is no easy task.", "حتى بأحدث الحواسيب المعاصرة، ليس التنبؤ بذلك أمرًا يسيرًا.", "Même avec les meilleurs ordinateurs, prévoir cela reste ardu.", "Selbst mit besten Rechnern ist die Prognose schwer.", "Incluso con los mejores equipos no es fácil predecirlo.", "即便借助当代最顶尖的计算机，也难以预测。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Always followed by a negative or difficult outcome.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "をもって (with) + しても (even).",
            exercise = exercise("Complete: 彼の語学力（　）、この古文書は難解だ。",
                listOf("をもってしても", "なきにしもあらず", "の極み", "まじき"), 0,
                mt("〜をもってしても = even with ~.", "〜をもってしても = حتى باستخدام.", "〜をもってしても.", "〜をもってしても.", "〜をもってしても.", "〜をもってしても表即便凭借。")),
            prerequisites = listOf("g_n1p_005"),
            relatedIds = listOf("g_n1p_005"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_034", orderIndex = 34, level = JlptLevel.BEYOND_N1,
            name = "〜の至り (The Height Of (Emotion/Honor))", structure = "N (emotion/virtue) + の至[いた]り",
            formation = "Noun + の + 至り (extreme limit)", topic = "Formal",
            meaning = mt("utmost; height of (honor, shame, folly)", "منتهى / غاية (الشرف أو الأسف)", "le comble de; le summum de", "der Gipfel von", "el colmo de", "……之至；无比……"),
            explanation = mt("Elevated expression common in ceremonial speeches and formal letters (光栄の至り, 赤面の至り, 痛恨の至り).", "صيغة رفيعة في الخطابات الرسمية (غاية الشرف، منتهى الخجل).", "Formule cérémonielle très élevée.", "Feierlicher Ausdruck des Höchstmaßes.", "Fórmula ceremonial elevada.", "庄重礼仪或书面表达，表示某种情绪达到极致。"),
            politeForm = "光栄の至りに存じます", casualForm = "恐縮の至りだ",
            positiveForm = "〜の至り", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "光栄の至りに存じます", "恐縮の至りだ")
            ),
            examples = listOf(
                ex("このような栄誉ある賞を賜り、光栄の至りに存じます。", "このような栄誉[えいよ]ある賞[しょう]を賜[たまわ]り、光栄[こうえい]の至[いた]りに存[ぞん]じます。",
                    mt("Receiving so prestigious an award is the utmost honor.", "إن نيل هذه الجائزة المرموقة لهو غاية الشرف والاعتزاز.", "Recevoir ce prix prestigieux est un suprême honneur.", "Diese Auszeichnung ist eine höchste Ehre.", "Recibir este premio es el mayor honor.", "蒙赐如此殊荣，深感荣幸之至。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Pair with formal nouns like 光栄, 恐縮, 痛恨, 若気.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "至る (reach the extreme point).",
            exercise = exercise("Natural ceremonial phrase for deep honor: 光栄（　）に存じます。",
                listOf("の至り", "べからず", "ごとき", "や否や"), 0,
                mt("光栄の至り = utmost honor.", "光栄の至り = غاية الشرف.", "光栄の至り.", "光栄の至り.", "光栄の至り.", "光栄の至り表示荣幸之至。")),
            prerequisites = listOf("g_n1p_014"),
            relatedIds = listOf("g_n1p_014"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_035", orderIndex = 35, level = JlptLevel.BEYOND_N1,
            name = "〜んとする (About To / Seeking To)", structure = "V(ない-stem) + んとする",
            formation = "Classical volitional ん + とする (する → せんとする)", topic = "Literary",
            meaning = mt("striving to; on the verge of", "يسعى حثيثًا إلى؛ يوشك أن", "cherchant à; sur le point de", "im Begriff zu", "tratando de; a punto de", "试图……；正要……"),
            explanation = mt("High-register journalistic and literary pattern depicting determined effort or imminent change.", "تركيب أدبي وصحفي يبرز العزم على الفعل أو وشوك التحوّل.", "Tournure littéraire d'intention imminente.", "Gehobenes Vorhaben / Bevorstehen.", "Giro literario de intención.", "书面高阶表达，表示正试图或正要发生。"),
            politeForm = "新たな時代を開かんとする試みです", casualForm = "改革を成し遂げんとする",
            positiveForm = "〜んとする", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "新たな時代を開かんとする試みです", "改革を成し遂げんとする")
            ),
            examples = listOf(
                ex("長年の対立を乗り越え、和解を築かんとする動きが広がる。", "長年[ながねん]の対立[たいりつ]を乗[の]り越[こ]え、和解[わか]いを築[きず]かんとする動[うご]きが広[ひろ]がる。",
                    mt("Movements seeking to overcome long strife and build reconciliation are spreading.", "تتسع المبادرات الساعية لتجاوز الخلافات المزمنة وبناء المصالحة.", "Des initiatives visant la réconciliation se répandent.", "Bestrebungen nach Versöhnung wachsen.", "Crece el impulso para forjar la reconciliación.", "跨越多年对立、寻求建立和解的动向正在扩大。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "する becomes せんとする (not *しんとする).",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "ん = classical 'will/intend'.",
            exercise = exercise("Complete: 困難を突破（　）する熱意が伝わる。",
                listOf("せんとする", "すまいぞ", "べからず", "の至り"), 0,
                mt("する → せんとする.", "تحوّل する إلى せんとする.", "する → せんとする.", "する → せんとする.", "する → せんとする.", "する变为せんとする。")),
            prerequisites = listOf("g_n1_021"),
            relatedIds = listOf("g_n1p_001"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_036", orderIndex = 36, level = JlptLevel.BEYOND_N1,
            name = "〜ざるべし (Should Not / Must Not (Rare))", structure = "V(ない-stem) + ざるべし",
            formation = "Classical neg. ざる + べし", topic = "Classical",
            meaning = mt("ought not to; should avoid", "لا ينبغي؛ يجدر تجنب", "ne doit pas (littéraire)", "soll nicht (klassisch)", "no debe (clásico)", "不应……；切忌……"),
            explanation = mt("Measured scholarly prohibition softer than 〜べからず yet distinctly classical in tone.", "نهي كلاسيكي متزن في الكتب والحكم.", "Interdiction classique mesurée.", "Maßvolles klassisches Verbot.", "Prohibición clásica medida.", "文言劝诫否定，语气比〜べからず略缓。"),
            politeForm = "軽率に判断せざるべし", casualForm = "忘却せざるべし",
            positiveForm = "〜ざるべし", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "軽率に判断せざるべし", "忘却せざるべし")
            ),
            examples = listOf(
                ex("過去の教訓を決して軽視せざるべし。", "過去[かこ]の教訓[きょうくん]を決[けっ]して軽視[けいし]せざるべし。",
                    mt("One ought never to make light of the lessons of history.", "لا ينبغي الاستخفاف أبدًا بدروس التاريخ وعبره.", "Il ne faut jamais négliger les leçons du passé.", "Lehren der Geschichte soll man nicht geringschätzen.", "No hay que subestimar las lecciones del pasado.", "绝不应轻视历史的教训。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Appears in mottoes and formal essays.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "ざる (not) + べし (ought).",
            exercise = exercise("Choose the classical 'ought not forget': 恩義を忘（　）。",
                listOf("れざるべし", "れるべし", "れや否や", "れとて"), 0,
                mt("〜ざるべし = ought not.", "〜ざるべし للنفي الوصائي.", "〜ざるべし.", "〜ざるべし.", "〜ざるべし.", "〜ざるべし表不应。")),
            prerequisites = listOf("g_n1p_010"),
            relatedIds = listOf("g_n1p_003"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_037", orderIndex = 37, level = JlptLevel.BEYOND_N1,
            name = "〜とや (It Is Rumored / So They Say)", structure = "Plain clause + とや",
            formation = "Quotation と + classical doubt/rumor や", topic = "Literary",
            meaning = mt("it is said that; people whisper that", "يُقال إن؛ تتردد همسات بأن", "on dit que (littéraire)", "man sagt, dass", "se rumorea que", "据说……；听闻……"),
            explanation = mt("Delicate journalistic or historical hearsay marker echoing classical chronicle style.", "صيغة نقل أدبية راقية تشبه أسلوب الحوليات التاريخية.", "Formule de ouï-dire littéraire.", "Literarisches Hörensagen.", "Estilo literario de rumor.", "雅言传闻表达，常见于纪实与评论。"),
            politeForm = "近く辞任されるとのこととや", casualForm = "新説が発表されたとや",
            positiveForm = "〜とや", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "近く辞任されるとのこととや", "新説が発表されたとや")
            ),
            examples = listOf(
                ex("古書を紐解けば、その城には隠し通路があったとや記されている。", "古書[こしょ]を紐解[ひもと]けば、その城[しろ]には隠[かく]し通路[つうろ]があったとや記[しる]されている。",
                    mt("Opening old chronicles, it is whispered that the castle held a secret passage.", "حين تفتح الأسفار القديمة، تجد رواية همسًا عن ممر سري بالقلعة.", "Les vieilles chroniques racontent qu'un passage secret existait.", "Alte Chroniken deuten einen Geheimgang an.", "Las crónicas narran que había un pasadizo secreto.", "翻开古籍，传闻该城中曾有密道。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Avoid in straightforward technical specs.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "と (that) + や (open/whispering).",
            exercise = exercise("Identify the literary hearsay ending: 遠くへ旅立った（　）。",
                listOf("とや", "にしかず", "なればこそ", "の至り"), 0,
                mt("〜とや conveys soft hearsay.", "〜とや تنقل الخبر برقة أدبية.", "〜とや.", "〜とや.", "〜とや.", "〜とや表传闻。")),
            prerequisites = listOf("g_n1p_015"),
            relatedIds = listOf("g_n1p_015"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_038", orderIndex = 38, level = JlptLevel.BEYOND_N1,
            name = "〜なりとも (Even If Only / At Least)", structure = "N / V(dict.) + なりとも",
            formation = "Classical なり + とも (even if)", topic = "Literary",
            meaning = mt("even if merely; at the very least", "ولو حتى؛ على أقل تقدير", "ne serait-ce que", "und sei es auch nur", "aunque sea solo", "哪怕……也好；哪怕仅仅"),
            explanation = mt("Humble or earnest plea/concession asking for a small portion or minimal gesture.", "رجاء متواضع أو تنازل أدبي للاكتفاء بأقل القليل.", "Supplication modeste et soutenue.", "Bescheidene Bitte.", "Súplica modesta y culta.", "谦恭而诚恳的请求，表示哪怕一点点也好。"),
            politeForm = "一言なりともお聞かせください", casualForm = "ひと時なりとも",
            positiveForm = "〜なりとも", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "一言なりともお聞かせください", "ひと時なりとも")
            ),
            examples = listOf(
                ex("ひと目なりともお会いできれば本望でございます。", "ひと目[め]なりともお会[あ]いできれば本望[ほんもう]でございます。",
                    mt("If I could meet you even for a single glance, I would be deeply content.", "لو أمكنني رؤيتكم ولو لوهلة واحدة لكان ذلك منتهى مرادي.", "Vous voir ne serait-ce qu'un instant me comblerait.", "Ein einziger Blick genügte mir vollends.", "Verle siquiera un instante me colmaría.", "哪怕能见上一面，也于愿足矣。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Pairs nicely with 一言, 一度, ひと目.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "なり + とも = even if just this.",
            exercise = exercise("Complete: 短い手紙（　）いただければ幸いです。",
                listOf("なりとも", "べからず", "と相容れない", "や否や"), 0,
                mt("〜なりとも = even if only.", "〜なりとも = ولو حتى.", "〜なりとも.", "〜なりとも.", "〜なりとも.", "〜なりとも表哪怕……也好。")),
            prerequisites = listOf("g_n1_057"),
            relatedIds = listOf("g_n1_057"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_039", orderIndex = 39, level = JlptLevel.BEYOND_N1,
            name = "〜かぎりにおいて (Insofar As / To The Extent That)", structure = "Plain / N(の) + 限[かぎ]りにおいて",
            formation = "限り (limit) + において (within the domain of)", topic = "Academic",
            meaning = mt("insofar as; within the scope that", "بقدر ما؛ في حدود ما", "dans la mesure où", "insofern als", "en la medida en que", "在……范围内；只要"),
            explanation = mt("Precise legal and academic qualifier restricting a claim strictly to verified evidence or scope.", "قيد قانوني وأكاديمي دقيق يحصر الحكم ضمن نطاق معين.", "Restriction juridique et scientifique.", "Juristische und wissenschaftliche Einschränkung.", "Restricción jurídica y académica.", "法律及学术论文中精确限定适用范围的表达。"),
            politeForm = "確認できる限りにおいては問題ありません", casualForm = "現行法の限りにおいて",
            positiveForm = "〜かぎりにおいて", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "確認できる限りにおいては問題ありません", "現行法の限りにおいて")
            ),
            examples = listOf(
                ex("入手できた史料の限りにおいて、その説は妥当と言える。", "入手[にゅうしゅ]できた史料[しりょう]の限[かぎ]りにおいて、その説[せつ]は妥当[だとう]と言[い]える。",
                    mt("Insofar as available historical sources show, that theory holds sound.", "في حدود المصادر التاريخية المتاحة، تبدو تلك النظرية وجيهة.", "D'après les sources disponibles, cette thèse est solide.", "Soweit die Quellen reichen, ist die These tragfähig.", "Según las fuentes disponibles, la tesis es válida.", "在现有史料范围内，该学说可谓妥当。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Common in court verdicts and research papers.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "限り (boundary) + において (in).",
            exercise = exercise("Complete: 調査した範囲（　）、異常は見られない。",
                listOf("の限りにおいて", "の極み", "とて", "べからず"), 0,
                mt("〜の限りにおいて delimits scope.", "〜の限りにおいて تحصر النطاق.", "〜の限りにおいて.", "〜の限りにおいて.", "〜の限りにおいて.", "限定范围用〜の限りにおいて。")),
            prerequisites = listOf("g_n2_046"),
            relatedIds = listOf("g_n2_046"),
            classification = GrammarClassification.PEDAGOGICAL
        )
    )

    private fun part2(): List<GrammarLesson> = listOf(
        lesson(
            id = "g_n1p_040", orderIndex = 40, level = JlptLevel.BEYOND_N1,
            name = "〜と相容れない (Be Incompatible With)", structure = "N + と相容[あいい]れない",
            formation = "Mutual prefix 相 + 入れる (accept/tolerate) neg.", topic = "Academic",
            meaning = mt("be irreconcilable / incompatible with", "يتنافى كليًا مع؛ لا يتفق مع", "être incompatible avec", "unvereinbar sein mit", "ser incompatible con", "与……水火不容／格格不入"),
            explanation = mt("Crisp intellectual expression stating two principles, ethics, or facts cannot coexist.", "تعبير فكري رفيع يقرر استحالة التعايش بين مبدأين أو حقيقتين.", "Incompatibilité fondamentale d'idées.", "Grundsätzliche Unvereinbarkeit.", "Incompatibilidad esencial.", "书面高频表达，指两种理念或原则根本无法并存。"),
            politeForm = "基本理念と相容れません", casualForm = "事実と相容れない",
            positiveForm = "〜と相容れない", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "基本理念と相容れません", "事実と相容れない")
            ),
            examples = listOf(
                ex("その措置は民主主義の原則と到底相容れない。", "その措置[そち]は民主主義[みんしゅしゅぎ]の原則[げんそく]と到底[とうてい]相容[あいい]れない。",
                    mt("That measure is utterly incompatible with democratic principles.", "يتنافى ذلك الإجراء تمامًا مع مبادئ الديمقراطية.", "Cette mesure est incompatible avec la démocratie.", "Die Maßnahme ist mit Demokratie unvereinbar.", "La medida es incompatible con la democracia.", "该举措与民主原则格格不入。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Always preceded by と.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "相 (mutually) + 容れない (cannot hold together).",
            exercise = exercise("Complete: 暴力は平和の理念（　）。",
                listOf("と相容れない", "をもって", "にしかず", "なりとも"), 0,
                mt("と相容れない = irreconcilable with.", "と相容れない = يتنافى مع.", "と相容れない.", "と相容れない.", "と相容れない.", "と相容れない表互不相容。")),
            prerequisites = listOf("g_n1_016"),
            relatedIds = listOf("g_n1_016"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_041", orderIndex = 41, level = JlptLevel.BEYOND_N1,
            name = "〜に勝る (Surpass / Be Superior To)", structure = "N + に勝[まさ]る",
            formation = "Verb 勝る (excel/surpass) with target particle に", topic = "Literary",
            meaning = mt("outshine; surpass; excel beyond", "يفوق؛ يتفوق على", "surpasser; l'emporter sur", "übertreffen", "superar a", "胜过；优于"),
            explanation = mt("Refined literary comparison declaring one quality outweighs another (e.g., 健康に勝る宝はない).", "مقارنة أدبية راقية تبرز تفوق قيمة على أخرى.", "Comparaison noble de supériorité.", "Gehobener Vergleich.", "Comparación literaria.", "雅致比较表达，说明某事物胜过另一事物。"),
            politeForm = "健康に勝る財産はありません", casualForm = "経験に勝る師なし",
            positiveForm = "〜に勝る", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "健康に勝る財産はありません", "経験に勝る師なし")
            ),
            examples = listOf(
                ex("いかなる富も、心の平穏に勝るものではない。", "いかなる富[とみ]も、心[こころ]の平穏[へいおん]に勝[まさ]るものではない。",
                    mt("No wealth whatsoever surpasses peace of mind.", "لا توجد ثروة مهما عظمت تفوق طمأنينة القلب.", "Nulle richesse ne surpasse la paix intérieure.", "Kein Reichtum übertrifft inneren Frieden.", "Ninguna riqueza supera la paz mental.", "任何财富都胜不过内心的安宁。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Opposite idiom: 〜に劣る (be inferior to).",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "勝る (excel) takes に.",
            exercise = exercise("Complete the proverb: 健康（　）宝はない。",
                listOf("に勝る", "とて", "や否や", "べからず"), 0,
                mt("〜に勝る = superior to.", "〜に勝る = يفوق على.", "〜に勝る.", "〜に勝る.", "〜に勝る.", "〜に勝る表胜过。")),
            prerequisites = listOf("g_n1p_016"),
            relatedIds = listOf("g_n1p_016"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_042", orderIndex = 42, level = JlptLevel.BEYOND_N1,
            name = "〜を旨とする (Take As One's Guiding Principle)", structure = "N + を旨[むね]とする",
            formation = "旨 (core intent/maxim) + とする", topic = "Formal",
            meaning = mt("make ~ one's guiding principle", "يتخذ ~ مبدأً ومنهجًا أساسيًا", "avoir pour principe", "sich ~ zum Leitprinzip machen", "tener como principio", "以……为宗旨"),
            explanation = mt("Formal institutional or ethical phrasing defining a mission, creed, or artistic ethic.", "صياغة مؤسسية وأخلاقية تحدد العقيدة أو المنهج المعتمد.", "Devise institutionnelle soutenue.", "Gehobenes Leitmotiv.", "Lema institucional elevado.", "庄重表达，指以某种原则作为行事宗旨。"),
            politeForm = "誠実を旨としております", casualForm = "簡潔を旨とする",
            positiveForm = "〜を旨とする", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "誠実を旨としております", "簡潔を旨とする")
            ),
            examples = listOf(
                ex("当研究所は、実証的な検証を旨として研究を進めている。", "当研究所[とうけんきゅうじょ]は、実証的[じっしょうてき]な検証[けんしょう]を旨[むね]として研究[けんきゅう]を進[すす]めている。",
                    mt("Our institute conducts research with empirical verification as its core tenet.", "يواصل معهدنا أبحاثه متخذًا التحقق التجريبي مبدأً أساسيًا.", "Notre institut a pour principe la vérification empirique.", "Unser Institut folgt dem Prinzip empirischer Prüfung.", "El instituto se guía por la verificación empírica.", "本研究所坚持以实证检验为宗旨开展研究。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Used for philosophies, charters, and editorial policy.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "旨 = essential gist / core maxim.",
            exercise = exercise("Complete: 本紙は公正な報道（　）。",
                listOf("を旨とする", "にしかず", "なきにしもあらず", "の至り"), 0,
                mt("〜を旨とする = adopt as core principle.", "〜を旨とする لتبني مبدأ أساسي.", "〜を旨とする.", "〜を旨とする.", "〜を旨とする.", "〜を旨とする表以……为宗旨。")),
            prerequisites = listOf("g_n1p_005"),
            relatedIds = listOf("g_n1p_005"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_043", orderIndex = 43, level = JlptLevel.BEYOND_N1,
            name = "〜に拠る (Be Based On / Rest Upon (Scholarly))", structure = "N + に拠[よ]る",
            formation = "拠る (rely on / derive authority from)", topic = "Academic",
            meaning = mt("derive from; rest squarely upon", "يستند مرجعيًا إلى", "reposer sur (académique)", "fußen auf (wissenschaftlich)", "basarse en (erudito)", "依据；立基于"),
            explanation = mt("Scholarly variant of 〜による signaling reliance on a specific doctrine, primary manuscript, or authority.", "صيغة علمية متخصصة تشير للاستناد إلى مصدر أو مذهب أصلي.", "Variante savante de 〜による.", "Wissenschaftliches Pendant zu 〜による.", "Variante erudita de 〜による.", "学术书面语，强调依据特定文献或权威学说。"),
            politeForm = "一次史料に拠る論考です", casualForm = "通説に拠る",
            positiveForm = "〜に拠る", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "一次史料に拠る論考です", "通説に拠る")
            ),
            examples = listOf(
                ex("この訳注は、江戸期の写本に拠って校訂されている。", "この訳注[やくちゅう]は、江戸期[えどき]の写本[しゃほん]に拠[よ]って校訂[こうてい]されている。",
                    mt("This annotated translation is critically edited on the basis of an Edo-era manuscript.", "حُققت هذه الترجمة المشروحة استنادًا إلى مخطوطة من عصر إيدو.", "Cette édition repose sur un manuscrit d'Edo.", "Diese Ausgabe stützt sich auf eine Edo-Handschrift.", "Esta edición se basa en un manuscrito de Edo.", "此译注依据江户时期抄本校订而成。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Distinct from generic causal による.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "Kanji 拠 carries 'grounded authority'.",
            exercise = exercise("Complete: 確かな典拠（　）解釈が求められる。",
                listOf("に拠る", "とて", "や否や", "べからず"), 0,
                mt("〜に拠る cites authoritative basis.", "〜に拠る للاستناد إلى مرجع موثق.", "〜に拠る.", "〜に拠る.", "〜に拠る.", "〜に拠る表依据。")),
            prerequisites = listOf("g_n1_042"),
            relatedIds = listOf("g_n1_042"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_044", orderIndex = 44, level = JlptLevel.BEYOND_N1,
            name = "〜に鑑みて (In Light Of (Grave Circumstances))", structure = "N + に鑑[かんが]みて",
            formation = "鑑みる (reflect on a mirror/precedent)", topic = "Formal",
            meaning = mt("in light of; reflecting upon", "في ضوء؛ اعتبارًا لـ", "à la lumière de", "angesichts; im Lichte von", "a la luz de", "鉴于；对照"),
            explanation = mt("Formal legal, policy, and editorial phrase weighing past lessons or grave conditions before making a decision.", "تعبير قانوني وإداري رصين لاستلهام العبر قبل اتخاذ قرار.", "Tournure juridique et officielle.", "Amtlicher Ausdruck für Rückschau.", "Fórmula oficial de consideración.", "法律、政策与社论高频词，意为鉴于前事或严峻形势。"),
            politeForm = "過去の事例に鑑みて見直します", casualForm = "現状に鑑みて",
            positiveForm = "〜に鑑みて", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "過去の事例に鑑みて見直します", "現状に鑑みて")
            ),
            examples = listOf(
                ex("近年の異常気象に鑑みて、防災計画を全面改訂した。", "近年[きんねん]の異常気象[いじょうきしょう]に鑑[かんが]みて、防災計画[ぼうさいけいかく]を全面改訂[ぜんめんかいてい]した。",
                    mt("In light of recent extreme weather, the disaster plan was fully revised.", "في ضوء الطقس المتطرف مؤخرًا، أُعيدت مراجعة خطة الطوارئ بالكامل.", "Face au climat extrême, le plan a été révisé.", "Angesichts extremer Wetterlagen wurde der Plan erneuert.", "Ante el clima extremo se revisó el plan.", "鉴于近年来的异常天气，已全面修订防灾计划。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Much weightier than 〜を見て.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "鑑 = mirror (reflect deeply on precedent).",
            exercise = exercise("Complete: 過去の教訓（　）、制度を改善すべきだ。",
                listOf("に鑑みて", "の至り", "や否や", "にしかず"), 0,
                mt("〜に鑑みて = in light of.", "〜に鑑みて = في ضوء.", "〜に鑑みて.", "〜に鑑みて.", "〜に鑑みて.", "〜に鑑みて表鉴于。")),
            prerequisites = listOf("g_n1_051"),
            relatedIds = listOf("g_n1_051"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_045", orderIndex = 45, level = JlptLevel.BEYOND_N1,
            name = "〜に先駆け (Ahead Of / Pioneering Before)", structure = "N + に先駆[さきが]け(て)",
            formation = "先駆け (vanguard/forerunner) + て", topic = "Formal",
            meaning = mt("in advance of; pioneering ahead of", "سبّاقًا إلى؛ قبل غيره", "en pionnier avant", "als Vorreiter vor", "como pionero antes de", "率先于；在……之前"),
            explanation = mt("Elevated journalistic phrasing highlighting vanguard leadership ahead of competitors or eras.", "أسلوب صحفي راقٍ يبرز الريادة والمبادرة المبكرة.", "Journalisme soutenu pour les pionniers.", "Gehobener Journalismus für Vorreiter.", "Periodismo culto para pioneros.", "新闻与正式文章表达，强调率先行动。"),
            politeForm = "世界に先駆けて実用化しました", casualForm = "他社に先駆け",
            positiveForm = "〜に先駆け", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "世界に先駆けて実用化しました", "他社に先駆け")
            ),
            examples = listOf(
                ex("同校は全国に先駆け、新しい探究学習を導入した。", "同校[どうこう]は全国[ぜんこく]に先駆[さきが]け、新[あたら]しい探究学習[たんきゅうがくしゅう]を導入[どうにゅう]した。",
                    mt("The school pioneered a new inquiry-based curriculum ahead of the nation.", "بادرت المدرسة قبل غيرها على مستوى البلاد بإدخال التعلم الاستقصائي.", "L'école a lancé ce programme avant tout le pays.", "Die Schule führte das Lernen landesweit zuerst ein.", "El colegio fue pionero en todo el país.", "该校率先于全国引入了新的探究式学习。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Slightly loftier than 〜に先立って.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "先 (ahead) + 駆け (gallop).",
            exercise = exercise("Complete: 世界（　）新技術を開発した。",
                listOf("に先駆け", "と相容れない", "べからず", "ごとき"), 0,
                mt("〜に先駆け = ahead of everyone.", "〜に先駆け = سبّاقًا قبل غيره.", "〜に先駆け.", "〜に先駆け.", "〜に先駆け.", "〜に先駆け表率先于。")),
            prerequisites = listOf("g_n2_030"),
            relatedIds = listOf("g_n2_030"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_046", orderIndex = 46, level = JlptLevel.BEYOND_N1,
            name = "〜の由 (It Is Reported / I Have Heard (Formal))", structure = "Clause + の由[よし]",
            formation = "Formal nominalizer の + 由 (reason/content heard)", topic = "Formal",
            meaning = mt("it is said/reported that (epistolary)", "ورد إلينا؛ بلغنا رسميًا أن", "selon les informations reçues", "wie verlautet", "según se informa", "据悉；听闻（书信）"),
            explanation = mt("Ultra-formal business and diplomatic letter phrase attributing news delicately to indirect report.", "صيغة مراسلات رسمية رفيعة لنقل خبر بلباقة وتحفظ.", "Formule épistolaire très formelle.", "Höflicher Briefausdruck.", "Fórmula epistolar formal.", "极正式的书信及外交用语，意为“据悉”。"),
            politeForm = "ご盛会の由、心よりお祝い申し上げます", casualForm = "ご栄転の由",
            positiveForm = "〜の由", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "ご盛会の由、心よりお祝い申し上げます", "ご栄転の由")
            ),
            examples = listOf(
                ex("このたび新拠点をご開設の由、謹んでお慶び申し上げます。", "このたび新拠点[しんきょてん]をご開設[かいせつ]の由[よし]、謹[つつし]んでお慶[よろこ]び申[もう]し上[あ]げます。",
                    mt("Having heard of the opening of your new branch, I offer my sincere congratulations.", "بلغنا افتتاح مقركم الجديد، فنتقدم لكم بأصدق التهاني.", "Apprenant l'ouverture de votre bureau, je vous félicite.", "Wie ich hörte, eröffnen Sie eine Filiale — herzlichen Glückwunsch.", "Al saber de su nueva sede, le felicito sinceramente.", "获悉贵司新设据点，谨致诚挚祝贺。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Often followed by 承りました or お慶び申し上げます.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "由 = classical hearsay 'purport/gist'.",
            exercise = exercise("Choose the formal epistolary hearsay marker: ご昇進（　）、誠におめでとうございます。",
                listOf("の由", "とて", "にしかず", "や否や"), 0,
                mt("〜の由 politely cites news heard.", "〜の由 لنقل خبر رسمي بلباقة.", "〜の由.", "〜の由.", "〜の由.", "〜の由表据悉。")),
            prerequisites = listOf("g_n1_046"),
            relatedIds = listOf("g_n1_046"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_047", orderIndex = 47, level = JlptLevel.BEYOND_N1,
            name = "〜たるところ (What Constitutes / The Very Essence)", structure = "N + たるところ",
            formation = "Classical copula たる + 所 (place/essence)", topic = "Academic",
            meaning = mt("that which defines; the hallmark of", "ما يشكّل جوهر؛ السمة الفارقة لـ", "ce qui constitue l'essence de", "was das Wesen ausmacht", "lo que define a", "作为……的真谛所在"),
            explanation = mt("Analytical prose expression spotlighting the defining virtue or flaw inherent in a role or concept.", "تعبير تحليلي يسلط الضوء على الجوهر المميّز لدور أو مفهوم.", "Analyse de l'essence propre.", "Bezeichnung des Wesenskerns.", "Definición de la esencia.", "分析性书面表达，点出某身份或概念的本质特征。"),
            politeForm = "名作の名作たるところです", casualForm = "匠の匠たるところ",
            positiveForm = "〜たるところ", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "名作の名作たるところです", "匠の匠たるところ")
            ),
            examples = listOf(
                ex("細部にこそ神が宿るというのが、職人の職人たるところだ。", "細部[さいぶ]にこそ神[かみ]が宿[やど]るというのが、職人[しょくにん]の職人[しょくにん]たるところだ。",
                    mt("Knowing excellence dwells in the details is what makes an artisan truly an artisan.", "إدراك أن الإتقان يسكن التفاصيل هو جوهر كون الحرفي حرفيًا حقيقيًا.", "Le souci du détail fait l'essence même de l'artisan.", "Die Liebe zum Detail macht den wahren Meister aus.", "El detalle define la esencia del artesano.", "细节见真章，这正是匠人之所以为匠人之处。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Formal essays and criticism.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "X の X たるところ = what truly makes X be X.",
            exercise = exercise("Complete: 冷静さこそ指導者の指導者（　）である。",
                listOf("たるところ", "べからず", "ごとき", "なりとも"), 0,
                mt("〜たるところ captures true essence.", "〜たるところ تبرز الجوهر الفارق.", "〜たるところ.", "〜たるところ.", "〜たるところ.", "〜たるところ表真谛所在。")),
            prerequisites = listOf("g_n1_037"),
            relatedIds = listOf("g_n1p_014"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_048", orderIndex = 48, level = JlptLevel.BEYOND_N1,
            name = "〜ゆえ (By Reason Of / Hence (Literary))", structure = "N(の) / Plain + ゆえ(に)",
            formation = "Literary noun 故 (cause/reason) + optional に", topic = "Literary",
            meaning = mt("therefore; because of; on account of", "بسبب؛ من أجل ذلك؛ ومن ثم", "c'est pourquoi; en raison de", "daher; wegen", "por ende; debido a", "因此；由于（书面）"),
            explanation = mt("Succinct poetic and philosophical causal marker carrying greater gravitas than から or ので.", "أداة سببية موجزة ووقورة في الفلسفة والشعر والمقال.", "Connecteur causal poétique.", "Poetischer Kausalausdruck.", "Conector causal literario.", "凝练雅致的书面因果连接词。"),
            politeForm = "多忙ゆえ失礼いたします", casualForm = "未熟ゆえの過ち",
            positiveForm = "〜ゆえ", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "多忙ゆえ失礼いたします", "未熟ゆえの過ち")
            ),
            examples = listOf(
                ex("若さゆえの無鉄砲さも、今となっては懐かしい思い出だ。", "若[わか]さゆえの無鉄砲[むてっぽう]さも、今[いま]となっては懐[なつ]かしい思[おも]い出[で]だ。",
                    mt("Even the recklessness born of youth is now a fond memory.", "حتى الطيش الذي أمله الشباب غدا اليوم ذكرى دافئة.", "Même l'audace de la jeunesse est un doux souvenir.", "Selbst jugendlicher Leichtsinn ist heute eine liebe Erinnerung.", "Incluso la osadía juvenil es hoy un grato recuerdo.", "因年轻而鲁莽的往事，如今也成了怀念的记忆。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Used as 〜ゆえの + N or 〜ゆえに clause.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "ゆえ = 故 ('reason/cause').",
            exercise = exercise("Complete: 経験不足（　）判断ミスであった。",
                listOf("ゆえの", "ばかりに", "の至り", "や否や"), 0,
                mt("N + ゆえの modifies the resulting noun.", "ゆえの تربط السبب بالنتيجة.", "ゆえの.", "ゆえの.", "ゆえの.", "ゆえの表由于……的。")),
            prerequisites = listOf("g_n1_061"),
            relatedIds = listOf("g_n1_061"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_049", orderIndex = 49, level = JlptLevel.BEYOND_N1,
            name = "〜たり得る (Be Capable Of Being)", structure = "N / V(stem) + たり得[う]る",
            formation = "Classical たり (being) + 得る (be able)", topic = "Academic",
            meaning = mt("can genuinely serve as; capable of being", "جدير وقادر على أن يكون", "être capable d'être", "fähig sein zu sein", "poder ser digno de", "足以成为；能够担任"),
            explanation = mt("Refined scholarly phrase assessing whether an idea, method, or artifact merits a demanding status.", "تعبير علمي يقيّم جدارة فكرة أو نموذج لبلوغ منزلة معينة.", "Évaluation académique exigeante.", "Akademisches Eignungsurteil.", "Juicio académico riguroso.", "学术语，评估某事物是否足以担当某种地位。"),
            politeForm = "指針たり得る報告書です", casualForm = "範たり得る人物",
            positiveForm = "〜たり得る", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "指針たり得る報告書です", "範たり得る人物")
            ),
            examples = listOf(
                ex("この実験結果は、今後の理論構築の土台たり得る。", "この実験結果[じっけんけっか]は、今後[こんご]の理論構築[りろんこうちく]の土台[どだい]たり得[う]る。",
                    mt("These experimental results can serve as the foundation for future theory building.", "تصلح نتائج هذه التجربة لتكون أساسًا لبناء النظريات القادمة.", "Ces résultats peuvent fonder les théories futures.", "Diese Ergebnisse können künftige Theorien tragen.", "Estos resultados pueden sustentar teorías futuras.", "这一实验结果足以成为今后理论构建的基石。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Do not insert だ before たり得る.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "Negative form: 〜たり得ない (cannot possibly be).",
            exercise = exercise("Complete: 新しい発想の源泉（　）良書である。",
                listOf("たり得る", "べからず", "ごとき", "とや"), 0,
                mt("〜たり得る = capable of serving as.", "〜たり得る = صالح لأن يكون.", "〜たり得る.", "〜たり得る.", "〜たり得る.", "〜たり得る表足以成为。")),
            prerequisites = listOf("g_n2_021"),
            relatedIds = listOf("g_n1_037"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_050", orderIndex = 50, level = JlptLevel.BEYOND_N1,
            name = "〜を禁じず (Does Not Forbid / Even Allows)", structure = "N + を禁[きん]じず",
            formation = "を + 禁じる + classical neg. ず", topic = "Formal",
            meaning = mt("does not prohibit; even permits", "لا يحظر؛ بل يسمح حتى بـ", "n'interdit pas", "verbietet nicht", "no prohíbe", "并不禁止；甚至允许"),
            explanation = mt("Legalistic and editorial register indicating a rule or critic leaves open room for exception or emotion.", "صياغة قانونية وصحفية راقية تنفي المنع وتتيح مجالًا للاستثناء.", "Formule juridique négative.", "Juristische Nicht-Untersagung.", "Fórmula legal de permisividad.", "法律与评论书面语，表示并不禁止。"),
            politeForm = "質問を禁じず受け付けます", casualForm = "感嘆を禁じず",
            positiveForm = "〜を禁じず", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "質問を禁じず受け付けます", "感嘆を禁じず")
            ),
            examples = listOf(
                ex("この規約は、学術目的の引用を禁じず、出典明記を求める。", "この規約[きやく]は、学術目的[がくじゅつもくてき]の引用[いんよう]を禁[きん]じず、出典明記[しゅってんめいき]を求[もと]める。",
                    mt("These terms do not forbid academic citation, requesting only proper attribution.", "لا تحظر هذه اللائحة الاقتباس الأكاديمي بل تشترط ذكر المصدر.", "Ce règlement n'interdit pas la citation académique.", "Die Regel verbietet Zitate nicht, verlangt aber Quellenangabe.", "Las normas no prohíben citar con atribución.", "本条款不禁止学术引用，仅要求注明出处。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Contrast with 〜を禁じ得ない (cannot suppress feeling).",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "ず replaces ない in formal statutes.",
            exercise = exercise("Complete: 本規定は例外的な利用（　）。",
                listOf("を禁じず", "の至り", "や否や", "なればこそ"), 0,
                mt("〜を禁じず = does not forbid.", "〜を禁じず تنفي التحريم أو المنع.", "〜を禁じず.", "〜を禁じず.", "〜を禁じず.", "〜を禁じず表并不禁止。")),
            prerequisites = listOf("g_n1_015"),
            relatedIds = listOf("g_n1_015"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_051", orderIndex = 51, level = JlptLevel.BEYOND_N1,
            name = "〜を余すところなく (Exhaustively / Leaving Nothing Out)", structure = "N + を余[あま]すところなく",
            formation = "余す (leave over) + 所なく (without remnant)", topic = "Literary",
            meaning = mt("fully; completely; without leaving a trace out", "بالكامل دون إغفال أي تفصيل", "intégralement, sans rien omettre", "restlos; ohne Lücke", "por completo, sin omitir nada", "毫无保留地；淋漓尽致地"),
            explanation = mt("Vivid praise for thoroughness in writing, art, performance, or investigation.", "ثناء بليغ على الشمول والإتقان التام في عمل أو عرض.", "Éloge de l'exhaustivité.", "Lob für vollständige Darstellung.", "Elogio a la plenitud.", "赞叹表达、展示或调查详尽周密、无一遗漏。"),
            politeForm = "魅力を余すところなく伝えています", casualForm = "全貌を余すところなく",
            positiveForm = "〜を余すところなく", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "魅力を余すところなく伝えています", "全貌を余すところなく")
            ),
            examples = listOf(
                ex("この伝記は、画家の苦悩と栄光を余すところなく描いている。", "この伝記[でんき]は、画家[がか]の苦悩[くのう]と栄光[えいこう]を余[あま]すところなく描[えが]いている。",
                    mt("This biography portrays the painter's anguish and glory with nothing left out.", "تصوّر هذه السيرة معاناة الرسام ومجده دون إغفال أدق التفاصيل.", "Cette biographie dépeint toute la vie du peintre sans rien omettre.", "Die Biografie zeigt Leid und Ruhm lückenlos.", "La biografía retrata su vida sin omitir nada.", "这部传记将画家的苦恼与荣光描绘得淋漓尽致。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Pairs with 描く, 伝える, 発揮する.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "余す (leave over) + なく (none left).",
            exercise = exercise("Complete: 才能（　）発揮した名演だった。",
                listOf("を余すところなく", "と相容れない", "べからず", "ごとき"), 0,
                mt("〜を余すところなく = thoroughly.", "〜を余すところなく = دون نقص.", "〜を余すところなく.", "〜を余すところなく.", "〜を余すところなく.", "〜を余すところなく表淋漓尽致。")),
            prerequisites = listOf("g_n1_012"),
            relatedIds = listOf("g_n1_012"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_052", orderIndex = 52, level = JlptLevel.BEYOND_N1,
            name = "〜に堪え得る (Capable Of Withstanding)", structure = "N + に堪[た]え得[う]る",
            formation = "堪える (withstand) + 得る (be able)", topic = "Academic",
            meaning = mt("robust enough to withstand / stand up to", "متين يصمد أمام؛ يثبت جدارته أمام", "capable de résister à", "widerstandsfähig gegen", "capaz de resistir", "经受得住……；禁得起……"),
            explanation = mt("Evaluates whether research, materials, or architecture can endure rigorous scrutiny or long time.", "يقيّم قدرة بحث أو بناء أو دليل على الصمود أمام النقد أو الزمن.", "Évalue la solidité face à l'épreuve.", "Prüft Belastbarkeit.", "Evalúa solidez ante la prueba.", "评估研究、观点或建筑能否经受住考验。"),
            politeForm = "批判に堪え得る論証です", casualForm = "歳月に堪え得る設計",
            positiveForm = "〜に堪え得る", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "批判に堪え得る論証です", "歳月に堪え得る設計")
            ),
            examples = listOf(
                ex("学術的批判に堪え得るデータのみを論文に採用した。", "学術的批判[がくじゅつてきひはん]に堪[た]え得[う]るデータのみを論文[ろんぶん]に採用[さいよう]した。",
                    mt("Only data capable of withstanding scholarly scrutiny were included in the paper.", "لم تُعتمد في البحث إلا البيانات التي تصمد أمام النقد العلمي.", "Seules les données résistant à la critique furent retenues.", "Nur kritikfeste Daten kamen in die Studie.", "Solo se usaron datos que resisten crítica.", "论文仅采用了经得起学术批评的数据。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Read たえうる (or たええうる).",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "Positive complement to 〜に堪えない.",
            exercise = exercise("Complete: 長年の風雨（　）構造が求められる。",
                listOf("に堪え得る", "なきにしもあらず", "の至り", "や否や"), 0,
                mt("〜に堪え得る = able to endure.", "〜に堪え得る للصمود أمام الاختبار.", "〜に堪え得る.", "〜に堪え得る.", "〜に堪え得る.", "〜に堪え得る表经得起。")),
            prerequisites = listOf("g_n1_029"),
            relatedIds = listOf("g_n1_029"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_053", orderIndex = 53, level = JlptLevel.BEYOND_N1,
            name = "〜の誹りを免れない (Cannot Escape The Reproach Of)", structure = "N / Plain + の誹[そし]りを免[まぬが]れない",
            formation = "誹り (censure/blame) + を免れない (cannot escape)", topic = "Formal",
            meaning = mt("cannot avoid being accused/criticized for", "لا مفر له من تهمة أو نقد", "ne peut échapper au reproche de", "dem Vorwurf ~ nicht entgehen", "no puede evitar el reproche de", "难免遭受……的指责"),
            explanation = mt("Scathing yet dignified editorial phrasing delivering sharp accountability without crude wording.", "عبارة نقد صحفي وقور توجّه اللوم الحاد دون إسفاف.", "Critique éditoriale acerbe mais digne.", "Scharfe, aber sachliche Kritik.", "Crítica editorial rigurosa.", "社论中犀利而克制的批评用语。"),
            politeForm = "独善的との誹りを免れません", casualForm = "怠慢の誹りを免れない",
            positiveForm = "〜の誹りを免れない", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "独善的との誹りを免れません", "怠慢の誹りを免れない")
            ),
            examples = listOf(
                ex("十分な説明なく強行すれば、性急だとの誹りを免れない。", "十分[じゅうぶん]な説明[せつめい]なく強行[きょうこう]すれば、性急[せいきゅう]だとの誹[そし]りを免[まぬが]れない。",
                    mt("Pushing through without adequate explanation cannot escape accusations of haste.", "إن تمرير القرار دون توضيح كافٍ لن يفلت من تهمة التسرّع.", "Forcer sans explication expose au reproche de hâte.", "Ohne Erklärung entgeht man dem Vorwurf der Eile nicht.", "Imponer sin explicar no evita críticas de prisa.", "若不作充分说明便强行推进，难免遭人诟病仓促。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Very common in Japanese newspaper editorials.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "誹る = slander/censure; 免れる = escape.",
            exercise = exercise("Complete: 検証不足は怠慢（　）。",
                listOf("の誹りを免れない", "をもって", "にしかず", "なりとも"), 0,
                mt("〜の誹りを免れない = cannot escape blame.", "〜の誹りを免れない = لن يفلت من اللوم.", "〜の誹りを免れない.", "〜の誹りを免れない.", "〜の誹りを免れない.", "〜の誹りを免れない表难免受责备。")),
            prerequisites = listOf("g_n1_001"),
            relatedIds = listOf("g_n1p_013"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_054", orderIndex = 54, level = JlptLevel.BEYOND_N1,
            name = "〜に他ならない (Is Nothing Other Than)", structure = "N / の + に他[ほか]ならない",
            formation = "に + 他 (other) + ならない (does not become)", topic = "Academic",
            meaning = mt("is nothing less than; is precisely", "ليس سوى؛ هو بعينه لا غير", "n'est autre que", "ist nichts anderes als", "no es otra cosa que", "无非是……；正是……"),
            explanation = mt("Confident logical conclusion asserting that X can only be defined or explained as Y.", "استنتاج منطقي حاسم يقرر أن الأمر ليس إلا كذا بالضبط.", "Conclusion logique catégorique.", "Bestimmte Schlussfolgerung.", "Conclusión enfática.", "严密论证中的断言，意为“正是／无非是”。"),
            politeForm = "長年の努力の結晶に他なりません", casualForm = "信頼の裏付けに他ならない",
            positiveForm = "〜に他ならない", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "長年の努力の結晶に他なりません", "信頼の裏付けに他ならない")
            ),
            examples = listOf(
                ex("この成果は、全員の地道な協働の賜物に他ならない。", "この成果[せいか]は、全員[ぜんいん]の地道[じみち]な協働[きょうどう]の賜物[たまもの]に他[ほか]ならない。",
                    mt("This achievement is nothing other than the fruit of everyone's steady cooperation.", "ليس هذا الإنجاز إلا ثمرة التعاون الدؤوب من الجميع.", "Ce succès n'est autre que le fruit d'un effort commun.", "Dieser Erfolg ist nichts anderes als Teamarbeit.", "Este logro no es más que fruto de la cooperación.", "这一成果正是众人踏实协作的结晶。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Requires noun or 〜こと/〜の before に.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "No other (他) exists except this!",
            exercise = exercise("Complete: 成功の秘訣は継続（　）。",
                listOf("に他ならない", "べからず", "ごとき", "や否や"), 0,
                mt("〜に他ならない = precisely is.", "〜に他ならない للحصر المنطقي.", "〜に他ならない.", "〜に他ならない.", "〜に他ならない.", "〜に他ならない表无非正是。")),
            prerequisites = listOf("g_n1_002"),
            relatedIds = listOf("g_n1_002"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_055", orderIndex = 55, level = JlptLevel.BEYOND_N1,
            name = "〜を措いて他にない (None Other Than)", structure = "N + を措[お]いて他[ほか]にない",
            formation = "措く (set aside/except) + 他にない", topic = "Literary",
            meaning = mt("there is no one/nothing else besides", "لا يوجد بديل سوى؛ هو الأوحد بلا منازع", "il n'y a personne d'autre que", "es gibt niemanden außer", "no hay otro aparte de", "除了……别无他人／他物"),
            explanation = mt("High praise declaring one person, method, or place uniquely indispensable.", "إشادة بليغة بتفرد شخص أو خيار لا بديل عنه.", "Éloge d'un choix irremplaçable.", "Lob der Einzigartigkeit.", "Elogio a lo irreemplazable.", "高度赞扬唯独某人或某物不可替代。"),
            politeForm = "この役は彼女を措いて他にありません", casualForm = "今を措いて他にない",
            positiveForm = "〜を措いて他にない", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "この役は彼女を措いて他にありません", "今を措いて他にない")
            ),
            examples = listOf(
                ex("この難題を託せるのは、君を措いて他にない。", "この難題[なんだい]を託[たく]せるのは、君[きみ]を措[お]いて他[ほか]にない。",
                    mt("There is no one other than you to whom we can entrust this challenge.", "ليس هناك من نأتمنه على هذه المهمة الصعبة سواك.", "Nul autre que toi ne peut relever ce défi.", "Außer dir kann niemand diese Aufgabe übernehmen.", "No hay nadie más que tú para este reto.", "能托付这一难题的，除你之外别无他人。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Elevated relative of 〜しかない.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "措く = set aside; nothing remains besides X.",
            exercise = exercise("Complete: 適任者はあの先生（　）。",
                listOf("を措いて他にない", "の至り", "や否や", "なきにしもあらず"), 0,
                mt("〜を措いて他にない = none other than.", "〜を措いて他にない للتفرد التام.", "〜を措いて他にない.", "〜を措いて他にない.", "〜を措いて他にない.", "〜を措いて他にない表舍……其谁。")),
            prerequisites = listOf("g_n1_024"),
            relatedIds = listOf("g_n1_024"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_056", orderIndex = 56, level = JlptLevel.BEYOND_N1,
            name = "〜に及んでは (When Matters Reach As Far As)", structure = "N / Clause + に及[およ]んでは",
            formation = "及ぶ (reach/extend to) + ては", topic = "Literary",
            meaning = mt("once things go as far as; when it comes to", "حين يبلغ الأمر حدّ", "quand on en arrive à", "wenn es erst so weit kommt", "cuando llega al punto de", "到了……的地步时"),
            explanation = mt("Solemn marker flagging a grave escalation where hesitation or compromise is no longer possible.", "أداة جليلة تشير لبلوغ الموقف ذروة حرجة لا تقبل التردد.", "Marqueur d'escalade grave.", "Dringender Wendepunkt.", "Punto crítico grave.", "书面语，标示事态升级到严峻地步。"),
            politeForm = "ここに及んでは猶予できません", casualForm = "この期に及んでは",
            positiveForm = "〜に及んでは", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "ここに及んでは猶予できません", "この期に及んでは")
            ),
            examples = listOf(
                ex("この期に及んでは、抜本的な改革を避けることはできない。", "この期[き]に及[およ]んでは、抜本的[ばっぽんてき]な改革[かいかく]を避[さ]けることはできない。",
                    mt("Now that matters have come this far, sweeping reform can no longer be avoided.", "وقد بلغ الأمر هذا الحد، لم يعد ممكنًا تجنب الإصلاح الجذري.", "À ce stade, une réforme radicale est inévitable.", "Jetzt ist eine Grundreform unausweichlich.", "Llegados a este punto, la reforma es inevitable.", "事已至此，已无法回避根本性改革。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Stronger and graver than 〜になると.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "Fixed classic: この期に及んでは.",
            exercise = exercise("Complete: 事態がここ（　）、決断の時だ。",
                listOf("に及んでは", "とて", "にしかず", "なりとも"), 0,
                mt("〜に及んでは signals a grave point.", "〜に及んでは لبلوغ مرحلة حاسمة.", "〜に及んでは.", "〜に及んでは.", "〜に及んでは.", "〜に及んでは表到了……地步。")),
            prerequisites = listOf("g_n1_019"),
            relatedIds = listOf("g_n1_019"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_057", orderIndex = 57, level = JlptLevel.BEYOND_N1,
            name = "〜ずにはおれない (Simply Cannot Help But)", structure = "V(ない-stem) + ずにはおれない",
            formation = "ず (not) + には + おれない (cannot stay put)", topic = "Literary",
            meaning = mt("cannot help doing; irresistibly moved to", "لا يملك إلا أن؛ تغلبه رغبة جامحة في", "ne peut s'empêcher de", "kann nicht anders als", "no puede evitar", "禁不住要……；不由得"),
            explanation = mt("Personal-impulse variant of 〜ずにはおかない emphasizing the speaker's unstoppable emotional reaction.", "صيغة أدبية تبرز اندفاع المتكلم العاطفي الذي لا يُقاوم.", "Élan irrésistible du locuteur.", "Unwiderstehlicher Impuls.", "Impulso irrefrenable.", "强调内心实在忍不住要做出某反应。"),
            politeForm = "声を上げずにはおれませんでした", casualForm = "思わず笑わずにはおれない",
            positiveForm = "〜ずにはおれない", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "声を上げずにはおれませんでした", "思わず笑わずにはおれない")
            ),
            examples = listOf(
                ex("その誠実な訴えを聞き、胸が熱くならずにはおれなかった。", "その誠実[せいじつ]な訴[うった]えを聞[き]き、胸[むね]が熱[あつ]くならずにはおれなかった。",
                    mt("Hearing that earnest plea, I could not help but feel deeply moved.", "عند سماع ذلك النداء الصادق، لم أملك نفسي من التأثر العميق.", "En entendant cet appel sincère, je fus ému aux larmes.", "Bei diesem ehrlichen Appell war ich tief bewegt.", "Al oír esa súplica sentí una honda emoción.", "听闻那番真诚的呼吁，不由得心潮澎湃。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Not used with する → せずにはおれない.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "おれない focuses on one's own feeling vs おかない (general effect).",
            exercise = exercise("Complete: 彼の奮闘を見れば応援（　）。",
                listOf("せずにはおれない", "べからず", "ごとき", "とや"), 0,
                mt("する → せずにはおれない.", "تحوّل する إلى せずにはおれない.", "する → せずにはおれない.", "する → せずにはおれない.", "する → せずにはおれない.", "する变为せずにはおれない。")),
            prerequisites = listOf("g_n1p_004"),
            relatedIds = listOf("g_n1p_004"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_058", orderIndex = 58, level = JlptLevel.BEYOND_N1,
            name = "〜をもって嚆矢とする (Mark The Very Beginning Of)", structure = "N + をもって嚆矢[こうし]とする",
            formation = "をもって + 嚆矢 (first whistling arrow)", topic = "Literary",
            meaning = mt("be hailed as the very forerunner of", "يُعدّ الباكورة والانطلاقة الأولى لـ", "constituer le tout premier précurseur", "den Auftakt bilden für", "ser el precursor de", "以此为开端／嚆矢"),
            explanation = mt("Distinguished historiographical phrase naming the inaugural event, work, or movement in a field.", "عبارة تاريخية رفيعة لتسمية العمل أو الحدث الرائد الأول.", "Formule historiographique distinguée.", "Historischer Pionierausdruck.", "Expresión historiográfica culta.", "史学与评论雅言，标明开创先河之作。"),
            politeForm = "本作をもって近代小説の嚆矢とします", casualForm = "この論考が嚆矢である",
            positiveForm = "〜をもって嚆矢とする", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "本作をもって近代小説の嚆矢とします", "この論考が嚆矢である")
            ),
            examples = listOf(
                ex("同書の発刊をもって、日本の近代辞書編纂の嚆矢とする。", "同書[どうしょ]の発刊[はっかん]をもって、日本[にほん]の近代辞書編纂[きんだいじしょへんさん]の嚆矢[こうし]とする。",
                    mt("The publication of this book marks the pioneer start of modern Japanese lexicography.", "يُعدّ صدور هذا الكتاب الباكورة الأولى لصناعة المعاجم اليابانية الحديثة.", "Ce livre marque le début de la lexicographie moderne.", "Dieses Buch bildet den Auftakt moderner Lexikografie.", "Esta obra inaugura la lexicografía moderna.", "该书的出版标志着日本近代词典编纂的开端。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Reserve for genuine historical firsts.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "嚆矢 = arrow shot to signal a battle's start.",
            exercise = exercise("Complete: この発見（　）新時代の嚆矢とする。",
                listOf("をもって", "にしかず", "や否や", "なきにしもあらず"), 0,
                mt("〜をもって嚆矢とする = mark the start.", "〜をもって嚆矢とする للبداية الرائدة.", "〜をもって嚆矢とする.", "〜をもって嚆矢とする.", "〜をもって嚆矢とする.", "〜をもって嚆矢とする表以此为开端。")),
            prerequisites = listOf("g_n1p_005"),
            relatedIds = listOf("g_n1p_005"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_059", orderIndex = 59, level = JlptLevel.BEYOND_N1,
            name = "〜に徹する (Commit Oneself Wholly To)", structure = "N + に徹[てっ]する",
            formation = "徹する (pierce through / devote utterly)", topic = "Formal",
            meaning = mt("devote oneself single-mindedly to", "يتفرغ كليًا وبإخلاص تام لـ", "se consacrer entièrement à", "sich ganz hingeben", "consagrarse por entero a", "彻底贯彻……；专心致志于"),
            explanation = mt("Noble expression describing unwavering adherence to a role, discipline, or ethical stance.", "تعبير رصين يصف التفاني التام في دور أو مبدأ دون تشتت.", "Dévouement total à un rôle.", "Völlige Hingabe an eine Rolle.", "Entrega absoluta a un papel.", "表示全身心贯彻某种角色或立场。"),
            politeForm = "聞き役に徹しております", casualForm = "黒子に徹する",
            positiveForm = "〜に徹する", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "聞き役に徹しております", "黒子に徹する")
            ),
            examples = listOf(
                ex("今日はあくまで裏方に徹し、主役を引き立てることに決めた。", "今日[きょう]はあくまで裏方[うらかた]に徹[てっ]し、主役[しゅやく]を引[ひ]き立[た]てることに決[き]めた。",
                    mt("Today I resolved to stay strictly behind the scenes so the leads can shine.", "قررت اليوم أن ألتزم بدور الجندي المجهول كي يسطع نجم البطل.", "Aujourd'hui je reste dans l'ombre pour valoriser le héros.", "Heute bleibe ich ganz im Hintergrund.", "Hoy me dedicaré por completo a apoyar desde atrás.", "今天决定彻底退居幕后，衬托主角光彩。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Contrast with 中途半端 (half-hearted).",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "徹 = go all the way through without wavering.",
            exercise = exercise("Complete: 観察者（　）冷静さを保つ。",
                listOf("に徹し", "べからず", "とて", "ごとき"), 0,
                mt("〜に徹する = commit wholly.", "〜に徹する للتفاني الكامل.", "〜に徹する.", "〜に徹する.", "〜に徹する.", "〜に徹する表彻底贯彻。")),
            prerequisites = listOf("g_n1_042"),
            relatedIds = listOf("g_n1_042"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_060", orderIndex = 60, level = JlptLevel.BEYOND_N1,
            name = "〜の域を出ない (Does Not Go Beyond The Realm Of)", structure = "N + の域[いき]を出[で]ない",
            formation = "域 (territory/realm) + を出ない (not exit)", topic = "Academic",
            meaning = mt("remains merely within the bounds of", "لا يتجاوز حدود؛ يبقى حبيس نطاق", "ne dépasse pas le stade de", "geht nicht über ~ hinaus", "no pasa del ámbito de", "仍未超出……的范畴"),
            explanation = mt("Measured scholarly critique judging an effort promising yet still confined to guesswork, theory, or mimicry.", "نقد أكاديمي متزن يصف فكرة بأنها لم تتجاوز إطار التكهن أو التقليد.", "Critique mesurée d'une portée limitée.", "Nüchterne Begrenzungskritik.", "Crítica serena y precisa.", "学术评论用语，指尚未突破某种局限层次。"),
            politeForm = "仮説の域を出ません", casualForm = "趣味の域を出ない",
            positiveForm = "〜の域を出ない", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "仮説の域を出ません", "趣味の域を出ない")
            ),
            examples = listOf(
                ex("興味深い提案だが、現段階ではまだ憶測の域を出ない。", "興味深[きょうみぶか]い提案[ていあん]だが、現段階[げんだんかい]ではまだ憶測[おくそく]の域[いき]を出[で]ない。",
                    mt("It is an intriguing proposal, yet at this stage it does not go beyond speculation.", "مقترح مشوّق لكنه في هذه المرحلة لا يتجاوز حدود التكهنات.", "Proposition intéressante, mais encore conjecturale.", "Spannender Vorschlag, doch noch reine Spekulation.", "Propuesta interesante, pero aún especulativa.", "虽是有趣的提议，但目前仍未超出猜测的范畴。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Pairs with 推測, 模倣, 議論, 趣味.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "域 = sphere/domain; opposite is 〜の域に達する.",
            exercise = exercise("Complete: 裏付けがなく噂（　）。",
                listOf("の域を出ない", "の至り", "をもって", "なりとも"), 0,
                mt("〜の域を出ない = stays within ~.", "〜の域を出ない = لا يتخطى حدود.", "〜の域を出ない.", "〜の域を出ない.", "〜の域を出ない.", "〜の域を出ない表未超出……范畴。")),
            prerequisites = listOf("g_n2_015"),
            relatedIds = listOf("g_n2_015"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_061", orderIndex = 61, level = JlptLevel.BEYOND_N1,
            name = "〜に値する (Be Worthy / Deserving Of)", structure = "N / V(dict.) + に値[あたい]する",
            formation = "値する (have value equal to)", topic = "Formal",
            meaning = mt("deserve; merit; be worthy of", "يستحق بجدارة؛ جدير بـ", "mériter; être digne de", "wert sein; verdienen", "merecer; ser digno de", "值得；无愧于"),
            explanation = mt("Formal endorsement affirming an idea, sacrifice, or book merits serious esteem or scrutiny.", "تقييم رسمي رفيع يثبت جدارة شيء بالتقدير أو الدراسة.", "Jugement de valeur élogieux.", "Anerkennung der Würdigkeit.", "Reconocimiento formal.", "书面正式肯定某事物值得尊敬、关注或探讨。"),
            politeForm = "一読に値する名著です", casualForm = "称賛に値する",
            positiveForm = "〜に値する", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "一読に値する名著です", "称賛に値する")
            ),
            examples = listOf(
                ex("その長年の研究姿勢は、深い敬意に値する。", "その長年[ながねん]の研究姿勢[けんきゅうしせい]は、深[ふか]い敬意[けいい]に値[あたい]する。",
                    mt("That decades-long dedication to research is worthy of deep respect.", "إن هذا الدأب البحثي الطويل لجدير بالاحترام العميق.", "Cette rigueur de recherche mérite le plus grand respect.", "Diese Hingabe verdient tiefen Respekt.", "Esa constancia investigadora merece hondo respeto.", "那种数十年如一日的治学态度值得深深敬重。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Negative: 〜に値しない (unworthy of).",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "Close sibling to 〜に足る.",
            exercise = exercise("Complete: 彼の誠実な挑戦は称賛（　）。",
                listOf("に値する", "とて", "べからず", "や否や"), 0,
                mt("〜に値する = worthy of.", "〜に値する = يستحق.", "〜に値する.", "〜に値する.", "〜に値する.", "〜に値する表值得。")),
            prerequisites = listOf("g_n1p_012"),
            relatedIds = listOf("g_n1p_012"),
            classification = GrammarClassification.PEDAGOGICAL
        )
    )

    private fun part3(): List<GrammarLesson> = listOf(
        lesson(
            id = "g_n1p_062", orderIndex = 62, level = JlptLevel.BEYOND_N1,
            name = "〜に他ならず (Being None Other Than (Conj.))", structure = "N + に他[ほか]ならず",
            formation = "Conjunctive form of に他ならない", topic = "Academic",
            meaning = mt("precisely because it is none other than", "وذلك لأنه بعينه؛ لكونه ليس سوى", "n'étant autre que", "weil es nichts anderes ist als", "no siendo otro que", "无非是因为……"),
            explanation = mt("Links a premise directly to its decisive consequence in formal paragraphs and legal opinions.", "صيغة ربط تحليلي تصل السبب الحاسم بنتيجته في الفقرات الأكاديمية.", "Forme conjonctive de 〜に他ならない.", "Konjunktive Form.", "Forma conjuntiva formal.", "学术论文中连接核心原因与后续结论的书面语。"),
            politeForm = "基本の徹底に他ならず、継続が肝要です", casualForm = "信頼の証に他ならず",
            positiveForm = "〜に他ならず", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "基本の徹底に他ならず、継続が肝要です", "信頼の証に他ならず")
            ),
            examples = listOf(
                ex("それは責任の重さの裏返しに他ならず、決して軽んじられない。", "それは責任[せきにん]の重[おも]さの裏返[うらがえ]しに他[ほか]ならず、決[けっ]して軽[かろ]んじられない。",
                    mt("That is none other than the flip side of heavy responsibility and cannot be dismissed.", "ليس ذلك إلا الوجه الآخر لثقل المسؤولية ولا يمكن التهاون فيه.", "C'est le revers d'une lourde responsabilité.", "Es ist die Kehrseite großer Verantwortung.", "Es el reverso de una gran responsabilidad.", "这无非是重大责任的另一面，绝不可轻视。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Keep sentences crisp and balanced.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "〜ず replaces 〜なくて for smooth formal flow.",
            exercise = exercise("Complete: それは期待の大きさ（　）、喜ばしいことだ。",
                listOf("に他ならず", "ごとき", "べからず", "なきにしもあらず"), 0,
                mt("〜に他ならず chains formal clauses.", "〜に他ならず لربط الجمل الأكاديمية.", "〜に他ならず.", "〜に他ならず.", "〜に他ならず.", "〜に他ならず衔接书面分句。")),
            prerequisites = listOf("g_n1p_044"),
            relatedIds = listOf("g_n1p_044"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_063", orderIndex = 63, level = JlptLevel.BEYOND_N1,
            name = "〜ともなく (Without Specifically Aiming / Vaguely)", structure = "Interrogative + ともなく",
            formation = "どこ/だれ/いつ + と + も + なく", topic = "Literary",
            meaning = mt("aimlessly; without really meaning to", "دون قصد محدد؛ على غير هدى", "sans but précis", "ohne bestimmtes Ziel", "sin rumbo fijo", "不知不觉；无意之中"),
            explanation = mt("Soft literary nuance evoking drifting thoughts, wandering footsteps, or faint distant sounds.", "ظل أدبي شاعري يصف خطى تائهة أو خاطرة شاردة بلا قصد محدد.", "Nuance littéraire floue et douce.", "Zarte literarische Unbestimmtheit.", "Matiz literario sutil.", "雅致文学表达，形容漫无目的或不知不觉的状态。"),
            politeForm = "誰ともなく拍手が起こりました", casualForm = "どこからともなく香る",
            positiveForm = "〜ともなく", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "誰ともなく拍手が起こりました", "どこからともなく香る")
            ),
            examples = listOf(
                ex("窓を開けると、どこからともなく金木犀の香りが漂ってきた。", "窓[まど]を開[あ]けると、どこからともなく金木犀[きんもくせい]の香[かお]りが漂[ただよ]ってきた。",
                    mt("When I opened the window, the scent of osmanthus drifted in from nowhere in particular.", "عند فتح النافذة، هبّ عطر الأوسمانثوس من حيث لا أدري.", "En ouvrant la fenêtre, un parfum d'osmanthe flotta.", "Beim Öffnen des Fensters wehte Osmanthusduft herein.", "Al abrir la ventana llegó aroma de osmanto.", "推开窗，不知从何处飘来阵阵桂花香。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Creates poetic atmosphere in essays.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "Pairs with どこから, 誰から, いつ, 何.",
            exercise = exercise("Complete: （　）歌声が響き渡った。",
                listOf("どこからともなく", "どこからべからず", "どこからごとき", "どこからとて"), 0,
                mt("どこからともなく = from somewhere unknown.", "どこからともなく = من مكان غير محدد.", "どこからともなく.", "どこからともなく.", "どこからともなく.", "表示不知从何处。")),
            prerequisites = listOf("g_n1_008"),
            relatedIds = listOf("g_n1_008"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_064", orderIndex = 64, level = JlptLevel.BEYOND_N1,
            name = "〜を以てすれば (Given The Power Of)", structure = "N + を以[もっ]てすれば",
            formation = "Formal kanji 以て + すれば", topic = "Formal",
            meaning = mt("if one brings ~ to bear", "لو استعان المرء بـ؛ بقدرة", "avec la puissance de", "mit der Kraft von", "contando con el poder de", "若凭借……的话"),
            explanation = mt("Elevated conditional expressing high confidence that a strong capability will swiftly accomplish a feat.", "شرط رفيع يعرب عن الثقة التامة بنجاح وسيلة أو كفاءة فائقة.", "Conditionnel de haute confiance.", "Gehobener Ausdruck für Zuversicht.", "Condicional de confianza.", "庄重表达，表示凭借某强大实力定能达成。"),
            politeForm = "御社の技術力を以てすれば容易です", casualForm = "氏の識見を以てすれば",
            positiveForm = "〜を以てすれば", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "御社の技術力を以てすれば容易です", "氏の識見を以てすれば")
            ),
            examples = listOf(
                ex("彼女の卓越した分析力を以てすれば、原因究明は時間の問題だ。", "彼女[かのじょ]の卓越[たくえつ]した分析力[ぶんせきりょく]を以[もっ]てすれば、原因究明[げんいんきゅうめい]は時間[じかん]の問題[もんだい]だ。",
                    mt("With her extraordinary analytical skill, uncovering the cause is only a matter of time.", "بقدرتها التحليلية الفذة، ليس كشف السبب سوى مسألة وقت.", "Avec sa grande rigueur analytique, la cause sera trouvée.", "Mit ihrer Analysefähigkeit ist die Klärung nur eine Frage der Zeit.", "Con su talento analítico, hallar la causa es cuestión de tiempo.", "以她卓越的分析能力而言，查明原因只是时间问题。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Positive outcome follows を以てすれば.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "Contrast with をもってしても (negative outcome).",
            exercise = exercise("Complete: 最新の設備（　）、迅速に復旧できよう。",
                listOf("を以てすれば", "の誹りを免れない", "べからず", "や否や"), 0,
                mt("を以てすれば predicts positive success.", "を以てすれば ترجح النجاح بفضل الوسيلة.", "を以てすれば.", "を以てすれば.", "を以てすれば.", "表示凭借……即可达成。")),
            prerequisites = listOf("g_n1p_005"),
            relatedIds = listOf("g_n1p_033"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_065", orderIndex = 65, level = JlptLevel.BEYOND_N1,
            name = "〜と軌を一にする (Run On The Same Track As)", structure = "N + と軌[き]を一[いつ]にする",
            formation = "軌 (wheel track) + 一にする (make one)", topic = "Academic",
            meaning = mt("be completely aligned with; run parallel to", "يسير في المسار ذاته مع؛ يتسق مع", "aller de pair avec", "auf einer Linie liegen mit", "ir en consonancia con", "与……如出一辙／步调一致"),
            explanation = mt("Distinguished idiom describing theories, policies, or historical trends converging in exact alignment.", "تعبير فكري رفيع يصف تلاقي نظريات أو سياسات في مسار واحد.", "Convergence d'analyses ou de courants.", "Übereinstimmung zweier Tendenzen.", "Convergencia de enfoques.", "高阶书面语，指观点、政策或趋势完全一致。"),
            politeForm = "本提言は国際基準と軌を一にします", casualForm = "従来の見解と軌を一にする",
            positiveForm = "〜と軌を一にする", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "本提言は国際基準と軌を一にします", "従来の見解と軌を一にする")
            ),
            examples = listOf(
                ex("同氏の結論は、先年の調査結果と軌を一にしている。", "同氏[どうし]の結論[けつろん]は、先年[せんねん]の調査結果[ちょうさけっか]と軌[き]を一[いつ]にしている。",
                    mt("His conclusion aligns squarely with the findings of the earlier survey.", "يتطابق استنتاجه تمامًا مع نتائج الدراسة التي أُجريت قبل أعوام.", "Sa conclusion rejoint exactement l'étude antérieure.", "Sein Fazit deckt sich völlig mit der früheren Studie.", "Su conclusión coincide con la encuesta previa.", "他的结论与先前的调查结果如出一辙。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Great for comparative essays.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "軌 = chariot wheel track (identical path).",
            exercise = exercise("Complete: この動きは世界的な潮流（　）。",
                listOf("と軌を一にする", "と相容れない", "べからず", "とて"), 0,
                mt("と軌を一にする = share the same track.", "と軌を一にする = يتسق في المسار.", "と軌を一にする.", "と軌を一にする.", "と軌を一にする.", "表示与……步调一致。")),
            prerequisites = listOf("g_n1_016"),
            relatedIds = listOf("g_n1p_039"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_066", orderIndex = 66, level = JlptLevel.BEYOND_N1,
            name = "〜を契機として (Taking As A Turning Point)", structure = "N + を契機[けいき]として",
            formation = "契機 (decisive catalyst/occasion) + として", topic = "Formal",
            meaning = mt("using ~ as a decisive catalyst", "متخذًا ~ منطلقًا ونقطة تحول", "prenant ~ comme déclencheur", "mit ~ als Wendepunkt", "tomando ~ como punto de inflexión", "以……为契机"),
            explanation = mt("Formal historical and policy phrasing attributing an enduring transformation to a landmark event.", "صياغة تاريخية رسمية تربط تحولاً عميقًا بحدث مفصلي.", "Tournure formelle pour un tournant.", "Formeller Ausdruck für einen Umbruch.", "Giro formal para un hito.", "书面正式表达，指以某标志性事件为转折点。"),
            politeForm = "合併を契機として再出発しました", casualForm = "改革を契機として",
            positiveForm = "〜を契機として", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "合併を契機として再出発しました", "改革を契機として")
            ),
            examples = listOf(
                ex("その国際会議を契機として、地域協力の枠組みが整った。", "その国際会議[こくさいかいぎ]を契機[けいき]として、地域協力[ちいききょうりょく]の枠組[わくぐ]みが整[ととの]った。",
                    mt("Taking that international summit as a turning point, regional cooperation took shape.", "مثّل ذلك المؤتمر الدولي نقطة تحوّل لتشكيل إطار التعاون الإقليمي.", "Ce sommet servit de tremplin à la coopération régionale.", "Der Gipfel wurde zum Wendepunkt regionaler Zusammenarbeit.", "La cumbre impulsó el marco de cooperación.", "以那次国际会议为契机，区域合作框架得以确立。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Preferred in journalism and historiography.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "Stately sibling of をきっかけに.",
            exercise = exercise("Complete: 災害（　）、耐震基準が刷新された。",
                listOf("を契機として", "にしかず", "なきにしもあらず", "の至り"), 0,
                mt("〜を契機として = landmark catalyst.", "〜を契機として = كنقطة تحول.", "〜を契機として.", "〜を契機として.", "〜を契機として.", "表示以……为契机。")),
            prerequisites = listOf("g_n2_017"),
            relatedIds = listOf("g_n2_017"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_067", orderIndex = 67, level = JlptLevel.BEYOND_N1,
            name = "〜の憂き目を見る (Suffer The Bitter Fate Of)", structure = "N / V(plain) + の憂[う]き目[め]を見[み]る",
            formation = "憂き目 (bitter plight) + を見る", topic = "Literary",
            meaning = mt("suffer the humiliation/plight of", "يعاني مرارة؛ يلقى مصيرًا قاسيًا", "subir le sort amer de", "das bittere Los erleiden", "sufrir el amargo destino de", "遭受……的惨境／屈辱"),
            explanation = mt("Evocative idiom portraying painful reversal, defeat, or disgrace in history and journalism.", "تعبير أدبي مؤثر لتصوير النكسة القاسية أو الهزيمة أو الإحراج.", "Tournure imagée pour un revers pénible.", "Literarisch für bitteres Scheitern.", "Giro evocador para un revés.", "书面惯用表达，形容遭受惨痛境遇。"),
            politeForm = "撤退の憂き目を見ることになりました", casualForm = "敗戦の憂き目を見る",
            positiveForm = "〜の憂き目を見る", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "撤退の憂き目を見ることになりました", "敗戦の憂き目を見る")
            ),
            examples = listOf(
                ex("楽観的な見通しが外れ、大幅な減益の憂き目を見た。", "楽観的[らっかんてき]な見通[みとお]しが外[はず]れ、大幅[おおはば]な減益[げんえき]の憂[う]き目[め]を見[み]た。",
                    mt("When rosy forecasts fell short, it suffered the bitter plight of steep profit losses.", "مع خيبة التوقعات المتفائلة، عانى تراجعًا حادًا في الأرباح.", "Les prévisions déçues menèrent à de lourdes pertes.", "Nach falschem Optimismus folgte ein bitterer Gewinneinbruch.", "Al fallar el pronóstico sufrió graves pérdidas.", "乐观预期落空，遭受了利润大幅下滑的惨境。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Always negative / tragic outcome.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "憂き = sorrowful; 目 = experience.",
            exercise = exercise("Complete: 油断の結果、敗退（　）。",
                listOf("の憂き目を見た", "の至りに存じます", "を余すところなく", "たり得る"), 0,
                mt("〜の憂き目を見る = bitter misfortune.", "〜の憂き目を見る = مصير مرير.", "〜の憂き目を見る.", "〜の憂き目を見る.", "〜の憂き目を見る.", "表示遭受惨境。")),
            prerequisites = listOf("g_n1_001"),
            relatedIds = listOf("g_n1p_001"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_068", orderIndex = 68, level = JlptLevel.BEYOND_N1,
            name = "〜に資する (Contribute To / Be Conducive To)", structure = "N + に資[し]する",
            formation = "資する (supply resources / help advance)", topic = "Academic",
            meaning = mt("contribute materially to; serve to advance", "يُسهم بفاعلية في؛ يرفد", "contribuer utilement à", "beitragen zu (gehoben)", "contribuir a (formal)", "有助于……；有益于……"),
            explanation = mt("Polished policy and academic verb frequently closing conclusions of proposals and white papers.", "فعل أكاديمي وإداري رفيع يُختَم به عادةً التقارير والمقترحات.", "Verbe académique très recherché.", "Gehobenes Verb in Gutachten.", "Verbo formal de conclusiones.", "政策文件与学术论文高频动词，意为有助于。"),
            politeForm = "地域の活性化に資する事業です", casualForm = "相互理解に資する",
            positiveForm = "〜に資する", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "地域の活性化に資する事業です", "相互理解に資する")
            ),
            examples = listOf(
                ex("この共同研究は、両国の相互理解に大いに資するであろう。", "この共同研究[きょうどうけんきゅう]は、両国[りょうこく]の相互理解[そうごりかい]に大[おお]いに資[し]するであろう。",
                    mt("This joint study will contribute greatly to mutual understanding between both nations.", "سيُسهم هذا البحث المشترك بقدر كبير في تعزيز التفاهم المتبادل بين البلدين.", "Cette étude contribuera grandement à la compréhension mutuelle.", "Diese Studie wird viel zur Verständigung beitragen.", "El estudio contribuirá al entendimiento mutuo.", "这项联合研究将大有助于增进两国的相互理解。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Always positive/constructive purpose.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "資 = resource/capital that supports a goal.",
            exercise = exercise("Complete: 持続可能な社会の実現（　）技術だ。",
                listOf("に資する", "と相容れない", "べからず", "や否や"), 0,
                mt("〜に資する = contribute to.", "〜に資する = يسهم في.", "〜に資する.", "〜に資する.", "〜に資する.", "〜に資する表有助于。")),
            prerequisites = listOf("g_n1p_049"),
            relatedIds = listOf("g_n1p_049"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_069", orderIndex = 69, level = JlptLevel.BEYOND_N1,
            name = "〜を以て任ずる (Pride Oneself On Being)", structure = "N + を以[もっ]て任[にん]ずる",
            formation = "以て + 任ずる (entrust/consider oneself)", topic = "Literary",
            meaning = mt("consider oneself / take pride in being", "يفخر بكونه؛ ينصب نفسه", "se targuer d'être", "sich rühmen zu sein", "preciarse de ser", "自诩为……；引以为傲"),
            explanation = mt("Elevated literary expression describing strong self-identification with a craft, duty, or virtue.", "تعبير أدبي وقور يصف اعتزاز المرء بهويته أو رسالته.", "Expression noble d'orgueil assumé.", "Gehobene Selbstzuschreibung.", "Expresión culta de orgullo.", "雅致表达，指以某种身份或使命自诩。"),
            politeForm = "第一人者を以て任じておられます", casualForm = "職人を以て任ずる",
            positiveForm = "〜を以て任ずる", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "第一人者を以て任じておられます", "職人を以て任ずる")
            ),
            examples = listOf(
                ex("彼は生涯、市井の記録者を以て任じ続けた。", "彼[かれ]は生涯[しょうがい]、市井[しせい]の記録者[きろくしゃ]を以[もっ]て任[にん]じ続[つづ]けた。",
                    mt("All his life, he prided himself on being a chronicler of ordinary citizens.", "ظل طوال حياته يعتز بكونه مؤرخًا لحياة الناس البسطاء.", "Toute sa vie il se voulut chroniqueur du quotidien.", "Sein Leben lang verstand er sich als Chronist des Alltags.", "Toda su vida se tuvo por cronista del pueblo.", "他一生都以记录市井百态的史家自居。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Distinct from casual 自慢する.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "任ずる conjugates irregularly (任じ/任ずる).",
            exercise = exercise("Complete: 伝統の守り手（　）覚悟がある。",
                listOf("を以て任ずる", "や否や", "なきにしもあらず", "の至り"), 0,
                mt("〜を以て任ずる = take pride as.", "〜を以て任ずる للاعتزاز بالدور.", "〜を以て任ずる.", "〜を以て任ずる.", "〜を以て任ずる.", "〜を以て任ずる表自诩为。")),
            prerequisites = listOf("g_n1p_005"),
            relatedIds = listOf("g_n1p_005"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_070", orderIndex = 70, level = JlptLevel.BEYOND_N1,
            name = "〜の観を呈する (Present The Appearance Of)", structure = "N + の観[かん]を呈[てい]する",
            formation = "観 (aspect/spectacle) + を呈する (display)", topic = "Formal",
            meaning = mt("take on the appearance/air of", "يُبدي مظهر؛ يتّخذ طابع", "prendre l'allure de", "den Anschein annehmen", "cobrar aspecto de", "呈现出……的景象"),
            explanation = mt("Crisp journalistic formula depicting a shifting atmosphere, skyline, or political arena.", "عبارة صحفية بليغة ترصد تحول مشهد عام أو ساحة سياسية.", "Formule journalistique pittoresque.", "Gehobene Berichterstattung.", "Fórmula periodística precisa.", "新闻及评论常见表达，形容呈现出某种面貌。"),
            politeForm = "異例の展開の観を呈しています", casualForm = "様相の観を呈する",
            positiveForm = "〜の観を呈する", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "異例の展開の観を呈しています", "様相の観を呈する")
            ),
            examples = listOf(
                ex("議論は次第に白熱し、さながら公開討論会の観を呈した。", "議論[ぎろん]は次第[しだい]に白熱[はくねつ]し、さながら公開討論会[こうかいとうろんかい]の観[かん]を呈[てい]した。",
                    mt("The debate steadily heated up, taking on the air of a public forum.", "تصاعدت حدة النقاش تدريجيًا حتى بدا كأنه مناظرة علنية.", "Le débat s'anima, prenant l'allure d'un forum public.", "Die Debatte glich bald einem öffentlichen Forum.", "El debate cobró aspecto de foro público.", "讨论渐渐白热化，宛如一场公开辩论会。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Usually matches grand collective scenes.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "呈する = exhibit/display.",
            exercise = exercise("Complete: 会場は祝祭（　）いた。",
                listOf("の観を呈して", "べからずして", "と相容れず", "なればこそ"), 0,
                mt("〜の観を呈する = present the look of.", "〜の観を呈する لإظهار المظهر العام.", "〜の観を呈する.", "〜の観を呈する.", "〜の観を呈する.", "〜の観を呈する表呈现出……景象。")),
            prerequisites = listOf("g_n1_016"),
            relatedIds = listOf("g_n1p_001"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_071", orderIndex = 71, level = JlptLevel.BEYOND_N1,
            name = "〜を禁じえぬ (Irrepressible (Classical Neg.))", structure = "N + を禁[きん]じえぬ",
            formation = "Classical negative ぬ version of を禁じ得ない", topic = "Literary",
            meaning = mt("cannot hold back (classic literary)", "يعجز عن كبت (شعور عارم)", "ne peut réprimer (classique)", "nicht unterdrücken können", "no poder reprimir", "不禁……；难以抑制"),
            explanation = mt("Tighter literary variant of 〜を禁じ得ない used for poignant awe, grief, or indignation.", "نسخة أدبية موجزة من 〜を禁じ得ない للمشاعر الجياشة.", "Variante poétique de 〜を禁じ得ない.", "Kompakte literarische Variante.", "Variante poética compacta.", "比〜を禁じ得ない更凝练的文学变体。"),
            politeForm = "深い哀悼を禁じえぬところです", casualForm = "驚愕を禁じえぬ",
            positiveForm = "〜を禁じえぬ", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "深い哀悼を禁じえぬところです", "驚愕を禁じえぬ")
            ),
            examples = listOf(
                ex("この古寺の静寂に包まれ、畏敬の念を禁じえぬ。", "この古寺[こじ]の静寂[せいじゃく]に包[つつ]まれ、畏敬[いけい]の念[ねん]を禁[きん]じえぬ。",
                    mt("Wrapped in the silence of this ancient temple, I cannot hold back feelings of awe.", "أمام سكون هذا المعبد العتيق، لا أملك إلا أن أخشع إجلالاً.", "Dans le silence de ce temple, le respect s'impose.", "In der Stille dieses Tempels empfindet man tiefe Ehrfurcht.", "Ante la quietud del templo no puedo evitar asombro.", "置身古寺静寂之中，不禁生出敬畏之情。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Pair with emotion nouns (涙, 哀悼, 憤り, 畏敬).",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "ぬ = classical negative ending.",
            exercise = exercise("Complete: 壮大な眺望に感動（　）。",
                listOf("を禁じえぬ", "の至り", "や否や", "べからず"), 0,
                mt("〜を禁じえぬ = cannot repress feeling.", "〜を禁じえぬ لكبت المشاعر العميقة.", "〜を禁じえぬ.", "〜を禁じえぬ.", "〜を禁じえぬ.", "〜を禁じえぬ表难以抑制。")),
            prerequisites = listOf("g_n1_015"),
            relatedIds = listOf("g_n1_015"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_072", orderIndex = 72, level = JlptLevel.BEYOND_N1,
            name = "〜をもってよしとする (Consider It Sufficient As)", structure = "N + をもってよしとする",
            formation = "をもって + よし (good/acceptable) + とする", topic = "Formal",
            meaning = mt("deem ~ good enough / acceptable", "يرى في ~ كفاية ومقبولية", "juger suffisant / acceptable", "sich zufriedengeben mit", "dar por bueno", "以……为足；满足于……"),
            explanation = mt("Measured expression contrasting minimalism or compromise with lofty perfectionism.", "تعبير رصين يصف القناعة بقدر معقول أو الاكتفاء بحد أدنى.", "Expression posée de satisfaction mesurée.", "Maßvolle Zufriedenheit.", "Satisfacción medida.", "书面表达，指认为做到某程度便已足够。"),
            politeForm = "大過なければよしとします", casualForm = "現状をもってよしとする",
            positiveForm = "〜をもってよしとする", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "大過なければよしとします", "現状をもってよしとする")
            ),
            examples = listOf(
                ex("完璧を追い求めるより、着実な一歩をもってよしとしよう。", "完璧[かんぺき]を追[お]い求[もと]めるより、着実[ちゃくじつ]な一歩[いっぽ]をもってよしとしよう。",
                    mt("Rather than chasing perfection, let us count a steady step forward as good enough.", "بدلاً من ملاحقة الكمال، لنرضَ بخطوة ثابتة راسخة إلى الأمام.", "Plutôt que la perfection, satisfaisons-nous d'un pas sûr.", "Ein solider Schritt genüge statt Perfektion.", "Más que la perfección, demos por bueno un paso firme.", "与其一味苛求完美，不如以踏实迈出一步为足。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Often warns against complacency too.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "よし = good enough (classical).",
            exercise = exercise("Complete: ひとまず現状（　）べきではない。",
                listOf("をもってよしとする", "と相容れない", "や否や", "ごとき"), 0,
                mt("〜をもってよしとする = accept as enough.", "〜をもってよしとする للاكتفاء بـ.", "〜をもってよしとする.", "〜をもってよしとする.", "〜をもってよしとする.", "表示以……为足。")),
            prerequisites = listOf("g_n1p_005"),
            relatedIds = listOf("g_n1p_005"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_073", orderIndex = 73, level = JlptLevel.BEYOND_N1,
            name = "〜ことながら (While Indeed / Although (Formal))", structure = "N + の / V + ことながら",
            formation = "こと + ながら (concessive classical link)", topic = "Formal",
            meaning = mt("while it is true that; beyond merely", "رغم صحة؛ فضلاً عن", "bien que; outre que", "zwar ~, aber auch", "si bien; además de", "固然……；不仅……"),
            explanation = mt("Polished epistolary and editorial concession acknowledging one notable point before expanding to a larger one.", "أداة استدراك مهذبة في المراسلات والمقالات لإضافة معنى أوسع.", "Concession épistolaire raffinée.", "Feine Konzession.", "Concesión culta.", "书信及正式评论用语，表示固然如此、更兼……。"),
            politeForm = "ご多忙のことながらご高覧ください", casualForm = "費用もさることながら",
            positiveForm = "〜ことながら", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "ご多忙のことながらご高覧ください", "費用もさることながら")
            ),
            examples = listOf(
                ex("作品の技術もさることながら、その独創的な着眼点が見事だ。", "作品[さくひん]の技術[ぎじゅつ]もさることながら、その独創的[どくそうてき]な着眼点[ちゃくがんてん]が見事[みごと]だ。",
                    mt("Technique aside, the work's original perspective is truly remarkable.", "بصرف النظر عن براعة التقنية، فإن زاوية النظر المبتكرة مذهلة حقًا.", "Outre la technique, l'originalité du regard éblouit.", "Neben der Technik beeindruckt der originelle Blick.", "Además de la técnica, brilla su originalidad.", "作品技艺固然精湛，其独到视角更是绝妙。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Keep tone courteous and analytical.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "Fixed highlight: 〜もさることながら.",
            exercise = exercise("Complete: 速さ（　）、正確さが何より大切だ。",
                listOf("もさることながら", "べからず", "や否や", "の至り"), 0,
                mt("〜もさることながら = not only A but B.", "〜もさることながら للموازنة الراقية.", "〜もさることながら.", "〜もさることながら.", "〜もさることながら.", "〜もさることながら表固然……但更。")),
            prerequisites = listOf("g_n1_046"),
            relatedIds = listOf("g_n1_046"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_074", orderIndex = 74, level = JlptLevel.BEYOND_N1,
            name = "〜と相俟って (Working In Synergy With (Kanji))", structure = "N + と相俟[あいま]って",
            formation = "Orthographic high-register variant with kanji 俟", topic = "Literary",
            meaning = mt("hand in hand with; compounded by", "متآزرًا مع؛ متكاتفًا مع", "conjugué à (soutenu)", "im Zusammenspiel mit", "sumado a (literario)", "与……相辅相成"),
            explanation = mt("Distinguished kanji orthography conveying deliberate literary polish in essays, museum guides, and architecture reviews.", "كتابة كانجي أدبية رفيعة تُبرز التناغم والتآزر في النصوص الراقية.", "Graphie savante exprimant la synergie.", "Gehobene Schreibung für Synergie.", "Grafía culta de sinergia.", "高级汉字写法，常见于文艺评述及展览导览。"),
            politeForm = "静寂と相俟って荘厳な趣です", casualForm = "光と影と相俟って",
            positiveForm = "〜と相俟って", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "静寂と相俟って荘厳な趣です", "光と影と相俟って")
            ),
            examples = listOf(
                ex("古い木造の質感と柔らかな夕陽と相俟って、深い情緒を醸す。", "古[ふる]い木造[もくぞう]の質感[しつかん]と柔[やわ]らかな夕陽[ゆうひ]と相俟[あいま]って、深[ふか]い情緒[じょうちょ]を醸[かも]す。",
                    mt("The texture of old timber combined with soft sunset light evokes deep atmosphere.", "يمتزج ملمس الخشب العتيق بضوء الغروب الناعم ليخلق جوًا شاعريًا عميقًا.", "Le bois ancien allié au soleil couchant crée une émotion vive.", "Altes Holz und Abendlicht erzeugen tiefe Stimmung.", "La madera antigua junto al ocaso crea gran emoción.", "古老木质纹理与柔和夕阳相辅相成，营造出深沉意境。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Only appropriate when two factors genuinely enhance each other.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "Note kanji 俟 = 'wait/depend mutually'.",
            exercise = exercise("Complete: 伝統美と現代技術（　）名品が生まれる。",
                listOf("と相俟って", "べからず", "や否や", "にしかず"), 0,
                mt("〜と相俟って = synergistic harmony.", "〜と相俟って للتناغم والتآزر.", "〜と相俟って.", "〜と相俟って.", "〜と相俟って.", "〜と相俟って表相辅相成。")),
            prerequisites = listOf("g_n1_016"),
            relatedIds = listOf("g_n1_016"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_075", orderIndex = 75, level = JlptLevel.BEYOND_N1,
            name = "〜にほかならざる (None Other Than (Attributive))", structure = "N + にほかならざる + N",
            formation = "Classical neg. attributive ざる before a noun", topic = "Classical",
            meaning = mt("nothing short of a ~ (modifier)", "ليس سوى ~ بعينه (نعت)", "qui n'est autre que", "nichts Geringeres als", "que no es otro que", "无非是……的（连体）"),
            explanation = mt("Dense literary modifier bridging two weighty nouns inside a single crisp phrase.", "نعت أدبي مكثف يربط اسمين جليلين في عبارة موجزة.", "Modificateur dense et soutenu.", "Kompaktes literarisches Attribut.", "Modificador literario denso.", "文言连体修饰，凝练表达“正是……的”。"),
            politeForm = "歴史的転換点にほかならざる出来事です", casualForm = "必然にほかならざる帰結",
            positiveForm = "〜にほかならざる", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "歴史的転換点にほかならざる出来事です", "必然にほかならざる帰結")
            ),
            examples = listOf(
                ex("それは時代の要請にほかならざる変革であった。", "それは時代[じだい]の要請[ようせい]にほかならざる変革[へんかく]であった。",
                    mt("It was a transformation that was nothing other than the demand of the times.", "كان تحولاً ليس في جوهره إلا استجابة لنداء العصر.", "Ce fut une mutation dictée par l'époque même.", "Es war ein Wandel aus der Notwendigkeit der Zeit.", "Fue una transformación exigida por la época.", "那正是顺应时代要求的必然变革。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Rare; ideal for translating classic essays.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "ざる modifies the following noun directly.",
            exercise = exercise("Complete: 努力の結晶（　）名作だ。",
                listOf("にほかならざる", "べからず", "や否や", "なりとも"), 0,
                mt("ざる turns the clause into a noble modifier.", "ざる تحوّل العبارة إلى نعت أدبي.", "ざる = attributif classique.", "ざる = klassisches Attribut.", "ざる = modificador clásico.", "ざる作文言连体修饰。")),
            prerequisites = listOf("g_n1p_044"),
            relatedIds = listOf("g_n1p_044"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_076", orderIndex = 76, level = JlptLevel.BEYOND_N1,
            name = "〜申し上げ存じます (Ultra-Formal Epistolary Closing)", structure = "V(stem)/N + 申し上げ(奉り)ます",
            formation = "Layered humble verbs 申す + 上げる + 存ずる", topic = "Formal",
            meaning = mt("I humbly and respectfully convey", "أتقدم بأسمى آيات الامتنان والاحترام", "je vous prie d'agréer humblement", "ich bekunde hochachtungsvoll", "expreso muy respetuosamente", "谨致……（极敬书信）"),
            explanation = mt("Pinnacle of Japanese epistolary etiquette used in ceremonial condolences, state letters, and formal invitations.", "قمة آداب المراسلة اليابانية في التهاني والتعازي الرسمية.", "Sommet de l'étiquette épistolaire.", "Gipfel japanischer Briefetikette.", "Cumbre de la etiqueta epistolar.", "日语书信敬语巅峰，多用于正式贺信或吊唁。"),
            politeForm = "衷心よりお祝い申し上げます", casualForm = "心より御礼申し上げます",
            positiveForm = "〜申し上げ存じます", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "衷心よりお祝い申し上げます", "心より御礼申し上げます")
            ),
            examples = listOf(
                ex("貴社の益々のご発展を衷心よりお祈り申し上げます。", "貴社[きしゃ]の益々[ますます]のご発展[はってん]を衷心[ちゅうしん]よりお祈[いの]り申[もう]し上[あ]げます。",
                    mt("From the bottom of my heart, I respectfully pray for your company's continued prosperity.", "أتمنى لشركتكم الموقرة من صميم القلب دوام التقدم والازدهار.", "Je prie sincèrement pour l'essor continu de votre société.", "Ich wünsche Ihrem Hause von Herzen weiteren Erfolg.", "Deseo sinceramente el continuo éxito de su empresa.", "衷心祝愿贵司蒸蒸日上。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Use only for external honored recipients.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "衷心 = innermost heart; お〜申し上げます = peak humble verb.",
            exercise = exercise("Choose the ceremonial closing: 心よりお礼（　）。",
                listOf("申し上げます", "べからず", "ごとき", "や否や"), 0,
                mt("〜申し上げます is the pinnacle humble close.", "〜申し上げます لخاتمة رسمية شديدة التوقير.", "〜申し上げます.", "〜申し上げます.", "〜申し上げます.", "〜申し上げます为至敬谦语结尾。")),
            prerequisites = listOf("g_n4_053"),
            relatedIds = listOf("g_n4_053"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_077", orderIndex = 77, level = JlptLevel.BEYOND_N1,
            name = "〜に拠らず (Regardless Of / Independent Of)", structure = "N + に拠[よ]らず",
            formation = "拠る (depend on) + classical negative ず", topic = "Academic",
            meaning = mt("without relying on; irrespective of", "بغض النظر عن؛ دون الاعتماد على", "indépendamment de", "unabhängig von", "sin depender de", "不依赖于……；不论"),
            explanation = mt("Formal research and legal qualifier guaranteeing universal validity independent of a factor.", "قيد علمي وقانوني يثبت صلاحية الحكم مستقلاً عن عامل معين.", "Indépendance rigoureuse d'un facteur.", "Wissenschaftliche Unabhängigkeit.", "Independencia rigurosa.", "学术与法律表达，指不依附某因素而普遍成立。"),
            politeForm = "形式に拠らず実質を重視します", casualForm = "出自に拠らず公平に評価",
            positiveForm = "〜に拠らず", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "形式に拠らず実質を重視します", "出自に拠らず公平に評価")
            ),
            examples = listOf(
                ex("この原則は、国籍や信条に拠らず等しく適用される。", "この原則[げんそく]は、国籍[こくせき]や信条[しんじょう]に拠[よ]らず等[ひと]しく適用[てきよう]される。",
                    mt("This principle applies equally regardless of nationality or creed.", "يُطبّق هذا المبدأ بالتساوي بغض النظر عن الجنسية أو المعتقد.", "Ce principe s'applique à tous, sans distinction.", "Dieses Prinzip gilt für alle gleichermaßen.", "Este principio se aplica sin distinción.", "这一原则不论国籍与信仰均平等适用。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Pairs with 性別, 国籍, 時代, 形式.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "Formal sibling of にかかわらず.",
            exercise = exercise("Complete: 表現形式（　）本質を見極める。",
                listOf("に拠らず", "の至り", "や否や", "とて"), 0,
                mt("〜に拠らず = independent of.", "〜に拠らず = مستقلاً عن.", "〜に拠らず.", "〜に拠らず.", "〜に拠らず.", "〜に拠らず表不论。")),
            prerequisites = listOf("g_n1p_040"),
            relatedIds = listOf("g_n1p_040"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_078", orderIndex = 78, level = JlptLevel.BEYOND_N1,
            name = "〜に照らしてみれば (When Measured Against)", structure = "N + に照[て]らしてみれば",
            formation = "照らす (illuminate/compare) + てみれば", topic = "Academic",
            meaning = mt("if we examine it against the light of", "إذا قسناه على ضوء معيار", "à l'aune de; si l'on compare à", "misst man es an", "si lo cotejamos con", "若对照……来看"),
            explanation = mt("Reflective critical phrasing testing an event or hypothesis against law, precedent, or ethics.", "أداة نقد فاحص تقيس الواقعة على ميزان القانون أو السوابق.", "Évaluation critique par comparaison.", "Kritische Gegenüberstellung.", "Evaluación crítica comparativa.", "批评与论证表达，表示对照标准加以审视。"),
            politeForm = "歴史に照らしてみれば明らかです", casualForm = "憲法に照らしてみれば",
            positiveForm = "〜に照らしてみれば", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "歴史に照らしてみれば明らかです", "憲法に照らしてみれば")
            ),
            examples = listOf(
                ex("国際法の理念に照らしてみれば、改善の余地が大きい。", "国際法[こくさいほう]の理念[りねん]に照[て]らしてみれば、改善[かいぜん]の余地[よち]が大[おお]きい。",
                    mt("When measured against the ideals of international law, ample room for improvement remains.", "عند قياس الأمر على مبادئ القانون الدولي، ثمة متسع كبير للتحسين.", "À l'aune du droit international, il reste à progresser.", "Am Völkerrecht gemessen bleibt viel Raum für Besseres.", "A la luz del derecho internacional cabe mejorar.", "若对照国际法理念来看，仍有很大改善空间。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Softer and more analytical than 〜に照らして.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "照らす = shine a bright light onto X.",
            exercise = exercise("Complete: 倫理規範（　）、妥当とは言い難い。",
                listOf("に照らしてみれば", "べからず", "や否や", "なりとも"), 0,
                mt("〜に照らしてみれば weighs against standards.", "〜に照らしてみれば للمقارنة التحليلية.", "〜に照らしてみれば.", "〜に照らしてみれば.", "〜に照らしてみれば.", "表示若对照来看。")),
            prerequisites = listOf("g_n1_054"),
            relatedIds = listOf("g_n1_054"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_079", orderIndex = 79, level = JlptLevel.BEYOND_N1,
            name = "〜を余所事とは思えぬ (Cannot Treat As Someone Else's Affair)", structure = "N + を余所事[よそごと]とは思[おも]えぬ",
            formation = "余所事 (another's affair) + とは思えぬ", topic = "Literary",
            meaning = mt("cannot dismiss as unrelated to oneself", "لا يمكن اعتباره شأنًا غريبًا لا يعنينا", "ne peut y rester indifférent", "kann man nicht als fremd abtun", "no puede verse como ajeno", "难以视为事不关己"),
            explanation = mt("Heartfelt editorial and compassionate literary phrase awakening shared civic responsibility.", "تعبير إنساني وصحفي مؤثر يوقظ حس المشاركة والمسؤولية المشتركة.", "Empathie civique et éditoriale.", "Mitgefühl und Verantwortung.", "Empatía cívica.", "社论与散文表达，唤起感同身受的责任感。"),
            politeForm = "被災の報を余所事とは思えません", casualForm = "他国の問題も余所事ではない",
            positiveForm = "〜を余所事とは思えぬ", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "被災の報を余所事とは思えません", "他国の問題も余所事ではない")
            ),
            examples = listOf(
                ex("気候危機の脅威は、もはや誰にとっても余所事とは思えぬ。", "気候危機[きこうきき]の脅威[きょうい]は、もはや誰[だれ]にとっても余所事[よそごと]とは思[おも]えぬ。",
                    mt("The threat of the climate crisis can no longer be dismissed by anyone as someone else's problem.", "لم يعد تهديد أزمة المناخ شأنًا غريبًا يمكن لأحد تجاهله.", "La crise climatique concerne désormais tout le monde.", "Die Klimakrise geht heute jeden an.", "La crisis climática ya no es ajena a nadie.", "气候危机的威胁，对任何人都已难以视为事不关己。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Often heard in humanitarian speeches.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "余所 (elsewhere) + 事 (matter).",
            exercise = exercise("Complete: この課題は決して（　）。",
                listOf("余所事とは思えぬ", "ごとき", "や否や", "べからず"), 0,
                mt("余所事とは思えぬ = deeply personal concern.", "余所事とは思えぬ لاستشعار المسؤولية.", "余所事とは思えぬ.", "余所事とは思えぬ.", "余所事とは思えぬ.", "表示难以视为事不关己。")),
            prerequisites = listOf("g_n1_013"),
            relatedIds = listOf("g_n1_013"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_080", orderIndex = 80, level = JlptLevel.BEYOND_N1,
            name = "〜とは申せ (Although One May Call It So)", structure = "Plain / N + とは申[もう]せ",
            formation = "とは + humble/classical 申せ (concessive)", topic = "Literary",
            meaning = mt("although admittedly; even granting that", "وإن صحّ القول؛ مع التسليم بأن", "bien qu'on puisse dire", "mag man auch sagen", "aunque se diga que", "话虽如此；虽说……"),
            explanation = mt("Dignified concessive pivot granting an opponent's premise politely before asserting a sharper truth.", "استدراك أدبي مهذب يُسلّم بنقطة المخاطب ثم يطرح الحقيقة الأهم.", "Concession polie mais ferme.", "Höfliche Einräumung.", "Concesión elegante.", "雅言转折，先委婉承认再提出更关键的观点。"),
            politeForm = "急なご変更とは申せ残念です", casualForm = "やむを得ぬ事情とは申せ",
            positiveForm = "〜とは申せ", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "急なご変更とは申せ残念です", "やむを得ぬ事情とは申せ")
            ),
            examples = listOf(
                ex("若年とは申せ、公の場での言動には相応の責任が伴う。", "若年[じゃくねん]とは申[もう]せ、公[おおやけ]の場[ば]での言動[げんどう]には相応[そうおう]の責任[せきにん]が伴[ともな]う。",
                    mt("Even granting one's youth, words and conduct in public carry fitting responsibility.", "وإن كان المرء يافعًا، فإن أقواله وأفعاله في العلن تقترن بمسؤولية.", "Même jeune, tout acte public implique responsabilité.", "Auch in jungen Jahren trägt man Verantwortung.", "Aun siendo joven, actuar en público conlleva responsabilidad.", "虽说年少，在公众场合的言行亦须承担相应责任。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Use in formal essays and speeches.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "Lofty classical cousin of 〜とはいえ.",
            exercise = exercise("Complete: 悪天候（　）、準備不足は否めない。",
                listOf("とは申せ", "にしかず", "の至り", "や否や"), 0,
                mt("〜とは申せ = even granting that.", "〜とは申せ للاستدراك المهذب.", "〜とは申せ.", "〜とは申せ.", "〜とは申せ.", "表示虽说如此。")),
            prerequisites = listOf("g_n1_035"),
            relatedIds = listOf("g_n1_035"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_081", orderIndex = 81, level = JlptLevel.BEYOND_N1,
            name = "〜に堪える / 〜を措く (Enduring Enough To Stand / Aside From)", structure = "N + を措[お]く / N + に堪[た]える",
            formation = "Classical duo expressing selective focus or enduring merit", topic = "Academic",
            meaning = mt("worthy to stand; setting aside momentarily", "جدير بالصمود؛ بتنحية مؤقتة", "digne d'examen; mettant à part", "wert zu bestehen; beiseitelassend", "digno de aguantar; dejando aparte", "足以承受；暂且撇开"),
            explanation = mt("Academic refinement combining crisp scope control (を措いて) with rigorous evaluation (に堪える).", "أسلوب أكاديمي يجمع بين ضبط النطاق وتقييم الجدارة.", "Maîtrise académique du champ et du mérite.", "Präzise Bewertung.", "Precisión académica.", "学术书面高阶搭配。"),
            politeForm = "細部はさておき本論を措きます", casualForm = "再読に堪える大作",
            positiveForm = "〜に堪える / 〜を措く", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "細部はさておき本論を措きます", "再読に堪える大作")
            ),
            examples = listOf(
                ex("細かな表現を措いて論ずれば、再読に堪える重厚な構成だ。", "細[こま]かな表現[ひょうげん]を措[お]いて論[ろん]ずれば、再読[さいどく]に堪[た]える重厚[じゅうこう]な構成[こうせい]だ。",
                    mt("Setting minor phrasing aside, the structure is substantial enough to merit rereading.", "إذا تجاوزنا الصياغات الدقيقة، فالبناء الرصين جدير بإعادة القراءة.", "Détails mis à part, l'œuvre mérite d'être relue.", "Abgesehen von Details lohnt sich das erneute Lesen.", "Aparte de detalles, la obra merece relectura.", "撇开细节不谈，其结构厚重，堪称耐读佳作。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Classic book-review praise.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "再読に堪える = holds up on a second reading.",
            exercise = exercise("Complete: 長期的な検証（　）名著である。",
                listOf("に堪える", "や否や", "べからず", "とて"), 0,
                mt("〜に堪える = withstands scrutiny.", "〜に堪える للصمود أمام الفحص.", "〜に堪える.", "〜に堪える.", "〜に堪える.", "表示经得起考验。")),
            prerequisites = listOf("g_n1_029"),
            relatedIds = listOf("g_n1p_045"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_082", orderIndex = 82, level = JlptLevel.BEYOND_N1,
            name = "〜たるべくして (As Was Inevitable To Be)", structure = "N / V(stem) + たるべくして",
            formation = "Classical べく + して indicating predestined outcome", topic = "Literary",
            meaning = mt("as was destined/bound to happen", "كما كان محتومًا ومقدرًا له", "comme il se devait inévitablement", "wie es zwangsläufig kommen musste", "como estaba destinado a ser", "注定如此；势所必然"),
            explanation = mt("Elevated commentary remarking that an outcome emerged naturally from deep-rooted causes.", "تعليق أدبي رفيع يبرز حتمية النتيجة لرسوخ أسبابها.", "Caractère inévitable d'un dénouement.", "Zwangsläufige Entwicklung.", "Desenlace inevitable.", "高阶评论用语，指结果实属势所必然。"),
            politeForm = "勝つべくして勝ちました", casualForm = "起こるべくして起きた",
            positiveForm = "〜たるべくして", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "勝つべくして勝ちました", "起こるべくして起きた")
            ),
            examples = listOf(
                ex("長年の準備不足を考えれば、起こるべくして起きた結果だ。", "長年[ながねん]の準備不足[じゅんびぶそく]を考[かんが]えれば、起[お]こるべくして起[お]きた結果[けっか]だ。",
                    mt("Given years of under-preparation, it was an outcome bound to happen.", "بالنظر إلى ضعف الاستعداد لسنوات، كانت نتيجة محتومة لا مفر منها.", "Vu le manque de préparation, ce revers était inévitable.", "Angesichts mangelnder Vorbereitung war es zwangsläufig.", "Dada la falta de preparación era inevitable.", "鉴于长期准备不足，这实属必然发生的结果。"))
            ),
            usageSituations = mt("Classical prose, literary essays, academic monographs, and formal editorials.", "النثر الكلاسيكي والمقالات الأدبية والبحوث الأكاديمية.", "Prose classique, essais et écrits académiques.", "Klassische Prosa, Essays und Fachliteratur.", "Prosa clásica, ensayos y escritos académicos.", "古典散文、文艺评论、学术著作与社论。"),
            commonMistakes = "Common pattern: 勝つべくして勝つ / 起こるべくして起きる.",
            exceptions = "Beyond-N1 classical/high-register usage; verify register before using in casual conversation.",
            similarPatterns = emptyList(),
            detailedComparison = "Higher literary/academic register than standard JLPT N1/N2 equivalents.",
            memoryTip = "V-dict + べくして + same verb!",
            exercise = exercise("Complete: 綿密な努力ゆえ、成功（　）した。",
                listOf("すべくして成功", "するや否や", "べからず", "の至り"), 0,
                mt("〜べくして + V = bound to happen.", "〜べくして + V للحتمية.", "〜べくして + V.", "〜べくして + V.", "〜べくして + V.", "表示注定如此。")),
            prerequisites = listOf("g_n1_020"),
            relatedIds = listOf("g_n1_020"),
            classification = GrammarClassification.PEDAGOGICAL
        )
    )
}
