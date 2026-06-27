package renderer;

import question.Question;

public class ProgrammingRenderer implements QuestionRenderer {

    @Override
    public void render(Question question) {

        System.out.println("----- PROGRAMMING -----");
        System.out.println(question.getText());
        System.out.println("Write your Java code.");
    }
}