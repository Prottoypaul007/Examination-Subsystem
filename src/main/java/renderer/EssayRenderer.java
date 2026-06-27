package renderer;

import question.Question;

public class EssayRenderer implements QuestionRenderer {

    @Override
    public void render(Question question) {

        System.out.println("----- ESSAY -----");
        System.out.println(question.getText());
        System.out.println("Write your answer below:");
    }
}