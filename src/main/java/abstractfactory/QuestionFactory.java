package abstractfactory;

import evaluator.QuestionEvaluator;
import question.Question;
import renderer.QuestionRenderer;

public interface QuestionFactory {

    Question createQuestion();

    QuestionRenderer createRenderer();

    QuestionEvaluator createEvaluator();

}