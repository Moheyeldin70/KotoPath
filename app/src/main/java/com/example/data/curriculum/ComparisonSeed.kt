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
        ),
        GrammarComparison(
            id = "gd_019", left = "に", right = "で", jlptLevel = JlptLevel.N5,
            sharedMeaning = mt("location markers ('in / at')", "أداتا المكان (في / عند)", "marqueurs de lieu", "Ortspartikeln", "marcadores de lugar", "地点助词（在）"),
            mainDifference = mt("に marks static existence, destinations, and specific points in time. で marks the stage where an ACTION takes place or the tool/means.", "に للوجود الثابت والوجهة والوقت المحدد، أما で فمكان وقوع الفعل أو الأداة.", "に = existence/destination ; で = lieu d'action/moyen.", "に = Dasein/Ziel; で = Handlungsort/Mittel.", "に = existencia/destino; で = lugar de acción.", "に表存在、目的地、具体时间点；で表动作发生场所或手段。"),
            whenLeft = mt("いる / ある / 住む / 行く / 七時に.", "أفعال الوجود والسكن والاتجاه والوقت.", "Existence, destination, heure.", "Sein, Ziel, Uhrzeit.", "Existencia y destino.", "存在、居住、到达、时间点。"),
            whenRight = mt("食べる / 勉強する / 電車で行く / 日本語で.", "الأفعال الحركية ووسيلة النقل واللغة.", "Actions, transports, langue.", "Handlungen, Verkehrsmittel.", "Acciones, medio.", "动作发生地、交通工具、语言。"),
            interchangeable = "Almost never interchangeable without changing grammar or nuance (except minor shifts with 住む/置く).",
            notInterchangeable = "*駅であります× (for a building) → 駅にあります○; *図書館に勉強します× → 図書館で勉強します○.",
            examples = listOf(
                ExampleSentence("図書館に本がたくさんあります。図書館で本を読みます。", "図書館[としょかん]に本[ほん]がたくさんあります。図書館[としょかん]で本[ほん]を読[よ]みます。", "Toshokan ni hon ga takusan arimasu. Toshokan de hon o yomimasu.",
                    mt("There are many books in the library. I read books at the library.", "توجد كتب كثيرة في المكتبة. أقرأ الكتب في المكتبة.", "Il y a des livres à la bibliothèque. J'y lis.", "In der Bibliothek gibt es Bücher. Ich lese dort.", "Hay libros en la biblioteca. Leo allí.", "图书馆里有很多书。我在图书馆看书。"))
            ),
            commonMistakes = "Using に with active verbs like 食べる or 働く."
        ),
        GrammarComparison(
            id = "gd_020", left = "たら", right = "ば", jlptLevel = JlptLevel.N4,
            sharedMeaning = mt("if / when (conditional)", "إذا / لو (الشرط)", "si (conditionnel)", "wenn / falls", "si (condicional)", "如果 / ……的话"),
            mainDifference = mt("たら works broadly for concrete, one-off events and temporal sequence. ば emphasizes the general hypothetical condition ('if A holds, then B').", "たら أوسع استخداماً للمواقف الواقعية والتتابع، وば للشرط الافتراضي العام.", "たら = concret/séquentiel ; ば = hypothèse générale.", "たら = konkret/zeitlich; ば = allgemeine Bedingung.", "たら = concreto; ば = hipótesis general.", "たら适用最广，兼顾先后与具体条件；ば偏重一般性假定条件。"),
            whenLeft = mt("Past discovery, one-off future sequence, everyday spoken 'if'.", "الاستخدام اليومي والتتابع الزمني.", "Usage quotidien, séquence.", "Alltag, Abfolge.", "Uso diario.", "日常口语、先后顺序、意外发现。"),
            whenRight = mt("General truths, proverbs, regrets (〜ばよかった), 〜ば〜ほど.", "القواعد العامة والندم والتناسب.", "Vérités générales, regrets.", "Regeln, Bedauern.", "Verdades generales.", "普遍规律、后悔（ばよかった）、越……越……。"),
            interchangeable = "Many neutral future conditions (安かったら / 安ければ買います).",
            notInterchangeable = "After a verb of action, ば cannot precede commands/requests (*東京へ行けば電話してください× → 行ったら○).",
            examples = listOf(
                ExampleSentence("もっと早く出発すればよかった。", "もっと早[はや]く出発[しゅっぱつ]すればよかった。", "Motto hayaku shuppatsu sureba yokatta.",
                    mt("I wish I had departed earlier.", "ليتني غادرتُ أبكر.", "J'aurais dû partir plus tôt.", "Ich hätte früher losfahren sollen.", "Ojalá hubiera salido antes.", "要是早点出发就好了。"))
            ),
            commonMistakes = "Putting commands after action-verb ば clauses."
        ),
        GrammarComparison(
            id = "gd_021", left = "たあとで", right = "てから", jlptLevel = JlptLevel.N4,
            sharedMeaning = mt("after doing A, do B", "بعد فعل أ افعل ب", "après avoir fait A", "nachdem A", "después de A", "……之后"),
            mainDifference = mt("たあとで allows a gap in time between A and B. てから implies B follows directly or requires A as a prerequisite ('only after A').", "たあとで تسمح بفاصل زمني، وてから توحي بالتتابع المباشر أو اشتراط إتمام أ.", "たあとで = délai possible ; てから = aussitôt / condition.", "たあとで = Zeitlücke; てから = direkt danach.", "たあとで = lapso; てから = requisito inmediato.", "たあとで允许间隔；てから强调紧接着或以此为前提。"),
            whenLeft = mt("Planning ordered steps separated in time (卒業したあとで留学する).", "ترتيب خطوات متباعدة زمنياً.", "Étapes espacées.", "Getrennte Schritte.", "Pasos separados.", "时间间隔较明显的先后步骤。"),
            whenRight = mt("Immediate sequence, prerequisites, or 'since doing A' (日本に来てから三年).", "التتابع الفوري أو المدة منذ حدث.", "Suite immédiate ou « depuis que ».", "Sofort danach oder „seitdem“.", "Desde que / enseguida.", "紧接动作、必要前提、“自从……以来”。"),
            interchangeable = "Daily routines (手を洗ってから / 洗ったあとで食べます).",
            notInterchangeable = "For elapsed time 'since' (日本に来てから二年○, *来たあとで二年×).",
            examples = listOf(
                ExampleSentence("日本に来てから、もう一年が経ちました。", "日本[にほん]に来[き]てから、もう一年[いちねん]が経[た]ちました。", "Nihon ni kite kara, mō ichinen ga tachimashita.",
                    mt("One year has already passed since I came to Japan.", "مر عام كامل بالفعل منذ قدومي إلى اليابان.", "Un an déjà depuis mon arrivée au Japon.", "Seit meiner Ankunft ist schon ein Jahr vergangen.", "Ya pasó un año desde que llegué.", "来日本已经过去一年了。"))
            ),
            commonMistakes = "Using たあとで to mean 'since (duration elapsed)'."
        ),
        GrammarComparison(
            id = "gd_022", left = "だけ", right = "しか〜ない", jlptLevel = JlptLevel.N5,
            sharedMeaning = mt("only", "فقط / لا سوى", "seulement / ne...que", "nur / bloß", "solo / no más que", "只；仅"),
            mainDifference = mt("だけ is neutral and factual (works with positive OR negative). しか MUST pair with a negative verb and feels emphatic ('nothing BUT / not even more than').", "だけ محايدة وتقبل الإثبات والنفي، وしか تتطلب نفياً وتفيد الحصر القوي.", "だけ = neutre ; しか〜ない = restrictif/émotif.", "だけ = neutral; しか〜ない = betont „nur“.", "だけ = neutro; しか〜ない = enfático.", "だけ客观中性；しか必须接否定，带“只有区区……”强调语气。"),
            whenLeft = mt("Simple factual statements (五分だけ待ってください).", "التصريح المحايد بالكمية.", "Fait neutre.", "Neutrale Angabe.", "Dato neutro.", "客观陈述数量或请求。"),
            whenRight = mt("Lamenting scarcity or stressing exclusivity (百円しかない).", "إبراز القلة أو الاستثناء الحصري.", "Insister sur le manque.", "Mangel betonen.", "Enfatizar escasez.", "强调数量太少或别无选择。"),
            interchangeable = "Only when restating quantity with shifted tone (一つだけある ≈ 一つしかない).",
            notInterchangeable = "*百円しかあります× (grammatically wrong — always negative!).",
            examples = listOf(
                ExampleSentence("財布に五百円しか残っていません。", "財布[さいふ]に五百円[ごひゃくえん]しか残[のこ]っていません。", "Saifu ni gohyaku-en shika nokotte imasen.",
                    mt("I only have 500 yen left in my wallet.", "لم يتبق في محفظتي سوى 500 ين.", "Il ne me reste que 500 yens.", "Ich habe nur noch 500 Yen übrig.", "Solo me quedan 500 yenes.", "钱包里只剩下500日元了。"))
            ),
            commonMistakes = "Using しか with an affirmative verb, or dropping を wrongly before だけ."
        ),
        GrammarComparison(
            id = "gd_023", left = "まで", right = "までに", jlptLevel = JlptLevel.N4,
            sharedMeaning = mt("until vs. by (deadline)", "حتى (استمرار) مقابل قبل/بحلول (موعد)", "jusqu'à vs d'ici", "bis (Dauer) vs bis spätestens (Frist)", "hasta vs para antes de", "直到…… vs 在……之前"),
            mainDifference = mt("まで marks the END of a continuous state/action ('until 5 PM'). までに marks a DEADLINE by which a single action must finish ('by 5 PM').", "まで تحدد نهاية فعل مستمر، أما までに فتحدد موعداً نهائياً لإنجاز فعل.", "まで = durée continue ; までに = échéance.", "まで = Zeitraum; までに = Frist.", "まで = continuidad; までに = fecha límite.", "まで表示动作持续到某时；までに表示必须在某时之前完成。"),
            whenLeft = mt("Continuous verbs: 働く, 待つ, 開いている, 寝る.", "الأفعال المستمرة كالعمل والانتظار.", "Actions continues.", "Dauerhafte Handlungen.", "Acciones continuas.", "持续性动作或状态。"),
            whenRight = mt("Punctual deadlines: 提出する, 帰る, 連絡する, 予約する.", "المواعيد النهائية للتسليم أو العودة.", "Échéances précises.", "Punktuelle Fristen.", "Plazos fijos.", "一次性动作的截止期限。"),
            interchangeable = "Rarely interchangeable — choosing the wrong one alters whether the action repeats or happens once!",
            notInterchangeable = "*五時までレポートを出してください× (sounds like submitting repeatedly!) → 五時までに○.",
            examples = listOf(
                ExampleSentence("五時まで働いて、金曜日までに報告書を出します。", "五時[ごじ]まで働[はたら]いて、金曜日[きんようび]までに報告書[ほうこくしょ]を出[だ]します。", "Goji made hataraite, kinyōbi made ni hōkokusho o dashimasu.",
                    mt("I work until 5 o'clock, and I'll submit the report by Friday.", "أعمل حتى الخامسة، وسأسلّم التقرير بحلول الجمعة.", "Je travaille jusqu'à 17h et rends le rapport d'ici vendredi.", "Ich arbeite bis 17 Uhr und gebe den Bericht bis Freitag ab.", "Trabajo hasta las 5 y entrego el informe para el viernes.", "我工作到五点，并在周五前提交报告。"))
            ),
            commonMistakes = "Using まで instead of までに for assignment deadlines."
        ),
        GrammarComparison(
            id = "gd_024", left = "あげる", right = "くれる", jlptLevel = JlptLevel.N4,
            sharedMeaning = mt("to give (direction of favor)", "يعطي (اتجاه العطاء)", "donner (perspective)", "geben (Richtung)", "dar (perspectiva)", "给（视角方向）"),
            mainDifference = mt("あげる = I/someone gives OUTWARD to someone else. くれる = someone gives INWARD to ME or my in-group (family/friends). Contrast with もらう = receiving from someone's viewpoint.", "あげる للإعطاء منك أو لغيرك، وくれる للإعطاء إليك أو لمقربيك، وもらう للتلقي.", "あげる = vers l'extérieur ; くれる = vers moi/nous.", "あげる = weg von mir; くれる = zu mir/uns.", "あげる = hacia fuera; くれる = hacia mí.", "あげる向外给他人；くれる向“我/己方”给；もらう从接受者视角说得到。"),
            whenLeft = mt("I give to you/him, or A gives to B (outside your circle).", "الإعطاء من المتكلم للآخرين.", "Je donne à quelqu'un.", "Ich gebe jemandem.", "Yo doy a otro.", "我→他人，或第三人→第三人。"),
            whenRight = mt("Someone gives to ME or my family (友達が本をくれた).", "إعطاء الآخرين للمتكلم أو عائلته.", "On me donne.", "Jemand gibt mir.", "Alguien me da.", "他人→我/我的家人朋友。"),
            interchangeable = "Never interchangeable on the same giver/receiver direction!",
            notInterchangeable = "*友達は私に本をあげました× → 友達は私に本をくれました○.",
            examples = listOf(
                ExampleSentence("私は弟に時計をあげて、母は私にマフラーをくれました。", "私[わたし]は弟[おとうと]に時計[とけい]をあげて、母[はは]は私[わたし]にマフラーをくれました。", "Watashi wa otōto ni tokei o agete, haha wa watashi ni mafurā o kuremashita.",
                    mt("I gave my brother a watch, and my mother gave me a scarf.", "أعطيتُ أخي ساعة، وأعطتني أمي وشاحاً.", "J'ai offert une montre à mon frère ; ma mère m'a offert une écharpe.", "Ich gab meinem Bruder eine Uhr, meine Mutter mir einen Schal.", "Di un reloj a mi hermano y mi madre me dio una bufanda.", "我给了弟弟一块表，妈妈给了我一条围巾。"))
            ),
            commonMistakes = "Using あげる when someone gives something to you."
        )
    ).sortedBy { it.jlptLevel.rank }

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
        ),
        WordComparison(
            id = "wd_013", left = "探す", leftReading = "さがす", right = "捜す", rightReading = "さがす",
            jlptLevel = JlptLevel.N3,
            meaningSummary = mt("探す = look for something desired/new. 捜す = search for something lost/missing.", "探す للبحث عما تريده، و捜す للبحث عما فُقد.", "探す = chercher ce qu'on veut ; 捜す = rechercher ce qui est perdu.", "探す = Gewünschtes suchen; 捜す = Vermisstes suchen.", "探す = buscar algo nuevo; 捜す = buscar algo perdido.", "探す指寻找想要的东西；捜す指搜寻丢失的人或物。"),
            nuanceExplanation = mt("Use 探す for apartments, jobs, restaurants. Use 捜す for lost wallets, missing keys, or missing persons.", "استخدم 探す للشقق والوظائف و捜す للمفقودات.", "Appartement/emploi : 探す ; objet perdu : 捜す.", "Wohnung: 探す; Schlüssel/Person: 捜す.", "Piso/trabajo: 探す; perdido: 捜す.", "找工作租房用探す；找钥匙或寻人用捜す。"),
            contextNotes = "In everyday messaging, hiragana さがす is also common.",
            formalityNote = "Useful kanji distinction in JLPT N3–N1 reading.",
            examples = listOf(
                ExampleSentence("駅で落とした鍵を捜しながら、新しい家も探している。", "駅[えき]で落[お]とした鍵[かぎ]を捜[さが]しながら、新[あたら]しい家[いえ]も探[さが]している。", "Eki de otoshita kagi o sagashinagara, atarashii ie mo sagashite iru.",
                    mt("While searching for the key I dropped at the station, I'm also looking for a new home.", "أبحث عن المفتاح المفقود بينما أبحث عن منزل جديد أيضاً.", "Je cherche mes clés perdues et un nouvel appartement.", "Ich suche den verlorenen Schlüssel und eine neue Wohnung.", "Busco la llave perdida y una casa nueva.", "一边寻找在车站弄丢的钥匙，一边也在找新房子。"))
            ),
            commonMistakes = "Using 捜す for browsing jobs or recipes (use 探す)."
        ),
        WordComparison(
            id = "wd_014", left = "直る", leftReading = "なおる", right = "治る", rightReading = "なおる",
            jlptLevel = JlptLevel.N4,
            meaningSummary = mt("直る = get fixed/repaired (objects, habits). 治る = heal/recover (illness, injuries).", "直る لإصلاح الأشياء والعادات، و治る للشفاء من المرض.", "直る = être réparé ; 治る = guérir.", "直る = repariert werden; 治る = heilen.", "直る = arreglarse; 治る = curarse.", "直る指物体修好或改正；治る指疾病伤痛痊愈。"),
            nuanceExplanation = mt("Match the transitive forms too: 直す (fix a PC/mistake) vs 治す (cure a cold/illness).", "قابل الفعلين المتعديين: 直す للأجهزة و治す للأمراض.", "Transitif : 直す vs 治す.", "Transitiv: 直す vs. 治す.", "Transitivo: 直す vs 治す.", "他动词对应同样区分：直す（修理）与治す（治愈）。"),
            contextNotes = "The water radical 氵 in 治 hints at calm healing.",
            formalityNote = "Standard.",
            examples = listOf(
                ExampleSentence("パソコンが直って、風邪もすっかり治りました。", "パソコンが直[なお]って、風邪[かぜ]もすっかり治[なお]りました。", "Pasokon ga naotte, kaze mo sukkari naorimashita.",
                    mt("My PC is fixed, and my cold has completely healed.", "تم إصلاح حاسوبي وشُفيت تماماً من نزلة البرد.", "Mon PC est réparé et mon rhume est guéri.", "Mein PC geht wieder und die Erkältung ist weg.", "Se arregló mi PC y se me curó el resfriado.", "电脑修好了，感冒也完全好了。"))
            ),
            commonMistakes = "Writing *風邪が直る instead of 風邪が治る."
        ),
        WordComparison(
            id = "wd_015", left = "答える", leftReading = "こたえる", right = "応える", rightReading = "こたえる",
            jlptLevel = JlptLevel.N2,
            meaningSummary = mt("答える = answer a question. 応える = live up to / respond to expectations or feelings.", "答える للإجابة عن سؤال، و応える للاستجابة للتوقعات والمشاعر.", "答える = répondre à une question ; 応える = répondre à une attente.", "答える = Frage beantworten; 応える = Erwartung erfüllen.", "答える = contestar; 応える = responder a expectativas.", "答える指回答问题；応える指回应期待或呼声。"),
            nuanceExplanation = mt("Use 質問に答える for quizzes/interviews; use 期待に応える or 要望に応える for fulfilling hopes/requests.", "استخدم 答える للأسئلة و応える للتوقعات.", "Questions : 答える ; attentes : 応える.", "Fragen: 答える; Erwartungen: 応える.", "Preguntas: 答える; expectativas: 応える.", "答题用答える；不负众望（期待に応える）用応える。"),
            contextNotes = "Same reading こたえる, also compare 堪える (bear/endure).",
            formalityNote = "Elevated written nuance for 応える.",
            examples = listOf(
                ExampleSentence("質問に丁寧に答え、みんなの期待に応えた。", "質問[しつもん]に丁寧[ていねい]に答[こた]え、みんなの期待[きたい]に応[こた]えた。", "Shitsumon ni teinei ni kotae, minna no kitai ni kotaeta.",
                    mt("She answered the questions politely and lived up to everyone's expectations.", "أجابت بأدب ولبّت توقعات الجميع.", "Elle a répondu poliment et comblé les attentes.", "Sie antwortete höflich und erfüllte alle Erwartungen.", "Respondió con cortesía y cumplió las expectativas.", "她礼貌地回答了问题，回应了大家的期待。"))
            ),
            commonMistakes = "Using 答える in 期待に〜."
        ),
        WordComparison(
            id = "wd_016", left = "作る", leftReading = "つくる", right = "造る", rightReading = "つくる",
            jlptLevel = JlptLevel.N3,
            meaningSummary = mt("作る = make/create generally. 造る = build/manufacture on a large scale (ships, sake, buildings).", "作る للصنع العام، و造る للتصنيع الضخم كالسفن والمباني والساكي.", "作る = faire en général ; 造る = bâtir/brasser.", "作る = herstellen; 造る = groß bauen/brauen.", "作る = hacer; 造る = construir/elaborar.", "作る泛指制作；造る指大规模建造、酿造（船、酒、建筑）。"),
            nuanceExplanation = mt("Also note 創る means create something original/artistic (作品, 歴史).", "كما تعني 創る الإبداع الفني الأصيل.", "創る = créer une œuvre originale.", "創る = schöpferisch erschaffen.", "創る = crear algo original.", "另有創る，指原创性创作（作品、未来）。"),
            contextNotes = "Everyday meals, plans, and apps always use 作る.",
            formalityNote = "Written distinction.",
            examples = listOf(
                ExampleSentence("母が料理を作る一方、兄は酒を造る仕事をしている。", "母[はは]が料理[りょうり]を作[つく]る一方[いっぽう]、兄[あに]は酒[さけ]を造[つく]る仕事[しごと]をしている。", "Haha ga ryōri o tsukuru ippō, ani wa sake o tsukuru shigoto o shite iru.",
                    mt("While my mother makes meals, my older brother brews sake.", "بينما تعدّ أمي الطعام يعمل أخي في تصنيع الساكي.", "Ma mère cuisine tandis que mon frère brasse du saké.", "Meine Mutter kocht, mein Bruder braut Sake.", "Mi madre cocina y mi hermano elabora sake.", "妈妈做饭，而哥哥从事酿酒工作。"))
            ),
            commonMistakes = "Using 造る for simple everyday cooking (*ご飯を造る×)."
        )
    ).sortedBy { it.jlptLevel.rank }
}
