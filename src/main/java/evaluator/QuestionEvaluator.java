package evaluator;

import question.Question;

public interface QuestionEvaluator {

    int evaluate(Question question, String answer);

}