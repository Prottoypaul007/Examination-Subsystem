package source;

import java.util.Random;

public class ProgrammingBank {

    private final QuestionData[] questions = {

            new QuestionData(
                    "Reverse a String in Java.",
                    20,
                    "Hard"
            ),

            new QuestionData(
                    "Implement Stack using Array.",
                    20,
                    "Medium"
            )

    };

    public QuestionData getRandomQuestion() {

        Random random = new Random();

        return questions[random.nextInt(questions.length)];

    }

}