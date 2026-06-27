package evaluator;

import question.Question;

public class ProgrammingEvaluator implements QuestionEvaluator {

    @Override
    public int evaluate(Question question, String answer) {

        if(answer.contains("public static void main")){
            return question.getPoints();
        }

        return 0;
    }
}