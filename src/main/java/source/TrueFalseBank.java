package source;

import java.util.Random;

public class TrueFalseBank {

    private final QuestionData[] questions = {

            new QuestionData(
                    "Java supports multiple inheritance.",
                    1,
                    "Easy"
            ),

            new QuestionData(
                    "Abstract classes can have constructors.",
                    1,
                    "Easy"
            )

    };

    public QuestionData getRandomQuestion() {

        Random random = new Random();

        return questions[random.nextInt(questions.length)];

    }

}