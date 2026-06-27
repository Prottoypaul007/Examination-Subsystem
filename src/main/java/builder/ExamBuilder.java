package builder;

public class ExamBuilder {

    private String title;

    private int duration;

    private int passingScore;

    private boolean negativeMarking;

    private boolean questionShuffle;

    private boolean autoSubmit;

    private boolean calculatorAllowed;

    public ExamBuilder setTitle(String title){

        this.title = title;

        return this;

    }

    public ExamBuilder setDuration(int duration){

        this.duration = duration;

        return this;

    }

    public ExamBuilder setPassingScore(int score){

        this.passingScore = score;

        return this;

    }

    public ExamBuilder enableNegativeMarking(){

        negativeMarking = true;

        return this;

    }

    public ExamBuilder enableShuffle(){

        questionShuffle = true;

        return this;

    }

    public ExamBuilder enableAutoSubmit(){

        autoSubmit = true;

        return this;

    }

    public ExamBuilder allowCalculator(){

        calculatorAllowed = true;

        return this;

    }

    public ExamConfiguration build(){

        return new ExamConfiguration(

                title,

                duration,

                passingScore,

                negativeMarking,

                questionShuffle,

                autoSubmit,

                calculatorAllowed

        );

    }

}