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
    ),
    ReadingPassage(
        id = "r_n2_007", title = "少子高齢化と医療現場", jlptLevel = JlptLevel.N2,
        difficulty = "Advanced", topic = "Society · Medicine", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("日本の少子高齢化に伴い、医療や介護の需要が急速に拡大しています。", "日本[にほん]の少子高齢化[しょうしこうれいか]に伴[ともな]い、医療[いりょう]や介護[かいご]の需要[じゅよう]が急速[きゅうそく]に拡大[かくだい]しています。",
                rMt("Along with Japan's declining birthrate and aging population, demand for medical and nursing care is expanding rapidly.", "مع شيخوخة المجتمع وتراجع المواليد في اليابان يتوسع الطلب على الرعاية الطبية والتمريضية بسرعة.", "Avec le vieillissement démographique au Japon, la demande médicale et d'aide s'accroît vite.", "Mit dem demografischen Wandel wächst in Japan der Pflege- und Medizinbedarf rasch.", "Con el envejecimiento japonés crece rápido la demanda médica y de cuidados.", "随着日本少子老龄化，医疗与看护需求正在迅速扩大。")),
            ReadingSentence("一方で、深刻な人手不足が続いており、現場の医師や看護師の負担をどう軽減するかが課題です。", "一方[いっぽう]で、深刻[しんこく]な人手不足[ひとでぶそく]が続[つづ]いており、現場[げんば]の医師[いし]や看護師[かんごし]の負担[ふたん]をどう軽減[けいげん]するかが課題[かだい]です。",
                rMt("On the other hand, a serious labor shortage persists, making how to ease the burden on frontline doctors and nurses a major issue.", "من جهة أخرى يستمر نقص العمالة الحاد، مما يجعل تخفيف العبء عن الأطباء والممرضين تحدياً رئيسياً.", "Par ailleurs, la pénurie de personnel perdure et alège mal la charge des soignants.", "Zugleich herrscht Fachkräftemangel, sodass Entlastung für Ärzte und Pflegekräfte nötig ist.", "Por otro lado, falta personal y reducir la carga sanitaria es un reto.", "另一方面，严重的人手短缺仍在持续，如何减轻一线医护人员的负担成为课题。")),
            ReadingSentence("今後はオンライン診療の活用や業務の自動化を進め、持続可能な体制を築く必要があります。", "今後[こんご]はオンライン診療[しんりょう]の活用[かつよう]や業務[ぎょうむ]の自動化[じどうか]を進[すす]め、持続可能[じぞくかのう]な体制[たいせい]を築[きず]く必要[ひつよう]があります。",
                rMt("Going forward, it is necessary to advance telemedicine and task automation to build a sustainable system.", "مستقبلاً لا بد من تعزيز التطبيب عن بُعد وأتمتة المهام لبناء منظومة مستدامة.", "À l'avenir, la télémédecine et l'automatisation bâtiront un système durable.", "Künftig müssen Telemedizin und Automatisierung ein nachhaltiges System sichern.", "En adelante, telemedicina y automatización sostendrán el sistema.", "今后有必要推进远程医疗与业务自动化，建立可持续的医疗体系。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("少子高齢化", "しょうしこうれいか", "declining birthrate and aging population", "شيخوخة المجتمع وتراجع المواليد"),
            ReadingVocabToken("軽減", "けいげん", "reduction / alleviation", "تخفيف"),
            ReadingVocabToken("診療", "しんりょう", "medical examination / treatment", "فحص طبي وعلاج")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What challenge is affecting frontline doctors and nurses?", "ما التحدي الذي يواجه الأطباء والممرضين؟", "Quel défi touche les soignants ?", "Welches Problem belastet das Personal?", "¿Qué problema afecta al personal?", "什么问题正困扰着一线医护人员？"),
                listOf("A serious labor shortage", "Too many empty hospitals", "Declining medical demand", "Lack of smartphones"), 0,
                rMt("深刻な人手不足が続いており = serious labor shortage.", "استمرار نقص الأيدي العاملة الحاد.", "Pénurie grave de personnel.", "Anhaltender Fachkräftemangel.", "Grave falta de personal.", "持续的严重人手短缺。")
            ),
            ComprehensionQuestion(
                rMt("Which measures are suggested for sustainability?", "ما الإجراءات المقترحة لتحقيق الاستدامة؟", "Quelles mesures sont proposées ?", "Welche Maßnahmen werden genannt?", "¿Qué medidas se proponen?", "文中提出了哪些实现可持续的措施？"),
                listOf("Telemedicine and task automation", "Closing rural clinics", "Ending nursing schools", "Raising paper forms"), 0,
                rMt("オンライン診療の活用や業務の自動化.", "التطبيب عن بعد وأتمتة المهام.", "Télémédecine et automatisation.", "Telemedizin und Automatisierung.", "Telemedicina y automatización.", "远程医疗与业务自动化。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_008", title = "キャッシュレス決済の広がり", jlptLevel = JlptLevel.N2,
        difficulty = "Advanced", topic = "Economics · Finance", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("近年、スマートフォンやクレジットカードを使ったキャッシュレス決済が日常に定着しつつあります。", "近年[きんねん]、スマートフォンやクレジットカードを使[つか]ったキャッシュレス決済[けっさい]が日常[にちじょう]に定着[ていちゃく]しつつあります。",
                rMt("In recent years, cashless payments via smartphones and credit cards are becoming firmly established in daily life.", "في السنوات الأخيرة يترسّخ الدفع غير النقدي بالهواتف والبطاقات في الحياة اليومية.", "Le paiement sans numéraire par téléphone et carte s'ancre dans le quotidien.", "Bargeldloses Zahlen per Smartphone und Karte etabliert sich im Alltag.", "El pago sin efectivo se afianza en la vida diaria.", "近年来，使用智能手机和信用卡的无现金支付正逐渐融入日常生活。")),
            ReadingSentence("会計の時間が短縮されるだけでなく、支出の履歴が自動で記録されるため家計管理にも便利です。", "会計[かいけい]の時間[じかん]が短縮[たんしゅく]されるだけでなく、支出[ししゅつ]の履歴[りれき]が自動[じどう]で記録[きろく]されるため家計管理[かけいかんり]にも便利[べんり]です。",
                rMt("Not only does checkout time shrink, but automatic expense records also make household budgeting convenient.", "لا يقتصر الأمر على اختصار وقت الدفع، بل تُسجّل النفقات تلقائياً مما يسهّل إدارة الميزانية.", "Le passage en caisse est plus rapide et le suivi des dépenses facilite le budget.", "Nicht nur die Zahlzeit sinkt, automatische Protokolle erleichtern auch das Budget.", "Agiliza el pago y registra gastos para el presupuesto.", "不仅缩短了结账时间，消费记录还能自动保存，便于家庭记账。")),
            ReadingSentence("その反面、停電や通信障害が起きた際に利用できなくなる恐れがあるため、少額の現金を備えておく人が少なくありません。", "その反面[はんめん]、停電[ていでん]や通信障害[つうしんしょうがい]が起[お]きた際[さい]に利用[りよう]できなくなる恐[おそ]れがあるため、少額[しょうがく]の現金[げんきん]を備[そな]えておく人[ひと]が少[すく]なくありません。",
                rMt("On the flip side, since power outages or network failures could prevent use, quite a few people keep a small amount of cash handy.", "في المقابل ونظراً لاحتمال التعطل عند انقطاع الكهرباء أو الشبكة، يحتفظ كثيرون بمبلغ نقدي صغير.", "En revanche, pannes électriques ou réseau poussent à garder un peu d'espèces.", "Andererseits halten viele wegen möglicher Ausfälle etwas Bargeld bereit.", "En contrapartida, muchos llevan algo de efectivo ante fallos.", "另一方面，因担心停电或通信故障时无法使用，不少人都备着少量现金。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("決済", "けっさい", "payment settlement", "تسوية دفع"),
            ReadingVocabToken("定着", "ていちゃく", "taking root / becoming established", "ترسّخ / استقرار"),
            ReadingVocabToken("通信障害", "つうしんしょうがい", "network outage", "عطل في الاتصالات")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How does cashless payment help with budgeting?", "كيف يساعد الدفع غير النقدي في إدارة الميزانية؟", "Comment aide-t-il le budget ?", "Wie hilft es beim Budget?", "¿Cómo ayuda al presupuesto?", "无现金支付如何帮助家庭理财？"),
                listOf("It automatically records spending history", "It lowers every store price", "It stops inflation", "It gives free loans"), 0,
                rMt("支出の履歴が自動で記録されるため.", "تُسجّل سجل المصروفات تلقائياً.", "Historique des dépenses automatique.", "Automatische Ausgabenaufzeichnung.", "Registro automático de gastos.", "消费记录自动保存。")
            ),
            ComprehensionQuestion(
                rMt("Why do many people still carry some cash?", "لماذا لا يزال الكثيرون يحتفظون بقدر من النقود؟", "Pourquoi garder un peu d'espèces ?", "Warum behalten viele Bargeld?", "¿Por qué llevan aún efectivo?", "为什么许多人仍会随身带点现金？"),
                listOf("Power or network outages could disable cashless apps", "Cash is lighter than cards", "Coins never drop", "Cashless is banned indoors"), 0,
                rMt("停電や通信障害が起きた際に利用できなくなる恐れ.", "خشية التعطل عند انقطاع الكهرباء أو الشبكة.", "Risque de panne de courant ou réseau.", "Mögliche Strom- oder Netzausfälle.", "Posibles cortes o fallos de red.", "担心停电或网络故障时无法使用。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_009", title = "防災訓練と地域の連携", jlptLevel = JlptLevel.N2,
        difficulty = "Advanced", topic = "Safety · Community", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("地震や台風などの自然災害が多い日本では、日頃からの備えが欠かせません。", "地震[じしん]や台風[たいふう]などの自然災害[しぜんさいがい]が多[おお]い日本[にほん]では、日頃[ひごろ]からの備[そな]えが欠[か]かせません。",
                rMt("In Japan, where natural disasters like earthquakes and typhoons are frequent, everyday preparedness is indispensable.", "في اليابان الكثيرة الكوارث الطبيعية كالزلازل والأعاصير، لا غنى عن الاستعداد اليومي.", "Au Japon, exposé aux séismes et typhons, la préparation quotidienne est vitale.", "In Japan mit häufigen Naturkatastrophen ist Alltagsvorsorge unverzichtbar.", "En Japón, con frecuentes desastres, prevenir cada día es vital.", "在地震与台风频发的日本，平时的防灾准备不可或缺。")),
            ReadingSentence("避難所では食料や水の確保のみならず、高齢者や外国人住民への情報伝達も重要視されています。", "避難所[ひなんじょ]では食料[しょくりょう]や水[みず]の確保[かくほ]のみならず、高齢者[こうれいしゃ]や外国人住民[がいこくじんじゅうみん]への情報伝達[じょうほうでんたつ]も重要視[じゅうようし]されています。",
                rMt("At evacuation shelters, not only securing food and water but also conveying information to seniors and foreign residents is emphasized.", "في مراكز الإيواء لا يُركّز على الماء والغذاء فحسب، بل على إيصال المعلومات للمسنين والأجانب أيضاً.", "Aux abris, informer les aînés et étrangers compte autant que l'eau et les vivres.", "In Notunterkünften zählt neben Vorräten auch die Information älterer und ausländischer Bürger.", "En refugios importa tanto informar a mayores y extranjeros como el agua.", "避难所不仅重视保障食品和饮水，也重视向老年人及外籍居民传达信息。")),
            ReadingSentence("定期的な訓練を通じて近所同士が顔を合わせておくことが、いざという時の迅速な助け合いにつながります。", "定期的[ていきてき]な訓練[くんれん]を通[つう]じて近所同士[きんじょどうし]が顔[かお]を合[あ]わせておくことが、いざという時[とき]の迅速[じんそく]な助[たす]け合[あ]いにつながります。",
                rMt("Meeting neighbors during regular drills leads directly to swift mutual help when an emergency actually strikes.", "التعارف بين الجيران عبر التدريبات الدورية يؤدي إلى تعاون سريع وقت الأزمات.", "Se rencontrer lors des exercices facilite l'entraide le jour venu.", "Regelmäßige Übungen stärken die Nachbarschaftshilfe im Ernstfall.", "Conocerse en simulacros agiliza la ayuda mutua real.", "通过定期演练让邻里互相熟识，能在关键时刻实现迅速互助。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("避難所", "ひなんじょ", "evacuation shelter", "مركز إيواء"),
            ReadingVocabToken("情報伝達", "じょうほうでんたつ", "information sharing", "نقل المعلومات"),
            ReadingVocabToken("迅速", "じんそく", "swift / prompt", "سريع / فوري")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Besides food and water, what is emphasized at shelters?", "ما الذي يُؤكَّد عليه في الملاجئ بجانب الغذاء والماء؟", "Qu'est-ce qui compte aussi aux abris ?", "Was ist neben Vorräten wichtig?", "¿Qué más se prioriza en refugios?", "避难所除水和食物外还重视什么？"),
                listOf("Sharing info with elderly and foreign residents", "Hosting movie nights", "Selling souvenirs", "Expanding parking lots"), 0,
                rMt("高齢者や外国人住民への情報伝達.", "إيصال المعلومات للمسنين والمقيمين الأجانب.", "Informer aînés et étrangers.", "Information Älterer und Ausländer.", "Informar a mayores y extranjeros.", "向老年人和外籍居民传达信息。")
            ),
            ComprehensionQuestion(
                rMt("What benefit do regular neighborhood drills bring?", "ما فائدة التدريبات الدورية بين الجيران؟", "Quel bienfait apportent les exercices ?", "Was bringen regelmäßige Übungen?", "¿Qué aportan los simulacros?", "定期演练带来什么好处？"),
                listOf("Swift mutual help in real emergencies", "Lower electricity bills", "Longer holidays", "Fewer weather reports"), 0,
                rMt("いざという時の迅速な助け合いにつながる.", "تعاون سريع وقت الطوارئ.", "Entraide rapide en crise.", "Schnelle Hilfe im Ernstfall.", "Ayuda rápida en emergencias.", "紧急时刻实现迅速互助。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_010", title = "人工知能と翻訳の未来", jlptLevel = JlptLevel.N2,
        difficulty = "Advanced", topic = "Technology · AI", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("人工知能の発達を踏まえ、機械翻訳の精度はここ数年で飛躍的に向上しました。", "人工知能[じんこうちのう]の発達[はったつ]を踏[ふ]まえ、機械翻訳[きかいほんやく]の精度[せいど]はここ数年[すうねん]で飛躍的[ひやくてき]に向上[こうじょう]しました。",
                rMt("With advances in artificial intelligence, machine translation accuracy has surged dramatically in recent years.", "مع تطور الذكاء الاصطناعي قفزت دقة الترجمة الآلية قفزة هائلة خلال السنوات الأخيرة.", "Grâce aux progrès de l'IA, la traduction automatique a fait un bond remarquable.", "Durch KI-Fortschritte ist die Präzision maschineller Übersetzung stark gestiegen.", "Con el avance de la IA, la traducción automática mejoró muchísimo.", "随着人工智能的发展，机器翻译的精准度在近几年实现了飞跃式提升。")),
            ReadingSentence("しかし、言葉の背後にある皮肉や文化的ニュアンスを正確に汲み取ることは、依然として難しい面があります。", "しかし、言葉[ことば]の背後[はいご]にある皮肉[ひにく]や文化的[ぶんかてき]ニュアンスを正確[せいかく]に汲[く]み取[と]ることは、依然[いぜん]として難[むずか]しい面[めん]があります。",
                rMt("However, accurately grasping irony and cultural nuance behind words still remains challenging.", "ومع ذلك يظل فهم السخرية والدلالات الثقافية الدقيقة خلف الكلمات أمراً صعباً.", "Saisir l'ironie et les nuances culturelles reste pourtant délicat.", "Ironie und kulturelle Nuancen genau zu erfassen bleibt jedoch schwer.", "Captar ironía y matices culturales sigue siendo difícil.", "然而，准确捕捉文字背后的反讽与文化细微差别仍然存在难点。")),
            ReadingSentence("そのため、言語を学ぶ意義が失われるどころか、機械を使いこなしつつ異文化を理解する力が一層求められています。", "そのため、言語[げんご]を学[まな]ぶ意義[いぎ]が失[うしな]われるどころか、機械[きかい]を使[つか]いこなしつつ異文化[いぶんか]を理解[りかい]する力[ちから]が一層[いっそう]求[もと]められています。",
                rMt("Therefore, far from losing meaning, learning languages demands even greater skill in mastering tools while understanding other cultures.", "لذا لا تفقد دراسة اللغات قيمتها، بل تتزايد الحاجة لإتقان الأدوات مع فهم الثقافات الأخرى.", "Loin de perdre son sens, apprendre les langues exige plus d'intelligence culturelle.", "Statt an Sinn zu verlieren, gewinnt kulturelles Sprachverständnis weiter an Wert.", "Lejos de perder sentido, exige comprender otras culturas.", "因此，学习语言的意义不仅没有消失，反而更需要能驾驭工具并理解异文化的能力。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("飛躍的", "ひやくてき", "dramatic / by leaps and bounds", "بشكل هائل متسارع"),
            ReadingVocabToken("汲み取る", "くみとる", "to grasp / read between lines", "يستشفّ / يلتقط المعنى"),
            ReadingVocabToken("一層", "いっそう", "even more / further", "أكثر فأكثر")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What remains difficult for machine translation?", "ما الذي لا يزال صعباً على الترجمة الآلية؟", "Qu'est-ce qui reste difficile ?", "Was bleibt für Maschinen schwer?", "¿Qué sigue costando a la traducción automática?", "机器翻译目前仍难做到什么？"),
                listOf("Irony and cultural nuance", "Counting characters", "Saving text files", "Displaying fonts"), 0,
                rMt("皮肉や文化的ニュアンスを正確に汲み取ることは難しい.", "استيعاب السخرية والدلالات الثقافية.", "Saisir l'ironie et les nuances.", "Ironie und kulturelle Nuancen.", "Ironía y matices culturales.", "准确理解反讽和文化细微差别。")
            ),
            ComprehensionQuestion(
                rMt("What does the author conclude about learning languages?", "ماذا يستنتج الكاتب بشأن تعلّم اللغات؟", "Que conclut l'auteur sur les langues ?", "Was folgert der Autor?", "¿Qué concluye sobre aprender idiomas?", "作者对学习语言得出什么结论？"),
                listOf("It is needed even more alongside tools", "It is completely obsolete", "It should be banned", "It replaces cultural travel"), 0,
                rMt("機械を使いこなしつつ異文化を理解する力が一層求められている.", "الحاجة لفهم الثقافات تتعاظم أكثر.", "L'importance augmente encore.", "Es wird noch wichtiger.", "Se necesita aún más.", "学习与跨文化理解反而更加重要。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_011", title = "伝統建築と耐震技術", jlptLevel = JlptLevel.N2,
        difficulty = "Advanced", topic = "Architecture · Culture", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("日本の古い五重塔が度重なる大地震に耐えてきた背景には、独自の木造構造があります。", "日本[にほん]の古[ふる]い五重塔[ごじゅうのとう]が度重[たびかさ]なる大地震[おおじしん]に耐[た]えてきた背景[はいけい]には、独自[どくじ]の木造構造[もくぞうこうぞう]があります。",
                rMt("Behind the ability of Japan's ancient five-story pagodas to endure repeated quakes lies a unique wooden structure.", "يكمن وراء صمود المعابد الخشبية القديمة ذات الطوابق الخمسة أمام الزلازل هيكل خشبي فريد.", "La résistance des pagodes anciennes aux séismes tient à leur structure bois unique.", "Hinter der Erdbebenfestigkeit alter Pagoden steckt eine einzigartige Holzbauweise.", "La resistencia de las pagodas antiguas se debe a su estructura de madera.", "日本古老五重塔能够经受住多次大地震的背后，是其独特的木造结构。")),
            ReadingSentence("釘を使わず木同士を組み上げる技法により、揺れを柔軟に逃がして倒壊を防ぐのです。", "釘[くぎ]を使[つか]わず木[き]同士[どうし]を組[く]み上[あ]げる技法[ぎほう]により、揺[ゆ]れを柔軟[じゅうなん]に逃[に]がして倒壊[とうかい]を防[ふせ]ぐのです。",
                rMt("Through nail-free joinery that interlocks timbers, shaking is flexibly dispersed to prevent collapse.", "وبفضل تقنية تعشيق الخشب دون مسامير تتبدد الاهتزازات بمرونة لمنع الانهيار.", "L'assemblage sans clou absorbe souplement les secousses.", "Nagelfreie Holzverbindungen leiten Erschütterungen flexibel ab.", "El ensamble sin clavos disipa los temblores.", "依靠不用钉子、木材相互榫卯咬合的技法，灵活卸去摇晃防止倒塌。")),
            ReadingSentence("現代の高層ビルにも、この「しなる」発想を踏まえた制震技術が応用されています。", "現代[げんだい]の高層[こうそう]ビルにも、この「しなる」発想[はっそう]を踏[ふ]まえた制震技術[せいしんぎじゅつ]が応用[おうよう]されています。",
                rMt("Even modern skyscrapers apply vibration-control technology inspired by this flexible 'bending' concept.", "وتُطبَّق هذه الفكرة المرنة اليوم في ناطحات السحاب الحديثة عبر تقنيات امتصاص الهزات.", "Les gratte-ciel modernes réutilisent cette souplesse antisismique.", "Auch moderne Hochhäuser nutzen dieses flexible Dämpfungsprinzip.", "Los rascacielos modernos aplican esta flexibilidad sísmica.", "现代高层建筑中也应用了借鉴这种“柔性缓冲”理念的减震技术。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("倒壊", "とうかい", "collapse (building)", "انهيار مبنى"),
            ReadingVocabToken("技法", "ぎほう", "technique / craft method", "تقنية / أسلوب"),
            ReadingVocabToken("制震", "せいしん", "vibration damping / control", "امتصاص الهزات")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How do traditional pagodas handle earthquake shaking?", "كيف تتعامل المعابد التقليدية مع هزات الزلازل؟", "Comment les pagodes résistent-elles ?", "Wie widerstehen Pagoden Beben?", "¿Cómo resisten las pagodas?", "传统五重塔如何应对地震摇晃？"),
                listOf("Nail-free wooden joinery disperses shaking flexibly", "Heavy concrete walls block motion", "Steel cables pull from above", "They float on water"), 0,
                rMt("釘を使わず木同士を組み上げ揺れを柔軟に逃がす.", "تعشيق الخشب دون مسامير يبدد الاهتزاز.", "Assemblage sans clou absorbant les secousses.", "Nagelfreie Verbindungen federn Stöße ab.", "Ensamble sin clavos absorbe temblores.", "不用钉子的榫卯结构灵活卸震。")
            ),
            ComprehensionQuestion(
                rMt("Where is this traditional concept applied today?", "أين يُطبّق هذا المفهوم التقليدي اليوم؟", "Où s'applique ce concept aujourd'hui ?", "Wo wird das Konzept heute genutzt?", "¿Dónde se aplica hoy esta idea?", "如今这一传统理念应用于何处？"),
                listOf("Modern skyscraper damping technology", "Subway ticket machines", "Garden fountains", "Wooden spoons"), 0,
                rMt("現代の高層ビルの制震技術に応用されている.", "تقنيات امتصاص الهزات في ناطحات السحاب.", "Systèmes antisismiques des gratte-ciel.", "Moderne Hochhaus-Dämpfung.", "Rascacielos modernos.", "现代高层建筑的减震技术。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_012", title = "観光公害と持続可能な旅", jlptLevel = JlptLevel.N2,
        difficulty = "Advanced", topic = "Travel · Environment", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("人気観光地で観光客が集中し、渋滞やごみの散乱が住民生活を圧迫する「観光公害」が話題になっています。", "人気観光地[にんきかんこうち]で観光客[かんこうきゃく]が集中[しゅうちゅう]し、渋滞[じゅうたい]やごみの散乱[さんらん]が住民生活[じゅうみんせいかつ]を圧迫[あっぱく]する「観光公害[かんこうこうがい]」が話題[わだい]になっています。",
                rMt("Overtourism—where crowds concentrate in popular spots, causing jams and litter that burden locals—is drawing widespread attention.", "تحظى ظاهرة «الاكتظاظ السياحي» باهتمام واسع إذ يضغط الزحام والنفايات على حياة السكان المحليين.", "Le surtourisme, saturant les lieux célèbres d'embouteillages et de déchets, préoccupe.", "Übertourismus mit Stau und Müll belastet Einheimische spürbar.", "El sobreturismo satura destinos y afecta a los vecinos.", "热门景点游客过度集中，堵车与垃圾乱扔压迫居民生活的“旅游公害”引发热议。")),
            ReadingSentence("対策として、訪問先の分散を促すPRや、予約制の導入に踏み切る自治体も増えてきました。", "対策[たいさく]として、訪問先[ほうもんさき]の分散[ぶんさん]を促[うなが]すPRや、予約制[よやくせい]の導入[どうにゅう]に踏[ふ]み切[き]る自治体[じちたい]も増[ふ]えてきました。",
                rMt("As countermeasures, more municipalities are promoting dispersed destinations and moving boldly to reservation systems.", "وكحل، يتزايد عدد البلديات التي تروّج لتنويع الوجهات وتفرض نظام الحجز المسبق.", "Des communes incitent à diversifier les visites et adoptent la réservation.", "Kommunen lenken Besucherströme um und führen Buchungspflichten ein.", "Municipios fomentan repartir visitas y usar reservas.", "作为对策，越来越多地方政府推广分散客流并果断引入预约制。")),
            ReadingSentence("旅行者も地域文化に敬意を払い、マナーを守って楽しむ姿勢が求められています。", "旅行者[りょこうしゃ]も地域文化[ちいきぶんか]に敬意[けいい]を払[はら]い、マナーを守[まも]って楽[たの]しむ姿勢[しせい]が求[もと]められています。",
                rMt("Travelers too are expected to respect local culture and enjoy their trips with good manners.", "ويُنتظر من المسافرين احترام الثقافة المحلية والالتزام بالآداب العامة.", "Les voyageurs doivent respecter la culture locale et les usages.", "Auch Reisende sollen lokale Kultur achten und Rücksicht nehmen.", "Los viajeros deben respetar la cultura y las normas.", "游客自身也被要求尊重当地文化，遵守礼仪文明游玩。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("圧迫", "あっぱく", "pressure / strain", "ضغط / إثقال"),
            ReadingVocabToken("踏み切る", "ふみきる", "to take a bold step", "يُقدِم بحزم على"),
            ReadingVocabToken("敬意を払う", "けいいをはらう", "to pay respect", "يُبدي احتراماً")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What problem is caused by overtourism in the text?", "ما المشكلة التي يسببها الاكتظاظ السياحي؟", "Quel problème crée le surtourisme ?", "Was verursacht Übertourismus?", "¿Qué causa el sobreturismo?", "文中提到的旅游公害引发什么问题？"),
                listOf("Traffic jams and litter burdening locals", "Closed airports worldwide", "Too few hotels in deserts", "Cold weather"), 0,
                rMt("渋滞やごみの散乱が住民生活を圧迫する.", "الزحام وتناثر النفايات يضغطان على السكان.", "Embouteillages et déchets gênent les habitants.", "Stau und Müll belasten Bewohner.", "Tráfico y basura afectan a vecinos.", "拥堵与垃圾压迫当地居民生活。")
            ),
            ComprehensionQuestion(
                rMt("Which policy are some municipalities adopting?", "ما السياسة التي تتبعها بعض البلديات؟", "Quelle mesure adoptent les communes ?", "Was führen Kommunen ein?", "¿Qué aplican los municipios?", "部分地方政府正在采取什么对策？"),
                listOf("Promoting dispersed visits and reservation systems", "Banning all photography", "Raising free buses", "Stopping map sales"), 0,
                rMt("訪問先の分散と予約制の導入.", "توزيع الوجهات واعتماد نظام الحجز.", "Diversification et réservations.", "Besucherverteilung und Reservierung.", "Dispersión y reservas.", "分散客流与引入预约制。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_013", title = "睡眠の質と仕事効率", jlptLevel = JlptLevel.N2,
        difficulty = "Advanced", topic = "Health · Psychology", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("集中力を保つ上では、睡眠の長さだけでなく「質」の高さが決定的な役割を果たします。", "集中力[しゅうちゅうりょく]を保[たも]つ上[うえ]では、睡眠[すいみん]の長[なが]さだけでなく「質[しつ]」の高[たか]さが決定的[けっていてき]な役割[やくわり]を果[は]たします。",
                rMt("In maintaining focus, not only the length of sleep but also its quality plays a decisive role.", "للحفاظ على التركيز تؤدي جودة النوم دوراً حاسماً لا مدته فقط.", "Pour rester concentré, la qualité du sommeil compte autant que sa durée.", "Für Konzentration ist neben der Schlafdauer die Qualität entscheidend.", "Para concentrarse importa tanto la calidad como la duración del sueño.", "要保持专注力，不仅睡眠时长重要，睡眠“质量”同样起决定性作用。")),
            ReadingSentence("就寝前にスマートフォンを長時間眺めると、脳が覚醒しやすくなり深い眠りが妨げられます。", "就寝前[しゅうしんまえ]にスマートフォンを長時間[ちょうじかん]眺[なが]めると、脳[のう]が覚醒[かくせい]しやすくなり深[ふか]い眠[ねむ]りが妨[さまた]げられます。",
                rMt("Staring at a smartphone long before bedtime keeps the brain aroused and hinders deep sleep.", "النظر الطويل إلى الهاتف قبل النوم يُنشّط الدماغ ويعيق النوم العميق.", "Regarder son écran longtemps avant de dormir nuit au sommeil profond.", "Langes Smartphone-Schauen vor dem Schlafen stört den Tiefschlaf.", "Mirar el móvil antes de dormir dificulta el sueño profundo.", "睡前长时间看智能手机会让大脑容易处于兴奋状态，妨碍深度睡眠。")),
            ReadingSentence("起床時刻を一定にし、朝に日光を浴びる習慣をつければ、体内時計が整いやすくなります。", "起床時刻[きしょうじこく]を一定[いってい]にし、朝[あさ]に日光[にっこう]を浴[あ]びる習慣[しゅうかん]をつければ、体内時計[たいないどけい]が整[ととの]いやすくなります。",
                rMt("Keeping a regular wake-up time and getting morning sunlight helps reset and steady your internal body clock.", "تثبيت موعد الاستيقاظ والتعرض لضوء الشمس صباحاً ينظّم الساعة البيولوجية.", "Se lever à heure fixe et voir le soleil règle l'horloge biologique.", "Feste Aufstehzeiten und Morgenlicht regulieren die innere Uhr.", "Despertar a hora fija y tomar sol regula el reloj biológico.", "固定起床时间并养成早晨晒太阳的习惯，有助于调节生物钟。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("覚醒", "かくせい", "arousal / wakefulness", "يقظة / تنبّه"),
            ReadingVocabToken("妨げる", "さまたげる", "to hinder / obstruct", "يعيق / يمنع"),
            ReadingVocabToken("体内時計", "たいないどけい", "biological clock", "الساعة البيولوجية")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What happens when you stare at a smartphone before sleep?", "ماذا يحدث عند النظر للهاتف طويلاً قبل النوم؟", "Quel est l'effet de l'écran avant de dormir ?", "Was bewirkt das Handy vor dem Schlaf?", "¿Qué causa el móvil antes de dormir?", "睡前长时间看手机会产生什么后果？"),
                listOf("The brain wakes up and deep sleep is hindered", "Memory doubles immediately", "Morning comes sooner", "Stress disappears"), 0,
                rMt("脳が覚醒しやすくなり深い眠りが妨げられる.", "ينشّط الدماغ ويعيق النوم العميق.", "Éveille le cerveau et freine le sommeil profond.", "Gehirn wird wach, Tiefschlaf gestört.", "Activa el cerebro e impide dormir bien.", "大脑兴奋并妨碍深度睡眠。")
            ),
            ComprehensionQuestion(
                rMt("What habit helps regulate the body clock?", "أي عادة تساعد في ضبط الساعة البيولوجية؟", "Quelle habitude règle l'horloge interne ?", "Was reguliert die innere Uhr?", "¿Qué regula el reloj biológico?", "什么习惯有助于调节生物钟？"),
                listOf("Waking at a fixed time and getting morning sunlight", "Drinking coffee at midnight", "Skipping breakfast", "Sleeping all afternoon"), 0,
                rMt("起床時刻を一定にし朝に日光を浴びる.", "الاستيقاظ في وقت ثابت والتعرض للشمس صباحاً.", "Heure fixe et lumière matinale.", "Feste Zeit und Morgenlicht.", "Hora fija y sol matutino.", "固定起床时间并晒早晨阳光。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_014", title = "都市農業と地産地消", jlptLevel = JlptLevel.N2,
        difficulty = "Advanced", topic = "Agriculture · Food", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("ビルの屋上や空き地を利用して野菜を育てる「都市農業」が各地で注目されています。", "ビルの屋上[おくじょう]や空[あ]き地[ち]を利用[りよう]して野菜[やさい]を育[そだ]てる「都市農業[としのうぎょう]」が各地[かくち]で注目[ちゅうもく]されています。",
                rMt("Urban farming—growing vegetables on rooftops and vacant lots—is attracting attention across regions.", "تحظى «الزراعة الحضرية» على أسطح المباني والأراضي الفارغة باهتمام متزايد.", "L'agriculture urbaine sur les toits attire l'attention partout.", "Urbane Landwirtschaft auf Dächern und Brachen gewinnt an Interesse.", "La agricultura urbana en azoteas gana atención.", "利用大楼屋顶和空地种植蔬菜的“都市农业”在各地备受关注。")),
            ReadingSentence("輸送距離を短縮できるため、新鮮な食材が届くだけでなく二酸化炭素の排出削減にも役立ちます。", "輸送距離[ゆそうきょり]を短縮[たんしゅく]できるため、新鮮[しんせん]な食材[しょくざい]が届[とど]くだけでなく二酸化炭素[にさんかたんそ]の排出削減[はいしゅつさくげん]にも役立[やくだ]ちます。",
                rMt("Because transport distance shrinks, it not only delivers fresher produce but also helps cut carbon dioxide emissions.", "اختصار مسافة النقل يوفّر خضاراً طازجة ويسهم في خفض انبعاثات الكربون.", "Réduire le transport offre des produits frais et limite le CO2.", "Kurze Wege bringen frische Ware und senken CO2-Emissionen.", "Menor transporte trae frescura y reduce CO2.", "由于缩短了运输距离，不仅能提供新鲜食材，也有助于减少二氧化碳排放。")),
            ReadingSentence("さらに、地域の子どもたちが収穫を体験する場としても、教育的な価値が見直されています。", "さらに、地域[ちいき]の子[こ]どもたちが収穫[しゅうかく]を体験[たいけん]する場[ば]としても、教育的[きょういくてき]な価値[かち]が見直[みなお]されています。",
                rMt("Furthermore, its educational value as a place where local children experience harvesting is being rediscovered.", "كما يُعاد تقدير قيمتها التعليمية بوصفها مكاناً يجرّب فيه الأطفال الحصاد.", "Sa valeur éducative pour faire récolter les enfants est aussi reconnue.", "Zudem wächst ihr Bildungswert durch Ernteerlebnisse für Kinder.", "También se valora para que niños vivan la cosecha.", "此外，作为本地儿童体验采摘的场所，其教育价值也受到重新重视。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("短縮", "たんしゅく", "shortening / reduction", "تقصير / اختصار"),
            ReadingVocabToken("排出削減", "はいしゅつさくげん", "emissions reduction", "خفض الانبعاثات"),
            ReadingVocabToken("収穫", "しゅうかく", "harvest", "حصاد")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What environmental benefit does urban farming provide?", "ما الفائدة البيئية للزراعة الحضرية؟", "Quel avantage écologique offre-t-elle ?", "Welchen Umweltnutzen bietet sie?", "¿Qué beneficio ambiental ofrece?", "都市农业带来什么环保益处？"),
                listOf("Lower CO2 emissions from shorter transport", "More highway traffic", "Larger concrete lots", "More plastic bags"), 0,
                rMt("輸送距離短縮で二酸化炭素の排出削減に役立つ.", "خفض انبعاثات الكربون بفضل تقليص النقل.", "Moins de CO2 grâce aux circuits courts.", "Weniger CO2 durch kurze Wege.", "Menos CO2 por transporte corto.", "缩短运输距离从而减少二氧化碳排放。")
            ),
            ComprehensionQuestion(
                rMt("Why is urban farming valued educationally?", "لماذا تُقدَّر الزراعة الحضرية تعليمياً؟", "Pourquoi a-t-elle une valeur éducative ?", "Warum ist sie pädagogisch wertvoll?", "¿Por qué tiene valor educativo?", "都市农业的教育价值体现在哪里？"),
                listOf("Children can experience harvesting firsthand", "It replaces mathematics exams", "It teaches airplane piloting", "It removes weekends"), 0,
                rMt("子どもたちが収穫を体験する場として.", "يتيح للأطفال تجربة الحصاد مباشرة.", "Les enfants découvrent la récolte.", "Kinder erleben die Ernte direkt.", "Niños experimentan la cosecha.", "为孩子提供亲身体验收获的场所。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_015", title = "電子書籍と紙の本", jlptLevel = JlptLevel.N2,
        difficulty = "Advanced", topic = "Culture · Media", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("通勤や通学の合間に何百冊もの本を持ち歩ける電子書籍は、今や欠かせない存在になりました。", "通勤[つうきん]や通学[つうがく]の合間[あいま]に何百冊[なんびゃくさつ]もの本[ほん]を持[も]ち歩[ある]ける電子書籍[でんししょせき]は、今[いま]や欠[か]かせない存在[そんざい]になりました。",
                rMt("E-books—letting you carry hundreds of titles during commutes—have become indispensable.", "أصبحت الكتب الإلكترونية التي تتيح حمل مئات الكتب أثناء التنقل عنصراً لا غنى عنه.", "Les livres numériques, offrant des centaines d'ouvrages en trajet, sont devenus essentiels.", "E-Books mit Hunderten Titeln für unterwegs sind kaum mehr wegzudenken.", "Los libros digitales son ya indispensables para viajar.", "可在通勤途中随身携带数百本书的电子书，如今已不可或缺。")),
            ReadingSentence("文字の拡大や検索が容易で、限られたスペースでも整理しやすい点が支持されています。", "文字[もじ]の拡大[かくだい]や検索[けんさく]が容易[ようい]で、限[かぎ]られたスペースでも整理[せいり]しやすい点[てん]が支持[しじ]されています。",
                rMt("Easy text resizing, searching, and space-saving organization win strong support.", "تحظى بإقبال كبير لسهولة تكبير الخط والبحث وتنظيم المكتبة في مساحة ضيقة.", "Le zoom, la recherche et le gain de place séduisent les lecteurs.", "Schriftgröße, Suche und Platzersparnis überzeugen viele.", "Zoom, búsqueda y ahorro de espacio gustan mucho.", "便于放大文字、检索及节省空间的特点广受青睐。")),
            ReadingSentence("それでも、ページをめくる手触りや集中しやすさから、あえて紙の本を選ぶ読者も根強く残っています。", "それでも、ページをめくる手触[てざわ]りや集中[しゅうちゅう]しやすさから、あえて紙[かみ]の本[ほん]を選[えら]ぶ読者[どくしゃ]も根強[ねづよ]く残[のこ]っています。",
                rMt("Even so, readers who deliberately choose paper books for the feel of turning pages and deeper focus remain deeply loyal.", "ومع ذلك لا يزال هناك قرّاء أوفياء للكتاب الورقي لمتعة تقليب الصفحات وسهولة التركيز.", "Pourtant, le toucher du papier et la concentration gardent des fidèles.", "Dennoch bleiben viele Leser dem Papierbuch wegen Haptik und Fokus treu.", "Aun así, muchos eligen papel por tacto y concentración.", "尽管如此，因为翻页触感与更易专注，刻意选择纸质书的读者依然大有人在。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("容易", "ようい", "easy / simple", "سهل / يسير"),
            ReadingVocabToken("手触り", "てざわり", "tactile feel / texture", "ملمس"),
            ReadingVocabToken("根強い", "ねづよい", "deep-rooted / persistent", "راسخ / متجذّر")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Which strength of e-books is mentioned?", "ما الميزة المذكورة للكتب الإلكترونية؟", "Quel atout du numérique est cité ?", "Welcher Vorteil von E-Books wird genannt?", "¿Qué ventaja digital se cita?", "文中提到电子书的哪项优点？"),
                listOf("Easy font resizing, search, and storage", "Scent of fresh ink", "Heavy paper cover", "Never needs charging"), 0,
                rMt("文字の拡大や検索が容易で整理しやすい.", "سهولة التكبير والبحث والتنظيم.", "Zoom, recherche et rangement faciles.", "Zoom, Suche und einfache Ordnung.", "Zoom, búsqueda y fácil orden.", "放大字体、搜索与整理都很方便。")
            ),
            ComprehensionQuestion(
                rMt("Why do some readers still deliberately choose paper?", "لماذا يختار البعض الكتاب الورقي عمداً؟", "Pourquoi préférer encore le papier ?", "Warum wählen manche weiter Papier?", "¿Por qué siguen prefiriendo papel?", "为什么仍有读者刻意选择纸质书？"),
                listOf("Tactile page turning and easier focus", "Smaller font size", "Heavier backpacks", "Harder searching"), 0,
                rMt("ページをめくる手触りや集中しやすさ.", "ملمس الصفحات وسهولة التركيز.", "Toucher des pages et concentration.", "Haptik und bessere Konzentration.", "Tacto y concentración.", "翻页触感以及更容易集中注意力。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_016", title = "ボランティア活動と学び", jlptLevel = JlptLevel.N2,
        difficulty = "Advanced", topic = "Education · Society", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("地域の清掃や学習支援などのボランティア活動に参加する学生が年々増えています。", "地域[ちいき]の清掃[せいそう]や学習支援[がくしゅうしえん]などのボランティア活動[かつどう]に参加[さんか]する学生[がくせい]が年々[ねんねん]増[ふ]えています。",
                rMt("Students joining volunteer activities like local cleanups and study support increase year by year.", "يزداد سنوياً عدد الطلاب المشاركين في العمل التطوعي كالتنظيف ودعم الدراسة.", "Les étudiants engagés dans le bénévolat augmentent chaque année.", "Immer mehr Studierende engagieren sich im Ehrenamt.", "Aumentan los estudiantes voluntarios cada año.", "参与社区清扫与学习辅导等志愿活动的学生逐年增多。")),
            ReadingSentence("誰かの役に立つ喜びを得られるだけでなく、教室の外で多様な価値観に触れられる点が魅力です。", "誰[だれ]かの役[やく]に立[た]つ喜[よろこ]びを得[え]られるだけでなく、教室[きょうしつ]の外[そと]で多様[たよう]な価値観[かちかん]に触[ふ]れられる点[てん]が魅力[みりょく]です。",
                rMt("Beyond the joy of helping someone, encountering diverse values outside the classroom is deeply appealing.", "إضافة لمتعة مساعدة الآخرين، يبرز جاذبية التعرّف على قيم متنوعة خارج الصف.", "Outre aider autrui, découvrir d'autres valeurs hors classe attire.", "Neben der Freude am Helfen prägen vielfältige Werte außerhalb der Schule.", "Además de ayudar, atrae conocer valores diversos.", "不仅能收获助人为乐的喜悦，还能在课堂外接触多元价值观，十分有魅力。")),
            ReadingSentence("ただし、無理をして学業に支障が出ないよう、自分のペースで長く続ける工夫が大切です。", "ただし、無理[むり]をして学業[がくぎょう]に支障[ししょう]が出[で]ないよう、自分[じぶん]のペースで長[なが]く続[つづ]ける工夫[くふう]が大切[たいせつ]です。",
                rMt("Still, it's important to pace yourself sustainably so overdoing it doesn't interfere with your studies.", "غير أنه من المهم الاستمرار بوتيرة متوازنة حتى لا يتضرر التحصيل الدراسي.", "Il faut toutefois garder son rythme pour ne pas gêner ses études.", "Wichtig ist ein eigenes Tempo, damit das Studium nicht leidet.", "Conviene llevar tu ritmo para no afectar estudios.", "不过，为了不因勉强自己影响学业，按自身节奏长期坚持很关键。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("学習支援", "がくしゅうしえん", "learning support / tutoring", "دعم دراسي"),
            ReadingVocabToken("価値観", "かちかん", "sense of values", "منظومة قيم"),
            ReadingVocabToken("支障", "ししょう", "hindrance / obstacle", "عائق / تعطيل")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What appeal of volunteering is highlighted besides helping others?", "ما الجانب الجذاب للتطوع غير مساعدة الآخرين؟", "Quel autre attrait du bénévolat est cité ?", "Was reizt neben dem Helfen?", "¿Qué otro atractivo tiene?", "除帮助他人外，志愿活动的另一魅力是什么？"),
                listOf("Encountering diverse values outside the classroom", "Avoiding all friends", "Skipping homework legally", "Guaranteed prize money"), 0,
                rMt("教室の外で多様な価値観に触れられる.", "التعرف على قيم متنوعة خارج الصف.", "Découvrir d'autres valeurs.", "Vielfältige Werte kennenlernen.", "Conocer valores diversos.", "在课堂外接触多元价值观。")
            ),
            ComprehensionQuestion(
                rMt("What caution does the passage give volunteers?", "ما النصيحة التحذيرية التي يقدمها النص؟", "Quelle mise en garde est donnée ?", "Welcher Rat wird gegeben?", "¿Qué precaución se da?", "文章给了志愿者什么提醒？"),
                listOf("Keep a sustainable pace so studies aren't harmed", "Work every night without rest", "Never tell your school", "Quit after one hour"), 0,
                rMt("学業に支障が出ないよう自分のペースで続ける.", "الاستمرار بوتيرة مناسبة دون الإضرار بالدراسة.", "Respecter son rythme pour les études.", "Eigenes Tempo fürs Studium.", "Llevar ritmo propio.", "按自身节奏坚持，以免影响学业。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_017", title = "海洋プラスチック問題", jlptLevel = JlptLevel.N2,
        difficulty = "Advanced", topic = "Environment · Science", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("海に流出したプラスチックごみが細かく砕け、生態系へ深刻な影響を与えています。", "海[うみ]に流出[りゅうしゅつ]したプラスチックごみが細[こま]かく砕[くだ]け、生態系[せいたいけい]へ深刻[しんこく]な影響[えいきょう]を与[あた]えています。",
                rMt("Plastic waste flowing into the ocean breaks down into tiny fragments and severely impacts ecosystems.", "تتفتت النفايات البلاستيكية المتسربة إلى البحار مؤثرة بشدة في النظام البيئي.", "Les plastiques rejetés en mer se fragmentent et menacent les écosystèmes.", "Plastikmüll im Meer zerfällt und schadet Ökosystemen schwer.", "Los plásticos marinos se fragmentan y dañan ecosistemas.", "流入海洋的塑料垃圾碎裂成微粒，正对生态系统造成严重影响。")),
            ReadingSentence("レジ袋の有料化やマイボトルの利用拡大など、一人ひとりが排出を減らす行動も広がっています。", "レジ袋[ぶくろ]の有料化[ゆうりょうか]やマイボトルの利用拡大[りようかくだい]など、一人[ひとり]ひとりが排出[はいしゅつ]を減[へ]らす行動[こうどう]も広[ひろ]がっています。",
                rMt("Individual actions to cut waste—like paid shopping bags and reusable bottles—are also spreading.", "تتوسّع المبادرات الفردية كفرض رسوم على الأكياس واستخدام الزجاجات القابلة لإعادة الاستخدام.", "Sacs payants et gourdes réutilisables se généralisent.", "Kostenpflichtige Tüten und Mehrwegflaschen verbreiten sich.", "Bolsas pagadas y botellas propias se extienden.", "塑料袋收费及推广自带水杯等个人减废行动也在普及。")),
            ReadingSentence("しかし、国境を越えて広がる問題である以上、国際的なルール作りと回収技術の開発が急務です。", "しかし、国境[こっきょう]を越[こ]えて広[ひろ]がる問題[もんだい]である以上[いじょう]、国際的[こくさいてき]なルール作[づく]りと回収技術[かいしゅうぎじゅつ]の開発[かいはつ]が急務[きゅうむ]です。",
                rMt("Yet since this problem crosses borders, international rulemaking and recovery technologies are urgently needed.", "غير أنه لما كانت مشكلة عابرة للحدود، بات وضع قواعد دولية وتطوير تقنيات الجمع أمراً عاجلاً.", "Comme le souci dépasse les frontières, des règles mondiales s'imposent.", "Da das Problem grenzüberschreitend ist, sind globale Regeln dringend nötig.", "Al cruzar fronteras, urgen normas globales.", "但既然这是跨越国界的问题，制定国际规则与研发回收技术已成当务之急。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("流出", "りゅうしゅつ", "outflow / leakage", "تسرّب / تدفق"),
            ReadingVocabToken("生態系", "せいたいけい", "ecosystem", "نظام بيئي"),
            ReadingVocabToken("急務", "きゅうむ", "urgent task", "أمر عاجل ملحّ")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What individual action is mentioned to reduce plastic waste?", "أي مبادرة فردية ذُكرت لتقليل البلاستيك؟", "Quel geste individuel est cité ?", "Welche Maßnahme wird genannt?", "¿Qué gesto individual se cita?", "文中提到哪种个人减塑行动？"),
                listOf("Paid bags and reusable bottles", "Burning waste at beaches", "Using double wrapping", "Buying disposable cups daily"), 0,
                rMt("レジ袋の有料化やマイボトルの利用拡大.", "رسوم الأكياس واستخدام الزجاجات الدائمة.", "Sacs payants et gourdes.", "Tütengebühr und Mehrwegflaschen.", "Bolsas pagadas y botellas.", "塑料袋收费及使用自带水杯。")
            ),
            ComprehensionQuestion(
                rMt("Why is international rulemaking urgently needed?", "لماذا هناك حاجة عاجلة لقواعد دولية؟", "Pourquoi faut-il des règles mondiales ?", "Warum sind globale Regeln dringend?", "¿Por qué urgen reglas internacionales?", "为什么急需制定国际规则？"),
                listOf("Because the problem crosses national borders", "Because only one island has oceans", "Because fish don't swim", "Because plastic is free"), 0,
                rMt("国境を越えて広がる問題である以上.", "لأنها مشكلة عابرة للحدود.", "Le problème dépasse les frontières.", "Das Problem ist grenzüberschreitend.", "Cruza fronteras.", "因为这是跨越国界的问题。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_018", title = "宇宙開発と国際協力", jlptLevel = JlptLevel.N2,
        difficulty = "Advanced", topic = "Science · Global", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("月面探査や気候観測など、宇宙開発の分野はかつてないほど多様化しています。", "月面探査[げつめんたんさ]や気候観測[きこうかんそく]など、宇宙開発[うちゅうかいはつ]の分野[ぶんや]はかつてないほど多様化[たようか]しています。",
                rMt("Space development fields such as lunar exploration and climate observation are more diverse than ever.", "أصبحت مجالات استكشاف الفضاء كرصد المناخ واستكشاف القمر متنوعة أكثر من أي وقت مضى.", "L'exploration spatiale, de la Lune au climat, se diversifie plus que jamais.", "Raumfahrtfelder wie Mondforschung und Klimabeobachtung sind vielfältiger denn je.", "La exploración espacial es más diversa que nunca.", "月球探测、气候观测等航天开发领域正变得空前多元。")),
            ReadingSentence("膨大な費用と高度な技術が伴うため、一国のみで進めるのではなく国際協力が欠かせません。", "膨大[ぼうだい]な費用[ひよう]と高度[こうど]な技術[ぎじゅつ]が伴[ともな]うため、一国[いっこく]のみで進[すす]めるのではなく国際協力[こくさいきょうりょく]が欠[か]かせません。",
                rMt("Because immense costs and advanced technologies are involved, international cooperation is indispensable rather than going solo.", "ونظراً لتكاليفها الباهظة وتقنياتها المعقدة لا غنى عن التعاون الدولي بدلاً من العمل المنفرد.", "Les coûts et technologies exigent une coopération internationale.", "Wegen hoher Kosten und Technik ist internationale Kooperation unverzichtbar.", "Por costes y tecnología, urge cooperar globalmente.", "由于伴随巨额费用与尖端技术，单靠一国无法推进，国际合作不可或缺。")),
            ReadingSentence("近年は民間企業も参入し、宇宙産業は新たな成長領域として期待されています。", "近年[きんねん]は民間企業[みんかんきぎょう]も参入[さんにゅう]し、宇宙産業[うちゅうさんぎょう]は新[あら]たな成長領域[せいちょうりょういき]として期待[きたい]されています。",
                rMt("Recently private companies have also entered the field, raising expectations for space as a new growth sector.", "وفي السنوات الأخيرة دخلت الشركات الخاصة أيضاً، ليصبح قطاع الفضاء مجال نمو واعداً.", "Les entreprises privées s'y lancent aussi, promettant une nouvelle croissance.", "Auch Privatfirmen steigen ein und stärken die Raumfahrtindustrie.", "Empresas privadas también entran en este sector emergente.", "近年来民营企业也纷纷入局，航天产业被寄予成为新增长领域的厚望。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("膨大", "ぼうだい", "enormous / huge", "هائل / ضخم"),
            ReadingVocabToken("参入", "さんにゅう", "entry (into a market/field)", "دخول قطاع"),
            ReadingVocabToken("領域", "りょういき", "field / domain", "مجال / نطاق")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Why is international cooperation indispensable in space work?", "لماذا لا غنى عن التعاون الدولي في الفضاء؟", "Pourquoi coopérer à l'international ?", "Warum ist Kooperation unverzichtbar?", "¿Por qué urge cooperar?", "航天开发为什么离不开国际合作？"),
                listOf("Huge costs and advanced technology make solo work impractical", "Rockets only fly on weekends", "No one lives on Earth", "Gravity disappears indoors"), 0,
                rMt("膨大な費用と高度な技術が伴うため.", "للتكاليف الضخمة والتقنية العالية.", "Coûts énormes et haute technologie.", "Hohe Kosten und Spitzentechnik.", "Altos costes y tecnología.", "伴随着巨额费用和尖端技术。")
            ),
            ComprehensionQuestion(
                rMt("Who else has recently entered the space industry?", "من دخل قطاع الفضاء مؤخراً أيضاً؟", "Qui d'autre entre dans ce secteur ?", "Wer steigt noch in die Branche ein?", "¿Quién más entra en el sector?", "近年来还有谁进入了航天产业？"),
                listOf("Private companies", "Primary schools", "Local bakeries", "Bicycle clubs"), 0,
                rMt("近年は民間企業も参入.", "دخول الشركات الخاصة أيضاً.", "Les entreprises privées.", "Privatunternehmen.", "Empresas privadas.", "民营企业也加入进来。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_019", title = "音楽療法と心のケア", jlptLevel = JlptLevel.N2,
        difficulty = "Advanced", topic = "Music · Health", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("音楽を聴いたり歌ったりすることで心身の緊張を和らげる「音楽療法」が福祉の現場で広がっています。", "音楽[おんがく]を聴[き]いたり歌[うた]ったりすることで心身[しんしん]の緊張[きんちょう]を和[やわ]らげる「音楽療法[おんがくりょうほう]」が福祉[ふくし]の現場[げんば]で広[ひろ]がっています。",
                rMt("Music therapy—easing mental and physical tension by listening or singing—is spreading in welfare settings.", "ينتشر العلاج بالموسيقى لتخفيف التوتر النفسي والجسدي في مرافق الرعاية.", "La musicothérapie se répand dans le secteur social pour apaiser les tensions.", "Musiktherapie zum Abbau von Anspannung verbreitet sich in der Pflege.", "La musicoterapia se extiende para aliviar tensiones.", "通过听音乐或唱歌来缓解身心紧张的“音乐疗法”正在福利机构推广。")),
            ReadingSentence("懐かしいメロディーが昔の記憶を呼び起こし、表情が明るくなる高齢者も少なくありません。", "懐[なつ]かしいメロディーが昔[むかし]の記憶[きおく]を呼[よ]び起[お]こし、表情[ひょうじょう]が明[あか]るくなる高齢者[こうれいしゃ]も少[すく]なくありません。",
                rMt("Quite a few seniors brighten up as nostalgic melodies awaken old memories.", "كثير من المسنين تُشرق وجوههم حين توقظ الألحان القديمة ذكرياتهم.", "Des mélodies anciennes ravivent les souvenirs des aînés.", "Vertraute Melodien wecken Erinnerungen und hellen Gesichter auf.", "Melodías nostálgicas despiertan recuerdos en mayores.", "不少老年人听到怀旧旋律唤起昔日记忆后，神情变得开朗。")),
            ReadingSentence("言葉だけでは伝えにくい感情に寄り添える点こそ、音楽ならではの強みと言えるでしょう。", "言葉[ことば]だけでは伝[つた]えにくい感情[かんじょう]に寄[よ]り添[そ]える点[てん]こそ、音楽[おんがく]ならではの強[つよ]みと言[い]えるでしょう。",
                rMt("Being able to reach emotions hard to put into words alone is truly music's unique strength.", "القدرة على ملامسة المشاعر التي تعجز عنها الكلمات هي القوة الفريدة للموسيقى.", "Toucher les émotions indicibles est la force unique de la musique.", "Gefühle jenseits der Worte zu erreichen, ist die Stärke der Musik.", "Acompañar emociones difíciles de decir es su gran fuerza.", "能够贴近难以用言语表达的情感，正是音乐独有的优势。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("和らげる", "やわらげる", "to ease / soothe", "يخفف / يهدئ"),
            ReadingVocabToken("呼び起こす", "よびおこす", "to awaken / evoke", "يوقظ / يستحضر"),
            ReadingVocabToken("寄り添う", "よりそう", "to stay close / empathize", "يقف بجانب / يواسي")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What effect do nostalgic melodies have on seniors?", "ما أثر الألحان القديمة في المسنين؟", "Quel effet ont les vieilles mélodies ?", "Was bewirken alte Melodien?", "¿Qué efecto tienen las melodías?", "怀旧旋律对老年人有何影响？"),
                listOf("They awaken old memories and brighten expressions", "They make them run marathons", "They erase old photos", "They lower room temperature"), 0,
                rMt("昔の記憶を呼び起こし表情が明るくなる.", "توقظ الذكريات القديمة وتشرق الوجوه.", "Ravivent les souvenirs et illuminent les visages.", "Wecken Erinnerungen und erfreuen.", "Despiertan recuerdos y alegran.", "唤起昔日记忆、神情变得开朗。")
            ),
            ComprehensionQuestion(
                rMt("What is described as music's unique strength?", "ما القوة الفريدة المنسوبة للموسيقى؟", "Quelle est la force unique de la musique ?", "Was ist die Stärke der Musik?", "¿Cuál es la fuerza de la música?", "文中称什么是音乐独有的优势？"),
                listOf("Connecting with feelings hard to convey in words", "Replacing all medicine", "Lowering ticket costs", "Speeding up speech"), 0,
                rMt("言葉だけでは伝えにくい感情に寄り添える点.", "ملامسة المشاعر التي يصعب قولها بالكلمات.", "Rejoindre les émotions indicibles.", "Gefühle jenseits der Worte.", "Emociones difíciles de expresar.", "能贴近言语难以传达的情感。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n2_020", title = "ビジネスメールの敬語と配慮", jlptLevel = JlptLevel.N2,
        difficulty = "Advanced", topic = "Business · Communication", estimatedMinutes = 4,
        sentences = listOf(
            ReadingSentence("社外宛てのビジネスメールでは、正しい敬語を使うのはもとより、相手への気配りが信頼を左右します。", "社外宛[しゃがいあ]てのビジネスメールでは、正[ただ]しい敬語[けいご]を使[つか]うのはもとより、相手[あいて]への気配[きくば]りが信頼[しんらい]を左右[さゆう]します。",
                rMt("In external business emails, needless to say correct keigo matters, and consideration for the reader shapes trust.", "في رسائل العمل الخارجية لا يكفي إتقان لغة الاحترام فحسب، بل إن مراعاة المتلقي تصنع الثقة.", "Dans les e-mails pro, outre la politesse juste, l'attention fonde la confiance.", "In Geschäfts-E-Mails zählen neben korrekter Höflichkeit auch Rücksicht und Vertrauen.", "En correos externos, cortesía y tacto definen la confianza.", "对外商务邮件中，正确使用敬语自不必说，体贴对方更决定着信任感。")),
            ReadingSentence("結論を冒頭に簡潔に述べ、日程の候補をいくつか提示するだけでも、返信の手間を大きく省けます。", "結論[けつろん]を冒頭[ぼうとう]に簡潔[かんけつ]に述[の]べ、日程[にってい]の候補[こうほ]をいくつか提示[ていじ]するだけでも、返信[へんしん]の手間[てま]を大[おお]きく省[はぶ]けます。",
                rMt("Simply stating your conclusion concisely upfront and offering several date options saves the recipient great effort replying.", "ذكر الخلاصة باختصار في البداية وتقديم عدة خيارات للموعد يوفر عناء الرد.", "Annoncer la conclusion tôt et proposer des dates simplifie la réponse.", "Fazit an den Anfang und Terminvorschläge sparen dem Empfänger Mühe.", "Resumir al inicio y dar fechas ahorra esfuerzo.", "只需在开头简明写出结论并提供几个备选日程，就能大幅省去对方回复的麻烦。")),
            ReadingSentence("クッション言葉を添えることで、断りや依頼の文面も柔らかい印象に変えることができます。", "クッション言葉[ことば]を添[そ]えることで、断[ことわ]りや依頼[いらい]の文面[ぶんめん]も柔[やわ]らかい印象[いんしょう]に変[か]えることができます。",
                rMt("By adding softening 'cushion phrases', even refusals and requests leave a gentle impression.", "بإضافة عبارات تمهيدية لطيفة تتحول رسائل الرفض أو الطلب إلى صياغة أكثر رقة.", "Les formules d'atténuation adoucissent refus et demandes.", "Höfliche Einleitungen machen Absagen und Bitten deutlich sanfter.", "Las frases suaves hacen más amables peticiones y negativas.", "加上缓冲用语，就连婉拒或请求的措辞也能变得柔和得体。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("気配り", "きくばり", "consideration / thoughtfulness", "مراعاة / اهتمام"),
            ReadingVocabToken("簡潔", "かんけつ", "concise / brief", "موجز / مختصر"),
            ReadingVocabToken("省く", "はぶく", "to save / omit", "يوفر / يختصر")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How can you save the recipient effort when replying?", "كيف توفر على المتلقي عناء الرد؟", "Comment faciliter la réponse ?", "Wie spart man dem Empfänger Mühe?", "¿Cómo ahorrar esfuerzo al responder?", "怎样能省去对方回复的麻烦？"),
                listOf("Put the conclusion first and propose date options", "Send five separate messages", "Avoid writing a subject", "Use long paragraphs only"), 0,
                rMt("結論を冒頭に簡潔に述べ日程の候補を提示.", "ذكر الخلاصة أولاً واقتراح عدة مواعيد.", "Conclusion d'abord et dates proposées.", "Fazit voran und Terminoptionen.", "Conclusión primero y fechas.", "开头简明写结论并提供备选日程。")
            ),
            ComprehensionQuestion(
                rMt("What effect do cushion phrases have on requests or refusals?", "ما أثر عبارات التلطيف في الطلبات والرفض؟", "Quel effet ont les formules d'atténuation ?", "Was bewirken Einleitungsformeln?", "¿Qué efecto tienen las frases suaves?", "缓冲用语对请求或拒绝有什么作用？"),
                listOf("They soften the overall impression", "They cancel the email", "They hide the sender", "They shorten names"), 0,
                rMt("断りや依頼の文面も柔らかい印象に変える.", "تمنح الرفض والطلب انطباعاً ألطف.", "Adoucissent le ton.", "Machen den Ton sanfter.", "Suavizan la impresión.", "让措辞显得柔和得体。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_005", title = "民主主義と熟議の意義", jlptLevel = JlptLevel.N1,
        difficulty = "Master", topic = "Politics · Society", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("多数決は迅速な意思決定を可能にする反面、少数意見を切り捨てる危険性を常にはらんでいる。", "多数決[たすうけつ]は迅速[じんそく]な意思決定[いしけってい]を可能[かのう]にする反面[はんめん]、少数意見[しょうすういけん]を切[き]り捨[す]てる危険性[きけんせい]を常[つね]にはらんでいる。",
                rMt("While majority rule enables swift decisions, it constantly harbors the risk of discarding minority views.", "مع أن التصويت بالأغلبية يسرّع القرارات، فإنه ينطوي دوماً على خطر تجاهل آراء الأقلية.", "La majorité décide vite mais risque d'ignorer la minorité.", "Mehrheitsbeschlüsse sind schnell, riskieren aber Minderheiten zu übergehen.", "La mayoría agiliza decisiones pero puede omitir minorías.", "多数决虽能迅速决策，但始终潜藏着忽视少数意见的风险。")),
            ReadingSentence("だからこそ、対立を恐れずに異なる立場から根拠を突き合わせ、合意点を探る熟議の過程が不可欠となる。", "だからこそ、対立[たいりつ]を恐[おそ]れずに異[こと]なる立場[たちば]から根拠[こんきょ]を突[つ]き合[あ]わせ、合意点[ごういてん]を探[さぐ]る熟議[じゅくぎ]の過程[かてい]が不可欠[ふかけつ]となる。",
                rMt("Precisely for that reason, deliberation—weighing evidence from differing stances without fearing disagreement—is indispensable.", "لذلك لا غنى عن المداولة العميقة التي تقابل الحجج دون خوف من الاختلاف بحثاً عن توافق.", "La délibération confrontant les arguments est donc essentielle.", "Daher ist sorgfältige Beratung verschiedener Sichtweisen unverzichtbar.", "Por ello es esencial deliberar buscando consenso.", "正因如此，不惧分歧、各方摆出依据寻求共识的熟议过程不可或缺。")),
            ReadingSentence("民主主義の成熟度とは、選挙の頻度のみならず、日頃の対話の質によっても測られるべきであろう。", "民主主義[みんしゅしゅぎ]の成熟度[せいじゅくど]とは、選挙[せんきょ]の頻度[ひんど]のみならず、日頃[ひごろ]の対話[たいわ]の質[しつ]によっても測[はか]られるべきであろう。",
                rMt("The maturity of democracy ought to be measured not only by election frequency, but also by the quality of daily dialogue.", "يجب قياس نضج الديمقراطية بجودة الحوار اليومي لا بعدد الانتخابات وحده.", "La maturité démocratique se mesure aussi à la qualité du dialogue.", "Reife einer Demokratie zeigt sich an der Qualität täglichen Dialogs.", "La madurez democrática se mide por el diálogo.", "民主的成熟度不仅看选举频率，更应以日常对话质量衡量。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("はらむ", "はらむ", "to harbor / contain", "ينطوي على / يحمل"),
            ReadingVocabToken("熟議", "じゅくぎ", "deliberation", "مداولة معمّقة"),
            ReadingVocabToken("成熟度", "せいじゅくど", "degree of maturity", "درجة النضج")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What risk does majority rule carry according to the text?", "ما الخطر الذي يحمله قرار الأغلبية؟", "Quel risque comporte la majorité ?", "Welches Risiko birgt Mehrheit?", "¿Qué riesgo hay?", "文中说多数决有何风险？"),
                listOf("Discarding minority opinions", "Stopping all elections", "Lengthening ballots", "Reducing town size"), 0,
                rMt("少数意見を切り捨てる危険性をはらむ。", "خطر تجاهل آراء الأقلية.", "Risque d'ignorer la minorité.", "Minderheiten übergehen.", "Omitir minorías.", "潜藏忽视少数意见的风险。")
            ),
            ComprehensionQuestion(
                rMt("What else measures democratic maturity?", "بماذا يُقاس نضج الديمقراطية أيضاً؟", "Qu'est-ce qui mesure la maturité ?", "Woran misst man Reife noch?", "¿Qué más mide la madurez?", "文中认为还应以什么衡量民主成熟度？"),
                listOf("Quality of everyday dialogue", "Height of parliament", "Number of posters", "Price of ink"), 0,
                rMt("日頃の対話の質によって測られるべき。", "جودة الحوار اليومي.", "Qualité du dialogue quotidien.", "Qualität des Dialogs.", "Calidad del diálogo.", "日常对话的质量。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_006", title = "翻訳という創造的営み", jlptLevel = JlptLevel.N1,
        difficulty = "Master", topic = "Literature · Language", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("翻訳とは単に辞書的な置き換えを行う作業ではなく、文脈の背後にある文化的な響きを移し替える行為である。", "翻訳[ほんやく]とは単[たん]に辞書的[じしょてき]な置[お]き換[か]えを行[おこな]う作業[さぎょう]ではなく、文脈[ぶんみゃく]の背後[はいご]にある文化的[ぶんかてき]な響[ひび]きを移[うつ]し替[か]える行為[こうい]である。",
                rMt("Translation is not mere dictionary substitution, but the act of transferring cultural resonance behind the context.", "الترجمة ليست استبدالاً معجمياً فحسب، بل نقل للصدى الثقافي الكامن خلف السياق.", "Traduire transfère la résonance culturelle au-delà du lexique.", "Übersetzen überträgt kulturellen Klang statt bloßer Wörter.", "Traducir traslada resonancias culturales.", "翻译并非简单的词典替换，而是传递语境背后的文化韵味。")),
            ReadingSentence("原文の論理構造を尊重しつつも、訳文が母語として自然に息づくよう語彙を選び抜く力量が問われる。", "原文[げんぶん]の論理構造[ろんりこうぞう]を尊重[そんちょう]しつつも、訳文[やくぶん]が母語[ぼご]として自然[しぜん]に息[いき]づくよう語彙[ごい]を選[えら]び抜[ぬ]く力量[りきりょう]が問[と]われる。",
                rMt("Translators must honor the source logic while choosing vocabulary so the target text breathes naturally.", "يُختبر المترجم بقدرته على احترام منطق الأصل مع صياغة طبيعية في لغته.", "Il faut respecter la logique tout en gardant un style naturel.", "Ausgangslogik wahren und natürliche Zielsprache formen.", "Respetar el origen con fluidez natural.", "尊重原文逻辑的同时，考验选词使译文自然鲜活的能力。")),
            ReadingSentence("ゆえに優れた翻訳は、異なる言語圏に新たな思考の地平を切り開く架け橋となり得るのだ。", "ゆえに優[すぐ]れた翻訳[ほんやく]は、異[こと]なる言語圏[げんごけん]に新[あら]たな思考[しこう]の地平[ちへい]を切[き]り開[ひら]く架[か]け橋[はし]となり得[う]るのだ。",
                rMt("Thus fine translation can serve as a bridge opening new intellectual horizons across language worlds.", "لذا تغدو الترجمة المتقنة جسراً يفتح آفاق فكر جديدة بين الثقافات.", "Une grande traduction ouvre de nouveaux horizons.", "Gute Übersetzung baut Brücken zwischen Denkwelten.", "Una gran traducción tiende puentes.", "因此优秀翻译能成为不同语言圈之间开拓新思维地平线的桥梁。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("置き換え", "おきかえ", "substitution", "استبدال"),
            ReadingVocabToken("力量", "りきりょう", "competence / caliber", "كفاءة / مقدرة"),
            ReadingVocabToken("地平", "ちへい", "horizon", "أفق")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What does the author say translation really transfers?", "ماذا تنقل الترجمة حقاً بحسب الكاتب؟", "Que transfère vraiment la traduction ?", "Was überträgt Übersetzung wirklich?", "¿Qué traslada la traducción?", "作者认为翻译真正传递的是什么？"),
                listOf("Cultural resonance behind context", "Only spelling lengths", "Exact punctuation counts", "Font styles"), 0,
                rMt("文脈の背後にある文化的な響きを移し替える。", "الصدى الثقافي خلف السياق.", "Résonance culturelle.", "Kultureller Klang.", "Resonancia cultural.", "语境背后的文化韵味。")
            ),
            ComprehensionQuestion(
                rMt("What can excellent translation become?", "ماذا يمكن للترجمة المتميزة أن تصبح؟", "Que devient une excellente traduction ?", "Was kann sie werden?", "¿Qué logra?", "优秀翻译能够成为什么？"),
                listOf("A bridge opening new horizons", "A wall dividing languages", "A silent textbook", "A shorter dictionary"), 0,
                rMt("新たな思考の地平を切り開く架け橋。", "جسر يفتح آفاق فكر جديدة.", "Un pont vers de nouveaux horizons.", "Brücke zu neuen Horizonten.", "Puente de ideas.", "开拓新思维地平线的桥梁。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_007", title = "科学的不確実性と説明責任", jlptLevel = JlptLevel.N1,
        difficulty = "Master", topic = "Science · Ethics", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("未知の現象に直面した際、科学は必ずしも即座に絶対的な答えを提示できるわけではない。", "未知[みち]の現象[げんしょう]に直面[ちょくめん]した際[さい]、科学[かがく]は必[かなら]ずしも即座[そくざ]に絶対的[ぜったいてき]な答[こた]えを提示[ていじ]できるわけではない。",
                rMt("When facing unknown phenomena, science cannot always immediately offer absolute answers.", "عند مواجهة ظواهر مجهولة لا يقدّم العلم دوماً إجابات مطلقة فورية.", "Face à l'inconnu, la science n'offre pas toujours de certitude immédiate.", "Bei Unbekanntem hat Wissenschaft nicht sofort absolute Antworten.", "Ante lo desconocido, la ciencia no da certeza instantánea.", "面对未知现象时，科学未必能立即给出绝对答案。")),
            ReadingSentence("むしろ、現時点で分かっている事実と未解明の領域を率直に区別して示す誠実さこそ、信頼の基盤となる。", "むしろ、現時点[げんじてん]で分[わ]かっている事実[じじつ]と未解明[みかいめい]の領域[りょういき]を率直[そっちょく]に区別[くべつ]して示[しめ]す誠実[せいじつ]さこそ、信頼[しんらい]の基盤[きばん]となる。",
                rMt("Rather, the honesty to clearly distinguish known facts from unresolved areas forms the foundation of trust.", "بل إن الأمانة في الفصل بين الحقائق المعروفة والمجهولة هي أساس الثقة.", "Distinguer connu et inconnu fonde la confiance.", "Ehrliches Trennen von Wissen und Lücken schafft Vertrauen.", "Separar lo sabido y lo incierto genera confianza.", "坦诚区分已知事实与未解领域，正是信任的根基。")),
            ReadingSentence("専門家は不確実性を隠蔽するのではなく、社会と共にリスクを吟味する対話を重んじるべきだ。", "専門家[せんもんか]は不確実性[ふかくじつせい]を隠蔽[いんぺい]するのではなく、社会[しゃかい]と共[とも]にリスクを吟味[ぎんみ]する対話[たいわ]を重[おも]んじるべきだ。",
                rMt("Rather than concealing uncertainty, experts should value dialogue examining risks together with society.", "ينبغي للخبراء عدم إخفاء الشك بل تعزيز الحوار مع المجتمع لتقييم المخاطر.", "Les experts doivent évaluer les risques en dialogue.", "Fachleute sollten Unsicherheit nicht verbergen.", "Los expertos deben dialogar sobre riesgos.", "专家不应隐瞒不确定性，而应重视与社会共同审视风险的对话。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("未解明", "みかいめい", "unsolved / unexplained", "غير محلول"),
            ReadingVocabToken("隠蔽", "いんぺい", "concealment / cover-up", "إخفاء / تستّر"),
            ReadingVocabToken("吟味", "ぎんみ", "careful examination", "تمحيص دقيق")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What builds public trust in science?", "ما الذي يبني ثقة الجمهور بالعلم؟", "Qu'est-ce qui fonde la confiance ?", "Was schafft Vertrauen?", "¿Qué genera confianza?", "什么构成公众信任科学的根基？"),
                listOf("Honestly distinguishing known facts from unknowns", "Claiming certainty always", "Hiding raw data", "Avoiding society"), 0,
                rMt("事実と未解明の領域を率直に区別して示す誠実さ。", "الصدق في الفصل بين المعلوم والمجهول.", "Honnêteté entre connu et inconnu.", "Ehrliche Trennung.", "Separar datos e incógnitas.", "坦诚区分已知与未解。")
            ),
            ComprehensionQuestion(
                rMt("What should experts avoid doing with uncertainty?", "ما الذي ينبغي للخبراء تجنبه بشأن عدم اليقين؟", "Que doivent éviter les experts ?", "Was vermeiden?", "¿Qué evitar?", "专家应对不确定性避免做什么？"),
                listOf("Concealing it", "Discussing it openly", "Studying it further", "Explaining limits"), 0,
                rMt("不確実性を隠蔽するべきではない。", "عدم إخفائها أو التستّر عليها.", "Ne pas la dissimuler.", "Nicht vertuschen.", "No ocultarla.", "不应隐瞒不确定性。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_008", title = "余白の美学と空間設計", jlptLevel = JlptLevel.N1,
        difficulty = "Master", topic = "Art · Architecture", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("日本の伝統建築や絵画において、何も描かれていない「余白」は単なる空白ではなく、豊かな意味を宿す領域とされる。", "日本[にほん]の伝統建築[でんとうけんちく]や絵画[かいが]において、何[なに]も描[えが]かれていない「余白[よはく]」は単[たん]なる空白[くうはく]ではなく、豊[ゆた]かな意味[いみ]を宿[やど]す領域[りょういき]とされる。",
                rMt("In traditional Japanese architecture and painting, blank 'empty space' holds rich meaning rather than mere void.", "لا يُعد الفراغ في العمارة والرسم الياباني مجرد فراغ بل مساحة غنية بالمعنى.", "Le vide dans l'art japonais est un espace plein de sens.", "Leerraum in japanischer Kunst trägt reiche Bedeutung.", "El espacio vacío japonés alberga significado.", "在日本传统建筑与绘画中，“留白”并非单纯空白，而是蕴含丰富意境的空间。")),
            ReadingSentence("過度な装飾を削ぎ落とすことで、光や風の移ろいといった繊細な気配が際立ってくるのだ。", "過度[かど]な装飾[そうしょく]を削[そ]ぎ落[お]とすことで、光[ひかり]や風[かぜ]の移[うつ]ろいといった繊細[せんさい]な気配[けはい]が際立[きわだ]ってくるのだ。",
                rMt("By paring away excessive ornament, delicate shifts of light and breeze stand out vividly.", "بإزالة الزخرفة المفرطة تبرز تفاصيل الضوء والنسيم الرقيقة بوضوح.", "Épurer l'ornement révèle la lumière et le vent.", "Ohne Übermaß treten Licht und Wind hervor.", "Quitar adornos resalta luz y brisa.", "削减过度装饰，光线与微风的变化等细腻气息便凸显出来。")),
            ReadingSentence("情報過多の現代だからこそ、鑑賞者の想像力を呼び覚ます「間」の価値が改めて見直されている。", "情報過多[じょうほうかた]の現代[げんだい]だからこそ、鑑賞者[かんしょうしゃ]の想像力[そうぞうりょく]を呼[よ]び覚[さ]ます「間[ま]」の価値[かち]が改[あらた]めて見直[みなお]されている。",
                rMt("Precisely in our information-saturated age, the value of 'ma' awakening viewer imagination is being reappraised.", "في عصرنا المزدحم بالمعلومات يُعاد تقدير قيمة الفراغ الذي يوقظ الخيال.", "À l'ère saturée, la valeur du « ma » renaît.", "In der Reizflut wird ‚Ma‘ neu geschätzt.", "En la saturación actual renace el valor del 'ma'.", "正因信息过载，“间”唤起观者想象力的价值被重新重视。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("削ぎ落とす", "そぎおとす", "to pare away / strip off", "يشذّب / يزيل الزائد"),
            ReadingVocabToken("移ろい", "うつろい", "subtle transition", "تبدّل رقيق"),
            ReadingVocabToken("情報過多", "じょうほうかた", "information overload", "فيض المعلومات")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What does empty space achieve when ornament is stripped?", "ماذا يبرز عند إزالة الزخرفة المفرطة؟", "Que révèle l'épure ?", "Was tritt hervor?", "¿Qué resalta?", "削减过度装饰后凸显出什么？"),
                listOf("Subtle shifts of light and breeze", "Noisy neon signs", "Heavy gold walls", "Crowded shelves"), 0,
                rMt("光や風の移ろいといった繊細な気配が際立つ。", "تفاصيل الضوء والنسيم الرقيقة.", "Lumière et vent.", "Licht und Wind.", "Luz y brisa.", "光线与风的细腻变化。")
            ),
            ComprehensionQuestion(
                rMt("Why is 'ma' valued again today?", "لماذا يُعاد تقدير قيمة الفراغ اليوم؟", "Pourquoi revaloriser le « ma » ?", "Warum heute neu geschätzt?", "¿Por qué se revalora?", "为何如今重新重视“间”的价值？"),
                listOf("It awakens imagination amid overload", "It saves paint costs only", "It blocks windows", "It speeds up typing"), 0,
                rMt("情報過多の時代に想像力を呼び覚ます。", "لأنه يوقظ الخيال وسط زحام المعلومات.", "Éveille l'imagination.", "Weckt Fantasie.", "Despierta imaginación.", "在信息过载时代唤起想象力。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_009", title = "財政規律と世代間公平", jlptLevel = JlptLevel.N1,
        difficulty = "Master", topic = "Economics · Policy", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("高齢化に伴い社会保障費が膨張するなか、限られた財源をいかに配分するかは極めて深刻な課題である。", "高齢化[こうれいか]に伴[ともな]い社会保障費[しゃかいほしょうひ]が膨張[ぼうちょう]するなか、限[かぎ]られた財源[ざいげん]をいかに配分[はいぶん]するかは極[きわ]めて深刻[しんこく]な課題[かだい]である。",
                rMt("As social security costs swell with aging, allocating limited revenues is a gravely serious challenge.", "مع تضخم نفقات الضمان الاجتماعي يغدو توزيع الموارد المحدودة تحدياً خطيراً.", "Répartir les ressources face au vieillissement est un défi majeur.", "Begrenzte Mittel bei steigender Vorsorge sind eine ernste Aufgabe.", "Repartir recursos ante el envejecimiento es crítico.", "随着老龄化推高社保支出，如何分配有限财源极为严峻。")),
            ReadingSentence("目先の景気刺激ばかりを優先して国債の発行を重ねれば、将来の世代に過重な債務を先送りすることになりかねない。", "目先[めさき]の景気刺激[けいきしげき]ばかりを優先[ゆうせん]して国債[こくさい]の発行[はっこう]を重[かさ]ねれば、将来[しょうらい]の世代[せだい]に過重[かじゅう]な債務[さいむ]を先送[さきおく]りすることになりかねない。",
                rMt("Prioritizing short-term stimulus via repeated bond issuance risks deferring crushing debt onto future generations.", "الإفراط في إصدار السندات لتحفيز عاجل قد يرحّل ديوناً ثقيلة للأجيال القادمة.", "Trop d'emprunts risquent d'endetter les générations futures.", "Mehr Staatsanleihen verlagern Schulden auf die Zukunft.", "Demasiados bonos cargan deuda al futuro.", "一味优先短期刺激而增发国债，恐将沉重债务推给后代。")),
            ReadingSentence("持続可能な財政を築くには、歳出の徹底的な見直しと長期的な成長戦略が両輪とならねばならない。", "持続可能[じぞくかのう]な財政[ざいせい]を築[きず]くには、歳出[さいしゅつ]の徹底的[てっていてき]な見直[みなお]しと長期的[ちょうきてき]な成長戦略[せいちょうせんりゃく]が両輪[りょうりん]とならねばならない。",
                rMt("Building sustainable finances requires both thorough spending review and a long-term growth strategy working together.", "بناء مالية مستدامة يتطلب مراجعة شاملة للنفقات مع استراتيجية نمو طويلة الأمد.", "Révision des dépenses et croissance durable doivent aller de pair.", "Ausgabenprüfung und Wachstumsstrategie gehören zusammen.", "Revisar gastos y crecer deben ir juntos.", "构建可持续财政需要彻底审查支出与长期增长战略双轮驱动。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("膨張", "ぼうちょう", "expansion / swelling", "تضخّم"),
            ReadingVocabToken("過重", "かじゅう", "excessive / heavy", "باهظ / ثقيل"),
            ReadingVocabToken("両輪", "りょうりん", "two pillars working together", "ركيزتان متكاملتان")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What risk comes from repeatedly issuing bonds for stimulus?", "ما خطر الإفراط في إصدار السندات الحكومية؟", "Quel risque pose la dette ?", "Welches Risiko droht?", "¿Qué riesgo existe?", "反复增发国债带来什么风险？"),
                listOf("Passing heavy debt to future generations", "Eliminating taxes instantly", "Halving hospital needs", "Lowering wages abroad"), 0,
                rMt("将来の世代に過重な債務を先送りしかねない。", "ترحيل ديون ثقيلة للأجيال القادمة.", "Endetter les futurs.", "Schulden für die Zukunft.", "Deuda futura.", "恐将沉重债务推给后代。")
            ),
            ComprehensionQuestion(
                rMt("What two elements form sustainable finance?", "ما العنصران اللازمان لمالية مستدامة؟", "Quels deux piliers sont requis ?", "Welche zwei Säulen?", "¿Qué dos pilares?", "哪两项是可持续财政的支柱？"),
                listOf("Spending review and long-term growth strategy", "Gold mining and lotteries", "Short holidays and cuts", "Higher stamps only"), 0,
                rMt("歳出の見直しと長期的な成長戦略。", "مراجعة النفقات واستراتيجية النمو الطويلة.", "Dépenses et croissance.", "Prüfung und Wachstum.", "Gastos y crecimiento.", "审查支出与长期增长战略。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_010", title = "記憶の可塑性と物語化", jlptLevel = JlptLevel.N1,
        difficulty = "Master", topic = "Psychology · Cognitive", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("人間の記憶は映像データのように正確に保存されるのではなく、想起するたびに現在の感情によって再構成される。", "人間[にんげん]の記憶[きおく]は映像[えいぞう]データのように正確[せいかく]に保存[ほぞん]されるのではなく、想起[そうき]するたびに現在[げんざい]の感情[かんじょう]によって再構成[さいこうせい]される。",
                rMt("Human memory is not stored precisely like video data, but reconstructed by present feelings each time it is recalled.", "لا تُخزّن الذاكرة البشرية كالفيديو بدقة بل يُعاد بناؤها وفق مشاعر الحاضر كلما استُدعيت.", "La mémoire se reconstruit à chaque rappel selon nos émotions.", "Erinnerungen werden beim Abruf emotional neu geformt.", "La memoria se reconstruye al recordarla.", "人类记忆并非像影像数据那样精确保存，而是每次回忆时都受当下情绪重构。")),
            ReadingSentence("かつての失敗を成長の糧として語り直すことで、人は自己の歴史を前向きに編み直すこともできるのだ。", "かつての失敗[しっぱい]を成長[せいちょう]の糧[かて]として語[かた]り直[なお]すことで、人[ひと]は自己[じこ]の歴史[れきし]を前向[まえむ]きに編[あ]み直[なお]すこともできるのだ。",
                rMt("By retelling past failures as nourishment for growth, people can positively reweave their personal history.", "بإعادة سرد إخفاقات الماضي كوقود للنمو يستطيع الإنسان نسج تاريخه بإيجابية.", "Relire ses échecs aide à réécrire son histoire.", "Fehler umdeuten hilft, die Lebensgeschichte positiv zu sehen.", "Reinterpretar fallos construye futuro.", "将过往失败重述为成长养分，人也能积极重塑自身历程。")),
            ReadingSentence("他方、無意識の偏見が事実を歪め得る点も自覚し、客観的な記録と照らし合わせる姿勢が欠かせない。", "他方[たほう]、無意識[むいしき]の偏見[へんけん]が事実[じじつ]を歪[ゆが]め得[う]る点[てん]も自覚[じかく]し、客観的[きゃっかんてき]な記録[きろく]と照[て]らし合[あ]わせる姿勢[しせい]が欠[か]かせない。",
                rMt("Yet we must also realize unconscious bias can distort facts and verify memories against objective records.", "في المقابل لا بد من وعي انحيازنا غير الواعي ومقارنة الذكريات بسجلات موضوعية.", "Il faut aussi confronter les souvenirs aux faits objectifs.", "Objektive Aufzeichnungen schützen vor Verzerrung.", "Conviene contrastar con registros.", "同时也须意识到无意识偏见会扭曲事实，离不开与客观记录核对。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("想起", "そうき", "recollection", "استحضار ذكرى"),
            ReadingVocabToken("糧", "かて", "nourishment / fuel", "زاد / وقود"),
            ReadingVocabToken("歪める", "ゆがめる", "to distort", "يشوّه / يحرّف")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How does the text describe human memory recall?", "كيف يصف النص استرجاع الذاكرة البشرية؟", "Comment décrit-il la mémoire ?", "Wie funktioniert Erinnerung?", "¿Cómo funciona?", "文中如何描述人类回忆？"),
                listOf("Reconstructed by current emotions each time", "Frozen identically like a hard drive", "Erased every morning", "Shared by radio"), 0,
                rMt("想起するたびに現在の感情によって再構成される。", "تُعاد صياغتها وفق مشاعر الحاضر.", "Reconstruite par les émotions.", "Emotional neu geformt.", "Reconstruida.", "每次回忆时受当下情绪重构。")
            ),
            ComprehensionQuestion(
                rMt("How can we guard against unconscious bias?", "كيف نحذر من التحيز غير الواعي؟", "Comment éviter les biais ?", "Wie vor Verzerrung schützen?", "¿Cómo evitar sesgos?", "如何防范记忆被无意识偏见扭曲？"),
                listOf("Cross-checking with objective records", "Ignoring notebooks", "Speaking faster", "Sleeping less"), 0,
                rMt("客観的な記録と照らし合わせる。", "مقارنتها بسجلات موضوعية.", "Vérifier via des archives.", "Mit Fakten abgleichen.", "Contrastar registros.", "与客观记录对照核实。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_011", title = "法の下の平等と積極的是正", jlptLevel = JlptLevel.N1,
        difficulty = "Master", topic = "Law · Society", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("「法の下の平等」は形式的同一性を意味するものではなく、合理的根拠のない差別を禁じる原則として解釈される。", "「法[ほう]の下[もと]の平等[びょうどう]」は形式的同一性[けいしきてきどういつせい]を意味[いみ]するものではなく、合理的根拠[ごうりてきこんきょ]のない差別[さべつ]を禁[きん]じる原則[げんそく]として解釈[かいしゃく]される。",
                rMt("'Equality under the law' means not rigid sameness, but prohibiting discrimination lacking rational basis.", "لا تعني المساواة أمام القانون تماثلاً شكلياً جامداً بل حظر التمييز بلا مسوغ منطقي.", "L'égalité prohibe toute discrimination sans fondement rationnel.", "Gleichheit verbietet sachlich unbegründete Diskriminierung.", "Igualdad prohíbe discriminación irracional.", "“法律面前人人平等”并非机械相同，而是禁止无合理依据的歧视。")),
            ReadingSentence("歴史的経緯により生じた構造的格差を是正するため、あえて特別の支援策を講じる議論も広がっている。", "歴史的経緯[れきしてきけいい]により生[しょう]じた構造的格差[こうぞうてきかくさ]を是正[ぜせい]するため、あえて特別[とくべつ]な支援策[しえんさく]を講[こう]じる議論[ぎろん]も広[ひろ]がっている。",
                rMt("Debates are widening over adopting targeted support measures to rectify structural disparities rooted in history.", "تتسع النقاشات حول اعتماد تدابير دعم خاصة لتصحيح التفاوت البنيوي التاريخي.", "On débat d'actions ciblées pour corriger les écarts historiques.", "Gezielte Förderung soll strukturelle Ungleichheit abbauen.", "Se debate apoyo para corregir brechas.", "围绕采取特别支援以纠正历史造成的结构性差距的讨论日益广泛。")),
            ReadingSentence("ただし措置の妥当性と期限については、社会全体で透明な検証を継続することが求められる。", "ただし措置[そち]の妥当性[だとうせい]と期限[きげん]については、社会全体[しゃかいぜんたい]で透明[とうめい]な検証[けんしょう]を継続[けいぞく]することが求[もと]められる。",
                rMt("Yet society as a whole must keep transparently reviewing the validity and duration of such measures.", "غير أن ذلك يتطلب مراجعة شفافة مستمرة لعدالة الإجراءات ومدتها.", "Leur validité et durée exigent un contrôle transparent.", "Wirksamkeit und Frist müssen transparent geprüft werden.", "Urge revisar su validez.", "不过措施的合理性与期限仍需全社会持续透明检验。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("合理的", "ごうりてき", "rational / reasonable", "منطقي / عقلاني"),
            ReadingVocabToken("是正", "ぜせい", "correction / rectification", "تصحيح / تقويم"),
            ReadingVocabToken("妥当性", "だとうせい", "validity / appropriateness", "سلامة / وجاهة")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How is 'equality under the law' interpreted here?", "كيف يُفسَّر مبدأ المساواة أمام القانون هنا؟", "Comment interpréter l'égalité ?", "Wie wird Gleichheit verstanden?", "¿Cómo se entiende?", "文中如何解释“法律面前人人平等”？"),
                listOf("Prohibiting discrimination without rational grounds", "Making everyone wear uniforms", "Banning all taxes", "Using identical ages"), 0,
                rMt("合理的根拠のない差別を禁じる原則。", "حظر التمييز دون مسوغ منطقي.", "Interdire l'arbitraire.", "Keine sachlose Diskriminierung.", "Prohibir lo irracional.", "禁止无合理依据的歧视。")
            ),
            ComprehensionQuestion(
                rMt("What must continue regarding targeted support?", "ما الذي يجب استمراره بشأن تدابير الدعم؟", "Que faut-il maintenir ?", "Was muss bleiben?", "¿Qué continuar?", "针对特别支援措施须持续做什么？"),
                listOf("Transparent review of validity and duration", "Secret extensions forever", "Canceling courts", "Hiding results"), 0,
                rMt("妥当性と期限の透明な検証を継続する。", "مراجعة شفافة لوجاهتها ومدتها.", "Contrôle transparent.", "Transparente Prüfung.", "Revisión transparente.", "持续透明检验其合理性与期限。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_012", title = "生物多様性と生態系サービス", jlptLevel = JlptLevel.N1,
        difficulty = "Master", topic = "Nature · Science", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("湿地やサンゴ礁は単なる美しい景観にとどまらず、水質の浄化や防災といった膨大な恩恵をもたらしている。", "湿地[しっち]やサンゴ礁[しょう]は単[たん]なる美[うつく]しい景観[けいかん]にとどまらず、水質[すいしつ]の浄化[じょうか]や防災[ぼうさい]といった膨大[ぼうだい]な恩恵[おんけい]をもたらしている。",
                rMt("Wetlands and coral reefs are not mere scenery, but deliver vast benefits like water purification and disaster buffering.", "الأراضي الرطبة والشعاب المرجانية تمنحنا فوائد هائلة كتنقية المياه والوقاية من الكوارث.", "Zones humides et récifs purifient l'eau et protègent des crues.", "Feuchtgebiete und Riffe reinigen Wasser und schützen vor Fluten.", "Humedales y arrecifes purifican y protegen.", "湿地与珊瑚礁不止是美景，更提供净化水质与防灾等巨大恩惠。")),
            ReadingSentence("一度損なわれた生態系を元の状態に回復させるには、極めて長い歳月と多大な費用を要する。", "一度損[いちどそこ]なわれた生態系[せいたいけい]を元[もと]の状態[じょうたい]に回復[かいふく]させるには、極[きわ]めて長[なが]い歳月[さいげつ]と多大[ただい]な費用[ひよう]を要[よう]する。",
                rMt("Restoring a damaged ecosystem back to its original state demands extraordinarily long years and steep costs.", "إعادة نظام بيئي تالف لحالته الأصلية تتطلب سنوات طويلة وتكلفة باهظة.", "Restaurer un écosystème prend très longtemps et coûte cher.", "Wiederherstellung braucht enorme Zeit und Kosten.", "Restaurar toma tiempo y dinero.", "受损生态系统想要恢复原状，需要极漫长岁月与高昂成本。")),
            ReadingSentence("開発の利益を評価する際には、こうした見えにくい「自然資本」の価値を経済指標に組み込む視点が不可欠である。", "開発[かいはつ]の利益[りえき]を評価[ひょうか]する際[さい]には、こうした見[み]えにくい「自然資本[しぜんしほん]」の価値[かち]を経済指標[けいざいしひょう]に組[く]み込[こ]む視点[してん]が不可欠[ふかけつ]である。",
                rMt("When weighing development profits, integrating such hidden 'natural capital' into economic metrics is indispensable.", "عند تقييم مكاسب التنمية لا غنى عن إدماج قيمة «رأس المال الطبيعي» في المؤشرات.", "Il faut intégrer le « capital naturel » aux calculs.", "Naturkapital muss in Wirtschaftszahlen einfließen.", "Incluir 'capital natural' es vital.", "评估开发利益时，将这种隐性“自然资本”纳入经济指标不可或缺。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("恩恵", "おんけい", "benefit / blessing", "نعمة / فائدة"),
            ReadingVocabToken("損なう", "そこなう", "to damage / impair", "يُلحق ضرراً"),
            ReadingVocabToken("自然資本", "しぜんしほん", "natural capital", "رأس المال الطبيعي")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What benefit of wetlands and reefs is mentioned?", "أي فائدة ذُكرت للأراضي الرطبة والشعاب؟", "Quel bienfait est cité ?", "Welcher Nutzen?", "¿Qué beneficio?", "文中提到湿地与珊瑚礁带来什么益处？"),
                listOf("Water purification and disaster buffering", "Fast road paving", "Oil production", "Metal smelting"), 0,
                rMt("水質の浄化や防災といった恩恵。", "تنقية المياه والوقاية من الكوارث.", "Purification et protection.", "Wasserreinigung.", "Purificación.", "净化水质与防灾。")
            ),
            ComprehensionQuestion(
                rMt("What should be added to economic metrics?", "ماذا ينبغي إدماجه في المؤشرات الاقتصادية؟", "Qu'intégrer aux indicateurs ?", "Was einbeziehen?", "¿Qué integrar?", "应将什么纳入经济指标？"),
                listOf("The value of natural capital", "Only parking fees", "Paper sizes", "Advertising slogans"), 0,
                rMt("「自然資本」の価値を組み込む。", "قيمة رأس المال الطبيعي.", "Valeur du capital naturel.", "Wert des Naturkapitals.", "Capital natural.", "自然资本的价值。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_013", title = "人工知能と人間の判断", jlptLevel = JlptLevel.N1,
        difficulty = "Master", topic = "Technology · Ethics", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("高度な生成AIは膨大な情報を瞬時に整理し、医療診断や文章作成など多岐にわたる分野で人間の作業を補完する。", "高度[こうど]な生成[せいせい]AIは膨大[ぼうだい]な情報[じょうほう]を瞬時[しゅんじ]に整理[せいり]し、医療診断[いりょうしんだん]や文章作成[ぶんしょうさくせい]など多岐[たき]にわたる分野[ぶんや]で人間[にんげん]の作業[さぎょう]を補完[ほかん]する。",
                rMt("Advanced generative AI organizes vast data instantly, complementing human work across medicine, writing, and more.", "ينظم الذكاء الاصطناعي التوليدي كميات هائلة من البيانات فوراً ويدعم عمل الإنسان.", "L'IA générative trie des données et complète le travail humain.", "Moderne KI ordnet riesige Daten und ergänzt menschliche Arbeit.", "La IA generativa apoya el trabajo humano.", "先进生成式AI瞬时整理海量信息，在医疗诊断、写作等领域补足人力。")),
            ReadingSentence("しかしながら、出力の妥当性や倫理的影響について最終的な責任を負い得るのは人間以外に存在しない。", "しかしながら、出力[しゅつりょく]の妥当性[だとうせい]や倫理的影響[りんりてきえいきょう]について最終的[さいしゅうてき]な責任[せきにん]を負[お]い得[う]るのは人間以外[にんげんいがい]に存在[そんざい]しない。",
                rMt("However, only humans can bear ultimate responsibility for output validity and ethical consequences.", "غير أن الإنسان وحده قادر على تحمّل المسؤولية النهائية عن صحة المخرجات وأخلاقياتها.", "Seul l'humain porte la responsabilité finale.", "Endverantwortung trägt allein der Mensch.", "Solo humanos asumen responsabilidad.", "然而，只有人类能够对输出合理性与伦理影响承担最终责任。")),
            ReadingSentence("利便性に身を委ねるのではなく、批判的思考力を磨いて道具を使いこなすリテラシーこそが問われている。", "利便性[りべんせい]に身[み]を委[ゆだ]ねるのではなく、批判的思考力[ひはんてきしこうりょく]を磨[みが]いて道具[どうぐ]を使[つか]いこなすリテラシーこそが問[と]われている。",
                rMt("Instead of surrendering blindly to convenience, critical-thinking literacy to wield the tool wisely is demanded.", "المطلوب هو مهارة التفكير النقدي لاستخدام الأداة بوعي لا الاستسلام للسهولة.", "Il faut développer l'esprit critique pour bien s'en servir.", "Kritisches Denken im Umgang ist gefragt.", "Urge pensamiento crítico.", "不应盲目依赖便利，而须锤炼批判性思维与驾驭工具的素养。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("多岐にわたる", "たきにわたる", "wide-ranging", "متنوع / متعدد الفروع"),
            ReadingVocabToken("補完", "ほかん", "complementation", "تكملة / مؤازرة"),
            ReadingVocabToken("身を委ねる", "みをゆだねる", "to surrender oneself to", "يستسلم / يسلّم نفسه")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Who alone can bear final responsibility for AI outputs?", "من وحده يتحمل المسؤولية النهائية عن مخرجات الذكاء الاصطناعي؟", "Qui porte la responsabilité finale ?", "Wer trägt Endverantwortung?", "¿Quién responde al final?", "谁能够对AI输出承担最终责任？"),
                listOf("Humans alone", "Cloud servers", "Keyboard springs", "Search ads"), 0,
                rMt("最終的な責任を負い得るのは人間以外に存在しない。", "الإنسان وحده.", "L'humain seul.", "Allein der Mensch.", "Solo humanos.", "只有人类。")
            ),
            ComprehensionQuestion(
                rMt("What skill is asked of users instead of blind reliance?", "أي مهارة مطلوبة بدلاً من الاعتماد الأعمى؟", "Quelle compétence est attendue ?", "Was wird verlangt?", "¿Qué se exige?", "比起盲目依赖，用户须具备什么能力？"),
                listOf("Critical-thinking literacy", "Faster scrolling", "Turning off lights", "Printing every page"), 0,
                rMt("批判的思考力を磨いて使いこなすリテラシー。", "مهارة التفكير النقدي.", "Esprit critique.", "Kritisches Denken.", "Pensamiento crítico.", "批判性思维素养。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_014", title = "老舗の継承と革新", jlptLevel = JlptLevel.N1,
        difficulty = "Master", topic = "Business · Culture", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("数百年続く老舗企業に共通するのは、時代の変化を拒絶するのではなく「変えるべきもの」と「守るべき理念」を峻別する眼差しだ。", "数百年続[すうひゃくねんつづ]く老舗企業[しにせきぎょう]に共通[きょうつう]するのは、時代[じだい]の変化[へんか]を拒絶[きょぜつ]するのではなく「変[か]えるべきもの」と「守[まも]るべき理念[りねん]」を峻別[しゅんべつ]する眼差[まなざ]しだ。",
                rMt("Centuries-old firms share the discernment to separate what must change from core principles worth guarding.", "تشترك الشركات العريقة في قدرتها على التمييز الدقيق بين ما يتغير وما يُصان من مبادئ.", "Les maisons anciennes distinguent ce qui change de leurs valeurs.", "Traditionsfirmen trennen klar Wandelbares von Kernwerten.", "Firmas centenarias separan cambio y esencia.", "百年老字号的共同点在于明辨“应改变之物”与“应坚守理念”。")),
            ReadingSentence("顧客の嗜好や流通網に応じて製法を刷新しつつも、信頼という無形資産には決して手を抜かない。", "顧客[こきゃく]の嗜好[しこう]や流通網[りゅうつうもう]に応[おう]じて製法[せいほう]を刷新[さっしん]しつつも、信頼[しんらい]という無形資産[むけいしさん]には決[けっ]して手[て]を抜[ぬ]かない。",
                rMt("While renewing production to suit evolving tastes and distribution, they never cut corners on trust.", "يجدّدون أساليب التصنيع حسب الذوق لكنهم لا يفرّطون أبداً بأصل الثقة.", "Ils modernisent la méthode sans trahir la confiance.", "Sie modernisieren Verfahren, aber nie zulasten des Vertrauens.", "Innovan sin descuidar confianza.", "顺应客户喜好与渠道革新工艺的同时，绝不怠慢“信任”这一无形资产。")),
            ReadingSentence("伝統とは過去を凍結することではなく、絶えず現在と対話しながら更新され続ける営みなのかもしれない。", "伝統[でんとう]とは過去[かこ]を凍結[とうけつ]することではなく、絶[た]えず現在[げんざい]と対話[たいわ]しながら更新[こうしん]され続[つづ]ける営[いとな]みなのかもしれない。",
                rMt("Tradition is perhaps not freezing the past, but continuously renewing itself in dialogue with the present.", "لعل التقاليد ليست تجميداً للماضي بل تجديد متواصل بالحوار مع الحاضر.", "La tradition est un renouveau continu, pas un passé figé.", "Tradition heißt lebendige Erneuerung im Jetzt.", "Tradición es renovación viva.", "传统或许并非冻结过去，而是在与当下持续对话中不断更新的实践。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("峻別", "しゅんべつ", "sharp distinction", "تمييز حادّ"),
            ReadingVocabToken("無形資産", "むけいしさん", "intangible asset", "أصل غير ملموس"),
            ReadingVocabToken("凍結", "とうけつ", "freezing", "تجميد")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What do centuries-old companies clearly distinguish?", "ما الذي تميّزه الشركات العريقة بدقة؟", "Que distinguent ces entreprises ?", "Was trennen sie klar?", "¿Qué distinguen?", "百年老字号明辨哪两件事？"),
                listOf("What to change vs. core principles to guard", "Daytime vs. nighttime", "Blue vs. green labels", "Paper vs. ink"), 0,
                rMt("変えるべきものと守るべき理念。", "ما يجب تغييره والمبادئ التي تُصان.", "Ce qui change et l'essentiel.", "Wandelbares und Kernwerte.", "Cambio y valores.", "应改变之物与应坚守的理念。")
            ),
            ComprehensionQuestion(
                rMt("How does the author define tradition?", "كيف يعرّف الكاتب التقاليد؟", "Comment définit-il la tradition ?", "Wie wird Tradition definiert?", "¿Cómo define tradición?", "作者如何定义传统？"),
                listOf("Ongoing renewal in dialogue with the present", "Freezing the past untouched", "Ignoring customers", "Copying textbooks"), 0,
                rMt("現在と対話しながら更新され続ける営み。", "تجدّد مستمر بالحوار مع الحاضر.", "Renouveau continu.", "Lebendige Erneuerung.", "Renovación continua.", "在与当下对话中持续更新的实践。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_015", title = "公共空間と孤立の緩和", jlptLevel = JlptLevel.N1,
        difficulty = "Master", topic = "Society · Urban", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("核家族化や単身世帯の増加に伴い、地域社会で誰とも言葉を交わさないまま暮らす孤立が深刻化している。", "核家族化[かくかぞくか]や単身世帯[たんしんせたい]の増加[ぞうか]に伴[ともな]い、地域社会[ちいきしゃかい]で誰[だれ]とも言葉[ことば]を交[か]わさないまま暮[く]らす孤立[こりつ]が深刻化[しんこくか]している。",
                rMt("With nuclear families and solo households rising, social isolation without speaking to neighbors is worsening.", "مع ازدياد الأسر النووية والأفراد المنعزلين تتفاقم العزلة الاجتماعية.", "L'isolement progresse avec la hausse des foyers seuls.", "Isolation wächst durch mehr Single-Haushalte.", "Aumenta el aislamiento social.", "随着核心家庭与独居户增多，在社区不与人交流的孤立现象日趋严重。")),
            ReadingSentence("図書館や公園、商店街のベンチなど、目的がなくとも立ち寄れる「サードプレイス」の存在が注目されている。", "図書館[としょかん]や公園[こうえん]、商店街[しょうてんがい]のベンチなど、目的[もくてき]がなくとも立[た]ち寄[よ]れる「サードプレイス」の存在[そんざい]が注目[ちゅうもく]されている。",
                rMt("'Third places'—libraries, parks, shopping-street benches—where people can drop by freely are gaining focus.", "تحظى «الأماكن الثالثة» كالمكتبات والحدائق ومقاعد الأسواق باهتمام متزايد.", "Les « tiers-lieux » accessibles librement attirent l'attention.", "‚Dritte Orte‘ wie Parks und Bibliotheken werden wichtig.", "Los 'terceros lugares' cobran valor.", "图书馆、公园、商店街长椅等无需特定目的即可驻足的“第三空间”备受瞩目。")),
            ReadingSentence("緩やかなつながりを受け止める器を整えることが、いざという時の互助を支える土台ともなり得る。", "緩[ゆる]やかなつながりを受[う]け止[と]める器[うつわ]を整[ととの]えることが、いざという時[とき]の互助[ごじょ]を支[ささ]える土台[どだい]ともなり得[う]る。",
                rMt("Fostering spaces that hold gentle social ties can become the bedrock supporting mutual aid in emergencies.", "تهيئة أماكن تحتضن الروابط الهادئة تبني قاعدة للتكافل عند الطوارئ.", "Des lieux d'échanges souples soutiennent l'entraide.", "Offene Begegnungsräume stärken gegenseitige Hilfe.", "Espacios abiertos fomentan apoyo mutuo.", "营造容纳宽松社交纽带的场所，也能成为危急时刻守望相助的根基。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("単身世帯", "たんしんせたい", "single-person household", "أسرة من شخص واحد"),
            ReadingVocabToken("緩やか", "ゆるやか", "gentle / loose", "هادئ / مرن"),
            ReadingVocabToken("互助", "ごじょ", "mutual aid", "تكافل متبادل")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What is an example of a 'third place'?", "ما مثال «المكان الثالث» في النص؟", "Quel est un « tiers-lieu » ?", "Was ist ein Dritter Ort?", "¿Qué es un tercer lugar?", "文中“第三空间”的例子是什么？"),
                listOf("Libraries, parks, and street benches", "Locked vaults", "Private offices only", "Airport runways"), 0,
                rMt("図書館や公園、商店街のベンチ。", "المكتبات والحدائق ومقاعد الأسواق.", "Bibliothèques, parcs, bancs.", "Bibliotheken und Parks.", "Bibliotecas y parques.", "图书馆、公园与商店街长椅。")
            ),
            ComprehensionQuestion(
                rMt("What can gentle social ties support in emergencies?", "ماذا تدعم الروابط المرنة عند الطوارئ؟", "Que soutiennent ces liens ?", "Was stützen sie?", "¿Qué apoyan?", "宽松的社交纽带在紧急时刻能支撑什么？"),
                listOf("Mutual aid among neighbors", "Faster inflation", "Higher fences", "Longer queues"), 0,
                rMt("いざという時の互助を支える。", "التكافل والمساعدة المتبادلة.", "L'entraide.", "Gegenseitige Hilfe.", "Ayuda mutua.", "危急时刻的守望相助。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_016", title = "歴史資料のデジタル保存", jlptLevel = JlptLevel.N1,
        difficulty = "Master", topic = "History · Technology", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("古文書や脆弱な写真資料は経年劣化を免れず、災害や湿度変化によって永久に失われる恐れがある。", "古文書[こもんじょ]や脆弱[ぜいじゃく]な写真資料[しゃしんしりょう]は経年劣化[けいねんれっか]を免[まぬが]れず、災害[さいがい]や湿度変化[しつどへんか]によって永久[えいきゅう]に失[うしな]われる恐[おそ]れがある。",
                rMt("Old manuscripts and fragile photos cannot escape aging and risk permanent loss from disasters or humidity.", "المخطوطات والصور الهشة معرّضة للتلف بفعل الزمن والرطوبة والكوارث.", "Manuscrits et photos fragiles risquent de disparaître.", "Alte Dokumente drohen durch Zeit und Feuchte zu verfallen.", "Documentos antiguos corren peligro.", "古文书与脆弱照片难以避免老化，恐因灾害与湿度变化永久消失。")),
            ReadingSentence("高精細スキャンによるアーカイブ化が進むことで、遠方の研究者も実物を傷めることなく閲覧可能となった。", "高精細[こうせいさい]スキャンによるアーカイブ化[か]が進[すす]むことで、遠方[えんぽう]の研究者[けんきゅうしゃ]も実物[じつぶつ]を傷[いた]めることなく閲覧可能[えつらんかのう]となった。",
                rMt("High-resolution digital archiving lets distant scholars inspect materials without harming originals.", "تتيح الأرشفة الرقمية الدقيقة للباحثين الاطلاع عن بُعد دون إتلاف الأصل.", "La numérisation protège l'original tout en élargissant l'accès.", "Scans ermöglichen Fernzugang ohne Originalschäden.", "El escaneo cuida originales.", "高精度数字归档让远方学者无需损毁实物即可查阅。")),
            ReadingSentence("一方で、記憶媒体そのものの寿命やデータ形式の陳腐化への継続的な対策が新たな課題となっている。", "一方[いっぽう]で、記憶媒体[きおくばいたい]そのものの寿命[じゅみょう]やデータ形式[けいしき]の陳腐化[ちんぷか]への継続的[けいぞくてき]な対策[たいさく]が新[あら]たな課題[かだい]となっている。",
                rMt("Meanwhile, countering storage-media lifespan limits and obsolete file formats poses a new ongoing challenge.", "غير أن عمر وسائط التخزين وتقادم صيغ البيانات يطرحان تحدياً جديداً.", "Obsolescence des formats et supports pose un défi neuf.", "Datenformate und Speichermedien veralten jedoch.", "La obsolescencia es otro reto.", "另一方面，存储介质寿命与数据格式过时成为新的持续挑战。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("脆弱", "ぜいじゃく", "fragile / vulnerable", "هشّ / ضعيف"),
            ReadingVocabToken("閲覧", "えつらん", "inspection / viewing", "اطلاع / مطالعة"),
            ReadingVocabToken("陳腐化", "ちんぷか", "obsolescence", "تقادم / اندثار")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Why is high-res scanning valuable for scholars?", "لماذا يفيد المسح الرقمي عالي الدقة الباحثين؟", "Pourquoi numériser ?", "Warum sind Scans nützlich?", "¿Para qué escanear?", "高精度扫描对研究者有何价值？"),
                listOf("Distant access without damaging originals", "Making paper thicker", "Erasing dates", "Changing ink color"), 0,
                rMt("実物を傷めることなく遠方から閲覧可能。", "الاطلاع عن بُعد دون إتلاف الأصل.", "Accès sans abîmer l'original.", "Ohne Schaden nutzbar.", "Sin dañar originales.", "不损毁实物即可远程查阅。")
            ),
            ComprehensionQuestion(
                rMt("What new challenge arises with digital archives?", "ما التحدي الجديد للأرشيف الرقمي؟", "Quel nouveau défi ?", "Welche neue Hürde?", "¿Qué reto surge?", "数字归档面临什么新挑战？"),
                listOf("Media lifespan and obsolete data formats", "Too few clouds", "Heavy bookshelves", "No scissors"), 0,
                rMt("媒体の寿命やデータ形式の陳腐化。", "عمر الوسائط وتقادم الصيغ.", "Obsolescence des formats.", "Veraltete Formate.", "Formatos obsoletos.", "存储介质寿命与格式过时。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_017", title = "医療とインフォームドコンセント", jlptLevel = JlptLevel.N1,
        difficulty = "Master", topic = "Medicine · Ethics", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("現代医療では、医師が治療方針を一方的に決定するのではなく、十分な説明のうえで患者の同意を得る姿勢が重視される。", "現代医療[げんだいいりょう]では、医師[いし]が治療方針[ちりょうほうしん]を一方的[いっぽうてき]に決定[けってい]するのではなく、十分[じゅうぶん]な説明[せつめい]のうえで患者[かんじゃ]の同意[どうい]を得[え]る姿勢[しせい]が重視[じゅうし]される。",
                rMt("In modern medicine, obtaining informed patient consent after clear explanation matters over unilateral physician decisions.", "في الطب الحديث يُقدَّم شرح كافٍ وموافقة المريض بدلاً من القرار الأحادي.", "Le consentement éclairé remplace la décision unilatérale.", "Aufgeklärte Einwilligung ersetzt einseitige Vorgaben.", "Importa el consentimiento informado.", "现代医疗重视充分说明后取得患者同意，而非医生单方面决定。")),
            ReadingSentence("効果だけでなく副作用や代替案も平易な言葉で共有することで、患者自身が納得して人生の選択を行える。", "効果[こうか]だけでなく副作用[ふくさよう]や代替案[だいたいあん]も平易[へいい]な言葉[ことば]で共有[きょうゆう]することで、患者自身[かんじゃじしん]が納得[なっとく]して人生[じんせい]の選択[せんたく]を行[おこな]える。",
                rMt("Sharing side effects and alternatives in plain language lets patients make informed choices for their own lives.", "مشاركة الآثار الجانبية والبدائل بلغة ميسرة تمكّن المريض من اختيار مصيره باقتناع.", "Exposer effets et alternatives permet un choix libre.", "Klare Info über Risiken ermöglicht freie Wahl.", "Explicar alternativas ayuda a decidir.", "用通俗语言告知副作用及替代方案，让患者安心做出人生选择。")),
            ReadingSentence("医療現場における対話とは、信頼関係を醸成し尊厳を守るための要である。", "医療現場[いりょうげんば]における対話[たいわ]とは、信頼関係[しんらいかんけい]を醸成[じょうせい]し尊厳[そんげん]を守[まも]るための要[かなめ]である。",
                rMt("Dialogue in healthcare is the linchpin that fosters trust and safeguards human dignity.", "الحوار في الرعاية الطبية هو حجر الأساس لبناء الثقة وصون الكرامة.", "Le dialogue protège la confiance et la dignité.", "Dialog wahrt Vertrauen und Würde.", "El diálogo cuida dignidad.", "医疗现场的对话是培育信任关系、捍卫尊严的关键。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("代替案", "だいたいあん", "alternative plan", "خطة بديلة"),
            ReadingVocabToken("醸成", "じょうせい", "fostering / cultivating", "تنمية / ترسيخ"),
            ReadingVocabToken("尊厳", "そんげん", "dignity", "كرامة")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What should doctors share besides treatment benefits?", "ماذا يجب على الطبيب مشاركته إلى جانب الفوائد؟", "Que partager en plus ?", "Was noch teilen?", "¿Qué más informar?", "除疗效外医生还应告知什么？"),
                listOf("Side effects and alternatives in plain language", "Only hospital budgets", "Secret journals", "Parking fines"), 0,
                rMt("副作用や代替案を平易な言葉で共有する。", "الآثار الجانبية والبدائل بلغة بسيطة.", "Effets et alternatives.", "Nebenwirkungen und Alternativen.", "Efectos y alternativas.", "用通俗语言告知副作用和替代方案。")
            ),
            ComprehensionQuestion(
                rMt("What does healthcare dialogue protect?", "ما الذي يحميه الحوار في المجال الطبي؟", "Que protège le dialogue ?", "Was schützt Dialog?", "¿Qué protege?", "医疗对话捍卫什么？"),
                listOf("Trust and human dignity", "Paper ink", "Clinic posters", "Waiting chairs"), 0,
                rMt("信頼関係を醸成し尊厳を守る。", "الثقة والكرامة الإنسانية.", "Confiance et dignité.", "Vertrauen und Würde.", "Confianza y dignidad.", "信任与人的尊严。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_018", title = "気候変動と適応策", jlptLevel = JlptLevel.N1,
        difficulty = "Master", topic = "Environment · Policy", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("温室効果ガスの排出を抑える「緩和策」を徹底しても、一定の気候変動はもはや避け難い段階に入っている。", "温室効果[おんしつこうか]ガスの排出[はいしゅつ]を抑[おさ]える「緩和策[かんわさく]」を徹底[てってい]しても、一定[いってい]の気候変動[きこうへんどう]はもはや避[さ]け難[がた]い段階[だんかい]に入[はい]っている。",
                rMt("Even with rigorous mitigation curbing emissions, a degree of climate change is now unavoidable.", "حتى مع صرامة خفض الانبعاثات بات قدر من تغيّر المناخ محتوماً.", "Même en limitant les émissions, un changement reste inévitable.", "Trotz Klimaschutz sind gewisse Folgen unvermeidlich.", "Incluso mitigando, habrá cambios.", "即使彻底推行减排缓解策，某种程度的气候变化已难以避免。")),
            ReadingSentence("ゆえに堤防の強化や暑さに強い作物の育成といった「適応策」の重要性が高まっている。", "ゆえに堤防[ていぼう]の強化[きょうか]や暑[あつ]さに強[つよ]い作物[さくもつ]の育成[いくせい]といった「適応策[てきおうさく]」の重要性[じゅうようせい]が高[たか]まっている。",
                rMt("Hence 'adaptation'—reinforcing levees and breeding heat-tolerant crops—is growing increasingly vital.", "لذا تتعاظم أهمية «التكيّف» كتعزيز السدود وتطوير محاصيل مقاومة للحرارة.", "L'adaptation (digues, cultures résistantes) gagne en urgence.", "Anpassung wie Deiche und robuste Pflanzen wird wichtiger.", "La adaptación cobra urgencia.", "因此加固堤坝、培育耐热作物等“适应策”愈发重要。")),
            ReadingSentence("緩和と適応の双方を均衡よく進め、次世代の被害を最小限に食い止める責務が我々にはある。", "緩和[かんわ]と適応[てきおう]の双方[そうほう]を均衡[きんこう]よく進[すす]め、次世代[じせだい]の被害[ひがい]を最小限[さいしょうげん]に食[く]い止[と]める責務[せきむ]が我々[われわれ]にはある。",
                rMt("We bear a duty to balance both mitigation and adaptation to minimize harm for future generations.", "علينا الموازنة بين التخفيف والتكيّف لتقليص أضرار الأجيال القادمة.", "Équilibrer atténuation et adaptation est notre devoir.", "Wir müssen Schutz und Anpassung ausbalancieren.", "Equilibrar mitigación y adaptación.", "我们有责任兼顾缓解与适应，将下一代受灾降至最低。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("緩和策", "かんわさく", "mitigation measure", "إجراءات التخفيف"),
            ReadingVocabToken("堤防", "ていぼう", "levee / embankment", "سد / حاجز نهري"),
            ReadingVocabToken("均衡", "きんこう", "balance / equilibrium", "توازن")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What is an example of an 'adaptation' measure?", "ما مثال إجراءات «التكيّف» في النص؟", "Exemple d'adaptation ?", "Beispiel für Anpassung?", "¿Ejemplo de adaptación?", "文中“适应策”的例子是什么？"),
                listOf("Stronger levees and heat-tolerant crops", "Burning coal faster", "Building taller garages", "Closing parks"), 0,
                rMt("堤防の強化や暑さに強い作物の育成。", "تعزيز السدود والمحاصيل المقاومة للحرارة.", "Digues et cultures résistantes.", "Deiche und robuste Pflanzen.", "Diques y cultivos.", "加固堤坝与培育耐热作物。")
            ),
            ComprehensionQuestion(
                rMt("What should we balance to protect future generations?", "بين ماذا ينبغي الموازنة لحماية الأجيال القادمة؟", "Que faut-il équilibrer ?", "Was ausbalancieren?", "¿Qué equilibrar?", "为减少下一代损失应平衡哪两项？"),
                listOf("Mitigation and adaptation", "Cars and planes", "Coffee and tea", "Summer and winter"), 0,
                rMt("緩和と適応の双方を均衡よく進める。", "التخفيف والتكيّف معاً.", "Atténuation et adaptation.", "Schutz und Anpassung.", "Mitigación y adaptación.", "缓解策与适应策。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_019", title = "メディアリテラシーと検証", jlptLevel = JlptLevel.N1,
        difficulty = "Master", topic = "Media · Education", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("SNSの普及により誰もが発信者になれる時代には、刺激的な見出しほど拡散されやすい傾向がある。", "SNSの普及[ふきゅう]により誰[だれ]もが発信者[はっしんしゃ]になれる時代[じだい]には、刺激的[しげきてき]な見出[みだ]しほど拡散[かくさん]されやすい傾向[けいこう]がある。",
                rMt("In an era when anyone can broadcast on social media, sensational headlines tend to spread fastest.", "في عصر يغدو فيه الجميع ناشراً، تنتشر العناوين المثيرة بسرعة أكبر.", "Sur les réseaux, les titres chocs se diffusent vite.", "Reißerische Titel verbreiten sich im Netz besonders rasch.", "Los titulares impactantes se viralizan.", "人人都能发声的社交时代，越刺激的标题越容易扩散。")),
            ReadingSentence("情報の真偽を見抜くには、一次情報源に遡り、複数の独立した報道と照合する習慣が不可欠だ。", "情報[じょうほう]の真偽[しんぎ]を見抜[みぬ]くには、一次情報源[いちじじょうほうげん]に遡[さかのぼ]り、複数[ふくすう]の独立[どくりつ]した報道[ほうどう]と照合[しょうごう]する習慣[しゅうかん]が不可欠[ふかけつ]だ。",
                rMt("Judging truth requires tracing primary sources and cross-checking multiple independent reports.", "للتحقق من الصدق لا بد من الرجوع للمصدر الأولي ومقارنة تقارير مستقلة.", "Vérifier exige sources primaires et médias indépendants.", "Wahrheitsprüfung braucht Primärquellen und Abgleich.", "Verificar exige fuentes primarias.", "辨别信息真伪必须追溯一手信源并核对多家独立报道。")),
            ReadingSentence("感情的な反応を一旦保留し、冷静に立ち止まる姿勢が、誤情報の連鎖を断つ第一歩となる。", "感情的[かんじょうてき]な反応[はんのう]を一旦保留[いったんほりゅう]し、冷静[れいせい]に立[た]ち止[ど]まる姿勢[しせい]が、誤情報[ごじょうほう]の連鎖[れんさ]を断[た]つ第一歩[だいいっぽ]となる。",
                rMt("Pausing emotional impulses and stepping back calmly is the first step to breaking misinformation chains.", "تأجيل الانفعال والتريث بهدوء هما الخطوة الأولى لكسر سلسلة الأخبار المضللة.", "Suspendre l'émotion brise la chaîne de désinformation.", "Ruhe bewahren stoppt Falschmeldungen.", "Frenar la emoción rompe bulos.", "暂缓情绪反应并冷静停步，是斩断误导信息链的第一步。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("拡散", "かくさん", "viral spread", "انتشار واسع"),
            ReadingVocabToken("照合", "しょうごう", "cross-checking", "مقارنة / مطابقة"),
            ReadingVocabToken("保留", "ほりゅう", "deferral / pausing", "تعليق / تريّث")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How should readers verify suspicious news?", "كيف يتحقق القارئ من صدق الأخبار؟", "Comment vérifier une info ?", "Wie prüfen?", "¿Cómo verificar?", "应如何核实信息真伪？"),
                listOf("Trace primary sources and cross-check independent reports", "Share immediately first", "Read only headlines", "Trust anonymous icons"), 0,
                rMt("一次情報源に遡り複数の独立した報道と照合。", "الرجوع للمصدر الأولي ومقارنة التقارير.", "Sources primaires et recoupement.", "Primärquellen prüfen.", "Fuentes primarias.", "追溯一手信源并核对独立报道。")
            ),
            ComprehensionQuestion(
                rMt("What breaks the chain of misinformation first?", "ما الخطوة الأولى لقطع سلسلة التضليل؟", "Quel est le premier pas ?", "Was hilft zuerst?", "¿Qué frena primero?", "斩断错误信息链的第一步是什么？"),
                listOf("Pausing emotional reactions calmly", "Posting faster replies", "Using louder fonts", "Closing dictionaries"), 0,
                rMt("感情的な反応を保留し冷静に立ち止まる。", "تريث هادئ وتأجيل رد الفعل الانفعالي.", "Garder son calme.", "Ruhig innehalten.", "Calma antes de actuar.", "暂缓情绪反应并冷静下来。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1_020", title = "静寂を取り戻す読書体験", jlptLevel = JlptLevel.N1,
        difficulty = "Master", topic = "Literature · Reflection", estimatedMinutes = 5,
        sentences = listOf(
            ReadingSentence("通知や速報に絶えず思考を中断される日常にあって、長編小説に没頭する時間はますます希少になっている。", "通知[つうち]や速報[そくほう]に絶[た]えず思考[しこう]を中断[ちゅうだん]される日常[にちじょう]にあって、長編小説[ちょうへんしょうせつ]に没頭[ぼっとう]する時間[じかん]はますます希少[きしょう]になっている。",
                rMt("Amid daily alerts interrupting thought, losing oneself in a long novel has grown increasingly rare.", "وسط الإشعارات اليومية بات الاستغراق في رواية طويلة نادراً على نحو متزايد.", "S'immerger dans un long roman devient rare.", "Versinken in einem Roman ist heute selten geworden.", "Sumergirse en novelas es raro.", "在通知与快讯不断打断思绪的日常中，沉浸于长篇小说愈发难得。")),
            ReadingSentence("ページをめくりながら登場人物の葛藤を追体験する過程は、他者への繊細な想像力を養う。", "ページをめくりながら登場人物[とうじょうじんぶつ]の葛藤[かっとう]を追体験[ついたいけん]する過程[かてい]は、他者[たしゃ]への繊細[せんさい]な想像力[そうぞうりょく]を養[やしな]う。",
                rMt("Reliving characters' inner conflicts page by page cultivates delicate empathy for others.", "معايشة صراعات الشخصيات صفحة بعد صفحة تنمّي خيالنا المتعاطف مع الآخرين.", "Vivre les dilemmes des héros nourrit l'empathie.", "Konflikte mitzufühlen schult Einfühlung.", "Sentir conflictos crea empatía.", "逐页体验人物内心冲突的过程，培养对他人的细腻共情。")),
            ReadingSentence("効率化を至上命題とする社会でも、あえて立ち止まり思索を深める静寂のひとときは、心の均衡を保つ糧である。", "効率化[こうりつか]を至上命題[しじょうめいだい]とする社会[しゃかい]でも、あえて立[た]ち止[ど]まり思索[しさく]を深[ふか]める静寂[せいじゃく]のひとときは、心[こころ]の均衡[きんこう]を保[たも]つ糧[かて]である。",
                rMt("Even in an efficiency-obsessed society, quiet moments of reflection nourish mental balance.", "حتى في مجتمع يقدّس الكفاءة، تظل لحظات الصمت والتأمل غذاءً لتوازن النفس.", "Même vouée à l'efficacité, la solitude réfléchie équilibre l'esprit.", "Stille Momente wahren selbst heute seelisches Gleichgewicht.", "El silencio equilibra la mente.", "即使在效率至上的社会里，停下脚步沉思的静谧时刻也是保持内心平衡的食粮。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("希少", "きしょう", "rare / scarce", "نادر"),
            ReadingVocabToken("葛藤", "かっとう", "inner conflict", "صراع داخلي"),
            ReadingVocabToken("至上命題", "しじょうめいだい", "supreme imperative", "مطلب أسمى")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What skill does reading novels cultivate?", "أي قدرة تنمّيها قراءة الروايات الطويلة؟", "Que cultive le roman ?", "Was fördert Lesen?", "¿Qué cultiva leer?", "阅读长篇小说培养什么能力？"),
                listOf("Delicate empathy for others", "Faster texting thumbs", "Shorter attention spans", "Loud speeches"), 0,
                rMt("他者への繊細な想像力を養う。", "القدرة على التعاطف مع الآخرين.", "Empathie fine.", "Feines Einfühlungsvermögen.", "Empatía.", "培养对他人的细腻共情。")
            ),
            ComprehensionQuestion(
                rMt("What do quiet moments preserve even in an efficient society?", "ماذا تحفظ لحظات السكون وسط هوس الكفاءة؟", "Que préserve le silence ?", "Was bewahrt Stille?", "¿Qué preserva el silencio?", "静谧思考时刻在效率社会中维护什么？"),
                listOf("Mental balance", "Airport schedules", "Battery charge", "Streetlights"), 0,
                rMt("心の均衡を保つ糧である。", "توازن النفس والقلب.", "Équilibre mental.", "Seelisches Gleichgewicht.", "Equilibrio mental.", "维护内心的平衡。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_004", title = "認識論と知の限界", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Philosophy · Epistemology", estimatedMinutes = 6,
        sentences = listOf(
            ReadingSentence("我々が「客観的現実」と呼び慣わすものは、果たして感覚器官の制約から完全に自由であり得るのだろうか。", "我々[われわれ]が「客観的現実[きゃっかんてきげんじつ]」と呼[よ]び慣[な]わすものは、果[は]たして感覚器官[かんかくきかん]の制約[せいやく]から完全[かんぜん]に自由[じゆう]であり得[え]るのだろうか。",
                rMt("Can what we habitually call 'objective reality' ever be wholly free from the constraints of our sensory organs?", "هل يمكن لما اعتدنا تسميته «الواقع الموضوعي» أن يتحرر تماماً من قيود حواسنا؟", "Ce que nous appelons réalité objective est-il libre des limites sensorielles ?", "Kann sogenannte objektive Realität frei von Sinnesgrenzen sein?", "¿Puede la realidad objetiva liberarse de nuestros sentidos?", "我们惯常称为“客观现实”的事物，果真能完全摆脱感官的制约吗？")),
            ReadingSentence("認識主体が対象を切り取る際に介在する言語や先入観は、真理の像を微妙に屈折させるプリズムに他ならない。", "認識主体[にんしきしゅたい]が対象[たいしょう]を切[き]り取[と]る際[さい]に介在[かいざい]する言語[げんご]や先入観[せんにゅうかん]は、真理[しんり]の像[ぞう]を微妙[びみょう]に屈折[くっせつ]させるプリズムに他[ほか]ならない。",
                rMt("Language and preconceptions intervening as the knowing subject frames its object act as nothing less than a prism refracting truth.", "اللغة والأحكام المسبقة التي تتوسط إدراك الذات للموضوع ليست سوى منشور يغيّر انعكاس الحقيقة.", "Langage et préjugés agissent comme un prisme réfractant la vérité.", "Sprache und Vorurteile wirken wie ein Prisma, das Wahrheit bricht.", "Lenguaje y prejuicios refractan la imagen de la verdad.", "认识主体在截取对象时介入的语言与先入之见，无异于微妙折射真理之像的棱镜。")),
            ReadingSentence("したがって知の謙虚さとは、無知への屈服ではなく、自らの認識枠組みを絶えず吟味し続ける知的誠実さの証左なのである。", "したがって知[ち]の謙虚[けんきょ]さとは、無知[むち]への屈服[くっぷく]ではなく、自[みずか]らの認識枠組[にんしきわくぐ]みを絶[た]えず吟味[ぎんみ]し続[つづ]ける知的誠実[ちてきせいじつ]さの証左[しょうさ]なのである。",
                rMt("Epistemic humility is therefore not surrender to ignorance, but proof of intellectual honesty that continually scrutinizes its own framework.", "فالتواضع المعرفي ليس استسلاماً للجهل، بل برهان على نزاهة فكرية تمحّص أطرها باستمرار.", "L'humilité épistémique est une honnêteté intellectuelle critique.", "Erkenntnisbescheidenheit beweist geistige Redlichkeit und Selbstprüfung.", "La humildad epistémica demuestra honestidad intelectual.", "因此，知识的谦逊并非向无知屈服，而是不断审视自身认知框架的智识诚实之证。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("認識主体", "にんしきしゅたい", "knowing subject", "الذات العارفة"),
            ReadingVocabToken("屈折", "くっせつ", "refraction / distortion", "انكسار / انحراف"),
            ReadingVocabToken("証左", "しょうさ", "proof / evidence", "دليل / برهان")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What metaphor describes language and preconceptions in perception?", "ما الاستعارة المستخدمة لوصف دور اللغة والأحكام المسبقة في الإدراك؟", "Quelle métaphore décrit le langage ?", "Welche Metapher beschreibt Sprache?", "¿Qué metáfora describe el lenguaje?", "文中用什么比喻来形容语言和先入之见？"),
                listOf("A prism that subtly refracts truth", "A sealed iron vault", "A blank wooden table", "A broken compass"), 0,
                rMt("真理の像を微妙に屈折させるプリズムに他ならない。", "منشور يغيّر انعكاس صورة الحقيقة بدقة.", "Un prisme réfractant la vérité.", "Ein Prisma, das Wahrheit bricht.", "Un prisma que refracta la verdad.", "微妙折射真理之像的棱镜。")
            ),
            ComprehensionQuestion(
                rMt("How does the author define epistemic humility?", "كيف يعرّف الكاتب التواضع المعرفي؟", "Comment l'auteur définit-il l'humilité ?", "Wie wird Bescheidenheit definiert?", "¿Cómo se define la humildad?", "作者如何定义知识的谦逊？"),
                listOf("Surrendering all curiosity", "Intellectual honesty examining one's own framework", "Rejecting all scientific evidence", "Memorizing slogans blindly"), 1,
                rMt("自らの認識枠組みを絶えず吟味し続ける知的誠実さの証左。", "نزاهة فكرية تفحص أطر إدراكها باستمرار.", "Honnêteté examinant son propre cadre.", "Selbstprüfung des eigenen Rahmens.", "Honestidad que revisa su marco.", "不断审视自身认知框架的智识诚实。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_005", title = "『源氏物語』と『枕草子』の美意識", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Classical · Literature", estimatedMinutes = 7,
        sentences = listOf(
            ReadingSentence("平安王朝文学を双璧として支える『源氏物語』と『枕草子』は、それぞれ「もののあはれ」と「をかし」という対照的な美意識を体現する。", "平安王朝文学[へいあんおうちょうぶんがく]を双璧[そうへき]として支[ささ]える『源氏物語[げんじものがたり]』と『枕草子[まくらのそうし]』は、それぞれ「もののあはれ」と「をかし」という対照的[たいしょうてき]な美意識[びいしき]を体現[たいげん]する。",
                rMt("The Twin Pillars of Heian court literature—The Tale of Genji and The Pillow Book—embody the contrasting aesthetics of mono no aware and okashi.", "تمثل «حكاية غينجي» و«كتاب الوسادة»، ركيزتا أدب بلاط هييان، جماليتَي «مونو نو أوارِه» و«أوكاشي» المتقابلتين.", "Le Dit du Genji et les Notes de chevet incarnent mono no aware et okashi.", "Genji und Kopfkissenbuch verkörpern mono no aware und okashi.", "Genji y el Libro de la Almohada encarnan estéticas opuestas.", "支撑平安王朝文学的双璧《源氏物语》与《枕草子》，分别体现了“物哀”与“风趣”两种对比鲜明的美学意识。")),
            ReadingSentence("前者が無常の世に響き合う繊細な情動や哀愁を深く掘り下げるのに対し、後者は鋭利な観察眼で日常の機微と知的悦楽を切り取る。", "前者[ぜんしゃ]が無常[むじょう]の世[よ]に響[ひび]き合[あ]う繊細[せんさい]な情動[じょうどう]や哀愁[あいしゅう]を深[ふか]く掘[ほ]り下[さ]げるのに対[たい]し、後者[こうしゃ]は鋭利[えいり]な観察眼[かんさつがん]で日常[にちじょう]の機微[きび]と知的悦楽[ちてきえつらく]を切[き]り取[と]る。",
                rMt("Whereas the former delves into delicate pathos and sorrow resonating with impermanence, the latter sharply captures everyday nuances and intellectual delight.", "فبينما تغوص الأولى في عاطفة رقيقة وشجن يتردّد صداه مع الزوال، تلتقط الثانية دقائق اليومي والبهجة الذهنية بعين حادة.", "L'un creuse la mélancolie, l'autre saisit la finesse du quotidien.", "Ersteres vertieft Melancholie, letzteres scharfsinnige Alltagslust.", "Uno ahonda en la nostalgia; el otro capta matices ingeniosos.", "前者深挖与无常之世共鸣的细腻情感与哀愁，后者以锐利洞察力截取日常微妙之处与智识愉悦。")),
            ReadingSentence("情念の陰翳と機知の煌めきが織りなすこの二重奏こそ、千年の時を超えて日本文学の感性を規定し続けてきたのである。", "情念[じょうねん]の陰翳[いんえい]と機知[きち]の煌[きら]めきが織[お]りなすこの二重奏[にじゅうそう]こそ、千年[せんねん]の時[とき]を超[こ]えて日本文学[にほんぶんがく]の感性[かんせい]を規定[きてい]し続[つづ]けてきたのである。",
                rMt("This duet woven from shadowed emotion and sparkling wit has continued to shape Japanese literary sensibility across a millennium.", "هذا الثنائي المنسوج من ظلال العاطفة وبريق الفطنة ظلّ يشكّل الذائقة الأدبية اليابانية لأكثر من ألف عام.", "Ce duo d'ombres et d'esprit façonne la sensibilité littéraire depuis mille ans.", "Dieses Duett aus Pathos und Witz prägt die Literatur seit tausend Jahren.", "Este dúo define la sensibilidad literaria desde hace mil años.", "情感的幽影与机智的闪光交织而成的二重奏，跨越千年持续塑造着日本文学的感性。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("双璧", "そうへき", "twin masterpieces / peers", "توأمان / قمتان"),
            ReadingVocabToken("機微", "きび", "subtle workings / nuances", "دقائق / لطائف"),
            ReadingVocabToken("陰翳", "いんえい", "shadow / nuance", "ظل / تدرّج")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How does The Pillow Book (okashi) contrast with The Tale of Genji?", "كيف تختلف جمالية «كتاب الوسادة» عن «حكاية غينجي»؟", "Comment diffère le Livre de chevet ?", "Wie unterscheidet sich das Kopfkissenbuch?", "¿En qué difiere el Libro de la Almohada?", "《枕草子》与《源氏物语》有何对比？"),
                listOf("It focuses purely on military tactics", "It captures everyday nuance and wit with sharp observation", "It avoids observing daily life", "It rejects all aesthetic judgment"), 1,
                rMt("鋭利な観察眼で日常の機微と知的悦楽を切り取る。", "تلتقط دقائق الحياة اليومية والبهجة الذهنية بعين حادة.", "Elle saisit les nuances quotidiennes.", "Scharfe Beobachtung des Alltags.", "Capta matices cotidianos.", "以锐利观察力捕捉日常微妙与智识愉悦。")
            ),
            ComprehensionQuestion(
                rMt("What aesthetic is associated with The Tale of Genji?", "ما الجمالية المقترنة بـ «حكاية غينجي»؟", "Quelle esthétique est liée au Genji ?", "Welche Ästhetik gehört zu Genji?", "¿Qué estética se asocia a Genji?", "《源氏物语》体现的美学意识是什么？"),
                listOf("Mono no aware (pathos of impermanence)", "Industrial minimalism", "Satirical comedy", "Hyperrealism"), 0,
                rMt("『源氏物語』は「もののあはれ」を体現する。", "تجسّد جمالية «مونو نو أوارِه».", "Elle incarne mono no aware.", "Sie verkörpert mono no aware.", "Encarna mono no aware.", "体现“物哀”美学。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_006", title = "立憲主義と権力分立の理念", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Law · Constitutionalism", estimatedMinutes = 7,
        sentences = listOf(
            ReadingSentence("立憲主義の本旨は、単なる統治機構の設計図を定めることにとどまらず、国家権力を法によって拘束し個人の基本的人権を擁護する点にある。", "立憲主義[りっけんしゅぎ]の本旨[ほんし]は、単[たん]なる統治機構[とうちきこう]の設計図[せっけいず]を定[さだ]めることにとどまらず、国家権力[こっかけんりょく]を法[ほう]によって拘束[こうそく]し個人[こじん]の基本的人権[きほんてきじんけん]を擁護[ようご]する点[てん]にある。",
                rMt("The essence of constitutionalism lies not merely in blueprinting governance, but in binding state power by law to safeguard fundamental human rights.", "لا يقتصر جوهر الدستورية على رسم هيكل الحكم، بل يكمن في تقييد سلطة الدولة بالقانون لحماية الحقوق الأساسية للأفراد.", "Le constitutionnalisme lie le pouvoir par le droit pour protéger les droits humains.", "Konstitutionalismus bindet Staatsgewalt ans Recht zum Schutz der Grundrechte.", "El constitucionalismo limita el poder para proteger derechos.", "立宪主义的宗旨不仅在于规定统治机构蓝图，更在于以法律约束国家权力、捍卫个人基本人权。")),
            ReadingSentence("ゆえに立法・行政・司法の三権が互いに抑制と均衡を保つ権力分立の仕組みは、専断の危険に対する不可欠な防波堤として機能する。", "ゆえに立法[りっぽう]・行政[ぎょうせい]・司法[しほう]の三権[さんけん]が互[たが]いに抑制[よくせい]と均衡[きんこう]を保[たも]つ権力分立[けんりょくぶんりつ]の仕組[しく]みは、専断[せんだん]の危険[きけん]に対[たい]する不可欠[ふかけつ]な防波堤[ぼうはてい]として機能[きのう]する。",
                rMt("Thus the separation of legislative, executive, and judicial powers maintaining checks and balances serves as an indispensable breakwater against arbitrary rule.", "ومن ثمّ يعمل فصل السلطات الثلاث وتوازنها كحاجز لا غنى عنه ضد الاستبداد.", "La séparation des pouvoirs protège contre l'arbitraire.", "Gewaltenteilung dient als Schutzwall gegen Willkür.", "La separación de poderes frena la arbitrariedad.", "因此，立法、行政、司法三权相互制衡的分立机制，是抵御专断风险不可或缺的防波堤。")),
            ReadingSentence("たとえ多数決の正当性を帯びた決定であっても、憲法の枠組みを逸脱し少数者の尊厳を侵害することは許されないのである。", "たとえ多数決[たすうけつ]の正当性[せいとうせい]を帯[お]びた決定[けってい]であっても、憲法[けんぽう]の枠組[わくぐ]みを逸脱[いつだつ]し少数者[しょうすうしゃ]の尊厳[そんげん]を侵害[しんがい]することは許[ゆる]されないのである。",
                rMt("Even a decision carrying majoritarian legitimacy may never step outside the constitutional frame to violate the dignity of minorities.", "حتى لو حظي القرار بشرعية الأغلبية، فلا يُسمح له بتجاوز الإطار الدستوري أو انتهاك كرامة الأقليات.", "Même majoritaire, une décision ne peut violer la dignité des minorités.", "Selbst Mehrheitsbeschlüsse dürfen Minderheitenwürde nicht verletzen.", "Ni la mayoría puede violar la dignidad de minorías.", "即便带有多数决正当性的决定，也不允许逾越宪法框架侵害少数者的尊严。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("本旨", "ほんし", "true aim / essence", "المقصد الأصلي"),
            ReadingVocabToken("専断", "せんだん", "arbitrary rule / autocracy", "استبداد / تفرّد"),
            ReadingVocabToken("逸脱", "いつだつ", "deviation / overstepping", "انحراف / تجاوز")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What core purpose does constitutionalism serve beyond structuring government?", "ما الغاية الجوهرية للدستورية إلى جانب تنظيم مؤسسات الحكم؟", "Quel est le but central du constitutionnalisme ?", "Was ist das Kernziel des Konstitutionalismus?", "¿Cuál es el fin central?", "除规定统治机构外，立宪主义的核心宗旨是什么？"),
                listOf("Eliminating judicial review", "Accelerating executive decrees", "Constraining state power by law to protect rights", "Centralizing all three branches"), 2,
                rMt("国家権力を法によって拘束し基本的人権を擁護する。", "تقييد سلطة الدولة بالقانون لحماية الحقوق الأساسية.", "Limiter le pouvoir pour protéger les droits.", "Macht binden zum Grundrechtsschutz.", "Limitar el poder estatal.", "以法律约束国家权力、捍卫基本人权。")
            ),
            ComprehensionQuestion(
                rMt("Can a majority decision override minority dignity?", "هل يجوز لقرار الأغلبية انتهاك كرامة الأقليات؟", "La majorité peut-elle bafouer les minorités ?", "Darf die Mehrheit Minderheiten verletzen?", "¿Puede la mayoría violar minorías?", "多数决决定能否侵害少数者尊严？"),
                listOf("No, it cannot deviate from the constitutional frame", "Yes, whenever convenient", "Only during elections", "If printed in newspapers"), 0,
                rMt("憲法の枠組みを逸脱し少数者の尊厳を侵害することは許されない。", "لا يُسمح بانتهاك كرامة الأقليات حتى بقرار أغلبية.", "Non, le cadre constitutionnel l'interdit.", "Nein, die Verfassung verbietet es.", "No, la constitución lo impide.", "不允许逾越宪法框架侵害少数者尊严。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_007", title = "金融政策と物価の均衡", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Economics · Monetary Policy", estimatedMinutes = 7,
        sentences = listOf(
            ReadingSentence("中央銀行が担う金融政策の舵取りは、景気過熱による悪性インフレの抑制とデフレ脱却の狭間で、極めて繊細な均衡操作を強いられる。", "中央銀行[ちゅうおうぎんこう]が担[にな]う金融政策[きんゆうせいさく]の舵取[かじと]りは、景気過熱[けいきかねつ]による悪性[あくせい]インフレの抑制[よくせい]とデフレ脱却[だっきゃく]の狭間[はざま]で、極[きわ]めて繊細[せんさい]な均衡操作[きんこうそうさ]を強[し]いられる。",
                rMt("Steering monetary policy, a central bank is forced into a delicate balancing act between curbing runaway inflation and escaping deflation.", "يُضطر المصرف المركزي في إدارته للسياسة النقدية إلى موازنة بالغة الحساسية بين كبح التضخم المفرط والخروج من الانكماش.", "La banque centrale arbitre entre inflation excessive et déflation.", "Die Zentralbank balanciert zwischen Inflation und Deflation.", "El banco central equilibra inflación y deflación.", "中央银行掌舵的货币政策，在遏制恶性通胀与摆脱通缩之间被迫进行极为精细的平衡操作。")),
            ReadingSentence("金利引き上げは通貨価値を下支えする一方、企業の設備投資や家計の消費意欲を減退させ、実体経済の減速を招きかねない。", "金利引[きんりひ]き上[あ]げは通貨価値[つうかかち]を下支[したざさ]えする一方[いっぽう]、企業[きぎょう]の設備投資[せつびとうし]や家計[かけい]の消費意欲[しょうひいよく]を減退[げんたい]させ、実体経済[じったいけいざい]の減速[げんそく]を招[まね]きかねない。",
                rMt("While rate hikes underpin currency value, they may dampen corporate capital investment and household spending, risking a real-economy slowdown.", "ورغم أن رفع الفائدة يدعم قيمة العملة، فإنه قد يضعف الاستثمار والاستهلاك ويبطئ الاقتصاد الحقيقي.", "La hausse des taux soutient la devise mais freine l'investissement.", "Zinserhöhungen stützen die Währung, bremsen aber Investitionen.", "Subir tasas apoya la moneda pero frena el gasto.", "加息虽支撑货币价值，却可能削弱企业设备投资与家庭消费意愿，引致实体经济减速。")),
            ReadingSentence("ゆえに政策金利の操作のみならず、市場との対話を通じた期待形成、すなわちフォワード・ガイダンスの巧拙が成果を左右する。", "ゆえに政策金利[せいさくきんり]の操作[そうさ]のみならず、市場[しじょう]との対話[たいわ]を通[つう]じた期待形成[きたいけいせい]、すなわちフォワード・ガイダンスの巧拙[こうせつ]が成果[せいか]を左右[さゆう]する。",
                rMt("Consequently, outcomes hinge not solely on policy-rate moves, but on how deftly forward guidance shapes market expectations through dialogue.", "لذا لا تتوقف النتائج على تحريك سعر الفائدة وحده، بل على براعة التوجيه المستقبلي وتشكيل توقعات السوق.", "Le succès dépend aussi du guidage prospectif des marchés.", "Der Erfolg hängt ebenso an klarer Kommunikation mit dem Markt.", "El resultado depende también de guiar expectativas.", "因此，成效不仅取决于政策利率操作，还左右于通过与市场对话塑造预期的“前瞻指引”之高下。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("舵取り", "かじとり", "steering / navigation", "توجيه / قيادة"),
            ReadingVocabToken("減退", "げんたい", "decline / waning", "تراجع / فتور"),
            ReadingVocabToken("巧拙", "こうせつ", "skill or clumsiness", "براعة أو ضعف")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What trade-off accompanies raising interest rates?", "ما المفاضلة المصاحبة لرفع أسعار الفائدة؟", "Quel compromis accompagne la hausse des taux ?", "Welcher Zielkonflikt begleitet Zinserhöhungen?", "¿Qué dilema trae subir tasas?", "加息伴随着怎样的权衡？"),
                listOf("Supports currency value but may slow investment and spending", "Eliminates taxes immediately", "Guarantees zero unemployment", "Lowers import costs only"), 0,
                rMt("通貨価値を下支えする一方、投資や消費意欲を減退させる恐れ。", "يدعم العملة لكنه يضعف الاستثمار والاستهلاك.", "Soutient la devise mais freine l'activité.", "Stützt Währung, bremst aber Wachstum.", "Apoya moneda pero desacelera economía.", "支撑币值但可能抑制投资与消费。")
            ),
            ComprehensionQuestion(
                rMt("What besides rate moves shapes monetary policy outcomes?", "ما الذي يحدد النتائج إلى جانب تحريك أسعار الفائدة؟", "Qu'est-ce qui pèse outre les taux ?", "Was zählt außer Zinsen?", "¿Qué más influye?", "除利率操作外什么也左右货币政策成效？"),
                listOf("Forward guidance shaping market expectations", "Random coin flips", "Newspaper comics", "Retail store layouts"), 0,
                rMt("市場との対話を通じたフォワード・ガイダンスの巧拙。", "براعة التوجيه المستقبلي وتشكيل التوقعات.", "Le guidage prospectif du marché.", "Erwartungssteuerung per Kommunikation.", "La orientación futura al mercado.", "通过对话塑造预期的“前瞻指引”。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_008", title = "神経可塑性と記憶の再構成", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Science · Neuroscience", estimatedMinutes = 6,
        sentences = listOf(
            ReadingSentence("かつて成人の脳は一度完成すれば構造を変えないと信じられてきたが、神経可塑性の発見はこの定説を根底から覆した。", "かつて成人[せいじん]の脳[のう]は一度完成[いちどかんせい]すれば構造[こうぞう]を変[か]えないと信[しん]じられてきたが、神経可塑性[しんけいかそせい]の発見[はっけん]はこの定説[ていせつ]を根底[こんてい]から覆[くつがえ]した。",
                rMt("The adult brain was once thought fixed in structure once mature, yet the discovery of neuroplasticity overturned that dogma completely.", "ساد اعتقاد بأن دماغ البالغ ثابت البنية بعد اكتماله، لكن اكتشاف اللدونة العصبية قلب هذه المسلمة جذرياً.", "La neuroplasticité a renversé le dogme d'un cerveau adulte figé.", "Neuroplastizität widerlegte das Dogma eines starren Gehirns.", "La neuroplasticidad refutó el dogma de un cerebro fijo.", "人们曾认为成人大脑一旦定型便不再改变，但神经可塑性的发现从根本上推翻了这一成说。")),
            ReadingSentence("学習や経験が繰り返されるたびにシナプスの結合強度は動的に再編され、不要な回路が刈り込まれる一方で新たな経路が開通する。", "学習[がくしゅう]や経験[けいけん]が繰[く]り返[かえ]されるたびにシナプスの結合強度[けつごうきょうど]は動的[どうてき]に再編[さいへん]され、不要[ふよう]な回路[かいろ]が刈[か]り込[こ]まれる一方[いっぽう]で新[あら]たな経路[けいろ]が開通[かいつう]する。",
                rMt("Each time learning or experience repeats, synaptic strengths dynamically reorganize, pruning unused circuits while opening new pathways.", "مع كل تعلّم وخبرة متكررة، يُعاد تنظيم قوة التشابكات فتُقلَّم المسارات غير المستخدمة وتُفتح طرق جديدة.", "À chaque apprentissage, les synapses se réorganisent.", "Bei jedem Lernen werden Synapsen neu vernetzt.", "Cada aprendizaje reorganiza las sinapsis.", "每次重复学习与体验，突触连接强度都会动态重组，修剪无用回路的同时开通新路径。")),
            ReadingSentence("しかも記憶とは過去の映像をそのまま再生する機構ではなく、想起のたびに現在の文脈に照らして書き換えられる生成的な営みなのである。", "しかも記憶[きおく]とは過去[かこ]の映像[えいぞう]をそのまま再生[さいせい]する機構[きこう]ではなく、想起[そうき]のたびに現在[げんざい]の文脈[ぶんみゃく]に照[て]らして書[か]き換[か]えられる生成的[せいせいてき]な営[いとな]みなのである。",
                rMt("Moreover, memory is not a mere playback of past footage, but a generative process rewritten against present context each time it is recalled.", "ليست الذاكرة مجرد إعادة تشغيل لأرشيف الماضي، بل عملية إبداعية يُعاد تشكيلها وفق سياق الحاضر عند كل تذكّر.", "La mémoire est un processus génératif réécrit à chaque rappel.", "Erinnerung wird bei jedem Abruf im Gegenwartskontext neu geformt.", "La memoria se reescribe al recordarse.", "而且记忆并非原样回放过去映像的机制，而是每次提取时都会对照当下语境改写的生成过程。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("神経可塑性", "しんけいかそせい", "neuroplasticity", "اللدونة العصبية"),
            ReadingVocabToken("定説", "ていせつ", "established theory", "نظرية راسخة"),
            ReadingVocabToken("想起", "そうき", "recollection / recall", "استدعاء / تذكّر")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What happens to unused neural circuits during repeated learning?", "ماذا يحدث للمسارات العصبية غير المستخدمة مع تكرار التعلّم؟", "Qu'advient-il des circuits inutilisés ?", "Was geschieht mit ungenutzten Bahnen?", "¿Qué ocurre con circuitos no usados?", "反复学习时无用的神经回路会怎样？"),
                listOf("They turn into bone", "They are pruned while new pathways open", "They freeze permanently", "They move into the heart"), 1,
                rMt("不要な回路が刈り込まれる一方で新たな経路が開通する。", "تُقلَّم المسارات غير المستخدمة وتُفتح طرق جديدة.", "Ils sont élagués et de nouveaux s'ouvrent.", "Sie werden abgebaut.", "Se podan y surgen nuevas rutas.", "被修剪的同时开辟新路径。")
            ),
            ComprehensionQuestion(
                rMt("How does the passage describe the nature of human memory?", "كيف يصف النص طبيعة الذاكرة البشرية؟", "Comment la mémoire est-elle décrite ?", "Wie wird Erinnerung beschrieben?", "¿Cómo es la memoria?", "文章如何描述人类记忆的本质？"),
                listOf("An exact unchangeable video tape", "A generative process reshaped upon recall", "A purely chemical toxin", "A static printed dictionary"), 1,
                rMt("想起のたびに現在の文脈に照らして書き換えられる生成的な営み。", "عملية توليدية يُعاد تشكيلها عند كل استحضار.", "Processus génératif réécrit au rappel.", "Ein generativer Prozess beim Abruf.", "Un proceso generativo.", "每次提取时结合当下语境重写的生成过程。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_009", title = "人工知能の倫理と統治枠組み", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Technology · AI Governance", estimatedMinutes = 7,
        sentences = listOf(
            ReadingSentence("生成AIをはじめとする高度な自律システムは、人間の生産性を飛躍的に高める一方で、判断根拠の不透明さという深刻な課題を突きつけている。", "生成[せいせい]AIをはじめとする高度[こうど]な自律[じりつ]システムは、人間[にんげん]の生産性[せいさんせい]を飛躍的[ひやくてき]に高[たか]める一方[いっぽう]で、判断根拠[はんだんこんきょ]の不透明[ふとうめい]さという深刻[しんこく]な課題[かだい]を突[つ]きつけている。",
                rMt("Advanced autonomous systems such as generative AI boost human productivity dramatically while confronting us with opaque decision-making.", "تعزز أنظمة الذكاء الاصطناعي المتقدمة الإنتاجية البشرية هائلاً لكنها تفرض تحدي غموض مسوغات القرار.", "L'IA accroît la productivité mais pose l'opacité des décisions.", "KI steigert Produktivität, doch ihre Entscheidungen bleiben intransparent.", "La IA impulsa productividad pero carece de transparencia.", "以生成式AI为代表的高度自主系统在飞跃式提升生产力的同时，也抛出了决策依据不透明的严峻课题。")),
            ReadingSentence("学習データに潜む歴史的偏見がそのまま増幅されれば、採用や医療といった生死・生活に直結する領域で不当な差別を再生産しかねない。", "学習[がくしゅう]データに潜[ひそ]む歴史的偏見[れきしてきへんけん]がそのまま増幅[ぞうふく]されれば、採用[さいよう]や医療[いりょう]といった生死[せいし]・生活[せいかつ]に直結[ちょっけつ]する領域[りょういき]で不当[ふとう]な差別[さべつ]を再生産[さいせいさん]しかねない。",
                rMt("If historical biases lurking in training data are amplified unchecked, unjust discrimination could be reproduced in hiring and healthcare.", "وإذا تضخّمت التحيزات التاريخية الكامنة في البيانات، فقد تعيد إنتاج التمييز الجائر في التوظيف والطب.", "Amplifier les biais de données reproduirait des discriminations.", "Verstärkte Datenverzerrungen erzeugen Diskriminierung in Medizin und Beruf.", "Amplificar sesgos recrearía discriminación.", "如果训练数据中潜藏的历史偏见被直接放大，就可能在招聘、医疗等攸关民生的领域再生产不当歧视。")),
            ReadingSentence("技術の革新速度に法整備が追いつかぬ今こそ、説明責任と人間の最終監督を組み込んだ実効的なガバナンスが国際規模で求められている。", "技術[ぎじゅつ]の革新速度[かくしんそくど]に法整備[ほうせいび]が追[お]いつかぬ今[いま]こそ、説明責任[せつめいせきにん]と人間[にんげん]の最終監督[さいしゅうかんとく]を組[く]み込[こ]んだ実効的[じっこうてき]なガバナンスが国際規模[こくさいきぼ]で求[もと]められている。",
                rMt("Precisely because legislation lags behind technological pace, effective global governance embedding accountability and human oversight is urgent.", "في وقت يعجز فيه التشريع عن ملاحقة سرعة التقنية، تشتد الحاجة لحوكمة دولية تدمج المساءلة وإشراف الإنسان النهائي.", "Face au retard juridique, une gouvernance mondiale s'impose.", "Da Gesetze hinterherhinken, braucht es weltweite Aufsicht.", "Urge gobernanza global con supervisión humana.", "在立法滞后于技术创新速度的当下，更需要全球层面纳入问责制与人类最终监督的实效治理。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("不透明", "ふとうめい", "opaque / lacking transparency", "غير شفاف / غامض"),
            ReadingVocabToken("増幅", "ぞうふく", "amplification", "تضخيم"),
            ReadingVocabToken("説明責任", "せつめいせきにん", "accountability", "المساءلة")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What risk arises if historical bias in training data is amplified?", "ما الخطر الناجم عن تضخيم التحيزات التاريخية في بيانات التدريب؟", "Quel risque pose l'amplification des biais ?", "Welches Risiko birgt Datenverzerrung?", "¿Qué riesgo crean los sesgos?", "放大训练数据中的历史偏见会带来什么风险？"),
                listOf("Unfair discrimination in vital domains like hiring and healthcare", "Faster battery charging", "Lower internet costs", "Smaller textbooks"), 0,
                rMt("採用や医療などの領域で不当な差別を再生産しかねない。", "إعادة إنتاج التمييز غير العادل في التوظيف والرعاية الصحية.", "Reproduire la discrimination.", "Diskriminierung in Beruf und Medizin.", "Discriminación injusta.", "在招聘和医疗等领域再生产不当歧视。")
            ),
            ComprehensionQuestion(
                rMt("What two pillars should effective AI governance include?", "ما الركيزتان اللتان يجب إدماجهما في حوكمة الذكاء الاصطناعي؟", "Quels piliers doit inclure la gouvernance ?", "Was braucht KI-Governance?", "¿Qué pilares exige la gobernanza?", "实效AI治理应纳入哪两大支柱？"),
                listOf("Secrecy and full automation", "Accountability and final human oversight", "Profit maximization only", "Zero regulation"), 1,
                rMt("説明責任と人間の最終監督を組み込んだガバナンス。", "المساءلة وإشراف الإنسان النهائي.", "Responsabilité et contrôle humain.", "Rechenschaft und menschliche Aufsicht.", "Responsabilidad y control humano.", "问责制与人类的最终监督。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_010", title = "多極化する国際秩序と外交", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Geopolitics · Diplomacy", estimatedMinutes = 7,
        sentences = listOf(
            ReadingSentence("冷戦後の単極構造が揺らぎ、新興国の台頭によって国際社会が急速に多極化するなか、外交の機微はかつてない複雑さを帯びている。", "冷戦後[れいせんご]の単極構造[たんきょくこうぞう]が揺[ゆ]らぎ、新興国[しんこうこく]の台頭[たいとう]によって国際社会[こくさいしゃかい]が急速[きゅうそく]に多極化[たきょくか]するなか、外交[がいこう]の機微[きび]はかつてない複雑[ふくざつ]さを帯[お]びている。",
                rMt("As the post-Cold War unipolar order wavers and emerging powers propel rapid multipolarity, diplomatic nuance has grown unprecedentedly complex.", "مع تزعزع النظام أحادي القطب وتصاعد القوى الناشئة نحو التعددية، ازدادت دقائق الدبلوماسية تعقيداً غير مسبوق.", "Dans un monde multipolaire, la diplomatie devient plus complexe.", "In einer multipolaren Welt wird Diplomatie hochkomplex.", "La multipolaridad complica la diplomacia.", "冷战后单极结构动摇，新兴国家崛起加速世界多极化，外交的微妙之处前所未有地复杂。")),
            ReadingSentence("経済的相互依存が深まる一方で、安全保障上の緊張も先鋭化しており、単純な二項対立では国家利益を最適化できない。", "経済的相互依存[けいざいてきそうごいぞん]が深[ふか]まる一方[いっぽう]で、安全保障上[あんぜんほしょうじょう]の緊張[きんちょう]も先鋭化[せんえいか]しており、単純[たんじゅん]な二項対立[にこうたいりつ]では国家利益[こっかりえき]を最適化[さいてきか]できない。",
                rMt("While economic interdependence deepens, security tensions sharpen too; simple binary opposition cannot optimize national interests.", "ومع تعمّق الاعتماد الاقتصادي المتبادل وتصاعد التوترات الأمنية، لا تكفي الثنائيات المبسّطة لتحقيق المصالح الوطنية.", "L'interdépendance coexiste avec des tensions ; le binaire ne suffit pas.", "Verflechtung trifft auf Spannung; Schwarz-Weiß genügt nicht.", "Interdependencia y tensión exigen matices.", "经济相互依存加深的同时安全紧张也趋锐利，单纯的二元对立无法实现国家利益最大化。")),
            ReadingSentence("力による現状変更を抑止しつつも対話の窓を閉ざさない、したたかな戦略的自律と多層的外交こそが平和の要諦である。", "力[ちから]による現状変更[げんじょうへんこう]を抑止[よくし]しつつも対話[たいわ]の窓[まど]を閉[と]ざさない、したたかな戦略的自律[せんりゃくてきじりつ]と多層的外交[たそうてきがいこう]こそが平和[へいわ]の要諦[ようてい]である。",
                rMt("Resilient strategic autonomy and multi-layered diplomacy—deterring unilateral force while keeping dialogue open—are the key to peace.", "الاستقلال الاستراتيجي المرن والدبلوماسية متعددة المستويات، التي تردع فرض الأمر الواقع وتُبقي باب الحوار مفتوحاً، هما جوهر السلام.", "Autonomie stratégique et diplomatie ouverte sont clés pour la paix.", "Strategische Autonomie und offener Dialog sichern Frieden.", "Autonomía y diálogo sostienen la paz.", "遏制以实力改变现状的同时不关上对话之窗，坚韧的战略自主与多层次外交才是和平要谛。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("先鋭化", "せんえいか", "intensification / radicalization", "تصاعد / احتدام"),
            ReadingVocabToken("二項対立", "にこうたいりつ", "binary opposition", "ثنائية متضادة"),
            ReadingVocabToken("要諦", "ようてい", "crucial point / essence", "لبّ / جوهر")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Why can simple binary thinking no longer guide foreign policy?", "لماذا لم تعد الثنائيات المبسّطة تصلح لإدارة السياسة الخارجية؟", "Pourquoi le binaire échoue-t-il en diplomatie ?", "Warum reicht binäres Denken nicht mehr?", "¿Por qué falla lo binario?", "为何单纯的二元对立无法再指导外交？"),
                listOf("Because trade has completely ended", "Because economic interdependence coexists with sharp security tensions", "Because nations no longer have borders", "Because diplomacy is illegal"), 1,
                rMt("経済的相互依存と安全保障上の緊張が同時並行で深まるため。", "لتوازي الترابط الاقتصادي مع احتدام التوتر الأمني.", "Interdépendance et tensions coexistent.", "Verflechtung und Spannungen bestehen zugleich.", "Coexisten comercio y tensión.", "经济相互依存与安全紧张同步加深。")
            ),
            ComprehensionQuestion(
                rMt("What does the author identify as the essence of maintaining peace?", "ما الذي يعدّه الكاتب جوهر الحفاظ على السلام؟", "Qu'est-ce que l'auteur juge clé pour la paix ?", "Was ist laut Text der Schlüssel zum Frieden?", "¿Qué sostiene la paz?", "作者认为维护和平的要谛是什么？"),
                listOf("Cutting off all communication channels", "Strategic autonomy and multi-layered diplomacy keeping dialogue open", "Isolating all neighbors economically", "Relying exclusively on slogans"), 1,
                rMt("対話の窓を閉ざさない戦略的自律と多層的外交。", "استقلال استراتيجي ودبلوماسية متعددة المستويات تبقي الحوار مفتوحاً.", "Autonomie stratégique et dialogue ouvert.", "Autonomie und mehrschichtige Diplomatie.", "Autonomía y diálogo.", "不关闭对话之窗的战略自主与多层次外交。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_011", title = "歴史叙述と史料批判の営み", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "History · Historiography", estimatedMinutes = 7,
        sentences = listOf(
            ReadingSentence("歴史とは過去に起きた事実の無色透明な目録ではなく、現代の問いを通じて残存史料を読み解き再構成する営為である。", "歴史[れきし]とは過去[かこ]に起[お]きた事実[じじつ]の無色透明[むしょくとうめい]な目録[もくろく]ではなく、現代[げんだい]の問[と]いを通[つう]じて残存史料[ざんぞんしりょう]を読[よ]み解[と]き再構成[さいこうせい]する営為[えいい]である。",
                rMt("History is not a colorless catalog of past facts, but the labor of interpreting and reconstructing surviving records through present-day questions.", "ليس التاريخ قائمة محايدة لوقائع الماضي، بل عملية قراءة وإعادة بناء للوثائق الباقية من خلال أسئلة الحاضر.", "L'histoire reconstruit les archives selon les questions du présent.", "Geschichte deutet Quellen neu im Licht heutiger Fragen.", "La historia reconstruye fuentes desde el presente.", "历史并非过去事实的无色透明目录，而是透过当代问题解读并重构现存史料的活动。")),
            ReadingSentence("ゆえに史家は、勝者の手になる記録の陰に埋もれた声を探り当て、史料が作成された意図と制約を厳格に検証せねばならない。", "ゆえに史家[しか]は、勝者[しょうしゃ]の手[て]になる記録[きろく]の陰[かげ]に埋[う]もれた声[こえ]を探[さぐ]り当[あ]て、史料[しりょう]が作成[さくせい]された意図[いと]と制約[せいやく]を厳格[げんかく]に検証[けんしょう]せねばならない。",
                rMt("Historians must therefore uncover voices buried behind victors' records and rigorously scrutinize the intent and limits of each source.", "لذلك يجب على المؤرخ استكشاف الأصوات المغمورة خلف سجلات المنتصرين وتمحيص غايات الوثائق وقيودها بدقة.", "L'historien écoute les voix oubliées et critique les sources.", "Historiker müssen Stimmen im Schatten der Sieger suchen.", "El historiador indaga voces ocultas y critica fuentes.", "因此史家必须发掘埋没在胜者记录阴影中的声音，严格检验史料撰写的意图与局限。")),
            ReadingSentence("単一の物語へ過去を回収しようとする誘惑を退け、複数の視座が交錯する厚みを保つことこそが、歴史学の品格を支えるのである。", "単一[たんいつ]の物語[ものがたり]へ過去[かこ]を回収[かいしゅう]しようとする誘惑[ゆうわく]を退[しりぞ]け、複数[ふくすう]の視座[しざ]が交錯[こうさく]する厚[あつ]みを保[たも]つことこそが、歴史学[れきしがく]の品格[ひんかく]を支[ささ]えるのである。",
                rMt("Resisting the temptation to collapse the past into one story and preserving layered perspectives is what sustains historiography's integrity.", "مقاومة إغراء اختزال الماضي في سردية واحدة والحفاظ على تعدد الزوايا هما ما يصون رصانة علم التاريخ.", "Préserver la pluralité des regards fonde la rigueur historique.", "Mehrperspektivität schützt die Würde der Geschichtswissenschaft.", "Preservar múltiples miradas sostiene la historia.", "抵制将过去收束为单一叙事的诱惑，保持多重视角交错的厚度，才是支撑历史学品格之所在。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("営為", "えいい", "endeavor / purposeful act", "فعل / مسعى"),
            ReadingVocabToken("視座", "しざ", "standpoint / perspective", "منظور / زاوية نظر"),
            ReadingVocabToken("交錯", "こうさく", "intertwining / intersecting", "تداخل / تقاطع")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What must historians scrutinize when examining primary sources?", "ما الذي ينبغي للمؤرخ تمحيصه عند دراسة المصادر التاريخية؟", "Que doit vérifier l'historien ?", "Was prüfen Historiker bei Quellen?", "¿Qué analiza el historiador?", "史家检验史料时必须审视什么？"),
                listOf("Only the color of the ink", "The intent and limitations under which the source was created", "Whether the author was famous online", "How expensive the archive building is"), 1,
                rMt("史料が作成された意図と制約を厳格に検証する。", "تمحيص الغايات والقيود التي أنتجت الوثيقة.", "L'intention et les limites de la source.", "Absicht und Grenzen der Quelle.", "Intención y límites.", "史料撰写的意图与局限。")
            ),
            ComprehensionQuestion(
                rMt("What sustains the integrity of historiography?", "ما الذي يحمي رصانة علم التاريخ ونزاهته؟", "Qu'est-ce qui soutient la rigueur historique ?", "Was wahrt die Würde der Historik?", "¿Qué sostiene la historiografía?", "支撑历史学品格的是什么？"),
                listOf("Reducing all history to a single triumphant myth", "Destroying conflicting archives", "Preserving multiple intersecting perspectives", "Avoiding present-day questions"), 2,
                rMt("複数の視座が交錯する厚みを保つこと。", "الحفاظ على تعدد المنظورات وتداخلها.", "La pluralité des perspectives.", "Mehrperspektivität bewahren.", "Múltiples perspectivas.", "保持多重视角交错的厚度。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_012", title = "翻訳の不可能性と創造的転生", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Language · Translation Theory", estimatedMinutes = 6,
        sentences = listOf(
            ReadingSentence("厳密な意味において完全な等価翻訳は不可能とされるが、それにもかかわらず翻訳の試みは古今東西で文化を豊かに育んできた。", "厳密[げんみつ]な意味[いみ]において完全[かんぜん]な等価翻訳[とうかほんやく]は不可能[ふかのう]とされるが、それにもかかわらず翻訳[ほんやく]の試[こころ]みは古今東西[ここんとうざい]で文化[ぶんか]を豊[ゆた]かに育[はぐく]んできた。",
                rMt("Strictly speaking, perfectly equivalent translation is deemed impossible; yet across time and place, translation has richly nourished cultures.", "بالمعنى الدقيق، تُعد الترجمة المتكافئة التامة مستحيلة، لكن محاولات الترجمة أغنت الثقافات عبر العصور والأمم.", "La traduction parfaite est impossible mais féconde les cultures.", "Vollkommene Übersetzung ist unmöglich, bereichert aber Kulturen.", "Traducir es imperfecto pero enriquece culturas.", "严格而言完全等价的翻译被认为不可能，但古今中外的翻译尝试仍丰饶地孕育了文化。")),
            ReadingSentence("語彙の背後にある歴史的連想や音韻の響き、さらには沈黙の間までをも別言語の体系へ移し替える作業は、単なる置換ではなく再創造である。", "語彙[ごい]の背後[はいご]にある歴史的連想[れきしてきれんそう]や音韻[おんいん]の響[ひび]き、さらには沈黙[ちんもく]の間[ま]までをも別言語[べつげんご]の体系[たいけい]へ移[うつ]し替[か]える作業[さぎょう]は、単[たん]なる置換[ちかん]ではなく再創造[さいそうぞう]である。",
                rMt("Transferring historical associations, phonological cadence, and even pregnant silences into another language is re-creation, not substitution.", "نقل التداعيات التاريخية وجَرس الألفاظ وحتى لحظات الصمت إلى نظام لغوي آخر هو إعادة إبداع لا مجرد استبدال.", "Transférer sons, silences et échos est une recréation.", "Klang, Schweigen und Geschichte zu übertragen ist Neuschöpfung.", "Trasladar ecos y silencios es recreación.", "将词汇背后的历史联想、音韵回响乃至沉默留白移入另一语言体系，并非替换而是再创造。")),
            ReadingSentence("原文と訳文のあいだに生じる微妙なズレこそが、両言語の固有性を照らし出し、読者に未知の思惟の地平を拓くのである。", "原文[げんぶん]と訳文[やくぶん]のあいだに生[しょう]じる微妙[びみょう]なズレこそが、両言語[りょうげんご]の固有性[こゆうせい]を照[て]らし出[だ]し、読者[どくしゃ]に未知[みち]の思惟[しい]の地平[ちへい]を拓[ひら]くのである。",
                rMt("The subtle gap arising between original and translation illuminates each language's uniqueness and opens unfamiliar horizons of thought.", "الفجوة الدقيقة بين الأصل والترجمة هي ما يضيء فرادة كل لغة ويفتح أمام القارئ آفاق فكر جديدة.", "L'écart subtil révèle le propre de chaque langue et ouvre l'esprit.", "Die feine Kluft erhellt Eigenheiten und öffnet neue Denkhorizonte.", "La leve brecha revela lo único de cada lengua.", "原文与译文之间产生的微妙偏差，恰好照亮两种语言的独特性，为读者开拓未知的思维地平。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("等価", "とうか", "equivalent / parity", "تكافؤ / تعادل"),
            ReadingVocabToken("音韻", "おんいん", "phonology / sound cadence", "النظام الصوتي"),
            ReadingVocabToken("思惟", "しい", "thought / contemplation", "فكر / تأمل")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("Why is literary translation called re-creation rather than substitution?", "لماذا تُسمى الترجمة الأدبية إعادة إبداع لا مجرد استبدال؟", "Pourquoi parle-t-on de recréation ?", "Warum ist Übersetzen Neuschöpfung?", "¿Por qué es recreación?", "为何文学翻译被称为再创造而非简单替换？"),
                listOf("It deletes half of every chapter", "It carries historical associations, sound, and silence into another system", "It only uses loanwords", "It ignores grammar rules"), 1,
                rMt("歴史的連想・音韻・沈黙の間まで別言語へ移し替えるから。", "لأنها تنقل التداعيات التاريخية والإيقاع والصمت إلى لغة أخرى.", "Elle transfère échos, sons et silences.", "Sie überträgt Klang, Geschichte und Stille.", "Traslada ecos y silencios.", "把历史联想、音韵与沉默也移入另一语言。")
            ),
            ComprehensionQuestion(
                rMt("What positive effect does the gap between original and translation have?", "ما الأثر الإيجابي للفجوة الدقيقة بين الأصل والترجمة؟", "Quel effet produit l'écart de traduction ?", "Was bewirkt die feine Kluft?", "¿Qué aporta la brecha?", "原文与译文的微妙偏差带来什么积极作用？"),
                listOf("It illuminates each language's uniqueness and opens new thought", "It confuses readers forever", "It erases both languages", "It stops cross-cultural trade"), 0,
                rMt("両言語の固有性を照らし出し未知の思惟の地平を拓く。", "تبرز فرادة كل لغة وتفتح آفاق فكر مجهولة.", "Révèle chaque langue et ouvre de nouveaux horizons.", "Erhellt Eigenheiten und öffnet Denkhorizonte.", "Abre horizontes de pensamiento.", "照亮各自独特性并开拓新思维地平。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_013", title = "深海生態系と海洋保全の課題", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Ecology · Marine Science", estimatedMinutes = 6,
        sentences = listOf(
            ReadingSentence("太陽光の届かない暗黒の深海にも、熱水噴出孔の周囲には化学合成細菌を基盤とする驚くべき固有生態系が息づいている。", "太陽光[たいようこう]の届[とど]かない暗黒[あんこく]の深海[しんかい]にも、熱水噴出孔[ねっすいふんしゅつこう]の周囲[しゅうい]には化学合成細菌[かがくごうせいさいきん]を基盤[きばん]とする驚[おどろ]くべき固有生態系[こゆうせいたいけい]が息[いき]づいている。",
                rMt("Even in the pitch-black deep sea untouched by sunlight, astonishing endemic ecosystems thrive around hydrothermal vents sustained by chemosynthetic bacteria.", "حتى في أعماق البحار المظلمة التي لا يصلها ضوء الشمس، تزدهر أنظمة بيئية فريدة حول الفتحات الحرارية تعتمد على بكتيريا التمثيل الكيميائي.", "Autour des sources hydrothermales vit un écosystème unique.", "An Tiefseeschloten gedeihen einzigartige Ökosysteme ohne Sonnenlicht.", "Junto a respiraderos hidrotermales viven ecosistemas únicos.", "在阳光无法到达的漆黑深海，热液喷口周围也生息着以化能合成细菌为基础的惊人特有生态系统。")),
            ReadingSentence("ところが近年、レアメタル採掘を目的とした海底資源開発が現実味を帯び、未知の生命圏が不可逆的に損なわれる懸念が高まっている。", "ところが近年[きんねん]、レアメタル採掘[さいくつ]を目的[もくてき]とした海底資源開発[かいていしげんかいはつ]が現実味[げんじつみ]を帯[お]び、未知[みち]の生命圏[せいめいけん]が不可逆的[ふかぎゃくてき]に損[そこ]なわれる懸念[けねん]が高[たか]まっている。",
                rMt("Recently, however, seabed mining targeting rare metals has grown realistic, raising fears of irreversible damage to unknown biospheres.", "لكن مؤخراً بات تعدين قاع البحر بحثاً عن المعادن النادرة واقعاً محتملاً، مما يثير مخاوف إتلاف أحياء مجهولة بشكل لا رجعة فيه.", "L'exploitation minière menace irréversiblement ces milieux.", "Tiefseebergbau gefährdet unbekannte Lebensräume unwiderruflich.", "La minería marina amenaza biosferas desconocidas.", "然而近年旨在开采稀有金属的海底资源开发渐成现实，引发未知生命圈遭不可逆破坏的担忧。")),
            ReadingSentence("資源需要と生態保全の相克を前に、十分な科学的調査が完了するまで開発を凍結する予防原則の適用が急務である。", "資源需要[しげんじゅよう]と生態保全[せいたいほぜん]の相克[そうこく]を前[まえ]に、十分[じゅうぶん]な科学的調査[かがくてきちょうさ]が完了[かんりょう]するまで開発[かいはつ]を凍結[とうけつ]する予防原則[よぼうげんそく]の適用[てきよう]が急務[きゅうむ]である。",
                rMt("Confronting the clash between resource demand and conservation, applying the precautionary principle—freezing mining pending science—is urgent.", "أمام صراع الطلب على الموارد وحفظ البيئة، تفرض الضرورة تطبيق المبدأ الاحترازي بتجميد الاستخراج حتى اكتمال الأبحاث.", "Appliquer le principe de précaution devient urgent.", "Das Vorsorgeprinzip gebietet vorerst einen Abbaustopp.", "Urge aplicar el principio precautorio.", "面对资源需求与生态保护的冲突，在充分科学调查完成前冻结开发的预防原则亟待适用。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("熱水噴出孔", "ねっすいふんしゅつこう", "hydrothermal vent", "فتحة حرارية مائية"),
            ReadingVocabToken("不可逆的", "ふかぎゃくてき", "irreversible", "لا رجعة فيه"),
            ReadingVocabToken("相克", "そうこく", "conflict / rivalry", "تعارض / صراع")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What sustains the ecosystems around deep-sea hydrothermal vents?", "ما الذي يغذّي الأنظمة البيئية حول الفتحات الحرارية في الأعماق؟", "Qu'est-ce qui nourrit ces écosystèmes ?", "Was trägt das Ökosystem der Tiefsee?", "¿Qué sostiene estos ecosistemas?", "深海热液喷口生态系统靠什么维持？"),
                listOf("Chemosynthetic bacteria", "Direct tropical sunlight", "Rainwater runoff", "Floating kelp forests"), 0,
                rMt("化学合成細菌を基盤とする固有生態系。", "بكتيريا التمثيل الكيميائي.", "Des bactéries chimiosynthétiques.", "Chemosynthetische Bakterien.", "Bacterias quimiosintéticas.", "以化能合成细菌为基础。")
            ),
            ComprehensionQuestion(
                rMt("What does the precautionary principle call for here?", "إلى ماذا يدعو المبدأ الاحترازي في هذا السياق؟", "Que recommande le principe de précaution ?", "Was fordert das Vorsorgeprinzip?", "¿Qué exige el principio precautorio?", "文中预防原则要求采取什么行动？"),
                listOf("Accelerating rare-metal mining immediately", "Halting development until sufficient scientific research finishes", "Ignoring marine biology completely", "Draining deep oceans"), 1,
                rMt("十分な科学的調査が完了するまで開発を凍結する。", "تجميد التطوير حتى اكتمال الأبحاث العلمية الكافية.", "Geler l'exploitation avant étude complète.", "Abbau stoppen bis die Forschung fertig ist.", "Frenar la minería hasta investigar.", "在完成充分科学调查前冻结开发。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_014", title = "先端医療と生命倫理の相克", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Ethics · Bioethics", estimatedMinutes = 7,
        sentences = listOf(
            ReadingSentence("ゲノム編集技術の飛躍は難病根絶の希望を灯す一方、人間の設計図そのものに介入する倫理的是非を鋭く問い直している。", "ゲノム編集技術[へんしゅうぎじゅつ]の飛躍[ひやく]は難病根絶[なんびょうこんぜつ]の希望[きぼう]を灯[とも]す一方[いっぽう]、人間[にんげん]の設計図[せっけいず]そのものに介入[かいにゅう]する倫理的是非[りんりてきぜひ]を鋭[するど]く問[と]い直[なお]している。",
                rMt("Leaps in genome editing kindle hope of eradicating intractable diseases while sharply questioning the ethics of intervening in humanity's blueprint.", "تبعث طفرة تعديل الجينوم الأمل في استئصال الأمراض المستعصية، لكنها تطرح بقوة شرعية التدخل في تصميم الإنسان.", "L'édition génique promet des guérisons mais interroge l'éthique.", "Genomeditierung weckt Hoffnung und scharfe ethische Fragen.", "La edición genética abre dilemas éticos.", "基因编辑技术的飞跃点燃根除顽疾的希望，却也锐利重问介入人类蓝图本身的伦理是非。")),
            ReadingSentence("治療目的の応用と能力増強を狙うエンハンスメントとの境界線は曖昧であり、放置すれば新たな遺伝的格差を生みかねない。", "治療目的[ちりょうもくてき]の応用[おうよう]と能力増強[のうりょくぞうきょう]を狙[ねら]うエンハンスメントとの境界線[きょうかいせん]は曖昧[あいまい]であり、放置[ほうち]すれば新[あら]たな遺伝的格差[いでんてきかくさ]を生[う]みかねない。",
                rMt("The line between therapeutic use and enhancement is blurry, and left unchecked could breed new genetic inequalities.", "الحد بين الاستخدام العلاجي والتحسين التعزيزي غامض، وقد يفرز تركه بلا ضوابط تفاوتاً جينياً جديداً.", "La frontière soin/amélioration est floue et risque d'accroître les inégalités.", "Die Grenze zwischen Therapie und Optimierung ist unscharf.", "El límite entre terapia y mejora es difuso.", "治疗目的与增强能力的界限模糊不清，放任不管恐催生新的基因不平等。")),
            ReadingSentence("したがって科学者のみに判断を委ねず、多様な市民の熟議を経て次世代に責任を持てる規範を築くことが不可欠である。", "したがって科学者[かがくしゃ]のみに判断[はんだん]を委[ゆだ]ねず、多様[たよう]な市民[しみん]の熟議[じゅくぎ]を経[へ]て次世代[じせだい]に責任[せきにん]を持[も]てる規範[きはん]を築[きず]くことが不可欠[ふかけつ]である。",
                rMt("Hence judgment must not fall to scientists alone; norms accountable to future generations require deliberation across diverse citizens.", "لذا لا يجب حصر القرار في العلماء، بل بناء معايير مسؤولة أمام الأجيال عبر مداولة مجتمعية واسعة.", "Il faut une délibération citoyenne au-delà des seuls scientifiques.", "Normen verlangen breite Bürgerdebatten statt Expertenalleingänge.", "Se requiere deliberación ciudadana amplia.", "因此绝不能仅交由科学家判断，须经多元公民熟议构建对下一代负责的规范。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("是非", "ぜひ", "rights and wrongs / merits", "صواب أو خطأ"),
            ReadingVocabToken("熟議", "じゅくぎ", "deliberation / thorough debate", "مداولة متأنية"),
            ReadingVocabToken("規範", "きはん", "norm / standard", "معيار / قاعدة")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What social risk could unchecked genetic enhancement create?", "أي خطر اجتماعي قد ينشأ عن تعزيز القدرات جينياً بلا ضوابط؟", "Quel risque social pose l'amélioration génétique ?", "Welches Risiko birgt genetische Optimierung?", "¿Qué riesgo crea la mejora genética?", "缺乏约束的基因增强可能引发什么社会风险？"),
                listOf("Disappearance of hospitals", "New genetic inequalities", "Excess sunlight", "Shorter dictionaries"), 1,
                rMt("放置すれば新たな遺伝的格差を生みかねない。", "قد يخلق تفاوتاً جينياً جديداً.", "De nouvelles inégalités génétiques.", "Neue genetische Ungleichheit.", "Desigualdad genética.", "可能催生新的基因不平等。")
            ),
            ComprehensionQuestion(
                rMt("Who should participate in establishing bioethical norms?", "من ينبغي أن يشارك في وضع معايير الأخلاقيات الحيوية؟", "Qui doit participer aux normes ?", "Wer soll Normen schaffen?", "¿Quién debe fijar normas?", "谁应参与建立生命伦理规范？"),
                listOf("Only corporate marketers", "Diverse citizens through deliberation alongside scientists", "No one at all", "Only anonymous websites"), 1,
                rMt("科学者のみに委ねず多様な市民の熟議を経て築く。", "العلماء إلى جانب مداولة شاملة لمواطنين متنوعين.", "Scientifiques et citoyens délibérants.", "Wissenschaft und breite Bürgerschaft.", "Científicos y ciudadanos.", "不能仅靠科学家，需经多元公民熟议。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_015", title = "枯山水と余白の建築思想", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Architecture · Aesthetics", estimatedMinutes = 6,
        sentences = listOf(
            ReadingSentence("一滴の水も用いずに白砂と石組みだけで大海や深山を現出させる枯山水は、極限まで要素を削ぎ落とした抽象空間である。", "一滴[いってき]の水[みず]も用[もち]いずに白砂[しらすな]と石組[いしぐ]みだけで大海[たいかい]や深山[しんざん]を現出[げんしゅつ]させる枯山水[かれさんすい]は、極限[きょくげん]まで要素[ようそ]を削[そ]ぎ落[お]とした抽象空間[ちゅうしょうくうかん]である。",
                rMt("Karesansui dry gardens, evoking oceans and deep mountains with only white gravel and stone, are abstract spaces stripped to the utmost essentials.", "حدائق «كاريسانسوي» الجافة التي تجسّد البحار والجبال بالحصى والحجارة وحدها هي فضاءات مجردة اختزلت عناصرها إلى أقصى حد.", "Le jardin sec évoque mers et monts par le sable et la pierre.", "Trockengärten erzeugen Meere und Berge nur aus Kies und Stein.", "El jardín seco evoca paisajes con grava y piedra.", "不用一滴水、仅以白砂与石组展现大海深山的枯山水，是删减元素至极致的抽象空间。")),
            ReadingSentence("そこに広がる空白は単なる「欠如」ではなく、観る者の想像力を呼び覚まし宇宙的広がりを孕む能動的な「余白」に他ならない。", "そこに広[ひろ]がる空白[くうはく]は単[たん]なる「欠如[けつじょ]」ではなく、観[み]る者[もの]の想像力[そうぞうりょく]を呼[よ]び覚[さ]まし宇宙的広[うちゅうてきひろ]がりを孕[はら]む能動的[のうどうてき]な「余白[よはく]」に他[ほか]ならない。",
                rMt("The emptiness spreading there is no mere 'absence,' but an active 'blank space' awakening the viewer's imagination to cosmic expanse.", "الفراغ الممتد هناك ليس مجرد نقص، بل «مساحة بيضاء» فاعلة توقظ خيال المتأمل نحو رحابة كونية.", "Ce vide n'est pas manque mais marge active éveillant l'imagination.", "Diese Leere ist kein Mangel, sondern aktiver Raum der Fantasie.", "Ese vacío despierta la imaginación.", "蔓延其中的空白并非单纯“缺失”，而是唤醒观者想象力、孕育宇宙辽阔感的主动“留白”。")),
            ReadingSentence("過度な装飾を排し、光と影の遷移や静寂そのものを意匠へと昇華させるこの思想は、現代建築にも深い示唆を与え続けている。", "過度[かど]な装飾[そうしょく]を排[はい]し、光[ひかり]と影[かげ]の遷移[せんい]や静寂[せいじゃく]そのものを意匠[いしょう]へと昇華[しょうか]させるこの思想[しそう]は、現代建築[げんだいけんちく]にも深[ふか]い示唆[しさ]を与[あた]え続[つづ]けている。",
                rMt("Rejecting excessive ornament and elevating shifting light, shadow, and silence itself into design continues to inspire modern architecture.", "نبذ الزخرفة المفرطة والسمو بتبدّل الضوء والظل والصمت إلى فن تصميمي لا يزال يلهم العمارة المعاصرة.", "Sublimer lumière, ombre et silence inspire l'architecture moderne.", "Licht, Schatten und Stille prägen noch heutige Architektur.", "Luz, sombra y silencio inspiran la arquitectura.", "摒弃过度装饰、将光影流转与静谧本身升华为设计的思想，持续给现代建筑以深刻启迪。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("現出", "げんしゅつ", "manifestation / conjuring", "تجسيد / إظهار"),
            ReadingVocabToken("意匠", "いしょう", "design / artistic motif", "تصميم فني"),
            ReadingVocabToken("昇華", "しょうか", "sublimation / elevation", "تسامٍ / ارتقاء")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How is emptiness in a karesansui garden redefined?", "كيف يُعاد تعريف الفراغ في حديقة «كاريسانسوي»؟", "Comment le vide y est-il redéfini ?", "Wie wird die Leere umgedeutet?", "¿Cómo se redefine el vacío?", "枯山水中的空白被重新定义为什么？"),
                listOf("An active blank space awakening cosmic imagination", "A construction error", "An abandoned parking lot", "A temporary storage zone"), 0,
                rMt("想像力を呼び覚ます能動的な「余白」。", "مساحة بيضاء فاعلة توقظ الخيال.", "Une marge active éveillant l'esprit.", "Ein aktiver Raum für die Fantasie.", "Un espacio activo de imaginación.", "唤醒想象力的主动“留白”。")
            ),
            ComprehensionQuestion(
                rMt("What elements replace excessive ornamentation in this aesthetic?", "ما العناصر التي تحل محل الزخرفة المفرطة؟", "Qu'est-ce qui remplace l'ornement ?", "Was ersetzt Prunk?", "¿Qué sustituye el adorno?", "这一美学用什么取代过度装饰？"),
                listOf("Neon advertisements", "Shifting light, shadow, and silence", "Plastic statues", "Loud speakers"), 1,
                rMt("光と影の遷移や静寂そのものを意匠へと昇華させる。", "تبدّل الضوء والظل والصمت نفسه.", "Lumière, ombre et silence.", "Licht, Schatten und Stille.", "Luz, sombra y silencio.", "光影流转与静谧本身。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_016", title = "言語相対性と語彙の分節", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Linguistics · Cognition", estimatedMinutes = 6,
        sentences = listOf(
            ReadingSentence("言葉が思考をどこまで規定するかという言語相対性の議論は、単なる学説史を超え、認知科学の検証対象として蘇っている。", "言葉[ことば]が思考[しこう]をどこまで規定[きてい]するかという言語相対性[げんごそうたいせい]の議論[ぎろん]は、単[たん]なる学説史[がくせつし]を超[こ]え、認知科学[にんちかがく]の検証対象[けんしょうたいしょう]として蘇[よみがえ]っている。",
                rMt("Debate over linguistic relativity—how far language shapes thought—has revived beyond theory history as a subject of cognitive science.", "تجاوز جدل النسبية اللغوية تاريخ النظريات ليتجدد اليوم موضوعاً للبحث في العلوم المعرفية.", "La relativité linguistique renaît en sciences cognitives.", "Sprachliche Relativität wird heute kognitionswissenschaftlich geprüft.", "La relatividad lingüística revive en ciencia cognitiva.", "关于语言在多大程度上规定思维的语言相对性之争，已超越学说史而作为认知科学对象复苏。")),
            ReadingSentence("色彩語彙の境界や時間の空間的メタファーが母語ごとに異なるように、各言語は連続する世界を独自の網目で分節している。", "色彩語彙[しきさいごい]の境界[きょうかい]や時間[じかん]の空間的[くうかんてき]メタファーが母語[ぼご]ごとに異[こと]なるように、各言語[かくげんご]は連続[れんぞく]する世界[せかい]を独自[どくじ]の網目[あみめ]で分節[ぶんせつ]している。",
                rMt("Just as color boundaries and spatial metaphors for time differ across native tongues, each language slices the continuum with its own mesh.", "كما تختلف حدود الألوان واستعارات الزمن بين اللغات، تقسّم كل لغة العالم المتصل بشبكتها الفريدة.", "Chaque langue découpe le réel selon son propre maillage.", "Jede Sprache gliedert die Welt mit eigenem Raster.", "Cada lengua segmenta el mundo.", "正如色彩词边界与时间空间隐喻因母语而异，每种语言都以独特网格切分连续的世界。")),
            ReadingSentence("ただし言語は思考を閉じ込める牢獄ではなく、他言語を学ぶことで新たな知覚の扉を開け放つ鍵にもなり得るのである。", "ただし言語[げんご]は思考[しこう]を閉[と]じ込[こ]める牢獄[ろうごく]ではなく、他言語[たげんご]を学[まな]ぶことで新[あら]たな知覚[ちかく]の扉[とびら]を開[あ]け放[はな]つ鍵[かぎ]にもなり得[え]るのである。",
                rMt("Yet language is not a prison confining thought; learning other tongues can become the key flinging open new doors of perception.", "بيد أن اللغة ليست سجناً للفكر، بل قد يكون تعلّم لغات أخرى مفتاحاً يشرع أبواب إدراك جديدة.", "La langue n'est pas une prison mais une clé vers d'autres perceptions.", "Sprache ist kein Kerker, sondern ein Schlüssel neuer Wahrnehmung.", "El idioma no es prisión sino llave.", "但语言并非禁锢思维的牢狱，学习他语也可成为推开新知觉之门的钥匙。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("分節", "ぶんせつ", "articulation / segmentation", "تجزئة / تقسيم"),
            ReadingVocabToken("母語", "ぼご", "native language", "اللغة الأم"),
            ReadingVocabToken("知覚", "ちかく", "perception", "إدراك حسي")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What examples illustrate how languages slice reality differently?", "ما الأمثلة التي توضّح اختلاف تقسيم اللغات للواقع؟", "Quels exemples montrent ce découpage ?", "Welche Beispiele nennt der Text?", "¿Qué ejemplos ilustran esto?", "文中用什么例子说明语言切分世界各异？"),
                listOf("Color vocabulary boundaries and spatial time metaphors", "Phone battery percentages", "Train ticket prices", "Shoe sizes"), 0,
                rMt("色彩語彙の境界や時間の空間的メタファー。", "حدود مفردات الألوان واستعارات الزمن المكانية.", "Couleurs et métaphores spatiales du temps.", "Farbgrenzen und Zeitmetaphern.", "Colores y metáforas de tiempo.", "色彩词边界与时间的空间隐喻。")
            ),
            ComprehensionQuestion(
                rMt("How does learning another language affect perception?", "كيف يؤثر تعلّم لغة أخرى في الإدراك؟", "Quel effet a l'apprentissage d'une langue ?", "Was bewirkt eine Fremdsprache?", "¿Qué aporta otro idioma?", "学习另一种语言对知觉有何作用？"),
                listOf("It permanently blocks thought", "It serves as a key opening new doors of perception", "It erases native memory", "It has no mental impact"), 1,
                rMt("新たな知覚の扉を開け放つ鍵にもなり得る。", "يصبح مفتاحاً يشرع أبواب إدراك جديدة.", "Une clé ouvrant de nouvelles perceptions.", "Ein Schlüssel für neue Wahrnehmung.", "Una llave a nuevas percepciones.", "成为开启新知觉之门的钥匙。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_017", title = "量子力学と観測のパラダイム", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Physics · Quantum Theory", estimatedMinutes = 7,
        sentences = listOf(
            ReadingSentence("古典物理学が描き出した決定論的宇宙像は、微視的世界を記述する量子力学の登場によって根底からの刷新を余儀なくされた。", "古典物理学[こてんぶつりがく]が描[えが]き出[だ]した決定論的宇宙像[けっていろんてきうちゅうぞう]は、微視的世界[びしてきせかい]を記述[きじゅつ]する量子力学[りょうしりきがく]の登場[とうじょう]によって根底[こんてい]からの刷新[さっしん]を余儀[よぎ]なくされた。",
                rMt("Classical physics' deterministic image of the cosmos was forced into radical overhaul by quantum mechanics describing the microscopic realm.", "اضطرت الصورة الحتمية للكون في الفيزياء الكلاسيكية إلى تجديد جذري بظهور ميكانيكا الكم.", "La mécanique quantique a bouleversé l'univers déterministe classique.", "Quantenphysik erneuerte das deterministische Weltbild.", "La física cuántica renovó el determinismo.", "古典物理学描绘的决定论宇宙观，因描述微观世界的量子力学登场而被迫彻底革新。")),
            ReadingSentence("粒子が確率的な重ね合わせ状態にあり、観測行為そのものが系に干渉して状態を確定させるという性質は、常識的直観を鋭く揺さぶる。", "粒子[りゅうし]が確率的[かくりつてき]な重[かさ]ね合[あ]わせ状態[じょうたい]にあり、観測行為[かんそくこうい]そのものが系[けい]に干渉[かんしょう]して状態[じょうたい]を確定[かくてい]させるという性質[せいしつ]は、常識的直観[じょうしきてきちょっかん]を鋭[するど]く揺[ゆ]さぶる。",
                rMt("That particles exist in probabilistic superposition and observation itself interacts to fix their state sharply jolts everyday intuition.", "كون الجسيمات في حالة تراكب احتمالي وأن عملية الرصد ذاتها تتدخل لتحديد الحالة يهزّ الحدس المألوف.", "Superposition et effet de l'observation bousculent l'intuition.", "Überlagerung und Messung erschüttern unsere Intuition.", "La superposición desafía la intuición.", "粒子处于概率叠加态且观测行为本身介入并确定状态的特性，猛烈撼动常识直觉。")),
            ReadingSentence("今日では量子暗号や量子計算の応用が現実の射程に入りつつあり、自然観の転回が新たな技術革命の礎となっている。", "今日[こんにち]では量子暗号[りょうしあんごう]や量子計算[りょうしけいさん]の応用[おうよう]が現実[げんじつ]の射程[しゃてい]に入[はい]りつつあり、自然観[しぜんかん]の転回[てんかい]が新[あら]たな技術革命[ぎじゅつかくめい]の礎[いしずえ]となっている。",
                rMt("Today quantum cryptography and computing enter practical range, turning a shift in our view of nature into the bedrock of a new technological revolution.", "اليوم تدخل الحوسبة والتشفير الكميّان حيّز الواقع، فيغدو تحوّل نظرتنا للطبيعة حجر أساس لثورة تقنية جديدة.", "Cryptographie et calcul quantiques ouvrent une révolution.", "Quantenkryptografie und -rechner tragen eine neue Revolution.", "La computación cuántica inicia una revolución.", "如今量子加密与量子计算应用正步入现实射程，自然观的转向成为新技术革命的基石。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("決定論的", "けっていろんてき", "deterministic", "حتمي"),
            ReadingVocabToken("微視的", "びしてき", "microscopic", "مجهري / دقيق"),
            ReadingVocabToken("礎", "いしずえ", "cornerstone / foundation", "حجر أساس")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What aspect of quantum mechanics strongly challenges everyday intuition?", "ما الجانب في ميكانيكا الكم الذي يربك الحدس اليومي؟", "Qu'est-ce qui bouscule l'intuition ?", "Was fordert die Intuition heraus?", "¿Qué desafía la intuición?", "量子力学中哪一特性猛烈撼动常识直觉？"),
                listOf("Planets orbit only in triangles", "Probabilistic superposition and observation fixing the state", "Light never travels through space", "Atoms are visible to the naked eye"), 1,
                rMt("確率的な重ね合わせ状態と観測行為による状態の確定。", "التراكب الاحتمالي وتدخل الرصد في تحديد الحالة.", "Superposition et rôle de l'observation.", "Überlagerung und Messwirkung.", "Superposición y observación.", "概率叠加态及观测确定状态。")
            ),
            ComprehensionQuestion(
                rMt("Which modern technologies build upon this quantum paradigm?", "أي تقنيات حديثة تُبنى على هذا النموذج الكمي؟", "Quelles technologies en découlent ?", "Welche Technik nutzt Quanten?", "¿Qué tecnologías surgen?", "哪些现代技术正建立在这一量子范式之上？"),
                listOf("Steam locomotives", "Quantum cryptography and computing", "Stone sundials", "Analog fax machines"), 1,
                rMt("量子暗号や量子計算の応用。", "التشفير الكمي والحوسبة الكمية.", "Cryptographie et calcul quantiques.", "Quantenkryptografie und -computing.", "Criptografía y cálculo cuántico.", "量子加密与量子计算。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_018", title = "漆芸と金継ぎの再生哲学", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Craftsmanship · Philosophy", estimatedMinutes = 6,
        sentences = listOf(
            ReadingSentence("割れた陶磁器の破片を漆で継ぎ、継ぎ目を金粉で飾り立てる「金継ぎ」は、損傷を隠蔽する修復技法とは一線を画す。", "割[わ]れた陶磁器[とうじき]の破片[はへん]を漆[うるし]で継[つ]ぎ、継[つ]ぎ目[め]を金粉[きんぷん]で飾[かざ]り立[た]てる「金継[きんつ]ぎ」は、損傷[そんしょう]を隠蔽[いんぺい]する修復技法[しゅうふくぎほう]とは一線[いっせん]を画[かく]す。",
                rMt("Kintsugi—joining broken ceramic shards with lacquer and highlighting seams in gold dust—stands apart from repairs that conceal damage.", "تتميز حرفة «كينتسوغي»، التي تصل الخزف المكسور باللك وتزيّن الشقوق بمسحوق الذهب، عن تقنيات الترميم التي تخفي العيوب.", "Le kintsugi répare à la laque et à l'or sans cacher la fissure.", "Kintsugi kittet Keramik mit Lack und Gold statt Schäden zu verbergen.", "El kintsugi repara con laca y oro sin ocultar grietas.", "以大漆粘合碎瓷并用金粉装饰接缝的“金継ぎ”，与隐瞒破损的修复技法划清了界限。")),
            ReadingSentence("欠けや割れを器が歩んできた歴史の刻印として引き受け、金色の景観へと昇華させる姿勢に、日本独自の再生哲学が宿る。", "欠[か]けや割[わ]れを器[うつわ]が歩[あゆ]んできた歴史[れきし]の刻印[こくいん]として引[ひ]き受[う]け、金色[きんいろ]の景観[けいかん]へと昇華[しょうか]させる姿勢[しせい]に、日本独自[にほんどくじ]の再生哲学[さいせいてつがく]が宿[やど]る。",
                rMt("In accepting chips and cracks as imprints of a vessel's lived history and elevating them into golden scenery dwells a uniquely Japanese philosophy of renewal.", "في تقبّل الشروخ كبصمة من تاريخ الإناء والسمو بها إلى مشهد ذهبي، تسكن فلسفة يابانية فريدة للتجدد.", "Accepter la brisure comme mémoire incarne une philosophie de renouveau.", "Risse als Lebensspur anzunehmen zeigt japanische Erneuerungsphilosophie.", "Aceptar grietas es renacimiento.", "将缺口裂痕接纳为器物历经岁月的印记并升华为金色景观，蕴含着日本独特的再生哲学。")),
            ReadingSentence("使い捨てを当然視する大量消費時代にあって、傷を慈しみながら長く使い継ぐ美意識は、持続可能な生き方へ確かな光を指し示す。", "使[つか]い捨[す]てを当然視[とうぜんし]する大量消費時代[たいりょうしょうひじだい]にあって、傷[きず]を慈[いつく]しみながら長[なが]く使[つか]い継[つ]ぐ美意識[びいしき]は、持続可能[じぞくかのう]な生[い]き方[かた]へ確[たし]かな光[ひかり]を指[さ]し示[しめ]す。",
                rMt("In an age of mass consumption taking disposability for granted, cherishing scars and heirloom use points steadily toward sustainable living.", "في عصر الاستهلاك المفرط، يشير هذا الوعي الجمالي الذي يحتفي بالندوب إلى طريق واضح نحو العيش المستدام.", "Chérir l'usure montre la voie d'une vie durable.", "Wunden wertschätzen weist den Weg zu Nachhaltigkeit.", "Cuidar lo dañado inspira sostenibilidad.", "在视一次性消费为理所当然的时代，珍惜伤痕、长久传承的美学为可持续生活指引光亮。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("一線を画す", "いっせんをかくす", "draw a clear line / stand apart", "يميّز بوضوح"),
            ReadingVocabToken("刻印", "こくいん", "imprint / mark of time", "بصمة / أثر"),
            ReadingVocabToken("慈しむ", "いつくしむ", "cherish / tend lovingly", "يرعى بحب")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("How does kintsugi differ from conventional repair techniques?", "كيف يختلف «كينتسوغي» عن تقنيات الترميم التقليدية؟", "En quoi diffère le kintsugi ?", "Wie unterscheidet sich Kintsugi?", "¿En qué difiere el kintsugi?", "金継ぎ与传统隐蔽破损的修复有何不同？"),
                listOf("It discards the pottery immediately", "It highlights cracks with gold instead of hiding damage", "It paints the whole piece pitch black", "It melts ceramics into glass"), 1,
                rMt("損傷を隠蔽せず継ぎ目を金粉で飾り立てる。", "يبرز الشقوق بمسحوق الذهب بدلاً من إخفائها.", "Il souligne la fissure à l'or.", "Es betont Risse mit Gold.", "Destaca grietas con oro.", "不隐瞒破损，用金粉凸显接缝。")
            ),
            ComprehensionQuestion(
                rMt("What modern value does kintsugi's aesthetic illuminate?", "أي قيمة معاصرة يضيئها هذا التوجه الجمالي؟", "Quelle valeur moderne éclaire-t-il ?", "Welchen Wert zeigt Kintsugi heute?", "¿Qué valor moderno muestra?", "金継ぎ美学在现代社会指引何种价值？"),
                listOf("Rapid disposal", "Sustainable living through lasting care", "Mass plastic packaging", "Anonymous consumption"), 1,
                rMt("持続可能な生き方へ確かな光を指し示す。", "يرشد نحو نمط عيش مستدام.", "Une vie durable.", "Nachhaltige Lebensweise.", "Vida sostenible.", "指向可持续的生活方式。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_019", title = "社説の筆致と言論の責務", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Journalism · Editorial Voice", estimatedMinutes = 7,
        sentences = listOf(
            ReadingSentence("新聞の社説が単なる世論の迎合に堕することなく言論機関としての本分を果たすには、事実の緻密な裏付けが絶対条件となる。", "新聞[しんぶん]の社説[しゃせつ]が単[たん]なる世論[よろん]の迎合[げいごう]に堕[だ]することなく言論機関[げんろんきかん]としての本分[ほんぶん]を果[は]たすには、事実[じじつ]の緻密[ちみつ]な裏付[うらづ]けが絶対条件[ぜったいじょうけん]となる。",
                rMt("For a newspaper editorial to fulfill its mission without sinking into pandering to public opinion, meticulous factual grounding is absolute.", "لكي يؤدي المقال الافتتاحي رسالته دون مجاراة سطحية للرأي العام، لا غنى عن التوثيق الدقيق للوقائع.", "Un éditorial exige des faits solides pour ne pas flatter l'opinion.", "Ein Leitartikel braucht Fakten statt Gefälligkeit.", "El editorial exige hechos rigurosos.", "报纸社论要履行言论机构本分而不堕入迎合舆论，缜密的事实佐证是绝对条件。")),
            ReadingSentence("権力の恣意的な振る舞いを監視しつつ、異論を排斥せず公正な論争の土台を整えることこそが、健全な公共圏を維持する要である。", "権力[けんりょく]の恣意的[しいてき]な振[ふ]る舞[ま]いを監視[かんし]しつつ、異論[いろん]を排斥[はいせき]せず公正[こうせい]な論争[ろんそう]の土台[どだい]を整[ととの]えることこそが、健全[けんぜん]な公共圏[こうきょうけん]を維持[いじ]する要[かなめ]である。",
                rMt("Checking arbitrary uses of power while fostering fair debate without shutting out dissent is the linchpin of a healthy public sphere.", "رقابة تعسّف السلطة مع إتاحة ساحة عادلة للنقاش دون إقصاء المخالفين هي عماد المجال العام السليم.", "Contrôler le pouvoir et accueillir le débat fonde l'espace public.", "Macht prüfen und faire Debatte sichern die Öffentlichkeit.", "Vigilar el poder y debatir sostiene lo público.", "监督权力恣意行为同时不排斥异议、搭建公正论争平台，才是维护健康公共领域的关键。")),
            ReadingSentence("煽情的な短文が飛び交う現代だからこそ、抑制された格調高い筆致で長期的視座を示す言論の重みがいっそう際立っている。", "煽情的[せんじょうてき]な短文[たんぶん]が飛[と]び交[か]う現代[げんだい]だからこそ、抑制[よくせい]された格調高[かくちょうたか]い筆致[ひっち]で長期的視座[ちょうきてきしざ]を示[しめ]す言論[げんろん]の重[おも]みがいっそう際立[きわだ]っている。",
                rMt("Precisely in an age awash with inflammatory soundbites, the weight of restrained, dignified prose offering long-term perspective stands out all the more.", "في زمن تعجّ فيه المنصات بعبارات التحريض القصيرة، يزداد ثقل الخطاب الرصين الذي يقدّم رؤية بعيدة المدى.", "Face aux slogans, la prose digne et réfléchie pèse davantage.", "In Zeiten greller Parolen wirkt ruhige Weitsicht umso stärker.", "Hoy destaca la prosa sobria con visión.", "正因为当下充斥煽动性短文，以克制格调高雅的笔触呈现长远视角的言论分量才更显突出。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("迎合", "げいごう", "pandering / currying favor", "مجاراة / تملّق"),
            ReadingVocabToken("恣意的", "しいてき", "arbitrary", "تعسّفي / اعتباطي"),
            ReadingVocabToken("煽情的", "せんじょうてき", "inflammatory / sensational", "تحريضي / مثير")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What prevents an editorial from merely pandering to public opinion?", "ما الذي يمنع المقال الافتتاحي من مجرد مجاراة الرأي العام؟", "Qu'est-ce qui évite la flatterie d'opinion ?", "Was schützt vor Anbiederung?", "¿Qué evita complacer sin rigor?", "什么能防止社论堕入迎合舆论？"),
                listOf("Meticulous factual verification", "Using exaggerated rumors", "Copying social media jokes", "Avoiding all criticism"), 0,
                rMt("事実の緻密な裏付けが絶対条件となる。", "التوثيق الدقيق والمتين للوقائع.", "Vérification rigoureuse des faits.", "Sorgfältige Faktenprüfung.", "Hechos comprobados.", "缜密的事实佐证。")
            ),
            ComprehensionQuestion(
                rMt("What distinguishes journalism of enduring weight today?", "ما الذي يميّز الصحافة ذات الثقل الباقي في عصرنا؟", "Qu'est-ce qui distingue la presse de poids ?", "Was zeichnet gewichtigen Journalismus aus?", "¿Qué distingue al buen periodismo?", "当代有分量的言论有何特征？"),
                listOf("Inflammatory slogans", "Restrained, dignified prose offering long-term perspective", "Hiding opposing views", "Publishing unverified leaks"), 1,
                rMt("抑制された格調高い筆致で長期的視座を示すこと。", "أسلوب رصين رفيع يطرح رؤية طويلة المدى.", "Une prose digne à long terme.", "Ruhiger Stil mit Weitblick.", "Prosa sobria con visión.", "以克制高雅笔触呈现长远视角。")
            )
        )
    ),
    ReadingPassage(
        id = "r_n1p_020", title = "能と文楽に見る幽玄の芸", jlptLevel = JlptLevel.BEYOND_N1,
        difficulty = "Mastery", topic = "Arts · Performing Tradition", estimatedMinutes = 7,
        sentences = listOf(
            ReadingSentence("室町時代に世阿弥が大成した能楽は、面と最小限の所作によって人間の深層心理を象徴的に浮かび上がらせる「幽玄」の舞台芸術である。", "室町時代[むろまちじだい]に世阿弥[ぜあみ]が大成[たいせい]した能楽[のうがく]は、面[おもて]と最小限[さいしょうげん]の所作[しょさ]によって人間[にんげん]の深層心理[しんそうしんり]を象徴的[しょうちょうてき]に浮[う]かび上[あ]がらせる「幽玄[ゆうげん]」の舞台芸術[ぶたいげいじゅつ]である。",
                rMt("Noh drama, perfected by Zeami in the Muromachi era, is a stage art of yūgen that symbolically evokes deep psychology through masks and minimal gesture.", "مسرح «نو»، الذي رسّخه زِيامي في عصر موروماتشي، فن مسرحي للغموض السامي «يوغين» يبرز أعماق النفس بالأقنعة والحركة الموجزة.", "Le nô, perfectionné par Zeami, révèle l'âme par le masque et la sobriété.", "Noh vereint Maske und minimale Geste zur Kunst des Yūgen.", "El noh evoca la psique con máscara y sobriedad.", "室町时代由世阿弥集大成的能乐，是以面具与最少动作象征性浮现人性深层心理的“幽玄”舞台艺术。")),
            ReadingSentence("一方、人形浄瑠璃・文楽は、太夫の語り・三味線・三人遣いの人形が三位一体となり、血肉の通った劇的迫真性を創り出す。", "一方[いっぽう]、人形浄瑠璃[にんぎょうじょうるり]・文楽[ぶんらく]は、太夫[たゆう]の語[かた]り・三味線[しゃみせん]・三人遣[さんにんづか]いの人形[にんぎょう]が三位一体[さんみいったい]となり、血肉[けつにく]の通[かよ]った劇的迫真性[げきてきはくしんせい]を創[つく]り出[だ]す。",
                rMt("Bunraku puppet theater, meanwhile, fuses the chanter's narration, shamisen, and three-person puppetry into a trinity generating lifelike dramatic intensity.", "في المقابل، يدمج مسرح الدمى «بونراكو» السرد والـ شاميسن وتحريك ثلاثي للدمية لإنتاج دراما نابضة بالحياة.", "Le bunraku unit récitant, shamisen et marionnette à trois.", "Bunraku vereint Gesang, Shamisen und Puppenspiel.", "El bunraku une voz, shamisen y títere.", "另一方面，人形净琉璃文乐将太夫说唱、三味线与三人操偶合为三位一体，创造出有血有肉的戏剧逼真感。")),
            ReadingSentence("様式美の極致でありながら観る者の内面に生々しい感情を呼び起こす両伝統芸は、現代演劇にも計り知れない霊感を送り続けている。", "様式美[ようしきび]の極致[きょくち]でありながら観[み]る者[もの]の内面[ないめん]に生々[なまなま]しい感情[かんじょう]を呼[よ]び起[お]こす両伝統芸[りょうでんとうげい]は、現代演劇[げんだいえんげき]にも計[はか]り知[し]れない霊感[れいかん]を送[おく]り続[つづ]けている。",
                rMt("Though pinnacles of stylized beauty, both traditions stir vivid emotion within audiences and continue to inspire contemporary theater immeasurably.", "ورغم أنهما ذروة الجمال الأسلوبي، يثير هذان الفنّان مشاعر حيّة في النفوس ويواصلان إلهام المسرح المعاصر.", "Sommets de stylisation, ces arts inspirent toujours le théâtre.", "Als Gipfel stilisierter Kunst inspirieren beide das moderne Theater.", "Ambos artes inspiran el teatro actual.", "两者虽为形式美极致却能在观众内心唤起鲜活情感，持续给现代戏剧带来不可估量的灵感。"))
        ),
        vocabTokens = listOf(
            ReadingVocabToken("幽玄", "ゆうげん", "subtle profound grace", "جمال عميق وغامض"),
            ReadingVocabToken("三位一体", "さんみいったい", "trinity / seamless unity", "وحدة ثلاثية"),
            ReadingVocabToken("迫真性", "はくしんせい", "lifelike realism / immediacy", "واقعية نابضة")
        ),
        questions = listOf(
            ComprehensionQuestion(
                rMt("What three elements form a trinity in Bunraku theater?", "ما العناصر الثلاثة التي تشكل وحدة «بونراكو» المسرحية؟", "Quel trio compose le bunraku ?", "Welche drei Elemente prägen Bunraku?", "¿Qué tres elementos forman el bunraku?", "文乐由哪三要素构成三位一体？"),
                listOf("Chanter's narration, shamisen, and three-person puppetry", "Cinema projector, piano, and choir", "Drums, fireworks, and juggling", "Silent painting, bells, and masks"), 0,
                rMt("太夫の語り・三味線・三人遣いの人形が三位一体となる。", "السرد وآلة الشاميسن وتحريك الدمية بثلاثة فنانين.", "Récitant, shamisen et trois marionnettistes.", "Erzähler, Shamisen und drei Spieler.", "Narrador, shamisen y tres titiriteros.", "太夫说唱、三味线与三人操偶。")
            ),
            ComprehensionQuestion(
                rMt("Who perfected Noh drama during the Muromachi period?", "من الذي أرسى دعائم مسرح «نو» في عصر موروماتشي؟", "Qui a perfectionné le nô ?", "Wer vollendete das Noh?", "¿Quién perfeccionó el noh?", "是谁在室町时代集能乐之大成？"),
                listOf("Zeami", "Bashō", "Murasaki Shikibu", "Hokusai"), 0,
                rMt("室町時代に世阿弥が大成した能楽。", "زِيامي في عصر موروماتشي.", "Zeami.", "Zeami.", "Zeami.", "世阿弥。")
            )
        )
    )
)
