package abstractfactory;

import evaluator.*;
import question.*;
import renderer.*;
import source.*;

public class EssayFactory implements QuestionFactory {

    private final QuestionSource source;

    public EssayFactory(QuestionSource source) {

        this.source = source;

    }

    @Override
    public Question createQuestion() {

        QuestionData data = source.getQuestionData();

        return new EssayQuestion(

                data.getText(),

                data.getPoints(),

                data.getDifficulty()

        );

    }

    @Override
    public QuestionRenderer createRenderer() {

        return new EssayRenderer();

    }

    @Override
    public QuestionEvaluator createEvaluator() {

        return new EssayEvaluator();

    }

}