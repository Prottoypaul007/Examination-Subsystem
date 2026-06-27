package exam;

public class MidtermExam implements Exam {

    @Override
    public String getType() {
        return "Midterm Exam";
    }

    @Override
    public void displayInfo() {
        System.out.println("========== Midterm Exam ==========");
        System.out.println("Attempts           : Single");
        System.out.println("Duration           : Moderate");
        System.out.println("Negative Marking   : Enabled");
        System.out.println("Purpose            : Assessment");
    }
}