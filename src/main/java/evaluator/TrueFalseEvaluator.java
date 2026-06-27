package evaluator;

import question.Question;

public class TrueFalseEvaluator implements QuestionEvaluator {

    @Override
    public int evaluate(Question question, String answer) {

        if(answer.equalsIgnoreCase("False")){
            return question.getPoints();
        }

        return 0;
    }
}