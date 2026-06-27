package source;

import java.util.Random;

public class MCQBank {

    private final QuestionData[] questions = {

            new QuestionData(
                    "Which pattern creates objects?",
                    2,
                    "Medium"
            ),

            new QuestionData(
                    "Which keyword creates objects?",
                    2,
                    "Easy"
            )

    };

    public QuestionData getRandomQuestion() {

        Random random = new Random();

        return questions[random.nextInt(questions.length)];

    }

}