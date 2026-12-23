package com.example.data.curriculum.grammar

import com.example.domain.GrammarClassification
import com.example.domain.GrammarLesson
import com.example.domain.JlptLevel

/**
 * 10 Beyond-N1 literary, classical-influenced, academic & native-level grammar patterns.
 * Explicitly classified as PEDAGOGICAL (outside official JLPT bands).
 */
object GrammarBeyondN1 {
    val lessons: List<GrammarLesson> = listOf(
        lesson(
            id = "g_n1p_001", orderIndex = 1, level = JlptLevel.BEYOND_N1,
            name = "〜んばかりに (As If About To)", structure = "V(ない-stem) + んばかりに / んばかりの + N",
            formation = "V(ない-stem) + んばかりだ / に / の (する → せんばかり)", topic = "Literary",
            meaning = mt("as if about to; bursting with", "يكاد أن؛ كما لو كان على وشك", "comme sur le point de", "geradezu als ob", "como a punto de", "简直就要……似的"),
            explanation = mt(
                "Vivid literary expression describing intensity so extreme that an action seems on the brink of happening (e.g., 溢れんばかり = brimming over).",
                "تعبير أدبي بليغ يصف شدة المشهد كأن الفعل على وشك الوقوع.",
                "Expression littéraire vive pour une intensité extrême.",
                "Literarischer Ausdruck für höchste Intensität.",
                "Expresión literaria vívida.",
                "文学修辞，形容程度极深、仿佛马上就要发生某事。"
            ),
            politeForm = "泣かんばかりの様子でした", casualForm = "泣かんばかりだ",
            positiveForm = "〜んばかりに", negativeForm = "N/A",
            conjugations = listOf(
                conj("Adverbial", "割れんばかりに拍手した", "溢れんばかりに注ぐ"),
                conj("Modifier", "溢れんばかりの笑顔", "泣かんばかりの表情")
            ),
            examples = listOf(
                ex("会場は割れんばかりの拍手に包まれた。", "会場[かいじょう]は割[わ]れんばかりの拍手[はくしゅ]に包[つつ]まれた。",
                    mt("The hall was enveloped in applause so thunderous it felt ready to shatter the walls.", "عمّت القاعة موجة تصفيق مدوّية كأنها تكاد تصدّع الجدران.", "La salle fut remplie d'applaudissements à tout rompre.", "Der Saal bebte vor tosendem Applaus.", "La sala estalló en aplausos ensordecedores.", "会场响起了仿佛要震裂屋顶的掌声。"),
                    "Kaijō wa waren bakari no hakushu ni tsutsumareta.")
            ),
            usageSituations = mt("Novels, speeches, evocative essays, sports commentary.", "الروايات والخطب البليغة.", "Romans, discours.", "Romane, Reden.", "Novelas, discursos.", "小说、演讲、精彩评论。"),
            commonMistakes = "Saying *しばかり instead of せんばかり for する.",
            exceptions = "Irregular する becomes せんばかり (今にも爆発せんばかり).",
            similarPatterns = listOf("〜かのように"),
            detailedComparison = "Far more evocative and classical than everyday 〜今にも〜そう.",
            memoryTip = "The archaic negative ん means 'not yet, yet almost!'",
            exercise = exercise("「彼女は（＿＿＿）の笑顔で感謝を伝えた。」",
                listOf("溢れんばかり", "溢れないばかり", "溢れたばかり", "溢れるばかり"), 0,
                mt("溢れんばかりの笑顔 = an overflowing smile.", "溢れんばかりの笑顔 = ابتسامة غامرة.", "溢れんばかり = débordant.", "Überströmendes Lächeln.", "Sonrisa desbordante.", "溢れんばかり＝洋溢着、快要满溢出来。")),
            prerequisites = listOf("g_n1_004"),
            relatedIds = listOf("g_n1p_002"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_002", orderIndex = 2, level = JlptLevel.BEYOND_N1,
            name = "〜ごとき / 〜ごとく (Like / As If — Classical)", structure = "N(の) / V(dict.) + ごとき + N / ごとく",
            formation = "Classical simile: ごとし (pred.) / ごとき (adj.) / ごとく (adv.)", topic = "Classical",
            meaning = mt("like; as; the likes of (literary or humble/dismissive)", "مثل / كـ / أمثالي (أسلوب كلاسيكي)", "tel que; comme (classique)", "wie; meinesgleichen", "como; tal como", "如同……；像……之辈"),
            explanation = mt(
                "Rooted in classical Japanese 如し. Used either as lofty simile ('swifter than lightning' = 稲妻のごとく) or dismissive/humble reference ('the likes of me' = 私ごとき).",
                "جذورها في اليابانية الكلاسيكية؛ تُستخدم للتشبيه البليغ أو التواضع أو الاستصغار (أمثال...).",
                "Issu du japonais classique : comparaison noble ou formule modeste.",
                "Aus dem klassischen Japanisch: Vergleich oder Bescheidenheit.",
                "Del japonés clásico: símil o humildad.",
                "源自古语如し，表比喻“如同……”或自谦/轻蔑“像……之流”。"
            ),
            politeForm = "私ごときにできるでしょうか。", casualForm = "夢のごとく消えた。",
            positiveForm = "〜ごとき / 〜ごとく", negativeForm = "N/A",
            conjugations = listOf(
                conj("Adverbial", "風のごとく去った", "例年ごとく"),
                conj("Modifier", "私ごとき若輩者", "そのようなごときこと")
            ),
            examples = listOf(
                ex("かつての栄華も、今や一場の夢のごとく消え去った。", "かつての栄華[えいが]も、今[いま]や一場[いちじょう]の夢[ゆめ]のごとく消[き]え去[さ]った。",
                    mt("Former glory, too, has now vanished like a fleeting dream.", "وحتى المجد الغابر تلاشى الآن كحلم عابر.", "La gloire passée s'est évanouie comme un rêve.", "Einstiger Glanz verging wie ein flüchtiger Traum.", "La antigua gloria se desvaneció como un sueño.", "昔日的荣华，如今也如一场梦般消散。"),
                    "Katsute no eiga mo, ima ya ichijō no yume no gotoku kiesatta.")
            ),
            usageSituations = mt("Poetry, historical fiction, samurai/classic quotes, humble speeches.", "الشعر والروايات التاريخية وخطب التواضع.", "Poésie, récits historiques.", "Poesie, Historik.", "Poesía y narrativa.", "诗歌、历史文学、古雅表达。"),
            commonMistakes = "Using 〜ごとき for praising someone else (私ごとき is humble; 彼ごとき sounds insulting!).",
            exceptions = "No の before ごとき with some pronouns (私ごとき).",
            similarPatterns = listOf("〜ようだ"),
            detailedComparison = "Modern twin is 〜ようだ / 〜のように; 〜ごとき carries classical grandeur or biting contempt.",
            memoryTip = "Kanji 如 = 'likeness' (same as in 如何 and 如来).",
            exercise = exercise("「未熟な私（＿＿＿）には荷が重すぎます。」",
                listOf("ごとき", "ごとく", "べからず", "ざる"), 0,
                mt("Humble pronoun reference → 私ごとき.", "التواضع مع الضمير ← 私ごとき.", "Formule modeste → 私ごとき.", "Bescheiden → 私ごとき.", "Humildad → 私ごとき.", "自谦表达“像我这样”用私ごとき。")),
            prerequisites = listOf("g_n3_006"),
            relatedIds = listOf("g_n1p_001"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_003", orderIndex = 3, level = JlptLevel.BEYOND_N1,
            name = "〜べからず (Must Not — Classical Edict)", structure = "V(dict.) + べからず (する → すべからず)",
            formation = "V(dict.) + べからず | 〜べからざる + N", topic = "Classical",
            meaning = mt("shall not; must not (prohibitive maxim/sign)", "لا يجوز / يُحظر (أمر كلاسيكي)", "il ne faut point; défense de", "man soll nicht (Gebot)", "no se debe (edicto)", "不可……；切勿……（古语禁令）"),
            explanation = mt(
                "Classical negative imperative seen on traditional stone markers, proverbs, and museum notices (入るべからず = Do not enter). Pre-noun form is 〜べからざる (欠くべからざる = indispensable).",
                "صيغة نهي كلاسيكية تُرى على اللافتات التقليدية والأمثال، وصيغتها قبل الاسم 〜べからざる (لا غنى عنه).",
                "Interdiction classique (panneaux traditionnels, maximes).",
                "Klassisches Verbot (Schilder, Sprichwörter).",
                "Prohibición clásica (carteles, máximas).",
                "古语禁止表达，常见于警示牌及固定词欠くべからざる。"
            ),
            politeForm = "関係者以外、立ち入るべからず。", casualForm = "油断すべからず。",
            positiveForm = "N/A", negativeForm = "〜べからず / 〜べからざる",
            conjugations = listOf(
                conj("Sign / Maxim", "芝生に入るべからず", "忘るべからず"),
                conj("Modifier", "許すべからざる行為", "欠くべからざる存在")
            ),
            examples = listOf(
                ex("彼は我が社の発展に欠くべからざる人材である。", "彼[かれ]は我[わ]が社[しゃ]の発展[はってん]に欠[か]くべからざる人材[じんざい]である。",
                    mt("He is an indispensable talent for our company's growth.", "إنه كفاءة لا غنى عنها لنمو شركتنا.", "Il est un talent indispensable à notre entreprise.", "Er ist für unsere Firma unverzichtbar.", "Es un talento indispensable.", "他是本公司发展不可或缺的人才。"),
                    "Kare wa waga sha no hatten ni kaku bekarazaru jinzai de aru.")
            ),
            usageSituations = mt("Traditional signs, idioms (欠くべからざる), mottos, legal style.", "اللافتات التراثية والحكم والمصطلحات الرسمية.", "Panneaux, devises.", "Schilder, Leitsprüche.", "Lemas y carteles.", "古风告示、成语“不可或缺”、座右铭。"),
            commonMistakes = "Don't use 〜べからず in spoken dialogue (say 〜てはいけません).",
            exceptions = "する → すべからず (classical stem).",
            similarPatterns = listOf("〜てはいけない"),
            detailedComparison = "欠くべからざる literally means 'must not lack' → 'indispensable'.",
            memoryTip = "Classical べし (should) + からず (not) = ancient 'THOU SHALT NOT!'",
            exercise = exercise("「民主主義において、言論の自由は欠く（＿＿＿）権利だ。」",
                listOf("べからざる", "べからず", "んばかり", "ごとき"), 0,
                mt("Before a noun (権利), use べからざる.", "قبل الاسم نستخدم べからざる.", "Devant un nom → べからざる.", "Vor Nomen → べからざる.", "Ante sustantivo → べからざる.", "修饰名词权利，用べからざる。")),
            prerequisites = listOf("g_n5_020", "g_n1_003"),
            relatedIds = listOf("g_n1p_010"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_004", orderIndex = 4, level = JlptLevel.BEYOND_N1,
            name = "〜ずにはおかない (Inevitably Causes)", structure = "V(ない-stem) + ずにはおかない (する → せずには)",
            formation = "V(ない-stem) + ずにはおかない / おかれない", topic = "Literary",
            meaning = mt("cannot fail to; inevitably provokes/moves", "لا بد أن يثير / حتماً يترك أثراً", "ne peut manquer de; suscite à coup sûr", "lässt unweigerlich …", "no puede dejar de provocar", "一定会……；必然引起……"),
            explanation = mt(
                "Elevated expression showing that something is so powerful it inevitably triggers a reaction (e.g., 感動させずにはおかない = cannot fail to move the audience).",
                "تعبير رفيع يصف أثراً قوياً لا بد أن يثير ردة فعل حتمية.",
                "Puissance telle qu'une réaction est inévitable.",
                "Ruft unweigerlich eine Reaktion hervor.",
                "Provoca una reacción inevitable.",
                "书面语，表示事物感染力极强，必然引起某种反应。"
            ),
            politeForm = "観る人を感動させずにはおきません。", casualForm = "罰せずにはおかない。",
            positiveForm = "〜ずにはおかない", negativeForm = "N/A",
            conjugations = listOf(
                conj("General", "考えさせずにはおかない", "驚かせずにはおかない"),
                conj("Irregular する", "解決せずにはおかない", "処罰せずにはおかない")
            ),
            examples = listOf(
                ex("その名演は、聴衆全員を感動させずにはおかなかった。", "その名演[めいえん]は、聴衆全員[ちょうしゅうぜんいん]を感動[かんどう]させずにはおかなかった。",
                    mt("That masterly performance could not fail to move every member of the audience.", "لم يكن ممكناً إلا أن يثير ذلك الأداء البارع مشاعر الجمهور كافة.", "Cette interprétation magistrale émut tout le public.", "Diese Meisterleistung berührte unweigerlich alle.", "Esa actuación emocionó a todo el público.", "那场精彩绝伦的演出令全场观众无不动容。"),
                    "Sono meien wa, chōshū zen'in o kandō sasezu ni wa okanakatta.")
            ),
            usageSituations = mt("Book/film reviews, art criticism, impassioned pledges.", "مراجعات الكتب والأفلام والنقد الفني.", "Critiques d'art, promesses.", "Rezensionen, Kunst.", "Críticas culturales.", "书评影评、艺术鉴赏、坚定誓言。"),
            commonMistakes = "Don't confuse with 〜ずにはいられない (I can't stop myself from feeling/doing).",
            exceptions = "する → せずにはおかない.",
            similarPatterns = listOf("〜ずにはいられない"),
            detailedComparison = "ずにはいられない = speaker's uncontrollable urge. ずにはおかない = irresistible force causing an outcome on others (or speaker's vow).",
            memoryTip = "'Will NOT leave it alone (おかない) without making X happen!'",
            exercise = exercise("「この映画は、見る者に深い問いを投げかけ（＿＿＿）。」",
                listOf("ずにはおかない", "んばかりに", "べからず", "ともなく"), 0,
                mt("Inevitably poses deep questions to viewers → ずにはおかない.", "يثير حتماً تساؤلات عميقة ← ずにはおかない.", "Ne manque pas de → ずにはおかない.", "Wirft unweigerlich auf → ずにはおかない.", "Inevitablemente plantea → ずにはおかない.", "必然引发深刻思考，用ずにはおかない。")),
            prerequisites = listOf("g_n4_022", "g_n3_016"),
            relatedIds = listOf("g_n1p_010"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_005", orderIndex = 5, level = JlptLevel.BEYOND_N1,
            name = "〜をもって (By Means Of / As Of)", structure = "Noun + をもって / をもちまして",
            formation = "N(means/method/date) + をもって", topic = "Academic",
            meaning = mt("by means of; as of / effective on (ceremonial)", "بواسطة / اعتباراً من (رسمي مهيب)", "au moyen de; à compter de", "mittels; mit Wirkung zum", "mediante; a partir de", "以……方式；于……（正式告示）"),
            explanation = mt(
                "Solemn formal twin of で. Marks official deadlines (本日をもって終了 = concludes as of today) or grand means (誠意をもって = with utmost sincerity).",
                "المرادف المهيب لـ で؛ يحدد المواعيد الرسمية الختامية أو الوسائل السامية.",
                "Variante solennelle de で (échéances officielles, moyens).",
                "Feierliches ‚mit‘ / ‚zum‘.",
                "Equivalente solemne de で.",
                "で的高级庄重形式，多用于正式截止日期或态度手段。"
            ),
            politeForm = "本日をもちまして閉店いたします。", casualForm = "誠意をもって対応する。",
            positiveForm = "〜をもって", negativeForm = "N/A",
            conjugations = listOf(
                conj("End date", "今月末をもって廃止する", "以上をもって閉会します"),
                conj("Attitude/Means", "投票をもって決める", "書面をもって通知する")
            ),
            examples = listOf(
                ex("これをもちまして、本日の式典を終了いたします。", "これをもちまして、本日[ほんじつ]の式典[しきてん]を終了[しゅうりょう]いたします。",
                    mt("With this, we formally conclude today's ceremony.", "وبهذا نختتم مراسم اليوم رسمياً.", "Ainsi se conclut la cérémonie d'aujourd'hui.", "Hiermit beenden wir die heutige Zeremonie.", "Con esto concluimos la ceremonia de hoy.", "谨以此宣告今天的典礼正式结束。"),
                    "Kore o mochimashite, honjitsu no shikiten o shūryō itashimasu.")
            ),
            usageSituations = mt("Ceremonial closings, corporate shutdown notices, diplomatic letters.", "اختتام المراسم والبيانات الرسمية.", "Cérémonies, avis officiels.", "Zeremonien, Bekanntmachungen.", "Ceremonias y avisos.", "典礼闭幕、结业/停业通告、公文。"),
            commonMistakes = "Don't say *バスをもって行く (use で for casual daily transport).",
            exceptions = "In ultra-polite speech: 〜をもちまして.",
            similarPatterns = listOf("で"),
            detailedComparison = "をもって elevates simple で into solemn institutional Japanese.",
            memoryTip = "をもって = 'holding X in both hands formally' (持つ!).",
            exercise = exercise("「三月三十一日（＿＿＿）、当サービスを終了いたします。」",
                listOf("をもって", "ごとき", "ともなく", "ながらに"), 0,
                mt("Official effective closing date → をもって.", "تاريخ الإغلاق الرسمي ← をもって.", "Date effective officielle → をもって.", "Stichtag → をもって.", "Fecha efectiva → をもって.", "正式停运日期用をもって。")),
            prerequisites = listOf("g_n5_006"),
            relatedIds = listOf("g_n1_001"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_006", orderIndex = 6, level = JlptLevel.BEYOND_N1,
            name = "〜ならではの (Unique To / Only Possible With)", structure = "Noun + ならではの + Noun / ならではだ",
            formation = "N + ならではの / ならではだ", topic = "Native Nuance",
            meaning = mt("unique to; unmistakably characteristic of", "فريد من نوعه يختص به... وحده", "propre à; unique à", "einzigartig für", "único de; propio de", "只有……才有的；……独具的"),
            explanation = mt(
                "Celebrates an admirable, irreplaceable charm or strength found exclusively in one person, culture, season, or craft (京都ならではの風景).",
                "تحتفي بميزة فريدة أو سحر لا يوجد إلا لدى شخص أو ثقافة أو موسم بعينه.",
                "Met en valeur un charme unique à quelque chose.",
                "Hebt den unverwechselbaren Reiz hervor.",
                "Destaca un encanto único.",
                "赞美某事物、季节、人物所独有的不可替代的魅力。"
            ),
            politeForm = "秋ならではの味覚です。", casualForm = "職人ならではの技だね。",
            positiveForm = "〜ならではの", negativeForm = "N/A",
            conjugations = listOf(
                conj("Modifier", "日本ならではの文化", "ベテランならではの判断"),
                conj("Predicate", "この発想は彼ならではだ", "手仕事ならではだ")
            ),
            examples = listOf(
                ex("これは長年の経験を持つ職人ならではの繊細な技術だ。", "これは長年[ながねん]の経験[けいけん]を持[も]つ職人[しょくにん]ならではの繊細[せんさい]な技術[ぎじゅつ]だ。",
                    mt("This is delicate craftsmanship unique to an artisan with decades of experience.", "هذه حرفية دقيقة لا يتقنها إلا صانع ذو خبرة طويلة.", "Un savoir-faire unique à un artisan expérimenté.", "Einzigartige Handwerkskunst eines Meisterbetriebs.", "Artesanía única de un maestro.", "这是只有拥有多年经验的匠人才具备的精湛手艺。"),
                    "Kore wa naganen no keiken o motsu shokunin nara de wa no sensai na gijutsu da.")
            ),
            usageSituations = mt("Travel writing, food journalism, brand storytelling, high praise.", "أدب السفر والصحافة والثناء الرفيع.", "Tourisme, gastronomie, éloges.", "Reiseberichte, Lob.", "Turismo, elogios.", "旅游宣传、美食评论、高度赞扬。"),
            commonMistakes = "Almost exclusively positive — avoid using 〜ならでは for faults or complaints.",
            exceptions = "Can end a sentence cleanly with ならではだ.",
            similarPatterns = listOf("〜らしい", "〜にかけては"),
            detailedComparison = "らしい = fits the type. ならではの = ONLY this source can create such magic!",
            memoryTip = "'If it's X (なら), then it's exclusively this (では)!'.",
            exercise = exercise("「雪まつりなど、冬（＿＿＿）のイベントが盛りだくさんだ。」",
                listOf("ならでは", "ごとき", "べからず", "たりとも"), 0,
                mt("Events unique to winter → 冬ならではの.", "فعاليات فريدة يختص بها الشتاء ← ならでは.", "Unique à l'hiver → ならでは.", "Einzigartig für den Winter → ならでは.", "Único del invierno → ならでは.", "冬天独有的活动用ならでは。")),
            prerequisites = listOf("g_n4_017", "g_n2_005"),
            relatedIds = listOf("g_n3_005"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_007", orderIndex = 7, level = JlptLevel.BEYOND_N1,
            name = "〜いかんでは (Depending On)", structure = "Noun (の) + いかんでは / いかんによっては",
            formation = "N(の) + いかんでは (variable outcome)", topic = "Academic",
            meaning = mt("depending on (the outcome/nature of)", "تبعاً لـ / وفقاً لما يؤول إليه", "selon; en fonction de l'issue de", "je nachdem, wie … ausfällt", "dependiendo de cómo sea", "视……情况而定；取决于……"),
            explanation = mt(
                "Contrasts directly with 〜いかんによらず! Says the final outcome (often serious, like cancellation or promotion) hinges on how X turns out.",
                "عكس 〜いかんによらず تماماً؛ فالنتيجة النهائية تتوقف على مآل المتغيّر.",
                "L'issue dépend entièrement de X.",
                "Das Ergebnis hängt maßgeblich von X ab.",
                "El resultado depende de X.",
                "与いかんによらず相反，强调结果完全取决于某项条件。"
            ),
            politeForm = "対応いかんでは、契約を見直します。", casualForm = "結果いかんでは中止だ。",
            positiveForm = "〜いかんでは", negativeForm = "N/A",
            conjugations = listOf(
                conj("Formal", "検査結果のいかんによっては", "交渉いかんでは")
            ),
            examples = listOf(
                ex("今後の対応いかんでは、計画の撤回も検討せざるを得ない。", "今後[こんご]の対応[たいおう]いかんでは、計画[けいかく]の撤回[てっかい]も検討[けんとう]せざるを得[え]ない。",
                    mt("Depending on how things are handled from here, we may have to consider withdrawing the plan.", "تبعاً لطريقة التعامل القادمة، قد نضطر للنظر في سحب الخطة.", "Selon la suite donnée, nous pourrions retirer le plan.", "Je nach weiterem Vorgehen müssen wir den Plan zurückziehen.", "Según cómo se gestione, podríamos retirar el plan.", "视今后的应对情况，我们或许不得不考虑撤回计划。"),
                    "Kongo no taiō ikan de wa, keikaku no tekkai mo kentō sezaru o enai.")
            ),
            usageSituations = mt("Diplomatic warnings, business negotiations, medical prognoses.", "التحذيرات الدبلوماسية ومفاوضات الأعمال.", "Négociations, diplomatie.", "Verhandlungen.", "Negociaciones.", "外交表态、商务谈判、严肃预警。"),
            commonMistakes = "Don't confuse with 〜いかんによらず (regardless of!).",
            exceptions = "の before いかん is optional (結果いかんでは / 結果のいかんでは).",
            similarPatterns = listOf("〜いかんによらず", "〜に応じて"),
            detailedComparison = "いかんによらず = X doesn't matter. いかんでは = X decides everything!",
            memoryTip = "では highlights the fork in the road!",
            exercise = exercise("「天候（＿＿＿）では、開催を見送る可能性もある。」",
                listOf("いかん", "ばかり", "ごとき", "つつ"), 0,
                mt("Depending on weather → 天候いかんでは.", "تبعاً للطقس ← 天候いかんでは.", "Selon la météo → 天候いかんでは.", "Je nach Wetter → 天候いかんでは.", "Según el clima → 天候いかんでは.", "视天气情况而定，用天候いかんでは。")),
            prerequisites = listOf("g_n1_010"),
            relatedIds = listOf("g_n1_010"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_008", orderIndex = 8, level = JlptLevel.BEYOND_N1,
            name = "〜といえども (Even Though — Lofty)", structure = "Noun / Plain clause + といえども",
            formation = "N / V(plain) + といえども (even someone as great as X)", topic = "Literary",
            meaning = mt("even though; even (someone/something as high as X)", "حتى وإن كان / رغم عظمة أو مكانة", "bien que; même s'il s'agit de", "selbst wenn; auch wenn", "incluso tratándose de", "纵然……也……；即使是……"),
            explanation = mt(
                "Solemn literary concession acknowledging someone's impressive status or truth while insisting on an exception or principle.",
                "استدراك أدبي مهيب يعترف بمكانة رفيعة لكنه يثبت مبدأً أو استثناءً فوقها.",
                "Concession solennelle face à une autorité ou vérité.",
                "Erhabene Einschränkung trotz hoher Stellung.",
                "Concesión solemne.",
                "庄重古雅的让步，承认身份或事实但强调例外。"
            ),
            politeForm = "専門家といえども間違うことはあります。", casualForm = "王といえども法の上には立てない。",
            positiveForm = "〜といえども", negativeForm = "N/A",
            conjugations = listOf(
                conj("Noun", "天才といえども", "親といえども"),
                conj("Verb", "忙しいといえども", "知っているといえども")
            ),
            examples = listOf(
                ex("いかに優秀な指導者といえども、一人で全てを成し遂げることはできない。", "いかに優秀[ゆうしゅう]な指導者[しどうしゃ]といえども、一人[ひとり]で全[すべ]てを成[な]し遂[と]げることはできない。",
                    mt("No matter how brilliant a leader may be, one person cannot accomplish everything alone.", "مهما كان القائد بارعاً، لا يمكنه إنجاز كل شيء وحده.", "Aussi brillant soit un chef, il ne peut tout accomplir seul.", "Selbst der beste Anführer schafft nicht alles allein.", "Incluso un líder brillante no puede hacerlo todo solo.", "无论多么优秀的领导者，也无法独自成就一切。"),
                    "Ikani yūshū na shidōsha to iedomo, hitori de subete o nashitogeru koto wa dekinai.")
            ),
            usageSituations = mt("Philosophy, essays, legal principles, historical commentary.", "الفلسفة والمقالات والمبادئ القانونية.", "Essais, droit, philosophie.", "Philosophie, Essays.", "Ensayos y derecho.", "哲理、社论、法理箴言。"),
            commonMistakes = "Far too elevated for casual chat (use 〜でも or 〜ても).",
            exceptions = "Often paired with いかに / どんなに.",
            similarPatterns = listOf("〜にもかかわらず", "〜ても"),
            detailedComparison = "〜ても = neutral everyday. 〜といえども = timeless, weighty maxim.",
            memoryTip = "'Even though one might say (言えども) X...'",
            exercise = exercise("「いかにプロ（＿＿＿）、ミスを完全に防ぐことは難しい。」",
                listOf("といえども", "ごとき", "ならでは", "をもって"), 0,
                mt("Even if one is a pro → プロといえども.", "حتى وإن كان محترفاً ← プロといえども.", "Même un pro → プロといえども.", "Selbst ein Profi → プロといえども.", "Incluso un profesional → プロといえども.", "即使是专业人士，用プロといえども。")),
            prerequisites = listOf("g_n2_001", "g_n3_013"),
            relatedIds = listOf("g_n2_001"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_009", orderIndex = 9, level = JlptLevel.BEYOND_N1,
            name = "〜なきにしもあらず (Not Entirely Absent)", structure = "Noun / Clause + なきにしもあらず",
            formation = "Classical triple-nuanced idiom: 'not without possibility'", topic = "Idioms",
            meaning = mt("is not entirely impossible; there is still a slim chance", "ليس معدوماً تماماً؛ ثمة احتمال ضئيل", "ne pas être totalement exclu", "nicht völlig ausgeschlossen", "no del todo imposible", "并非完全没有（仍有一线可能）"),
            explanation = mt(
                "Classical idiomatic understatement combining archaic なき (nonexistent) + しも + あらず (is not) to admit a small, delicate possibility.",
                "تعبير اصطلاحي كلاسيكي بليغ يُقرّ بوجود احتمال ضئيل غير معدوم.",
                "Litote classique admettant une mince possibilité.",
                "Klassische Untertreibung für eine geringe Chance.",
                "Expresión clásica para una ligera posibilidad.",
                "古语固定成语，表示“并非完全不可能/并非没有”。"
            ),
            politeForm = "成功の可能性もなきにしもあらずです。", casualForm = "問題もなきにしもあらず。",
            positiveForm = "〜なきにしもあらず", negativeForm = "N/A",
            conjugations = listOf(
                conj("Idiom", "逆転の目もなきにしもあらず", "懸念がなきにしもあらず")
            ),
            examples = listOf(
                ex("条件次第では、合意に至る可能性もなきにしもあらずだ。", "条件次第[じょうけんしだい]では、合意[ごうい]に至[いた]る可能性[かのうせい]もなきにしもあらずだ。",
                    mt("Depending on the terms, reaching an agreement is not entirely out of the question.", "اعتماداً على الشروط، فإن احتمال التوصل لاتفاق ليس معدوماً تماماً.", "Selon les conditions, un accord n'est pas exclu.", "Je nach Bedingungen ist eine Einigung nicht ausgeschlossen.", "Según las condiciones, no se descarta un acuerdo.", "视条件而定，达成协议也并非完全没有可能。"),
                    "Jōken shidai de wa, gōi ni itaru kanōsei mo naki ni shi mo arazu da.")
            ),
            usageSituations = mt("Literary essays, witty understatement, formal speculation.", "المقالات الأدبية والتكهنات الرسمية الذكية.", "Essais, litote.", "Essays, Untertreibung.", "Ensayos y matices.", "书面随笔、幽默委婉表达。"),
            commonMistakes = "Fixed phrase — do not try to conjugate 〜なき into modern ない.",
            exceptions = "Almost always paired with も before なきにしもあらず.",
            similarPatterns = listOf("〜ないことはない"),
            detailedComparison = "Modern casual twin is 〜ないことはない; なきにしもあらず sounds wry, cultured, and classical.",
            memoryTip = "'Not-being (なき) is NOT (あらず) strictly the case!'",
            exercise = exercise("「厳しい状況だが、逆転の道も（＿＿＿）。」",
                listOf("なきにしもあらずだ", "べからずだ", "ごときだ", "をもってだ"), 0,
                mt("Slim possibility remains → なきにしもあらずだ.", "لا يزال هناك أمل ضئيل ← なきにしもあらず.", "Pas totalement exclu → なきにしもあらず.", "Nicht völlig ausgeschlossen → なきにしもあらず.", "No descartable → なきにしもあらず.", "并非全无希望，用なきにしもあらず。")),
            prerequisites = listOf("g_n2_012"),
            relatedIds = listOf("g_n2_012"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_010", orderIndex = 10, level = JlptLevel.BEYOND_N1,
            name = "〜ざる (Classical Negative Modifier)", structure = "V(ない-stem) + ざる + Noun (する → せざる)",
            formation = "V(ない-stem) + ざる + N (e.g., 招かれざる客, 知られざる)", topic = "Classical",
            meaning = mt("un- / not (classical negative attribute before nouns)", "الذي لم / غير (نعت نفي كلاسيكي)", "non- / qui ne … pas (classique)", "un- / nicht (klassisch)", "no / sin (clásico)", "未……的；不……的（古语否定）"),
            explanation = mt(
                "Modern Japanese preserves classical ざる inside rich idioms, book titles, and formal prose: 知られざる歴史 (untold history), 招かれざる客 (uninvited guest), 予期せざる事態 (unforeseen crisis).",
                "تحتفظ اليابانية المعاصرة بالصيغة الكلاسيكية ざる في تعبيرات بليغة مثل (تاريخ غير معروف) و(ضيف غير مدعو).",
                "Préservé dans des expressions célèbres (知られざる, 招かれざる).",
                "Erhalten in festen Ausdrücken (unbekannt, ungebeten).",
                "Conservado en expresiones fijas cultas.",
                "古语否定连体形，活跃于知られざる、招かれざる等书面固定词中。"
            ),
            politeForm = "予期せざる事態が発生しました。", casualForm = "知られざる名店。",
            positiveForm = "N/A", negativeForm = "〜ざる + N",
            conjugations = listOf(
                conj("Fixed idioms", "招かれざる客", "知られざる真実"),
                conj("Formal prose", "認めざる者", "予期せざる出来事")
            ),
            examples = listOf(
                ex("そのドキュメンタリーは、知られざる深海の世界を映し出した。", "そのドキュメンタリーは、知[し]られざる深海[しんかい]の世界[せかい]を映[うつ]し出[だ]した。",
                    mt("The documentary revealed the untold, hidden world of the deep sea.", "كشف الفيلم الوثائقي عن عالم الأعماق المجهول.", "Le documentaire a révélé le monde méconnu des abysses.", "Die Doku zeigte die unbekannte Tiefseewelt.", "El documental reveló el mundo desconocido abisal.", "这部纪录片展现了鲜为人知的深海世界。"),
                    "Sono dokyumentarī wa, shirarezaru shinkai no sekai o utsushidashita.")
            ),
            usageSituations = mt("Documentaries, news headlines, literature, formal idioms.", "الوثائقيات والعناوين والأدب.", "Documentaires, littérature.", "Dokus, Literatur.", "Documentales, literatura.", "纪录片、新闻标题、文学修辞。"),
            commonMistakes = "Avoid attaching ざる to random spoken verbs — stick to established idioms & formal prose.",
            exceptions = "Also forms ざるを得ない and べからざる.",
            similarPatterns = listOf("〜ざるを得ない", "〜べからず"),
            detailedComparison = "知られない歴史 is plain modern; 知られざる歴史 adds documentary grandeur.",
            memoryTip = "ざる = the classical ancestor of modern ない!",
            exercise = exercise("「彼は物語の中で『（＿＿＿）客』と呼ばれている。」",
                listOf("招かれざる", "招かれない", "招くんばかり", "招くごとき"), 0,
                mt("Famous literary idiom: 招かれざる客 (uninvited guest).", "التعبير الأدبي الشهير: 招かれざる客.", "Expression célèbre : 招かれざる客.", "Bekanntes Idiom: 招かれざる客.", "Expresión célebre: 招かれざる客.", "经典惯用表达：招かれざる客（不速之客）。")),
            prerequisites = listOf("g_n3_016", "g_n1p_003"),
            relatedIds = listOf("g_n3_016", "g_n1p_003", "g_n1p_004"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_011",
            orderIndex = 11,
            level = JlptLevel.BEYOND_N1,
            name = "〜や否や (No Sooner Than / The Instant)",
            structure = "V(dict.) + や否や (やいなや)",
            formation = "Dictionary-form verb + や否や + immediate subsequent event",
            topic = "Literary Grammar",
            meaning = mt(
                "No sooner than; the instant (whether or not action A has even completed, B occurs).",
                "ما إن... حتى...؛ في التو واللحظة التي (بلا أدنى تأخير).",
                "À peine... que... ; aussitôt que (style littéraire).",
                "Kaum dass...; sobald (literarischer Stil).",
                "Apenas... cuando... (estilo literario).",
                "刚一……就……；一……便……（书面文学表达）。"
            ),
            explanation = mt(
                "Combining the classical listing particle や with 否や ('or not'), this elevated literary expression emphasizes zero gap between two actions — B erupts almost before A finishes. Often used in literature and dramatic journalism.",
                "تعبير أدبي راقٍ يجمع بين や و否や (أم لا)، لإبراز سرعة تتابع الحدثين دون أدنى فاصل زمني.",
                "Forme littéraire associant や et 否や (« ou non ») pour souligner l'instantanéité absolue entre deux faits.",
                "Literarische Wendung aus や und 否や („oder nicht“): betont unmittelbare Abfolge ohne Pause.",
                "Expresión literaria que combina や e 否や para enfatizar simultaneidad instantánea.",
                "结合古语助词や与否や（是否），强调两个动作几乎零间隔瞬间发生，多见于文学与新闻。"
            ),
            politeForm = "ベルが鳴るや否や、生徒たちは走り出しました。",
            casualForm = "ベルが鳴るや否や、生徒たちは走り出した。",
            positiveForm = "姿を見るや否や、涙があふれ出した。",
            negativeForm = "N/A (always pairs affirmative V-dict + rapid event).",
            conjugations = listOf(
                conj("Narrative", "ドアが開くや否や", "開くや否や"),
                conj("Kana form", "聞くやいなや", "聞くやいなや")
            ),
            examples = listOf(
                ex("幕が上がるや否や、会場は大きな拍手に包まれた。", "幕[まく]が上[あ]がるや否[いな]や、会場[かいじょう]は大[おお]きな拍手[はくしゅ]に包[つつ]まれた。",
                    mt("No sooner did the curtain rise than the hall erupted in applause.", "ما إن ارتفع الستار حتى دوّت القاعة بالتصفيق.", "À peine le rideau levé, la salle applaudit chaleureusement.", "Kaum hob sich der Vorhang, brandete Beifall auf.", "Apenas se levantó el telón, la sala estalló en aplausos.", "帷幕刚一拉开，会场便响起热烈的掌声。"),
                    "Maku ga agaru ya ina ya, kaijō wa ōkina hakushu ni tsutsumareta.")
            ),
            usageSituations = mt("Literature, sports broadcasts, dramatic reporting, historical prose.", "الأدب والتعليق الرياضي والسرد الدرامي.", "Littérature, récits dramatiques.", "Literatur, Reportagen.", "Literatura, crónicas.", "文学作品、体育解说、新闻特写。"),
            commonMistakes = "Always use dictionary form before や否や (NOT た-form: *開いたや否や is wrong).",
            exceptions = "In journalistic style, the shortened 〜や also appears (見るや飛び出した).",
            similarPatterns = listOf("〜が早いか", "〜たとたん", "〜そばから"),
            detailedComparison = "〜たとたん = everyday surprise. 〜が早いか / 〜や否や = dramatic literary immediacy (や否や sounds even more elevated).",
            memoryTip = "否 (no) — before you can even ask 'did it happen or not?', B already hit!",
            exercise = exercise("「合図が鳴る（＿＿＿）、選手たちは一斉に飛び出した。」",
                listOf("や否や", "たとたん", "ばかりか", "ことながら"), 0,
                mt("Dictionary verb 鳴る takes や否や (たとたん requires た-form!).", "الفعل في صيغة القاموس 鳴る يأخذ や否や.", "Forme dictionnaire → や否や.", "Wörterbuchform → や否や.", "Forma diccionario → や否や.", "辞书形鳴る后接や否や（たとたん需接た形）。")),
            prerequisites = listOf("g_n1_011", "g_n1p_003"),
            relatedIds = listOf("g_n1_011", "g_n3_023"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_012",
            orderIndex = 12,
            level = JlptLevel.BEYOND_N1,
            name = "〜に足る (Worthy Of / Sufficient To)",
            structure = "V(dict.) / Noun + に足る (にたる / にたりる)",
            formation = "Dictionary-form verb (信じる, 尊敬する, 見る) or Noun (信頼, 評価) + に足る",
            topic = "Classical Influence",
            meaning = mt(
                "Worthy of; sufficient to; deserving of (elevated appraisal).",
                "جدير بـ؛ كافٍ لـ؛ يستحقّ (تقييم رفيع المستوى).",
                "Digne de ; suffisant pour (registre soutenu).",
                "Wert zu; ausreichend für (gehoben).",
                "Digno de; suficiente para (registro elevado).",
                "值得……；足以……（书面雅语评价）。"
            ),
            explanation = mt(
                "Derived from classical verb 足る (to be sufficient/worthy), this crisp formal construction evaluates whether someone or something meets a high standard (e.g., 信頼に足る人物 = a trustworthy person; 取るに足らない = trivial/unworthy of notice).",
                "مشتقّة من الفعل الكلاسيكي 足る (يكفي/يستحق)، وتُستخدم لتقييم جدارة شخص أو شيء بمعيار رفيع مثل (شخص جدير بالثقة).",
                "Issu du verbe classique 足る (« suffire »), évalue si quelqu'un ou quelque chose est digne d'estime.",
                "Vom klassischen Verb 足る („genügen“): drückt Würdigkeit auf gehobenem Niveau aus.",
                "Derivado del verbo clásico 足る, expresa mérito o suficiencia en registro formal.",
                "源于古语动词足る（足够/值得），用于正式评价某人或某事是否够格，常见于固定表达如信頼に足る、取るに足らない。"
            ),
            politeForm = "彼は心から信頼するに足る人物です。",
            casualForm = "彼は心から信頼するに足る人物だ。",
            positiveForm = "一読に足る価値ある論文です。",
            negativeForm = "それは取るに足らない些細な問題だ。",
            conjugations = listOf(
                conj("Positive", "信頼に足る / 信じるに足る", "信頼に足る"),
                conj("Negative idiom", "取るに足らない (trivial)", "取るに足らない"),
                conj("Literary neg.", "論じるに足らず", "論じるに足らず")
            ),
            examples = listOf(
                ex("その指摘は十分に検討するに足る重要な論点だ。", "その指摘[してき]は十分[じゅうぶん]に検討[けんとう]するに足[た]る重要[じゅうよう]な論点[ろんてん]だ。",
                    mt("That observation is a major point well worth thorough examination.", "تلك الملاحظة نقطة جوهرية جديرة بالدراسة المتعمّقة.", "Cette remarque est un point majeur digne d'un examen sérieux.", "Dieser Hinweis ist ein wichtiger Punkt, der genaue Prüfung verdient.", "Esa observación es un punto clave digno de análisis profundo.", "这一指出是完全值得深入研究的重要论点。"),
                    "Sono shiteki wa jūbun ni kentō suru ni taru jūyō na ronten da.")
            ),
            usageSituations = mt("Academic peer reviews, formal endorsements, legal/editorial commentary.", "المراجعات الأكاديمية والتزكيات الرسمية والصحافة الجادة.", "Évaluations académiques, presse sérieuse.", "Akademische Gutachten, Leitartikel.", "Crítica académica, editoriales.", "学术评议、正式推荐、评论文章。"),
            commonMistakes = "Don't attach 〜に足る to ordinary daily verbs like 食べる; keep it for evaluative verbs (信じる, 尊敬する, 検討する, 取る).",
            exceptions = "The negative idiom 取るに足らない (insignificant/trivial) is even more frequent than positive forms.",
            similarPatterns = listOf("〜に堪えない", "〜に値する"),
            detailedComparison = "〜に値する = 'deserves (neutral/evaluative)'. 〜に足る = crisper classical tone, very strong in the idiom 取るに足らない.",
            memoryTip = "足る (enough/worthy): measures whether it fills the bar of respect!",
            exercise = exercise("「そんな根拠のない噂など、全く取るに（＿＿＿）。」",
                listOf("足らない", "及ばない", "かたくない", "やまない"), 0,
                mt("Famous idiom 取るに足らない = not even worth picking up / trivial.", "التعبير الشهير 取るに足らない = تافه لا يستحق الالتفات.", "Idiom célèbre : 取るに足らない.", "Idiom: 取るに足らない.", "Idiom: 取るに足らない.", "经典习语：取るに足らない（微不足道）。")),
            prerequisites = listOf("g_n1_007", "g_n1p_003"),
            relatedIds = listOf("g_n1_007", "g_n1p_010"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_013",
            orderIndex = 13,
            level = JlptLevel.BEYOND_N1,
            name = "〜まじき (Unbecoming Of / Unforgivable For)",
            structure = "V(dict.) / する + まじき + Noun",
            formation = "Attach the classical negative auxiliary まじき to dictionary-form verbs (or する/ある)",
            topic = "Moral Judgment",
            meaning = mt(
                "Must never do; utterly unbecoming of; unforgivable for someone in a role.",
                "لا يليق مطلقاً بـ؛ غير مقبول لمن يشغل هذا المنصب.",
                "Indigne de ; impardonnable pour.",
                "Unvereinbar mit; unverzeihlich für.",
                "Indigno de; imperdonable para.",
                "绝不该……；有失……身份（古典强烈谴责）。"
            ),
            explanation = mt(
                "Classical modifier derived from まじ, delivering harsh moral condemnation against actions that betray one's profession or ethics (e.g., 教師としてあるまじき行為).",
                "أداة كلاسيكية تفيد الإدانة الأخلاقية الشديدة لتصرف يخالف أخلاقيات المهنة أو المنصب.",
                "Modificateur classique exprimant une condamnation morale sévère.",
                "Klassische Form zur scharfen moralischen Verurteilung.",
                "Modificador clásico que expresa dura condena moral.",
                "源自古典助动词まじ，常用于严厉谴责违背职业道德或身份的行为（如あるまじき行為）。"
            ),
            politeForm = "それは教育者としてあるまじき発言です。",
            casualForm = "許すまじき裏切りだ。",
            positiveForm = "人としてあるまじき行為である。",
            negativeForm = "プロにあるまじき不注意だった。",
            conjugations = listOf(
                conj("Fixed classic", "あるまじき行為", "あるまじき行為"),
                conj("Unforgivable", "許すまじき罪", "許すまじき罪"),
                conj("Neglect", "見過ごすまじき点", "見過ごすまじき点"),
                conj("With する", "するまじき発言", "するまじき発言")
            ),
            examples = listOf(
                ex("顧客情報を漏らすなど、専門家としてあるまじき行為だ。", "顧客[こきゃく]情報[じょうほう]を漏[も]らすなど、専門家[せんもんか]としてあるまじき行為[こうい]だ。",
                    mt("Leaking customer data is utterly unbecoming of a specialist.", "تسريب بيانات العملاء تصرّف لا يليق إطلاقاً بمتخصص.", "Divulguer des données clients est indigne d'un spécialiste.", "Kundendaten preiszugeben ist eines Fachmanns unwürdig.", "Filtrar datos de clientes es indigno de un especialista.", "泄露客户信息是有失专业身份的行为。"),
                    "Kokyaku jōhō o morasu nado, senmonka toshite arumajiki kōi da."),
                ex("いかなる理由があろうと、許すまじき行為である。", "いかなる理由[りゆう]があろうと、許[ゆる]すまじき行為[こうい]である。",
                    mt("Whatever the reason, it is an unforgivable act.", "مهما كان السبب، فهو عمل لا يُغتفر.", "Quelle qu'en soit la raison, c'est un acte impardonnable.", "Ungeachtet des Grundes ist das unverzeihlich.", "Sea cual sea la razón, es un acto imperdonable.", "无论有何理由，都是不可原谅的行为。"),
                    "Ikanaru riyū ga arō to, yurusu majiki kōi de aru.")
            ),
            usageSituations = mt("Editorial condemnation, legal/ethical rulings, historical drama, and stern criticism.", "الإدانة في الافتتاحيات والأحكام الأخلاقية والدراما التاريخية.", "Éditoriaux, éthique, drame historique.", "Leitartikel, Ethik, historische Dramen.", "Editoriales, ética, drama histórico.", "社论谴责、职业伦理批判、历史剧台词。"),
            commonMistakes = "Always goes before a noun (行為, 発言, 態度, 罪); never ends a modern sentence directly as 〜まじき。",
            exceptions = "Almost always seen in set phrases あるまじき and 許すまじき.",
            similarPatterns = listOf("〜べからず", "〜てはいけない"),
            detailedComparison = "〜べからず = formal ban/edict ('must not'). 〜まじき = moral indictment modifying a noun ('unforgivable act').",
            memoryTip = "あるまじき = 'should NOT even exist in this role!'.",
            exercise = exercise("「医師として（＿＿＿）怠慢であり、厳正な処分が下された。」",
                listOf("あるまじき", "なるまじき", "べからず", "やまない"), 0,
                mt("Classic moral condemnation before noun 怠慢 → あるまじき.", "إدانة أخلاقية قبل اسم 怠慢 ← あるまじき.", "Condamnation morale → あるまじき.", "Moralisches Urteil → あるまじき.", "Condena moral → あるまじき.", "修饰名词表示“作为医生绝不该有的疏忽”用あるまじき。")),
            prerequisites = listOf("g_n1p_003"),
            relatedIds = listOf("g_n1p_003", "g_n1p_010"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_014",
            orderIndex = 14,
            level = JlptLevel.BEYOND_N1,
            name = "〜の極み (The Height / Pinnacle Of)",
            structure = "Noun (Emotion / Quality) + の極み",
            formation = "Attach の極み to abstract nouns like 幸甚, 贅沢, 遺憾, 退屈, or 光栄",
            topic = "Emphasis",
            meaning = mt(
                "The height of; the pinnacle of; extreme (formal/literary).",
                "قمة؛ ذروة؛ منتهى (أسلوب أدبي ورسمي).",
                "Le comble de ; l'apogée de.",
                "Der Gipfel an; das Höchstmaß an.",
                "El colmo de; la cima de.",
                "……之极；至高的……（书面高雅表达）。"
            ),
            explanation = mt(
                "Elevated noun-phrase counterpart to 〜極まりない, crowning abstract nouns such as joy, honor, regret, or extravagance.",
                "صيغة اسمية راقية تقابل 〜極まりない لإبراز ذروة المشاعر أو الصفات المجردة.",
                "Équivalent nominal soutenu de 〜極まりない pour le summum d'un sentiment ou d'une qualité.",
                "Gehobenes nominales Gegenstück zu 〜極まりない.",
                "Equivalente nominal elevado de 〜極まりない.",
                "〜極まりない的名词化文雅表达，常用于表达极致的荣誉、遗憾、奢侈或愉悦。"
            ),
            politeForm = "お招きに預かり、光栄の極みでございます。",
            casualForm = "まさに贅沢の極みだ。",
            positiveForm = "ご満足いただけましたら幸甚の極みです。",
            negativeForm = "信頼を裏切るなど、遺憾の極みである。",
            conjugations = listOf(
                conj("Honor", "光栄の極み", "光栄の極み"),
                conj("Regret", "遺憾の極み", "遺憾の極み"),
                conj("Luxury", "贅沢の極み", "贅沢の極み"),
                conj("Gratitude", "感激の極み", "感激の極み")
            ),
            examples = listOf(
                ex("このような栄誉ある賞をいただき、光栄の極みです。", "このような栄誉[えいよ]ある賞[しょう]をいただき、光栄[こうえい]の極[きわ]みです。",
                    mt("Receiving such a prestigious award is the pinnacle of honor.", "تسلّم هذه الجائزة المرموقة هو غاية الشرف.", "Recevoir un prix aussi prestigieux est un honneur suprême.", "Diese Auszeichnung zu erhalten ist die höchste Ehre.", "Recibir este premio es el máximo honor.", "获颁如此崇高的奖项，实属无上荣幸。"),
                    "Kono yō na eiyo aru shō o itadaki, kōei no kiwami desu."),
                ex("温泉に入って郷土料理を味わうのは、まさに贅沢の極みだ。", "温泉[おんせん]に入[はい]って郷土[きょうど]料理[りょうり]を味[あじ]わうのは、まさに贅沢[ぜいたく]の極[きわ]みだ。",
                    mt("Soaking in a hot spring and savoring local cuisine is sheer luxury.", "الاستجمام في الينابيع الساخنة وتذوق المأكولات المحلية قمة الترف.", "Profiter d'une source chaude et de la cuisine locale est le comble du luxe.", "Therme und Regionalküche zu genießen ist purer Luxus.", "Disfrutar de aguas termales y comida local es puro lujo.", "泡着温泉品尝乡土料理，简直是极致享受。"),
                    "Onsen ni haitte kyōdo ryōri o ajiwau no wa, masani zeitaku no kiwami da.")
            ),
            usageSituations = mt("Award speeches, formal letters, travel reviews, and dramatic commentary.", "خطابات التكريم والرسائل الرسمية والتعليقات الأدبية.", "Discours, lettres formelles, récits.", "Dankesreden, formelle Briefe, Kommentare.", "Discursos, cartas formales, crónicas.", "颁奖致辞、正式书信、美食旅行赞叹与社论。"),
            commonMistakes = "Use with nouns only (光栄の極み), not な-adjectives directly (say 無礼極まりない instead of 無礼なの極み).",
            exceptions = "Very idiomatic with 幸い/幸甚, 光栄, 遺憾, 贅沢, 退屈.",
            similarPatterns = listOf("〜極まりない", "〜至極"),
            detailedComparison = "〜極まりない acts as an adjective predicate. 〜の極み frames the extreme emotion as a majestic noun.",
            memoryTip = "極 (extreme/pole) + み = 'the very summit peak!'",
            exercise = exercise("「多くの先輩方に支えられ、優勝できたことは感激の（＿＿＿）です。」",
                listOf("極み", "限り", "至り", "あまり"), 0,
                mt("Set literary phrase 感激の極み = the height of emotion/gratitude.", "التعبير الأدبي 感激の極み = قمة التأثّر والامتنان.", "Expression figée : 感激の極み.", "Feste Wendung: 感激の極み.", "Expresión fija: 感激の極み.", "固定表达感激の極み，表示“感激之极”。")),
            prerequisites = listOf("g_n1_006"),
            relatedIds = listOf("g_n1_006"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_015",
            orderIndex = 15,
            level = JlptLevel.BEYOND_N1,
            name = "〜とて (Even If / Even — Classical)",
            structure = "Noun / Plain form / V(た) + とて",
            formation = "Attach とて to nouns, plain clauses, or interrogatives (誰とて, いかなる理由とて)",
            topic = "Concession",
            meaning = mt(
                "Even; even if; not even (elevated classical equivalent of 〜ても / 〜としても).",
                "حتى؛ حتى لو (مقابل كلاسيكي رفيع لـ 〜ても).",
                "Même ; quand bien même (forme classique soutenue).",
                "Selbst; selbst wenn (klassisch-gehoben).",
                "Incluso; aun si (forma clásica elevada).",
                "即使……也；哪怕是……（古典书面语）。"
            ),
            explanation = mt(
                "Archaic literary particle adding gravitas to concession, especially common in formal writing and set phrases such as 誰とて (no matter who) or 一瞬とて (not even an instant).",
                "أداة كلاسيكية تمنح أسلوب الشرط المعارض وقاراً، وترد كثيراً مع 誰とて و一瞬とて.",
                "Particule littéraire donnant de la solennité à la concession.",
                "Gehobene literarische Partikel für Konzessivsätze.",
                "Partícula clásica que aporta solemnidad a la concesión.",
                "文雅的古典助词，用于强调让步，常见于誰とて、一瞬とて等固定搭配。"
            ),
            politeForm = "いかなる天才とて、努力なしに成功は収められません。",
            casualForm = "たとえ雨とて、予定は変更しない。",
            positiveForm = "誰とて失敗を恐れるものである。",
            negativeForm = "一時とて油断は許されない。",
            conjugations = listOf(
                conj("Anyone", "誰とて〜ない", "誰とて〜ない"),
                conj("Even a moment", "一瞬とて", "一瞬とて"),
                conj("Even a king", "王とて", "王とて"),
                conj("Even if said", "〜したとて", "〜したとて")
            ),
            examples = listOf(
                ex("どれほど優れた専門家とて、将来のすべてを見通すことはできない。", "どれほど優[すぐ]れた専門家[せんもんか]とて、将来[しょうらい]のすべてを見通[みとお]すことはできない。",
                    mt("No matter how brilliant an expert may be, they cannot foresee everything.", "مهما كان الخبير بارعاً، لا يمكنه التنبؤ بكل ما في المستقبل.", "Aussi brillant soit-il, nul expert ne peut tout prévoir.", "Selbst der beste Experte kann nicht alles vorhersehen.", "Por brillante que sea un experto, no puede preverlo todo.", "无论多么出色的专家，也无法预见未来的一切。"),
                    "Dorehodo sugureta senmonka tote, shōrai no subete o mitōsu koto wa dekinai."),
                ex("戦いの最中は、一瞬とて気を緩めることはできない。", "戦[たたか]いの最中[さいちゅう]は、一瞬[いっしゅん]とて気[き]を緩[ゆる]めることはできない。",
                    mt("In the heat of battle, one cannot let their guard down for even an instant.", "في خضم المعركة لا يجوز الغفلة ولو للحظة واحدة.", "Au cœur de la bataille, on ne peut relâcher son attention un seul instant.", "Im Gefecht darf man keine Sekunde unachtsam sein.", "En plena batalla no se puede bajar la guardia ni un instante.", "在激战之中，哪怕一瞬间也不能松懈。"),
                    "Tatakai no saichū wa, isshun tote ki o yurumeru koto wa dekinai.")
            ),
            usageSituations = mt("Literature, proverbs, philosophical essays, and solemn speeches.", "الأدب والأمثال والمقالات الفلسفية والخطابات المهيبة.", "Littérature, proverbes, essais.", "Literatur, Sprichwörter, Essays.", "Literatura, proverbios, ensayos.", "文学作品、格言、哲学随笔及庄重致辞。"),
            commonMistakes = "Avoid in everyday casual speech; sounds overly theatrical outside formal prose or quoted proverbs.",
            exceptions = "Also occasionally expresses a quotation/reason ('thinking that…') in pure classical texts.",
            similarPatterns = listOf("〜といえども", "〜たりとも"),
            detailedComparison = "〜といえども = formal 'even though X is true'. 〜とて = crisper poetic 'even X / even for a moment'.",
            memoryTip = "Classic contraction of として/といっても → sharp, stately 〜とて!",
            exercise = exercise("「どれほど準備を重ねた（＿＿＿）、本番で何が起こるか分からない。」",
                listOf("とて", "に足る", "まじき", "の極み"), 0,
                mt("Classical concession 'even if you prepare endlessly' → とて.", "أسلوب استدراك كلاسيكي (حتى لو) ← とて.", "Concession classique → とて.", "Klassische Konzession → とて.", "Concesión clásica → とて.", "古典让步“即使反复准备”用とて。")),
            prerequisites = listOf("g_n1p_008"),
            relatedIds = listOf("g_n1p_008", "g_n1_009"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_016", orderIndex = 16, level = JlptLevel.BEYOND_N1,
            name = "〜にしかず (Nothing Is Better Than)",
            structure = "V(dict) / N + にしかず",
            formation = "Attach にしかず (若かず / 如かず) directly to a noun or dictionary-form verb.",
            topic = "Classical & Literary",
            meaning = mt("nothing surpasses / better to ~ than anything else", "لا شيء يضاهي / الأفضل هو", "rien ne vaut", "nichts geht über", "nada supera a", "莫如……；不如……"),
            explanation = mt("A classical literary idiom preserved in proverbs (e.g., 百聞は一見に如かず) and dignified commentary, declaring that one approach clearly beats every alternative.", "تركيب كلاسيكي راقٍ محفوظ في الأمثال والمقالات الأدبية يقرّر أن شيئاً ما لا يضاهيه غيره.", "Tournure classique indiquant la supériorité absolue.", "Klassische Wendung: nichts kommt dem gleich.", "Giro clásico: nada iguala a esto.", "源于文语的典雅表达，常见于谚语与政论，表示“莫过于/再没有比……更好的了”。"),
            politeForm = "急がないにしかずです (rarely spoken)", casualForm = "急がないにしかず",
            positiveForm = "備えるにしかず", negativeForm = "N/A",
            conjugations = listOf(conj("Noun", "健康にしかず", "一見に如かず"), conj("Verb", "自分で確かめるにしかず", "休むにしかず")),
            examples = listOf(
                ex("迷ったときは、まず基本に立ち返るにしかず。", "迷[まよ]ったときは、まず基本[きほん]に立[た]ち返[かえ]るにしかず。", mt("When lost, nothing beats returning to the fundamentals first.", "عند الحيرة لا شيء أفضل من العودة للأساسيات.", "Dans le doute, rien ne vaut le retour aux bases.", "Im Zweifel geht nichts über die Grundlagen.", "Ante la duda, nada supera volver a lo básico.", "迷茫时，莫过于先回归基础。")),
                ex("論より証拠、百聞は一見に如かずである。", "論[ろん]より証拠[しょうこ]、百聞[ひゃくぶん]は一見[いっけん]に如[し]かずである。", mt("Proof beats argument; seeing once is worth a hundred hearings.", "الدليل خير من الجدل، والمشاهدة خير من السماع.", "Voir une fois vaut cent récits.", "Einmal sehen ist besser als hundertmal hören.", "Ver una vez vale más que cien oídas.", "事实胜于雄辩，百闻不如一见。"))
            ),
            usageSituations = mt("Proverbs, essays, speeches, philosophical maxims.", "الأمثال والمقالات والحكم والخطب.", "Proverbes, essais.", "Sprichwörter, Essays.", "Proverbios, ensayos.", "谚语、随笔、演讲与经典评述。"),
            commonMistakes = "Do not use in casual conversation — reserve for formal prose or proverbs.",
            exceptions = "Also written 〜に若かず or 〜に如かず.",
            similarPatterns = listOf("〜に越したことはない", "〜に足る"),
            detailedComparison = "〜に越したことはない is modern formal speech; 〜にしかず is classical literary maxim style.",
            memoryTip = "如く (equal) + ず (not) → nothing equals it!",
            exercise = exercise("When tired, nothing beats resting early: 疲れた時は早く休む（　）。", listOf("にしかず", "まじき", "ごとき", "や否や"), 0, mt("Use classical 〜にしかず for 'nothing beats'.", "استخدم الصيغة الكلاسيكية 〜にしかず.", "〜にしかず = rien ne vaut.", "〜にしかず = nichts geht über.", "〜にしかず = nada supera.", "“莫如”用文语〜にしかず。")),
            prerequisites = listOf("g_n1p_012"),
            relatedIds = listOf("g_n1p_012"),
            classification = GrammarClassification.PEDAGOGICAL
        ),
        lesson(
            id = "g_n1p_017", orderIndex = 17, level = JlptLevel.BEYOND_N1,
            name = "〜ともあろうものが (Of All People / Status)",
            structure = "N (respected role/title) + ともあろうものが",
            formation = "Attach ともあろうものが (or ともあろう者が / 人が) to a noun denoting a lofty position or respected role.",
            topic = "Literary & Rhetorical",
            meaning = mt("for someone of such high standing to...!", "كيف لشخص بمكانته أن...!", "venant d'une personne de ce rang !", "dass jemand in solcher Position ...!", "¡que alguien de tal rango haga eso!", "堂堂……竟然……！"),
            explanation = mt("Expresses intense shock, disappointment, or reproach when someone in a respected role acts far beneath their dignity.", "يعبّر عن صدمة واستنكار شديدين حين يصدر تصرف غير لائق ممن يشغل مكانة رفيعة.", "Indignation face au manquement d'une personne respectée.", "Empörung über unwürdiges Verhalten einer Respektsperson.", "Reproche ante alguien de alto rango.", "表达对身居高位或受尊敬之人却做出有失身份之事的强烈失望与谴责。"),
            politeForm = "指導者ともあろう方が…", casualForm = "部長ともあろうものが…",
            positiveForm = "N/A", negativeForm = "N/A (rhetorical reproach)",
            conjugations = listOf(conj("Formal", "社長ともあろう者が", "専門家ともあろうものが"), conj("Respectful", "教師ともあろう方が", "大臣ともあろう方が")),
            examples = listOf(
                ex("専門家ともあろうものが、基礎的な誤りを見落とすとは情けない。", "専門家[せんもんか]ともあろうものが、基礎的[きそてき]な誤[あやま]りを見落[みお]とすとは情[なさ]けない。", mt("It's pathetic for someone who's supposed to be an expert to overlook a basic error.", "من المؤسف أن يغفل خبير بمكانته عن خطأ أساسي.", "Qu'un expert rate une erreur basique est navrant.", "Dass ein Experte einen Grundfehler übersieht, ist peinlich.", "Es triste que un experto pase por alto algo básico.", "堂堂专家竟然漏看如此基础的错误，真是令人失望。")),
                ex("指導者ともあろう人が、部下のせいにするべきではない。", "指導者[しどうしゃ]ともあろう人[ひと]が、部下[ぶか]のせいにするべきではない。", mt("A leader of all people should never blame subordinates.", "لا يليق بقائد أن يلوم مرؤوسيه.", "Un chef ne doit jamais blâmer ses subordonnés.", "Eine Führungskraft sollte nicht anderen die Schuld geben.", "Un líder no debe culpar a su equipo.", "身为领导者，绝不应把责任推给下属。"))
            ),
            usageSituations = mt("Editorial critique, drama, historical prose, stern commentary.", "النقد الصحفي والدراما والخطاب الصارم.", "Critique, fiction, éditoriaux.", "Kommentare, Literatur.", "Crítica y literatura.", "社论批评、戏剧台词、严正指责。"),
            commonMistakes = "Never use it for praise — it always introduces disapproval or astonishment.",
            exceptions = "Softened noun variant: ともあろう人が / ともあろう方が.",
            similarPatterns = listOf("〜まじき", "〜といえども"),
            detailedComparison = "〜まじき modifies the forbidden ACT; 〜ともあろうものが spotlights the high-status ACTOR.",
            memoryTip = "Person of high status (ともあろう) acting shamefully (ものが)!",
            exercise = exercise("For someone who is a physician to say that is unthinkable: 医師（　）、そんな発言をするとは信じられない。", listOf("ともあろうものが", "なきにしもあらず", "をもって", "ならではの"), 0, mt("Use 〜ともあろうものが to reproach a respected role.", "استخدم 〜ともあろうものが لاستنكار تصرف ذي مكانة.", "〜ともあろうものが = de la part d'un...", "〜ともあろうものが für Statuskritik.", "〜ともあろうものが reprocha a alguien ilustre.", "责备身居高位者用〜ともあろうものが。")),
            prerequisites = listOf("g_n1p_013"),
            relatedIds = listOf("g_n1p_013", "g_n1p_008"),
            classification = GrammarClassification.PEDAGOGICAL
        )
    )
}
