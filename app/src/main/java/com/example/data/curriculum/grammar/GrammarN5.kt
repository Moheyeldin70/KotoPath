package com.example.data.curriculum.grammar

import com.example.domain.GrammarClassification
import com.example.domain.GrammarLesson
import com.example.domain.JlptLevel

/**
 * 28 prerequisite-ordered JLPT N5 foundational grammar lessons.
 * Note: The JLPT does not publish an exhaustive official grammar list; classification marks
 * widely established N5 patterns vs. pedagogical sequencing concepts.
 */
object GrammarN5 {
    val lessons: List<GrammarLesson> = listOf(
        lesson(
            id = "g_n5_001", orderIndex = 1, level = JlptLevel.N5,
            name = "Basic SOV Word Order", structure = "Topic + (Time) + (Place) + Object + Verb",
            formation = "Subject/Topic は + Details + Predicate(Verb/Adj/Noun)",
            topic = "Sentence Structure",
            meaning = mt("Subject–Object–Verb sentence structure", "تركيب الجملة الأساسي (فاعل–مفعول–فعل)", "Structure de phrase SOV", "SOV-Satzbau", "Estructura de oración SOV", "主语–宾语–谓语基本语序"),
            explanation = mt(
                "Japanese is strictly verb-final: the main predicate (verb, adjective, or copula) always comes at the end. Modifying phrases precede what they modify, and particles mark each noun's role.",
                "اللغة اليابانية تُنهي الجملة دائماً بالخبر أو الفعل الرئيسي. تأتي الصفات والعبارات الموصِفة قبل الاسم، وتُحدد الحروف الوظيفية دور كل اسم.",
                "Le prédicat se place toujours en fin de phrase. Les particules définissent le rôle de chaque nom.",
                "Das Prädikat steht immer am Satzende; Partikeln markieren die Funktion der Nomen.",
                "El predicado va siempre al final; las partículas indican la función de cada sustantivo.",
                "日语是严格的谓语置后语言，助词标明名词在句中的语法功能。"
            ),
            politeForm = "私は毎朝コーヒーを飲みます。", casualForm = "私は毎朝コーヒーを飲む。",
            positiveForm = "Xは Yを V", negativeForm = "Xは Yを Vない",
            conjugations = listOf(
                conj("Statement", "本を読みます", "本を読む"),
                conj("Negative", "本を読みません", "本を読まない"),
                conj("Past", "本を読みました", "本を読んだ")
            ),
            examples = listOf(
                ex("私は毎日日本語を勉強します。", "私[わたし]は毎日[まいにち]日本語[にほんご]を勉強[べんきょう]します。",
                    mt("I study Japanese every day.", "أدرس اليابانية كل يوم.", "J'étudie le japonais chaque jour.", "Ich lerne jeden Tag Japanisch.", "Estudio japonés cada día.", "我每天学习日语。"),
                    "Watashi wa mainichi Nihongo o benkyō shimasu."),
                ex("田中さんは図書館で本を読みます。", "田中[たなか]さんは図書館[としょかん]で本[ほん]を読[よ]みます。",
                    mt("Mr. Tanaka reads a book at the library.", "يقرأ السيد تاناكا كتاباً في المكتبة.", "M. Tanaka lit un livre à la bibliothèque.", "Herr Tanaka liest ein Buch in der Bibliothek.", "El Sr. Tanaka lee un libro en la biblioteca.", "田中先生在图书馆看书。"),
                    "Tanaka-san wa toshokan de hon o yomimasu.")
            ),
            usageSituations = mt("Foundation of every Japanese sentence; particles let you reorder time/place/object naturally for emphasis.", "أساس كل جملة يابانية؛ الحروف الوظيفية تتيح تغيير الترتيب للتأكيد.", "Base de toute phrase japonaise.", "Grundlage jedes japanischen Satzes.", "Base de toda oración japonesa.", "所有日语句子的结构基础。"),
            commonMistakes = "Placing the verb directly after the subject (English SVO order), e.g. *私は食べますりんご.",
            exceptions = "In casual speech, speakers sometimes trail off or add an afterthought after the verb (倒置法), e.g., 美味しいよ、これ。",
            similarPatterns = listOf("は", "が", "を"),
            detailedComparison = "Unlike English SVO, the verb anchors the end of every clause. Because particles attach directly to nouns, 時間 (time), 場所 (place), and 目的語 (object) can shift slightly without changing core grammar, though Time → Place → Object → Verb is the most natural default.",
            memoryTip = "Picture a train: Topic is the locomotive, Details are the cars, and the Verb is the caboose that decides tense & politeness.",
            exercise = exercise("「私は・りんごを・食べます」を正しい語順に並べてください。",
                listOf("私はりんごを食べます。", "私は食べますりんごを。", "食べます私はりんごを。", "りんごを食べます私は。"), 0,
                mt("The verb 食べます always stands at the end of a neutral Japanese sentence.", "الفعل 食べます يأتي دائماً في نهاية الجملة المحايدة.", "Le verbe se place à la fin.", "Das Verb steht am Ende.", "El verbo va al final.", "动词必须放在句末。")),
            classification = GrammarClassification.PEDAGOGICAL,
            relatedIds = listOf("g_n5_002", "g_n5_005")
        ),
        lesson(
            id = "g_n5_002", orderIndex = 2, level = JlptLevel.N5,
            name = "は vs が (Topic & Subject)", structure = "N + は / N + が",
            formation = "Topic は (read 'wa') / Subject が",
            topic = "Particles",
            meaning = mt("topic marker は vs. grammatical subject marker が", "علامة الموضوع は مقابل علامة الفاعل が", "thème は vs sujet が", "Thema は vs. Subjekt が", "tema は vs sujeto が", "主题助词 は 与主语助词 が"),
            explanation = mt(
                "は introduces what the sentence is about (known/shared context or contrast). が highlights new information, answers 'who/which?', or marks the subject of existence/desire/potential verbs.",
                "は تقدّم الموضوع المعروف أو للمقارنة، بينما が تُبرز المعلومة الجديدة وتجيب عن سؤال (من؟/أيّ؟) وترافق أفعال الوجود والقدرة والرغبة.",
                "は marque le thème connu ou le contraste ; が marque le sujet nouveau ou la focalisation.",
                "は markiert das bekannte Thema, が das neue oder betonte Subjekt.",
                "は marca el tema conocido; が introduce información nueva o foco.",
                "は表示已知主题或对比；が强调新信息或回答“谁/哪个”。"
            ),
            politeForm = "私は学生です。 / 誰が来ますか。", casualForm = "私は学生だ。 / 誰が来る？",
            positiveForm = "Xは Y / Xが V", negativeForm = "Xは Yではない",
            conjugations = listOf(
                conj("Topic (known)", "猫は可愛いです", "猫は可愛い"),
                conj("Focus (new)", "あ、猫がいます！", "あ、猫がいる！")
            ),
            examples = listOf(
                ex("誰が来ましたか。 — 佐藤さんが来ました。", "誰[だれ]が来[き]ましたか。 — 佐藤[さとう]さんが来[き]ました。",
                    mt("Who came? — Ms. Sato came.", "من جاء؟ — جاءت السيدة ساتو.", "Qui est venu ? — Mme Sato.", "Wer ist gekommen? — Frau Sato.", "¿Quién vino? — Vino la Sra. Sato.", "谁来了？——佐藤女士来了。"),
                    "Dare ga kimashita ka. — Satō-san ga kimashita."),
                ex("コーヒーは飲みますが、紅茶は飲みません。", "コーヒーは飲[の]みますが、紅茶[こうちゃ]は飲[の]みません。",
                    mt("I drink coffee, but I don't drink black tea (contrast).", "أشرب القهوة، لكنني لا أشرب الشاي.", "Je bois du café, pas du thé.", "Ich trinke Kaffee, aber keinen Tee.", "Tomo café, pero no té.", "我喝咖啡，但不喝红茶。"),
                    "Kōhī wa nomimasu ga, kōcha wa nomimasen.")
            ),
            usageSituations = mt("Use は for self-introductions, general truths, and contrasts; use が after question words (誰, 何, どれ) and with 好き/嫌い/上手/ある/いる.", "استخدم は للتعريف بالنفس والحقائق والمقارنة؛ واستخدم が مع أدوات الاستفهام و好き وある/いる.", "は pour présenter et contraster ; が pour les questions et états.", "は für Thema/Kontrast, が für Fragewörter und Zustände.", "は para tema/contraste; が para preguntas y estados.", "介绍、对比用は；疑问词及好き/ある/いる前用が。"),
            commonMistakes = "Saying *誰は来ましたか instead of 誰が来ましたか — question words as subjects always take が.",
            exceptions = "In subordinate clauses (とき, から, ので), が is strongly preferred unless contrasting.",
            similarPatterns = listOf("も", "は (contrastive)"),
            detailedComparison = "は zooms the camera out ('As for X, ...'), putting emphasis on what follows は. が acts as a spotlight on the noun right before が ('It is X that ...').",
            memoryTip = "は = 'As for... (spotlight on predicate)' | が = 'THAT one! (spotlight on noun)'.",
            exercise = exercise("「（＿＿＿）が窓を開けましたか。」— 答えは「鈴木さんです」。",
                listOf("誰", "どこ", "いつ", "何"), 0,
                mt("When asking 'who' as the subject, use 誰が.", "عند السؤال عن الفاعل العاقل نستخدم 誰が.", "Pour demander qui est le sujet, on utilise 誰が.", "Nach dem Subjekt fragt man mit 誰が.", "Para preguntar quién realiza la acción: 誰が.", "对主语“谁”提问必须用誰が。")),
            prerequisites = listOf("g_n5_001"),
            relatedIds = listOf("g_n5_003", "g_n5_008")
        ),
        lesson(
            id = "g_n5_003", orderIndex = 3, level = JlptLevel.N5,
            name = "です / だ (Copula)", structure = "Noun / な-Adj + です / だ",
            formation = "Polite: です / ではありません / でした | Casual: だ / じゃない / だった",
            topic = "Copula",
            meaning = mt("to be (copula for nouns and na-adjectives)", "فعل الكينونة مع الأسماء والصفات な", "être (copule)", "sein (Kopula)", "ser/estar (cópula)", "是（名词/な形容词断定词）"),
            explanation = mt(
                "Attaches to nouns and na-adjectives to state identity or quality. です makes sentences polite (also used as a politeness marker after い-adjectives), while だ is plain/casual.",
                "يتصل بالأسماء وصفات な لتحديد الهوية أو الصفة. です للصيغة المهذبة، وだ للصيغة العادية.",
                "S'attache aux noms et adjectifs en -na. です est poli, だ familier.",
                "Steht hinter Nomen und na-Adjektiven: です höflich, だ neutral.",
                "Acompaña a sustantivos y adjetivos -na: です formal, だ casual.",
                "接在名词和な形容词后表示断定。です用于礼貌体，だ用于简体。"
            ),
            politeForm = "学生です / 学生ではありません", casualForm = "学生だ / 学生じゃない",
            positiveForm = "です / だ", negativeForm = "ではありません / じゃない",
            conjugations = listOf(
                conj("Non-past", "先生です", "先生だ"),
                conj("Negative", "先生ではありません / じゃありません", "先生じゃない"),
                conj("Past", "先生でした", "先生だった"),
                conj("Past Neg.", "先生ではありませんでした", "先生じゃなかった")
            ),
            examples = listOf(
                ex("これは私の傘です。", "これ[これ]は私[わたし]の傘[かさ]です。",
                    mt("This is my umbrella.", "هذه مظلتي.", "C'est mon parapluie.", "Das ist mein Regenschirm.", "Este es mi paraguas.", "这是我的伞。"),
                    "Kore wa watashi no kasa desu."),
                ex("昨日は日曜日だった。", "昨日[きのう]は日曜日[にちようび]だった。",
                    mt("Yesterday was Sunday.", "كان أمس يوم الأحد.", "Hier était dimanche.", "Gestern war Sonntag.", "Ayer fue domingo.", "昨天是星期天。"),
                    "Kinō wa nichiyōbi datta.")
            ),
            usageSituations = mt("Use です with strangers, teachers, and coworkers; use だ with close friends, diaries, and before quoting particles like と.", "استخدم です في المواقف الرسمية، وだ مع الأصدقاء والمذكرات وقبل と.", "です pour la politesse ; だ entre proches.", "です höflich, だ unter Freunden.", "です formal; だ entre amigos.", "正式场合用です，熟人及简体句用だ。"),
            commonMistakes = "Putting だ after an い-adjective (*高いだ is ungrammatical — say 高い or 高いです).",
            exceptions = "In polite questions, say ですか (never *だか in standard speech). In casual questions, omit だ and raise intonation: 学生？",
            similarPatterns = listOf("である", "でございます"),
            detailedComparison = "です and だ are register equivalents: です is polite non-past, だ is plain non-past. In academic/formal writing, である replaces だ.",
            memoryTip = "です = dressed up in a suit (polite). だ = casual t-shirt (plain).",
            exercise = exercise("「彼は医者（＿＿＿）。」丁寧な否定文を選んでください。",
                listOf("ではありません", "だないです", "でしたない", "くありません"), 0,
                mt("Polite negative of です is ではありません (or じゃありません).", "النفي المهذب لـ です هو ではありません.", "La négation polie est ではありません.", "Die höfliche Verneinung ist ではありません.", "La negación formal es ではありません.", "です的礼貌否定是ではありません。")),
            prerequisites = listOf("g_n5_001"),
            relatedIds = listOf("g_n5_004", "g_n5_013")
        ),
        lesson(
            id = "g_n5_004", orderIndex = 4, level = JlptLevel.N5,
            name = "これ・それ・あれ・どれ", structure = "こ / そ / あ / ど + れ (pronoun) or の + Noun",
            formation = "これ (near me) / それ (near you) / あれ (far from both) / どれ (which)",
            topic = "Demonstratives",
            meaning = mt("this, that, that over there, which (kosoado)", "هذا، ذلك، ذاك البعيد، أيّ واحد", "ceci, cela, là-bas, lequel", "dies, das, jenes, welches", "esto, eso, aquello, cuál", "这个、那个、那边的、哪个"),
            explanation = mt(
                "Japanese demonstratives follow the こ-そ-あ-ど grid: こ near speaker, そ near listener, あ far from both, ど question. 〜れ stands alone as a noun; 〜の modifies a noun (この本).",
                "تتبع أسماء الإشارة نظام こ-そ-あ-ど: こ قرب المتكلم، そ قرب المخاطب، あ بعيد عن كليهما، ど للسؤال. صيغة れ مستقلة، وの تتبعها اسم.",
                "Système こ-そ-あ-ど selon la distance par rapport aux interlocuteurs.",
                "System こ-そ-あ-ど nach Nähe zu Sprecher/Hörer.",
                "Sistema こ-そ-あ-ど según cercanía al hablante/oyente.",
                "こ近称、そ中称、あ远称、ど疑问。れ单用，の后接名词。"
            ),
            politeForm = "これはいくらですか。", casualForm = "これはいくら？",
            positiveForm = "これ / この + N", negativeForm = "これではない",
            conjugations = listOf(
                conj("Thing (standalone)", "これ・それ・あれ・どれ", "ここ・そこ・あそこ・どこ (place)"),
                conj("Modifier (+Noun)", "この・その・あの・どの + N", "こちら・そちら・あちら・どちら (polite dir.)")
            ),
            examples = listOf(
                ex("その辞書を貸してください。", "その辞書[じしょ]を貸[か]してください。",
                    mt("Please lend me that dictionary (near you).", "من فضلك أعرني ذلك القاموس القريب منك.", "Prête-moi ce dictionnaire.", "Leih mir bitte dieses Wörterbuch.", "Préstame ese diccionario.", "请借给我那本（你旁边的）词典。"),
                    "Sono jisho o kashite kudasai."),
                ex("あそこにある建物が駅です。", "あそこにある建物[たてもの]が駅[えき]です。",
                    mt("The building over there is the station.", "المبنى الموجود هناك هو المحطة.", "Le bâtiment là-bas est la gare.", "Das Gebäude dort drüben ist der Bahnhof.", "El edificio de allí es la estación.", "那边的建筑物是车站。"),
                    "Asoko ni aru tatemono ga eki desu.")
            ),
            usageSituations = mt("Pointing to physical objects, places, directions, or referring to ideas just mentioned (そ) or shared memories (あ).", "للإشارة إلى الأشياء والأماكن والاتجاهات أو الأفكار المذكورة.", "Désigner objets, lieux et idées.", "Auf Gegenstände und Orte zeigen.", "Señalar objetos y lugares.", "指示事物、地点、方向及上下文信息。"),
            commonMistakes = "Saying *これ本 instead of この本. Always use この/その/あの/どの before a noun.",
            exceptions = "For people, use この人/あの方 (never *これ/あれ for a person politely).",
            similarPatterns = listOf("ここ・そこ・あそこ", "こう・そう・ああ・どう"),
            detailedComparison = "Standalone これ/それ/あれ cannot be followed directly by a noun. Use この/その/あの + Noun. When referring to something the listener just said, use そ (それはいいですね).",
            memoryTip = "KO = Close to me, SO = near your SOul, A = Away from all, DO = DO you know which?",
            exercise = exercise("「（＿＿＿）かばんは田中さんのですか。」（名詞の前）",
                listOf("その", "それ", "そこ", "そう"), 0,
                mt("Before a noun (かばん), use その instead of それ.", "قبل الاسم نستخدم その وليس それ.", "Devant un nom, on utilise その.", "Vor einem Nomen steht その.", "Delante de un sustantivo se usa その.", "名词前必须使用连体词その。")),
            prerequisites = listOf("g_n5_003"),
            relatedIds = listOf("g_n5_009")
        ),
        lesson(
            id = "g_n5_005", orderIndex = 5, level = JlptLevel.N5,
            name = "を (Direct Object)", structure = "Noun + を + Transitive Verb",
            formation = "N + を (pronounced 'o')",
            topic = "Particles",
            meaning = mt("direct object marker (also path of motion)", "علامة المفعول به المباشر (أو مسار الحركة)", "complément d'objet direct / trajet", "Akkusativobjekt / Weg", "objeto directo / trayecto", "宾语助词 / 经过场所"),
            explanation = mt(
                "Marks the direct receiver of a transitive verb (食べる, 飲む, 読む). With motion verbs (歩く, 渡る, 出る), it marks the space passed through or departed from.",
                "تحدد المفعول به المباشر للأفعال المتعدية. ومع أفعال الحركة تدل على المكان الذي يُعبَر أو يُغادَر.",
                "Marque le COD ou l'espace traversé/quitté.",
                "Markiert das direkte Objekt oder den durchquerten Raum.",
                "Marca el objeto directo o el espacio atravesado.",
                "表示他动词的直接宾语，也可表示经过或离开的场所。"
            ),
            politeForm = "音楽を聴きます。", casualForm = "音楽を聴く。",
            positiveForm = "Nを V", negativeForm = "Nを Vない",
            conjugations = listOf(
                conj("Object", "水を飲みます", "水を飲む"),
                conj("Path / Departure", "橋を渡ります / 家を出ます", "公園を歩く")
            ),
            examples = listOf(
                ex("毎朝公園を散歩します。", "毎朝[まいあさ]公園[こうえん]を散歩[さんぽ]します。",
                    mt("I take a walk through the park every morning.", "أتمشى في الحديقة كل صباح.", "Je me promène dans le parc chaque matin.", "Ich spaziere jeden Morgen durch den Park.", "Paseo por el parque cada mañana.", "我每天早上在公园散步。"),
                    "Maiasa kōen o sanpo shimasu."),
                ex("昼ごはんにラーメンを食べました。", "昼[ひる]ごはんにラーメンを食[た]べました。",
                    mt("I ate ramen for lunch.", "أكلت الرامن على الغداء.", "J'ai mangé des ramen à midi.", "Ich habe mittags Ramen gegessen.", "Comí ramen en el almuerzo.", "午饭吃了拉面。"),
                    "Hirugohan ni rāmen o tabemashita.")
            ),
            usageSituations = mt("Used with all transitive action verbs and leaving/crossing verbs like 出る, 降りる, 渡る.", "مع الأفعال المتعدية وأفعال المغادرة والعبور.", "Verbes transitifs et de passage.", "Transitive Verben und Durchqueren.", "Verbos transitivos y de tránsito.", "他动词及离开、通过类动词。"),
            commonMistakes = "Using *で with 散歩する/歩く/渡る when focusing on the path (公園を歩く is natural).",
            exceptions = "In negative/contrastive sentences, を is often replaced by は (肉は食べません) or も (水も飲まない).",
            similarPatterns = listOf("が", "で"),
            detailedComparison = "を marks the noun directly acted upon or traversed. For stationary actions inside a place (read at the library), use で, not を.",
            memoryTip = "Pronounce を as 'o' — the 'O'bject marker!",
            exercise = exercise("「電車（＿＿＿）降りました。」（出発点）",
                listOf("を", "に", "へ", "と"), 0,
                mt("Verbs of leaving/getting off (出る, 降りる) take を for the departure point.", "أفعال النزول والمغادرة تأخذ を.", "Les verbes de sortie prennent を.", "Verben des Verlassens nutzen を.", "Salir/bajar usa を.", "离开、下车类动词用を。")),
            prerequisites = listOf("g_n5_001"),
            relatedIds = listOf("g_n5_006")
        ),
        lesson(
            id = "g_n5_006", orderIndex = 6, level = JlptLevel.N5,
            name = "に・で・へ (Location, Time & Direction)", structure = "N + に / N + で / N + へ",
            formation = "に (time/target/existence) | で (action place/means) | へ (direction)",
            topic = "Particles",
            meaning = mt("at/in/to/by — time, location, direction, and means", "في / إلى / بواسطة (الزمان والمكان والاتجاه والأداة)", "à / dans / vers / par", "in / an / nach / mit", "en / a / hacia / con", "在/到/向/用（时间、地点、方向、工具）"),
            explanation = mt(
                "に marks specific times (7時に), existence location (駅にいる), destination, and recipients. で marks the place where an action happens (カフェで食べる) and means/tools (電車で行く). へ emphasizes direction toward a goal.",
                "に للوقت المحدد وموقع الوجود والوجهة والمستلم. で لمكان وقوع الفعل والوسيلة. へ للاتجاه نحو هدف.",
                "に : temps précis, existence, destination. で : lieu d'action, moyen. へ : direction.",
                "に: Zeit, Existenzort, Ziel. で: Handlungsort, Mittel. へ: Richtung.",
                "に: tiempo, existencia, destino. で: lugar de acción, medio. へ: dirección.",
                "に表时间点、存在地、目的地；で表动作地点与手段；へ强调方向。"
            ),
            politeForm = "図書館で勉強します。 / 東京へ行きます。", casualForm = "図書館で勉強する。",
            positiveForm = "Nに / Nで / Nへ", negativeForm = "Nには / Nでは",
            conjugations = listOf(
                conj("Time (specific)", "七時に起きます", "七時に起きる"),
                conj("Action place", "レストランで食べます", "レストランで食べる"),
                conj("Direction/Goal", "日本へ／に行きます", "日本へ／に行く")
            ),
            examples = listOf(
                ex("バスで学校に行きます。", "バスで学校[がっこう]に行[い]きます。",
                    mt("I go to school by bus.", "أذهب إلى المدرسة بالحافلة.", "Je vais à l'école en bus.", "Ich fahre mit dem Bus zur Schule.", "Voy a la escuela en autobús.", "我乘公交车去学校。"),
                    "Basu de gakkō ni ikimasu."),
                ex("日曜日に友達と映画館で映画を見ました。", "日曜日[にちようび]に友達[ともだち]と映画館[えいがかん]で映画[えいが]を見[み]ました。",
                    mt("On Sunday I watched a movie with a friend at the cinema.", "شاهدت فيلماً مع صديق في السينما يوم الأحد.", "Dimanche, j'ai vu un film au cinéma.", "Am Sonntag sah ich im Kino einen Film.", "El domingo vi una película en el cine.", "星期天我和朋友在电影院看了电影。"),
                    "Nichiyōbi ni tomodachi to eigakan de eiga o mimashita.")
            ),
            usageSituations = mt("Every time expression with numbers/days uses に; relative words like 今日, 明日, 毎日 do NOT take に.", "التعبيرات الزمنية الرقمية وأيام الأسبوع تأخذ に؛ أما 今日 و明日 و毎日 فلا تأخذها.", "Pas de に après 今日, 明日, 毎日.", "Kein に nach 今日, 明日, 毎日.", "Sin に tras 今日, 明日, 毎日.", "今日、明日、毎日等相对时间词后不加に。"),
            commonMistakes = "Saying *家でいます instead of 家にいます, or *今日に行きます instead of 今日行きます.",
            exceptions = "With 行く/来る/帰る, both に and へ are correct; へ (pronounced 'e') sounds slightly more directional/softer.",
            similarPatterns = listOf("から", "まで"),
            detailedComparison = "Existence (いる/ある) & stationary attachment (住む, 座る) → に. Dynamic action taking place somewhere (食べる, 働く, 勉強する) → で.",
            memoryTip = "に = pin on a map (point/time/target). で = stage where action plays out (or tool you use).",
            exercise = exercise("「母は今、キッチン（＿＿＿）料理を作っています。」",
                listOf("で", "に", "へ", "を"), 0,
                mt("Cooking is an active event performed inside the kitchen, so use で.", "الطبخ نشاط ديناميكي يحدث في المطبخ لذا نستخدم で.", "Cuisiner est une action → で.", "Kochen ist eine Handlung → で.", "Cocinar es una acción → で.", "做饭是动态动作，地点助词用で。")),
            prerequisites = listOf("g_n5_001"),
            relatedIds = listOf("g_n5_005", "g_n5_009")
        ),
        lesson(
            id = "g_n5_007", orderIndex = 7, level = JlptLevel.N5,
            name = "の・と・や・も (Connecting Nouns)", structure = "N1 + の/と/や + N2 / N + も",
            formation = "の (possession/mod) | と (and, complete) | や (and, non-exhaustive) | も (also)",
            topic = "Particles",
            meaning = mt("of/'s, and (all), and (such as), also/too", "الانتماء/الملكية، و(كاملة)، و(أمثلة)، أيضاً", "de, et (exhaustif), et (exemples), aussi", "von, und, und z.B., auch", "de, y (todo), y (ejemplos), también", "的、和（全部）、和……等、也"),
            explanation = mt(
                "の links two nouns (possessive, origin, topic). と lists every item or marks 'with' a person. や gives partial examples (often paired with など). も replaces は/が/を to mean 'also' or 'neither' with negatives.",
                "の تربط اسمين (الملكية أو الوصف). と للعطف الكامل أو بمعنى (مع). や للأمثلة غير الحصرية. も تحل محل は/が/を بمعنى (أيضاً).",
                "の lie deux noms ; と énumère tout ; や donne des exemples ; も signifie aussi.",
                "の verbindet Nomen, と zählt alles auf, や nennt Beispiele, も bedeutet auch.",
                "の une sustantivos; と lista todo; や da ejemplos; も significa también.",
                "の连接名词；と全列举/与某人；や部分列举；も表示“也”。"
            ),
            politeForm = "私も日本語の本を買います。", casualForm = "私も日本語の本を買う。",
            positiveForm = "N1のN2 / N1とN2 / Nも", negativeForm = "Nも 〜ない (neither/none)",
            conjugations = listOf(
                conj("Possession", "私の携帯", "日本の車"),
                conj("Exhaustive vs partial", "ペンとノート (both)", "ペンやノートなど (etc.)")
            ),
            examples = listOf(
                ex("机の上にペンやノートなどがあります。", "机[つくえ]の上[うえ]にペンやノートなどがあります。",
                    mt("There are pens, notebooks, etc. on the desk.", "توجد أقلام ودفاتر وغيرها على المكتب.", "Il y a des stylos, des cahiers, etc. sur le bureau.", "Auf dem Tisch liegen Stifte, Hefte usw.", "Hay bolígrafos, cuadernos, etc. en el escritorio.", "桌子上有钢笔、笔记本等东西。"),
                    "Tsukue no ue ni pen ya nōto nado ga arimasu."),
                ex("姉も英語が話せます。", "姉[あね]も英語[えいご]が話[はな]せます。",
                    mt("My older sister can also speak English.", "أختي الكبرى تتحدث الإنجليزية أيضاً.", "Ma sœur aînée parle aussi anglais.", "Meine ältere Schwester spricht auch Englisch.", "Mi hermana mayor también habla inglés.", "我姐姐也会说英语。"),
                    "Ane mo Eigo ga hanasemasu.")
            ),
            usageSituations = mt("Essential for noun phrases, shopping lists, grouping companions (友達と), and agreeing ('me too' = 私も).", "أساسية لعبارات الأسماء وقوائم المشتريات وموافقة الآخرين.", "Listes, possession et accord.", "Listen, Besitz und Zustimmung.", "Listas, posesión y acuerdo.", "修饰名词、列举、同伴、表达“也”。"),
            commonMistakes = "Stacking *はも or *をも (drop は/が/を and use only も). Note にも and でも DO stack!",
            exceptions = "In N1 + の + N2, the main head noun is always on the RIGHT (日本語の先生 = Japanese teacher).",
            similarPatterns = listOf("とか", "か (or)"),
            detailedComparison = "と = complete closed list (A and B, that's all). や = open example list (A, B, and things like that). とか is the casual equivalent of や.",
            memoryTip = "と = 'Total list'. や = 'Yawn, etc...'. も = 'More / me too!'",
            exercise = exercise("「スーパーでりんご（＿＿＿）バナナなどを買いました。」",
                listOf("や", "を", "に", "へ"), 0,
                mt("Because など signals an incomplete list of examples, use や.", "لأن など تدل على أمثلة غير حصرية نستخدم や.", "Avec など, on utilise や.", "Zusammen mit など nutzt man や.", "Con など se usa や.", "与など搭配表示举例时使用や。")),
            prerequisites = listOf("g_n5_002"),
            relatedIds = listOf("g_n5_006")
        ),
        lesson(
            id = "g_n5_008", orderIndex = 8, level = JlptLevel.N5,
            name = "か & Question Words", structure = "Sentence + か / 何・誰・どこ・いつ・どう・なぜ",
            formation = "Polite: 〜ですか / 〜ますか | Casual: rising intonation or 〜の",
            topic = "Questions",
            meaning = mt("forming yes/no and WH questions", "تكوين الأسئلة (هل؟ / ماذا؟ / من؟ / أين؟ / متى؟)", "former des questions", "Fragen bilden", "formar preguntas", "疑问助词か与疑问词"),
            explanation = mt(
                "Adding か to the end of a polite sentence turns it into a question without changing word order. Question words (何, 誰, どこ, いつ, どうして) stay right where the answer would go.",
                "إضافة か في نهاية الجملة المهذبة تحوّلها إلى سؤال دون تغيير الترتيب. أدوات الاستفهام تبقى في مكان الإجابة تماماً.",
                "か en fin de phrase forme une question sans inverser l'ordre des mots.",
                "か am Satzende macht den Satz ohne Umstellung zur Frage.",
                "か al final convierte la frase en pregunta sin cambiar el orden.",
                "句末加か即可构成疑问句，无需倒装语序。"
            ),
            politeForm = "お名前は何ですか。", casualForm = "名前は何？",
            positiveForm = "〜ますか / 〜ですか", negativeForm = "〜ませんか",
            conjugations = listOf(
                conj("Yes/No", "行きますか", "行く？"),
                conj("WH-word", "どこに行きますか", "どこに行く？")
            ),
            examples = listOf(
                ex("誕生日はいつですか。", "誕生日[たんじょうび]はいつですか。",
                    mt("When is your birthday?", "متى عيد ميلادك؟", "C'est quand ton anniversaire ?", "Wann hast du Geburtstag?", "¿Cuándo es tu cumpleaños?", "你的生日是什么时候？"),
                    "Tanjōbi wa itsu desu ka."),
                ex("駅はどちらですか。", "駅[えき]はどちらですか。",
                    mt("Which way is the station? (polite)", "في أي اتجاه تقع المحطة؟", "De quel côté est la gare ?", "In welcher Richtung ist der Bahnhof?", "¿Por dónde queda la estación?", "请问车站在哪边？"),
                    "Eki wa dochira desu ka.")
            ),
            usageSituations = mt("Use か in polite speech and writing (period 。 is traditional, though ？ is common casually).", "استخدم か في الكلام المهذب والكتابة الرسمية.", "Questions polies et informelles.", "Höfliche und lockere Fragen.", "Preguntas formales e informales.", "日常及正式提问。"),
            commonMistakes = "Saying *あなたは誰ですか。 — ask politely using お名前は何ですか instead of 誰.",
            exceptions = "In polite Japanese, か serves as the question mark; avoid saying *〜だか in casual questions.",
            similarPatterns = listOf("の (casual question)", "でしょうか"),
            detailedComparison = "何 is read なん before t/d/n sounds and counters (なんですか, なんじ), and なに before particles like を/が/も (なにを食べますか).",
            memoryTip = "Keep the exact sentence order — just swap the answer slot with the question word and put か at the tail!",
            exercise = exercise("「今、（＿＿＿）時ですか。」",
                listOf("何", "誰", "どこ", "いつ"), 0,
                mt("What time is it? → 何時 (なんじ) ですか。", "كم الساعة؟ = 何時ですか.", "Quelle heure est-il ? = 何時.", "Wie spät ist es? = 何時.", "¿Qué hora es? = 何時.", "几点了？＝何時ですか。")),
            prerequisites = listOf("g_n5_003"),
            relatedIds = listOf("g_n5_004")
        ),
        lesson(
            id = "g_n5_009", orderIndex = 9, level = JlptLevel.N5,
            name = "います / あります (Existence)", structure = "Place に + Subject が + います / あります",
            formation = "Animate (people/animals): います / いる | Inanimate (things/plants): あります / ある",
            topic = "Existence",
            meaning = mt("there is / there are; to exist; to have", "يوجد / هناك / يملك", "il y a / exister / avoir", "es gibt / existieren / haben", "hay / existir / tener", "有 / 存在"),
            explanation = mt(
                "Japanese splits existence by animacy: います for living creatures that move on their own (people, pets), あります for objects, plants, places, and abstract events.",
                "تُقسّم اليابانية الوجود إلى: います للكائنات الحية المتحركة (إنسان/حيوان)، وあります للجمادات والنباتات والأماكن والأحداث.",
                "います pour les êtres animés, あります pour les objets, plantes et événements.",
                "います für Lebewesen, あります für Dinge, Pflanzen und Ereignisse.",
                "います para seres animados; あります para objetos, plantas y eventos.",
                "います用于人、动物等有生命体；あります用于物体、植物、事件。"
            ),
            politeForm = "猫がいます。 / 鍵があります。", casualForm = "猫がいる。 / 鍵がある。",
            positiveForm = "います / あります", negativeForm = "いません / ありません",
            conjugations = listOf(
                conj("Animate", "います / いません", "いる / いない"),
                conj("Inanimate", "あります / ありません", "ある / ない")
            ),
            examples = listOf(
                ex("部屋に犬が二匹います。", "部屋[へや]に犬[いぬ]が二匹[にひき]います。",
                    mt("There are two dogs in the room.", "يوجد كلبان في الغرفة.", "Il y a deux chiens dans la pièce.", "Im Zimmer sind zwei Hunde.", "Hay dos perros en la habitación.", "房间里有两只狗。"),
                    "Heya ni inu ga nihiki imasu."),
                ex("明日、会議があります。", "明日[あした]、会議[かいぎ]があります。",
                    mt("There is a meeting tomorrow.", "يوجد اجتماع غداً.", "Il y a une réunion demain.", "Morgen gibt es ein Meeting.", "Mañana hay una reunión.", "明天有会议。"),
                    "Ashita, kaigi ga arimasu.")
            ),
            usageSituations = mt("Describing locations, family members (兄が二人います), schedules/events, and possession.", "وصف الأماكن وأفراد الأسرة والمواعيد والممتلكات.", "Lieux, famille, événements.", "Orte, Familie, Termine.", "Lugares, familia, citas.", "描述位置、家人、日程及拥有。"),
            commonMistakes = "Using *あります for family members or pets, or *います for plants/trees.",
            exceptions = "The plain negative of ある is ない (NOT *あらない).",
            similarPatterns = listOf("〜ている", "〜てある"),
            detailedComparison = "Two word orders work: (1) Location に X が あります = 'There is X at Location'. (2) X は Location に あります = 'As for X, it is at Location'.",
            memoryTip = "いる = I'm aLive! ある = A Rock / An object.",
            exercise = exercise("「庭に大きな木が（＿＿＿）。」",
                listOf("あります", "います", "です", "します"), 0,
                mt("Plants and trees do not move autonomously, so Japanese uses あります.", "الأشجار والنباتات تأخذ あります.", "Les arbres prennent あります.", "Bäume nutzen あります.", "Los árboles usan あります.", "植物、树木使用あります。")),
            prerequisites = listOf("g_n5_002", "g_n5_006"),
            relatedIds = listOf("g_n5_015")
        ),
        lesson(
            id = "g_n5_010", orderIndex = 10, level = JlptLevel.N5,
            name = "ます-form vs Dictionary Form", structure = "Polite (〜ます) ↔ Plain (〜う/る)",
            formation = "Polite: 〜ます / 〜ません / 〜ました / 〜ませんでした",
            topic = "Verbs",
            meaning = mt("polite speech vs. plain dictionary form", "صيغة الفعل المهذبة مقابل صيغة القاموس", "forme polie vs forme dictionnaire", "Höflichkeitsform vs. Wörterbuchform", "forma educada vs forma diccionario", "ます礼貌体与辞书形（简体）"),
            explanation = mt(
                "Every Japanese verb has a dictionary form (used in dictionaries, casual speech, and before many grammar patterns) and a ます-form (polite everyday conversation).",
                "لكل فعل ياباني صيغة قاموس (تُستخدم في القواميس والحديث العادي وقبل قواعد عديدة) وصيغة ます (للحديث المهذب).",
                "Chaque verbe a une forme dictionnaire (neutre/familière) et une forme en ます (polie).",
                "Jedes Verb hat eine Wörterbuchform und eine höfliche ます-Form.",
                "Cada verbo tiene forma diccionario (casual) y forma ます (educada).",
                "每个动词都有辞书形（简体/接续）和ます形（礼貌体）。"
            ),
            politeForm = "食べます / 飲みます", casualForm = "食べる / 飲む",
            positiveForm = "〜ます / dict.", negativeForm = "〜ません / 〜ない",
            conjugations = listOf(
                conj("Non-past", "行きます", "行く"),
                conj("Negative", "行きません", "行かない"),
                conj("Past", "行きました", "行った"),
                conj("Past Neg.", "行きませんでした", "行かなかった")
            ),
            examples = listOf(
                ex("毎朝七時に起きます。", "毎朝[まいあさ]七時[しちじ]に起[お]きます。",
                    mt("I wake up at 7 every morning.", "أستيقظ الساعة السابعة كل صباح.", "Je me lève à 7h chaque matin.", "Ich stehe jeden Morgen um 7 Uhr auf.", "Me levanto a las 7 cada mañana.", "我每天早上七点起床。"),
                    "Maiasa shichiji ni okimasu."),
                ex("よく日本語の映画を見る。", "よく日本語[にほんご]の映画[えいが]を見[み]る。",
                    mt("I often watch Japanese movies. (casual)", "أشاهد الأفلام اليابانية كثيراً.", "Je regarde souvent des films japonais.", "Ich schaue oft japanische Filme.", "A menudo veo películas japonesas.", "我经常看日本电影。"),
                    "Yoku Nihongo no eiga o miru.")
            ),
            usageSituations = mt("Polite ます covers daily adult conversation; dictionary form is essential for casual talk and building N4–N1 grammar.", "صيغة ます للمحادثة اليومية المهذبة؛ وصيغة القاموس لبناء قواعد N4–N1.", "ます pour la politesse ; dictionnaire pour la grammaire.", "ます höflich; Wörterbuchform für Grammatik.", "ます formal; diccionario para gramática.", "礼貌场合用ます，朋友间及语法接续用辞书形。"),
            commonMistakes = "Forgetting that Japanese non-past covers BOTH present habits and future actions (明日行きます = I will go tomorrow).",
            exceptions = "No separate future tense exists — context/time words distinguish habitual vs. future.",
            similarPatterns = listOf("です / だ"),
            detailedComparison = "ます carries politeness only at the END of a main sentence. Inside clauses (e.g., before とき, から, と思う), switch back to plain/dictionary form.",
            memoryTip = "Dictionary form is the raw ingredient; ます-form is the politely plated dish.",
            exercise = exercise("「毎日スポーツを（＿＿＿）。」（丁寧形）",
                listOf("します", "するます", "しる", "せます"), 0,
                mt("The polite ます-form of the irregular verb する is します.", "صيغة ます من الفعل الشاذ する هي します.", "La forme polie de する est します.", "Die höfliche Form von する ist します.", "La forma educada de する es します.", "不规则动词する的ます形是します。")),
            prerequisites = listOf("g_n5_001"),
            relatedIds = listOf("g_n5_011")
        ),
        lesson(
            id = "g_n5_011", orderIndex = 11, level = JlptLevel.N5,
            name = "Verb Groups (Godan, Ichidan, Irregular)", structure = "Group 1 (う-verbs) · Group 2 (る-verbs) · Group 3 (する/くる)",
            formation = "Ichidan: ends in -iru/-eru (drop る) | Godan: shift u-row vowel | Irregular: する, 来る",
            topic = "Verbs",
            meaning = mt("the three Japanese verb conjugation groups", "مجموعات تصريف الأفعال اليابانية الثلاث", "les trois groupes de verbes japonais", "die drei japanischen Verbgruppen", "los tres grupos de verbos japoneses", "日语动词三大分类（一类/二类/三类）"),
            explanation = mt(
                "Knowing a verb's group unlocks ALL conjugations. Group 2 (Ichidan) always ends in -iru/-eru and simply drops る. Group 1 (Godan) shifts its final kana across あ/い/う/え/お. Group 3 has only する (do) and 来る (come).",
                "معرفة مجموعة الفعل هي مفتاح كل التصريفات: المجموعة 2 (إيتشيدان) تُحذف منها る فقط. المجموعة 1 (غودان) يتغير آخر مقطع صوتي فيها. المجموعة 3 فعلان فقط: する و来る.",
                "Connaître le groupe d'un verbe permet toutes les conjugaisons.",
                "Die Verbgruppe bestimmt alle Konjugationen.",
                "Conocer el grupo verbal desbloquea todas las conjugaciones.",
                "掌握动词分组是学好所有变形（ない/て/た/可能/被动）的前提。"
            ),
            politeForm = "書きます(G1) / 食べます(G2) / 来ます(G3)", casualForm = "書く / 食べる / 来る",
            positiveForm = "dict.", negativeForm = "G1:-anai / G2:-nai / G3:しない・こない",
            conjugations = listOf(
                conj("Group 1 (Godan)", "書きます (kaku)", "書く → 書か / 書き / 書け"),
                conj("Group 2 (Ichidan)", "食べます (taberu)", "食べる → 食べ"),
                conj("Group 3 (Irregular)", "します / 来ます", "する / 来る(くる)")
            ),
            examples = listOf(
                ex("毎日漢字を書きますが、ときどき忘れます。", "毎日[まいにち]漢字[かんじ]を書[か]きますが、ときどき忘[わす]れます。",
                    mt("I write kanji every day, but sometimes I forget.", "أكتب الكانجي يومياً لكنني أنسى أحياناً.", "J'écris des kanji tous les jours mais j'oublie parfois.", "Ich schreibe täglich Kanji, vergesse aber manchmal welche.", "Escribo kanji cada día, pero a veces olvido.", "我每天写汉字，但有时会忘。"),
                    "Mainichi kanji o kakimasu ga, tokidoki wasuremasu."),
                ex("友達が家に遊びに来ます。", "友達[ともだち]が家[いえ]に遊[あそ]びに来[き]ます。",
                    mt("A friend is coming over to my house to hang out.", "سيأتي صديق إلى منزلي للزيارة.", "Un ami vient chez moi.", "Ein Freund kommt zu mir zu Besuch.", "Un amigo viene a mi casa.", "朋友来我家玩。"),
                    "Tomodachi ga ie ni asobi ni kimasu.")
            ),
            usageSituations = mt("Prerequisite for ない-form, て-form, た-form, potential, passive, and causative.", "شرط أساسي لتعلم صيغ ない وて وた والمبني للمجهول والسببي.", "Prérequis pour toutes les conjugaisons.", "Voraussetzung für alle Formen.", "Requisito para todas las formas.", "后续所有动词变形的核心前提。"),
            commonMistakes = "Assuming every -iru/-eru verb is Ichidan! 帰る (かえる), 走る (はしる), 知る (しる), 入る (はいる), 切る (きる) are tricky Group 1 Godan verbs.",
            exceptions = "Common deceptive Godan verbs: 帰る→帰ります, 走る→走ります, 入る→入ります, 知る→知ります, 切る→切ります.",
            similarPatterns = listOf("ます-form", "ない-form", "て-form"),
            detailedComparison = "Always memorize deceptive Godan verbs (帰る, 入る, 知る, 走る, 切る, しゃべる, 要る) together with their ます-form so you never mis-conjugate them.",
            memoryTip = "Group 2 = drop る (easy!). Group 1 = 5-vowel ladder (Godan = 5 steps!). Group 3 = just 2 VIP irregulars.",
            exercise = exercise("次のうち、五段動詞（グループ1）の例外はどれですか。",
                listOf("帰る（かえる）", "食べる（たべる）", "見る（みる）", "寝る（ねる）"), 0,
                mt("帰る ends in -eru but is Group 1 (帰ります / 帰らない / 帰って).", "帰る ينتهي بـ eru لكنه من المجموعة 1 (帰ります).", "帰る est un verbe du groupe 1.", "帰る ist Gruppe 1 (Godan).", "帰る es del grupo 1.", "帰る虽以-eru结尾，但属于一类（五段）动词。")),
            prerequisites = listOf("g_n5_010"),
            relatedIds = listOf("g_n5_014", "g_n5_015", "g_n5_016")
        ),
        lesson(
            id = "g_n5_012", orderIndex = 12, level = JlptLevel.N5,
            name = "い-Adjectives", structure = "Adj-い + Noun / Adj-い (です)",
            formation = "Neg: 〜くない | Past: 〜かった | Past Neg: 〜くなかった | Adv: 〜く",
            topic = "Adjectives",
            meaning = mt("true adjectives ending in い (conjugate directly)", "الصفات المنتهية بـ い (تُصرّف مباشرة)", "adjectifs en -i", "i-Adjektive", "adjetivos en -i", "い形容词"),
            explanation = mt(
                "い-adjectives attach directly before nouns and conjugate their final い for tense and negation—no だ is ever needed.",
                "صفات い تأتي مباشرة قبل الاسم وتُصرّف بنفسها للزمن والنفي دون الحاجة إلى だ.",
                "Les adjectifs en -i se conjuguent directement sans だ.",
                "i-Adjektive konjugieren direkt ohne だ.",
                "Los adjetivos -i se conjugan directamente sin だ.",
                "い形容词可直接修饰名词并自行完成否定和过去变形。"
            ),
            politeForm = "高いです / 高くないです", casualForm = "高い / 高くない",
            positiveForm = "〜い", negativeForm = "〜くない / 〜くありません",
            conjugations = listOf(
                conj("Non-past", "大きいです", "大きい"),
                conj("Negative", "大きくないです / 大きくありません", "大きくない"),
                conj("Past", "大きかったです", "大きかった"),
                conj("Past Neg.", "大きくなかったです", "大きくなかった")
            ),
            examples = listOf(
                ex("昨日はあまり寒くなかったです。", "昨日[きのう]はあまり寒[さむ]くなかったです。",
                    mt("Yesterday was not very cold.", "لم يكن أمس بارداً جداً.", "Hier il ne faisait pas très froid.", "Gestern war es nicht sehr kalt.", "Ayer no hizo mucho frío.", "昨天不太冷。"),
                    "Kinō wa amari samukunakatta desu."),
                ex("この店は安くて美味しいです。", "この店[みせ]は安[やす]くて美味[おい]しいです。",
                    mt("This shop is cheap and delicious.", "هذا المطعم رخيص ولذيذ.", "Ce restaurant est bon marché et délicieux.", "Dieser Laden ist günstig und lecker.", "Este local es barato y delicioso.", "这家店又便宜又好吃。"),
                    "Kono mise wa yasukute oishii desu.")
            ),
            usageSituations = mt("Describing qualities, weather, feelings, tastes, prices, and sizes.", "وصف الخصائص والطقس والمشاعر والمذاق والأسعار.", "Décrire qualités, météo, goûts.", "Eigenschaften, Wetter, Gefühle.", "Describir cualidades y clima.", "描述属性、天气、感受、味道。"),
            commonMistakes = "Saying *いいくない instead of よくない, or *高いじゃありません instead of 高くないです.",
            exceptions = "いい (good) ALWAYS conjugates from よ-: いい → よくない → よかった → よくなかった → よくて.",
            similarPatterns = listOf("な-adjectives", "〜たい"),
            detailedComparison = "Connect multiple い-adjectives with 〜くて (安くて美味しい). Never use *高いだ.",
            memoryTip = "い-adjectives do their own heavy lifting: swap い → くない (not) / かった (was).",
            exercise = exercise("「この映画はあまり（＿＿＿）。」（いい・過去否定）",
                listOf("よくなかったです", "いいくなかったです", "いいじゃなかった", "よかったです"), 0,
                mt("いい always conjugates using the stem よ- → よくなかったです.", "いい يُصرّف دائماً من الجذر よ ← よくなかったです.", "いい devient よくなかった.", "いい wird zu よくなかった.", "いい cambia a よくなかった.", "いい的过去否定必须用よくなかった。")),
            prerequisites = listOf("g_n5_003"),
            relatedIds = listOf("g_n5_013", "g_n5_021")
        ),
        lesson(
            id = "g_n5_013", orderIndex = 13, level = JlptLevel.N5,
            name = "な-Adjectives", structure = "Adj-な + Noun / Adj + です・だ",
            formation = "Before N: 〜な | Predicate: 〜です / 〜だ / 〜じゃない / 〜だった",
            topic = "Adjectives",
            meaning = mt("adjectival nouns requiring な before a noun", "صفات な (تحتاج な قبل الاسم وتُصرّف كالأسماء)", "adjectifs en -na", "na-Adjektive", "adjetivos en -na", "な形容词（形容动词）"),
            explanation = mt(
                "な-adjectives behave like nouns in conjugation (using です/だ/じゃない/だった), and take な when directly modifying a noun (静かな町).",
                "صفات な تُصرّف مثل الأسماء (باستخدام です/だ)، وتأخذ な عند مجيئها قبل الاسم مباشرة.",
                "Se conjuguent comme des noms et prennent な devant un nom.",
                "Werden wie Nomen konjugiert; vor Nomen steht な.",
                "Se conjugan como sustantivos y llevan な delante de un nombre.",
                "谓语变形同名词，修饰名词时必须加な。"
            ),
            politeForm = "静かです / 静かではありません", casualForm = "静かだ / 静かじゃない",
            positiveForm = "〜な + N / 〜だ", negativeForm = "〜じゃない / 〜ではない",
            conjugations = listOf(
                conj("Non-past", "便利です", "便利だ"),
                conj("Negative", "便利ではありません / じゃないです", "便利じゃない"),
                conj("Past", "便利でした", "便利だった"),
                conj("Chaining", "静かできれいです", "静かできれいだ")
            ),
            examples = listOf(
                ex("京都は静かできれいな町です。", "京都[きょうと]は静[しず]かできれいな町[まち]です。",
                    mt("Kyoto is a quiet and beautiful city.", "كيوتو مدينة هادئة وجميلة.", "Kyoto est une ville calme et belle.", "Kyoto ist eine ruhige und schöne Stadt.", "Kioto es una ciudad tranquila y bonita.", "京都是一座安静又美丽的城市。"),
                    "Kyōto wa shizuka de kirei na machi desu."),
                ex("私は魚が苦手じゃありません。", "私[わたし]は魚[さかな]が苦手[にがて]じゃありません。",
                    mt("I'm not bad with (disliking of) fish.", "لا أكره السمك.", "Je ne suis pas fâché avec le poisson.", "Ich habe kein Problem mit Fisch.", "No me disgusta el pescado.", "我并不讨厌鱼。"),
                    "Watashi wa sakana ga nigate ja arimasen.")
            ),
            usageSituations = mt("Includes favorites/dislikes (好き, 嫌い, 上手, 下手) and many loan/kanji descriptors (便利, 大切, 有名).", "تشمل كلمات الإعجاب والمهارة والعديد من الصفات المركبة.", "Inclut 好き, 嫌い, 便利, 有名.", "Umfasst 好き, 嫌い, 便利, 有名.", "Incluye 好き, 嫌い, 便利, 有名.", "包括好き、嫌い、便利、有名等高频词。"),
            commonMistakes = "Misclassifying きれい (pretty), 有名 (famous), 嫌い (dislike) as い-adjectives! They are な-adjectives.",
            exceptions = "きれい, 有名, 嫌い, 得意 end in the sound 'i' but are な-adjectives (きれいな花, NOT *きれいくない).",
            similarPatterns = listOf("い-adjectives", "〜で (te-form)"),
            detailedComparison = "To chain na-adjectives, use で (静かで便利). To make adverbs, add に (静かに歩く), whereas い-adjectives use く (早く歩く).",
            memoryTip = "きれい (pretty), ゆうめい (famous), きらい (dislike) — the 'imposter い' squad are actually な!",
            exercise = exercise("「ここはとても（＿＿＿）公園ですね。」",
                listOf("きれいな", "きれい", "きれいなく", "きれいかった"), 0,
                mt("きれい is a な-adjective, so it takes な before a noun.", "きれい صفة な وتحتاج な قبل الاسم.", "きれい est un adjectif en -na.", "きれい ist ein na-Adjektiv.", "きれい es adjetivo -na.", "きれい是な形容词，修饰名词加な。")),
            prerequisites = listOf("g_n5_003", "g_n5_012"),
            relatedIds = listOf("g_n5_002")
        ),
        lesson(
            id = "g_n5_014", orderIndex = 14, level = JlptLevel.N5,
            name = "ない-form (Plain Negative)", structure = "G1: u→a+ない | G2: る→ない | G3: しない・こない",
            formation = "書く→書かない | 買う→買わない | 食べる→食べない | する→しない | 来る→こない | ある→ない",
            topic = "Conjugation",
            meaning = mt("plain negative verb form (base for many patterns)", "صيغة النفي العادية للفعل (أساس لقواعد كثيرة)", "forme négative neutre", "einfache Verneinungsform", "forma negativa plana", "动词ない形（简体否定/变形基础）"),
            explanation = mt(
                "Used for casual negative statements and as the stem for vital grammar like 〜ないでください, 〜なければいけない, and 〜なくてもいい. Notice verbs ending in う become わ (NOT あ!).",
                "تُستخدم للنفي العادي وكأساس لقواعد مثل 〜ないでください و〜なければならない. الأفعال المنتهية بـ う تتحول إلى わ.",
                "Base des formes d'obligation, d'absence de besoin et de demande négative.",
                "Basis für Pflicht, Erlaubnis und negative Bitten.",
                "Base de obligación, permiso y peticiones negativas.",
                "简体否定，同时也是ないでください、なければならない等语法的接续基础。"
            ),
            politeForm = "食べません / 飲みません", casualForm = "食べない / 飲まない",
            positiveForm = "dict. form", negativeForm = "〜ない / 〜なかった (past neg.)",
            conjugations = listOf(
                conj("Godan (-u → -wanai)", "買いません", "買わない"),
                conj("Godan (general)", "飲みません", "飲まない"),
                conj("Ichidan", "食べません", "食べない"),
                conj("Irregular", "しません / 来ません", "しない / こない")
            ),
            examples = listOf(
                ex("今日はテレビを見ない。", "今日[きょう]はテレビを見[み]ない。",
                    mt("I'm not going to watch TV today.", "لن أشاهد التلفاز اليوم.", "Je ne regarde pas la télé aujourd'hui.", "Heute schaue ich kein Fernsehen.", "Hoy no voy a ver la tele.", "我今天不看电视。"),
                    "Kyō wa terebi o minai."),
                ex("明日は雨が降らないと思う。", "明日[あした]は雨[あめ]が降[ふ]らないと思[おも]う。",
                    mt("I think it won't rain tomorrow.", "أعتقد أنها لن تمطر غداً.", "Je pense qu'il ne pleuvra pas demain.", "Ich glaube, morgen regnet es nicht.", "Creo que mañana no lloverá.", "我觉得明天不会下雨。"),
                    "Ashita wa ame ga furanai to omou.")
            ),
            usageSituations = mt("Casual conversation, subordinate clauses, quoting thoughts, and negative obligation patterns.", "المحادثة العادية والجمل الفرعية وصيغ الإلزام والنفي.", "Conversation familière et grammaire dérivée.", "Alltagssprache und abgeleitete Formen.", "Charla informal y estructuras derivadas.", "简体对话、从句、以及否定系列语法。"),
            commonMistakes = "Writing *買あない instead of 買わない, or *あらない instead of ない for ある.",
            exceptions = "ある → ない (past: なかった); verbs ending in う (買う, 会う, 言う) take わ (買わない, 会わない, 言わない).",
            similarPatterns = listOf("〜ないでください", "〜なければならない", "〜なくてもいい"),
            detailedComparison = "Once in ない-form, it conjugates exactly like an い-adjective: ない → なかった (past), なくて (connecting).",
            memoryTip = "Ending in う? Say WA! (買わない). And ある simply vanishes into ない.",
            exercise = exercise("「会う」の正しいない形を選んでください。",
                listOf("会わない", "会あない", "会えない", "会いない"), 0,
                mt("Godan verbs ending in う shift to わ before ない: 会う → 会わない.", "الأفعال المنتهية بـ う تتحول إلى わ قبل ない.", "Les verbes en う passent à わ devant ない.", "Verben auf う werden zu わ + ない.", "Los verbos en う cambian a わ + ない.", "う结尾的五段动词否定变わ＋ない。")),
            prerequisites = listOf("g_n5_011"),
            relatedIds = listOf("g_n5_020", "g_n5_021")
        ),
        lesson(
            id = "g_n5_015", orderIndex = 15, level = JlptLevel.N5,
            name = "て-form (Connecting Form)", structure = "G1 sound change | G2: る→て | G3: して・きて",
            formation = "う・つ・る→って | む・ぶ・ぬ→んで | く→いて | ぐ→いで | す→して | 行く→行って",
            topic = "Conjugation",
            meaning = mt("versatile connecting form for sequences, requests & aspect", "صيغة الوصل متعددة الاستخدامات للأفعال المتتالية والطلبات والاستمرارية", "forme en -te (connexion, demande, aspect)", "te-Form (Verbindung, Bitte, Aspekt)", "forma -te (conexión, peticiones, aspecto)", "动词て形（连接、请求、进行体基础）"),
            explanation = mt(
                "The single most important verb conjugation in Japanese. It chains actions chronologically ('do A, then B'), and powers dozens of core structures: ている, てください, てもいい, てはいけない, てみる, ておく, てしまう.",
                "أهم تصريف فعلي في اليابانية؛ يربط الأفعال بالتتابع الزمني ويُبنى عليه عشرات القواعد الأساسية مثل ている وてください وてもいい.",
                "La conjugaison la plus essentielle : enchaîne les actions et fonde des dizaines de structures.",
                "Die wichtigste Verbform für Ketten, Bitten und viele Strukturen.",
                "La conjugación más clave para encadenar acciones y construir estructuras.",
                "日语最重要的动词变形，用于连接动作及构成ている、てください等核心句型。"
            ),
            politeForm = "食べて帰ります", casualForm = "食べて帰る",
            positiveForm = "〜て / 〜で", negativeForm = "〜なくて / 〜ないで",
            conjugations = listOf(
                conj("う/つ/る → って", "買います→買って", "待つ→待って / 撮る→撮って"),
                conj("む/ぶ/ぬ → んで", "飲みます→飲んで", "遊ぶ→遊んで / 死ぬ→死んで"),
                conj("く/ぐ → いて/いで", "書きます→書いて", "泳ぐ→泳いで (exc: 行く→行って)"),
                conj("す → して / G2 / G3", "話します→話して", "食べる→食べて / する→して / 来る→きて")
            ),
            examples = listOf(
                ex("朝シャワーを浴びて、朝ごはんを食べます。", "朝[あさ]シャワーを浴[あ]びて、朝[あさ]ごはんを食[た]べます。",
                    mt("I take a shower in the morning and then eat breakfast.", "أستحم صباحاً ثم أتناول الفطور.", "Je prends une douche puis je déjeune.", "Morgens dusche ich und frühstücke dann.", "Me ducho por la mañana y luego desayuno.", "早上洗完澡，然后吃早饭。"),
                    "Asa shawā o abite, asagohan o tabemasu."),
                ex("窓を開けて、部屋を換気しましょう。", "窓[まど]を開[あ]けて、部屋[へや]を換気[かんき]しましょう。",
                    mt("Let's open the window and air out the room.", "لنفتح النافذة ونهوّي الغرفة.", "Ouvrons la fenêtre pour aérer.", "Öffnen wir das Fenster zum Lüften.", "Abramos la ventana para ventilar.", "我们打开窗户通通风吧。"),
                    "Mado o akete, heya o kanki shimashō.")
            ),
            usageSituations = mt("Sequence of actions, giving reasons/means, and unlocking the entire て-form grammar family.", "تسلسل الأفعال وبناء عائلة قواعد て الكاملة.", "Enchaîner des actions et fonder la famille -te.", "Handlungsketten und te-Familie.", "Secuencias y familia -te.", "动作先后、原因手段及全部て形句型。"),
            commonMistakes = "Saying *行いて instead of 行って (行く is the famous single exception to く→いて).",
            exceptions = "行く → 行って (NOT *行いて). Also note 問う/乞う (literary) use 問うて.",
            similarPatterns = listOf("〜ている", "〜てください", "〜てもいい"),
            detailedComparison = "て itself carries NO tense — the final verb in the sentence controls past/present/polite for the whole chain.",
            memoryTip = "Sing the te-form song: 'U-Tsu-Ru → TTE, Mu-Bu-Nu → NDE, Ku → ITE, Gu → IDE, Su → SHITE, Iku → ITTE!'",
            exercise = exercise("「泳ぐ（およぐ）」の正しいて形を選んでください。",
                listOf("泳いで", "泳いて", "泳んで", "泳って"), 0,
                mt("Verbs ending in ぐ keep the voicing and become 〜いで: 泳ぐ → 泳いで.", "الأفعال المنتهية بـ ぐ تصبح いで.", "ぐ devient いで.", "ぐ wird zu いで.", "ぐ cambia a いで.", "ぐ结尾变いで。")),
            prerequisites = listOf("g_n5_011"),
            relatedIds = listOf("g_n5_016", "g_n5_017", "g_n5_018", "g_n5_019", "g_n5_020")
        ),
        lesson(
            id = "g_n5_016", orderIndex = 16, level = JlptLevel.N5,
            name = "た-form (Plain Past)", structure = "Same rule as て-form, swap て→た / で→だ",
            formation = "って→った | んで→んだ | いて→いた | いで→いだ | して→した | 行く→行った",
            topic = "Conjugation",
            meaning = mt("plain past tense verb form", "صيغة الماضي العادي للفعل", "forme passée neutre", "einfache Vergangenheitsform", "forma pasada plana", "动词た形（简体过去式）"),
            explanation = mt(
                "Matches the て-form 100% — just replace て with た and で with だ. Used for casual past sentences and as the stem for たことがある, たら, たあとで, たほうがいい.",
                "تتطابق مع صيغة て تماماً — استبدل て بـ た وで بـ だ. وهي أساس قواعد مثل たことがある وたら وたあとで.",
                "Identique à la forme -te avec た/だ.",
                "Identisch zur te-Form mit た/だ.",
                "Idéntica a la forma -te cambiando a た/だ.",
                "与て形规则完全一致，仅把て/で换成た/だ。"
            ),
            politeForm = "食べました / 行きました", casualForm = "食べた / 行った",
            positiveForm = "〜た / 〜だ", negativeForm = "〜なかった",
            conjugations = listOf(
                conj("Group 1", "飲みました", "飲んだ"),
                conj("Group 2", "見ました", "見た"),
                conj("Exception 行く", "行きました", "行った"),
                conj("Group 3", "しました / 来ました", "した / きた")
            ),
            examples = listOf(
                ex("昨日、新しい靴を買った。", "昨日[きのう]、新[あたら]しい靴[くつ]を買[か]った。",
                    mt("I bought new shoes yesterday.", "اشتريت حذاءً جديداً أمس.", "J'ai acheté des chaussures hier.", "Gestern habe ich neue Schuhe gekauft.", "Ayer compré zapatos nuevos.", "昨天买了新鞋。"),
                    "Kinō, atarashii kutsu o katta.")
            ),
            usageSituations = mt("Casual past talk, noun modification ('the book I read' = 読んだ本), and all た-form grammar.", "الماضي العادي ووصف الأسماء وقواعد た.", "Passé familier et modificateurs.", "Alltagsvergangenheit.", "Pasado casual y modificadores.", "简体过去、修饰名词及た形句型。"),
            commonMistakes = "Forgetting voicing on んだ / いだ (say 読んだ, NOT *読んた).",
            exceptions = "Same single exception as て-form: 行く → 行った.",
            similarPatterns = listOf("〜たことがある", "〜たら", "〜たあとで"),
            detailedComparison = "In Japanese, た-form before a noun (食べたケーキ = the cake I ate) is how you create relative clauses — no 'which/that' word needed.",
            memoryTip = "Know て-form? You already know た-form! Just change 'e' to 'a'.",
            exercise = exercise("「飲む（のむ）」の正しいた形を選んでください。",
                listOf("飲んだ", "飲んた", "飲った", "飲いた"), 0,
                mt("む → んで → んだ (voiced だ!).", "む تتحول إلى んだ.", "む donne んだ.", "む wird zu んだ.", "む pasa a んだ.", "む结尾变形为んだ。")),
            prerequisites = listOf("g_n5_015"),
            relatedIds = listOf("g_n5_024", "g_n4_005", "g_n4_006")
        ),
        lesson(
            id = "g_n5_017", orderIndex = 17, level = JlptLevel.N5,
            name = "〜ている (Ongoing / Resultant State)", structure = "V(て-form) + いる / います",
            formation = "V(て) + いる (colloq. 〜てる)",
            topic = "Aspect",
            meaning = mt("ongoing action or resultant persistent state", "فعل مستمر الآن أو حالة ناتجة قائمة", "action en cours ou état résultant", "laufende Handlung oder Zustand", "acción continua o estado resultante", "正在进行 / 状态持续"),
            explanation = mt(
                "With action verbs (食べる, 勉強する), it means 'is doing right now'. With instant-change verbs (結婚する, 知る, 着る, 開く), it means the resulting state continues ('is married', 'knows', 'is wearing', 'is open').",
                "مع أفعال الحركة يدل على الاستمرار الآن، ومع أفعال التغير اللحظي يدل على حالة قائمة مستمرة (متزوج، يعرف، يرتدي، مفتوح).",
                "Action continue ou état résultant persistant.",
                "Verlaufsform oder anhaltender Ergebniszustand.",
                "Acción en curso o estado resultante.",
                "持续动词表进行，瞬间动词表结果状态。"
            ),
            politeForm = "食べています", casualForm = "食べている (食べてる)",
            positiveForm = "〜ている / 〜ています", negativeForm = "〜ていない / 〜ていません",
            conjugations = listOf(
                conj("Non-past", "聞いています", "聞いている"),
                conj("Negative", "聞いていません", "聞いていない"),
                conj("Past", "聞いていました", "聞いていた"),
                conj("Past Neg.", "聞いていませんでした", "聞いていなかった")
            ),
            examples = listOf(
                ex("今、音楽を聴いています。", "今[いま]、音楽[おんがく]を聴[き]いています。",
                    mt("I am listening to music right now.", "أستمع إلى الموسيقى الآن.", "J'écoute de la musique.", "Ich höre gerade Musik.", "Estoy escuchando música.", "我现在正在听音乐。"),
                    "Ima, ongaku o kiite imasu."),
                ex("窓が開いています。", "窓[まど]が開[あ]いています。",
                    mt("The window is open (resultant state).", "النافذة مفتوحة.", "La fenêtre est ouverte.", "Das Fenster steht offen.", "La ventana está abierta.", "窗户开着。"),
                    "Mado ga aite imasu.")
            ),
            usageSituations = mt("Current actions, habits/jobs (東京に住んでいます), and persistent states (知っている).", "الأفعال الجارية والمهن والعادات والحالات الدائمة.", "Actions présentes, métiers, états.", "Gegenwart, Berufe, Zustände.", "Acciones actuales, rutinas, estados.", "进行动作、职业居住、持续状态。"),
            commonMistakes = "Saying *知ります for 'I know' or *知っていません for 'I don't know'.",
            exceptions = "Negative of 知っている is 知らない / 知りません (NOT *知っていない).",
            similarPatterns = listOf("〜てある", "〜ておく"),
            detailedComparison = "住む (live), 持つ (have/hold), 着る (wear) require 〜ている to describe your ongoing state.",
            memoryTip = "Movie (action happening) vs. Snapshot (state left behind).",
            timelineNote = "Action: [=== NOW ===]   |   State: [change ●] ----> NOW",
            exercise = exercise("「田中さんを知っていますか。」— 「いいえ、（＿＿＿）。」",
                listOf("知りません", "知っていません", "知りました", "知っています"), 0,
                mt("The natural negative of 知っている is 知りません / 知らない.", "النفي الطبيعي لـ 知っている هو 知りません.", "La négation naturelle est 知りません.", "Die korrekte Verneinung ist 知りません.", "La negación natural es 知りません.", "知っている的自然否定是知りません。")),
            prerequisites = listOf("g_n5_015", "g_n5_009"),
            relatedIds = listOf("g_n4_004", "g_n4_002")
        ),
        lesson(
            id = "g_n5_018", orderIndex = 18, level = JlptLevel.N5,
            name = "〜てください (Polite Request)", structure = "V(て-form) + ください",
            formation = "V(て) + ください | Neg: V(ない) + でください",
            topic = "Requests",
            meaning = mt("please do (polite request)", "من فضلك افعل", "veuillez faire (demande polie)", "bitte tun Sie", "por favor haga", "请做某事"),
            explanation = mt(
                "Turns any action verb into a polite request or instruction. Pair with ちょっと or すみませんが to soften when asking strangers for favors.",
                "تحوّل أي فعل إلى طلب مهذب أو إرشاد. تُلطَّف باستخدام ちょっと أو すみませんが عند الطلب من الغرباء.",
                "Formule polie pour demander un service ou donner une instruction.",
                "Höfliche Bitte oder Anweisung.",
                "Petición o instrucción educada.",
                "用于礼貌请求或指示对方做某事。"
            ),
            politeForm = "ゆっくり話してください。", casualForm = "ゆっくり話して。",
            positiveForm = "〜てください", negativeForm = "〜ないでください",
            conjugations = listOf(
                conj("Positive", "書いてください", "書いて"),
                conj("Negative", "書かないでください", "書かないで")
            ),
            examples = listOf(
                ex("もう一度ゆっくり言ってください。", "もう一回[いっかい]ゆっくり言[い]ってください。",
                    mt("Please say that one more time slowly.", "من فضلك قل ذلك مرة أخرى ببطء.", "Répétez lentement s'il vous plaît.", "Bitte sagen Sie das noch einmal langsam.", "Por favor, dígalo otra vez despacio.", "请再慢慢说一遍。"),
                    "Mō ikkai yukkuri itte kudasai."),
                ex("ここに名前を書いてください。", "ここに名前[なまえ]を書[か]いてください。",
                    mt("Please write your name here.", "من فضلك اكتب اسمك هنا.", "Écrivez votre nom ici.", "Schreiben Sie hier Ihren Namen.", "Escriba su nombre aquí.", "请在这里写上您的名字。"),
                    "Koko ni namae o kaite kudasai.")
            ),
            usageSituations = mt("Classrooms, signs, polite favors, recipes, and customer guidance.", "الفصول الدراسية والإرشادات والطلبات اليومية.", "Cours, panneaux, demandes.", "Unterricht, Schilder, Bitten.", "Clases, letreros, favores.", "课堂指示、标牌及日常请求。"),
            commonMistakes = "Using 〜てください directly to superiors for favors — use 〜ていただけますか instead.",
            exceptions = "With くれる, casual requests simply drop ください (ちょっと待って!).",
            similarPatterns = listOf("〜ないでください", "〜てくれますか"),
            detailedComparison = "〜てください asks directly ('please do'). In formal business Japanese, prefer 〜ていただけますか / 〜ていただけませんか.",
            memoryTip = "ください comes from 下さる ('condescend to give me') — literally 'give me the favor of doing X'.",
            exercise = exercise("「電気を（＿＿＿）ください。」（つける）",
                listOf("つけて", "つけって", "つけで", "つけり"), 0,
                mt("つける is Ichidan (Group 2), so drop る and add てください.", "つける من المجموعة 2 ← つけてください.", "つける est du groupe 2 → つけて.", "つける ist Gruppe 2 → つけて.", "つける es grupo 2 → つけて.", "つける是二类动词，变形为つけて。")),
            prerequisites = listOf("g_n5_015"),
            relatedIds = listOf("g_n5_019", "g_n5_020")
        ),
        lesson(
            id = "g_n5_019", orderIndex = 19, level = JlptLevel.N5,
            name = "〜てもいい (Permission)", structure = "V(て-form) + もいい(です)",
            formation = "V(て) + もいい / い-adj(くて) + もいい / N・な-adj(で) + もいい",
            topic = "Permission",
            meaning = mt("may; it is okay to do", "يُسمح بـ / لا بأس أن", "il est permis de; pouvoir", "dürfen; es ist okay zu", "se puede; está bien si", "可以……；没关系"),
            explanation = mt(
                "Asks for or grants permission. In casual speech, も is often dropped (座っていい？).",
                "تُستخدم لطلب الإذن أو منحه. وفي الحديث العادي قد يُحذف الحرف も.",
                "Demande ou accorde une permission.",
                "Erfragt oder gewährt Erlaubnis.",
                "Pide o concede permiso.",
                "用于征求许可或表示允许。"
            ),
            politeForm = "写真を撮ってもいいですか。", casualForm = "写真撮ってもいい？",
            positiveForm = "〜てもいい", negativeForm = "〜なくてもいい (don't have to)",
            conjugations = listOf(
                conj("Ask", "入ってもいいですか", "入ってもいい？"),
                conj("Grant", "ええ、入ってもいいですよ", "うん、いいよ")
            ),
            examples = listOf(
                ex("ここに座ってもいいですか。", "ここに座[すわ]ってもいいですか。",
                    mt("May I sit here?", "هل يمكنني الجلوس هنا؟", "Puis-je m'asseoir ici ?", "Darf ich hier sitzen?", "¿Puedo sentarme aquí?", "我可以坐这里吗？"),
                    "Koko ni suwatte mo ii desu ka.")
            ),
            usageSituations = mt("Asking permission at offices, museums, friends' homes, and shops.", "طلب الإذن في المكاتب والمتاحف والمنازل.", "Demander la permission.", "Um Erlaubnis fragen.", "Pedir permiso.", "询问或给予许可。"),
            commonMistakes = "Remember the opposite (prohibition) is 〜てはいけない, NOT 〜てよくない.",
            exceptions = "Can formalize with 〜てもよろしいでしょうか or 〜てもかまいません.",
            similarPatterns = listOf("〜てはいけない", "〜なくてもいい"),
            detailedComparison = "〜てもいい = okay to do. 〜なくてもいい = okay NOT to do (optional). 〜てはいけない = forbidden.",
            memoryTip = "Literal: 'Even if (ても) you do it, it's good (いい)!'",
            exercise = exercise("「鉛筆で（＿＿＿）もいいですか。」（書く）",
                listOf("書いて", "書きて", "書って", "書いで"), 0,
                mt("書く → 書いて + もいいですか.", "書く تصبح 書いて.", "書く → 書いて.", "書く → 書いて.", "書く → 書いて.", "書く的て形是書いて。")),
            prerequisites = listOf("g_n5_015"),
            relatedIds = listOf("g_n5_020", "g_n5_021")
        ),
        lesson(
            id = "g_n5_020", orderIndex = 20, level = JlptLevel.N5,
            name = "〜てはいけない (Prohibition)", structure = "V(て-form) + はいけない / だめ",
            formation = "V(て) + はいけない (casual: 〜ちゃいけない / 〜てはだめ)",
            topic = "Prohibition",
            meaning = mt("must not; may not (prohibition)", "يُمنع / لا يجب أن", "il est interdit de; ne pas devoir", "nicht dürfen", "no se debe; está prohibido", "不可以；禁止"),
            explanation = mt(
                "States rules, bans, or strong advice against an action. In everyday speech, 〜ては contracts to 〜ちゃ (食べちゃだめ！) and 〜では to 〜じゃ.",
                "تُعبّر عن القواعد والممنوعات أو التحذير القوي. في الكلام اليومي تندمج ては إلى ちゃ وでは إلى じゃ.",
                "Exprime une interdiction ou une règle stricte.",
                "Drückt ein Verbot aus.",
                "Expresa prohibición o regla estricta.",
                "表示规定、禁止或严厉劝阻。"
            ),
            politeForm = "ここでタバコを吸ってはいけません。", casualForm = "ここで吸っちゃだめだよ。",
            positiveForm = "〜てはいけない", negativeForm = "〜てもいい",
            conjugations = listOf(
                conj("Rule", "入ってはいけません", "入っちゃだめ"),
                conj("Soft (for advice)", "無理をしてはいけません", "無理しちゃだめ")
            ),
            examples = listOf(
                ex("図書館の中で走ってはいけません。", "図書館[としょかん]の中[なか]で走[はし]ってはいけません。",
                    mt("You must not run inside the library.", "ممنوع الجري داخل المكتبة.", "Il est interdit de courir dans la bibliothèque.", "In der Bibliothek darf man nicht rennen.", "No se puede correr en la biblioteca.", "禁止在图书馆内奔跑。"),
                    "Toshokan no naka de hashitte wa ikemasen.")
            ),
            usageSituations = mt("Public signs, safety warnings, parenting, school/workplace rules.", "اللافتات العامة وتحذيرات السلامة والقوانين.", "Règlements, sécurité, avertissements.", "Regeln, Warnungen.", "Normas y advertencias.", "规则、禁令与警告。"),
            commonMistakes = "Using 〜ないでください (polite request) when stating a hard rule, or forgetting 〜は in writing.",
            exceptions = "In casual speech: ては→ちゃ, では→じゃ; だめ often replaces いけない.",
            similarPatterns = listOf("〜ないでください", "〜てはならない"),
            detailedComparison = "〜ないでください = 'Please don't'. 〜てはいけない = 'You must not (not allowed)'.",
            memoryTip = "Literal: 'Doing X won't go/fly (いけない)!'",
            exercise = exercise("「美術館で写真（＿＿＿）。」（撮る・禁止）",
                listOf("を撮ってはいけません", "を撮らなくてもいいです", "を撮ってもいいです", "が撮りました"), 0,
                mt("撮る is a Godan verb (る-ending exception): 撮ってはいけません.", "撮る من المجموعة 1 ← 撮ってはいけません.", "撮る → 撮ってはいけません.", "撮る → 撮ってはいけません.", "撮る → 撮ってはいけません.", "撮る是五段动词，て形为撮って。")),
            prerequisites = listOf("g_n5_019"),
            relatedIds = listOf("g_n5_021")
        ),
        lesson(
            id = "g_n5_021", orderIndex = 21, level = JlptLevel.N5,
            name = "〜なければならない (Must / Have to)", structure = "V(ない-stem) + なければならない / なくてはいけない",
            formation = "V(ない) → 〜なければ + ならない / いけない (casual: 〜なきゃ / 〜ないと)",
            topic = "Obligation",
            meaning = mt("must; have to do", "يجب أن / لا بد أن", "devoir; falloir", "müssen", "tener que; deber", "必须；不得不"),
            explanation = mt(
                "Formed as a double negative: 'if I don't do X, it won't work'. 〜ならない sounds slightly more general/objective; 〜いけない sounds slightly more personal. Casual speakers shorten to 〜なきゃ.",
                "تُبنى بنفي مزدوج: (إن لم أفعل X فلن ينفع). 〜ならない أكثر عمومية وموضوعية، و〜いけない أكثر شخصية. وتُختصر عامياً إلى 〜なきゃ.",
                "Double négation signifiant « si je ne fais pas X, ça ne va pas ».",
                "Doppelte Verneinung für Pflicht und Notwendigkeit.",
                "Doble negación que expresa obligación.",
                "双重否定表达义务“必须做”。口语常缩略为なきゃ。"
            ),
            politeForm = "明日早く起きなければなりません。", casualForm = "明日早く起きなきゃ。",
            positiveForm = "〜なければならない", negativeForm = "〜なくてもいい (don't have to)",
            conjugations = listOf(
                conj("Objective", "行かなければなりません", "行かなければならない"),
                conj("Personal / Casual", "行かなくてはいけません", "行かなきゃ / 行かないと")
            ),
            examples = listOf(
                ex("レポートを金曜日までに提出しなければなりません。", "レポートを金曜日[きんようび]までに提出[ていしゅつ]しなければなりません。",
                    mt("I must submit the report by Friday.", "يجب أن أسلّم التقرير قبل يوم الجمعة.", "Je dois rendre le rapport d'ici vendredi.", "Ich muss den Bericht bis Freitag abgeben.", "Debo entregar el informe para el viernes.", "我必须在周五前提交报告。"),
                    "Repōto o kin'yōbi made ni teishutsu shinakereba narimasen.")
            ),
            usageSituations = mt("Deadlines, laws, medicine schedules, daily responsibilities.", "المواعيد النهائية والقوانين والمسؤوليات اليومية.", "Échéances, lois, responsabilités.", "Fristen, Regeln, Pflichten.", "Plazos y deberes.", "截止日期、法规与日常义务。"),
            commonMistakes = "Using 〜なければいい when you mean 'must' — that actually means 'it's fine if you don't'.",
            exceptions = "In everyday Tokyo speech, 〜なきゃ and 〜ないと (trailing off) are used far more than the full form.",
            similarPatterns = listOf("〜なくてもいい", "〜べきだ", "〜ざるを得ない"),
            detailedComparison = "Must do: 〜なければならない. Don't have to: 〜なくてもいい. Must NOT: 〜てはいけない.",
            memoryTip = "Literal: 'If NOT V, it will NOT become good' → therefore I MUST V!",
            exercise = exercise("「熱があるから、薬を（＿＿＿）。」（飲む・義務）",
                listOf("飲まなければなりません", "飲んでもいいです", "飲んではいけません", "飲まなくてもいいです"), 0,
                mt("飲む → 飲まない → 飲まなければなりません.", "飲む ← 飲まない ← 飲まなければなりません.", "飲む → 飲まなければなりません.", "飲む → 飲まなければなりません.", "飲む → 飲まなければなりません.", "飲む的义务形是飲まなければなりません。")),
            prerequisites = listOf("g_n5_014", "g_n5_020"),
            relatedIds = listOf("g_n5_022", "g_n3_016")
        ),
        lesson(
            id = "g_n5_022", orderIndex = 22, level = JlptLevel.N5,
            name = "〜たい (Want to Do)", structure = "V(ます-stem) + たい",
            formation = "V(ます-stem) + たい (conjugates like い-adjective)",
            topic = "Desire",
            meaning = mt("want to do (speaker's own desire)", "أريد أن أفعل", "avoir envie de faire", "etwas tun wollen", "querer hacer", "想做某事"),
            explanation = mt(
                "Expresses the speaker's personal desire (or asks the listener directly). Conjugates just like an い-adjective. For third persons, use 〜たがっている or 〜たいと言っている.",
                "يعبّر عن رغبة المتكلم الشخصية ويُصرّف كصفة い. للغائب نستخدم 〜たがっている.",
                "Exprime le désir du locuteur (se conjugue comme un adjectif en -i).",
                "Drückt den eigenen Wunsch aus (wie ein i-Adjektiv konjugiert).",
                "Expresa el deseo del hablante (como adjetivo -i).",
                "表达说话人自己的愿望，按い形容词变形。"
            ),
            politeForm = "行きたいです", casualForm = "行きたい",
            positiveForm = "〜たい", negativeForm = "〜たくない",
            conjugations = listOf(
                conj("Non-past", "行きたいです", "行きたい"),
                conj("Negative", "行きたくないです", "行きたくない"),
                conj("Past", "行きたかったです", "行きたかった")
            ),
            examples = listOf(
                ex("いつか京都に住みたいです。", "いつか京都[きょうと]に住[す]みたいです。",
                    mt("I want to live in Kyoto someday.", "أريد العيش في كيوتو يوماً ما.", "Je veux vivre à Kyoto un jour.", "Ich möchte eines Tages in Kyoto leben.", "Quiero vivir en Kioto algún día.", "我想有一天住在京都。"),
                    "Itsuka Kyōto ni sumitai desu.")
            ),
            usageSituations = mt("1st person statements and 2nd person questions only.", "للمتكلم أو سؤال المخاطب مباشرة فقط.", "1re personne ou questions directes.", "1. Person oder direkte Fragen.", "1ª persona o preguntas directas.", "多用于第一人称陈述或第二人称提问。"),
            commonMistakes = "Saying *彼は行きたいです instead of 彼は行きたがっています / 行きたいと言っています.",
            exceptions = "Both を and が can mark the object of 〜たい (寿司を食べたい / 寿司が食べたい).",
            similarPatterns = listOf("〜ほしい", "〜たがる"),
            detailedComparison = "〜たい attaches to VERBS (want to do X). 〜ほしい attaches to NOUNS (want X).",
            memoryTip = "Connect 'tie' — what you tie your heart to doing!",
            timelineNote = "Present desire ----> Future action",
            exercise = exercise("姉はフランスへ（＿＿＿）と言っています。",
                listOf("行きたい", "行くたい", "行きほしい", "行くほしい"), 0,
                mt("Inside direct quotes (〜と言っている), the speaker's 〜たい is preserved.", "داخل الاقتباس المباشر تبقى 〜たい كما هي.", "Dans une citation directe, 〜たい reste intact.", "In direkter Rede bleibt 〜たい erhalten.", "En cita directa se mantiene 〜たい.", "直接引语中保留说话人的〜たい。")),
            prerequisites = listOf("g_n5_010", "g_n5_012"),
            relatedIds = listOf("g_n5_023")
        ),
        lesson(
            id = "g_n5_023", orderIndex = 23, level = JlptLevel.N5,
            name = "〜ほしい (Want a Thing)", structure = "Noun + が + ほしい",
            formation = "N + が + ほしい (conjugates like い-adjective)",
            topic = "Desire",
            meaning = mt("to want (a noun / object)", "أريد (شيئاً / اسماً)", "vouloir (un objet)", "etwas haben wollen", "querer (algo)", "想要（某物）"),
            explanation = mt(
                "Used when wanting an object, time, or thing (marked with が). Like 〜たい, it expresses the speaker's own desire directly; for others, use ほしがっている.",
                "تُستخدم للرغبة في الأشياء أو الأسماء (مسبوقة بـ が). وتُستخدم للمتكلم مباشرة، وللغائب نستخدم ほしがっている.",
                "Exprime le désir d'un objet (marqué par が).",
                "Drückt den Wunsch nach einer Sache aus.",
                "Expresa deseo por un objeto.",
                "表示想要某个事物，对象用が标示。"
            ),
            politeForm = "新しいパソコンがほしいです。", casualForm = "新しいパソコンがほしい。",
            positiveForm = "〜がほしい", negativeForm = "〜ほしくない",
            conjugations = listOf(
                conj("Non-past", "時間がほしいです", "時間がほしい"),
                conj("Negative", "もうほしくないです", "ほしくない"),
                conj("Past", "ずっとほしかったです", "ほしかった")
            ),
            examples = listOf(
                ex("誕生日にカメラがほしいです。", "誕生日[たんじょうび]にカメラがほしいです。",
                    mt("I want a camera for my birthday.", "أريد كاميرا في عيد ميلادي.", "Je veux un appareil photo pour mon anniversaire.", "Ich wünsche mir eine Kamera zum Geburtstag.", "Quiero una cámara por mi cumpleaños.", "我生日想要一台相机。"),
                    "Tanjōbi ni kamera ga hoshii desu.")
            ),
            usageSituations = mt("Wish lists, shopping desires, expressing need for time/help.", "قوائم الأمنيات والتسوق وطلب الوقت.", "Listes de souhaits, achats.", "Wunschlisten, Einkaufen.", "Listas de deseos.", "表达购物愿望、需要时间等。"),
            commonMistakes = "Using *をほしい instead of がほしい, or *食べるほしい instead of 食べたい.",
            exceptions = "At N4+, V(て) + ほしい means 'I want someone else to do V'.",
            similarPatterns = listOf("〜たい", "〜てほしい"),
            detailedComparison = "Noun desire → がほしい. Verb desire → 〜たい. Wishing someone ELSE acts → 〜てほしい.",
            memoryTip = "HO-SHI = 'Hold a Shiny Item' (nouns only!).",
            exercise = exercise("「今、一番（＿＿＿）ものは何ですか。」",
                listOf("ほしい", "たい", "ほしいの", "たいたい"), 0,
                mt("When modifying a noun (もの) for 'something you want', use ほしい.", "لوصف شيء ترغب فيه نستخدم ほしい.", "Pour un objet désiré : ほしい.", "Für ein gewünschtes Ding: ほしい.", "Para algo que se desea: ほしい.", "修饰名词“想要的东西”用ほしい。")),
            prerequisites = listOf("g_n5_022"),
            relatedIds = listOf("g_n5_002")
        ),
        lesson(
            id = "g_n5_024", orderIndex = 24, level = JlptLevel.N5,
            name = "〜たことがある (Experience)", structure = "V(た-form) + ことがある",
            formation = "V(た) + ことがある / ことがありません",
            topic = "Experience",
            meaning = mt("have done before (life experience)", "سبق لي أن فعلت (تجربة سابقة)", "avoir déjà fait (expérience)", "schon einmal getan haben", "haber hecho alguna vez", "曾经做过……（经历）"),
            explanation = mt(
                "Describes whether you have EVER had an experience in your life. Notice ことがあります stays non-past even when talking about past memories!",
                "تصف ما إذا كنت قد مررت بتجربة معينة في حياتك. لاحظ أن ことがあります تبقى في صيغة المضارع.",
                "Indique si l'on a déjà vécu une expérience.",
                "Beschreibt Lebenserfahrung.",
                "Describe experiencias pasadas.",
                "表示是否有过某种经历，句尾ある保持非过去式。"
            ),
            politeForm = "日本に行ったことがあります。", casualForm = "日本に行ったことがある。",
            positiveForm = "〜たことがある", negativeForm = "〜たことがない",
            conjugations = listOf(
                conj("Positive", "食べたことがあります", "食べたことがある"),
                conj("Negative", "一度も食べたことがありません", "食べたことがない")
            ),
            examples = listOf(
                ex("富士山に登ったことがありますか。", "富士山[ふじさん]に登[のぼ]ったことがありますか。",
                    mt("Have you ever climbed Mt. Fuji?", "هل سبق لك أن تسلقت جبل فوجي؟", "Avez-vous déjà gravi le mont Fuji ?", "Haben Sie schon einmal den Fuji bestiegen?", "¿Alguna vez subiste al monte Fuji?", "你爬过富士山吗？"),
                    "Fujisan ni nobotta koto ga arimasu ka.")
            ),
            usageSituations = mt("Travel experiences, food tried, cultural activities, interviews.", "تجارب السفر والطعام والأنشطة والمقابلات.", "Voyages, expériences, entretiens.", "Reisen, Erfahrungen.", "Viajes y experiencias.", "旅行、饮食等人生经历。"),
            commonMistakes = "Putting ある in the past (*行ったことがありました) when simply asking 'have you ever?'.",
            exceptions = "With recent/specific single events (yesterday), just use simple past (昨日行きました), NOT たことがある.",
            similarPatterns = listOf("〜ることがある (sometimes)"),
            detailedComparison = "V(た) + ことがある = have experienced before. V(dictionary) + ことがある = sometimes happens.",
            memoryTip = "'I possess (ある) the thing/fact (こと) of having done V (た)!'",
            timelineNote = "[past event ●] .......... [NOW: experience held]",
            exercise = exercise("「納豆を（＿＿＿）ことがありますか。」（食べる）",
                listOf("食べた", "食べる", "食べている", "食べない"), 0,
                mt("Always attach た-form before ことがあります for experience.", "تسبق ことがあります دائماً صيغة た.", "On met toujours la forme -ta devant ことがある.", "Vor ことがある steht die ta-Form.", "Delante de ことがある va la forma -ta.", "表示经历时ことがある前接た形。")),
            prerequisites = listOf("g_n5_016", "g_n5_009"),
            relatedIds = listOf("g_n4_005", "g_n4_006")
        ),
        lesson(
            id = "g_n5_025", orderIndex = 25, level = JlptLevel.N5,
            name = "〜ましょう / 〜ませんか (Invitations)", structure = "V(ます-stem) + ましょう / ませんか",
            formation = "Let's: 〜ましょう | Won't you?: 〜ませんか | Offer: 〜ましょうか",
            topic = "Invitations",
            meaning = mt("let's do / won't you join me? / shall I?", "هيّا بنا / ألا تودّ أن...؟ / هل أساعدك؟", "faisons / voulez-vous / dois-je", "lass uns / möchten Sie / soll ich", "hagamos / ¿te gustaría? / ¿quieres que?", "……吧 / 要不要……？ / 我来……吧"),
            explanation = mt(
                "〜ませんか is the most polite way to invite someone (leaves room to decline). 〜ましょう enthusiastically proposes 'let's do it!' or accepts an invitation. 〜ましょうか offers help.",
                "〜ませんか ألطف طريقة لدعوة شخص. 〜ましょう للاقتراح الحماسي (هيا بنا) أو قبول الدعوة. و〜ましょうか لعرض المساعدة.",
                "ませんか invite poliment ; ましょう propose avec enthousiasme ; ましょうか propose son aide.",
                "ませんか lädt höflich ein; ましょう schlägt vor; ましょうか bietet Hilfe an.",
                "ませんか invita con cortesía; ましょう propone; ましょうか ofrece ayuda.",
                "ませんか礼貌邀请；ましょう提议“一起……吧”；ましょうか主动提出帮忙。"
            ),
            politeForm = "一緒に昼ごはんを食べませんか。", casualForm = "一緒に食べない？ / 食べよう！",
            positiveForm = "〜ましょう", negativeForm = "〜ませんか (polite invite)",
            conjugations = listOf(
                conj("Invite (polite)", "映画を見ませんか", "映画見ない？"),
                conj("Let's do", "映画を見ましょう", "映画見よう"),
                conj("Offer help", "手伝いましょうか", "手伝おうか")
            ),
            examples = listOf(
                ex("少し休みましょうか。", "少[すこ]し休[やす]みましょうか。",
                    mt("Shall we take a short break?", "هل نأخذ استراحة قصيرة؟", "Faisons une petite pause ?", "Machen wir eine kurze Pause?", "¿Tomamos un breve descanso?", "我们稍微休息一下吧？"),
                    "Sukoshi yasumimashō ka.")
            ),
            usageSituations = mt("Making plans, offering seats/help, accepting suggestions.", "الترتيب للخطط وعرض المساعدة وقبول الاقتراحات.", "Invitations et offres d'aide.", "Einladungen und Hilfsangebote.", "Invitaciones y ayuda.", "约见、提议、主动帮助。"),
            commonMistakes = "Using 〜ましょう when asking a stranger politely (sounds pushy; prefer 〜ませんか).",
            exceptions = "Reply to 〜ませんか with ええ、そうしましょう or いいですね (enthusiastic agreement).",
            similarPatterns = listOf("〜よう (volitional)"),
            detailedComparison = "〜ませんか = thoughtful question ('Would you like to...?'). 〜ましょう = energetic nudge ('Let's...!').",
            memoryTip = "ませんか = opens the door gently. ましょう = walks through together!",
            exercise = exercise("「週末、一緒にテニスを（＿＿＿）。」— 丁寧に誘う表現",
                listOf("しませんか", "しますか", "しましょう", "しました"), 0,
                mt("〜ませんか is the polite, considerate way to invite someone.", "〜ませんか هي صيغة الدعوة المهذبة.", "ませんか est la forme polie pour inviter.", "ませんか ist die höfliche Einladung.", "ませんか invita con cortesía.", "礼貌邀请他人使用ませんか。")),
            prerequisites = listOf("g_n5_010"),
            relatedIds = listOf("g_n4_011")
        ),
        lesson(
            id = "g_n5_026", orderIndex = 26, level = JlptLevel.N5,
            name = "から / ので (Because / Reason)", structure = "Clause + から / Plain(な) + ので",
            formation = "N・な-adj: だから / なので | V・い-adj: plain + から / ので",
            topic = "Conjunctions",
            meaning = mt("because; since; so", "لأن / بسبب / لذلك", "parce que; puisque", "weil; da", "porque; ya que", "因为；所以"),
            explanation = mt(
                "から presents a personal, subjective reason (fits well with commands, guesses, and requests). ので presents an objective, softened, polite reason (preferred for excuses and workplace explanations).",
                "から لسبب شخصي أو مباشر وتناسب الطلبات والأوامر. ので لسبب موضوعي وألطف وأكثر رسمية وتناسب الاعتذارات.",
                "から est subjectif et direct ; ので est objectif et plus poli.",
                "から ist subjektiv/direkt; ので objektiv und höflicher.",
                "から es subjetivo; ので más objetivo y cortés.",
                "から偏主观直接；ので偏客观委婉礼貌。"
            ),
            politeForm = "雨ですから / 雨なので、家にいます。", casualForm = "雨だから / 雨なので",
            positiveForm = "〜から / 〜ので", negativeForm = "〜ないから / 〜ないので",
            conjugations = listOf(
                conj("Noun / な-adj", "静かだから", "静かなので"),
                conj("Verb / い-adj", "忙しいから", "忙しいので")
            ),
            examples = listOf(
                ex("今日は暑いので、窓を開けました。", "今日[きょう]は暑[あつ]いので、窓[まど]を開[あ]けました。",
                    mt("Since it's hot today, I opened the window.", "بما أن اليوم حار، فتحت النافذة.", "Comme il fait chaud, j'ai ouvert la fenêtre.", "Da es heute heiß ist, habe ich das Fenster geöffnet.", "Como hoy hace calor, abrí la ventana.", "因为今天很热，所以我开了窗户。"),
                    "Kyō wa atsui node, mado o akemashita."),
                ex("時間がないから、急ぎましょう。", "時間[じかん]がないから、急[いそ]ぎましょう。",
                    mt("We don't have time, so let's hurry.", "ليس لدينا وقت لذا لنُسرع.", "Pas le temps, dépêchons-nous.", "Wir haben keine Zeit, beeilen wir uns.", "No hay tiempo, démonos prisa.", "没时间了，快点吧。"),
                    "Jikan ga nai kara, isogimashō.")
            ),
            usageSituations = mt("Explaining decisions, giving polite excuses (ので), urging action (から).", "تبرير القرارات والاعتذارات المهذبة والحث على الفعل.", "Justifications et excuses polies.", "Begründungen und Entschuldigungen.", "Razones y excusas.", "解释原因、礼貌致歉。"),
            commonMistakes = "Saying *雨だので instead of 雨なので — nouns and na-adjectives take な before ので!",
            exceptions = "Avoid pairing ので directly with blunt commands (〜しろ); use から for orders/requests.",
            similarPatterns = listOf("〜ため(に)", "〜おかげで"),
            detailedComparison = "から = 'because (my call / urgency)'. ので = 'as it happens that... (polite, natural consequence)'.",
            memoryTip = "Nouns love NA before NODE (雨なので).",
            exercise = exercise("「バスが遅れた（＿＿＿）、会議に間に合いませんでした。」（丁寧な理由）",
                listOf("ので", "でも", "けど", "のに"), 0,
                mt("ので gives a polite, objective cause-and-effect excuse.", "ので تمنح سبباً موضوعياً ومهذباً للاعتذار.", "ので exprime une cause polie et objective.", "ので liefert eine höfliche Begründung.", "ので da una razón educada.", "ので用于客观委婉地说明迟到原因。")),
            prerequisites = listOf("g_n5_003", "g_n5_010"),
            relatedIds = listOf("g_n3_008")
        ),
        lesson(
            id = "g_n5_027", orderIndex = 27, level = JlptLevel.N5,
            name = "より / いちばん (Comparisons)", structure = "A は B より Adj | Group の中で A が いちばん Adj",
            formation = "Comparative: A は B より〜 | Superlative: 〜の中で A がいちばん〜",
            topic = "Comparisons",
            meaning = mt("more than (comparative) & the most (superlative)", "أكثر من (المقارنة) والأكثر (التفضيل)", "plus que / le plus", "mehr als / am meisten", "más que / el más", "比……更…… / 最……"),
            explanation = mt(
                "Japanese adjectives don't add '-er' or '-est'. Attach より to the item you compare AGAINST ('than B'), and use いちばん for 'number one / the most' in a group.",
                "الصفات اليابانية لا تتغير للمقارنة. نضع より بعد المُقارَن به (من)، ونستخدم いちばん للأفضل أو الأكثر داخل مجموعة.",
                "Les adjectifs restent inchangés ; より = plus que, いちばん = le plus.",
                "より entspricht ‚als‘, いちばん bedeutet ‚am meisten‘.",
                "より = más que; いちばん = el más.",
                "日语形容词不变形，用より表示比较基准，いちばん表示最高级。"
            ),
            politeForm = "日本は韓国より大きいです。", casualForm = "日本は韓国より大きい。",
            positiveForm = "AはBより〜", negativeForm = "Bほど〜ない (not as ~ as)",
            conjugations = listOf(
                conj("Comparative", "電車はバスより早いです", "電車の方が早い"),
                conj("Superlative", "季節の中で春がいちばん好きです", "春がいちばん好き")
            ),
            examples = listOf(
                ex("果物の中で、りんごがいちばん好きです。", "果物[くだもの]の中[なか]で、りんごがいちばん好[す]きです。",
                    mt("Among fruits, I like apples the most.", "من بين الفواكه، أحب التفاح أكثر شيء.", "Parmi les fruits, je préfère la pomme.", "Unter den Früchten mag ich Äpfel am liebsten.", "Entre las frutas, prefiero la manzana.", "在水果中，我最喜欢苹果。"),
                    "Kudamono no naka de, ringo ga ichiban suki desu."),
                ex("今日は昨日より涼しいですね。", "今日[きょう]は昨日[きのう]より涼[すず]しいですね。",
                    mt("Today is cooler than yesterday, isn't it?", "اليوم أبرد من أمس، أليس كذلك؟", "Il fait plus frais qu'hier.", "Heute ist es kühler als gestern.", "Hoy hace más fresco que ayer.", "今天比昨天凉快呢。"),
                    "Kyō wa kinō yori suzushii desu ne.")
            ),
            usageSituations = mt("Comparing prices, speeds, weather, tastes, and ranking favorites.", "مقارنة الأسعار والسرعة والطقس والتفضيلات.", "Comparer prix, météo et goûts.", "Vergleichen und Bewerten.", "Comparar y elegir favoritos.", "比较价格、速度、天气及表达最爱。"),
            commonMistakes = "Saying *A は B が好きです without より/のほうが when comparing two things.",
            exceptions = "With two options (AとBとどちらが), answer with Aのほうが〜です.",
            similarPatterns = listOf("〜のほうが", "〜ほど〜ない"),
            detailedComparison = "A は B より 大きい = A is bigger than B. B のほうが 小さい = B is the smaller one (of the two).",
            memoryTip = "いちばん literally means 'Number 1' (一番)!",
            exercise = exercise("「東京は大阪（＿＿＿）人口が多いです。」",
                listOf("より", "ほど", "まで", "から"), 0,
                mt("より marks the baseline 'than Osaka'.", "より تحدد الطرف المقارَن به (من أوساكا).", "より marque la référence de comparaison.", "より markiert den Vergleichspartner.", "より indica el término comparado.", "表示“比大阪……”使用より。")),
            prerequisites = listOf("g_n5_012", "g_n5_013"),
            relatedIds = listOf("g_n5_007")
        ),
        lesson(
            id = "g_n5_028", orderIndex = 28, level = JlptLevel.N5,
            name = "〜と思う (I Think That)", structure = "Plain clause + と思う / と思います",
            formation = "V/い-adj (plain) + と思う | N/な-adj + だと思う",
            topic = "Quotation",
            meaning = mt("to think / believe that", "أعتقد أن / أظن أن", "penser que", "denken / glauben, dass", "pensar / creer que", "我认为……；觉得……"),
            explanation = mt(
                "Uses the quoting particle と after a PLAIN clause (never です/ます!). For nouns and na-adjectives, don't forget だ before と (雨だと思う). For third-person thoughts, use 〜と思っている.",
                "تستخدم حرف الاقتباس と بعد الجملة العادية (وليس です/ます). مع الأسماء وصفات な أضف だ قبل と.",
                "Utilise la particule と après une proposition neutre (avec だ pour noms/na).",
                "Mit と nach dem einfachen Satz (だ bei Nomen/na-Adjektiven).",
                "Usa と tras forma plana (con だ para sustantivos/na).",
                "简体句＋と思う。名词和な形容词后必须加だ再接と。"
            ),
            politeForm = "明日晴れると思います。", casualForm = "明日晴れると思う。",
            positiveForm = "〜と思う", negativeForm = "〜ないと思う (I think it won't)",
            conjugations = listOf(
                conj("Verb / い-adj", "おいしいと思います", "おいしいと思う"),
                conj("Noun / な-adj", "便利だと思います", "便利だと思う"),
                conj("Third person", "彼は来ると思っています", "彼は来ると思ってる")
            ),
            examples = listOf(
                ex("この計画は素晴らしいと思います。", "この計画[けいかく]は素晴[すば]らしいと思[おも]います。",
                    mt("I think this plan is wonderful.", "أعتقد أن هذه الخطة رائعة.", "Je trouve ce plan formidable.", "Ich finde diesen Plan großartig.", "Creo que este plan es estupendo.", "我觉得这个计划很棒。"),
                    "Kono keikaku wa subarashii to omoimasu.")
            ),
            usageSituations = mt("Giving opinions, polite softening, guessing future weather/outcomes.", "إبداء الآراء وتلطيف العبارات والتوقعات.", "Exprimer une opinion ou supposition.", "Meinungen äußern.", "Expresar opiniones.", "表达观点、推测。"),
            commonMistakes = "Saying *便利ですと思います (mixing polite inside と) or omitting だ after nouns (*雨と思います).",
            exceptions = "In English we say 'I don't think it's good'; Japanese prefers the negative inside: よくないと思います.",
            similarPatterns = listOf("〜と言う", "〜かもしれない"),
            detailedComparison = "〜と思う = speaker's current thought. 〜と思っている = ongoing/third-person belief held over time.",
            memoryTip = "Keep it plain inside the quote bubble [ ... ] + と + 思う!",
            exercise = exercise("「彼はとても親切（＿＿＿）と思います。」",
                listOf("だ", "な", "です", "の"), 0,
                mt("Na-adjectives (親切) require だ before と in だと思う.", "صفات な تحتاج だ قبل と.", "Les adjectifs en -na prennent だ devant と.", "na-Adjektive brauchen だ vor と.", "Los adjetivos -na llevan だ antes de と.", "な形容词在と思う前必须加だ。")),
            prerequisites = listOf("g_n5_003", "g_n5_010", "g_n5_014"),
            relatedIds = listOf("g_n4_012", "g_n4_013")
        ),
        lesson(
            id = "g_n5_029", orderIndex = 29, level = JlptLevel.N5,
            name = "〜から〜まで (From ... To / Until)", structure = "Aから Bまで",
            formation = "Time/Place A + から + Time/Place B + まで", topic = "Particles",
            meaning = mt("from A to/until B", "من A إلى/حتى B", "de A à/jusqu'à B", "von A bis B", "desde A hasta B", "从A到B"),
            explanation = mt(
                "から marks the starting point of time or distance; まで marks the ending point. Either one can appear alone (九時まで = until 9 o'clock).",
                "تحدد から نقطة البداية في الوقت أو المكان، وまで تحدد نقطة النهاية. يمكن استخدام كل منهما منفردة.",
                "から marque le point de départ, まで le point d'arrivée.",
                "から nennt den Beginn, まで das Ende.",
                "から marca el inicio y まで el final.",
                "から表示起点（时间或地点），まで表示终点，也可单独使用。"
            ),
            politeForm = "九時から五時まで働きます。", casualForm = "九時から五時まで働く。",
            positiveForm = "AからBまで", negativeForm = "五時まで終わりません",
            conjugations = listOf(
                conj("Time", "月曜日から金曜日まで", "朝から夜まで"),
                conj("Place", "東京から大阪まで", "家から駅まで")
            ),
            examples = listOf(
                ex("ここから駅まで歩いて十分かかります。", "ここから駅[えき]まで歩[ある]いて十分[じゅっぷん]かかります。",
                    mt("It takes ten minutes to walk from here to the station.", "يستغرق المشي من هنا إلى المحطة عشر دقائق.", "Il faut dix minutes à pied d'ici à la gare.", "Von hier zum Bahnhof sind es zehn Minuten zu Fuß.", "Se tarda diez minutos a pie de aquí a la estación.", "从这里走到车站需要十分钟。"),
                    "Koko kara eki made aruite juppun kakarimasu.")
            ),
            usageSituations = mt("Opening hours, travel distances, schedules, deadlines.", "مواعيد العمل والمسافات والرحلات.", "Horaires, trajets, délais.", "Öffnungszeiten, Strecken.", "Horarios y distancias.", "营业时间、路线距离、期限。"),
            commonMistakes = "Confusing まで (until/continuous) with までに (by a deadline).",
            exceptions = "まで can express 'even' in emphasis (子供まで知っている).",
            similarPatterns = listOf("〜までに"),
            detailedComparison = "五時まで待つ = wait continuously until 5. 五時までに提出する = submit by 5.",
            memoryTip = "から = launch pad, まで = finish line!",
            exercise = exercise("「銀行は九時（＿＿＿）三時までです。」",
                listOf("から", "に", "で", "を"), 0,
                mt("から pairs with まで for 'from 9 to 3'.", "から تقترن بـ まで للمدى الزمني.", "から va avec まで.", "から gehört zu まで.", "から se empareja con まで.", "表示“从九点到三点”用から。")),
            prerequisites = listOf("g_n5_006"),
            relatedIds = listOf("g_n5_026")
        ),
        lesson(
            id = "g_n5_030", orderIndex = 30, level = JlptLevel.N5,
            name = "〜すぎる (Too Much)", structure = "V(ます-stem) / Adj(stem) + すぎる",
            formation = "V(ます-stem) | い-adj(drop い) | な-adj(drop な) + すぎる", topic = "Expressions",
            meaning = mt("too much; excessively", "أكثر من اللازم؛ بإفراط", "trop; excessivement", "zu sehr; übermäßig", "demasiado", "太……；过于……"),
            explanation = mt(
                "Attaches to verb stems or adjective stems to indicate an excessive degree, usually with a negative nuance (e.g., 食べすぎる = overeat, 高すぎる = too expensive).",
                "تتصل بجذر الفعل أو الصفة للدلالة على المبالغة أو الزيادة عن الحد.",
                "Exprime l'excès avec un verbe ou un adjectif.",
                "Drückt ein Übermaß aus.",
                "Expresa exceso.",
                "接动词连用形或形容词词干，表示程度过度。"
            ),
            politeForm = "昨日食べすぎました。", casualForm = "昨日食べすぎた。",
            positiveForm = "〜すぎる", negativeForm = "〜すぎない",
            conjugations = listOf(
                conj("Verb", "飲みすぎる", "働きすぎない"),
                conj("Adjective", "大きすぎる", "静かすぎる")
            ),
            examples = listOf(
                ex("この部屋は少し暑すぎます。", "この部屋[へや]は少[すこ]し暑[あつ]すぎます。",
                    mt("This room is a bit too hot.", "هذه الغرفة حارة أكثر من اللازم قليلاً.", "Cette pièce est un peu trop chaude.", "Dieses Zimmer ist etwas zu heiß.", "Esta habitación está demasiado calurosa.", "这个房间有点太热了。"),
                    "Kono heya wa sukoshi atsusugimasu.")
            ),
            usageSituations = mt("Complaining about excess, health warnings, shopping decisions.", "الشكوى من الزيادة والنصائح الصحية.", "Excès, achats, santé.", "Übermaß, Warnungen.", "Excesos y consejos.", "表达过度、提醒适量、评价价格。"),
            commonMistakes = "Remember いい becomes よすぎる (NOT *いすぎる) and ない becomes なさすぎる.",
            exceptions = "すぎます conjugates as a regular Group 2 (Ichidan) verb.",
            similarPatterns = listOf("〜すぎて"),
            detailedComparison = "とても高い = very expensive (neutral). 高すぎる = too expensive (excessive).",
            memoryTip = "過 (pass) literally means going past the healthy limit!",
            exercise = exercise("「この靴は小さ（＿＿＿）履けません。」",
                listOf("すぎて", "すぎるで", "すぎな", "すぎく"), 0,
                mt("小さい → 小さすぎる → 小さすぎて (te-form for cause).", "小さすぎて = صغيرة أكثر من اللازم.", "小さすぎて.", "小さすぎて.", "小さすぎて.", "小さい去掉い加すぎて。")),
            prerequisites = listOf("g_n5_010", "g_n5_012", "g_n5_013"),
            relatedIds = listOf("g_n5_015")
        ),
        lesson(
            id = "g_n5_031", orderIndex = 31, level = JlptLevel.N5,
            name = "〜だけ / 〜しか〜ない (Only / Nothing But)", structure = "N + だけ | N + しか + Negative",
            formation = "だけ + affirmative or negative | しか + ALWAYS negative", topic = "Particles",
            meaning = mt("only; just / nothing but", "فقط / ليس سوى", "seulement / ne... que", "nur / nichts als", "solo / nada más que", "只；仅仅 / 只有（否定）"),
            explanation = mt(
                "Both translate as 'only', but しか ALWAYS requires a negative verb and emphasizes feeling that the amount is insufficient (百円しかない = I only have 100 yen left).",
                "كلاهما يعني فقط، لكن しか تتطلب فعلاً منفياً دائماً وتؤكد قلة الشيء.",
                "しか impose toujours une négation et marque le manque.",
                "しか verlangt immer eine Verneinung und betont den Mangel.",
                "しか exige negación siempre y enfatiza escasez.",
                "しか必须搭配否定，强调“只剩这点、不够”。"
            ),
            politeForm = "一つだけ残っています。", casualForm = "百円しかない。",
            positiveForm = "〜だけ (neutral)", negativeForm = "〜しか〜ない (insufficient)",
            conjugations = listOf(
                conj("Neutral", "水だけ飲みます", "週末だけ休む"),
                conj("Insufficient", "水しか飲みません", "五分しかない")
            ),
            examples = listOf(
                ex("時間が五分しかありません。", "時間[じかん]が五分[ごふん]しかありません。",
                    mt("We only have five minutes left.", "ليس لدينا سوى خمس دقائق.", "Il ne nous reste que cinq minutes.", "Wir haben nur noch fünf Minuten.", "Solo nos quedan cinco minutos.", "只剩五分钟了。"),
                    "Jikan ga gofun shika arimasen.")
            ),
            usageSituations = mt("Time limits, budgets, dietary preferences, scoping requests.", "تحديد الوقت والميزانية والتفضيلات.", "Limites, budgets.", "Zeitlimits, Budgets.", "Límites y presupuestos.", "表达数量限定、时间紧迫。"),
            commonMistakes = "Never use しか with an affirmative verb (*五分しかあります is wrong!).",
            exceptions = "だけ replaces が/を optionally; しか always replaces が/を.",
            similarPatterns = listOf("〜ばかり"),
            detailedComparison = "百円だけある = neutral fact (I have 100 yen only). 百円しかない = complaint/urgency (only 100 yen left!).",
            memoryTip = "しか loves saying NO (ない)!",
            exercise = exercise("「野菜（＿＿＿）食べません。」",
                listOf("しか", "だけ", "も", "より"), 0,
                mt("Negative verb 食べません paired with 'only' nuance → しか.", "الفعل المنفي يرتبط بـ しか.", "Négation + しか.", "Negation + しか.", "Negación + しか.", "搭配否定表示“只吃……”用しか。")),
            prerequisites = listOf("g_n5_005", "g_n5_014"),
            relatedIds = listOf("g_n3_009")
        ),
        lesson(
            id = "g_n5_032", orderIndex = 32, level = JlptLevel.N5,
            name = "〜時（とき） (When — Time Clauses)", structure = "Clause + 時 / 時に",
            formation = "V(dict./た) | い-adj | な-adj + な | N + の + 時", topic = "Clauses",
            meaning = mt("when; at the time of", "عندما؛ وقتَ", "quand; lorsque", "wenn; als", "cuando", "……的时候"),
            explanation = mt(
                "Connects a time clause to the main sentence. Dictionary form + 時 means before/at the start of the action; た-form + 時 means after the action is completed.",
                "تربط جملة زمنية بالجملة الرئيسية. مع المضارع تعني قبل/أثناء الفعل، ومع الماضي た تعني بعد تمامه.",
                "Forme dictionnaire + 時 = avant/pendant ; た + 時 = après.",
                "Grundform + 時 = vor/bei; た + 時 = nach Abschluss.",
                "Presente + 時 = antes/al; た + 時 = después.",
                "动词原型＋時表动作前/进行时，た形＋時表动作完成后。"
            ),
            politeForm = "日本へ行く時、カメラを買いました。", casualForm = "日本へ行った時、写真を撮った。",
            positiveForm = "〜時（に）", negativeForm = "〜ない時（に）",
            conjugations = listOf(
                conj("Noun / な-adj", "子供の時に", "暇な時に"),
                conj("Verb", "寝る時 (before sleep)", "着いた時 (after arrival)")
            ),
            examples = listOf(
                ex("困った時はいつでも連絡してください。", "困[こま]った時[とき]はいつでも連絡[れんらく]してください。",
                    mt("Whenever you are in trouble, please contact me anytime.", "عندما تواجه مشكلة، تواصل معي في أي وقت.", "En cas de besoin, contactez-moi à tout moment.", "Melde dich jederzeit, wenn du Hilfe brauchst.", "Cuando tengas problemas, avísame.", "遇到困难时请随时联系我。"),
                    "Komatta toki wa itsudemo renraku shite kudasai.")
            ),
            usageSituations = mt("Travel stories, instructions, childhood memories, emergencies.", "قصص السفر والتعليمات والذكريات.", "Récits, consignes.", "Erzählungen, Tipps.", "Relatos e instrucciones.", "叙述经历、叮嘱事项、回忆童年。"),
            commonMistakes = "Omitting の after nouns (*子供時) or な after na-adjectives (*暇時).",
            exceptions = "The tense before 時 is relative to the main action, NOT always past even if the whole sentence is past.",
            similarPatterns = listOf("〜たら", "〜前に", "〜たあとで"),
            detailedComparison = "家を出る時 = right before leaving home. 家を出た時 = just after stepping outside.",
            memoryTip = "Ask: 'Did it finish before the main verb?' If YES → た + 時.",
            exercise = exercise("「学生（＿＿＿）時、よく図書館に行きました。」",
                listOf("の", "な", "だ", "を"), 0,
                mt("Nouns require の before 時: 学生の時.", "الاسم يتطلب の قبل 時.", "Nom + の + 時.", "Nomen + の + 時.", "Sustantivo + の + 時.", "名词后接時需要の。")),
            prerequisites = listOf("g_n5_007", "g_n5_015", "g_n5_016"),
            relatedIds = listOf("g_n4_006", "g_n4_007")
        ),
        lesson(
            id = "g_n5_033",
            orderIndex = 33,
            level = JlptLevel.N5,
            name = "〜のが好き / 〜のが上手・下手 (Nominalizing Verbs)",
            structure = "V(dict.) + のが + 好き / 嫌い / 上手 / 下手 / 速い",
            formation = "Dictionary-form verb + の (turns the action into a noun) + が + adjective",
            topic = "Expressions",
            meaning = mt(
                "Expressing what actions you like, dislike, or are good/bad at doing.",
                "التعبير عمّا تحب أو تكره فعله أو ما تجيده أو لا تجيده.",
                "Exprimer ce que l'on aime, n'aime pas ou sait bien/mal faire.",
                "Ausdrücken, was man gerne/ungerne tut oder gut/schlecht kann.",
                "Expresar qué acciones te gustan o haces bien/mal.",
                "表达喜欢、讨厌或擅长、不擅长做某事。"
            ),
            explanation = mt(
                "Attaching の directly after a dictionary-form verb turns the verb phrase into a noun phrase ('doing X'). Follow it with が and evaluative adjectives such as 好き, 嫌い, 上手, 下手, 速い, or 遅い.",
                "إضافة の بعد الفعل في صيغة القاموس تحوّله إلى مصدر/اسم فعل (فعل كذا)، ثم يُتبع بـ が وصفة مثل 好き أو 嫌い أو 上手 أو 下手.",
                "Ajouter の après un verbe au dictionnaire le nominalise (« faire X »). On le fait suivre de が et d'un adjectif d'évaluation.",
                "の hinter einem Verb im Wörterbuchform nominalisiert es („X zu tun“). Danach folgen が und ein Bewertungsadjektiv.",
                "Añadir の tras un verbo en diccionario lo nominaliza («hacer X»), seguido de が y un adjetivo.",
                "在动词辞书形后加の使其名词化（“做……”），再接が和好き、上手、下手等形容词。"
            ),
            politeForm = "料理を作るのが好きです。",
            casualForm = "料理を作るのが好きだ。",
            positiveForm = "歌うのが上手です。",
            negativeForm = "泳ぐのが下手です / あまり好きじゃないです。",
            conjugations = listOf(
                conj("Like doing", "読むのが好きです", "読むのが好きだ"),
                conj("Good at", "書くのが上手です", "書くのが上手だ"),
                conj("Bad at", "描くのが下手です", "描くのが下手だ"),
                conj("Fast at", "走るのが速いです", "走るのが速い")
            ),
            examples = listOf(
                ex("音楽を聴くのが好きです。", "音楽[おんがく]を聴[き]くのが好[す]きです。",
                    mt("I like listening to music.", "أحب الاستماع إلى الموسيقى.", "J'aime écouter de la musique.", "Ich höre gerne Musik.", "Me gusta escuchar música.", "我喜欢听音乐。"),
                    "Ongaku o kiku no ga suki desu."),
                ex("彼は日本語を話すのがとても上手です。", "彼[かれ]は日本語[にほんご]を話[はな]すのがとても上手[じょうず]です。",
                    mt("He is very good at speaking Japanese.", "هو بارع جداً في التحدث باليابانية.", "Il parle très bien japonais.", "Er spricht sehr gut Japanisch.", "Él habla muy bien japonés.", "他日语说得非常好。"),
                    "Kare wa nihongo o hanasu no ga totemo jōzu desu.")
            ),
            usageSituations = mt("Self-introductions, hobbies, compliments, and daily conversations.", "التعريف بالنفس والهوايات والمجاملات.", "Présentations, loisirs.", "Vorstellung, Hobbys.", "Presentaciones y aficiones.", "自我介绍、兴趣爱好、夸奖他人。"),
            commonMistakes = "Don't forget の between the verb and が (*食べるが好き is wrong). Also avoid calling yourself 上手 (use 得意 instead).",
            exceptions = "With formal or abstract sentences, こと can replace の, though の is far more natural with 好き/上手/速い.",
            similarPatterns = listOf("〜ことが好き", "〜が得意だ"),
            detailedComparison = "〜のが好き = natural everyday speech for hobbies and feelings. 〜ことが好き = slightly stiffer or more written.",
            memoryTip = "の wraps the verb in a noun box so が can carry it to 好き or 上手!",
            exercise = exercise("「私は写真を撮る（＿＿＿）好きです。」",
                listOf("のが", "のを", "のに", "のはで"), 0,
                mt("Nominalize the verb with の, then mark it with が before 好き.", "حوّل الفعل لاسم باستخدام の ثم أتبعه بـ が قبل 好き.", "Nominaliser avec の puis が.", "の + が vor 好き.", "の + が antes de 好き.", "用の将动词名词化，再用が接好き。")),
            prerequisites = listOf("g_n5_002", "g_n5_010"),
            relatedIds = listOf("g_n5_022", "g_n4_010")
        ),
        lesson(
            id = "g_n5_034",
            orderIndex = 34,
            level = JlptLevel.N5,
            name = "〜たり〜たりする (Listing Sample Actions)",
            structure = "V(た-form) + り、V(た-form) + り + する",
            formation = "Take the た-form of verbs (or かった/だった for adjectives), add り, and close with する/です",
            topic = "Conjunctions",
            meaning = mt(
                "Doing things like A and B (non-exhaustive list of actions or states).",
                "فعل أشياء مثل (أ) و(ب) ضمن قائمة أمثلة غير حصرية.",
                "Faire des choses comme A et B (liste non exhaustive).",
                "Dinge wie A und B tun (nicht abschließende Aufzählung).",
                "Hacer cosas como A y B (lista no exhaustiva).",
                "又……又……；做……啦……啦（列举代表性动作或状态）。"
            ),
            explanation = mt(
                "Use 〜たり〜たりする to mention representative examples of activities without implying those were the only things done. The final する carries the tense and politeness of the whole sentence.",
                "تُستخدم 〜たり〜たりする لذكر أمثلة عن أنشطة دون حصرها في هذه الأفعال فقط. الفعل الأخير する يحدّد الزمن وصيغة الاحترام للجملة كلها.",
                "Utilisez 〜たり〜たりする pour donner des exemples d'activités. Le する final porte le temps et le niveau de politesse.",
                "Mit 〜たり〜たりする nennt man Beispiele für Aktivitäten. Das abschließende する bestimmt Zeitform und Höflichkeit.",
                "Se usa 〜たり〜たりする para enumerar ejemplos de acciones; el する final marca el tiempo y cortesía.",
                "用〜たり〜たりする列举几个代表性动作（暗示还有其他）。句末的する决定整句话的时态和礼貌程度。"
            ),
            politeForm = "週末は本を読んだり、映画を見たりします。",
            casualForm = "週末は本を読んだり、映画を見たりする。",
            positiveForm = "食べたり飲んだりしました。",
            negativeForm = "あまり出掛けたりしません。",
            conjugations = listOf(
                conj("Non-past", "見たり聞いたりします", "見たり聞いたりする"),
                conj("Past", "見たり聞いたりしました", "見たり聞いたりした"),
                conj("Progressive", "行ったり来たりしています", "行ったり来たりしている"),
                conj("With Adj", "暑かったり寒かったりです", "暑かったり寒かったりだ")
            ),
            examples = listOf(
                ex("休みの日は掃除をしたり、買い物をしたりします。", "休[やす]みの日[ひ]は掃除[そうじ]をしたり、買[か]い物[もの]をしたりします。",
                    mt("On days off, I do things like clean and shop.", "في أيام الإجازة أفعل أشياء مثل التنظيف والتسوق.", "Mes jours de congé, je fais du ménage et des courses.", "An freien Tagen putze ich und gehe einkaufen.", "En mis días libres limpio y voy de compras.", "休息日我会打扫卫生、逛街购物等等。"),
                    "Yasumi no hi wa sōji o shitari, kaimono o shitari shimasu."),
                ex("最近の天気は暑かったり寒かったりします。", "最近[さいきん]の天気[てんき]は暑[あつ]かったり寒[さむ]かったりします。",
                    mt("The weather lately has been alternating between hot and cold.", "الطقس مؤخراً يتقلب بين الحار والبارد.", "Le temps alterne entre chaud et froid.", "Das Wetter schwankt zwischen heiß und kalt.", "El clima alterna entre calor y frío.", "最近的天气忽冷忽热。"),
                    "Saikin no tenki wa atsukattari samukattari shimasu.")
            ),
            usageSituations = mt("Talking about weekends, travel highlights, hobbies, and changing weather.", "الحديث عن عطلة نهاية الأسبوع والهوايات وتقلب الطقس.", "Week-ends, loisirs, météo.", "Wochenenden, Hobbys, Wetter.", "Fines de semana, clima.", "介绍周末安排、旅行见闻、天气变化。"),
            commonMistakes = "Don't forget the final する! Leaving the sentence ending at 〜たり alone sounds incomplete.",
            exceptions = "Can occasionally be used with just one action (e.g., 泣いたりする) to mean 'do things like crying'.",
            similarPatterns = listOf("〜て、〜て", "〜や〜など"),
            detailedComparison = "〜て connects actions in sequence or exhaustively. 〜たり〜たり samples a few actions in no strict order.",
            memoryTip = "Just like や for nouns (AやBなど), たり samples verbs (AたりBたりする)!",
            exercise = exercise("「昨日は部屋を（＿＿＿）、友だちと話したりしました。」",
                listOf("片付けたり", "片付けて", "片付けると", "片付けながら"), 0,
                mt("Match both verbs with た-form + り: 片付けたり...話したりしました.", "كل فعل يُحوّل إلى صيغة た + り.", "Utiliser la forme た + り.", "た-Form + り für beide Verben.", "Forma た + り en ambos verbos.", "列举动作需前后均用た形＋り。")),
            prerequisites = listOf("g_n5_016"),
            relatedIds = listOf("g_n5_007", "g_n5_015")
        ),
        lesson(
            id = "g_n5_035",
            orderIndex = 35,
            level = JlptLevel.N5,
            name = "〜てから (After Doing)",
            structure = "V(て-form) + から",
            formation = "Take the て-form of the first action verb and attach から before the next action",
            topic = "Conjunctions",
            meaning = mt(
                "After doing A, do B (sequential order emphasizing completion).",
                "بعد فعل (أ)، افعل (ب) مع التأكيد على إتمام الفعل الأول.",
                "Après avoir fait A, faire B.",
                "Nachdem man A getan hat, tut man B.",
                "Después de hacer A, hacer B.",
                "做完A之后再做B（强调先后顺序）。"
            ),
            explanation = mt(
                "Use 〜てから when action B strictly follows the completion of action A. Unlike plain 〜て, it clearly highlights 'only after finishing A'.",
                "تُستخدم 〜てから عندما يأتي الفعل (ب) بعد إتمام الفعل (أ) بشكل واضح، وهي أشد تحديداً للترتيب الزمني من 〜て وحدها.",
                "Utilisez 〜てから lorsque B suit clairement l'achèvement de A.",
                "Verwenden Sie 〜てから, wenn B erst nach Abschluss von A erfolgt.",
                "Use 〜てから cuando B ocurre claramente tras terminar A.",
                "用〜てから强调动作A彻底完成后才接着做动作B。"
            ),
            politeForm = "手を洗ってから、食べます。",
            casualForm = "手を洗ってから、食べる。",
            positiveForm = "宿題をしてから、遊びました。",
            negativeForm = "確認してからでないと、送れません。",
            conjugations = listOf(
                conj("Sequence", "食べてから行きます", "食べてから行く"),
                conj("Past", "起きてから勉強しました", "起きてから勉強した"),
                conj("Duration since", "日本に来てから一年です", "日本に来てから一年だ"),
                conj("Rule/Order", "予約してから来てください", "予約してから来て")
            ),
            examples = listOf(
                ex("手を洗ってから、ご飯を食べてください。", "手[て]を洗[あら]ってから、ご飯[はん]を食[た]べてください。",
                    mt("Please wash your hands before eating.", "من فضلك اغسل يديك قبل أن تأكل.", "Lavez-vous les mains avant de manger.", "Bitte waschen Sie sich vor dem Essen die Hände.", "Por favor lávate las manos antes de comer.", "请先洗手再吃饭。"),
                    "Te o aratte kara, gohan o tabete kudasai."),
                ex("日本に来てから、毎日日本語を話しています。", "日本[にほん]に来[き]てから、毎日[まいにち]日本語[にほんご]を話[はな]しています。",
                    mt("Ever since coming to Japan, I speak Japanese every day.", "منذ مجيئي إلى اليابان أتحدث اليابانية كل يوم.", "Depuis mon arrivée au Japon, je parle japonais chaque jour.", "Seit ich in Japan bin, spreche ich täglich Japanisch.", "Desde que llegué a Japón hablo japonés cada día.", "来日本之后，我每天都在说日语。"),
                    "Nihon ni kite kara, mainichi Nihongo o hanashite imasu.")
            ),
            usageSituations = mt("Giving step-by-step instructions, describing daily routines, and stating how long since a milestone.", "إعطاء تعليمات متسلسلة ووصف الروتين اليومي والمدة منذ حدث معين.", "Consignes, routines quotidiennes, durée.", "Anweisungen, Tagesablauf, Zeitraum.", "Instrucciones, rutinas, duración.", "说明步骤、日常作息及某事件后的时长。"),
            commonMistakes = "Do not stack multiple 〜てから clauses in one sentence; use 〜て for earlier steps and 〜てから only at the key pivot.",
            exceptions = "Also means 'since (an event)' when paired with a time span: 卒業してから三年.",
            similarPatterns = listOf("〜たあとで", "〜て"),
            detailedComparison = "〜てから focuses on the direct prerequisite step (and can mean 'since'). 〜たあとで neutrally marks 'after' with nouns or verbs.",
            memoryTip = "て-form + から ('from' that completed step onward!).",
            exercise = exercise("「お風呂に（＿＿＿）、すぐ寝ました。」",
                listOf("入ってから", "入るから", "入るとから", "入らないで"), 0,
                mt("Use て-form + から to express 'after taking a bath'.", "استخدم صيغة て + から للتعبير عن (بعد).", "Forme て + から.", "て-Form + から.", "Forma て + から.", "表示“做完……之后”用て形＋から。")),
            prerequisites = listOf("g_n5_015"),
            relatedIds = listOf("g_n4_006", "g_n1_017")
        ),
        lesson(
            id = "g_n5_036",
            orderIndex = 36,
            level = JlptLevel.N5,
            name = "〜ないで (Without Doing)",
            structure = "V(ない-form) + で",
            formation = "Take the plain negative ない-form of a verb and add で",
            topic = "Negation",
            meaning = mt(
                "Without doing A, do B; or please don't do A (〜ないでください).",
                "دون فعل (أ) افعل (ب)؛ أو من فضلك لا تفعل (أ).",
                "Sans faire A, faire B ; ou veuillez ne pas faire A.",
                "Ohne A zu tun, B tun; oder bitte nicht A tun.",
                "Sin hacer A, hacer B; o por favor no hagas A.",
                "不做A而做B；或请不要做A（〜ないでください）。"
            ),
            explanation = mt(
                "Attach で directly to the ない-form to describe doing one action without doing another. Adding ください forms a polite negative request.",
                "أضف で مباشرة إلى صيغة ない لوصف فعل شيء دون فعل آخر. ومع ください تصبح طلباً مهذباً بعدم فعل شيء.",
                "Ajoutez で à la forme ない pour exprimer l'absence d'action ou une demande négative polie.",
                "Hängen Sie で an die ない-Form an, um eine Handlung ohne eine andere auszudrücken.",
                "Añada で a la forma ない para expresar 'sin hacer' o pedir cortésmente no hacer algo.",
                "在ない形后接で表示“不做某事而做另一事”；接ください表示礼貌请求不要做某事。"
            ),
            politeForm = "砂糖を入れないで、飲みます。",
            casualForm = "砂糖を入れないで、飲む。",
            positiveForm = "朝ごはんを食べないで出かけました。",
            negativeForm = "ここで写真を撮らないでください。",
            conjugations = listOf(
                conj("Without doing", "見ないで書きます", "見ないで書く"),
                conj("Polite request", "忘れないでください", "忘れないで"),
                conj("Instead of A", "行かないで電話する", "行かないで電話する"),
                conj("With ず (formal)", "食べずに出かける", "食べずに出かける")
            ),
            examples = listOf(
                ex("今朝は朝ご飯を食べないで学校へ行きました。", "今朝[けさ]は朝[あさ]ご飯[はん]を食[た]べないで学校[がっこう]へ行[い]きました。",
                    mt("This morning I went to school without eating breakfast.", "هذا الصباح ذهبت إلى المدرسة دون تناول الفطور.", "Ce matin je suis allé à l'école sans petit-déjeuner.", "Heute Morgen ging ich ohne Frühstück zur Schule.", "Esta mañana fui a la escuela sin desayunar.", "今天早上没吃早饭就去学校了。"),
                    "Kesa wa asagohan o tabenaide gakkō e ikimashita."),
                ex("ここにゴミを捨てないでください。", "ここにゴミを捨[す]てないでください。",
                    mt("Please do not throw trash here.", "من فضلك لا ترمِ القمامة هنا.", "Veuillez ne pas jeter d'ordures ici.", "Bitte werfen Sie hier keinen Müll hin.", "Por favor no tires basura aquí.", "请不要在这里扔垃圾。"),
                    "Koko ni gomi o sutenaide kudasai.")
            ),
            usageSituations = mt("Polite signs, daily habits, and describing unexpected omissions.", "اللافتات المهذبة والعادات اليومية ووصف الأفعال المتروكة.", "Panneaux polis, habitudes.", "Höfliche Hinweise, Gewohnheiten.", "Avisos corteses, hábitos.", "礼貌提示牌、日常习惯与说明省略的动作。"),
            commonMistakes = "Don't confuse 〜ないで (without doing / request) with 〜なくて (cause/reason, e.g., 分からなくて困った).",
            exceptions = "The literary written equivalent is 〜ずに (e.g., 言わずに).",
            similarPatterns = listOf("〜なくて", "〜ずに"),
            detailedComparison = "〜ないで means 'without doing A (do B instead)'. 〜なくて usually links a negative reason or state to a result.",
            memoryTip = "ないで = 'not doing it, go ahead with the next action!'",
            exercise = exercise("「辞書を（＿＿＿）、この文章を読んでみてください。」",
                listOf("見ないで", "見なくて", "見てから", "見ないと"), 0,
                mt("Use ない + で for 'without looking at the dictionary'.", "استخدم ない + で بمعنى (دون النظر).", "Utiliser ない + で.", "ない + で für „ohne“.", "Usar ない + で para 'sin'.", "表示“不查词典”用ない＋で。")),
            prerequisites = listOf("g_n5_014"),
            relatedIds = listOf("g_n5_018", "g_n5_020")
        ),
        lesson(
            id = "g_n5_037",
            orderIndex = 37,
            level = JlptLevel.N5,
            name = "〜に行く / 〜に来る (Go / Come To Do)",
            structure = "V(ます-stem) / Action Noun + に + 行く / 来る / 帰る",
            formation = "Drop ます from a verb (or use an action noun like 買い物) and attach に + motion verb",
            topic = "Motion",
            meaning = mt(
                "Go / come / return in order to do something.",
                "الذهاب / المجيء / العودة لغرض فعل شيء ما.",
                "Aller / venir / rentrer pour faire quelque chose.",
                "Gehen / kommen / zurückkehren, um etwas zu tun.",
                "Ir / venir / volver para hacer algo.",
                "去／来／回（某处）做某事（表示移动目的）。"
            ),
            explanation = mt(
                "The particle に marks the purpose of movement when followed by 行く, 来る, or 帰る. Use either a verb's ます-stem (食べに行く) or a verbal noun (買い物に行く).",
                "تشير الأداة に هنا إلى غرض الحركة مع أفعال مثل 行く و来る و帰る، وتأتي بعد جذع ます أو اسم نشاط.",
                "La particule に indique le but du déplacement avec 行く, 来る ou 帰る.",
                "Die Partikel に markiert den Zweck einer Bewegung mit 行く, 来る oder 帰る.",
                "La partícula に indica el propósito del desplazamiento con 行く, 来る o 帰る.",
                "助词に接在ます形词干或动作性名词后，与行く、来る、帰る搭配表示移动的目的。"
            ),
            politeForm = "駅へ友達を迎えに行きます。",
            casualForm = "駅へ友達を迎えに行く。",
            positiveForm = "京都へ紅葉を見に行きました。",
            negativeForm = "今日は買い物に行きません。",
            conjugations = listOf(
                conj("Go to do", "食べに行きます", "食べに行く"),
                conj("Come to do", "遊びに来ました", "遊びに来た"),
                conj("Return to do", "ご飯を食べに帰る", "ご飯を食べに帰る"),
                conj("With noun", "散歩に行きます", "散歩に行く")
            ),
            examples = listOf(
                ex("昼休みにパンを買いに行きます。", "昼休[ひるやす]みにパンを買[か]いに行[い]きます。",
                    mt("I am going to buy bread during lunch break.", "سأذهب لشراء الخبز في استراحة الغداء.", "Je vais acheter du pain à la pause déjeuner.", "Ich gehe in der Mittagspause Brot kaufen.", "Voy a comprar pan en la pausa del almuerzo.", "午休时我去买面包。"),
                    "Hiruyasumi ni pan o kai ni ikimasu."),
                ex("週末、友達がうちに遊びに来ます。", "週末[しゅうまつ]、友達[ともだち]がうちに遊[あそ]びに来[き]ます。",
                    mt("This weekend, a friend is coming over to hang out.", "في عطلة نهاية الأسبوع سيأتي صديقي للزيارة.", "Ce week-end, un ami vient chez moi.", "Am Wochenende kommt ein Freund zu Besuch.", "Este fin de semana un amigo viene a casa.", "周末朋友要来我家玩。"),
                    "Shūmatsu, tomodachi ga uchi ni asobi ni kimasu.")
            ),
            usageSituations = mt("Everyday errands, travel itineraries, and inviting friends over.", "المشاوير اليومية وخطط السفر ودعوة الأصدقاء.", "Courses, voyages, invitations.", "Besorgungen, Reisen, Einladungen.", "Recados, viajes, invitaciones.", "日常办事、旅行安排及邀请朋友。"),
            commonMistakes = "Never put する before に with action nouns (say 買い物に行く, NOT 買い物しに行く).",
            exceptions = "Can attach に to simple non-suru nouns like 旅行に行く (go on a trip) or コンサートに行く.",
            similarPatterns = listOf("〜ために", "〜ように"),
            detailedComparison = "〜に行く is short and strictly for movement verbs. 〜ために expresses broader purpose with any verb.",
            memoryTip = "Goal marker に points straight to the activity you're moving toward!",
            exercise = exercise("「日曜日、公園へ桜を（＿＿＿）行きました。」",
                listOf("見に", "見るに", "見てに", "見たに"), 0,
                mt("Use the ます-stem 見 + に before 行きました.", "استخدم جذع ます (見) + に قبل 行きました.", "Base ます (見) + に.", "ます-Stamm 見 + に.", "Raíz ます (見) + に.", "目的表达用ます形词干見＋に。")),
            prerequisites = listOf("g_n5_006", "g_n5_010"),
            relatedIds = listOf("g_n3_012")
        ),
        lesson(
            id = "g_n5_038", orderIndex = 38, level = JlptLevel.N5,
            name = "〜なくてもいい (Don't Have To)",
            structure = "V(ない-stem) + くてもいいです",
            formation = "Take the ない-form, drop い, and add くてもいい (polite: くてもいいです). For い-adj: くなくてもいい; な-adj/N: じゃなくてもいい.",
            topic = "Permission & Obligation",
            meaning = mt("don't have to / need not", "لا داعي لأن / لست مضطراً", "ne pas avoir à", "nicht müssen", "no tener que", "不必……；不需要……"),
            explanation = mt("This is the exact soft opposite of 〜なければならない (must). It reassures the listener that an action is optional.", "عكس قاعدة الوجوب 〜なければならない؛ تفيد عدم الإلزام أو أن الفعل اختياري.", "Contraire de 〜なければならない : indique qu'une action est facultative.", "Gegenteil von 〜なければならない: etwas ist nicht nötig.", "Opuesto de 〜なければならない: indica que no es obligatorio.", "与〜なければならない（必须）相对，表示“不必做某事”。"),
            politeForm = "行かなくてもいいです", casualForm = "行かなくてもいい",
            positiveForm = "行かなければならない (must)", negativeForm = "行かなくてもいい (need not)",
            conjugations = listOf(conj("Verb", "書かなくてもいいです", "書かなくてもいい"), conj("い-Adj", "高くなくてもいいです", "高くなくてもいい"), conj("Noun/な-Adj", "静かじゃなくてもいい", "静かじゃなくてもいい")),
            examples = listOf(
                ex("明日は休みなので、早く起きなくてもいいです。", "明日[あした]は休[やす]みなので、早[はや]く起[お]きなくてもいいです。", mt("Tomorrow is a day off, so I don't have to wake up early.", "غداً إجازة، لذا لا داعي للاستيقاظ مبكراً.", "Demain est férié, inutile de se lever tôt.", "Morgen ist frei, ich muss nicht früh aufstehen.", "Mañana es libre, no tengo que madrugar.", "明天休息，所以不必早起。")),
                ex("名前は漢字で書かなくてもいいですよ。", "名前[なまえ]は漢字[かんじ]で書[か]かなくてもいいですよ。", mt("You don't have to write your name in kanji.", "لا يشترط كتابة اسمك بالكانجي.", "Pas besoin d'écrire votre nom en kanji.", "Sie müssen den Namen nicht in Kanji schreiben.", "No hace falta escribir tu nombre en kanji.", "名字不必用汉字写哦。"))
            ),
            usageSituations = mt("Removing pressure, explaining flexible rules, polite reassurance.", "رفع الحرج وتوضيح القواعد المرنة.", "Rassurer et assouplir une règle.", "Regeln lockern.", "Quitar obligación.", "缓解压力、说明非强制要求。"),
            commonMistakes = "Saying *行かないでもいい (colloquially heard, but くてもいい is the standard textbook form).",
            exceptions = "Irregular: する → しなくてもいい, 来る → 来なくてもいい.",
            similarPatterns = listOf("〜なければならない", "〜てもいい"),
            detailedComparison = "〜てはいけない forbids an action ('must not'); 〜なくてもいい merely says it isn't required ('don't have to').",
            memoryTip = "Drop い from ない → くてもいい ('even if not, it's good').",
            exercise = exercise("Tomorrow is Sunday, so I don't have to go to work: 明日仕事に（　）。", listOf("行かなくてもいいです", "行ってはいけません", "行かなければなりません", "行ってもいいです"), 0, mt("Use 〜なくてもいい to express 'don't have to'.", "استخدم 〜なくてもいい للتعبير عن عدم الوجوب.", "〜なくてもいい = ne pas avoir à.", "〜なくてもいい = nicht müssen.", "〜なくてもいい = no tener que.", "表示“不必”用〜なくてもいい。")),
            prerequisites = listOf("g_n5_014", "g_n5_019", "g_n5_021"),
            relatedIds = listOf("g_n5_021", "g_n3_019")
        ),
        lesson(
            id = "g_n5_039", orderIndex = 39, level = JlptLevel.N5,
            name = "〜ましょうか (Shall I Offer?)",
            structure = "V(ます-stem) + ましょうか",
            formation = "Replace ます with ましょうか.",
            topic = "Offers & Suggestions",
            meaning = mt("shall I ...? / let's ... shall we?", "هل أساعدك بـ ...؟ / ما رأيك أن ...؟", "voulez-vous que je ... ?", "soll ich ...?", "¿te ayudo a ...?", "我来……吧？ / 我们……好吗？"),
            explanation = mt("〜ましょうか serves two warm roles: offering your own help ('Shall I carry that?') or softly proposing a shared activity ('Shall we meet at 3?').", "تؤدي صيغة 〜ましょうか دورين لطيفين: عرض المساعدة الشخصية أو اقتراح نشاط مشترك بلطف.", "Sert à proposer son aide ou une activité commune.", "Bietet Hilfe an oder schlägt Gemeinsames vor.", "Ofrece ayuda o propone algo juntos.", "用于主动提供帮助（我来……吧？）或委婉提议（我们……吧？）。"),
            politeForm = "手伝いましょうか", casualForm = "手伝おうか",
            positiveForm = "持ちましょうか (shall I carry)", negativeForm = "N/A (offer)",
            conjugations = listOf(conj("Offer", "窓を閉めましょうか", "窓閉めようか"), conj("Proposal", "少し休みましょうか", "少し休もうか")),
            examples = listOf(
                ex("重そうですね。荷物をお持ちしましょうか。", "重[おも]そうですね。荷物[にもつ]をお持[も]ちしましょうか。", mt("That looks heavy. Shall I carry your bag?", "تبدو ثقيلة، هل أحمل الحقيبة عنك؟", "C'est lourd. Je porte votre sac ?", "Das sieht schwer aus. Soll ich tragen?", "Parece pesado. ¿Te llevo la bolsa?", "看起来很重，我帮你拎吧？")),
                ex("そろそろ休憩しましょうか。", "そろそろ休憩[きゅうけい]しましょうか。", mt("Shall we take a break soon?", "ما رأيك أن نستريح قليلاً؟", "On fait une pause ?", "Sollen wir kurz pausieren?", "¿Descansamos un poco?", "差不多休息一下吧？"))
            ),
            usageSituations = mt("Customer service, helping friends, gentle group suggestions.", "خدمة العملاء ومساعدة الأصدقاء والاقتراح اللطيف.", "Aide et suggestions douces.", "Hilfsangebote.", "Ofrecer ayuda.", "日常帮别人或商量一起做事。"),
            commonMistakes = "Don't confuse with 〜ませんか (which invites the listener more politely without assuming they agree).",
            exceptions = "When answering an offer politely: はい、お願いします / いいえ、大丈夫です.",
            similarPatterns = listOf("〜ましょう", "〜ませんか"),
            detailedComparison = "〜ましょう declares a plan; 〜ましょうか asks for confirmation or offers help.",
            memoryTip = "Add か to 〜ましょう to turn 'Let's!' into 'Shall I / Shall we?'",
            exercise = exercise("You see a friend struggling with bags: 手伝い（　）か。", listOf("ましょう", "ません", "ました", "たい"), 0, mt("Use 〜ましょうか to offer help.", "استخدم 〜ましょうか لعرض المساعدة.", "〜ましょうか propose de l'aide.", "〜ましょうか bietet Hilfe an.", "〜ましょうか ofrece ayuda.", "主动提供帮助用〜ましょうか。")),
            prerequisites = listOf("g_n5_010", "g_n5_025"),
            relatedIds = listOf("g_n5_025")
        ),
        lesson(
            id = "g_n5_040", orderIndex = 40, level = JlptLevel.N5,
            name = "〜方（かた） (How To Do)",
            structure = "V(ます-stem) + 方（かた）",
            formation = "Attach 方 directly to the ます-stem (e.g., 読み → 読み方, 使い → 使い方). It behaves like a noun.",
            topic = "Nouns & Nominalization",
            meaning = mt("how to ~ / way of ~", "طريقة الـ ... / كيفية", "comment faire / façon de", "Art und Weise / wie man ...", "cómo hacer / manera de", "……的方法 / 怎么……"),
            explanation = mt("〜方 turns any verb into a clear noun meaning 'the method/manner of doing it'. It is essential for asking how to read kanji, cook a dish, or use an app.", "يحوّل الفعل إلى اسم يدل على طريقة القيام به، مثل 読み方 (طريقة القراءة) و使い方 (طريقة الاستخدام).", "Transforme un verbe en nom indiquant la manière de faire.", "Bildet aus einem Verb ein Nomen für die Methode.", "Convierte un verbo en modo de hacerlo.", "接在动词ます形词干后，构成表示“方法/做法”的名词。"),
            politeForm = "読み方です", casualForm = "読み方だ",
            positiveForm = "作り方 (how to make)", negativeForm = "作り方が分かりません",
            conjugations = listOf(conj("Verb", "書く → 書き方", "食べ → 食べ方"), conj("Suru-verb", "勉強する → 勉強の仕方", "運転する → 運転の仕方")),
            examples = listOf(
                ex("この漢字の読み方を教えてください。", "この漢字[かんじ]の読[よ]み方[かた]を教[おし]えてください。", mt("Please tell me how to read this kanji.", "من فضلك علمني طريقة قراءة هذا الكانجي.", "Comment lit-on ce kanji ?", "Wie liest man dieses Kanji?", "¿Cómo se lee este kanji?", "请告诉我这个汉字的读法。")),
                ex("アプリの使い方がとても簡単です。", "アプリの使[つか]い方[かた]がとても簡単[かんたん]です。", mt("How to use the app is very simple.", "طريقة استخدام التطبيق سهلة جداً.", "L'utilisation de l'appli est simple.", "Die Bedienung der App ist sehr einfach.", "Usar la app es muy fácil.", "这个应用的用法非常简单。"))
            ),
            usageSituations = mt("Asking directions, reading instructions, describing cooking/study methods.", "السؤال عن القراءة أو التعليمات أو أساليب الطهي.", "Demander comment faire.", "Erklärungen und Fragen.", "Pedir instrucciones.", "询问读法、用法、做法。"),
            commonMistakes = "With suru-verbs like 勉強する, say 勉強の仕方 (NOT *勉強し方!).",
            exceptions = "Compound verb stem takes の: N の 仕方.",
            similarPatterns = listOf("〜方法", "〜ように"),
            detailedComparison = "〜方 is the natural everyday form attached directly to verbs; 方法 is a standalone formal noun.",
            memoryTip = "方 (person/direction/way) shows the 'way' a verb moves!",
            exercise = exercise("Please teach me how to write this word: この言葉の（　）を教えてください。", listOf("書き方", "書く方", "書いた方", "書いて方"), 0, mt("Attach 方 to the ます-stem 書き → 書き方.", "أضف 方 إلى جذع ます (書き) ← 書き方.", "Base ます 書き + 方.", "ます-Stamm 書き + 方.", "Raíz ます 書き + 方.", "接ます形词干書き＋方。")),
            prerequisites = listOf("g_n5_010"),
            relatedIds = listOf("g_n5_033")
        ),
        lesson(
            id = "g_n5_041", orderIndex = 41, level = JlptLevel.N5,
            name = "まだ〜ていません (Not Yet)",
            structure = "まだ + V(て-form) + いません",
            formation = "Place まだ before the negative continuous form 〜ていません (casual: まだ〜てない).",
            topic = "Tense & Aspect",
            meaning = mt("have not done yet", "لم أفعل بعد", "ne pas encore avoir fait", "noch nicht gemacht haben", "todavía no haber hecho", "还没有……"),
            explanation = mt("Japanese uses 〜ていません (NOT the simple past negative 〜ませんでした) to say something expected hasn't happened yet up to now.", "تستخدم اليابانية まだ〜ていません بدلاً من الماضي المنفي للإشارة إلى أن حدثاً متوقعاً لم يتم بعد حتى هذه اللحظة.", "En japonais, « pas encore » utilise ていません et non le passé négatif.", "Im Japanischen nutzt „noch nicht“ ていません statt Vergangenheit.", "En japonés «aún no» usa ていません.", "日语表示“还没做某事”必须用まだ〜ていません，而非过去否定。"),
            politeForm = "まだ食べていません", casualForm = "まだ食べてない",
            positiveForm = "もう食べました (already ate)", negativeForm = "まだ食べていません (haven't yet)",
            conjugations = listOf(conj("Polite", "まだ来ていません", "まだ読んでいません"), conj("Casual", "まだ来てない", "まだ読んでない")),
            examples = listOf(
                ex("もう宿題をしましたか。 — いいえ、まだしていません。", "もう宿題[しゅくだい]をしましたか。 — いいえ、まだしていません。", mt("Have you already done your homework? — No, I haven't yet.", "هل أنهيت واجبك بالفعل؟ — لا، ليس بعد.", "As-tu fait tes devoirs ? — Pas encore.", "Hast du schon Hausaufgaben gemacht? — Noch nicht.", "¿Ya hiciste la tarea? — Aún no.", "你已经做完作业了吗？——还没有。")),
                ex("電車はまだ着いていません。", "電車[でんしゃ]はまだ着[つ]いていません。", mt("The train hasn't arrived yet.", "لم يصل القطار بعد.", "Le train n'est pas encore arrivé.", "Der Zug ist noch nicht angekommen.", "El tren aún no llega.", "电车还没有到。"))
            ),
            usageSituations = mt("Answering もう〜ましたか, tracking tasks, waiting for arrivals.", "الإجابة على أسئلة もう ومتابعة المهام.", "Répondre à もう.", "Auf もう antworten.", "Responder a もう.", "回答もう〜ましたか及描述未完成的进度。"),
            commonMistakes = "Answering もう食べましたか？ with *いいえ、食べませんでした (means you chose not to eat at all!).",
            exceptions = "Short polite answer: いいえ、まだです.",
            similarPatterns = listOf("〜ている", "もう〜ました"),
            detailedComparison = "〜ませんでした closes the past event; 〜ていません keeps the door open for doing it soon.",
            memoryTip = "まだ keeps the て-form waiting open until it finally completes.",
            exercise = exercise("I haven't read that book yet: その本はまだ（　）。", listOf("読んでいません", "読みませんでした", "読みません", "読んでいます"), 0, mt("Use まだ + 〜ていません for 'haven't yet'.", "استخدم まだ + 〜ていません بمعنى «لم أفعل بعد».", "まだ + 〜ていません.", "まだ + 〜ていません.", "まだ + 〜ていません.", "“尚未”用まだ〜ていません。")),
            prerequisites = listOf("g_n5_015", "g_n5_017"),
            relatedIds = listOf("g_n5_017")
        )
    )
}
