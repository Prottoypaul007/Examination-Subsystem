package source;

public class BankQuestionSource implements QuestionSource {

    private final QuestionData data;

    public BankQuestionSource(QuestionData data) {

        this.data = data;

    }

    @Override
    public QuestionData getQuestionData() {

        return data;

    }

}