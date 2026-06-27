package exam;

public class PracticeQuiz implements Exam {

    @Override
    public String getType() {
        return "Practice Quiz";
    }

    @Override
    public void displayInfo() {
        System.out.println("========== Practice Quiz ==========");
        System.out.println("Attempts           : Unlimited");
        System.out.println("Duration           : Short");
        System.out.println("Negative Marking   : Disabled");
        System.out.println("Purpose            : Practice");
    }
}