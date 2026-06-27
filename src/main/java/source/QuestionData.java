package source;

public class QuestionData {

    private final String text;
    private final int points;
    private final String difficulty;

    public QuestionData(String text,
                        int points,
                        String difficulty) {

        this.text = text;
        this.points = points;
        this.difficulty = difficulty;
    }

    public String getText() {
        return text;
    }

    public int getPoints() {
        return points;
    }

    public String getDifficulty() {
        return difficulty;
    }
}