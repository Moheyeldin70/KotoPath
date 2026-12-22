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
        )
    )
}
