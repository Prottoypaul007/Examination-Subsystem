package util;

import builder.ExamConfiguration;
import exam.Exam;
import question.Question;

import java.util.List;

public class DashboardPrinter {

    public static void print(

            Exam exam,

            ExamConfiguration config,

            String source,

            List<Question> questions

    ){

        System.out.println();

        System.out.println("====================================================");

        System.out.println("EXAM CREATED SUCCESSFULLY");

        System.out.println("====================================================");

        System.out.println("Type: " + exam.getType());

        System.out.println("Title: " + config.getTitle());

        System.out.println("Duration: " +
                config.getDuration() +
                " minutes");

        System.out.println("Passing Score: " +
                config.getPassingScore() +
                " Marks");

        System.out.println();

        System.out.println("Configuration Profiles:");

        System.out.println(

                config.isNegativeMarking()

                        ? "✓ Negative Marking Enabled"

                        : "✗ Negative Marking Disabled"

        );

        System.out.println(

                config.isQuestionShuffle()

                        ? "✓ Question Shuffle Activated"

                        : "✗ Question Shuffle Disabled"

        );

        System.out.println(

                config.isCalculatorAllowed()

                        ? "✓ Embedded Calculator Allowed"

                        : "✗ Embedded Calculator Allowed"

        );

        System.out.println(

                config.isAutoSubmit()

                        ? "✓ Auto Submit On Timeout"

                        : "✗ Auto Submit Disabled"

        );

        System.out.println();

        System.out.println(

                "Question Sourcing Strategy: "

                        + source

        );

        System.out.println();

        System.out.println(

                "Compiled Structural Components:"

        );

        for(Question q : questions){

            System.out.println(

                    "- [Type: "

                            + q.getType()

                            + "] Points: "

                            + q.getPoints()

                            + " Difficulty: "

                            + q.getDifficulty()

            );

        }

        System.out.println();

        System.out.println("====================================================");

    }

}