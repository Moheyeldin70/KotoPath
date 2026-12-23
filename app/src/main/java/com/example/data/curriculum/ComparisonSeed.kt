package com.example.data.curriculum

import com.example.domain.ExampleSentence
import com.example.domain.GrammarComparison
import com.example.domain.JlptLevel
import com.example.domain.MultiText
import com.example.domain.WordComparison

object ComparisonSeed {

    private fun mt(en: String, ar: String, fr: String, de: String, es: String, zh: String) =
        MultiText(en, ar, fr, de, es, zh)

    val grammarComparisons: List<GrammarComparison> = listOf(
        GrammarComparison(
            id = "gd_001", left = "たら", right = "なら", jlptLevel = JlptLevel.N4,
            sharedMeaning = mt("if / when", "إذا / عندما", "si / quand", "wenn / falls", "si / cuando", "如果 / ……的话"),
            mainDifference = mt("たら follows sequence (after A happens → B). なら responds to a given context/assumption (if A is the case → advice/B).", "たら يركز على التتابع الزمني (بعد حدوث أ يحدث ب)، بينما なら يعلق على افتراض أو خبر معلوم.", "たら marque une séquence ; なら réagit à une supposition.", "たら betont die Abfolge, なら reagiert auf eine Annahme.", "たら marca secuencia; なら responde a una suposición.", "たら强调先后顺序，なら针对既定前提给建议或判断。"),
            whenLeft = mt("Time sequence, past discovery, natural consequences (着いたら電話して).", "التتابع الزمني واكتشافات الماضي.", "Séquence temporelle, appel après arrivée.", "Zeitliche Abfolge.", "Secuencia temporal.", "先后顺序、意外发现。"),
            whenRight = mt("Giving advice based on someone's stated plan (東京へ行くなら浅草がおすすめ).", "تقديم نصيحة بناءً على كلام المخاطب.", "Conseiller selon le contexte.", "Ratschlag basierend auf Aussage.", "Aconsejar según contexto.", "承接对方话题提建议。"),
            interchangeable = "Hypothetical future conditions like 安いなら / 安かったら買います.",
            notInterchangeable = "Before an action actually completes, you cannot use なら for 'call me once you arrive' (着いたら○, *着くなら×).",
            examples = listOf(
                ExampleSentence("家に着いたら連絡してね。", "家[いえ]に着[つ]いたら連絡[れんらく]してね。", "Ie ni tsuitara renraku shite ne.",
                    mt("Message me once you get home.", "راسلني عندما تصل للبيت.", "Écris-moi en arrivant.", "Schreib mir, wenn du daheim bist.", "Avísame al llegar.", "到家后联系我。")),
                ExampleSentence("日本へ行くなら、秋が一番いいですよ。", "日本[にほん]へ行[い]くなら、秋[あき]が一番[いちばん]いいですよ。", "Nihon e iku nara, aki ga ichiban ii desu yo.",
                    mt("If you're going to Japan, autumn is the best season.", "إن كنت ستذهب لليابان فالخريف هو الأفضل.", "Si tu vas au Japon, l'automne est idéal.", "Wenn du nach Japan reist, ist der Herbst ideal.", "Si vas a Japón, el otoño es lo mejor.", "如果去日本，秋天最棒。"))
            ),
            commonMistakes = "Using *着くなら連絡して when intending 'after arriving'."
        ),
        GrammarComparison(
            id = "gd_002", left = "たら", right = "と", jlptLevel = JlptLevel.N4,
            sharedMeaning = mt("when / if (A leads to B)", "عندما / إذا", "quand / si", "wenn / sobald", "cuando / si", "一……就……"),
            mainDifference = mt("と expresses automatic, inevitable results (machines, nature, directions) and CANNOT take requests/commands in B.", "と يعبر عن نتائج تلقائية حتمية ولا يقبل الطلب أو الأمر في الجزء الثاني.", "と = conséquence automatique, sans impératif.", "と = automatische Folge, keine Aufforderung.", "と = consecuencia automática.", "と表示必然/自然结果，后句不能接命令或请求。"),
            whenLeft = mt("Requests, wishes, intentions, one-off future events.", "الطلبات والنوايا والأمنيات.", "Demandes, souhaits, intentions.", "Bitten, Wünsche.", "Peticiones y deseos.", "后句有请求、意志、劝诱。"),
            whenRight = mt("Natural laws, vending machines, route directions (押すと出る).", "القوانين الطبيعية والأجهزة والاتجاهات.", "Lois naturelles, directions.", "Naturgesetze, Wegbeschreibungen.", "Leyes naturales.", "自然规律、机械操作、指路。"),
            interchangeable = "Past unexpected discovery (ドアを開けたら / 開けると雪が降っていた).",
            notInterchangeable = "*駅に着くと電話してください (invalid) → must use 着いたら.",
            examples = listOf(
                ExampleSentence("このボタンを押すと切符が出ます。", "このボタンを押[お]すと切符[きっぷ]が出[で]ます。", "Kono botan o osu to kippu ga demasu.",
                    mt("Press this button and a ticket comes out.", "عند الضغط على هذا الزر تخرج التذكرة.", "Appuyez et le billet sort.", "Drückt man hier, kommt das Ticket.", "Pulsa aquí y sale el billete.", "按下这个按钮票就会出来。"))
            ),
            commonMistakes = "Following と with ～てください or ～ましょう."
        ),
        GrammarComparison(
            id = "gd_003", left = "たあとで", right = "たら", jlptLevel = JlptLevel.N4,
            sharedMeaning = mt("after doing A, do B", "بعد فعل أ، افعل ب", "après avoir fait A", "nachdem A", "después de A", "……之后"),
            mainDifference = mt("たあとで strictly means 'after A is finished, later B'. たら can mean immediate reaction or conditional 'if'.", "たあとで يعني بصرامة 'بعد انتهاء أ لاحقاً'. أما たら فيشمل التفاعل الفوري والشرط.", "たあとで = après ; たら = aussitôt / si.", "たあとで = zeitlich danach; たら = auch konditional.", "たあとで = después; たら = condicional.", "たあとで纯粹表示先后；たら可表示条件或立即承接。"),
            whenLeft = mt("Emphasizing elapsed gap or order of tasks (食事のあとで / 食べたあとで).", "إبراز ترتيب المهام بوضوح.", "Insister sur l'ordre des tâches.", "Reihenfolge betonen.", "Enfatizar el orden.", "强调动作完成后的时间顺序。"),
            whenRight = mt("Immediate trigger or hypothetical condition.", "الشرط أو الرد المباشر.", "Déclencheur immédiat ou hypothèse.", "Sofortige Reaktion oder Bedingung.", "Reacción inmediata.", "假定条件或紧接发生的反应。"),
            interchangeable = "Sequential daily plans (仕事が終わったあとで / 終わったら飲みに行こう).",
            notInterchangeable = "Hypotheticals: *雨が降ったあとで中止 (wrong when meaning 'if it rains').",
            examples = listOf(
                ExampleSentence("薬を飲んだあとで、少し休んでください。", "薬[くすり]を飲[の]んだあとで、少[すこ]し休[やす]んでください。", "Kusuri o nonda ato de, sukoshi yasunde kudasai.",
                    mt("After taking your medicine, please rest a bit.", "بعد تناول الدواء، استرح قليلاً.", "Après avoir pris le médicament, reposez-vous.", "Nach der Medizin bitte kurz ruhen.", "Tras tomar la medicina, descansa.", "吃药后请休息一会儿。"))
            ),
            commonMistakes = "Using たあとで for conditionals where no guaranteed sequence exists."
        ),
        GrammarComparison(
            id = "gd_004", left = "よう", right = "おう", jlptLevel = JlptLevel.N5,
            sharedMeaning = mt("let's / I think I will (volitional form)", "هيا بنا / سأفعل (صيغة الإرادة)", "allons-y / je vais", "lass uns", "vamos a", "吧（意志形）"),
            mainDifference = mt("They are the same grammatical form split by verb class: Ichidan verbs take 〜よう, Godan verbs shift the ending to the o-row + う.", "هما نفس القاعدة مع اختلاف نوع الفعل: أفعال Ichidan تأخذ よう و Godan تتحول لصف お + う.", "Même forme : ichidan → よう, godan → o+う.", "Gleiche Form: ichidan → よう, godan → o+う.", "Misma forma según grupo verbal.", "同一意志形：一段动词加よう，五段动词变お段＋う。"),
            whenLeft = mt("Ichidan verbs (食べる → 食べよう), する → しよう, 来る → 来よう.", "أفعال Ichidan والفعلان الشاذان.", "Verbes ichidan + する/来る.", "Ichidan-Verben.", "Verbos ichidan.", "一段动词及する、来る。"),
            whenRight = mt("Godan verbs (行く → 行こう, 飲む → 飲もう, 話す → 話そう).", "أفعال Godan.", "Verbes godan.", "Godan-Verben.", "Verbos godan.", "五段动词。"),
            interchangeable = "Never interchangeable on the same verb — determined strictly by verb group.",
            notInterchangeable = "*食べおう and *行よう are always ungrammatical.",
            examples = listOf(
                ExampleSentence("一緒に日本語を勉強しよう！", "一緒[いっしょ]に日本語[にほんご]を勉強[べんきょう]しよう！", "Issho ni Nihongo o benkyō shiyō!",
                    mt("Let's study Japanese together!", "لندرس اليابانية معاً!", "Étudions le japonais ensemble !", "Lass uns zusammen Japanisch lernen!", "¡Estudiemos japonés juntos!", "一起学日语吧！"))
            ),
            commonMistakes = "Misclassifying 帰る (kaeru → 帰ろう, godan) as ichidan (*帰よう)."
        ),
        GrammarComparison(
            id = "gd_005", left = "ほしい", right = "たい", jlptLevel = JlptLevel.N5,
            sharedMeaning = mt("want", "يريد", "vouloir", "wollen", "querer", "想要 / 想做"),
            mainDifference = mt("ほしい expresses wanting a NOUN (object/person). たい expresses wanting to DO a VERB.", "ほしい للرغبة في اسم (شيء)، وたい للرغبة في فعل (حدث).", "ほしい = vouloir un nom ; たい = vouloir faire.", "ほしい = Nomen wollen; たい = Verb tun wollen.", "ほしい = objeto; たい = acción.", "ほしい想要名词（物品），たい想做动词（行为）。"),
            whenLeft = mt("N + が + ほしい (カメラがほしい).", "عندما يكون المطلوب شيئاً أو اسماً.", "Nom + が + ほしい.", "Nomen + が + ほしい.", "Sustantivo + が + ほしい.", "接名词。"),
            whenRight = mt("V(stem) + たい (写真を撮りたい).", "عندما يكون المطلوب القيام بفعل.", "Verbe + たい.", "Verb + たい.", "Verbo + たい.", "接动词ます形。"),
            interchangeable = "When paraphrasing (新しい車がほしい ≈ 新しい車を買いたい).",
            notInterchangeable = "*行くがほしい is wrong; must be 行きたい.",
            examples = listOf(
                ExampleSentence("新しい辞書がほしいです。", "新[あたら]しい辞書[じしょ]がほしいです。", "Atarashii jisho ga hoshii desu.",
                    mt("I want a new dictionary.", "أريد قاموساً جديداً.", "Je veux un nouveau dictionnaire.", "Ich möchte ein neues Wörterbuch.", "Quiero un diccionario nuevo.", "我想要一本新词典。"))
            ),
            commonMistakes = "Using を instead of が with ほしい."
        ),
        GrammarComparison(
            id = "gd_006", left = "てほしい", right = "てもらいたい", jlptLevel = JlptLevel.N4,
            sharedMeaning = mt("want someone to do something", "يريد من شخص أن يفعل شيئاً", "vouloir que quelqu'un fasse", "möchten, dass jemand tut", "querer que alguien haga", "希望某人做某事"),
            mainDifference = mt("てほしい expresses raw personal wish/expectation (slightly direct). てもらいたい emphasizes politely receiving the favor.", "てほしい تعبر عن رغبة مباشرة، أما てもらいたい فتركز على تلقي معروف بلطف أكبر.", "てほしい est plus direct ; てもらいたい met l'accent sur la faveur.", "てほしい direkter; てもらいたい höflicher.", "てほしい más directo; てもらいたい más cortés.", "てほしい较直接；てもらいたい更强调接受对方恩惠，语气更委婉。"),
            whenLeft = mt("Close relationships, wishes directed at situations/people.", "المقربين أو الأمنيات العامة.", "Proches, souhaits directs.", "Nahestehende, direkte Wünsche.", "Cercanos.", "关系亲近或客观希望。"),
            whenRight = mt("Requests framed as favors; polite equivalent 〜ていただきたい.", "الطلبات المؤدبة على شكل معروف.", "Demandes polies.", "Höfliche Bitten.", "Peticiones corteses.", "礼貌请求（敬语为ていただきたい）。"),
            interchangeable = "Often interchangeable in neutral speech (ここに座ってほしい / 座ってもらいたい).",
            notInterchangeable = "With weather/events (×雨がやんでもらいたい → ○雨がやんでほしい).",
            examples = listOf(
                ExampleSentence("もっとゆっくり話してもらいたいのですが。", "もっとゆっくり話[はな]してもらいたいのですが。", "Motto yukkuri hanashite moraitai no desu ga.",
                    mt("I'd appreciate it if you could speak more slowly.", "أود لو تتحدث ببطء أكثر من فضلك.", "J'aimerais que vous parliez plus lentement.", "Könnten Sie bitte etwas langsamer sprechen?", "Me gustaría que hablaras más despacio.", "希望您能说得慢一点。"))
            ),
            commonMistakes = "Using てほしい directly to superiors — prefer 〜ていただけますか."
        ),
        GrammarComparison(
            id = "gd_007", left = "ている", right = "てある", jlptLevel = JlptLevel.N4,
            sharedMeaning = mt("continuing/resulting state", "حالة قائمة ومستمرة", "état résultant", "bestehender Zustand", "estado resultante", "处于……状态"),
            mainDifference = mt("ている is neutral/natural (intransitive: 窓が開いている). てある implies someone intentionally did it (transitive: 窓が開けてある).", "ている تصف الحالة بشكل محايد (فعل لازم)، وてある تلمح أن شخصاً فعلها عن قصد (فعل متعدٍ).", "ている = état neutre ; てある = état intentionnel.", "ている = neutral; てある = absichtlich herbeigeführt.", "ている = neutro; てある = intencional.", "ている客观描述状态（自动词）；てある强调人为刻意准备的结果（他动词）。"),
            whenLeft = mt("Describing what you observe without implying intent.", "وصف ما تراه بدون قصد محدد.", "Observation neutre.", "Neutrale Beobachtung.", "Observación neutra.", "单纯描写看到的状态。"),
            whenRight = mt("Things left ready for a purpose (机にメモが置いてある).", "أشياء جُهّزت عن قصد لغاية.", "Préparé exprès.", "Absichtlich vorbereitet.", "Preparado a propósito.", "提前刻意布置好。"),
            interchangeable = "When viewing a window that happens to be open, though nuance shifts.",
            notInterchangeable = "Natural phenomena cannot use てある (*雪が降ってある×).",
            examples = listOf(
                ExampleSentence("テーブルの上に飲み物が用意してあります。", "テーブルの上[うえ]に飲[の]み物[もの]が用意[ようい]してあります。", "Tēburu no ue ni nomimono ga yōi shite arimasu.",
                    mt("Drinks have been prepared on the table (intentionally).", "تم تجهيز المشروبات على الطاولة.", "Des boissons sont préparées sur la table.", "Getränke wurden auf dem Tisch bereitgestellt.", "Se han preparado bebidas en la mesa.", "桌上提前准备好了饮料。"))
            ),
            commonMistakes = "Pairing an intransitive verb with てある."
        ),
        GrammarComparison(
            id = "gd_008", left = "は", right = "が", jlptLevel = JlptLevel.N5,
            sharedMeaning = mt("sentence subject / topic markers", "أداتا الموضوع والفاعل", "particules de thème et sujet", "Thema- vs. Subjektpartikel", "tema vs sujeto", "主题与主语助词"),
            mainDifference = mt("は spotlights what comes AFTER it (known topic → new comment). が spotlights what comes BEFORE it (new/specific subject).", "は تسلط الضوء على ما بعدها (موضوع معلوم)، بينما が تسلط الضوء على ما قبلها (فاعل جديد أو محدد).", "は met l'accent après ; が met l'accent avant.", "は betont das Danach; が betont das Davor.", "は enfoca lo que sigue; が lo que precede.", "は强调后半句（旧信息→新信息）；が强调前面的主语（新信息/唯一指定）。"),
            whenLeft = mt("General truths, contrasts, introducing a topic (私は学生です).", "الحقائق العامة والمقارنات.", "Vérités générales, contraste.", "Allgemeine Aussagen.", "Verdades generales.", "一般陈述、对比、既知主题。"),
            whenRight = mt("Answering 'who/which?', describing new scenes, before adjectives of ability/like (猫がいる).", "الإجابة على 'من/أي؟' ووصف المشاهد الجديدة.", "Répondre à « qui ? », nouvelles scènes.", "Antwort auf 'wer?', neue Szenen.", "Responder '¿quién?'.", "回答“谁/哪个”、存在句、能力好恶对象。"),
            interchangeable = "Rarely identical in nuance even when both are grammatical.",
            notInterchangeable = "Question words NEVER take は (*誰は来ましたか× → 誰が来ましたか○).",
            examples = listOf(
                ExampleSentence("誰がケーキを食べましたか。 — 私が食べました。", "誰[だれ]がケーキを食[た]べましたか。 — 私[わたし]が食[た]べました。", "Dare ga kēki o tabemashita ka. — Watashi ga tabemashita.",
                    mt("Who ate the cake? — I did (highlighting 'I').", "من أكل الكعكة؟ — أنا.", "Qui a mangé le gâteau ? — Moi.", "Wer hat den Kuchen gegessen? — Ich.", "¿Quién comió el pastel? — Yo.", "谁吃了蛋糕？——我吃的。"))
            ),
            commonMistakes = "Using は with interrogatives (誰は, 何は)."
        ),
        GrammarComparison(
            id = "gd_009", left = "から", right = "ので", jlptLevel = JlptLevel.N4,
            sharedMeaning = mt("because / since", "لأن / بسبب", "parce que / puisque", "weil / da", "porque / ya que", "因为"),
            mainDifference = mt("から sounds subjective, direct, and forceful. ので sounds objective, softer, and more polite.", "から تبدو ذاتية ومباشرة وحاسمة، أما ので فتبدو موضوعية وألطف وأكثر رسمية.", "から = subjectif/direct ; ので = objectif/poli.", "から = subjektiv; ので = höflicher/objektiv.", "から = directo; ので = más cortés.", "から偏主观直接；ので偏客观委婉礼貌。"),
            whenLeft = mt("Personal opinions, commands, invitations (寒いから閉めて).", "الآراء الشخصية والأوامر والاقتراحات.", "Opinions, ordres, invitations.", "Meinungen, Aufforderungen.", "Opiniones, órdenes.", "个人理由、命令、请求、建议。"),
            whenRight = mt("Polite excuses, objective causes, business writing (電車が遅れたので遅刻しました).", "الأعذار المؤدبة والأسباب الموضوعية.", "Excuses polies, causes objectives.", "Höfliche Entschuldigungen.", "Excusas corteses.", "礼貌道歉、客观原因。"),
            interchangeable = "Many neutral statements (忙しいから / 忙しいので行けない).",
            notInterchangeable = "Before nouns/na-adj, ので requires な (静かなので, NOT *静かので).",
            examples = listOf(
                ExampleSentence("具合が悪いので、今日は早退させてください。", "具合[ぐあい]が悪[わる]いので、今日[きょう]は早退[そうたい]させてください。", "Guai ga warui no de, kyō wa sōtai sasete kudasai.",
                    mt("Since I'm feeling unwell, may I leave early today?", "بما أنني لست بخير، هل يسمح لي بالمغادرة مبكراً؟", "Je ne me sens pas bien, puis-je partir tôt ?", "Mir geht es nicht gut, darf ich früher gehen?", "No me siento bien, ¿puedo salir temprano?", "身体不舒服，今天可以早退吗？"))
            ),
            commonMistakes = "Forgetting な before ので with nouns/na-adjectives."
        ),
        GrammarComparison(
            id = "gd_010", left = "ために", right = "ように", jlptLevel = JlptLevel.N3,
            sharedMeaning = mt("in order to / so that", "من أجل أن / لكي", "afin de / pour que", "um zu / damit", "para / con el fin de", "为了 / 以便"),
            mainDifference = mt("ために requires a VOLITIONAL verb controlled by the subject. ように takes potential, negative, or non-volitional verbs (states/goals beyond direct will).", "تأخذ ために فعلاً إرادياً يسيطر عليه الفاعل، بينما تأخذ ように أفعال الاستطاعة أو النفي أو الأفعال غير الإرادية.", "ために = action volontaire ; ように = potentiel / non-volontaire.", "ために = willentlich; ように = Zustand / Können.", "ために = voluntario; ように = potencial / involuntario.", "ために接意志动词（同一主语）；ように接可能形、否定形或非意志动词。"),
            whenLeft = mt("Clear controllable goals (留学するために貯金する).", "الأهداف الواضحة القابلة للتحكم.", "Objectifs maîtrisés.", "Steuerbare Ziele.", "Metas controlables.", "可控的有意识目标。"),
            whenRight = mt("Hoping for an outcome or ability (日本語が話せるように練習する).", "القدرة أو التمني أو تجنب الخطأ.", "Capacité, souhait, éviter un oubli.", "Fähigkeit oder Wunsch.", "Capacidad o deseo.", "希望达成某种状态或能力。"),
            interchangeable = "Only rarely if the verb can be framed as either effort or state.",
            notInterchangeable = "*忘れないためにメモする (wrong) → must be 忘れないようにメモする.",
            examples = listOf(
                ExampleSentence("約束を忘れないように手帳に書いておきます。", "約束[やくそく]を忘[わす]れないように手帳[てちょう]に書[か]いておきます。", "Yakusoku o wasurenai yō ni techō ni kaite okimasu.",
                    mt("I'll write the appointment in my planner so I don't forget.", "سأكتب الموعد في دفتري كي لا أنساه.", "Je note le rendez-vous pour ne pas l'oublier.", "Ich schreibe den Termin auf, um ihn nicht zu vergessen.", "Anoto la cita para no olvidarla.", "我写在日程本上以免忘记约定。"))
            ),
            commonMistakes = "Pairing ために with potential verbs like 話せる."
        ),
        GrammarComparison(
            id = "gd_011", left = "のに", right = "ても", jlptLevel = JlptLevel.N3,
            sharedMeaning = mt("even though / even if", "بالرغم من / حتى لو", "bien que / même si", "obwohl / selbst wenn", "aunque / incluso si", "尽管 / 即使"),
            mainDifference = mt("のに states a REAL, unexpected fact (often frustration or surprise). ても deals with a hypothetical condition or accepted possibility.", "のに تعبّر عن حقيقة واقعة غير متوقعة (غالباً باستغراب أو عتاب)، بينما ても تعبّر عن شرط افتراضي.", "のに = fait réel surprenant ; ても = hypothèse.", "のに = reale Tatsache; ても = Hypothese.", "のに = hecho real; ても = hipótesis.", "のに表示既定事实的意外转折（含抱怨）；ても表示假设让步。"),
            whenLeft = mt("Realized facts with regret/surprise (一生懸命勉強したのに落ちた).", "حقائق واقعة يرافقها تعجب أو أسف.", "Faits avérés.", "Reale Ereignisse.", "Hechos reales.", "已发生的反差事实。"),
            whenRight = mt("Hypotheses, habits, commands (雨が降っても行きます).", "الافتراضات والمستقبل والطلبات.", "Hypothèses, futur.", "Annahmen, Zukunft.", "Hipótesis.", "假定条件、后句接请求或意志。"),
            interchangeable = "Rarely identical — check if the first event has already happened or is hypothetical.",
            notInterchangeable = "Do NOT end のに with commands/requests (*安くても買ってください○, *安いのに買ってください×).",
            examples = listOf(
                ExampleSentence("薬を飲んだのに、まだ熱が下がりません。", "薬[くすり]を飲[の]んだのに、まだ熱[ねつ]が下[さ]がりません。", "Kusuri o nonda noni, mada netsu ga sagarimasen.",
                    mt("Even though I took medicine, my fever still hasn't gone down.", "بالرغم من تناولي الدواء، لم تنخفض الحرارة بعد.", "Bien que j'aie pris le médicament, la fièvre reste.", "Obwohl ich Medizin nahm, sinkt das Fieber nicht.", "Aunque tomé medicina, no baja la fiebre.", "明明吃了药，烧还没退。"))
            ),
            commonMistakes = "Using のに for future hypothetical conditions."
        ),
        GrammarComparison(
            id = "gd_012", left = "はずだ", right = "に違いない", jlptLevel = JlptLevel.N3,
            sharedMeaning = mt("must be / should be (strong expectation)", "لا بد أنه / من المفترض أن", "doit être / certainement", "muss sein / sicherlich", "debe ser / sin duda", "应该 / 一定"),
            mainDifference = mt("はずだ draws on objective logic/schedule ('should be'). に違いない expresses strong personal conviction ('must surely be').", "はずだ تستند إلى منطق أو جدول واضح، أما に違いない فتعبر عن قناعة شخصية قوية.", "はずだ = logique objective ; に違いない = conviction forte.", "はずだ = Logik/Plan; に違いない = feste Überzeugung.", "はずだ = lógica; に違いない = certeza subjetiva.", "はずだ依据客观规律或日程；に違いない侧重说话人强烈确信。"),
            whenLeft = mt("Timetables, known facts, expected procedures (もうすぐ着くはずだ).", "المواعيد والمنطق الموضوعي.", "Horaires, logique.", "Fahrpläne, Logik.", "Horarios, lógica.", "时刻表、合理推算。"),
            whenRight = mt("Gut instinct, detective deduction, vivid certainty (犯人は彼に違いない).", "الحدس القوي والاستنتاج الشخصي.", "Intuition forte.", "Starke Vermutung.", "Intuición firme.", "直觉推断、笃定判断。"),
            interchangeable = "When both logic and conviction overlap (彼は来るはずだ / 来るに違いない).",
            notInterchangeable = "When contradicting expectation, use はずがない (NOT *に違いがない).",
            examples = listOf(
                ExampleSentence("地図を見たから、この道で合っているはずだ。", "地図[ちず]を見[み]たから、この道[みち]で合[あ]っているはずだ。", "Chizu o mita kara, kono michi de atte iru hazu da.",
                    mt("I checked the map, so this road should be the right one.", "نظرت إلى الخريطة، لذا يفترض أن يكون هذا الطريق الصحيح.", "J'ai vérifié la carte, ce chemin devrait être le bon.", "Ich sah auf die Karte, dieser Weg müsste stimmen.", "Miré el mapa, este camino debe ser el correcto.", "我查过地图了，这条路应该没错。"))
            ),
            commonMistakes = "Using はずだ with no supporting evidence."
        ),
        GrammarComparison(
            id = "gd_013", left = "らしい", right = "ようだ", jlptLevel = JlptLevel.N3,
            sharedMeaning = mt("seems like / apparently", "يبدو أن / على ما يبدو", "on dirait / apparemment", "scheint / anscheinend", "parece que", "好像 / 似乎"),
            mainDifference = mt("ようだ relies on DIRECT sensory observation. らしい relies on indirect evidence, hearsay, or typical essence (男らしい).", "ようだ تعتمد على الملاحظة الحسية المباشرة، بينما らしい على كلام الآخرين أو مؤشرات غير مباشرة.", "ようだ = observation directe ; らしい = ouï-dire / indice.", "ようだ = eigene Wahrnehmung; らしい = Hörensagen.", "ようだ = observación directa; らしい = rumor/indicio.", "ようだ基于亲眼所见等直接感受；らしい基于传闻或间接依据。"),
            whenLeft = mt("Reporting news/rumors or classic qualities (春らしい天気).", "الأخبار والمسموعات أو الصفات الأصيلة.", "Rumeurs, essence typique.", "Hörensagen, typisch.", "Rumores, esencia.", "听说、新闻报道、具有典型特征。"),
            whenRight = mt("Firsthand sight/smell/feeling (焦げているようだ).", "الانطباعات الحسية المباشرة.", "Sensations directes.", "Direkte Eindrücke.", "Sensaciones directas.", "亲身观察或直接体感。"),
            interchangeable = "Often close when inferring from clues (雨が降るようだ / らしい).",
            notInterchangeable = "Only らしい attaches straight to nouns for 'typical' (学生らしい).",
            examples = listOf(
                ExampleSentence("天気予報によると、明日は雪が降るらしい。", "天気予報[てんきよほう]によると、明日[あした]は雪[ゆき]が降[ふ]るらしい。", "Tenki yohō ni yoru to, ashita wa yuki ga furu rashii.",
                    mt("According to the weather forecast, it will apparently snow tomorrow.", "حسب النشرة الجوية، يبدو أنه سيهطل الثلج غداً.", "Selon la météo, il va neiger demain.", "Laut Wetterbericht soll es morgen schneien.", "Según el pronóstico, nevará mañana.", "据天气预报说，明天似乎会下雪。"))
            ),
            commonMistakes = "Putting だ before らしい (*学生だらしい× → 学生らしい○)."
        ),
        GrammarComparison(
            id = "gd_014", left = "だけ", right = "ばかり", jlptLevel = JlptLevel.N3,
            sharedMeaning = mt("only / just", "فقط / لا شيء سوى", "seulement / rien que", "nur / bloß", "solo / únicamente", "只 / 光是"),
            mainDifference = mt("だけ is neutral and factual ('only 3'). ばかり implies excess, repetition, or emotional annoyance ('nothing BUT sweets!').", "だけ محايدة وموضوعية، أما ばかり فتوحي بالإفراط والتكرار أو الضجر.", "だけ = neutre ; ばかり = excès/reproche.", "だけ = neutral; ばかり = Übermaß.", "だけ = neutro; ばかり = exceso.", "だけ客观中性；ばかり带“老是、净是”的过多或抱怨语气。"),
            whenLeft = mt("Exact quantities, polite limits (これだけ買いました).", "الكميات المحددة بشكل محايد.", "Quantité exacte.", "Exakte Menge.", "Cantidad exacta.", "客观限定数量。"),
            whenRight = mt("Habits done too much (ゲームばかりしている).", "المبالغة أو التكرار المزعج.", "Abus, répétition.", "Übertreibung.", "Exceso repetido.", "过度重复、带有不满评价。"),
            interchangeable = "Not interchangeable when a sentence states a neutral factual limit.",
            notInterchangeable = "Use ばかり (not だけ) with V(た) for 'just finished doing' (食べたばかり).",
            examples = listOf(
                ExampleSentence("最近、甘いものばかり食べてしまっている。", "最近[さいきん]、甘[あま]いものばかり食[た]べてしまっている。", "Saikin, amai mono bakari tabete shimatte iru.",
                    mt("Lately I've been eating nothing but sweets.", "مؤخراً أتناول الحلويات فقط بكثرة.", "Ces derniers temps je ne mange que des sucreries.", "In letzter Zeit esse ich nur noch Süßes.", "Últimamente solo como dulces.", "最近我光吃甜食了。"))
            ),
            commonMistakes = "Using ばかり for polite neutral quantities (一つだけお願いします○)."
        ),
        GrammarComparison(
            id = "gd_015", left = "ていく", right = "てくる", jlptLevel = JlptLevel.N3,
            sharedMeaning = mt("directional / time-change auxiliary verbs", "أفعال الاتجاه والتدرج الزمني", "évolution vers le futur / jusqu'à présent", "Entwicklung weg / her", "evolución hacia delante / atrás", "……下去 / ……起来"),
            mainDifference = mt("てくる tracks change from the past UP TO NOW (coming closer). ていく tracks change from NOW INTO THE FUTURE (moving away).", "てくる تتابع التغير من الماضي حتى الآن، بينما ていく تتابعه من الآن نحو المستقبل.", "てくる = vers le présent ; ていく = vers le futur.", "てくる = bis jetzt; ていく = ab jetzt.", "てくる = hacia ahora; ていく = hacia futuro.", "てくる表示从过去延续到现在；ていく表示从现在延续到未来。"),
            whenLeft = mt("Going forward, fading away, continuing from now (これからも頑張っていく).", "المستقبل والابتعاد والزوال.", "Futur, éloignement.", "Zukunft, Weggehen.", "Futuro.", "今后持续下去、逐渐远去。"),
            whenRight = mt("Emerging, coming closer, starting to show up (寒くなってきた).", "الظهور والقدوم والتدرج حتى اللحظة.", "Arrivée, changement récent.", "Näherkommen, Beginn.", "Cambio hasta ahora.", "逐渐出现、靠近、延续至今。"),
            interchangeable = "Never interchangeable because their perspective direction is opposite.",
            notInterchangeable = "For a change you just started feeling now, use てきた (分かってきた).",
            examples = listOf(
                ExampleSentence("段々寒くなってきたので、これからも暖かくしていこう。", "段々[だんだん]寒[さむ]くなってきたので、これからも暖[あたた]かくしていこう。", "Dandan samuku natte kita no de, kore kara mo atatakaku shite ikō.",
                    mt("Since it's gradually gotten cold, let's keep staying warm going forward.", "بما أن الجو أخذ يبرد تدريجياً، فلنحافظ على الدفء مستقبلاً.", "Il fait de plus en plus froid, restons au chaud.", "Es ist kälter geworden, bleiben wir künftig warm.", "Se ha ido enfriando, sigamos abrigándonos.", "天气渐渐冷起来了，今后也要继续保暖。"))
            ),
            commonMistakes = "Mixing up 持っていく (take away) with 持ってくる (bring here)."
        ),
        GrammarComparison(
            id = "gd_016", left = "うちに", right = "間に", jlptLevel = JlptLevel.N3,
            sharedMeaning = mt("while / during", "بينما / أثناء / قبل أن", "pendant que / avant que", "während / solange", "mientras / durante", "趁着…… / 在……期间"),
            mainDifference = mt("間に marks a fixed time span where something happens. うちに carries urgency ('before state A changes/disappears!').", "間に تحدد فترة زمنية ثابتة، أما うちに فتتضمن حثاً أو استعجالاً قبل تغيّر الحالة.", "間に = créneau fixe ; うちに = avant que ça ne change.", "間に = Zeitspanne; うちに = solange noch.", "間に = lapso fijo; うちに = antes que cambie.", "間に客观陈述时间段；うちに带有“趁状态尚未改变”的紧迫感。"),
            whenLeft = mt("Doing something before it's too late (温かいうちに食べて).", "اغتنام الفرصة قبل فواتها.", "Profiter avant changement.", "Nutzen bevor es endet.", "Aprovechar antes.", "趁热、趁年轻等及时行动。"),
            whenRight = mt("Objective overlap in time (留守の間に荷物が届いた).", "وقوع حدث داخل مدة محددة.", "Chevauchement objectif.", "Zeitliche Überschneidung.", "Lapso objetivo.", "在某客观时段内发生。"),
            interchangeable = "Broad spans like 日本にいる間に / 日本にいるうちに.",
            notInterchangeable = "For a brief fixed moment ('while sleeping, phone rang'), 間に sounds much more natural.",
            examples = listOf(
                ExampleSentence("スープが温かいうちに召し上がってください。", "スープが温[あたた]かいうちに召[め]し上[あ]がってください。", "Sūpu ga atatakai uchi ni meshiagatte kudasai.",
                    mt("Please enjoy the soup while it's still warm.", "من فضلك تناول الحساء وهو لا يزال دافئاً.", "Savourez la soupe tant qu'elle est chaude.", "Genießen Sie die Suppe, solange sie warm ist.", "Disfruta la sopa mientras esté caliente.", "请趁汤还热着吃吧。"))
            ),
            commonMistakes = "Using *温かいの間に instead of 温かいうちに."
        ),
        GrammarComparison(
            id = "gd_017", left = "こと", right = "の", jlptLevel = JlptLevel.N4,
            sharedMeaning = mt("verb nominalizers ('doing ~')", "أداتا تحويل الفعل إلى اسم", "nominalisateurs de verbe", "Verbalnominalisierer", "nominalizadores", "动词名词化"),
            mainDifference = mt("の pairs with direct perception, emotions, and immediacy (見る・聞く・好き・上手). こと pairs with abstract definitions, ability, experience, and speech (できる・ことがある・という).", "の مع الحواس والمشاعر المباشرة، وこと مع التجربة والاستطاعة والتعريفات المجردة.", "の = perception/émotion ; こと = abstrait/capacité.", "の = Wahrnehmung/Gefühl; こと = abstrakt/Können.", "の = percepción; こと = abstracto/capacidad.", "の多用于感官与直接情感；こと多用于抽象定义、能力、经历。"),
            whenLeft = mt("Fixed grammar like ことができる, ことがある, ことにする, ～とは～ことだ.", "تراكيب ثابتة كالقدرة والتجربة والقرار.", "Structures figées.", "Feste Muster.", "Estructuras fijas.", "固定句型及定义说明。"),
            whenRight = mt("Sensory/immediate actions: 走るのを見た, 歌うのが好き, 待つのは大変だ.", "الأفعال الحسية والمشاعر المباشرة.", "Sensations immédiates.", "Direkte Wahrnehmung.", "Acción inmediata.", "看到、听到、喜欢、擅长、帮助等。"),
            interchangeable = "Often both work before 好きだ / 大切だ (読むのが / 読むことが好きだ).",
            notInterchangeable = "Before 見た/聞いた/止める/手伝う, you MUST use の (*走るのを見た○, *走ることを見た×).",
            examples = listOf(
                ExampleSentence("子どもが公園で遊ぶのをベンチから見ていた。", "子供[こども]が公園[こうえん]で遊[あそ]ぶのをベンチから見[み]ていた。", "Kodomo ga kōen de asobu no o benchi kara mite ita.",
                    mt("I watched the children playing in the park from a bench.", "كنت أشاهد الأطفال يلعبون في الحديقة من المقعد.", "Je regardais les enfants jouer depuis un banc.", "Ich sah den Kindern von einer Bank aus zu.", "Miraba a los niños jugar desde un banco.", "我坐在长椅上看着孩子们在公园玩耍。"))
            ),
            commonMistakes = "Using こと after perception verbs like 見る or 聞く."
        ),
        GrammarComparison(
            id = "gd_018", left = "てもいい", right = "てはいけない", jlptLevel = JlptLevel.N5,
            sharedMeaning = mt("permission vs. prohibition", "الإذن مقابل المنع", "permission vs interdiction", "Erlaubnis vs. Verbot", "permiso vs prohibición", "允许与禁止"),
            mainDifference = mt("てもいい grants permission ('you may'). てはいけない sets a firm rule or prohibition ('you must not').", "てもいい تمنح الإذن، أما てはいけない فتفرض منعاً صريحاً.", "てもいい = permis ; てはいけない = interdit.", "てもいい = erlaubt; てはいけない = verboten.", "てもいい = permitido; てはいけない = prohibido.", "てもいい表示允许；てはいけない表示禁止。"),
            whenLeft = mt("Asking or granting permission (写真を撮ってもいいですか).", "طلب أو منح الإذن.", "Demander la permission.", "Erlaubnis erfragen.", "Pedir permiso.", "询问或允许做某事。"),
            whenRight = mt("Safety rules, laws, warnings (ここで話してはいけない).", "القواعد واللوائح والتحذيرات.", "Règles, interdictions.", "Regeln, Verbote.", "Reglas, avisos.", "规定、禁忌、安全警示。"),
            interchangeable = "Opposite meanings — never interchangeable.",
            notInterchangeable = "Polite refusal of permission uses てはいけません (softer: ちょっと…).",
            examples = listOf(
                ExampleSentence("ここは写真を撮ってもいいですが、フラッシュを使ってはいけません。", "ここは写真[しゃしん]を撮[と]ってもいいですが、フラッシュを使[つか]ってはいけません。", "Koko wa shashin o totte mo ii desu ga, furasshu o tsukatte wa ikemasen.",
                    mt("You may take photos here, but you must not use flash.", "يمكنك التصوير هنا لكن يُمنع استخدام الفلاش.", "Vous pouvez photographier sans flash.", "Fotos sind erlaubt, aber ohne Blitz.", "Se permiten fotos, pero sin flash.", "这里可以拍照，但不能开闪光灯。"))
            ),
            commonMistakes = "Answering 撮ってもいいですか？ with いいえ、撮りません instead of いいえ、いけません / ちょっと…."
        )
    )

