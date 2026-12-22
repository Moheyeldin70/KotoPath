package com.example.data.curriculum

import com.example.domain.ComprehensionQuestion
import com.example.domain.JlptLevel
import com.example.domain.MultiText
import com.example.domain.ReadingPassage
import com.example.domain.ReadingSentence
import com.example.domain.ReadingVocabToken

object ReadingSeed {

    private fun mt(en: String, ar: String, fr: String, de: String, es: String, zh: String) =
        MultiText(en, ar, fr, de, es, zh)

    val passages: List<ReadingPassage> = listOf(
        ReadingPassage(
            id = "r_n5_001", title = "朝のカフェで", jlptLevel = JlptLevel.N5,
            difficulty = "Gentle", topic = "Daily Life", estimatedMinutes = 2,
            sentences = listOf(
                ReadingSentence("毎朝、駅の近くのカフェへ行きます。", "毎朝[まいあさ]、駅[えき]の近[ちか]くのカフェへ行[い]きます。",
                    mt("Every morning, I go to a café near the station.", "كل صباح أذهب إلى مقهى قريب من المحطة.", "Chaque matin je vais dans un café près de la gare.", "Jeden Morgen gehe ich in ein Café am Bahnhof.", "Cada mañana voy a una cafetería cerca de la estación.", "每天早上我都会去车站附近的咖啡馆。")),
                ReadingSentence("そこで熱いお茶とパンを食べます。", "そこで熱[あつ]いお茶[ちゃ]とパンを食[た]べます。",
                    mt("There, I have hot tea and bread.", "هناك أتناول الشاي الساخن والخبز.", "Là-bas je prends du thé chaud et du pain.", "Dort trinke ich heißen Tee und esse Brot.", "Allí tomo té caliente y pan.", "在那里我喝热茶、吃面包。")),
                ReadingSentence("窓からきれいな山が見えます。", "窓[まど]からきれいな山[やま]が見[み]えます。",
                    mt("From the window, I can see a beautiful mountain.", "من النافذة أستطيع رؤية جبل جميل.", "De la fenêtre je vois une belle montagne.", "Vom Fenster aus sieht man einen schönen Berg.", "Desde la ventana veo una bonita montaña.", "从窗户可以看到美丽的山。"))
            ),
            vocabTokens = listOf(
                ReadingVocabToken("駅", "えき", "train station", "محطة قطار", linkedVocabId = "v_n5_010"),
                ReadingVocabToken("行く", "いく", "to go", "يذهب", linkedVocabId = "v_n5_003", linkedKanjiId = "k_n5_005"),
                ReadingVocabToken("食べる", "たべる", "to eat", "يأكل", linkedVocabId = "v_n5_001", linkedKanjiId = "k_n5_008"),
                ReadingVocabToken("山", "やま", "mountain", "جبل", linkedVocabId = "v_n5_007", linkedKanjiId = "k_n5_003")
            ),
            questions = listOf(
                ComprehensionQuestion(
                    mt("Where is the café located?", "أين يقع المقهى؟", "Où est le café ?", "Wo liegt das Café?", "¿Dónde está el café?", "咖啡馆在哪里？"),
                    listOf("Near the station", "Inside a library", "On top of a mountain", "At school"), 0,
                    mt("駅の近く means near the station.", "駅の近く تعني بالقرب من المحطة.", "駅の近く = près de la gare.", "駅の近く = am Bahnhof.", "駅の近く = cerca de la estación.", "駅の近く＝车站附近。")
                )
            )
        ),
        ReadingPassage(
            id = "r_n4_001", title = "京都の約束", jlptLevel = JlptLevel.N4,
            difficulty = "Moderate", topic = "Travel", estimatedMinutes = 3,
            sentences = listOf(
                ReadingSentence("来月、友達と京都へ旅行する約束をしました。", "来月[らいげつ]、友達[ともだち]と京都[きょうと]へ旅行[りょこう]する約束[やくそく]をしました。",
                    mt("Next month, I promised to travel to Kyoto with a friend.", "الشهر القادم وعدت صديقاً بالسفر إلى كيوتو.", "Le mois prochain, je vais à Kyoto avec un ami.", "Nächsten Monat reise ich mit einem Freund nach Kyoto.", "El próximo mes viajaré a Kioto con un amigo.", "下个月我和朋友约定去京都旅行。")),
                ReadingSentence("先週から少しずつ準備を続けています。", "先週[せんしゅう]から少[すこ]しずつ準備[じゅんび]を続[つづ]けています。",
                    mt("Since last week, I've been preparing little by little.", "منذ الأسبوع الماضي وأنا أواصل التحضير شيئاً فشيئاً.", "Je prépare petit à petit depuis la semaine dernière.", "Seit letzter Woche bereite ich mich vor.", "Desde la semana pasada preparo poco a poco.", "从上周起我一直在一点点做准备。")),
                ReadingSentence("いい経験になると思います。", "いい経験[けいけん]になると思[おも]います。",
                    mt("I think it will be a wonderful experience.", "أعتقد أنها ستكون تجربة رائعة.", "Je pense que ce sera une belle expérience.", "Es wird sicher eine tolle Erfahrung.", "Creo que será una gran experiencia.", "我觉得这会是一段很好的经历。"))
            ),
            vocabTokens = listOf(
                ReadingVocabToken("約束", "やくそく", "promise / plan", "وعد / موعد", linkedVocabId = "v_n4_002"),
                ReadingVocabToken("準備", "じゅんび", "preparation", "تحضير", linkedVocabId = "v_n4_003"),
                ReadingVocabToken("続ける", "つづける", "to continue", "يواصل", linkedVocabId = "v_n4_007"),
                ReadingVocabToken("経験", "けいけん", "experience", "خبرة / تجربة", linkedVocabId = "v_n4_001")
            ),
            questions = listOf(
                ComprehensionQuestion(
                    mt("When did the writer start preparing?", "متى بدأ الكاتب بالتحضير؟", "Quand la préparation a-t-elle commencé ?", "Wann begannen die Vorbereitungen?", "¿Cuándo empezó a prepararse?", "作者什么时候开始准备的？"),
                    listOf("Yesterday", "Last week", "Last year", "Tomorrow"), 1,
                    mt("先週から means 'since last week'.", "先週から تعني منذ الأسبوع الماضي.", "先週から = depuis la semaine dernière.", "先週から = seit letzter Woche.", "先週から = desde la semana pasada.", "先週から＝从上周起。")
                )
            )
        ),
        ReadingPassage(
            id = "r_n3_001", title = "小さな習慣の力", jlptLevel = JlptLevel.N3,
            difficulty = "Balanced", topic = "Self-Improvement", estimatedMinutes = 4,
            sentences = listOf(
                ReadingSentence("毎日十五分だけでも勉強に集中すると、大きな影響が生まれます。", "毎日[まいにち]十五分[じゅうごふん]だけでも勉強[べんきょう]に集中[しゅうちゅう]すると、大[おお]きな影響[えいきょう]が生[う]まれます。",
                    mt("Concentrating on study for even 15 minutes daily creates a big impact.", "التركيز على الدراسة ولو لـ 15 دقيقة يومياً يصنع أثراً كبيراً.", "15 minutes de concentration par jour ont un grand impact.", "Schon 15 Minuten tägliche Konzentration wirken stark.", "15 minutos diarios generan gran impacto.", "每天哪怕只专注学习15分钟，也会带来巨大影响。")),
                ReadingSentence("目的を明確にして、自分の進捗を確認しながら続けていきましょう。", "目的[もくてき]を明確[めいかく]にして、自分[じぶん]の進捗[しんちょく]を確認[かくにん]しながら続[つづ]けていきましょう。",
                    mt("Clarify your purpose and keep going while reviewing your progress.", "وضّح هدفك وواصل مع متابعة تقدمك.", "Clarifiez votre but et continuez en suivant vos progrès.", "Klären Sie Ihr Ziel und bleiben Sie dran.", "Aclara tu objetivo y sigue revisando tu avance.", "明确目标，一边确认进度一边坚持下去吧。"))
            ),
            vocabTokens = listOf(
                ReadingVocabToken("集中", "しゅうちゅう", "concentration", "تركيز", linkedVocabId = "v_n3_005", linkedKanjiId = "k_n3_001"),
                ReadingVocabToken("影響", "えいきょう", "impact / influence", "تأثير", linkedVocabId = "v_n3_001"),
                ReadingVocabToken("目的", "もくてき", "purpose", "هدف", linkedVocabId = "v_n3_003", linkedKanjiId = "k_n4_002"),
                ReadingVocabToken("確認", "かくにん", "confirmation", "تأكيد / تحقق", linkedVocabId = "v_n3_002")
            ),
            questions = listOf(
                ComprehensionQuestion(
                    mt("What daily habit does the passage recommend?", "ما العادة اليومية التي يوصي بها النص؟", "Quelle habitude quotidienne est conseillée ?", "Welche tägliche Gewohnheit wird empfohlen?", "¿Qué hábito diario recomienda?", "文章推荐了什么日常习惯？"),
                    listOf("15 minutes of focused study", "6 hours of cramming", "Skipping review", "Memorizing random lists"), 0,
                    mt("毎日十五分だけでも集中する = focusing even 15 minutes every day.", "التركيز 15 دقيقة يومياً على الأقل.", "15 min de concentration quotidienne.", "15 Minuten täglicher Fokus.", "15 minutos diarios enfocados.", "每天至少专注15分钟。")
                )
            )
        ),
        ReadingPassage(
            id = "r_n2_001", title = "オンライン学習の傾向", jlptLevel = JlptLevel.N2,
            difficulty = "Challenging", topic = "Education", estimatedMinutes = 5,
            sentences = listOf(
                ReadingSentence("近年、自分の生活リズムに合わせて学べるデジタル教材を選ぶ傾向が強まっています。", "近年[きんねん]、自分[じぶん]の生活[せいかつ]リズムに合[あ]わせて学[まな]べるデジタル教材[きょうざい]を選[えら]ぶ傾向[けいこう]が強[つよ]まっています。",
                    mt("In recent years, the trend toward choosing digital tools adaptable to one's rhythm has strengthened.", "في السنوات الأخيرة اشتد الاتجاه لاختيار الوسائل الرقمية المرنة.", "La tendance aux outils numériques flexibles s'intensifie.", "Der Trend zu flexiblen digitalen Lernmitteln wächst.", "Crece la tendencia hacia materiales digitales flexibles.", "近年来选择符合生活节奏的数字教材的趋势越来越明显。")),
                ReadingSentence("学習状況を正確に把握し、継続を維持する工夫が鍵になります。", "学習状況[がくしゅうじょうきょう]を正確[せいかく]に把握[はあく]し、継続[けいぞく]を維持[いじ]する工夫[くふう]が鍵[かぎ]になります。",
                    mt("Accurately grasping your learning state and devising ways to sustain consistency is key.", "استيعاب مستواك بدقة وابتكار طرق للاستمرارية هما المفتاح.", "Saisir sa progression et innover pour durer est essentiel.", "Den Lernstand erfassen und dranzubleiben ist der Schlüssel.", "Comprender el progreso y mantener constancia es clave.", "准确把握学习状况并下功夫维持坚持才是关键。"))
            ),
            vocabTokens = listOf(
                ReadingVocabToken("傾向", "けいこう", "trend", "اتجاه", linkedVocabId = "v_n2_002", linkedKanjiId = "k_n3_002"),
                ReadingVocabToken("把握", "はあく", "grasp", "إلمام / استيعاب", linkedVocabId = "v_n2_003"),
                ReadingVocabToken("維持", "いじ", "maintain", "حفاظ", linkedVocabId = "v_n2_001", linkedKanjiId = "k_n2_001"),
                ReadingVocabToken("工夫", "くふう", "ingenuity", "ابتكار / تدبير", linkedVocabId = "v_n2_006")
            ),
            questions = listOf(
                ComprehensionQuestion(
                    mt("What is described as the key to digital learning?", "ما الذي وُصف بأنه مفتاح التعلم الرقمي؟", "Qu'est-ce qui est essentiel selon le texte ?", "Was ist laut Text der Schlüssel?", "¿Qué es la clave según el texto?", "文中认为学习的关键是什么？"),
                    listOf("Grasping progress & sustaining consistency", "Buying expensive books", "Studying only once a month", "Ignoring mistakes"), 0,
                    mt("状況を把握し、継続を維持する工夫が鍵.", "استيعاب التقدم وابتكار أساليب الاستمرار.", "Suivre sa progression et rester régulier.", "Lernstand erfassen und konstant bleiben.", "Comprender el avance y ser constante.", "把握状况并下功夫维持坚持。")
                )
            )
        ),
        ReadingPassage(
            id = "r_n1_001", title = "言葉の醍醐味", jlptLevel = JlptLevel.N1,
            difficulty = "Advanced", topic = "Language & Culture", estimatedMinutes = 5,
            sentences = listOf(
                ReadingSentence("外国語を深く学ぶことで、翻訳ではこぼれ落ちてしまう繊細なニュアンスが顕著に見えてきます。", "外国語[がいこくご]を深[ふか]く学[まな]ぶことで、翻訳[ほんやく]ではこぼれ落[お]ちてしまう繊細[せんさい]なニュアンスが顕著[けんちょ]に見[み]えてきます。",
                    mt("By studying a foreign language deeply, delicate nuances lost in translation become strikingly visible.", "بتعلم اللغة بعمق، تتضح الفروق الدقيقة التي تضيع في الترجمة.", "En approfondissant une langue, les nuances perdues en traduction deviennent évidentes.", "Tiefe Sprachkenntnisse machen feine Nuancen sichtbar.", "Estudiar a fondo revela matices perdidos al traducir.", "深入学习外语后，翻译中容易流失的微妙语感会变得格外清晰。")),
                ReadingSentence("一朝一夕には成し遂げられないからこそ、木漏れ日のような発見が腑に落ちる瞬間こそが語学の醍醐味なのです。", "一朝一夕[いっちょういっせき]には成[な]し遂[と]げられないからこそ、木漏[こも]れ日[び]のような発見[はっけん]が腑[ふ]に落[お]ちる瞬間[しゅんかん]こそが語学[ごがく]の醍醐味[だいごみ]なのです。",
                    mt("Precisely because it cannot be achieved overnight, the moment a sunlit discovery clicks inside is the true thrill of language learning.", "ولأنه لا يتحقق بين عشية وضحاها، فإن لحظة الفهم العميق هي المتعة الحقيقية للغة.", "Précisément parce que cela demande du temps, l'instant où tout s'éclaire est le vrai charme des langues.", "Gerade weil es Zeit braucht, ist der Moment des Verstehens der wahre Reiz.", "Porque no se logra de la noche a la mañana, ese instante de comprensión es el verdadero encanto.", "正因为无法一朝一夕达成，当恍然大悟的瞬间来临时，才正是语言学习的精髓所在。"))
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
                    mt("According to the author, what creates the true thrill of language learning?", "ما الذي يصنع المتعة الحقيقية لتعلم اللغة حسب الكاتب؟", "Qu'est-ce qui crée le vrai charme selon l'auteur ?", "Was macht den wahren Reiz aus?", "¿Qué crea el verdadero encanto?", "作者认为语言学习的真正乐趣是什么？"),
                    listOf("Deep moments when nuances finally click", "Finishing in a single day", "Translating word for word", "Skipping cultural context"), 0,
                    mt("発見が腑に落ちる瞬間こそが醍醐味.", "لحظة الفهم العميق هي الجوهر.", "L'instant où les nuances font sens.", "Der Moment des tiefen Verstehens.", "El instante en que los matices cobran sentido.", "微妙发现恍然大悟的那一刻。")
                )
            )
        )
    )
}
