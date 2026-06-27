package evaluator;

import question.Question;

public class MCQEvaluator implements QuestionEvaluator {

    @Override
    public int evaluate(Question question, String answer) {

        if (answer.equalsIgnoreCase("A")) {
            return question.getPoints();
        }

        return 0;
    }
}