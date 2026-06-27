package abstractfactory;

import evaluator.*;
import question.*;
import renderer.*;
import source.*;

public class TrueFalseFactory implements QuestionFactory {

    private final QuestionSource source;

    public TrueFalseFactory(QuestionSource source) {

        this.source = source;

    }

    @Override
    public Question createQuestion() {

        QuestionData data = source.getQuestionData();

        return new TrueFalseQuestion(

                data.getText(),

                data.getPoints(),

                data.getDifficulty()

        );

    }

    @Override
    public QuestionRenderer createRenderer() {

        return new TrueFalseRenderer();

    }

    @Override
    public QuestionEvaluator createEvaluator() {

        return new TrueFalseEvaluator();

    }

}