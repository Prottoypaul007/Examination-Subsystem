import abstractfactory.*;

import builder.*;

import exam.*;

import factory.*;

import question.Question;

import source.*;

import util.DashboardPrinter;

import java.util.ArrayList;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        ExamFactory examFactory =

                new MidtermExamFactory();

        Exam exam =

                examFactory.createExam();



        ExamConfiguration config =

                new ExamBuilder()

                        .setTitle("OOP Midterm Exam")

                        .setDuration(60)

                        .setPassingScore(50)

                        .enableNegativeMarking()

                        .enableShuffle()

                        .enableAutoSubmit()

                        .build();



        List<Question> questions =

                new ArrayList<>();



        MCQBank mcqBank =

                new MCQBank();

        EssayBank essayBank =

                new EssayBank();

        ProgrammingBank programmingBank =

                new ProgrammingBank();

        TrueFalseBank tfBank =

                new TrueFalseBank();



        QuestionFactory mcqFactory =

                new MCQFactory(

                        new BankQuestionSource(

                                mcqBank.getRandomQuestion()

                        )

                );



        QuestionFactory essayFactory =

                new EssayFactory(

                        new BankQuestionSource(

                                essayBank.getRandomQuestion()

                        )

                );



        QuestionFactory progFactory =

                new ProgrammingFactory(

                        new BankQuestionSource(

                                programmingBank.getRandomQuestion()

                        )

                );



        QuestionFactory tfFactory =

                new TrueFalseFactory(

                        new BankQuestionSource(

                                tfBank.getRandomQuestion()

                        )

                );



        questions.add(

                mcqFactory.createQuestion()

        );



        questions.add(

                mcqFactory.createQuestion()

        );



        questions.add(

                essayFactory.createQuestion()

        );



        questions.add(

                progFactory.createQuestion()

        );



        questions.add(

                tfFactory.createQuestion()

        );



        DashboardPrinter.print(

                exam,

                config,

                "Question Bank Mode",

                questions

        );

    }

}