package source;

import java.util.Random;

public class EssayBank {

    private final QuestionData[] questions = {

            new QuestionData(
                    "Explain Factory Method.",
                    10,
                    "Hard"
            ),

            new QuestionData(
                    "Explain SOLID Principles.",
                    10,
                    "Medium"
            )

    };

    public QuestionData getRandomQuestion() {

        Random random = new Random();

        return questions[random.nextInt(questions.length)];

    }

}