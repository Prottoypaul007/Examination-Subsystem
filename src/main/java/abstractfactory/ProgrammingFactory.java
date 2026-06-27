package abstractfactory;

import evaluator.*;
import question.*;
import renderer.*;
import source.*;

public class ProgrammingFactory implements QuestionFactory {

    private final QuestionSource source;

    public ProgrammingFactory(QuestionSource source) {

        this.source = source;

    }

    @Override
    public Question createQuestion() {

        QuestionData data = source.getQuestionData();

        return new ProgrammingQuestion(

                data.getText(),

                data.getPoints(),

                data.getDifficulty()

        );

    }

    @Override
    public QuestionRenderer createRenderer() {

        return new ProgrammingRenderer();

    }

    @Override
    public QuestionEvaluator createEvaluator() {

        return new ProgrammingEvaluator();

    }

}