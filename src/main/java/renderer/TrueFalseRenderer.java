package renderer;

import question.Question;

public class TrueFalseRenderer implements QuestionRenderer {

    @Override
    public void render(Question question) {

        System.out.println("----- TRUE/FALSE -----");
        System.out.println(question.getText());
        System.out.println("1. True");
        System.out.println("2. False");
    }
}