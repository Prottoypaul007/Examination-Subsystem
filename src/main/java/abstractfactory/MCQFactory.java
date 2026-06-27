package abstractfactory;

import evaluator.*;
import question.*;
import renderer.*;
import source.*;

public class MCQFactory implements QuestionFactory {

    private final QuestionSource source;

    public MCQFactory(QuestionSource source) {

        this.source = source;

    }

    @Override
    public Question createQuestion() {

        QuestionData data = source.getQuestionData();

        return new MCQQuestion(

                data.getText(),

                data.getPoints(),

                data.getDifficulty()

        );

    }

    @Override
    public QuestionRenderer createRenderer() {

        return new MCQRenderer();

    }

    @Override
    public QuestionEvaluator createEvaluator() {

        return new MCQEvaluator();

    }

}