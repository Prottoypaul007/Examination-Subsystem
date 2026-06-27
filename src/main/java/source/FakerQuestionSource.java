package source;

public class FakerQuestionSource implements QuestionSource {

    private final String type;

    public FakerQuestionSource(String type) {

        this.type = type;

    }

    @Override
    public QuestionData getQuestionData() {

        return switch (type) {

            case "MCQ" ->

                    new QuestionData(
                            "Generated MCQ Question",
                            2,
                            "Medium"
                    );

            case "Essay" ->

                    new QuestionData(
                            "Generated Essay Question",
                            10,
                            "Hard"
                    );

            case "Programming" ->

                    new QuestionData(
                            "Generated Programming Problem",
                            20,
                            "Hard"
                    );

            default ->

                    new QuestionData(
                            "Generated True False",
                            1,
                            "Easy"
                    );

        };

    }
}