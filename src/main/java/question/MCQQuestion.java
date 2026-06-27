package question;

public class MCQQuestion implements Question {

    private final String text;
    private final int points;
    private final String difficulty;

    public MCQQuestion(String text,
                       int points,
                       String difficulty) {

        this.text = text;
        this.points = points;
        this.difficulty = difficulty;

    }

    @Override
    public String getType() {

        return "MCQ";

    }

    @Override
    public String getText() {

        return text;

    }

    @Override
    public int getPoints() {

        return points;

    }

    @Override
    public String getDifficulty() {

        return difficulty;

    }
}