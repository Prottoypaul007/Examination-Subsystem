package renderer;

import question.Question;

public class MCQRenderer implements QuestionRenderer {

    @Override
    public void render(Question question) {

        System.out.println("----- MCQ -----");
        System.out.println(question.getText());

        System.out.println("A) Factory");
        System.out.println("B) Builder");
        System.out.println("C) Singleton");
        System.out.println("D) Observer");
    }
}