    val wordComparisons: List<WordComparison> = listOf(
        WordComparison(
            id = "wd_001", left = "早い", leftReading = "はやい", right = "速い", rightReading = "はやい",
            jlptLevel = JlptLevel.N5,
            meaningSummary = mt("Both mean 'fast/early' — 早い is TIME, 速い is SPEED.", "كلاهما بمعنى مبكر/سريع: 早い للوقت و 速い للسرعة.", "早い = tôt (temps) ; 速い = rapide (vitesse).", "早い = früh (Zeit); 速い = schnell (Tempo).", "早い = temprano; 速い = rápido.", "早い指时间早；速い指速度快。"),
            nuanceExplanation = mt("Use 早い for waking up early, arriving early, or something happening sooner than expected. Use 速い for runners, trains, typing speed.", "استخدم 早い للاستيقاظ مبكراً و 速い لسرعة القطار أو العداء.", "早い pour l'heure ; 速い pour la vitesse physique.", "早い für Zeitpunkte, 速い für Geschwindigkeit.", "早い para tiempo; 速い para velocidad.", "起床早用早い；跑得快、车速快用速い。"),
            contextNotes = "When unsure in writing, hiragana はやい is common, though kanji clarifies intent instantly.",
            formalityNote = "Neutral everyday adjectives.",
            examples = listOf(
                ExampleSentence("今朝は早く起きました。新幹線は本当に速いです。", "今朝[けさ]は早[はや]く起[お]きました。新幹線[しんかんせん]は本当[ほんとう]に速[はや]いです。", "Kesa wa hayaku okimashita. Shinkansen wa hontō ni hayai desu.",
                    mt("I woke up early this morning. The Shinkansen is really fast.", "استيقظت مبكراً هذا الصباح. القطار السريع سريع حقاً.", "Je me suis levé tôt. Le Shinkansen est rapide.", "Ich stand früh auf. Der Shinkansen ist schnell.", "Me levanté temprano. El Shinkansen es rápido.", "今早起得很早。新干线真的很快。"))
            ),
            commonMistakes = "Writing *足が早い instead of 足が速い (fast runner)."
        ),
        WordComparison(
            id = "wd_002", left = "見る", leftReading = "みる", right = "観る", rightReading = "みる",
            jlptLevel = JlptLevel.N3,
            meaningSummary = mt("見る = see/look generally. 観る = watch attentively (cinema, sports, art).", "見る للنظر العام، و 観る للمشاهدة المتأنية كالأفلام والمسرح.", "見る = voir ; 観る = regarder un spectacle.", "見る = sehen; 観る = bewusst anschauen.", "見る = ver; 観る = contemplar espectáculo.", "見る泛指看；観る专指观赏影视/比赛/艺术。"),
            nuanceExplanation = mt("観る carries a sense of appreciating or taking in a performance, scenery, or movie.", "تحمل 観る معنى التذوق والاستمتاع بالعرض أو الفيلم.", "観る évoque l'appréciation d'une œuvre.", "観る betont das Genießen einer Darbietung.", "観る implica disfrutar una obra.", "観る强调带着欣赏态度观看。"),
            contextNotes = "In official Joyo guidelines 見る is standard; 観る adds expressive nuance in reviews and blogs.",
            formalityNote = "見る is standard neutral; 観る is stylistic/cultural.",
            examples = listOf(
                ExampleSentence("週末に新作の映画を観に行きました。", "週末[しゅうまつ]に新作[しんさく]の映画[えいが]を観[み]に行[い]きました。", "Shūmatsu ni shinsaku no eiga o mi ni ikimashita.",
                    mt("I went to watch a new movie over the weekend.", "ذهبت لمشاهدة فيلم جديد في عطلة نهاية الأسبوع.", "Je suis allé voir un nouveau film.", "Am Wochenende sah ich einen neuen Film.", "Fui a ver una película nueva.", "周末去看了一部新电影。"))
            ),
            commonMistakes = "Using 観る for glancing at your phone or checking a clock (use 見る)."
        ),
        WordComparison(
            id = "wd_003", left = "聞く", leftReading = "きく", right = "聴く", rightReading = "きく",
            jlptLevel = JlptLevel.N3,
            meaningSummary = mt("聞く = hear/ask. 聴く = listen intently (music, lectures, counsel).", "聞く للسمع أو السؤال، و 聴く للاستماع بتركيز كالموسيقى والمحاضرات.", "聞く = entendre/demander ; 聴く = écouter attentivement.", "聞く = hören/fragen; 聴く = aufmerksam zuhören.", "聞く = oír/preguntar; 聴く = escuchar atentamente.", "聞く指听到或询问；聴く指专心倾听（音乐、讲座等）。"),
            nuanceExplanation = mt("Notice the ear + heart components in 聴 — listening with genuine attention.", "تضم 聴 مكونات الأذن والقلب للدلالة على الإصغاء العميق.", "聴 contient l'oreille et le cœur.", "聴 enthält Ohr und Herz.", "聴 lleva oído y corazón.", "聴字包含耳与心，意为用心倾听。"),
            contextNotes = "Never use 聴く for 'asking a question' (質問を聞く).",
            formalityNote = "聴く is common in music apps, reviews, and counseling.",
            examples = listOf(
                ExampleSentence("寝る前にクラシック音楽を聴くのが好きです。", "寝[ね]る前[まえ]にクラシック音楽[おんがく]を聴[き]くのが好[す]きです。", "Neru mae ni kurashikku ongaku o kiku no ga suki desu.",
                    mt("I like listening attentively to classical music before bed.", "أحب الإصغاء للموسيقى الكلاسيكية قبل النوم.", "J'aime écouter de la musique classique avant de dormir.", "Vor dem Schlafen höre ich gern Klassik.", "Me gusta escuchar música clásica antes de dormir.", "睡前我喜欢静静听古典音乐。"))
            ),
            commonMistakes = "Writing *先生に聴く when asking a question."
        ),
        WordComparison(
            id = "wd_004", left = "暖かい", leftReading = "あたたかい", right = "温かい", rightReading = "あたたかい",
            jlptLevel = JlptLevel.N3,
            meaningSummary = mt("暖かい = warm weather/air/season. 温かい = warm touch/food/kind heart.", "暖かい لطقس الجو، و 温かい للملمس والطعام والمشاعر الدافئة.", "暖かい = climat doux ; 温かい = objet chaud / cœur chaleureux.", "暖かい = warmes Wetter; 温かい = warme Speise/Herz.", "暖かい = clima templado; 温かい = comida o trato cálido.", "暖かい指气候/空气暖；温かい指手感/食物/内心温暖。"),
            nuanceExplanation = mt("Think: 日 (sun) in 暖 = atmosphere; 氵 (water) in 温 = soup, bath, heart.", "رمز الشمس في 暖 يرتبط بالجو، ورمز الماء في 温 بالطعام والقلب.", "暖 = soleil/climat ; 温 = eau/chaleur humaine.", "暖 = Sonne/Luft; 温 = Wasser/Menschlichkeit.", "暖 = sol/clima; 温 = agua/calidez.", "暖带日字旁指天气，温带三点水指食物与人心。"),
            contextNotes = "温かい言葉 = warm words; 暖かい春の日 = warm spring day.",
            formalityNote = "Neutral.",
            examples = listOf(
                ExampleSentence("暖かい日に、温かいスープをいただきました。", "暖[あたた]かい日[ひ]に、温[あたた]かいスープをいただきました。", "Atatakai hi ni, atatakai sūpu o itadakimashita.",
                    mt("On a warm day, I enjoyed a warm soup.", "في يوم دافئ تناولت حساءً ساخناً.", "Par une journée douce, j'ai bu une soupe chaude.", "An einem warmen Tag aß ich warme Suppe.", "En un día cálido tomé sopa caliente.", "在暖和的日子里喝了一碗热汤。"))
            ),
            commonMistakes = "Using 暖かい for hot coffee or tea."
        ),
        WordComparison(
            id = "wd_005", left = "上手", leftReading = "じょうず", right = "得意", rightReading = "とくい",
            jlptLevel = JlptLevel.N4,
            meaningSummary = mt("上手 praises someone's skill objectively. 得意 expresses personal confidence/specialty.", "上手 للمديح الموضوعي بمهارة الغير، و 得意 للتعبير عن الثقة الشخصية أو التخصص.", "上手 = compliment objectif ; 得意 = point fort personnel.", "上手 = Lob für andere; 得意 = eigene Stärke.", "上手 = elogio objetivo; 得意 = fuerte personal.", "上手多用来夸别人；得意用来谈自己擅长的事。"),
            nuanceExplanation = mt("Saying 私は日本語が上手です can sound boastful; say 得意です or まだ勉強中です.", "قول 私は…が上手です قد يبدو متفاخراً؛ الأفضل استخدام 得意.", "Évitez 上手 pour vous-même.", "Für sich selbst lieber 得意 nutzen.", "Para uno mismo usa 得意.", "一般不夸自己上手，说自己擅长多用得意。"),
            contextNotes = "Opposite pairs: 上手 ↔ 下手, 得意 ↔ 苦手.",
            formalityNote = "Polite humility matters strongly in Japanese.",
            examples = listOf(
                ExampleSentence("料理は得意ですが、歌はあまり上手ではありません。", "料理[りょうり]は得意[とくい]ですが、歌[うた]はあまり上手[じょうず]ではありません。", "Ryōri wa tokui desu ga, uta wa amari jōzu de wa arimasen.",
                    mt("Cooking is my strong point, though I'm not great at singing.", "الطبخ نقطتي القوية لكني لست بارعاً في الغناء.", "La cuisine est mon fort, pas le chant.", "Kochen liegt mir, Singen weniger.", "Cocinar es mi fuerte, cantar no tanto.", "我擅长做饭，但不太会唱歌。"))
            ),
            commonMistakes = "Complimenting a child or boss? Use 上手 carefully (for superiors, prefer お上手ですね or avoid patronizing tone)."
        ),
        WordComparison(
            id = "wd_006", left = "知る", leftReading = "しる", right = "分かる", rightReading = "わかる",
            jlptLevel = JlptLevel.N5,
            meaningSummary = mt("知る = know a fact/person. 分かる = understand/comprehend.", "知る لمعرفة حقيقة أو شخص، و 分かる للفهم والاستيعاب.", "知る = savoir (fait) ; 分かる = comprendre.", "知る = wissen/kennen; 分かる = verstehen.", "知る = saber/conocer; 分かる = comprender.", "知る指知道事实/认识人；分かる指理解、明白。"),
            nuanceExplanation = mt("You can know (知っている) a word's spelling without truly understanding (分かる) its nuance.", "يمكن أن تعرف الكلمة (知っている) دون فهم عمقها (分かる).", "On peut connaître un fait sans le comprendre.", "Wissen ≠ Verstehen.", "Saber ≠ entender.", "知道事实用知る，真正弄懂用分かる。"),
            contextNotes = "Negative of 知っている is 知らない (not *知っていない).",
            formalityNote = "Neutral everyday verbs.",
            examples = listOf(
                ExampleSentence("ルールは知っていますが、理由が分かりません。", "ルールは知[し]っていますが、理由[りゆう]が分[わ]かりません。", "Rūru wa shitte imasu ga, riyū ga wakarimasen.",
                    mt("I know the rule, but I don't understand the reason.", "أعرف القاعدة لكنني لا أفهم السبب.", "Je connais la règle, sans comprendre pourquoi.", "Ich kenne die Regel, verstehe aber den Grund nicht.", "Conozco la regla, pero no entiendo el motivo.", "我知道规则，但不明白原因。"))
            ),
            commonMistakes = "Saying *あの人が分かります for 'I know that person' (must be 知っています)."
        ),
        WordComparison(
            id = "wd_007", left = "暑い", leftReading = "あつい", right = "熱い", rightReading = "あつい",
            jlptLevel = JlptLevel.N5,
            meaningSummary = mt("暑い = hot weather/climate. 熱い = hot object/drink/passion.", "暑い لحرارة الجو، و熱い لسخونة الأشياء والطعام والحماس.", "暑い = climat chaud ; 熱い = objet/liquide chaud.", "暑い = heißes Wetter; 熱い = heiße Dinge.", "暑い = clima caluroso; 熱い = objeto caliente.", "暑い指天气热；熱い指物体/饮品烫或心情炽热。"),
            nuanceExplanation = mt("Match with 寒い (cold weather) vs 冷たい (cold object/touch).", "تقابل 暑い كلمة 寒い، وتقابل 熱い كلمة 冷たい.", "Opposé à 寒い vs 冷たい.", "Gegenstück zu 寒い vs. 冷たい.", "Opuesto a 寒い vs 冷たい.", "暑い反义词是寒い；熱い反义词是冷たい。"),
            contextNotes = "Also note 厚い (thick) shares the exact same reading あつい!",
            formalityNote = "Neutral everyday adjectives.",
            examples = listOf(
                ExampleSentence("暑い夏でも、熱いお茶を飲むと落ち着きます。", "暑[あつ]い夏[なつ]でも、熱[あつ]いお茶[ちゃ]を飲[の]むと落[お]ち着[つ]きます。", "Atsui natsu demo, atsui ocha o nomu to ochitsukimasu.",
                    mt("Even in hot summer, drinking hot tea calms me down.", "حتى في الصيف الحار، شرب الشاي الساخن يهدئني.", "Même en été chaud, le thé brûlant apaise.", "Selbst im heißen Sommer beruhigt heißer Tee.", "Incluso en verano caluroso, el té caliente calma.", "即便在炎热夏天，喝杯热茶也能静下心来。"))
            ),
            commonMistakes = "Writing *暑いスープ instead of 熱いスープ."
        ),
        WordComparison(
            id = "wd_008", left = "合う", leftReading = "あう", right = "会う", rightReading = "あう",
            jlptLevel = JlptLevel.N4,
            meaningSummary = mt("合う = fit/match/agree. 会う = meet a person.", "合う للتناسب والتوافق، و会う للقاء الأشخاص.", "合う = convenir/correspondre ; 会う = rencontrer.", "合う = passen/stimmen; 会う = treffen.", "合う = encajar/coincidir; 会う = reunirse.", "合う指合适、吻合；会う指见面。"),
            nuanceExplanation = mt("合う checks compatibility (sizes, schedules, answers). 会う always refers to meeting someone (or 遭う for encountering accidents).", "合う للملاءمة والمقاس والاتفاق، و会う لمقابلة شخص.", "合う = taille/accord ; 会う = personne.", "合う = Größe/Meinung; 会う = Person.", "合う = ajuste; 会う = persona.", "合う表示尺寸/观点吻合；会う表示人与人会面。"),
            contextNotes = "遭う (あう) is used for misfortune (事故に遭う).",
            formalityNote = "Neutral.",
            examples = listOf(
                ExampleSentence("気が合う友達に駅で会いました。", "気[き]が合[あ]う友達[ともだち]に駅[えき]で会[あ]いました。", "Ki ga au tomodachi ni eki de aimashita.",
                    mt("I met a friend I click with at the station.", "التقيت بصديق أنسجم معه عند المحطة.", "J'ai retrouvé un ami sur la même longueur d'onde.", "Ich traf einen seelenverwandten Freund.", "Me reuní con un amigo afín.", "在车站见到了很投缘的朋友。"))
            ),
            commonMistakes = "Using 合う for meeting people (*友達に合う×)."
        ),
        WordComparison(
            id = "wd_009", left = "撮る", leftReading = "とる", right = "取る", rightReading = "とる",
            jlptLevel = JlptLevel.N4,
            meaningSummary = mt("撮る = take photos/video. 取る = take/get/pick up generally.", "撮る لالتقاط الصور والفيديو، و取る للأخذ والالتقاط عموماً.", "撮る = photographier/filmer ; 取る = prendre.", "撮る = fotografieren; 取る = nehmen.", "撮る = fotografiar; 取る = tomar.", "撮る专指拍照录像；取る泛指拿取、获得。"),
            nuanceExplanation = mt("Also remember 採る (gather/hire/adopt: 採用) and 摂る (take nutrients/meals).", "تذكّر أيضاً 採る (الانتقاء/التوظيف) و摂る (تناول الغذاء).", "Voir aussi 採る (recruter) et 摂る (nutriments).", "Auch 採る und 摂る merken.", "También 採る y 摂る.", "另有採る（采摘/录用）、摂る（摄取营养）。"),
            contextNotes = "All share pitch-neutral reading とる.",
            formalityNote = "Standard.",
            examples = listOf(
                ExampleSentence("休みを取って、桜の写真を撮りました。", "休[やす]みを取[と]って、桜[さくら]の写真[しゃしん]を撮[と]りました。", "Yasumi o totte, sakura no shashin o torimashita.",
                    mt("I took a day off and took photos of cherry blossoms.", "أخذت إجازة والتقطت صوراً لأزهار الكرز.", "J'ai pris un jour et photographié les cerisiers.", "Ich nahm frei und fotografierte Kirschblüten.", "Pedí el día libre y fotografié los cerezos.", "请了假去拍了樱花的照片。"))
            ),
            commonMistakes = "Writing *写真を取る instead of 写真を撮る."
        ),
        WordComparison(
            id = "wd_010", left = "見る", leftReading = "みる", right = "診る", rightReading = "みる",
            jlptLevel = JlptLevel.N2,
            meaningSummary = mt("見る = look/see. 診る = medically examine a patient.", "見る للنظر العام، و診る لفحص الطبيب للمريض.", "見る = voir ; 診る = ausculter (médecin).", "見る = sehen; 診る = ärztlich untersuchen.", "見る = ver; 診る = examinar médicamente.", "見る指看；診る专指医生诊察。"),
            nuanceExplanation = mt("The speech radical 言 in 診 signals careful clinical diagnosis (診察 = medical exam). 看る means tending/nursing someone.", "جذر 診 يدل على التشخيص الطبي، و看る على رعاية المريض.", "診 = diagnostic ; 看 = soigner.", "診 = Untersuchung; 看 = pflegen.", "診 = diagnóstico; 看 = cuidar.", "診表示医疗诊断，看る表示看护照顾。"),
            contextNotes = "In clinics you'll frequently see 診察 and 診断.",
            formalityNote = "Professional/written nuance.",
            examples = listOf(
                ExampleSentence("お医者さんに喉を診てもらいました。", "お医者[いしゃ]さんに喉[のど]を診[み]てもらいました。", "Oisha-san ni nodo o mite moraimashita.",
                    mt("I had the doctor examine my throat.", "فحص الطبيب حلقي.", "Le médecin a examiné ma gorge.", "Der Arzt hat meinen Hals untersucht.", "El médico me examinó la garganta.", "让医生检查了一下喉咙。"))
            ),
            commonMistakes = "Using 診る for glancing at X-ray papers casually (use 見る for documents, 診る for patients)."
        ),
        WordComparison(
            id = "wd_011", left = "変える", leftReading = "かえる", right = "替える", rightReading = "かえる",
            jlptLevel = JlptLevel.N3,
            meaningSummary = mt("変える = change form/direction/mind. 替える = swap/replace one item with another.", "変える لتغيير الحال أو الخطة، و替える للاستبدال بشيء آخر.", "変える = modifier ; 替える = échanger/remplacer.", "変える = ändern; 替える = austauschen.", "変える = cambiar; 替える = sustituir.", "変える指改变状态/方针；替える指更换/替换物品。"),
            nuanceExplanation = mt("代える means substitute in place of (role/representative). 換える means exchange equivalent value (currency 両替).", "代える للإنابة أو التعويض، و換える للصرف والمبادلة.", "代える = suppléer ; 換える = convertir.", "代える = vertreten; 換える = umtauschen.", "代える = suplir; 換える = canjear.", "代える指代替角色；換える指等价兑换。"),
            contextNotes = "Four-way homophone classic on JLPT N2/N1!",
            formalityNote = "Standard written distinction.",
            examples = listOf(
                ExampleSentence("予定を変えて、別の服に着替えました。", "予定[よてい]を変[か]えて、別[べつ]の服[ふく]に着替[きが]えました。", "Yotei o kaete, betsu no fuku ni kigaemashita.",
                    mt("I changed my plans and swapped into different clothes.", "غيّرت خطتي وبدّلت ملابسي.", "J'ai changé mes plans et mes vêtements.", "Ich änderte den Plan und zog mich um.", "Cambié mis planes y me cambié de ropa.", "我改变了计划，并换了一身衣服。"))
            ),
            commonMistakes = "Using 変える instead of 替える for changing trains (乗り換える) or batteries (電池を替える)."
        ),
        WordComparison(
            id = "wd_012", left = "硬い", leftReading = "かたい", right = "堅い", rightReading = "かたい",
            jlptLevel = JlptLevel.N2,
            meaningSummary = mt("硬い = physically hard/stiff. 堅い = firm/solid/trustworthy (promises, bonds).", "硬い للصلابة المادية، و堅い للصلابة المعنوية والثقة.", "硬い = dur physiquement ; 堅い = ferme/fiable.", "硬い = physisch hart; 堅い = verlässlich/fest.", "硬い = duro físico; 堅い = firme/seguro.", "硬い指物理坚硬僵硬；堅い指坚定可靠。"),
            nuanceExplanation = mt("固い adds the nuance of tightly joined/frozen/fixed (絆が固い, 固い決意).", "固い تضيف معنى التماسك والشدّ والعزم.", "固い = soudé, résolu.", "固い = fest verbunden.", "固い = sólido y unido.", "固い强调牢固凝固或意志坚定。"),
            contextNotes = "Use 硬い for bread, rocks, expressions; 堅い for jobs, promises, defense.",
            formalityNote = "Elevated written nuance.",
            examples = listOf(
                ExampleSentence("このパンは硬いですが、二人の友情は堅いです。", "このパンは硬[かたい]ですが、二人[ふたり]の友情[ゆうじょう]は堅[かた]いです。", "Kono pan wa katai desu ga, futari no yūjō wa katai desu.",
                    mt("This bread is hard, but their friendship is rock-solid.", "هذا الخبز قاسٍ، لكن صداقتهما متينة.", "Ce pain est dur, mais leur amitié est solide.", "Das Brot ist hart, aber ihre Freundschaft fest.", "Este pan está duro, pero su amistad es firme.", "这面包很硬，但两人的友谊很坚定。"))
            ),
            commonMistakes = "Using 硬い for a firm handshake or steady job (堅い仕事)."
        )
    )
}
