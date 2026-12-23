package com.example.data.curriculum.reading

import com.example.domain.ComprehensionQuestion
import com.example.domain.JlptLevel
import com.example.domain.ReadingPassage
import com.example.domain.ReadingSentence
import com.example.domain.ReadingVocabToken

internal val readingN2ToBeyondPassages: List<ReadingPassage> = listOf(
    ReadingPassage(
        id = "r_n2_001", title = "オンライン学習の傾向", jlptLevel = JlptLevel.N2,
        difficulty = "Challenging", topic = "Education", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("近年、自分の生活リズムに合わせて学べるデジタル教材を選ぶ傾向が強まっています。", "近年[きんねん]、自分[じぶん]の生活[せいかつ]リズムに合[あ]わせて学[まな]べるデジタル教材[きょうざい]を選[えら]ぶ傾向[けいこう]が強[つよ]まっています。",
                rMt("In recent years, the trend toward choosing digital tools adaptable to one's rhythm has strengthened.", "في السنوات الأخيرة اشتد الاتجاه لاختيار الوسائل الرقمية المرنة.", "La tendance aux outils numériques flexibles s'intensifie.", "Der Trend zu flexiblen digitalen Lernmitteln wächst.", "Crece la tendencia hacia materiales digitales flexibles.", "近年来选择符合生活节奏的数字教材的趋势越来越明显。")),
            ReadingSentence("学習状況を正確に把握し、継続を維持する工夫が鍵になります。", "学習状況[がくしゅうじょうきょう]を正確[せいかく]に把握[はあく]し、継続[けいぞく]を維持[いじ]する工夫[くふう]が鍵[かぎ]になります。",
                rMt("Accurately grasping your learning state and devising ways to sustain consistency is key.", "استيعاب مستواك بدقة وابتكار طرق للاستمرارية هما المفتاح.", "Saisir sa progression et innover pour durer est essentiel.", "Den Lernstand erfassen und dranzubleiben ist der Schlüssel.", "Comprender el progreso y mantener constancia es clave.", "准确把握学习状况并下功夫维持坚持才是关键。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("傾向", "けいこう", "trend", "اتجاه", linkedVocabId = "v_n2_002", linkedKanjiId = "k_n3_002"),
            ReadingVocabToken("把握", "はあく", "grasp", "إلمام / استيعاب", linkedVocabId = "v_n2_003"),
            ReadingVocabToken("維持", "いじ", "maintain", "حفاظ", linkedVocabId = "v_n2_001", linkedKanjiId = "k_n2_001"),
            ReadingVocabToken("工夫", "くふう", "ingenuity", "ابتكار / تدبير", linkedVocabId = "v_n2_006")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What is described as the key to digital learning?", "ما الذي وُصف بأنه مفتاح التعلم الرقمي؟", "Qu'est-ce qui est essentiel selon le texte ?", "Was ist laut Text der Schlüssel?", "¿Qué es la clave según el texto?", "文中认为学习的关键是什么？"),
                listOf("Grasping progress & sustaining consistency", "Buying expensive books", "Studying only once a month", "Ignoring mistakes"), 0,
                rMt("状況を把握し、継続を維持する工夫が鍵.", "استيعاب التقدم وابتكار أساليب الاستمرار.", "Suivre sa progression et rester régulier.", "Lernstand erfassen und konstant bleiben.", "Comprender el avance y ser constante.", "把握状况并下功夫维持坚持。")
            ),
            ComprehensionQuestion(
                rMt("Why are digital tools growing more popular?", "لماذا تزداد شعبية الوسائل الرقمية؟", "Pourquoi les outils numériques progressent ?", "Warum sind digitale Tools beliebt?", "¿Por qué crecen los materiales digitales?", "数字教材为何越来越受欢迎？"),
                listOf("They adapt to one's lifestyle rhythm", "They forbid review", "They eliminate all effort", "They only teach kanji"), 0,
                rMt("自分の生活リズムに合わせて学べる.", "تتيح التعلم وفق إيقاع الحياة الخاص.", "Adaptés au rythme de vie.", "Anpassbar an den Alltag.", "Adaptables al ritmo diario.", "能配合个人生活节奏学习。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_002", title = "リモートワーク会議", jlptLevel = JlptLevel.N2,
        difficulty = "Challenging", topic = "Listening · Business", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("在宅勤務が普及した一方で、チーム内の細かな意思疎通に課題を感じる人も増えています。", "在宅勤務[ざいたくきんむ]が普及[ふきゅう]した一方[いっぽう]で、チーム内[ない]の細[こま]かな意思疎通[いしそつう]に課題[かだい]を感[かん]じる人[ひと]も増[ふ]えています。",
                rMt("While remote work has spread widely, more people feel challenged by subtle team communication.", "رغم انتشار العمل عن بُعد، يواجه كثيرون صعوبة في التواصل الدقيق داخل الفريق.", "Malgré l'essor du télétravail, la communication fine pose défi.", "Trotz Homeoffice-Boom leidet der feine Austausch.", "Pese al auge remoto, cuesta la comunicación sutil.", "远程办公普及的同时，感到团队细微沟通有难度的人也在增多。")),
            ReadingSentence("そのため、週に一度は画面をオンにして雑談の時間を設ける企業もあります。", "そのため、週[しゅう]に一度[いちど]は画面[がめん]をオンにして雑談[ざつだん]の時間[じかん]を設[もう]ける企業[きぎょう]もあります。",
                rMt("Therefore, some companies set aside time once a week to turn on cameras and chat casually.", "لذلك تخصّص بعض الشركات وقتاً أسبوعياً لفتح الكاميرات والدردشة الودية.", "Certaines entreprises organisent un temps d'échange caméra ouverte.", "Manche Firmen planen wöchentlich lockere Gespräche mit Kamera.", "Algunas empresas reservan tiempo semanal para charlar con cámara.", "因此有些公司每周安排一次开摄像头轻松聊天的时段。")),
            ReadingSentence("効率を重視しつつも、信頼関係を損なわない工夫が求められています。", "効率[こうりつ]を重視[じゅうし]しつつも、信頼関係[しんらいかんけい]を損[そこ]なわない工夫[くふう]が求[もと]められています。",
                rMt("While prioritizing efficiency, ways to avoid damaging trust are increasingly needed.", "رغم التركيز على الكفاءة، هناك حاجة لأساليب تحافظ على الثقة المتبادلة.", "Tout en visant l'efficacité, il faut préserver la confiance.", "Bei aller Effizienz muss Vertrauen geschützt werden.", "Buscando eficiencia, hay que cuidar la confianza.", "在重视效率的同时，也需要想办法维护信任关系。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("普及", "ふきゅう", "widespread adoption", "انتشار واسع", linkedVocabId = "v_n2_011"),
            ReadingVocabToken("意思疎通", "いしそつう", "mutual communication", "تواصل وتفاهم"),
            ReadingVocabToken("雑談", "ざつだん", "casual chat", "دردشة ودّية"),
            ReadingVocabToken("重視", "じゅうし", "place importance on", "يولي أهمية", linkedVocabId = "v_n2_014")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What challenge accompanies widespread remote work?", "ما التحدي المصاحب لانتشار العمل عن بُعد؟", "Quel défi accompagne le télétravail ?", "Welche Herausforderung bringt Homeoffice?", "¿Qué reto trae el teletrabajo?", "远程办公普及带来了什么挑战？"),
                listOf("Subtle team communication", "Too many free lunches", "Lack of internet globally", "Longer commutes"), 0,
                rMt("細かな意思疎通に課題を感じる人が増えている.", "صعوبة التواصل الدقيق.", "La communication fine.", "Feiner Austausch.", "Comunicación sutil.", "团队细微沟通面临挑战。")
            ),
            ComprehensionQuestion(
                rMt("How do some companies respond?", "كيف تتعامل بعض الشركات مع ذلك؟", "Quelle solution adoptent certaines entreprises ?", "Wie reagieren manche Firmen?", "¿Qué hacen algunas empresas?", "部分公司采取了什么措施？"),
                listOf("Ban all cameras", "Hold weekly casual chats on camera", "Cancel all meetings", "Stop remote work entirely"), 1,
                rMt("週に一度は画面をオンにして雑談の時間を設ける.", "تخصيص وقت أسبوعي للدردشة بالكاميرا.", "Échanges hebdomadaires caméra ouverte.", "Wöchentlicher lockerer Videoaustausch.", "Charlas semanales con cámara.", "每周开摄像头进行一次轻松交流。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_003", title = "地域のリサイクル活動", jlptLevel = JlptLevel.N2,
        difficulty = "Challenging", topic = "Environment · News", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("ある自治体では、住民の協力によってプラスチックごみの排出量が三年間で二割削減されました。", "ある自治体[じちたい]では、住民[じゅうみん]の協力[きょうりょく]によってプラスチックごみの排出量[はいしゅつりょう]が三年間[さんねんかん]で二割削減[にわりさくげん]されました。",
                rMt("In one municipality, plastic waste dropped 20% in three years thanks to resident cooperation.", "في إحدى البلديات انخفضت النفايات البلاستيكية 20% خلال ثلاث سنوات بتعاون السكان.", "Une commune a réduit ses déchets plastiques de 20 % en trois ans.", "Eine Gemeinde senkte Plastikmüll in drei Jahren um 20 %.", "Un municipio redujo 20 % sus residuos plásticos en tres años.", "某地方政府在居民配合下，三年内将塑料垃圾减少了两成。")),
            ReadingSentence("複雑な分別表を分かりやすく改訂し、回収ポイントを増やしたことが成功の要因とされています。", "複雑[ふくざつ]な分別表[ぶんべつひょう]を分[わ]かりやすく改訂[かいてい]し、回収[かいしゅう]ポイントを増[ふ]やしたことが成功[せいこう]の要因[よういん]とされています。",
                rMt("Simplifying the complex sorting chart and adding collection points are cited as key factors.", "تبسيط جدول الفرز وزيادة نقاط الجمع كانا سبب النجاح.", "Simplifier le tri et multiplier les points de collecte a réussi.", "Klare Sortierhilfen und mehr Sammelpunkte waren entscheidend.", "Simplificar la guía y añadir puntos fue clave.", "简化复杂分类表并增设回收点被认为是成功原因。")),
            ReadingSentence("今後は他地域にも同様の取り組みを展開する計画です。", "今後[こんご]は他地域[たちいき]にも同様[どうよう]の取[と]り組[く]みを展開[てんかい]する計画[けいかく]です。",
                rMt("Going forward, they plan to expand similar initiatives to other regions.", "مستقبلاً يُخطّط لتوسيع المبادرة لمناطق أخرى.", "L'initiative sera étendue à d'autres régions.", "Ähnliche Projekte sind für andere Regionen geplant.", "Se planea extender la iniciativa a otras zonas.", "今后计划向其他地区推广同类举措。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("自治体", "じちたい", "municipality", "بلدية / إدارة محلية"),
            ReadingVocabToken("削減", "さくげん", "reduction / cut", "تقليص / خفض"),
            ReadingVocabToken("要因", "よういん", "main factor", "عامل رئيسي"),
            ReadingVocabToken("展開", "てんかい", "rollout / expansion", "توسيع / تطبيق", linkedVocabId = "v_n2_018")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("By how much was plastic waste reduced?", "بكم انخفضت النفايات البلاستيكية؟", "De combien les déchets ont-ils baissé ?", "Um wie viel sank der Plastikmüll?", "¿Cuánto bajó el plástico?", "塑料垃圾减少了多少？"),
                listOf("10%", "20%", "30%", "50%"), 1,
                rMt("二割削減 = 20% reduction.", "二割 تعني 20%.", "二割 = 20 %.", "二割 = 20 %.", "二割 = 20 %.", "二割＝两成（20%）。")
            ),
            ComprehensionQuestion(
                rMt("What helped make the initiative succeed?", "ما الذي ساهم في نجاح المبادرة؟", "Qu'est-ce qui a permis le succès ?", "Was führte zum Erfolg?", "¿Qué ayudó al éxito?", "是什么促成了成功？"),
                listOf("Banning all packaging", "Clearer sorting chart & more drop-off points", "Higher taxes only", "Closing recycling centers"), 1,
                rMt("分別表を分かりやすく改訂し、回収ポイントを増やした.", "تبسيط جدول الفرز وزيادة نقاط الجمع.", "Guide simplifié et points supplémentaires.", "Klare Tabelle und mehr Sammelpunkte.", "Guía clara y más puntos.", "简化分类表并增加回收点。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_004", title = "食品ロス削減の取り組み", jlptLevel = JlptLevel.N2,
        difficulty = "Challenging", topic = "Society · Editorial", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("まだ食べられる食品が廃棄される問題に対し、消費者の意識改革が急務となっています。", "まだ食[た]べられる食品[しょくひん]が廃棄[はいき]される問題[もんだい]に対[たい]し、消費者[しょうひしゃ]の意識改革[いしきかいかく]が急務[きゅうむ]となっています。",
                rMt("Addressing edible food being thrown away makes changing consumer awareness an urgent task.", "تُعدّ توعية المستهلكين أمرًا ملحّاً تجاه هدر الطعام الصالح للأكل.", "Face au gaspillage alimentaire, sensibiliser les consommateurs est urgent.", "Gegen Lebensmittelverschwendung ist ein Umdenken dringend nötig.", "Ante el desperdicio alimentario, urge concienciar al consumidor.", "面对仍可食用的食品被丢弃的问题，转变消费者意识刻不容缓。")),
            ReadingSentence("最近では、賞味期限が近い商品を割引価格で提供するアプリも注目されています。", "最近[さいきん]では、賞味期限[しょうみきげん]が近[ちか]い商品[しょうひん]を割引価格[わりびきかかく]で提供[ていきょう]するアプリも注目[ちゅうもく]されています。",
                rMt("Recently, apps offering near-expiry items at discounted prices have also drawn attention.", "مؤخراً نالت تطبيقات بيع المنتجات القريبة من انتهاء الصلاحية بخصم اهتماماً كبيراً.", "Des applis vendent à prix réduit les produits proches de la date.", "Apps bieten bald ablaufende Waren günstig an.", "Apps ofrecen productos próximos a caducar con descuento.", "近来以折扣价销售临期商品的应用也备受关注。")),
            ReadingSentence("一人ひとりの小さな選択が、社会全体の持続可能性を支える第一歩となります。", "一人[ひとり]ひとりの小[ちい]さな選択[せんたく]が、社会全体[しゃかいぜんたい]の持続可能性[じぞくかのうせい]を支[ささ]える第一歩[だいいっぽ]となります。",
                rMt("Each person's small choice becomes the first step supporting society's sustainability.", "اختيار كل فرد الصغير هو الخطوة الأولى نحو استدامة المجتمع.", "Chaque petit choix soutient la durabilité collective.", "Jede kleine Entscheidung stützt die Nachhaltigkeit.", "Cada pequeña elección apoya la sostenibilidad.", "每个人的小小选择，都是支撑社会整体可持续发展的第一步。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("廃棄", "はいき", "disposal / discarding", "إتلاف / رمي"),
            ReadingVocabToken("急務", "きゅうむ", "urgent task", "مهمة عاجلة"),
            ReadingVocabToken("賞味期限", "しょうみきげん", "best-before date", "تاريخ انتهاء المذاق الأفضل"),
            ReadingVocabToken("持続可能性", "じぞくかのうせい", "sustainability", "الاستدامة")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How are apps helping reduce food waste?", "كيف تساهم التطبيقات في تقليل هدر الطعام؟", "Comment les applis aident-elles ?", "Wie helfen Apps?", "¿Cómo ayudan las apps?", "应用如何帮助减少食品浪费？"),
                listOf("Discounting near-expiry food", "Delivering overseas", "Increasing portion sizes", "Removing expiration dates"), 0,
                rMt("賞味期限が近い商品を割引価格で提供.", "بيع المنتجات القريبة الانتهاء بسعر مخفض.", "Réduction sur les dates proches.", "Rabatt auf bald ablaufende Ware.", "Descuento en próximos a caducar.", "折扣销售临期食品。")
            ),
            ComprehensionQuestion(
                rMt("What does the author call the first step toward sustainability?", "ما الخطوة الأولى نحو الاستدامة حسب الكاتب؟", "Quel est le premier pas ?", "Was ist der erste Schritt?", "¿Cuál es el primer paso?", "作者认为可持续发展的第一步是什么？"),
                listOf("Each person's small choices", "Banning restaurants", "Building new factories", "Ignoring prices"), 0,
                rMt("一人ひとりの小さな選択 = each person's small choices.", "اختيارات كل فرد الصغيرة.", "Les petits choix individuels.", "Kleine Entscheidungen jedes Einzelnen.", "Pequeñas decisiones individuales.", "每个人的小小选择。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_001", title = "言葉の醍醐味", jlptLevel = JlptLevel.N1,
        difficulty = "Advanced", topic = "Language & Culture", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("外国語を深く学ぶことで、翻訳ではこぼれ落ちてしまう繊細なニュアンスが顕著に見えてきます。", "外国語[がいこくご]を深[ふか]く学[まな]ぶことで、翻訳[ほんやく]ではこぼれ落[お]ちてしまう繊細[せんさい]なニュアンスが顕著[けんちょ]に見[み]えてきます。",
                rMt("By studying a foreign language deeply, delicate nuances lost in translation become strikingly visible.", "بتعلم اللغة بعمق، تتضح الفروق الدقيقة التي تضيع في الترجمة.", "En approfondissant une langue, les nuances perdues en traduction deviennent évidentes.", "Tiefe Sprachkenntnisse machen feine Nuancen sichtbar.", "Estudiar a fondo revela matices perdidos al traducir.", "深入学习外语后，翻译中容易流失的微妙语感会变得格外清晰。")),
            ReadingSentence("一朝一夕には成し遂げられないからこそ、木漏れ日のような発見が腑に落ちる瞬間こそが語学の醍醐味なのです。", "一朝一夕[いっちょういっせき]には成[な]し遂[と]げられないからこそ、木漏[こも]れ日[び]のような発見[はっけん]が腑[ふ]に落[お]ちる瞬間[しゅんかん]こそが語学[ごがく]の醍醐味[だいごみ]なのです。",
                rMt("Precisely because it cannot be achieved overnight, the moment a sunlit discovery clicks inside is the true thrill of language learning.", "ولأنه لا يتحقق بين عشية وضحاها، فإن لحظة الفهم العميق هي المتعة الحقيقية للغة.", "Précisément parce que cela demande du temps, l'instant où tout s'éclaire est le vrai charme des langues.", "Gerade weil es Zeit braucht, ist der Moment des Verstehens der wahre Reiz.", "Porque no se logra de la noche a la mañana, ese instante de comprensión es el verdadero encanto.", "正因为无法一朝一夕达成，当恍然大悟的瞬间来临时，才正是语言学习的精髓所在。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("顕著", "けんちょ", "striking / remarkable", "ملحوظ / بارز", linkedVocabId = "v_n1_001", linkedKanjiId = "k_n1_001"),
            ReadingVocabToken("一朝一夕", "いっちょういっせき", "overnight", "بين عشية وضحاها", linkedVocabId = "v_n1p_003"),
            ReadingVocabToken("木漏れ日", "こもれび", "dappled sunlight", "ضوء متسلل بين الشجر", linkedVocabId = "v_n1p_001"),
            ReadingVocabToken("腑に落ちる", "ふにおちる", "click internally", "يُفهم بعمق", linkedVocabId = "v_n1p_002"),
            ReadingVocabToken("醍醐味", "だいごみ", "true charm", "المتعة الحقيقية", linkedVocabId = "v_n1_002")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("According to the author, what creates the true thrill of language learning?", "ما الذي يصنع المتعة الحقيقية لتعلم اللغة حسب الكاتب؟", "Qu'est-ce qui crée le vrai charme selon l'auteur ?", "Was macht den wahren Reiz aus?", "¿Qué crea el verdadero encanto?", "作者认为语言学习的真正乐趣是什么？"),
                listOf("Deep moments when nuances finally click", "Finishing in a single day", "Translating word for word", "Skipping cultural context"), 0,
                rMt("発見が腑に落ちる瞬間こそが醍醐味.", "لحظة الفهم العميق هي الجوهر.", "L'instant où les nuances font sens.", "Der Moment des tiefen Verstehens.", "El instante en que los matices cobran sentido.", "微妙发现恍然大悟的那一刻。")
            ),
            ComprehensionQuestion(
                rMt("What does 一朝一夕には成し遂げられない mean?", "ماذا تعني عبارة 一朝一夕には成し遂げられない؟", "Que signifie 一朝一夕には成し遂げられない ?", "Was bedeutet 一朝一夕には成し遂げられない?", "¿Qué significa 一朝一夕?", "一朝一夕には成し遂げられない是什么意思？"),
                listOf("It cannot be accomplished overnight", "It is easy in the morning", "It only lasts one day", "It requires no patience"), 0,
                rMt("一朝一夕 = in a single morning and evening (overnight).", "بين عشية وضحاها.", "En un jour et une nuit.", "Über Nacht.", "De la noche a la mañana.", "无法一朝一夕完成。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_002", title = "都市と自然の共生", jlptLevel = JlptLevel.N1,
        difficulty = "Advanced", topic = "Academic · Essay", estimatedMinutes = 6,
        sentences = listOf(
            ReadingSentence("都市開発を刷新するにあたり、利便性のみを追求する姿勢は今や陳腐になりつつある。", "都市開発[としかいはつ]を刷新[さっしん]するにあたり、利便性[りべんせい]のみを追究[ついきゅう]する姿勢[しせい]は今[いま]や陳腐[ちんぷ]になりつつある。",
                rMt("When renewing urban development, pursuing convenience alone is becoming outdated.", "عند تجديد التخطيط العمراني، بات السعي للملاءمة وحدها فكرة بالية.", "Pour renouveler l'urbanisme, viser le seul confort devient dépassé.", "Bei moderner Stadtplanung reicht bloßer Komfort nicht mehr.", "Al renovar ciudades, buscar solo comodidad ya es anticuado.", "在更新城市规划之际，只追求便利性的态度正变得陈旧。")),
            ReadingSentence("緑地を緻密に配置し、街全体を俯瞰して設計することが住民の幸福度に直結する。", "緑地[りょくち]を緻密[ちみつ]に配置[はいち]し、街全体[まちぜんたい]を俯瞰[ふかん]して設計[せっけい]することが住民[じゅうみん]の幸福度[こうふくど]に直結[ちょっけつ]する。",
                rMt("Arranging green spaces meticulously and designing from a holistic view directly affects resident well-being.", "توزيع المساحات الخضراء بدقة والتصميم برؤية شاملة يرتبطان مباشرة برفاهية السكان.", "Penser les espaces verts avec soin élève directement le bien-être.", "Durchdachte Grünflächen steigern direkt das Wohlbefinden.", "Diseñar áreas verdes con rigor mejora el bienestar.", "精心布局绿地并以全局视角设计城市，直接关系到居民幸福感。")),
            ReadingSentence("自然と人間が互いに補完し合う風土を醸成していくことが不可欠である。", "自然[しぜん]と人間[にんげん]が互[たが]いに補完[ほかん]し合[あ]う風土[ふうど]を醸成[じょうせい]していくことが不可欠[ふかけつ]である。",
                rMt("Cultivating a culture where nature and humans complement each other is indispensable.", "إن إرساء ثقافة يتكامل فيها الإنسان والطبيعة أمر لا غنى عنه.", "Cultiver la complémentarité nature-humain est indispensable.", "Eine Kultur des Miteinanders von Natur und Mensch ist unerlässlich.", "Cultivar una cultura de armonía con la naturaleza es esencial.", "培育人与自然互补共生的氛围不可或缺。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("刷新", "さっしん", "overhaul / renewal", "تجديد جذري", linkedVocabId = "v_n1_007"),
            ReadingVocabToken("陳腐", "ちんぷ", "cliché / outdated", "بالٍ / مبتذل", linkedVocabId = "v_n1_013"),
            ReadingVocabToken("緻密", "ちみつ", "meticulous / intricate", "دقيق ومحكم", linkedVocabId = "v_n1_014"),
            ReadingVocabToken("俯瞰", "ふかん", "bird's-eye view", "نظرة شاملة عُليا", linkedVocabId = "v_n1_012"),
            ReadingVocabToken("醸成", "じょうせい", "fostering / cultivating", "إنضاج / إرساء", linkedVocabId = "v_n1_024")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What mindset does the author describe as outdated?", "ما الموقف الذي يصفه الكاتب بأنه بالٍ؟", "Quelle approche semble dépassée ?", "Was gilt als überholt?", "¿Qué postura es anticuada?", "作者认为哪种观念正变得陈旧？"),
                listOf("Pursuing convenience alone", "Planting trees in cities", "Holistic urban design", "Listening to residents"), 0,
                rMt("利便性のみを追究する姿勢は陳腐になりつつある.", "السعي للملاءمة وحدها.", "Viser uniquement le confort.", "Reiner Komfort.", "Solo buscar comodidad.", "只追求便利性。")
            ),
            ComprehensionQuestion(
                rMt("What directly links to residents' happiness?", "ما الذي يرتبط مباشرة بسعادة السكان؟", "Qu'est-ce qui favorise le bonheur ?", "Was fördert das Wohlbefinden?", "¿Qué eleva el bienestar?", "什么直接影响居民幸福感？"),
                listOf("Carefully placed greenery & holistic design", "Wider highways", "Taller concrete walls", "Shorter parks"), 0,
                rMt("緑地を緻密に配置し、俯瞰して設計すること.", "توزيع المساحات الخضراء بدقة.", "Espaces verts soignés et vision globale.", "Durchdachte Grünflächen.", "Áreas verdes bien planeadas.", "精心布局绿地并全局规划。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_003", title = "伝統工芸の未来", jlptLevel = JlptLevel.N1,
        difficulty = "Advanced", topic = "Listening · Documentary", estimatedMinutes = 6,
        sentences = listOf(
            ReadingSentence("長い歴史を持つ伝統工芸も、後継者不足により存続を余儀なくされる例が少なくない。", "長[なが]い歴史[れきし]を持[も]つ伝統工芸[でんとうこうげい]も、後継者不足[こうけいしゃぶそく]により存続[そんぞく]を余儀[よぎ]なくされる例[れい]が少[すく]なくない。",
                rMt("Even traditional crafts with long histories often face forced threats to survival due to a shortage of successors.", "حتى الحرف التقليدية العريقة تواجه أحياناً خطر الزوال بسبب نقص الخلف.", "Même les métiers anciens souffrent du manque de relève.", "Traditionelles Handwerk leidet unter Nachwuchsmangel.", "Artesanías antiguas sufren falta de relevo.", "许多历史悠久的传统工艺也因缺乏继承人而面临存续危机。")),
            ReadingSentence("従来の技法を盲目的に踏襲するのではなく、現代の感性と融合させた試みが新たな需要を喚起している。", "従来[じゅうらい]の技法[ぎほう]を盲目的[もうもくてき]に踏襲[とうしゅう]するのではなく、現代[げんだい]の感性[かんせい]と融合[ゆうごう]させた試[こころ]みが新[あら]たな需要[じゅよう]を喚起[かんき]している。",
                rMt("Rather than blindly copying old techniques, efforts blending them with modern aesthetics are sparking new demand.", "بدلاً من التقليد الأعمى للتقنيات القديمة، تثمر محاولات الدمج مع الذوق الحديث طلباً جديداً.", "Allier savoir-faire ancien et sensibilité moderne stimule la demande.", "Alte Technik mit modernem Design weckt neue Nachfrage.", "Fusionar técnicas clásicas y diseño actual crea demanda.", "不盲目沿袭旧技法，而是融入现代审美的新尝试正唤起新需求。")),
            ReadingSentence("こうした洗練された挑戦が、地域文化の誇りを次世代へと引き継ぐ礎となる。", "こうした洗練[せんれん]された挑戦[ちょうせん]が、地域文化[ちいきぶんか]の誇[ほこ]りを次世代[じせだい]へと引[ひ]き継[つ]ぐ礎[いしずえ]となる。",
                rMt("Such refined challenges become the cornerstone for passing regional cultural pride to the next generation.", "مثل هذه التحديات الراقية تشكّل الأساس لنقل فخر الثقافة المحلية للأجيال القادمة.", "Ces défis raffinés transmettent la fierté locale.", "Diese klugen Impulse bewahren regionale Identität.", "Estos retos refinados preservan el orgullo cultural.", "这些精致的创新挑战，成为将地方文化自豪感传承给下一代的基石。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("後継者", "こうけいしゃ", "successor", "خليفة / وريث مهنة"),
            ReadingVocabToken("踏襲", "とうしゅう", "following old ways", "اتّباع النهج السابق", linkedVocabId = "v_n1_008"),
            ReadingVocabToken("喚起", "かんき", "arousing / sparking", "إثارة / استنهاض", linkedVocabId = "v_n1_023"),
            ReadingVocabToken("洗練", "せんれん", "refined / polished", "مصقول / راقٍ", linkedVocabId = "v_n1_015")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What threatens traditional crafts today?", "ما الذي يهدد الحرف التقليدية اليوم؟", "Qu'est-ce qui menace l'artisanat ?", "Was bedroht traditionelles Handwerk?", "¿Qué amenaza a la artesanía?", "什么威胁着传统工艺？"),
                listOf("A shortage of successors", "Excessive demand", "Too many museums", "Lack of clay"), 0,
                rMt("後継者不足 = shortage of successors.", "نقص الخلف والمتدربين.", "Manque de relève.", "Nachwuchsmangel.", "Falta de sucesores.", "缺乏继承人。")
            ),
            ComprehensionQuestion(
                rMt("What is sparking new demand?", "ما الذي يثير طلباً جديداً؟", "Qu'est-ce qui crée la demande ?", "Was weckt neue Nachfrage?", "¿Qué genera nueva demanda?", "什么唤起了新的需求？"),
                listOf("Blending classic techniques with modern tastes", "Hiding crafts from the public", "Lowering quality", "Stopping innovation"), 0,
                rMt("現代の感性と融合させた試み.", "الدمج مع الذوق الحديث.", "Marier tradition et modernité.", "Verbindung mit Moderne.", "Fusión clásica y moderna.", "传统技法与现代审美融合。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_001", title = "一期一会と茶道の美学", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Literary · Aesthetics", estimatedMinutes = 6,
        sentences = listOf(
            ReadingSentence("茶の湯の根底に流れる「一期一会」の精神は、二度と巡ってこない今この瞬間を慈しむ心構えを説いている。", "茶[ちゃ]の湯[ゆ]の根底[こんてい]に流[なが]れる「一期一会[いちごいちえ]」の精神[せいしん]は、二度[にど]と巡[めぐ]ってこない今[いま]この瞬間[しゅんかん]を慈[いつく]しむ心構[こころがま]えを説[と]いている。",
                rMt("The spirit of ichigo-ichie running beneath the tea ceremony teaches us to cherish this unrepeatable present moment.", "تُعلّم روح «إتشيغو إتشيه» في طقوس الشاي تقدير هذه اللحظة الفريدة التي لن تتكرر.", "L'esprit d'ichigo-ichie enseigne à chérir l'instant unique.", "Ichigo-ichie lehrt, den unwiederbringlichen Moment zu schätzen.", "Ichigo-ichie enseña a valorar este instante irrepetible.", "流淌在茶道根基中的“一期一会”精神，教导人珍惜不再重来的当下瞬间。")),
            ReadingSentence("不完全さや移ろいの中に風情を見いだす侘び寂びの美意識とも相まって、静謐な空間が醸し出される。", "不完全[ふかんぜん]さや移[うつ]ろいの中[なか]に風情[ふぜい]を見[み]いだす侘[わ]び寂[さ]びの美意識[びいしき]とも相[あい]まって、静謐[せいひつ]な空間[くうかん]が醸[かも]し出[だ]される。",
                rMt("Combined with wabi-sabi's aesthetic finding charm in imperfection and impermanence, a serene space unfolds.", "وبتضافرها مع جماليات وابي-سابي التي ترى الجمال في النقص والزوال، يتكوّن فضاء من السكينة.", "Allié au wabi-sabi, naît un espace empreint de sérénité.", "Vereint mit Wabi-Sabi entsteht stille Ruhe.", "Junto al wabi-sabi surge un espacio sereno.", "再与在残缺与流逝中发掘风韵的侘寂美学相得益彰，营造出静谧空间。")),
            ReadingSentence("たとえ同じ顔ぶれで席を囲むといえども、二度と同じ出会いは訪れないという覚悟こそ、人と人との縁を深く結ぶのである。", "たとえ同[おな]じ顔[かお]ぶれで席[せき]を囲[かこ]むといえども、二度[にど]と同[おな]じ出会[であ]いは訪[おとず]れないという覚悟[かくご]こそ、人[ひと]と人[ひと]との縁[えん]を深[ふか]く結[むす]ぶのである。",
                rMt("Even if the very same people gather, the awareness that no meeting ever repeats is what binds human ties deeply.", "حتى لو اجتمع نفس الأشخاص، فإن وعي أن اللقاء لا يتكرر هو ما يوثّق الروابط الإنسانية.", "Même entre les mêmes personnes, cette conscience noue les liens.", "Selbst im selben Kreis vertieft diese Haltung die Bindung.", "Incluso entre los mismos, esa conciencia une lazos.", "即便相同的人围坐一席，意识到同样的相遇不会再来的觉悟，才令缘分深厚。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("一期一会", "いちごいちえ", "once-in-a-lifetime encounter", "لقاء لا يتكرر", linkedVocabId = "v_n1p_008"),
            ReadingVocabToken("風情", "ふぜい", "tasteful charm / aura", "جمال هادئ / رونق", linkedVocabId = "v_n1p_007"),
            ReadingVocabToken("侘び寂び", "わびさび", "wabi-sabi aesthetic", "جمالية وابي-سابي", linkedVocabId = "v_n1p_005"),
            ReadingVocabToken("縁", "えん", "karmic bond / connection", "رابطة / نصيب", linkedVocabId = "v_n1p_006")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What does ichigo-ichie encourage people to cherish?", "ما الذي تدعو إليه روح «إتشيغو إتشيه»؟", "Qu'invite à chérir ichigo-ichie ?", "Was lehrt ichigo-ichie zu schätzen?", "¿Qué invita a valorar?", "一期一会教导人们珍惜什么？"),
                listOf("Each unrepeatable moment", "Luxury teapots only", "Future wealth", "Famous celebrities"), 0,
                rMt("二度と巡ってこない今この瞬間を慈しむ.", "تقدير اللحظة الحالية الفريدة.", "Chérir l'instant unique.", "Den einmaligen Moment.", "El instante irrepetible.", "不可重来的当下瞬间。")
            ),
            ComprehensionQuestion(
                rMt("What does wabi-sabi find charm in?", "أين تجد جمالية وابي-سابي رونقها؟", "Où le wabi-sabi trouve-t-il son charme ?", "Worin liegt der Reiz von Wabi-Sabi?", "¿Dónde halla encanto el wabi-sabi?", "侘寂美学在什么之中发现风韵？"),
                listOf("Imperfection and impermanence", "Flashy neon lights", "Strict symmetry only", "Mass production"), 0,
                rMt("不完全さや移ろいの中に風情を見いだす.", "في النقص والتغيّر المستمر.", "Imperfection et impermanence.", "Unvollkommenheit und Wandel.", "Imperfección e impermanencia.", "残缺与流逝之中。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_002", title = "四季折々の言葉と季語", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Classical · Poetics", estimatedMinutes = 6,
        sentences = listOf(
            ReadingSentence("俳句の短き器に豊かな情景を収めるうえで、季語の果たす役割は計り知れない。", "俳句[はいく]の短[みじか]き器[うつわ]に豊[ゆた]かな情景[じょうけい]を収[おさ]めるうえで、季語[きご]の果[は]たす役割[やくわり]は計[はか]り知[し]れない。",
                rMt("In capturing rich scenery inside the brief vessel of haiku, the role played by seasonal words (kigo) is immeasurable.", "في اختزال المشاهد الغنية داخل قالب الهايكو الموجز، تؤدي كلمات المواسم دوراً لا يُقدّر بثمن.", "Dans la forme brève du haïku, le rôle des mots de saison est immense.", "In der Kürze des Haiku ist die Rolle der Jahreszeitenwörter unermesslich.", "En la brevedad del haiku, el papel del kigo es inmenso.", "在短小的俳句容器中容纳丰富景象，季语的作用不可估量。")),
            ReadingSentence("「木枯らし」の一語に冬の訪れを覚え、花鳥風月を愛でる感性は、現代語の中にも脈々と息づいている。", "「木枯[こが]らし」の一語[いちご]に冬[ふゆ]の訪[おとず]れを覚[おぼ]え、花鳥風月[かちょうふうげつ]を愛[め]でる感性[かんせい]は、現代語[げんだいご]の中[なか]にも脈々[みゃくみゃく]と息[いき]づいている。",
                rMt("Sensing winter's arrival in the single word kogarashi and treasuring nature's beauty still lives vibrantly in modern Japanese.", "استشعار قدوم الشتاء من كلمة واحدة كـ كوغاراشي وحب جمال الطبيعة لا يزالان ينبضان في اليابانية الحديثة.", "Sentir l'hiver dans kogarashi demeure vivant en japonais moderne.", "Der Winter im Wort kogarashi lebt im modernen Japanisch fort.", "Sentir el invierno en kogarashi sigue vivo hoy.", "从“木枯らし”一词中感受冬日降临、欣赏花鸟风月的感性，在现代日语中依然鲜活。")),
            ReadingSentence("先人たちが磨いた繊細な表現に触れることは、単なる語彙の習得にとどまらず、世界を眺める解像度を高める営みなのである。", "先人[せんじん]たちが磨[みが]いた繊細[せんさい]な表現[ひょうげん]に触[ふ]れることは、単[たん]なる語彙[ごい]の習得[しゅうとく]にとどまらず、世界[せかい]を眺[なが]める解像度[かいぞうど]を高[たか]める営[いとな]みなのである。",
                rMt("Encountering delicate expressions polished by predecessors goes beyond memorizing words—it raises the resolution through which we view the world.", "الاطّلاع على تعبيرات الأجداد الدقيقة يتجاوز حفظ المفردات إلى رفع دقة رؤيتنا للعالم.", "Ces expressions raffinent notre perception du monde.", "Sie schärfen unseren Blick auf die Welt.", "Estas expresiones afinan nuestra visión del mundo.", "接触前人锤炼的细腻表达，不只限于词汇习得，更是提升观察世界清晰度的过程。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("季語", "きご", "seasonal word (haiku)", "كلمة موسمية (هايكو)"),
            ReadingVocabToken("木枯らし", "こがらし", "cold early-winter wind", "ريح شتوية باردة", linkedVocabId = "v_n1p_014"),
            ReadingVocabToken("花鳥風月", "かちょうふうげつ", "beauties of nature", "جمال الطبيعة", linkedVocabId = "v_n1p_015"),
            ReadingVocabToken("脈々と", "みゃくみゃくと", "unbrokenly / continuously", "بشكل متواصل نابض")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What does the word 木枯らし evoke in the passage?", "ما الذي تستحضره كلمة 木枯らし في النص؟", "Qu'évoque le mot 木枯らし ?", "Was weckt 木枯らし?", "¿Qué evoca 木枯らし?", "“木枯らし”在文中让人联想到什么？"),
                listOf("The arrival of winter", "Spring cherry blossoms", "Midsummer heat", "Rainy season"), 0,
                rMt("「木枯らし」の一語に冬の訪れを覚え.", "استشعار قدوم الشتاء.", "L'arrivée de l'hiver.", "Ankunft des Winters.", "Llegada del invierno.", "冬天的来临。")
            ),
            ComprehensionQuestion(
                rMt("What broader benefit does learning these expressions bring?", "ما الفائدة الأعمق من تعلّم هذه التعبيرات؟", "Quel bénéfice plus large apporte cette étude ?", "Welchen weiteren Nutzen hat es?", "¿Qué beneficio mayor aporta?", "学习这些细腻表达带来什么更深层的收获？"),
                listOf("Raises the clarity with which we see the world", "Replaces all modern words", "Eliminates kanji", "Makes sentences longer"), 0,
                rMt("世界を眺める解像度を高める営み.", "رفع دقة رؤيتنا للعالم.", "Affiner notre regard sur le monde.", "Schärft den Blick auf die Welt.", "Afina la visión del mundo.", "提升观察世界的清晰度。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_005", title = "再生可能エネルギーの課題", jlptLevel = JlptLevel.N2,
        difficulty = "Advanced", topic = "Environment", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("太陽光や風力などの再生可能エネルギーは、脱炭素社会の実現に向けて普及が進んでいます。", "太陽光[たいようこう]や風力[ふうりょく]などの再生可能[さいせいかのう]エネルギーは、脱炭素[だつたんそ]社会[しゃかい]の実現[じつげん]に向[む]けて普及[ふきゅう]が進[すす]んでいます。",
                rMt("Renewable energies such as solar and wind are expanding toward realizing a decarbonized society.", "يتوسّع استخدام الطاقة المتجددة كالشمسية والريحية لتحقيق مجتمع منخفض الكربون.", "Les énergies renouvelables progressent vers une société décarbonée.", "Erneuerbare Energien wachsen auf dem Weg zur klimaneutralen Gesellschaft.", "Las energías renovables avanzan hacia una sociedad sin carbono.", "太阳能、风能等可再生能源正为实现脱碳社会而加速普及。")),
            ReadingSentence("しかし、天候によって発電量が大きく変動するため、安定供給の確保が依然として課題となっています。", "しかし、天候[てんこう]によって発電量[はつでんりょう]が大[おお]きく変動[へんどう]するため、安定[あんてい]供給[きょうきゅう]の確保[かくほ]が依然[いぜん]として課題[かだい]となっています。",
                rMt("However, because output fluctuates heavily with weather, ensuring a stable supply remains a challenge.", "غير أن تقلب الإنتاج تبعاً للطقس يجعل ضمان الإمداد المستقر تحدياً مستمراً.", "Mais la météo fait varier la production, rendant la stabilité délicate.", "Wegen wetterabhängiger Schwankungen bleibt die stabile Versorgung schwierig.", "Sin embargo, la variación climática dificulta asegurar un suministro estable.", "然而，由于发电量受天气影响波动较大，确保稳定供应仍是一大难题。")),
            ReadingSentence("蓄電池の高性能化や送電網の統合を通じて、柔軟な運用体制を確立することが求められています。", "蓄電池[ちくでんち]の高性能化[こうせいのうか]や送電網[そうでんもう]の統合[とうごう]を通[つう]じて、柔軟[じゅうなん]な運用[うんよう]体制[たいせい]を確立[かくりつ]することが求[もと]められています。",
                rMt("A flexible operating framework must be established through better battery storage and integrated grids.", "المطلوب إرساء منظومة تشغيل مرنة عبر تطوير البطاريات ودمج شبكات النقل.", "Il faut bâtir un réseau souple via de meilleures batteries et l'interconnexion.", "Durch bessere Speicher und vernetzte Stromnetze braucht es flexible Systeme.", "Se requiere una gestión flexible mediante baterías y redes integradas.", "需要通过提升蓄电池性能和整合输电网，建立灵活的运营体系。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("脱炭素", "だつたんそ", "decarbonization", "خفض الكربون"),
            ReadingVocabToken("安定供給", "あんていきょうきゅう", "stable supply", "إمداد مستقر"),
            ReadingVocabToken("蓄電池", "ちくでんち", "storage battery", "بطارية تخزين")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Why is stable supply still challenging?", "لماذا لا يزال الإمداد المستقر تحدياً؟", "Pourquoi l'approvisionnement stable reste-t-il difficile ?", "Warum bleibt stabile Versorgung schwierig?", "¿Por qué cuesta asegurar el suministro?", "为什么稳定供电仍是难题？"),
                listOf("Weather makes power output fluctuate", "Solar panels only work in winter", "People dislike wind turbines", "Batteries are banned"), 0,
                rMt("天候によって発電量が大きく変動するため.", "بسبب تقلّب الإنتاج مع الطقس.", "La production varie selon la météo.", "Wetterbedingte Schwankungen.", "El clima hace variar la producción.", "发电量随天气大幅波动。")
            ),
            ComprehensionQuestion(
                rMt("What solution is proposed alongside better batteries?", "ما الحل المقترح بجانب تطوير البطاريات؟", "Quelle autre solution est proposée ?", "Welche Lösung wird noch genannt?", "¿Qué otra solución se propone?", "除升级蓄电池外还提出了什么举措？"),
                listOf("Integrating power grids", "Closing factories", "Building more coal plants", "Limiting home usage"), 0,
                rMt("送電網の統合 = integration of transmission grids.", "دمج شبكات نقل الكهرباء.", "Interconnexion des réseaux.", "Vernetzung der Stromnetze.", "Integración de redes.", "送電網の統合＝整合输电网络。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_006", title = "多文化共生の街づくり", jlptLevel = JlptLevel.N2,
        difficulty = "Advanced", topic = "Society", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("近年、地域の学校や職場で多様な言語や文化的背景を持つ住民が増加しています。", "近年[きんねん]、地域[ちいき]の学校[がっこう]や職場[しょくば]で多様[たよう]な言語[げんご]や文化的[ぶんかてき]背景[はいけい]を持[も]つ住民[じゅうみん]が増加[ぞうか]しています。",
                rMt("In recent years, residents of diverse languages and cultural backgrounds have grown in local schools and workplaces.", "تزايد السكان ذوو اللغات والخلفيات الثقافية المتنوعة في المدارس وأماكن العمل.", "Les résidents aux langues et cultures diverses augmentent dans les écoles et entreprises.", "In Schulen und Betrieben wächst die Zahl vielfältiger Bürger.", "Aumentan los vecinos de diversas lenguas y culturas.", "近年来，本地学校和职场中拥有多元语言文化背景的居民不断增加。")),
            ReadingSentence("自治体によっては、生活案内を多言語化するだけでなく、「やさしい日本語」での情報発信を徹底しています。", "自治体[じちたい]によっては、生活[せいかつ]案内[あんない]を多言語化[たげんごか]するだけでなく、「やさしい日本語[にほんご]」での情報[じょうほう]発信[はっしん]を徹底[てってい]しています。",
                rMt("Some municipalities not only translate living guides but also communicate thoroughly in 'Easy Japanese'.", "لا تكتفي بعض البلديات بترجمة الأدلة، بل تعمّم النشر باليابانية المبسطة.", "Certaines communes diffusent aussi des infos en « japonais facile ».", "Manche Kommunen setzen zudem auf „einfaches Japanisch“.", "Algunos municipios informan también en «japonés sencillo».", "部分地方政府不仅将生活指南多语种化，还积极推广用“简明日语”发布信息。")),
            ReadingSentence("互いに歩み寄る姿勢が、誰もが安心して暮らせる地域社会へとつながっていきます。", "互[たが]いに歩[あゆ]み寄[よ]る姿勢[しせい]が、誰[だれ]もが安心[あんしん]して暮[く]らせる地域[ちいき]社会[しゃかい]へとつながっていきます。",
                rMt("A mutual willingness to meet halfway builds a community where everyone can live with peace of mind.", "السعي المتبادل للتفاهم يبني مجتمعاً محلياً آمناً للجميع.", "L'écoute mutuelle bâtit une communauté sereine pour tous.", "Gegenseitiges Entgegenkommen schafft eine sichere Gemeinschaft.", "El acercamiento mutuo construye una comunidad segura.", "相互体谅的态度将打造出人人都可安心生活的社区。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("自治体", "じちたい", "municipality", "بلدية / إدارة محلية"),
            ReadingVocabToken("多言語化", "たげんごか", "multilingualization", "تعدّد اللغات"),
            ReadingVocabToken("歩み寄る", "あゆみよる", "to meet halfway / compromise", "يتقارب / يلتقي في منتصف الطريق")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What do some municipalities use besides multilingual translation?", "ماذا تستخدم بعض البلديات إضافة للترجمة؟", "Qu'utilisent aussi certaines communes ?", "Was nutzen Kommunen zusätzlich?", "¿Qué usan además algunos municipios?", "除多语种翻译外还采用什么方式？"),
                listOf("Easy Japanese (やさしい日本語)", "Classical poetry", "Paper-only posters", "English-only flyers"), 0,
                rMt("「やさしい日本語」での情報発信を徹底.", "تعميم النشر باليابانية المبسطة.", "Japonais facile.", "Einfaches Japanisch.", "Japonés sencillo.", "推广“简明日语”信息发布。")
            ),
            ComprehensionQuestion(
                rMt("What builds a community where everyone feels safe?", "ما الذي يبني مجتمعاً آمناً للجميع؟", "Qu'est-ce qui crée une communauté sûre ?", "Was schafft eine sichere Gemeinschaft?", "¿Qué construye una comunidad segura?", "什么能构建安心居住的社区？"),
                listOf("Strict isolation", "Mutual willingness to meet halfway", "Eliminating festivals", "Moving away"), 1,
                rMt("互いに歩み寄る姿勢.", "التقارب والتفاهم المتبادل.", "L'écoute mutuelle.", "Gegenseitiges Entgegenkommen.", "El acercamiento mutuo.", "相互体谅靠拢的态度。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_004", title = "デジタル時代の記憶と記録", jlptLevel = JlptLevel.N1,
        difficulty = "Expert", topic = "Technology", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("写真や文章が際限なくクラウドに蓄積される現代において、私たちはかつてない規模の記録を残せるようになった。", "写真[しゃしん]や文章[ぶんしょう]が際限[さいげん]なくクラウドに蓄積[ちくせき]される現代[げんだい]において、私[わたし]たちはかつてない規模[きぼ]の記録[きろく]を残[のこ]せるようになった。",
                rMt("In an age where photos and text accumulate endlessly in the cloud, we can preserve records on an unprecedented scale.", "في عصر تتكدس فيه الصور والنصوص بلا حدود في السحابة، أصبح حفظ السجلات ممكناً بنطاق غير مسبوق.", "À l'ère du cloud infini, nous conservons des archives sans précédent.", "Im Zeitalter der Cloud speichern wir Aufzeichnungen in nie gekanntem Maß.", "En la era de la nube, guardamos registros a escala inédita.", "在照片与文字无限储存在云端的时代，我们得以留下空前规模的记录。")),
            ReadingSentence("しかし、情報の氾濫に翻弄されれば、本当に残すべき文脈や記憶がかえって埋没しかねない。", "しかし、情報[じょうほう]の氾濫[はんらん]に翻弄[ほんろう]されれば、本当[ほんとう]に残[のこ]すべき文脈[ぶんみゃく]や記憶[きおく]がかえって埋没[まいぼつ]しかねない。",
                rMt("Yet if tossed about by information overload, the context and memories truly worth keeping risk being buried.", "لكن إن جرفتنا فيضانات المعلومات، فقد تُطمر السياقات والذكريات التي تستحق الحفظ فعلاً.", "Ballottés par la surinformation, le contexte essentiel risque de s'enfouir.", "Von Informationsflut überrollt, drohen wertvolle Erinnerungen unterzugehen.", "Si nos desborda la información, el contexto valioso corre riesgo de perderse.", "然而若被信息泛滥所摆布，真正值得留存的脉络与记忆反而可能被淹没。")),
            ReadingSentence("すべてを保存することと記憶を継承することとは同義ではなく、取捨選択の視点が不可欠である。", "すべてを保存[ほぞん]することと記憶[きおく]を継承[けいしょう]することとは同義[どうぎ]ではなく、取捨選択[しゅしゃせんたく]の視点[してん]が不可欠[ふかけつ]である。",
                rMt("Saving everything is not synonymous with inheriting memory; discerning selection is indispensable.", "ليس حفظ كل شيء مرادفاً لإرث الذاكرة، بل لا غنى عن حسن الانتقاء.", "Tout sauvegarder ne vaut pas transmission ; le tri sélectif est indispensable.", "Alles zu speichern ist nicht gleichbedeutend mit Erinnern; Auswahl ist unerlässlich.", "Guardar todo no equivale a preservar memoria; elegir es indispensable.", "保存一切并不等同于传承记忆，懂得取舍的眼光不可或缺。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("蓄積", "ちくせき", "accumulation", "تراكم"),
            ReadingVocabToken("埋没", "まいぼつ", "being buried / obscurity", "انطمار / اختفاء"),
            ReadingVocabToken("取捨選択", "しゅしゃせんたく", "selective curation", "الانتقاء والفرز")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What risk does information overload carry?", "ما الخطر الذي يحمله فيضان المعلومات؟", "Quel risque comporte la surinformation ?", "Welches Risiko birgt Informationsflut?", "¿Qué riesgo conlleva la sobreinformación?", "信息泛滥会带来什么风险？"),
                listOf("Burying truly meaningful context and memories", "Running out of keyboards", "Making cloud apps free", "Deleting old books"), 0,
                rMt("本当に残すべき文脈や記憶が埋没しかねない.", "طمر السياق والذكريات المهمة.", "Enfouissement du contexte essentiel.", "Untergang wichtiger Erinnerungen.", "Pérdida del contexto valioso.", "真正值得留存的脉络与记忆被淹没。")
            ),
            ComprehensionQuestion(
                rMt("What does the author say is indispensable?", "ما الذي يراه الكاتب لا غنى عنه؟", "Qu'est-ce qui est indispensable selon l'auteur ?", "Was ist laut Autor unerlässlich?", "¿Qué es indispensable?", "作者认为什么是不可或缺的？"),
                listOf("A discerning perspective to choose what to keep", "Saving every file twice", "Stopping digital photography", "Avoiding all clouds"), 0,
                rMt("取捨選択の視点が不可欠 = discerning selection is indispensable.", "منظور الانتقاء والفرز لا غنى عنه.", "Le tri sélectif est essentiel.", "Kritische Auswahl.", "Criterio para seleccionar.", "取舍选择的眼光不可或缺。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_003", title = "間（ま）の美学と日本の空間", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Native / Classical", topic = "Aesthetics", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("日本の建築や音楽、会話の随所に息づく「間」は、単なる空白や沈黙ではなく、余韻を宿す豊かな器である。", "日本[にほん]の建築[けんちく]や音楽[おんがく]、会話[かいわ]の随所[ずいしょ]に息[いき]づく「間[ま]」は、単[たん]なる空白[くうはく]や沈黙[ちんもく]ではなく、余韻[よいん]を宿[やど]す豊[ゆた]かな器[うつわ]である。",
                rMt("Ma, woven through Japanese architecture, music, and dialogue, is not mere emptiness or silence, but a rich vessel holding resonance.", "مفهوم «ما» في العمارة والموسيقى والحوار الياباني ليس فراغاً ولا صمتاً محضاً، بل وعاء غني يحتضن الصدى.", "Le « ma » n'est pas un simple vide ou silence, mais un écrin riche de résonance.", "„Ma“ ist keine bloße Leere oder Stille, sondern ein Raum voller Nachklang.", "El «ma» no es mero vacío ni silencio, sino un cauce rico de resonancia.", "贯穿于日本建筑、音乐与对话中的“间”，并非单纯的空白或沉默，而是蕴含余韵的丰盈容器。")),
            ReadingSentence("あえて描ききらないからこそ、受け手の想像力が喚起され、そこに一期一会の対話が生まれる。", "あえて描[えが]ききらないからこそ、受[う]け手[て]の想像力[そうぞうりょく]が喚起[かんき]され、そこに一期一会[いちごいちえ]の対話[たいわ]が生[う]まれる。",
                rMt("Precisely because everything is deliberately left unfinished, the audience's imagination awakens and a unique dialogue unfolds.", "ولأنه لا يُرسم بالكامل عمداً، يستيقظ خيال المتلقي ويولد حوار فريد لا يتكرر.", "C'est en laissant inachevé que l'imagination s'éveille.", "Gerade durch bewusste Auslassung erwacht die Vorstellungskraft.", "Justo al no contarlo todo, despierta la imaginación.", "正因为有意留白不画满，观者的想象力才被唤起，生出独一无二的对话。")),
            ReadingSentence("余白を恐れない感性こそ、情報過多の時代を静かに見直す鍵と言えるだろう。", "余白[よはく]を恐[おそ]れない感性[かんせい]こそ、情報過多[じょうほうかた]の時代[じだい]を静[しず]かに見直[みなお]す鍵[かぎ]と言[い]えるだろう。",
                rMt("A sensibility unafraid of white space may well be the key to quietly reassessing our age of excess information.", "الحساسية التي لا تخشى الفراغ قد تكون مفتاح إعادة تأمل عصر المعلومات المزدحم بهدوء.", "Ne pas craindre le vide est la clé pour repenser notre ère saturée d'infos.", "Keine Angst vor Leerraum zu haben, hilft unsere überreizte Zeit neu zu bedenken.", "No temer al espacio vacío ayuda a repensar esta era saturada.", "不畏惧留白的审美感性，或许正是静心审视这个信息过载时代的钥匙。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("余韻", "よいん", "lingering resonance", "صدى / أثر لطيف"),
            ReadingVocabToken("喚起", "かんき", "evocation / awakening", "إثارة / استنهاض"),
            ReadingVocabToken("余白", "よはく", "white space / margin", "مساحة بيضاء / فراغ")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How does the essay define ma (間)?", "كيف يعرّف المقال مفهوم (ما)؟", "Comment l'essai définit-il le ma ?", "Wie definiert der Essay „Ma“?", "¿Cómo define el ensayo «ma»?", "文章如何定义“间”？"),
                listOf("A rich vessel holding lingering resonance", "An architectural error", "A loud musical climax", "Total darkness"), 0,
                rMt("余韻を宿す豊かな器である.", "وعاء غني يحتضن الصدى.", "Un écrin riche de résonance.", "Ein Raum voller Nachklang.", "Un cauce rico de resonancia.", "蕴含余韵的丰盈容器。")
            ),
            ComprehensionQuestion(
                rMt("What modern benefit does valuing white space offer?", "ما الفائدة المعاصرة لتقدير المساحات الفارغة؟", "Quel avantage moderne offre le goût du vide ?", "Welchen Vorteil bietet Wertschätzung für Leerraum?", "¿Qué beneficio actual aporta el vacío?", "珍视留白对当下有什么意义？"),
                listOf("Helps quietly reassess an age of excess information", "Speeds up advertising", "Eliminates music", "Replaces language"), 0,
                rMt("情報過多の時代を静かに見直す鍵.", "مفتاح مراجعة عصر المعلومات المزدحم بهدوء.", "Repenser notre ère saturée.", "Unsere überreizte Zeit neu bedenken.", "Repensar la era saturada.", "静心审视信息过载时代的钥匙。")
            )
        )
    )
)
