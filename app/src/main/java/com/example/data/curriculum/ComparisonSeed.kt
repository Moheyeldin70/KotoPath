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
        ),
        GrammarComparison(
            id = "gd_025", left = "ところだ", right = "たばかり", jlptLevel = JlptLevel.N4,
            sharedMeaning = mt("just did ~", "فعلت للتو", "venir de faire", "gerade erst getan", "acabar de hacer", "刚刚……"),
            mainDifference = mt("V-たところだ is strictly objective and immediate (seconds/minutes ago). V-たばかり reflects the speaker's subjective feeling of recency — even days or months later!", "V-たところだ موضوعية وفورية (قبل لحظات فقط)، أما V-たばかり فتعبر عن شعور ذاتي بالقرب الزمني حتى لو مرّ أسبوع أو شهر.", "たところだ = objectif et immédiat ; たばかり = ressenti subjectif.", "たところだ = unmittelbar; たばかり = subjektiv kürzlich.", "たところだ = inmediato; たばかり = subjetivo.", "たところだ客观强调刚结束瞬间；たばかり强调说话人主观觉得没多久。"),
            whenLeft = mt("Just hung up, just finished eating, just walked in the door.", "لحظة الانتهاء الفوري من الفعل.", "Action tout juste achevée.", "Sekunden/Minuten nach Ende.", "Justo al terminar.", "几秒或几分钟前刚结束。"),
            whenRight = mt("Moved to Japan last month, bought a phone last week, just graduated.", "أحداث يشعر المتكلم بأنها جديدة عليه.", "Événement ressenti comme récent.", "Vor Tagen/Monaten, gefühlt neu.", "Algo sentido como reciente.", "上周买的、上月来的等主观新近感。"),
            interchangeable = "When something literally just finished moments ago (さっき帰ったところ / 帰ったばかり).",
            notInterchangeable = "*先月来たところだ× (unnatural!) → 先月来たばかりだ○.",
            examples = listOf(
                ExampleSentence("今着いたところです。／ 先月、日本に来たばかりです。", "今着[いまつ]いたところです。／ 先月[せんげつ]、日本[にほん]に来[き]たばかりです。", "Ima tsuita tokoro desu. / Sengetsu, Nihon ni kita bakari desu.",
                    mt("I just arrived right now. / I just came to Japan last month.", "وصلتُ الآن تماماً. / جئتُ إلى اليابان الشهر الماضي فقط.", "Je viens d'arriver. / Je suis arrivé au Japon le mois dernier.", "Bin gerade angekommen. / Kam erst letzten Monat nach Japan.", "Acabo de llegar. / Llegué a Japón el mes pasado.", "我刚刚才到。／ 我上个月才刚来日本。"))
            ),
            commonMistakes = "Using 〜ところだ with distant time adverbs like 先週 or 先月."
        ),
        GrammarComparison(
            id = "gd_026", left = "間", right = "間に", jlptLevel = JlptLevel.N4,
            sharedMeaning = mt("while / during", "طوال / خلال", "pendant", "während", "mientras / durante", "在……期间"),
            mainDifference = mt("間 (no に) pairs with a continuous action spanning the ENTIRE duration. 間に (with に) marks a single event happening at ONE point inside that period.", "間 (بدون に) لحدث يستمر طوال المدة كلها، و間に (مع に) لحدث واحد يقع في لحظة داخل المدة.", "間 = toute la durée ; 間に = à un moment pendant.", "間 = gesamte Dauer; 間に = irgendwann darin.", "間 = todo el lapso; 間に = un momento dentro.", "間表示贯穿整个期间；間に表示在该期间内发生一次。"),
            whenLeft = mt("Reading all summer, waiting the whole meeting (ずっと〜していた).", "فعل مستمر طوال الوقت المذكور.", "Action continue sur tout l'intervalle.", "Durchgehende Handlung.", "Acción continua.", "一直持续的动作。"),
            whenRight = mt("A package arriving while sleeping, making a call during lunch break.", "حدث عابر أو مكتمل أثناء فترة أخرى.", "Événement ponctuel pendant.", "Einmaliges Ereignis.", "Evento puntual.", "在某时段内完成的单一动作。"),
            interchangeable = "Rarely interchangeable — adding or dropping に changes the aspect completely.",
            notInterchangeable = "*赤ちゃんが寝ている間、郵便が来ました× → 寝ている間に○.",
            examples = listOf(
                ExampleSentence("私がシャワーを浴びている間に、電話がありました。", "私[わたし]がシャワーを浴[あ]びている間[あいだ]に、電話[でんわ]がありました。", "Watashi ga shawā o abite iru aida ni, denwa ga arimashita.",
                    mt("There was a phone call while I was taking a shower.", "رنّ الهاتف بينما كنت أستحم.", "On a appelé pendant ma douche.", "Während ich duschte, rief jemand an.", "Llamaron mientras me duchaba.", "我洗澡期间来了通电话。"))
            ),
            commonMistakes = "Forgetting に when an event only takes a moment inside a longer window."
        ),
        GrammarComparison(
            id = "gd_027", left = "尊敬語", right = "謙譲語", jlptLevel = JlptLevel.N4,
            sharedMeaning = mt("polite respect language (keigo)", "لغة الاحترام اليابانية (كيغو)", "langage de politesse (keigo)", "Höflichkeitssprache (Keigo)", "lenguaje de respeto (keigo)", "敬语"),
            mainDifference = mt("尊敬語 raises the actions of the OTHER person (boss, teacher, guest). 謙譲語 lowers YOUR OWN actions (or your in-group's) toward them.", "尊敬語 ترفع من شأن فعل المخاطب أو الغائب المحترم، و謙譲語 تخفض من شأن فعلك أنت احتراماً له.", "尊敬語 élève l'autre ; 謙譲語 abaisse sa propre action.", "尊敬語 hebt andere; 謙譲語 senkt eigene Handlungen.", "尊敬語 eleva al otro; 謙譲語 humilla la propia acción.", "尊敬语抬高对方动作；谦让语谦称自己一方的动作。"),
            whenLeft = mt("お読みになる, いらっしゃる, 召し上がる, おっしゃる, ご覧になる.", "لأفعال المعلم والمدير والعميل.", "Pour le client, le prof, le chef.", "Für Kunden, Lehrer, Vorgesetzte.", "Para superiores y clientes.", "用于老师、上司、客人。"),
            whenRight = mt("お読みする, 参る, いただく, 申す, 伺う, いたす.", "لأفعالك أنت عند مخاطبة من تحترمهم.", "Pour vos propres actions respectueuses.", "Für eigene bescheidene Handlungen.", "Para acciones propias.", "用于自己对尊长的行为。"),
            interchangeable = "Never interchangeable — swapping them reverses who is being respected!",
            notInterchangeable = "*私が召し上がります× (sounds arrogant) → 私がいただきます○.",
            examples = listOf(
                ExampleSentence("先生はもういらっしゃいましたか。／ 私が駅までご案内いたします。", "先生[せんせい]はもういらっしゃいましたか。／ 私[わたし]が駅[えき]までご案内[あんない]いたします。", "Sensei wa mō irasshaimashita ka. / Watashi ga eki made goannai itashimasu.",
                    mt("Has the teacher arrived yet? / I will guide you to the station.", "هل وصل الأستاذ بالفعل؟ / سأرشدك بنفسي إلى المحطة.", "Le professeur est-il arrivé ? / Je vous guide à la gare.", "Ist der Lehrer schon da? / Ich begleite Sie zum Bahnhof.", "¿Ya llegó el profesor? / Le guío a la estación.", "老师已经到了吗？／ 我来带您去车站。"))
            ),
            commonMistakes = "Using honorific verbs like おっしゃる or いらっしゃる for yourself."
        ),
        GrammarComparison(
            id = "gd_028", left = "つもりだ", right = "予定だ", jlptLevel = JlptLevel.N4,
            sharedMeaning = mt("plan to / going to", "يخطط لـ / من المقرر أن", "prévoir de", "vorhaben / geplant sein", "planear / estar previsto", "打算 / 预定"),
            mainDifference = mt("つもりだ expresses a personal, subjective intention or willpower. 予定だ states an objective schedule or official arrangement.", "つもりだ تعبر عن نية وإرادة شخصية، و予定だ تصف جدولاً زمنياً أو موعداً رسمياً.", "つもりだ = intention personnelle ; 予定だ = programme officiel.", "つもりだ = persönliche Absicht; 予定だ = fester Zeitplan.", "つもりだ = intención; 予定だ = horario oficial.", "つもりだ偏主观意愿与打算；予定だ偏客观日程安排。"),
            whenLeft = mt("Resolutions, study goals, personal decisions (毎日走るつもりです).", "القرارات والأهداف الشخصية.", "Résolutions et projets personnels.", "Eigene Vorsätze.", "Metas personales.", "个人决心和打算。"),
            whenRight = mt("Flight arrivals, business meetings, event calendars (会議は3時の予定です).", "مواعيد الرحلات والاجتماعات الرسمية.", "Horaires de vol, réunions.", "Flüge, Meetings, Kalender.", "Vuelos y reuniones.", "航班时刻、会议日程。"),
            interchangeable = "Casual personal trips (来月京都へ行くつもり / 行く予定).",
            notInterchangeable = "*電車は五時に到着するつもりです× → 到着する予定です○ (trains don't have willpower!).",
            examples = listOf(
                ExampleSentence("来月留学するつもりです。飛行機は八時に出る予定です。", "来月留学[らいげつりゅうがく]するつもりです。飛行機[ひこうき]は八時[はちじ]に出[で]る予定[よてい]です。", "Raigetsu ryūgaku suru tsumori desu. Hikōki wa hachiji ni deru yotei desu.",
                    mt("I intend to study abroad next month. The plane is scheduled to leave at 8.", "أنوي الدراسة بالخارج الشهر القادم. من المقرر إقلاع الطائرة الثامنة.", "Je pars étudier le mois prochain. L'avion décolle à 8h.", "Ich will nächsten Monat im Ausland studieren. Abflug um 8 Uhr.", "Planeo estudiar fuera el mes próximo. El vuelo sale a las 8.", "我打算下个月留学。飞机预定八点起飞。"))
            ),
            commonMistakes = "Using つもりだ for inanimate objects (trains, meetings, weather)."
        ),
        GrammarComparison(
            id = "gd_029", left = "わりには", right = "にしては", jlptLevel = JlptLevel.N3,
            sharedMeaning = mt("considering ~ / for a ~", "بالنظر إلى / بالنسبة لـ", "pour un(e) / compte tenu de", "für ~ / angesichts", "para ser / considerando", "照……来看 / 作为……来说"),
            mainDifference = mt("わりには weighs a general scale or proportion (price, effort, age). にしては compares a case against a specific benchmark category or role.", "わりには تقيس على معيار نسبي عام (السعر/الجهد)، وにしては تقارن بفئة أو دور محدد تماماً.", "わりには = proportion générale ; にしては = norme précise.", "わりには = Verhältnis; にしては = konkreter Maßstab.", "わりには = proporción; にしては = estándar concreto.", "わりには侧重比例反差；にしては侧重特定身份或标准反差。"),
            whenLeft = mt("Prices, amount of studying, general effort (安いわりに美味しい).", "السعر والوقت وكمية الجهد.", "Prix, temps, effort.", "Preis, Mühe, Zeit.", "Precio y esfuerzo.", "价格、努力量等比例对比。"),
            whenRight = mt("Specific labels/dates with NO の (プロにしては / 真冬にしては).", "فئة محددة أو تاريخ محدد دون の.", "Catégorie/date sans の.", "Konkrete Rolle ohne の.", "Rol o fecha sin の.", "具体身份、季节等（名词后不加の）。"),
            interchangeable = "Age/duration phrases slightly overlap (年のわりに / 六十歳にしては).",
            notInterchangeable = "*プロのにしては× → プロにしては○.",
            examples = listOf(
                ExampleSentence("安いわりに美味しい。／ 初心者にしてはとても上手だ。", "安[やす]いわりに美味[おい]しい。／ 初心者[しょしんしゃ]にしてはとても上手[じょうず]だ。", "Yasui wari ni oishii. / Shoshinsha ni shite wa totemo jōzu da.",
                    mt("Delicious considering it's cheap. / Very skilled for a beginner.", "لذيذ بالنظر إلى رخصه. / بارع جداً بالنسبة لمبتدئ.", "Bon pour le prix. / Très doué pour un débutant.", "Lecker für den Preis. / Gut für einen Anfänger.", "Rico para su precio. / Muy hábil para ser novato.", "以这价格算很美味。／ 作为初学者非常厉害。"))
            ),
            commonMistakes = "Inserting の before にしては after nouns."
        ),
        GrammarComparison(
            id = "gd_030", left = "がち", right = "ぎみ", jlptLevel = JlptLevel.N3,
            sharedMeaning = mt("prone to / slightly ~", "يميل إلى / قليل من", "tendance à / un peu", "neigend zu / leicht", "propenso a / un poco", "容易…… / 有点……"),
            mainDifference = mt("がち describes a frequent, recurring negative tendency or habit. ぎみ describes a mild current symptom or slight temporary state.", "がち تصف ميلاً متكرراً وعادة سلبية، وぎみ تصف عَرَضاً حالياً خفيفاً أو حالة مؤقتة.", "がち = habitude fréquente ; ぎみ = léger état actuel.", "がち = häufige Tendenz; ぎみ = leichter Zustand.", "がち = hábito frecuente; ぎみ = síntoma leve.", "がち强调反复发生的消极倾向；ぎみ强调当下轻微的状态或苗头。"),
            whenLeft = mt("Often late, prone to illness, forgetting (休みがち, 曇りがち).", "العادات المتكررة والميل العام.", "Tendances régulières.", "Wiederkehrende Neigung.", "Tendencia repetida.", "经常请假、多云等高频倾向。"),
            whenRight = mt("A touch of a cold, running slightly late today (風邪ぎみ, 遅れぎみ).", "البوادر الخفيفة الحالية.", "Symptôme débutant.", "Leichte Anzeichen.", "Estado pasajero leve.", "有点感冒、略微滞后等轻微现状。"),
            interchangeable = "Rarely exact matches — swapping shifts frequency vs mildness.",
            notInterchangeable = "Saying *風邪がち feels odd for today's mild sniffle → 風邪ぎみ○.",
            examples = listOf(
                ExampleSentence("最近休みがちですが、今日は少し風邪ぎみです。", "最近休[さいきんやす]みがちですが、今日[きょう]は少[すこ]し風邪[かぜ]ぎみです。", "Saikin yasumigachi desu ga, kyō wa sukoshi kazegimi desu.",
                    mt("I've tended to take days off lately, and today I have a touch of a cold.", "أميل للغياب مؤخراً، واليوم أشعر ببداية زكام.", "Souvent absent récemment, aujourd'hui j'ai un petit rhume.", "Zuletzt oft gefehlt, heute leicht erkältet.", "Últimamente falto mucho y hoy estoy algo resfriado.", "最近容易请假，今天有点感冒。"))
            ),
            commonMistakes = "Using either suffix for strongly positive compliments."
        ),
        GrammarComparison(
            id = "gd_031", left = "というより", right = "というか", jlptLevel = JlptLevel.N3,
            sharedMeaning = mt("rather than / or rather", "بدلاً من / أو بالأحرى", "plutôt que / ou plutôt", "eher als / oder besser", "más que / o más bien", "与其说 / 或者说"),
            mainDifference = mt("というより firmly replaces label A with the more accurate label B. というか softly hesitates or searches for a better word in casual speech.", "というより تستبدل الوصف الأول بوصف أدقّ، وというか تلطف وتراجع الصياغة بعفوية.", "というより = correction nette ; というか = hésitation douce.", "というより = klare Korrektur; というか = weiches Suchen.", "というより = precisión; というか = matiz oral.", "というより明确更正描述；というか口语中委婉改口或补充。"),
            whenLeft = mt("Clear comparisons in essays, reviews, and explanations.", "المقارنة الدقيقة في الشرح والمقالات.", "Précision structurée.", "Klare Nuance.", "Descripción precisa.", "书面或明确区分两个说法。"),
            whenRight = mt("Natural spoken hedging (緊張しているというか、ワクワクしている).", "المحادثة اليومية التلقائية.", "Reformulation spontanée.", "Spontane Rede.", "Habla coloquial.", "口语自然斟酌措辞。"),
            interchangeable = "Often both work in relaxed descriptions with slight tone shifts.",
            notInterchangeable = "Formal reports strongly prefer というより over conversational というか.",
            examples = listOf(
                ExampleSentence("涼しいというより寒い。／ 緊張というか、ワクワクする。", "涼[すず]しいというより寒[さむ]い。／ 緊張[きんちょう]というか、ワクワクする。", "Suzushii to iu yori samui. / Kinchō to iu ka, wakuwaku suru.",
                    mt("Rather than cool, it's cold. / Nervous, or rather excited.", "بدلاً من منعش فهو بارد. / متوتر، أو بالأحرى متحمس.", "Froid plutôt que frais. / Tendu, ou plutôt excité.", "Eher kalt als kühl. / Nervös oder eher aufgeregt.", "Más que fresco, frío. / Nervioso o más bien emocionado.", "与其说凉爽不如说冷。／ 紧张，或者说兴奋。"))
            ),
            commonMistakes = "Adding だ before というより after nouns."
        ),
        GrammarComparison(
            id = "gd_032", left = "ことになっている", right = "ことにしている", jlptLevel = JlptLevel.N3,
            sharedMeaning = mt("supposed to / rule vs habit", "مقرّر كقاعدة مقابل عادة شخصية", "règle fixée vs habitude personnelle", "Regel vs. eigene Gewohnheit", "regla vs hábito personal", "规定如此 vs 自己坚持"),
            mainDifference = mt("ことになっている states an EXTERNAL rule, schedule, or social norm. ことにしている states a PERSONAL habit or rule YOU chose to follow.", "ことになっている تعبر عن قاعدة أو موعد خارجي، وことにしている عن عادة شخصية قررتها بنفسك.", "ことになっている = règle externe ; ことにしている = règle personnelle.", "ことになっている = Regel; ことにしている = Vorsatz.", "ことになっている = norma; ことにしている = hábito propio.", "ことになっている指外部规定或安排；ことにしている指个人坚持的习惯。"),
            whenLeft = mt("Company rules, library bans, scheduled events.", "قوانين العمل والمكتبة والمواعيد الرسمية.", "Règlements officiels.", "Feste Regeln.", "Normas externas.", "公司规定、学校制度、既定日程。"),
            whenRight = mt("Daily jogging, limiting coffee, journaling every night.", "الرياضة اليومية أو تنظيم الأكل أو المذاكرة.", "Habitudes personnelles.", "Eigene Routinen.", "Rutinas personales.", "每天跑步、睡前读书等自律习惯。"),
            interchangeable = "Never interchangeable — one is external, one is personal choice.",
            notInterchangeable = "*ここでは靴を脱ぐことにしています× (for a public rule) → ことになっています○.",
            examples = listOf(
                ExampleSentence("毎朝走ることにしています。この部屋は禁煙のことになっています。", "毎朝走[まいあさはし]ることにしています。この部屋[へや]は禁煙[きんえん]のことになっています。", "Maiasa hashiru koto ni shite imasu. Kono heya wa kin'en no koto ni natte imasu.",
                    mt("I make it a rule to run every morning. Smoking is prohibited in this room.", "أحرص على الجري كل صباح. التدخين ممنوع في هذه الغرفة.", "Je cours chaque matin. Ici, interdiction de fumer.", "Ich jogge jeden Morgen. Hier gilt Rauchverbot.", "Corro cada mañana. Está prohibido fumar aquí.", "我坚持每天早上跑步。这个房间规定禁止吸烟。"))
            ),
            commonMistakes = "Swapping する (personal) and なる (external)."
        ),
        GrammarComparison(
            id = "gd_033", left = "っぱなし", right = "たまま", jlptLevel = JlptLevel.N3,
            sharedMeaning = mt("leaving ~ in that state", "ترك الشيء على حاله", "laisser tel quel", "etwas so belassen", "dejar así", "保持……状态"),
            mainDifference = mt("たまま is neutral and works for any unchanged state (including clothes or memories). っぱなし carries a stronger nuance of carelessness, neglect, or exhaustion.", "たまま محايدة لأي حالة بقيت كما هي، وっぱなし توحي بالإهمال أو الإرهاق أو الترك غير المرغوب.", "たまま = neutre ; っぱなし = négligence ou fatigue.", "たまま = neutral; っぱなし = Nachlässigkeit.", "たまま = neutro; っぱなし = descuido.", "たまま中性客观；っぱなし多带疏忽没关好或一直保持的疲惫感。"),
            whenLeft = mt("Leaving lights/water/windows open carelessly, or standing for hours.", "ترك الأنوار أو النوافذ مفتوحة أو الوقوف طويلاً.", "Oublis ou longue station.", "Offen gelassen.", "Descuidos cotidianos.", "忘关水电门窗、长时间站立等。"),
            whenRight = mt("Wearing shoes indoors, sleeping with glasses on, neutral static states.", "الوصف المحايد لأي حالة ثابتة.", "États neutres inchangés.", "Neutrale Zustände.", "Estados neutros.", "穿着鞋、戴着眼镜睡着等客观描述。"),
            interchangeable = "Open windows/lights often allow both (開けっぱなし / 開けたまま).",
            notInterchangeable = "*コートを着っぱなし× is harsh/odd → コートを着たまま○.",
            examples = listOf(
                ExampleSentence("電気をつけっぱなしにして寝た。／ 靴を履いたまま入った。", "電気[でんき]をつけっぱなしにして寝[ね]た。／ 靴[くつ]を履[は]いたまま入[はい]った。", "Denki o tsukeppanashi ni shite neta. / Kutsu o haita mama haitta.",
                    mt("I slept leaving the light on. / Entered with shoes still on.", "نمت تاركاً الضوء مشغلاً. / دخل وهو مرتدٍ حذاءه.", "Dormi lumière allumée. / Entré en chaussures.", "Schlief bei Licht. / Ging mit Schuhen hinein.", "Dormí con la luz encendida. / Entró con zapatos.", "开着灯睡着了。／ 穿着鞋进来了。"))
            ),
            commonMistakes = "Attaching っぱなし to the て-form instead of the ます-stem."
        ),
        GrammarComparison(
            id = "gd_034", left = "だけあって", right = "だけに", jlptLevel = JlptLevel.N2,
            sharedMeaning = mt("precisely because / matching ~", "لأن / كما يليق بـ", "précisément parce que", "gerade weil / wie erwartet", "precisamente porque", "正因为 / 不愧是"),
            mainDifference = mt("だけあって expresses admiration for a fitting positive result. だけに stresses a proportionally amplified consequence—positive OR negative (like strong disappointment).", "だけあって تعبّر عن الإعجاب بنتيجة إيجابية متوقعة، وだけに تؤكد مضاعفة النتيجة إيجاباً أو سلباً.", "だけあって = éloge logique ; だけに = conséquence amplifiée (positive ou négative).", "だけあって = verdientes Lob; だけに = verstärkte Folge (auch negativ).", "だけあって = elogio merecido; だけに = efecto amplificado (positivo o negativo).", "だけあって多用于称赞名副其实的好结果；だけに强调因原因突出而加倍的结果（好坏皆可）。"),
            whenLeft = mt("Complimenting a veteran chef, famous landmark, or long-term learner.", "مدح خبير أو مكان مشهور أو متعلم متمرس.", "Louer une réputation confirmée.", "Ruf oder Erfahrung loben.", "Elogiar experiencia.", "称赞老店、专家或长期努力者的成果。"),
            whenRight = mt("Heightened disappointment after high hopes, or justified high quality for a high price.", "خيبة أمل أشد بعد توقعات عالية أو جودة تبرر السعر.", "Déception amplifiée ou prix justifié.", "Enttäuschung trotz Hoffnung oder Preis-Leistung.", "Decepción o precio acorde.", "期待越大失望越大、价格高故品质好。"),
            interchangeable = "Positive evaluations of fitting quality often allow both.",
            notInterchangeable = "*期待していただけあって、残念だった× → 期待していただけに、残念だった○.",
            examples = listOf(
                ExampleSentence("さすがプロだけあってうまい。／ 期待していただけにショックだ。", "さすがプロだけあってうまい。／ 期待[きたい]していただけにショックだ。", "Sasuga puro dake atte umai. / Kitai shite ita dake ni shokku da.",
                    mt("As expected of a pro, it's great. / Precisely because I hoped so much, it's a shock.", "كما هو متوقع من محترف، إنه رائع. / لأنني كنت متفائلاً فالأمر صادم.", "Digne d'un pro. / Tant d'espoir rend le choc plus dur.", "Wie ein Profi erwartet. / Bei der Hoffnung ist es ein Schock.", "Como un profesional. / Con tanta ilusión, duele más.", "不愧是专业的，真棒。／ 正因为寄予厚望，才更受打击。"))
            ),
            commonMistakes = "Using だけあって for negative outcomes like shock or regret."
        ),
        GrammarComparison(
            id = "gd_035", left = "あげく", right = "すえに", jlptLevel = JlptLevel.N2,
            sharedMeaning = mt("in the end / after long ~", "في النهاية وبعد طول...", "au bout du compte / au terme de", "nach langem Hin und Her", "al final tras mucho", "经过……后最终"),
            mainDifference = mt("あげく emphasizes a regrettable, wasted, or negative outcome. すえに is neutral or positive, highlighting hard-won resolution after long effort or thought.", "あげく تركز على خاتمة سلبية أو مؤسفة، وすえに على قرار أو إنجاز بعد طول جهد وتفكير.", "あげく = issue négative ; すえに = conclusion mûrie/positive.", "あげく = negatives Ende; すえに = reifes/positives Ergebnis.", "あげく = final negativo; すえに = logro meditado.", "あげく多用于消极遗憾的结局；すえに中性或积极，常指深思熟虑或努力后的结果。"),
            whenLeft = mt("Long arguments ending in divorce, agonizing then buying nothing, overworking then falling ill.", "جدال طويل ينتهي بالانفصال، أو تردد ينتهي بعدم الشراء.", "Disputes ou hésitations stériles.", "Streit oder vergebliche Mühe.", "Discusiones sin fruto.", "争吵到最后、折腾半天后结果很糟。"),
            whenRight = mt("Months of research producing a breakthrough, family talks reaching a clear move decision.", "أبحاث تثمر اختراعاً أو نقاش ينتهي بقرار مدروس.", "Recherches abouties ou décision réfléchie.", "Forschungserfolg oder reife Entscheidung.", "Esfuerzo con éxito.", "反复讨论后决定、长期实验后成功。"),
            interchangeable = "Rarely — the speaker's emotional judgment differs sharply.",
            notInterchangeable = "*苦労したあげく新薬が完成した× → 苦労したすえに新薬が完成した○.",
            examples = listOf(
                ExampleSentence("悩んだあげく諦めた。／ 議論のすえに新方針が決まった。", "悩[なや]んだあげく諦[あきら]めた。／ 議論[ぎろん]のすえに新方針[しんほうしん]が決[き]まった。", "Nayanda ageku akirameta. / Giron no sue ni shinhōshin ga kimatta.",
                    mt("After agonizing, I gave up. / After debate, a new policy was decided.", "بعد طول تردد استسلمت. / بعد نقاش تقررت سياسة جديدة.", "Après hésitation j'ai abandonné. / Après débat, une ligne fut adoptée.", "Nach langem Grübeln gab ich auf. / Nach Debatte stand der Plan fest.", "Tras dudar abandoné. / Tras debatir se fijó el plan.", "纠结半天最后放弃了。／ 经过讨论最终定下了新方针。"))
            ),
            commonMistakes = "Pairing あげく with happy achievements."
        ),
        GrammarComparison(
            id = "gd_036", left = "に際して", right = "にあたって", jlptLevel = JlptLevel.N2,
            sharedMeaning = mt("on the occasion of (formal)", "بمناسبة / عند (رسمي)", "à l'occasion de (formel)", "anlässlich (formell)", "con motivo de (formal)", "之际 / 在……之时（正式）"),
            mainDifference = mt("に際して is objective and covers instructions or official ceremonies at a milestone. にあたって feels more personal, forward-looking, and tied to starting an ambitious endeavor.", "に際して أكثر موضوعية ورسمية للإجراءات والمراسم، وにあたって تحمل نبرة استعداد إيجابي للمستقبل.", "に際して = objectif/officiel ; にあたって = élan vers un nouveau projet.", "に際して = sachlich/zeremoniell; にあたって = Aufbruchsstimmung.", "に際して = oficial/objetivo; にあたって = impulso hacia algo nuevo.", "に際して偏向客观、官方手续与规定；にあたって更具积极准备、面向新开端的语气。"),
            whenLeft = mt("Contracts, warnings, enrollment procedures, departure notices.", "العقود والتحذيرات وإجراءات التسجيل.", "Contrats et consignes.", "Verträge und Hinweise.", "Contratos y normas.", "签约、报名须知、公告注意事项。"),
            whenRight = mt("Opening remarks, launching a dream project, starting university.", "خطاب الافتتاح أو إطلاق مشروع طموح.", "Discours d'ouverture et projets.", "Eröffnungsreden und Neustarts.", "Discursos e inicios.", "开幕致辞、开启新项目或人生新阶段。"),
            interchangeable = "Major ceremonial launches often accept both.",
            notInterchangeable = "*契約にあたって規約をお読みください (slightly odd) → 契約に際して○.",
            examples = listOf(
                ExampleSentence("契約に際し規約を確認する。／ 開業にあたってご挨拶申し上げます。", "契約[けいやく]に際[さい]し規約[きやく]を確認[かくにん]する。／ 開業[かいぎょう]にあたってご挨拶申[あいさつもう]し上[あ]げます。", "Keiyaku ni saishi kiyaku o kakunin suru. / Kaigyō ni atatte goaisatsu mōshiagemasu.",
                    mt("Check the terms upon signing. / I offer greetings on opening our business.", "تأكد من الشروط عند التوقيع. / أتقدم بالتحية بمناسبة الافتتاح.", "Vérifiez les règles à la signature. / Salutations pour l'ouverture.", "Prüfen Sie die Bedingungen beim Abschluss. / Grußwort zur Eröffnung.", "Revise normas al firmar. / Saludo por la apertura.", "签约之际确认条款。／ 在开业之际谨致问候。"))
            ),
            commonMistakes = "Using either formal expression for trivial daily habits."
        ),
        GrammarComparison(
            id = "gd_037", left = "かねる", right = "かねない", jlptLevel = JlptLevel.N2,
            sharedMeaning = mt("polite refusal vs. risk of bad outcome", "الاعتذار اللبق مقابل خطر حدوث أمر سيئ", "refus poli vs. risque négatif", "höfliche Ablehnung vs. Risiko", "negativa cortés vs. riesgo", "难以……（婉拒）vs 很有可能……（不良风险）"),
            mainDifference = mt("かねる politely means 'I am unable to do X' (used by staff/speakers). かねない means 'there is a real danger that X (bad) could happen'. Completely opposite meanings!", "かねる تعني بأدب «يتعذّر عليّ فعل ذلك»، بينما かねない تعني «هناك خطر أن يحدث أمر سيئ». معنيان متضادان تماماً!", "かねる = impossible poliment ; かねない = risque qu'un mal arrive.", "かねる = leider nicht möglich; かねない = könnte leicht passieren.", "かねる = no poder (cortés); かねない = podría acabar pasando.", "かねる表礼貌婉拒“难以……”；かねない表担心坏事发生“搞不好会……”。语义完全不同！"),
            whenLeft = mt("Customer service refusals: 回答しかねます, 賛成しかねます.", "رفض مهذب في خدمة العملاء والعمل.", "Refus polis professionnels.", "Höfliche Absagen.", "Rechazos corteses.", "商务客服中婉拒：恕难回答、难以赞成。"),
            whenRight = mt("Warnings about accidents, losses, misunderstandings: 事故を起こしかねない.", "التحذير من وقوع حادث أو سوء فهم.", "Mises en garde contre un danger.", "Warnungen vor Risiken.", "Alertas de riesgo.", "警示风险：搞不好会出事故、导致亏损。"),
            interchangeable = "Never interchangeable—confusing them flips the meaning.",
            notInterchangeable = "*お答えしかねない× → お答えしかねます○.",
            examples = listOf(
                ExampleSentence("そのご質問にはお答えしかねます。／ 無理をすると病気になりかねない。", "そのご質問[しつもん]にはお答[こた]えしかねます。／ 無理[むり]をすると病気[びょうき]になりかねない。", "Sono goshitsumon ni wa okotae shikanemasu. / Muri o suru to byōki ni narikanenai.",
                    mt("I'm unable to answer that question. / Overdoing it could lead to illness.", "يتعذّر عليّ الإجابة عن ذلك السؤال. / الإفراط قد يؤدي إلى المرض.", "Je ne peux répondre à cette question. / Trop forcer peut rendre malade.", "Ich kann das leider nicht beantworten. / Überlastung kann krank machen.", "No puedo responder eso. / Excederse puede enfermar.", "那个问题恕难回答。／ 太勉强的话搞不好会生病。"))
            ),
            commonMistakes = "Misreading the negative form かねない as 'cannot'."
        ),
        GrammarComparison(
            id = "gd_038", left = "一方で", right = "反面", jlptLevel = JlptLevel.N2,
            sharedMeaning = mt("on the other hand / while", "من جهة أخرى / في المقابل", "d'un autre côté / en revanche", "einerseits... andererseits", "por otro lado / en contrapartida", "另一方面 / 反过来"),
            mainDifference = mt("一方で can contrast two different subjects or list two simultaneous roles. 反面 strictly shows two opposite traits (pros and cons) of the exact same subject.", "一方で تقارن بين موضوعين أو دورين متزامنين، بينما 反面 تبرز وجهي عملة واحدة متناقضين للشيء ذاته.", "一方で = deux rôles ou sujets ; 反面 = revers d'une même chose.", "一方で = zwei Rollen/Subjekte; 反面 = zwei Seiten derselben Sache.", "一方で = dos roles o temas; 反面 = dos caras de lo mismo.", "一方で可对比两个不同主体或并列两种角色；反面仅用于同一事物的相反两面（利弊）。"),
            whenLeft = mt("Comparing cities vs rural areas, or working while studying.", "مقارنة المدن بالأرياف أو الجمع بين العمل والدراسة.", "Comparaisons larges et rôles doubles.", "Vergleiche zweier Subjekte.", "Comparaciones amplias.", "对比两个群体，或一人身兼两职。"),
            whenRight = mt("Pros and cons of ONE thing: convenient yet expensive, strict yet kind.", "ذكر ميزة وعيب الشيء ذاته.", "Avantage et inconvénient d'un même sujet.", "Vor- und Nachteil einer Sache.", "Pros y contras de algo.", "分析同一事物的优点与缺点。"),
            interchangeable = "When contrasting pros & cons of one topic, both are valid.",
            notInterchangeable = "*兄が背が高い反面、弟は低い× → 兄が背が高い一方で○.",
            examples = listOf(
                ExampleSentence("働く一方で小説を書く。／ 都会は便利な反面、騒がしい。", "働[はたら]く一方[いっぽう]で小説[しょうせつ]を書[か]く。／ 都会[とかい]は便利[べんり]な反面[はんめん]、騒[さわ]がしい。", "Hataraku ippō de shōsetsu o kaku. / Tokai wa benri na hanmen, sawagashii.",
                    mt("He works while writing novels. / Cities are convenient yet noisy.", "يعمل بينما يكتب روايات. / المدينة مريحة لكنها صاخبة.", "Il travaille tout en écrivant. / La ville est pratique mais bruyante.", "Er arbeitet und schreibt Romane. / Die Stadt ist praktisch, aber laut.", "Trabaja y escribe novelas. / La ciudad es útil pero ruidosa.", "一边工作一边写小说。／ 城市虽然方便，但反过来很吵闹。"))
            ),
            commonMistakes = "Using 反面 for two completely separate people."
        ),
        GrammarComparison(
            id = "gd_039", left = "に越したことはない", right = "べきだ", jlptLevel = JlptLevel.N2,
            sharedMeaning = mt("it's best to vs. must/should", "من الأفضل مقابل يجب", "il vaut mieux vs. devoir", "am besten vs. sollte/muss", "mejor hacer vs. deber", "再好不过 vs 应该"),
            mainDifference = mt("に越したことはない gently advises the ideal, safest option—it's fine if not strictly met. べきだ states a firm moral, logical, or social obligation.", "に越したことはない تنصح بالخيار المثالي والأسلم بلطف، بينما べきだ تُلزم بواجب أخلاقي أو منطقي حازم.", "に越したことはない = conseil idéal ; べきだ = obligation ferme.", "に越したことはない = ideale Empfehlung; べきだ = klare Pflicht.", "に越したことはない = consejo ideal; べきだ = obligación firme.", "に越したことはない委婉建议最稳妥的选择；べきだ表达强烈的道义或逻辑义务。"),
            whenLeft = mt("Preparing extra supplies, arriving early, staying healthy.", "الاستعداد الإضافي والحضور مبكراً والحفاظ على الصحة.", "Conseils prudents.", "Vorsorge und Tipps.", "Consejos prudentes.", "多做准备、早点出发、保重身体。"),
            whenRight = mt("Keeping promises, apologizing after errors, honoring duties.", "الالتزام بالوعود والاعتذار وتحمل الواجبات.", "Devoirs moraux.", "Moralische Pflichten.", "Deberes morales.", "遵守诺言、犯错道歉、履行职责。"),
            interchangeable = "Only marginally—tonal strength is very different.",
            notInterchangeable = "*約束は守るに越したことはない sounds weirdly casual → 守るべきだ○.",
            examples = listOf(
                ExampleSentence("備えは多いに越したことはない。／ 過ちはすぐ認めるべきだ。", "備[そな]えは多[おお]いに越[こ]したことはない。／ 過[あやま]ちはすぐ認[みと]めるべきだ。", "Sonae wa ōi ni koshita koto wa nai. / Ayamachi wa sugu mitomeru beki da.",
                    mt("More preparation is always best. / You should admit mistakes promptly.", "كثرة الاستعداد هي الأفضل دوماً. / يجب الاعتراف بالخطأ فوراً.", "Mieux vaut trop prévoir. / Il faut reconnaître ses erreurs.", "Mehr Vorsorge ist am besten. / Fehler sollte man sofort zugeben.", "Más prevención es mejor. / Debes admitir errores.", "准备越充分越好。／ 应该立刻承认错误。"))
            ),
            commonMistakes = "Using べきだ directly toward a superior (sounds preachy)."
        ),
        GrammarComparison(
            id = "gd_040", left = "べく", right = "ために", jlptLevel = JlptLevel.N1,
            sharedMeaning = mt("in order to", "بغية أن / من أجل", "afin de", "um zu", "con el fin de", "为了"),
            mainDifference = mt("べく is a solemn literary purpose marker (する → すべく), typical in news and strategy. ために is the neutral everyday purpose construction.", "べく أداة غاية أدبية رسمية شائعة في الأخبار والاستراتيجيات، بينما ために محايدة ويومية.", "べく = littéraire ; ために = neutre.", "べく = gehoben; ために = neutral.", "べく = literario; ために = neutro.", "べく为庄重书面目的语；ために为通用中性目的语。"),
            whenLeft = mt("Official goals, corporate initiatives, formal journalism (改革を進めるべく).", "الأهداف الرسمية والمبادرات الاستراتيجية.", "Objectifs officiels.", "Formelle Ziele.", "Metas oficiales.", "战略举措、正式新闻。"),
            whenRight = mt("Daily errands, studying, speaking to friends (合格するために勉強する).", "الأهداف اليومية والدراسة والحديث العادي.", "Vie quotidienne.", "Alltag.", "Vida diaria.", "日常交流与学习。"),
            interchangeable = "In written essays both convey purpose, though べく raises the register sharply.",
            notInterchangeable = "*牛乳を買うべくコンビニに行く× (overly dramatic!) → 買うために○.",
            examples = listOf(
                ExampleSentence("課題を解決すべく検討を進めた。／ 健康のために毎朝歩く。", "課題[かだい]を解決[かいけつ]すべく検討[けんとう]を進[すす]めた。／ 健康[けんこう]のために毎朝歩[まいあさある]く。", "Kadai o kaiketsu subeku kentō o susumeta. / Kenkō no tame ni maiasa aruku.",
                    mt("We pushed forward deliberations to solve the issue. / I walk daily for health.", "مضينا في البحث لحلّ القضية. / أمشي كل صباح لأجل صحتي.", "Délibérations pour résoudre le problème. / Marche pour la santé.", "Beratung zur Lösung. / Täglich gehen für Gesundheit.", "Avanzamos para resolverlo. / Camino por salud.", "推进研讨以解决课题。／ 为了健康每天早上散步。"))
            ),
            commonMistakes = "Using べく for trivial everyday errands."
        ),
        GrammarComparison(
            id = "gd_041", left = "が早いか", right = "や否や", jlptLevel = JlptLevel.N1,
            sharedMeaning = mt("the instant that / no sooner than", "في اللحظة التي / ما إن", "à peine ... que", "kaum dass", "apenas ... cuando", "刚一……就……"),
            mainDifference = mt("が早いか vividly depicts a snappy physical reaction triggered in a flash. や否や is more objective and journalistic, fitting sudden external announcements or alarms.", "が早いか تبرز ردّ فعل حركياً سريعاً وخاطفاً، وや否や أسلوب صحفي موضوعي لحدوث أمر مفاجئ.", "が早いか = réaction vive ; や否や = journalistique objectif.", "が早いか = rasche Reaktion; や否や = sachlich-journalistisch.", "が早いか = reacción rápida; や否や = formal.", "が早いか侧重动作迅速紧凑；や否や侧重客观书面叙述。"),
            whenLeft = mt("Sprinters lunging, kids dashing out when the bell rings.", "انطلاق سريع أو حركة فورية.", "Réaction rapide et visuelle.", "Schnelle Bewegung.", "Reacción viva.", "迅速起跑、冲出教室等画面感强的动作。"),
            whenRight = mt("Results announced, alarms sounding, crowds reacting.", "إعلان نتائج أو دويّ جرس أو رد فعل عام.", "Annonce ou alarme.", "Bekanntgabe, Alarm.", "Anuncio repentino.", "结论公布、响铃等客观事件。"),
            interchangeable = "Often interchangeable in novels depicting sudden chains of events.",
            notInterchangeable = "Avoid future wishes/commands after either pattern.",
            examples = listOf(
                ExampleSentence("ベルが鳴るが早いか飛び出した。／ 発表されるや否や質問が飛んだ。", "ベルが鳴[な]るが早[はや]いか飛[と]び出[だ]した。／ 発表[はっぴょう]されるや否[いな]や質問[しつもん]が飛[と]んだ。", "Beru ga naru ga hayai ka tobidashita. / Happyō sareru ya ina ya shitsumon ga tonda.",
                    mt("No sooner had the bell rung than he dashed out. / Questions flew the instant it was announced.", "ما إن دق الجرس حتى انطلق خارجاً. / فور الإعلان توالت الأسئلة.", "À peine la cloche sonnée, il fila. / Questions dès l'annonce.", "Kaum läutete es, rannte er los. / Sofort kamen Fragen.", "Apenas sonó salió. / Apenas anunciado hubo preguntas.", "铃刚一响他就冲了出去。／ 刚一公布问题就接踵而至。"))
            ),
            commonMistakes = "Attaching either pattern to past た-form instead of dictionary form."
        ),
        GrammarComparison(
            id = "gd_042", left = "に堪えない", right = "を禁じ得ない", jlptLevel = JlptLevel.N1,
            sharedMeaning = mt("deeply moved / unbearable vs. cannot suppress emotion", "لا يُطاق / بالغ التأثر مقابل لا يُكبح", "insoutenable vs. ne pouvoir retenir", "unerträglich vs. nicht unterdrücken", "insoportable vs. incontenible", "不堪/无比 vs 禁不住"),
            mainDifference = mt("に堪えない expresses either intense revulsion/hardship ('unbearable to watch') or deep gratitude ('deeply grateful'). を禁じ得ない focuses strictly on failing to hold back a surging emotion noun like anger, shock, or pity.", "に堪えない تفيد عدم الاحتمال أو بالغ الامتنان، وを禁じ得ない تقتصر على العجز عن كبح شعور جارف كالغضب أو التعاطف.", "に堪えない = insoutenable/profond ; を禁じ得ない = émotion incontrôlable.", "に堪えない = unerträglich; を禁じ得ない = Gefühl nicht zu halten.", "に堪えない = intolerable; を禁じ得ない = emoción incontenible.", "に堪えない可表难以忍受或无比感激；を禁じ得ない专指抑制不住愤怒/同情等情绪。"),
            whenLeft = mt("見るに堪えない (unbearable to watch), 感謝に堪えない (deeply grateful).", "الشعور بعدم الاحتمال أو الامتنان العميق.", "Dégoût ou gratitude profonde.", "Ekel oder tiefer Dank.", "Asco o gratitud.", "目不忍睹、不胜感激等。"),
            whenRight = mt("怒りを禁じ得ない, 同情を禁じ得ない, 驚きを禁じ得ない.", "الغضب أو الصدمة أو التعاطف الجارف.", "Colère, pitié, surprise.", "Wut, Mitleid, Staunen.", "Ira, compasión.", "禁不住愤怒、同情、惊讶等。"),
            interchangeable = "Both sit in elevated formal essays and editorials.",
            notInterchangeable = "*怒りに堪えない sounds unnatural compared to 怒りを禁じ得ない○.",
            examples = listOf(
                ExampleSentence("感謝に堪えない。／ その無責任さに怒りを禁じ得ない。", "感謝[かんしゃ]に堪[た]えない。／ その無責任[むせきにん]さに怒[いか]りを禁[きん]じ得[え]ない。", "Kansha ni taenai. / Sono musekinin sa ni ikari o kinjienai.",
                    mt("I am deeply grateful. / I cannot suppress my anger at that irresponsibility.", "أشعر بامتنان بالغ. / لا يسعني كبح غضبي إزاء ذلك الإهمال.", "Profonde gratitude. / Colère incontenable.", "Tiefer Dank. / Wut nicht zu unterdrücken.", "Profunda gratitud. / Ira incontenible.", "不胜感激。／ 对如此不负责任禁不住感到愤怒。"))
            ),
            commonMistakes = "Confusing に堪えない (unbearable) with homophonous にかたくない (easy to imagine)."
        ),
        GrammarComparison(
            id = "gd_043", left = "と相まって", right = "に伴って", jlptLevel = JlptLevel.N1,
            sharedMeaning = mt("combined with vs. along with", "مقترناً بـ مقابل بالترافق مع", "conjugué à vs. au fil de", "im Zusammenspiel mit vs. einhergehend mit", "junto con vs. a medida que", "与……相结合 vs 随着"),
            mainDifference = mt("と相まって highlights synergy — two distinct factors combining to amplify an effect. に伴って tracks parallel progression — as A shifts, B shifts accordingly.", "と相まって تبرز تآزر عاملين يضاعفان الأثر، بينما に伴って ترصد تغيراً متوازياً بين عاملين.", "と相まって = synergie ; に伴って = évolution parallèle.", "と相まって = Zusammenspiel; に伴って = paralleler Wandel.", "と相まって = sinergia; に伴って = cambio paralelo.", "と相まって强调两因素相互作用产生叠加效果；に伴って强调随A变化B也同步变化。"),
            whenLeft = mt("Taste + ambiance boosting charm; talent + effort creating success.", "تضافر ميزتين لتضخيم النتيجة.", "Synergie de facteurs.", "Verstärkendes Zusammenspiel.", "Sinergia.", "优势叠加放大效果。"),
            whenRight = mt("Aging society increasing costs; warming melting glaciers.", "تغير متدرج متزامن بين ظاهرتين.", "Évolution corrélée.", "Parallele Entwicklung.", "Evolución paralela.", "社会老龄化伴随成本上升等同步变化。"),
            interchangeable = "Rarely identical; と相まって emphasizes harmony/amplification.",
            notInterchangeable = "*高齢化と相まって医療費が増える (unnatural synergy) → に伴って○.",
            examples = listOf(
                ExampleSentence("好天と相まって大盛況だった。／ 高齢化に伴って需要が増す。", "好天[こうてん]と相[あい]まって大盛況[だいせいきょう]だった。／ 高齢化[こうれいか]に伴[ともな]って需要[じゅよう]が増[ま]す。", "Kōten to aimatte daiseikyō datta. / Kōreika ni tomonatte juyō ga masu.",
                    mt("Combined with fine weather, it was a huge hit. / Demand rises with aging.", "بفضل الطقس الصحو حقق الحدث نجاحاً باهراً. / يزداد الطلب مع تقدم السكان بالعمر.", "Avec le beau temps, grand succès. / Demande liée au vieillissement.", "Gepaart mit gutem Wetter großer Erfolg. / Bedarf steigt mit Alterung.", "Con buen tiempo fue éxito. / Sube la demanda.", "加之天气晴好，活动盛况空前。／ 随着老龄化需求增加。"))
            ),
            commonMistakes = "Using と相まって when one factor merely follows a trend over time."
        ),
        GrammarComparison(
            id = "gd_044", left = "ならいざ知らず", right = "はともかく", jlptLevel = JlptLevel.N1,
            sharedMeaning = mt("maybe for ~ (but not here) vs. setting ~ aside", "إن كان في ~ فلا بأس مقابل بغض النظر عن", "peut-être pour ~ vs. mis à part", "bei ~ vielleicht vs. abgesehen von", "si fuera ~ quizá vs. aparte de", "……倒也罢了 vs 暂且不论"),
            mainDifference = mt("ならいざ知らず is an elevated literary dismissal contrasting an irrelevant extreme/past case ('perhaps back then, NOT today!'). はともかく neutrally shelves one aspect to focus on another.", "ならいざ知らず أسلوب أدبي حاد يقارن حالة بعيدة/قديمة بالواقع الحالي، وはともかく يضع جانباً نقطةً للتركيز على أخرى.", "ならいざ知らず = contraste incisif ; はともかく = neutralité.", "ならいざ知らず = scharfer Kontrast; はともかく = neutral beiseite.", "ならいざ知らず = contraste; はともかく = neutro.", "ならいざ知らず书面语语气犀利，表示当年/别人倒也罢了如今绝不行；はともかく中性搁置某点。"),
            whenLeft = mt("Past eras, strangers, extreme situations (昔ならいざ知らず).", "الأزمان الغابرة أو الحالات البعيدة عن الواقع.", "Passé révolu ou cas extrême.", "Vergangenheit/Extrem.", "Pasado lejano.", "过去时代或极端情况与当下的对比。"),
            whenRight = mt("Price aside let's buy it; taste aside it's healthy.", "تأجيل جانب معين كالسعر للتركيز على غيره.", "Mettre un critère de côté.", "Einen Aspekt zurückstellen.", "Dejar un punto aparte.", "不管价格/口味等中性话题转移。"),
            interchangeable = "はともかく fits both polite and casual; ならいざ知らず is formal/literary.",
            notInterchangeable = "*値段ならいざ知らず、味はいい× → 値段はともかく○.",
            examples = listOf(
                ExampleSentence("昔ならいざ知らず、今は通じない。／ 結果はともかく努力した。", "昔[むかし]ならいざ知[し]らず、今[いま]は通[つう]じない。／ 結果[けっか]はともかく努力[どりょく]した。", "Mukashi nara izashirazu, ima wa tsūjinai. / Kekka wa tomokaku doryoku shita.",
                    mt("Perhaps in the old days, but not now. / Results aside, I worked hard.", "ربما قديماً أما الآن فلا. / بغض النظر عن النتيجة بذلت جهدي.", "Autrefois peut-être, plus aujourd'hui. / Résultat à part, j'ai essayé.", "Früher vielleicht, heute nicht. / Ergebnis egal, ich habe geübt.", "Antes quizá, ahora no. / Resultado aparte, me esforcé.", "过去或许行得通，如今可不行。／ 暂且不论结果，我努力过了。"))
            ),
            commonMistakes = "Using ならいざ知らず for neutral topic pivots."
        ),
        GrammarComparison(
            id = "gd_045", left = "ともなると", right = "になると", jlptLevel = JlptLevel.N1,
            sharedMeaning = mt("once it reaches the level of vs. when it becomes", "حين يبلغ مستوى ~ مقابل عندما يصبح", "une fois au niveau de vs. quand", "erst auf dem Niveau von vs. sobald", "al llegar al nivel de vs. cuando", "一旦到了……（高阶段） vs 到了……的时候"),
            mainDifference = mt("ともなると marks a major milestone, prestige rank, or peak season carrying weighty expectations. になると states a plain factual transition of time or condition.", "ともなると تشير لمرحلة رفيعة أو موسم ذروة يستتبع توقعات ثقيلة، بينما になると تصف تحولاً زمنياً أو حالياً عادياً.", "ともなると = rang/palier majeur ; になると = transition simple.", "ともなると = hohes Niveau; になると = normaler Wechsel.", "ともなると = nivel alto; になると = cambio normal.", "ともなると强调达到重要地位/阶段带来显著变化或压力；になると仅表客观时间或状态转变。"),
            whenLeft = mt("Executive positions, national finals, peak winter, turning 30/50.", "المناصب الكبرى والنهائيات والمراحل الفاصلة.", "Rang élevé, saison de pointe.", "Hohe Ämter, Meilensteine.", "Cargos altos, hitos.", "管理层、决赛、盛夏等重要关口。"),
            whenRight = mt("Simple clock times, seasons, routine moods (春になると暖かい).", "الأوقات والفصول والروتين العادي.", "Transitions ordinaires.", "Alltägliche Übergänge.", "Cambios simples.", "日常时间、季节更替。"),
            interchangeable = "Only for notable seasons/ages where ともなると adds dramatic weight.",
            notInterchangeable = "*七時ともなると朝ご飯を食べる× → 七時になると○.",
            examples = listOf(
                ExampleSentence("部長ともなると責任が重い。／ 冬になると日が短くなる。", "部長[ぶちょう]ともなると責任[せきにん]が重[おも]い。／ 冬[ふゆ]になると日[ひ]が短[みじか]くなる。", "Buchō to mo naru to sekinin ga omoi. / Fuyu ni naru to hi ga mijikaku naru.",
                    mt("Once you reach department head, responsibility weighs heavy. / Days shorten in winter.", "حين تبلغ منصب رئيس قسم تثقل المسؤولية. / يقصر النهار في الشتاء.", "Chef de service, lourde charge. / En hiver les jours raccourcissent.", "Als Abteilungsleiter trägt man schwere Last. / Im Winter kurze Tage.", "Siendo jefe pesa la carga. / En invierno anochece antes.", "一旦做到部长级别，责任就很重。／ 到了冬天白天变短。"))
            ),
            commonMistakes = "Using ともなると for mundane daily transitions."
        ),
        GrammarComparison(
            id = "gd_046", left = "〜べし", right = "〜べからず", jlptLevel = JlptLevel.BEYOND_N1,
            sharedMeaning = mt("classical obligation vs. prohibition", "الإلزام مقابل النهي الكلاسيكي", "obligation vs interdiction classique", "klassisches Gebot vs. Verbot", "obligación vs prohibición clásica", "文言应当 vs 禁止"),
            mainDifference = mt("〜べし commands or recommends an ideal action ('one ought to'). 〜べからず issues a stern prohibition ('must not').", "〜べし تُلزم بفعل مأمول، بينما 〜べからず تنهى بحزم عن فعل محظور.", "〜べし ordonne ; 〜べからず interdit.", "〜べし gebietet; 〜べからず verbietet.", "〜べし ordena; 〜べからず prohíbe.", "〜べし表示应当做；〜べからず表示严禁做。"),
            whenLeft = mt("Maxims, mottos, scholarly norms (基本を尊ぶべし).", "الحكم والمبادئ والقواعد الإيجابية.", "Maximes positives.", "Positive Grundsätze.", "Máximas positivas.", "积极准则与格言。"),
            whenRight = mt("Posted bans, ethical prohibitions (立ち入るべからず).", "اللافتات والتحذيرات والمحظورات.", "Interdictions formelles.", "Formelle Verbote.", "Prohibiciones estrictas.", "告示禁令与道德禁忌。"),
            interchangeable = "Opposite polarities — never interchangeable.",
            notInterchangeable = "Modern する becomes すべし / すべからず.",
            examples = listOf(
                ExampleSentence("礼儀を重んずべし。／ 嘘をつくべからず。", "礼儀[れいぎ]を重[おも]んずべし。／ 嘘[うそ]をつくべからず。", "Reigi o omonzu beshi. / Uso o tsuku bekarazu.",
                    mt("One ought to value courtesy. / One must not tell lies.", "ينبغي تعظيم الأدب. / لا يجوز قول الكذب.", "Honorer la politesse. / Ne point mentir.", "Höflichkeit achten. / Nicht lügen.", "Honrar la cortesía. / No mentir.", "应当注重礼仪。／ 不可说谎。"))
            ),
            commonMistakes = "Attaching べからず to the ない-stem instead of the dictionary form."
        ),
        GrammarComparison(
            id = "gd_047", left = "〜をもってしても", right = "〜を以てすれば", jlptLevel = JlptLevel.BEYOND_N1,
            sharedMeaning = mt("even using (fail) vs. if using (succeed)", "حتى مع (عجز) مقابل بفضل (نجاح)", "même avec (échec) vs grâce à (succès)", "selbst mit (Scheitern) vs dank (Erfolg)", "incluso con vs contando con", "即便凭借（仍难） vs 若凭借（必成）"),
            mainDifference = mt("〜をもってしても stresses that even the best tool/person falls short (negative conclusion). 〜を以てすれば expresses high confidence that the capability succeeds (positive conclusion).", "〜をもってしても تؤكد العجز حتى بأقوى وسيلة، و〜を以てすれば تعبر عن الثقة التامة بالنجاح.", "をもってしても = insuffisant ; を以てすれば = suffisant.", "をもってしても = negativ; を以てすれば = positiv.", "をもってしても = negativo; を以てすれば = positivo.", "をもってしても接否定表即便如此也难；を以てすれば接肯定表凭借它必能达成。"),
            whenLeft = mt("Daunting puzzles, incurable problems, overwhelming odds.", "المعضلات العصية والظروف القاهرة.", "Problèmes ardus.", "Schwierige Hürden.", "Retos arduos.", "难以逾越的难题。"),
            whenRight = mt("Celebrating mastery, reliable tools, swift solutions.", "القدرات الفائقة والحلول الموثوقة.", "Solutions fiables.", "Zuverlässige Stärke.", "Gran capacidad.", "实力雄厚、水到渠成。"),
            interchangeable = "Opposite outcomes — swapping reverses the argument!",
            notInterchangeable = "*最新技術をもってしても成功する× → を以てすれば○.",
            examples = listOf(
                ExampleSentence("現代科学をもってしても解明できぬ。／ 彼の腕を以てすれば容易だ。", "現代科学[げんだいかがく]をもってしても解明[かいめい]できぬ。／ 彼[かれ]の腕[うで]を以[もっ]てすれば容易[ようい]だ。", "Gendai kagaku o motte shite mo kaimei dekinu. / Kare no ude o motte sureba yōi da.",
                    mt("Even modern science cannot solve it. / With his skill, it is easy.", "حتى العلم الحديث يعجز عنها. / بمهارته الأمر يسير.", "Même la science échoue. / Avec son talent, c'est simple.", "Selbst moderne Wissenschaft scheitert. / Mit seinem Können leicht.", "Ni la ciencia lo aclara. / Con su habilidad es fácil.", "即便现代科学也难以解开。／ 凭他的本事轻而易举。"))
            ),
            commonMistakes = "Using 〜をもってしても with an optimistic ending."
        ),
        GrammarComparison(
            id = "gd_048", left = "〜に足る", right = "〜に値する", jlptLevel = JlptLevel.BEYOND_N1,
            sharedMeaning = mt("sufficient/worthy enough vs. truly meriting", "جدير/كافٍ لـ مقابل يستحق بجدارة", "suffisant pour vs digne de", "ausreichend vs würdig", "suficiente vs merecedor", "足以…… vs 值得……"),
            mainDifference = mt("〜に足る emphasizes meeting a threshold of sufficiency or credibility (信頼に足る = trustworthy enough). 〜に値する stresses intrinsic merit or deserved praise/blame (敬意に値する).", "〜に足る تركز على بلوغ حد الكفاية والثقة، و〜に値する على القيمة الذاتية والاستحقاق.", "に足る = seuil suffisant ; に値する = mérite intrinsèque.", "に足る = hinreichend; に値する = verdienstvoll.", "に足る = suficiencia; に値する = mérito.", "に足る侧重达到足够可信的标准；に値する侧重本身值得尊敬或批评。"),
            whenLeft = mt("信頼に足る, 驚くに足らない, 取るに足りない.", "التثبت والمصداقية أو قلة الشأن.", "Crédibilité ou insignifiance.", "Glaubwürdigkeit.", "Credibilidad.", "可信、不足为奇、微不足道。"),
            whenRight = mt("称賛に値する, 注目に値する, 一読に値する.", "الثناء والاهتمام والقراءة الجادة.", "Éloge ou intérêt.", "Lob oder Beachtung.", "Elogio o atención.", "值得称赞、值得关注、值得一读。"),
            interchangeable = "Occasional overlap in scholarly praise (評価に足る / 評価に値する).",
            notInterchangeable = "*取るに値しない has a harsher tone than 取るに足りない.",
            examples = listOf(
                ExampleSentence("信頼に足る証言であり、徹底検証に値する。", "信頼[しんらい]に足[た]る証言[しょうげん]であり、徹底検証[てっていけんしょう]に値[あたい]する。", "Shinrai ni taru shōgen de ari, tettei kenshō ni atai suru.",
                    mt("It is credible testimony worthy of thorough verification.", "هي شهادة موثوقة جديرة بالتحقق الدقيق.", "Témoignage fiable méritant vérification.", "Glaubwürdiges Zeugnis, wert der Prüfung.", "Testimonio fiable digno de estudio.", "这是可信的证言，值得彻底核查。"))
            ),
            commonMistakes = "Mixing 〜に足る with casual spoken requests."
        ),
        GrammarComparison(
            id = "gd_049", left = "〜ずにはおかない", right = "〜ずにはおれない", jlptLevel = JlptLevel.BEYOND_N1,
            sharedMeaning = mt("inevitably causes others vs. personally cannot resist", "يفرض أثرًا على الآخرين مقابل لا يملك المرء نفسه", "provoque forcément vs ne peut s'empêcher", "bewirkt zwingend vs kann nicht anders", "induce a otros vs no puede evitar", "必然让人…… vs 自己忍不住……"),
            mainDifference = mt("〜ずにはおかない describes an external force/masterpiece that inevitably moves everyone. 〜ずにはおれない highlights the speaker's own irresistible urge.", "〜ずにはおかない تصف أثر الشيء الحتمي في الجميع، و〜ずにはおれない اندفاع المتكلم الشخصي.", "おかない = effet inévitable ; おれない = pulsion personnelle.", "おかない = äußere Wirkung; おれない = innerer Drang.", "おかない = efecto seguro; おれない = impulso propio.", "おかない强调事物必然引发某种效果；おれない强调自己内心实在忍不住。"),
            whenLeft = mt("Great art, severe laws, historical turning points.", "الروائع والأحداث التي تهز الجميع.", "Œuvres puissantes.", "Starke Wirkung.", "Obras impactantes.", "撼动人心的作品或局势。"),
            whenRight = mt("Personal empathy, sudden laughter, urge to speak out.", "رد الفعل العاطفي الشخصي الفوري.", "Élan intime.", "Eigene Regung.", "Impulso íntimo.", "个人无法抑制的情感冲动。"),
            interchangeable = "Close meaning; おかない sounds slightly more objective and dramatic.",
            notInterchangeable = "Do not use 〜ずにはおれない for impersonal laws or physics.",
            examples = listOf(
                ExampleSentence("その名作は読む者を感動させずにはおかない。／ 思わず涙を流さずにはおれなかった。", "その名作[めいさく]は読[よ]む者[もの]を感動[かんどう]させずにはおかない。／ 思[おも]わず涙[なみだ]を流[なが]さずにはおれなかった。", "Sono meisaku wa yomu mono o kandō sasezu ni wa okanai. / Omowazu namida o nagasazu ni wa orenakatta.",
                    mt("That masterpiece never fails to move readers. / I couldn't help shedding tears.", "تلك التحفة لا تخطئ هزّ مشاعر قرائها. / لم أملك إلا أن أذرف الدموع.", "Ce chef-d'œuvre émeut forcément. / Je n'ai pu retenir mes larmes.", "Das Werk bewegt jeden. / Ich konnte die Tränen nicht halten.", "La obra conmueve siempre. / No pude evitar llorar.", "那部名作必令读者动容。／ 我忍不住流下了眼泪。"))
            ),
            commonMistakes = "Forgetting the irregular form せずにはおかない / せずにはおれない."
        ),
        GrammarComparison(
            id = "gd_050", left = "〜んばかりに", right = "〜といわんばかりに", jlptLevel = JlptLevel.BEYOND_N1,
            sharedMeaning = mt("brimming / about to vs. as if speaking unspoken words", "يكاد يقع مقابل وكأنه يقول بلسان الحال", "sur le point de vs comme pour dire", "als ob gleich vs als wollte man sagen", "a punto de vs como diciendo", "简直要…… vs 仿佛在说……"),
            mainDifference = mt("〜んばかりに attaches to physical/emotional verbs (overflow, burst, shatter). 〜といわんばかりに quotes an unspoken attitude, demand, or retort.", "〜んばかりに تصف شدة فعل مادي أو عاطفي، و〜といわんばかりに تصوّر كلامًا غير منطوق.", "んばかり = acte imminent ; といわんばかり = propos tacite.", "んばかり = Handlung; といわんばかり = stumme Aussage.", "んばかり = acción; といわんばかり = frase tácita.", "んばかり描述动作即将爆发；といわんばかり描述神态仿佛在说某句话。"),
            whenLeft = mt("溢れんばかり, 割れんばかり, 張り裂けんばかり.", "الدموع والابتسامة والتصفيق المدوّي.", "Intensité sensorielle.", "Körperliche Intensität.", "Intensidad viva.", "掌声雷动、笑容洋溢等画面。"),
            whenRight = mt("「静かにしろ」といわんばかりに睨む.", "النظرات والإيماءات الموحية بكلام.", "Regard éloquent.", "Stummer Vorwurf.", "Mirada elocuente.", "眼神或举动仿佛在抗议或催促。"),
            interchangeable = "Do not swap directly; one attaches to verb stem, the other to a quoted clause.",
            notInterchangeable = "*帰れんなばかり× → 帰れといわんばかり○.",
            examples = listOf(
                ExampleSentence("溢れんばかりの熱意と、「任せろ」といわんばかりの眼差しだった。", "溢[あふ]れんばかりの熱意[ねつい]と、「任[まか]せろ」といわんばかりの眼差[まなざ]しだった。", "Afuren bakari no netsui to, 'makasero' to iwan bakari no manazashi datta.",
                    mt("He had brimming enthusiasm and a gaze as if to say 'leave it to me.'", "كان مفعماً بحماس فائض ونظرة كأنها تقول: اعتمد عليّ.", "Enthousiasme débordant et regard confiant.", "Überströmender Eifer und fester Blick.", "Entusiasmo desbordante y mirada segura.", "满腔热忱，眼神仿佛在说“交给我吧”。"))
            ),
            commonMistakes = "Using しばかり instead of せんばかり for する verbs."
        ),
        GrammarComparison(
            id = "gd_051", left = "〜の極み", right = "〜の至り", jlptLevel = JlptLevel.BEYOND_N1,
            sharedMeaning = mt("the extreme / height of", "غاية ومنتهى (شدة أو شرف)", "le comble / le summum", "der Gipfel / das Höchste", "el colmo / el ápice", "……之极 vs ……之至"),
            mainDifference = mt("〜の極み works broadly for intense dramatic states (luxury, folly, irony, terror). 〜の至り is largely reserved for ceremonial humility, honor, or gratitude.", "〜の極み أوسع استخدامًا للمشاعر والمواقف الحادة، و〜の至り مخصصة غالبًا للتحايا والمراسم الرسمية.", "の極み = intensité dramatique ; の至り = formule cérémonielle.", "の極み = drastisch; の至り = feierlich.", "の極み = intenso; の至り = ceremonial.", "の極み可用于奢华/愚蠢/恐惧等强烈状态；の至り多用于荣幸/惶恐等礼仪措辞。"),
            whenLeft = mt("贅沢の極み, 滑稽の極み, 皮肉の極み.", "البذخ والسخرية والحماقة القصوى.", "Ironie, luxe, drame.", "Ironie, Luxus.", "Ironía, drama.", "奢华之极、讽刺之极。"),
            whenRight = mt("光栄の至り, 恐縮の至り, 痛恨の至り.", "غاية الشرف والامتنان والأسف الرسمي.", "Politesse solennelle.", "Ehrerbietung.", "Cortesía solemne.", "荣幸之至、惶恐之至、痛恨之至。"),
            interchangeable = "Limited overlap in elevated essays.",
            notInterchangeable = "In formal thank-you speeches, always prefer 光栄の至り over *光栄の極み.",
            examples = listOf(
                ExampleSentence("これほどの栄誉は光栄の至りだ。／ あの振る舞いは無礼の極みである。", "これほどの栄誉[えいよ]は光栄[こうえい]の至[いた]りだ。／ あの振[ふ]る舞[ま]いは無礼[ぶれい]の極[きわ]みである。", "Kore hodo no eiyo wa kōei no itari da. / Ano furumai wa burei no kiwami de aru.",
                    mt("Such an honor is the utmost privilege. / That behavior is the height of rudeness.", "هذا التكريم غاية الشرف. / ذلك التصرف منتهى الوقاحة.", "Suprême honneur. / Comble de l'impolitesse.", "Höchste Ehre. / Gipfel der Unhöflichkeit.", "Supremo honor. / Colmo de descortesía.", "获此殊荣真是荣幸之至。／ 那种举止真是无礼之极。"))
            ),
            commonMistakes = "Using 〜の至り for casual hyperbole."
        ),
        GrammarComparison(
            id = "gd_052", left = "〜にしかず", right = "〜に勝る", jlptLevel = JlptLevel.BEYOND_N1,
            sharedMeaning = mt("nothing equals ~ vs. surpasses ~", "لا يضاهيه شيء مقابل يفوق على", "rien n'égale vs surpasse", "nichts übertrifft vs überragt", "nada iguala vs supera", "莫如…… vs 胜过……"),
            mainDifference = mt("〜にしかず concludes a proverb by declaring the best option ('nothing beats X'). 〜に勝る directly compares two things ('X surpasses Y').", "〜にしかず تُختم بها الأمثال لتفضيل الخيار الأفضل، و〜に勝る للمقارنة المباشرة بين شيئين.", "にしかず = adage optimal ; に勝る = comparaison directe.", "にしかず = Sprichwort; に勝る = Vergleich.", "にしかず = proverbio; に勝る = comparación.", "にしかず多用于谚语收尾表“莫如”；に勝る直接对比两者优劣。"),
            whenLeft = mt("百聞は一見に如かず, 逃ぐるに如かず.", "الحكم والأمثال الكلاسيكية.", "Maximes classiques.", "Klassische Sprüche.", "Refranes.", "百闻不如一见等古谚。"),
            whenRight = mt("健康に勝る宝はない, 経験に勝る師はない.", "التفضيل المباشر في الجمل المعاصرة.", "Comparaison claire.", "Klare Wertung.", "Valoración clara.", "明确比较高低。"),
            interchangeable = "Structurally reversed: A は B に如かず vs B は A に勝る.",
            notInterchangeable = "Check subject direction carefully!",
            examples = listOf(
                ExampleSentence("百聞は一見に如かず。健康に勝る財産はない。", "百聞[ひゃくぶん]は一見[いっけん]に如[し]かず。健康[けんこう]に勝[まさ]る財産[ざいさん]はない。", "Hyakubun wa ikken ni shikazu. Kenkō ni masaru zaisan wa nai.",
                    mt("Seeing once beats hearing a hundred times. No wealth surpasses health.", "رؤية مرة خير من سماع مئة مرة. لا ثروة تفوق الصحة.", "Mieux vaut voir une fois. Rien ne vaut la santé.", "Einmal sehen schlägt hundertmal hören. Gesundheit geht vor.", "Vale más ver una vez. Nada supera la salud.", "百闻不如一见。没有什么财富胜过健康。"))
            ),
            commonMistakes = "Reversing the compared nouns when using にしかず."
        ),
        GrammarComparison(
            id = "gd_053", left = "〜と相容れない", right = "〜と軌を一にする", jlptLevel = JlptLevel.BEYOND_N1,
            sharedMeaning = mt("mutually incompatible vs. fully aligned", "متعارض تمامًا مقابل متسق في المسار", "incompatible vs convergent", "unvereinbar vs deckungsgleich", "incompatible vs coincidente", "水火不容 vs 如出一辙"),
            mainDifference = mt("Direct logical antonyms in academic writing: 〜と相容れない marks fundamental contradiction; 〜と軌を一にする marks remarkable convergence.", "متضادان منطقيان في الكتابة الأكاديمية: الأول للتنافر الكلي والثاني للتطابق التام.", "Antonymes académiques directs.", "Klare akademische Gegensätze.", "Antónimos académicos.", "学术写作中的一对反义高阶句型。"),
            whenLeft = mt("Clashing ethics, contradictory hypotheses, opposing policies.", "تضارب المبادئ أو النظريات.", "Principes opposés.", "Widersprüchliche Werte.", "Valores opuestos.", "原则冲突或假设矛盾。"),
            whenRight = mt("Matching studies, aligned reforms, parallel philosophies.", "تلاقي النتائج أو الفلسفات.", "Thèses convergentes.", "Übereinstimmende Trends.", "Enfoques paralelos.", "研究结论一致或理念相通。"),
            interchangeable = "Never interchangeable — exact opposites.",
            notInterchangeable = "Both always require particle と.",
            examples = listOf(
                ExampleSentence("旧来の慣行とは相容れないが、国際基準とは軌を一にする。", "旧来[きゅうらい]の慣行[かんこう]とは相容[あいい]れないが、国際基準[こくさいきじゅん]とは軌[き]を一[いつ]にする。", "Kyūrai no kankō to wa aiirenai ga, kokusai kijun to wa ki o itsu ni suru.",
                    mt("It clashes with old customs, yet aligns squarely with international standards.", "يتعارض مع العرف القديم لكنه يتسق تمامًا مع المعايير الدولية.", "Contraire aux usages anciens, conforme aux normes mondiales.", "Unvereinbar mit alten Bräuchen, im Einklang mit Weltstandards.", "Choca con viejos hábitos pero coincide con normas globales.", "虽与旧习格格不入，却与国际标准步调一致。"))
            ),
            commonMistakes = "Using に instead of と before either expression."
        ),
        GrammarComparison(
            id = "gd_054", left = "〜に拠る", right = "〜に即して", jlptLevel = JlptLevel.BEYOND_N1,
            sharedMeaning = mt("grounded on authority vs. conforming closely to reality", "استنادًا إلى مرجع مقابل اتساقًا مع الواقع", "fondé sur vs conforme à", "fußend auf vs gemäß", "basado en vs conforme a", "依据（权威） vs 切合（实际）"),
            mainDifference = mt("〜に拠る cites the authoritative source, text, or doctrine behind a claim. 〜に即して tailors action faithfully to concrete facts, context, or rules.", "〜に拠る تحيل إلى المرجع أو المصدر الأصلي، و〜に即して تؤكد الملاءمة الدقيقة للواقع.", "に拠る = source ; に即して = adéquation au réel.", "に拠る = Quelle; に即して = Wirklichkeitsnähe.", "に拠る = fuente; に即して = ajuste real.", "に拠る强调权威依据；に即して强调紧扣实际情况。"),
            whenLeft = mt("Manuscripts, classical codes, scholarly doctrines.", "المخطوطات والنصوص والمذاهب المعتمدة.", "Sources primaires.", "Quellenbasis.", "Fuentes primarias.", "典籍、史料、法条依据。"),
            whenRight = mt("Field conditions, actual facts, concrete law application.", "ملابسات الواقع والتطبيق الميداني.", "Faits concrets.", "Konkrete Lage.", "Hechos reales.", "事实、现场、具体情况。"),
            interchangeable = "Laws sometimes permit both with slight nuance shift.",
            notInterchangeable = "Don't cite a historical manuscript with に即して when you mean textual dependence (に拠って).",
            examples = listOf(
                ExampleSentence("写本に拠って校訂し、現実に即して運用する。", "写本[しゃほん]に拠[よ]って校訂[こうてい]し、現実[げんじつ]に即[そく]して運用[うんよう]する。", "Shahon ni yotte kōtei shi, genjitsu ni sokushite un'yō suru.",
                    mt("Edited from manuscripts, and applied in line with reality.", "حُقِّق استنادًا إلى المخطوطات، ويُطبَّق بما يوافق الواقع.", "Établi sur manuscrit, appliqué au réel.", "Nach Handschrift ediert, praxisnah angewandt.", "Editado según manuscritos y aplicado a la realidad.", "依抄本校订，并切合实际加以运用。"))
            ),
            commonMistakes = "Using 〜に即して when attributing a citation."
        ),
        GrammarComparison(
            id = "gd_055", left = "〜すら", right = "〜だに", jlptLevel = JlptLevel.BEYOND_N1,
            sharedMeaning = mt("even (nouns) vs. even (mental verbs / dreaming)", "حتى (للأسماء) مقابل حتى (لأفعال الذهن والتخيل)", "même (noms) vs ne serait-ce que (verbes)", "sogar (Nomen) vs auch nur (denken)", "incluso (nombres) vs siquiera (imaginar)", "甚至……（名词） vs 连想都……"),
            mainDifference = mt("〜すら works broadly with nouns and pronouns for stark emphasis. 〜だに is deeply archaic and pairs mostly with verbs of thinking/dreaming (想像だにしない, 夢にだに).", "〜すら أوسع للأسماء، و〜だに كلاسيكية جدًا تُقترن بأفعال التخيل والتفكير والحلم.", "すら = noms ; だに = verbes mentaux archaïques.", "すら = Nomen; だに = Denken/Träumen.", "すら = nombres; だに = imaginar.", "すら多接名词；だに极具古风，常接想像・思う・聞く等动词。"),
            whenLeft = mt("専門家すら, 名前すら, 子どもすら.", "الخبير، الاسم، الطفل حتى في أبسط حال.", "Cas extrêmes.", "Extrembeispiele.", "Casos extremos.", "连专家/名字/孩子都。"),
            whenRight = mt("想像だにしない, 夢にだに見なかった, 聞くにだに恐ろしい.", "لم أتصور قط، لم أره في حلمي، مخيف مجرد سماعه.", "Verbes mentaux.", "Innere Vorstellung.", "Verbos mentales.", "连想都不敢想、闻所未闻。"),
            interchangeable = "Limited to dramatic negative statements.",
            notInterchangeable = "*スマホだに忘れた× → スマホすら忘れた○.",
            examples = listOf(
                ExampleSentence("専門家すら驚いたが、そんな結末は想像だにしなかった。", "専門家[せんもんか]すら驚[おどろ]いたが、そんな結末[けつまつ]は想像[そうぞう]だにしなかった。", "Senmonka sura odoroita ga, sonna ketsumatsu wa sōzō dani shinakatta.",
                    mt("Even experts were shocked; nobody had even imagined such an outcome.", "حتى الخبراء ذُهلوا، ولم يتخيل أحد قط مثل هذه الخاتمة.", "Même les experts furent surpris ; nul ne l'imaginait.", "Selbst Experten staunten; niemand hätte es geahnt.", "Hasta expertos se asombraron; nadie lo imaginó.", "连专家都震惊了，谁也没想到会是这种结局。"))
            ),
            commonMistakes = "Using 〜だに for everyday tangible objects."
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
        ),
        WordComparison(
            id = "wd_017", left = "見る", leftReading = "みる", right = "観る", rightReading = "みる",
            jlptLevel = JlptLevel.BEYOND_N1,
            meaningSummary = mt("見る = look/see generally. 観る = view appreciatively (film, art, play, scenery).", "見る للرؤية العامة، و観る للتأمل والمشاهدة الفنية أو السينمائية.", "見る = voir ; 観る = contempler/visionner.", "見る = sehen; 観る = betrachten/anschauen.", "見る = ver; 観る = contemplar/ver obra.", "見る泛指看；観る指观赏电影、戏剧、风景。"),
            nuanceExplanation = mt("Also distinguish 診る (examine a patient), 視る (inspect/scrutinize), and 看る (nurse/watch over).", "وتُفرَّق أيضًا: 診る (فحص طبي)، 視る (تفحّص)، 看る (تمريض).", "Aussi : 診る, 視る, 看る.", "Auch: 診る, 視る, 看る.", "También: 診る, 視る, 看る.", "另有診る（诊察）、視る（视察）、看る（看护）。"),
            contextNotes = "Classic N1+ joyo-kun homophone family.",
            formalityNote = "High literacy distinction.",
            examples = listOf(
                ExampleSentence("映画を観た後、医師に喉を診てもらった。", "映画[えいが]を観[み]た後[あと]、医師[いし]に喉[のど]を診[み]てもらった。", "Eiga o mita ato, ishi ni nodo o mite moratta.",
                    mt("After watching a film, I had a doctor examine my throat.", "بعد مشاهدة الفيلم، فحص الطبيب حلقي.", "Après le film, le médecin examina ma gorge.", "Nach dem Film untersuchte der Arzt meinen Hals.", "Tras ver la película, el médico revisó mi garganta.", "看完电影后，请医生诊察了喉咙。"))
            ),
            commonMistakes = "Writing *医者に診る instead of 医者に診てもらう."
        ),
        WordComparison(
            id = "wd_018", left = "聞く", leftReading = "きく", right = "聴く", rightReading = "きく",
            jlptLevel = JlptLevel.BEYOND_N1,
            meaningSummary = mt("聞く = hear passively or ask. 聴く = listen attentively (music, lecture, counsel).", "聞く للسماع العفوي أو السؤال، و聴く للإنصات العميق بانتباه.", "聞く = entendre/demander ; 聴く = écouter attentivement.", "聞く = hören/fragen; 聴く = aufmerksam lauschen.", "聞く = oír/preguntar ; 聴く = escuchar atentamente.", "聞く指听到或询问；聴く指倾听音乐、演讲、心声。"),
            nuanceExplanation = mt("The kanji 聴 combines ear 耳, eye 目, and heart 心 — listening with full presence!", "كانجي 聴 يجمع الأذن والعين والقلب: الإنصات بكل الجوارح.", "聴 = oreille + œil + cœur.", "聴 = Ohr + Auge + Herz.", "聴 = oído + ojo + corazón.", "聴字包含耳、目、心，寓意全神贯注地倾听。"),
            contextNotes = "Also note 訊く (inquire formally/interrogate).",
            formalityNote = "Literary & journalistic polish.",
            examples = listOf(
                ExampleSentence("遠くの騒音を聞きながら、静かに交響曲を聴いた。", "遠[とお]くの騒音[そうおん]を聞[き]きながら、静[しず]かに交響曲[こうきょうきょく]を聴[き]いた。", "Tōku no sōon o kikinagara, shizuka ni kōkyōkyoku o kiita.",
                    mt("Hearing distant noise, I quietly listened to the symphony.", "وأنا أسمع ضجيجًا بعيدًا، أنصتُ بهدوء للسيمفونية.", "Malgré le bruit lointain, j'écoutais la symphonie.", "Bei fernem Lärm lauschte ich still der Sinfonie.", "Oyendo ruido lejano, escuché la sinfonía.", "耳边传来远处喧嚣，我静心倾听交响曲。"))
            ),
            commonMistakes = "Using 聴く to mean 'ask a question' (*道を聴く×)."
        ),
        WordComparison(
            id = "wd_019", left = "測る", leftReading = "はかる", right = "図る", rightReading = "はかる",
            jlptLevel = JlptLevel.BEYOND_N1,
            meaningSummary = mt("測る = measure physically (length, depth, temp). 図る = plan/aim for (efficiency, revival).", "測る للقياس الفيزيائي، و図る للتخطيط والسعي لتحقيق غاية.", "測る = mesurer ; 図る = projeter/viser.", "測る = messen; 図る = anstreben.", "測る = medir; 図る = procurar.", "測る指物理测量；図る指谋划、推进（效率、解决）。"),
            nuanceExplanation = mt("Complete family: 量る (weight/volume), 計る (time/numbers), 謀る (plot secretly), 諮る (consult a board).", "بقية العائلة: 量る للوزن، 計る للزمن، 謀る للتآمر، 諮る للاستشارة.", "Autres : 量る, 計る, 謀る, 諮る.", "Weitere: 量る, 計る, 謀る, 諮る.", "Otros: 量る, 計る, 謀る, 諮る.", "同音族还有量る（重量）、計る（时间）、謀る（谋算）、諮る（咨询）。"),
            contextNotes = "A quintessential Beyond-N1 kanji mastery benchmark.",
            formalityNote = "Formal written accuracy.",
            examples = listOf(
                ExampleSentence("温度を測りつつ、省エネの徹底を図った。", "温度[おんど]を測[はか]りつつ、省[しょう]エネの徹底[てってい]を図[はか]った。", "Ondo o hakaritsutsu, shōene no tettei o hakatta.",
                    mt("While measuring temperature, they pursued thorough energy saving.", "أثناء قياس الحرارة، سعوا لتطبيق ترشيد الطاقة بدقة.", "En mesurant la température, on visa la sobriété énergétique.", "Beim Temperaturmessen verfolgte man Energiesparen.", "Midiendo la temperatura buscaron ahorrar energía.", "测量温度的同时，着力推进节能措施。"))
            ),
            commonMistakes = "Writing *時間を測る (use 計る) or *解決を測る (use 図る)."
        ),
        WordComparison(
            id = "wd_020", left = "納める", leftReading = "おさめる", right = "修める", rightReading = "おさめる",
            jlptLevel = JlptLevel.BEYOND_N1,
            meaningSummary = mt("納める = pay/deliver/put away. 修める = master/cultivate (studies, virtue).", "納める للدفع والإيداع، و修める لإتقان العلم والفضيلة.", "納める = payer/ranger ; 修める = maîtriser/étudier.", "納める = zahlen/verstauen; 修める = meistern/studieren.", "納める = pagar/guardar; 修める = dominar/cursar.", "納める指缴纳/收存；修める指修习学问或品行。"),
            nuanceExplanation = mt("Also 治める (govern a realm, quell strife) and 収める (harvest/achieve results/contain).", "وكذلك 治める (يحكم/يهدئ) و収める (يحقق نتائج/يجمع).", "Aussi 治める (gouverner) et 収める (récolter).", "Auch 治める (regieren) und 収める (erzielen).", "También 治める y 収める.", "另有治める（治理平定）与収める（取得成果/收录）。"),
            contextNotes = "Tested frequently in Kanji Kentei Level 2–Pre-1.",
            formalityNote = "High precision writing.",
            examples = listOf(
                ExampleSentence("税金を納め、大学で古典文学を修めた。", "税金[ぜいきん]を納[おさ]め、大学[だいがく]で古典文学[こてんぶんがく]を修[おさ]めた。", "Zeikin o osame, daigaku de koten bungaku o osameta.",
                    mt("I paid taxes and mastered classical literature at university.", "دفعت الضرائب وتعمقت في دراسة الأدب الكلاسيكي بالجامعة.", "J'ai payé mes impôts et étudié les classiques.", "Ich zahlte Steuern und studierte Klassik.", "Pagué impuestos y cursé literatura clásica.", "缴纳了税款，并在大学修习了古典文学。"))
            ),
            commonMistakes = "Writing *成功を納める instead of 成功を収める."
        ),
        WordComparison(
            id = "wd_021", left = "変える", leftReading = "かえる", right = "替える", rightReading = "かえる",
            jlptLevel = JlptLevel.BEYOND_N1,
            meaningSummary = mt("変える = alter state/nature. 替える = swap/replace with another item.", "変える لتغيير الصفة أو الحالة، و替える للاستبدال بآخر.", "変える = modifier ; 替える = échanger/remplacer.", "変える = verändern; 替える = auswechseln.", "変える = cambiar estado; 替える = reemplazar.", "変える指改变性质；替える指更换替代物。"),
            nuanceExplanation = mt("Also 代える (substitute one role/person for another) and 換える (exchange money/air).", "إضافة إلى 代える (يحل محل) و換える (يستبدل مالاً أو هواءً).", "Aussi 代える (substituer) et 換える (convertir).", "Auch 代える (ersetzen) und 換える (tauschen).", "También 代える y 換える.", "另有代える（代替角色）与換える（兑换/换气）。"),
            contextNotes = "Key distinction for native-like business & literary writing.",
            formalityNote = "Written nuance.",
            examples = listOf(
                ExampleSentence("方針を変え、古い部品を新品に替えた。", "方針[ほうしん]を変[か]え、古[ふる]い部品[ぶひん]を新品[しんぴん]に替[か]えた。", "Hōshin o kae, furui buhin o shinpin ni kaeta.",
                    mt("We changed the policy and replaced old parts with new ones.", "غيّرنا السياسة واستبدلنا القطع القديمة بأخرى جديدة.", "Nous avons changé de cap et remplacé les pièces.", "Wir änderten den Kurs und tauschten Teile.", "Cambiamos el plan y repusimos piezas.", "改变了方针，并将旧零件更换为新品。"))
            ),
            commonMistakes = "Writing *外貨に変える instead of 外貨に換える."
        ),
        WordComparison(
            id = "wd_022", left = "上げる", leftReading = "あげる", right = "挙げる", rightReading = "あげる",
            jlptLevel = JlptLevel.BEYOND_N1,
            meaningSummary = mt("上げる = raise/give upward. 挙げる = cite/stage/round up (examples, ceremony).", "上げる للرفع العام أو العطاء، و挙げる لذكر مثال أو إقامة حفل.", "上げる = lever ; 挙げる = citer/célébrer.", "上げる = heben; 挙げる = nennen/feiern.", "上げる = alzar; 挙げる = citar/celebrar.", "上げる泛指举起/提高；挙げる指列举、举行。"),
            nuanceExplanation = mt("Also 揚げる (deep-fry, fly a flag/kite, unload cargo).", "وكذلك 揚げる (يقلي بالزيت أو يرفع علمًا).", "Aussi 揚げる (frire / hisser).", "Auch 揚げる (frittieren / hissen).", "También 揚げる (freír / izar).", "另有揚げる（油炸、升旗）。"),
            contextNotes = "Essential in editorial and academic writing (例を挙げる).",
            formalityNote = "Formal orthography.",
            examples = listOf(
                ExampleSentence("具体例を挙げて、成果を上げる方法を論じた。", "具体例[ぐたいれい]を挙[あ]げて、成果[せいか]を上[あ]げる方法[ほうほう]を論[ろん]じた。", "Gutairei o agete, seika o ageru hōhō o ronjita.",
                    mt("Citing concrete examples, she discussed how to yield results.", "بذكر أمثلة ملموسة، ناقشت سبل تحقيق النتائج.", "En citant des exemples, elle expliqua comment réussir.", "Mit Beispielen erläuterte sie Erfolgswege.", "Citando ejemplos explicó cómo lograr resultados.", "列举具体事例，论述了取得成果的方法。"))
            ),
            commonMistakes = "Writing *例を上げる instead of 例を挙げる."
        ),
        WordComparison(
            id = "wd_023", left = "会う", leftReading = "あう", right = "遭う", rightReading = "あう",
            jlptLevel = JlptLevel.BEYOND_N1,
            meaningSummary = mt("会う = meet a person. 遭う = encounter misfortune/accident/disaster.", "会う للقاء شخص، و遭う للتعرض لمصيبة أو حادث أو عاصفة.", "会う = rencontrer quelqu'un ; 遭う = subir un malheur.", "会う = jemanden treffen; 遭う = Pech/Unfall erleiden.", "会う = encontrarse con alguien; 遭う = sufrir accidente.", "会う指会见人；遭う指遭遇灾祸或事故。"),
            nuanceExplanation = mt("Also 逢う (romantic/fateful literary reunion) and 合う (fit/match/agree).", "إضافة إلى 逢う (لقاء عاطفي أو قدري أدبي) و合う (يناسب).", "Aussi 逢う (retrouvailles poétiques) et 合う.", "Auch 逢う (poetisches Wiedersehen) und 合う.", "También 逢う y 合う.", "另有逢う（文学中的重逢/约会）与合う（相合）。"),
            contextNotes = "Classic emotional/register split.",
            formalityNote = "High literary nuance.",
            examples = listOf(
                ExampleSentence("旧友に会う途中、思いがけず豪雨に遭った。", "旧友[きゅうゆう]に会[あ]う途中[とちゅう]、思[おも]いがけず豪雨[ごうう]に遭[あ]った。", "Kyūyū ni au tochū, omoigakezu gōu ni atta.",
                    mt("On my way to meet an old friend, I unexpectedly ran into a downpour.", "في طريقي للقاء صديق قديم، باغتني مطر غزير.", "En allant voir un ami, j'ai essuyé un déluge.", "Auf dem Weg zu einem Freund geriet ich in Starkregen.", "Camino a ver a un amigo me sorprendió un aguacero.", "去见老友的途中，意外遭遇了暴雨。"))
            ),
            commonMistakes = "Writing *事故に会う instead of 事故に遭う."
        ),
        WordComparison(
            id = "wd_024", left = "表す", leftReading = "あらわす", right = "現す", rightReading = "あらわす",
            jlptLevel = JlptLevel.BEYOND_N1,
            meaningSummary = mt("表す = express/represent (ideas, feelings). 現す = reveal/manifest visibly (true colors, form).", "表す للتعبير عن معنى أو شعور، و現す لإظهار شكل أو حقيقة للعيان.", "表す = exprimer ; 現す = manifester/révéler.", "表す = ausdrücken; 現す = offenbaren.", "表す = expresar; 現す = revelar.", "表す指表达意义或情感；現す指显现真面目或身影。"),
            nuanceExplanation = mt("Also 著す (author/publish a distinguished book or treatise).", "وكذلك 著す (يؤلف كتابًا أو دراسة علمية رفيعة).", "Aussi 著す (écrire un ouvrage).", "Auch 著す (ein Werk verfassen).", "También 著す (escribir obra).", "另有著す（著书立说）。"),
            contextNotes = "Refined tri-way kanji mastery.",
            formalityNote = "Formal scholarly precision.",
            examples = listOf(
                ExampleSentence("敬意を言葉で表し、真価を行動で現した。", "敬意[けいい]を言葉[ことば]で表[あらわ]し、真価[しんか]を行動[こうどう]で現[あらわ]した。", "Keii o kotoba de arawashi, shinka o kōdō de arawashita.",
                    mt("She expressed respect in words and revealed her true worth through action.", "عبّرت عن احترامها بالكلمات وأظهرت قيمتها الحقيقية بالأفعال.", "Elle exprima le respect en mots et sa valeur en actes.", "Sie zeigte Respekt in Worten und Wert in Taten.", "Expresó respeto con palabras y su valía con hechos.", "用言语表达敬意，用行动展现真价值。"))
            ),
            commonMistakes = "Confusing 気持ちを現す (should be 表す) and 姿を現す (correct!)."
        )
    ).sortedBy { it.jlptLevel.rank }
}
