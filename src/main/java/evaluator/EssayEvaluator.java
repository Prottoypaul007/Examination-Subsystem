package evaluator;

import question.Question;

public class EssayEvaluator implements QuestionEvaluator {

    @Override
    public int evaluate(Question question, String answer) {

        if(answer.length() > 50){
            return question.getPoints();
        }

        return question.getPoints()/2;
    }
}