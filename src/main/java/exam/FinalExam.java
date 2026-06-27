package exam;

public class FinalExam implements Exam {

    @Override
    public String getType() {
        return "Final Exam";
    }

    @Override
    public void displayInfo() {
        System.out.println("========== Final Exam ==========");
        System.out.println("Attempts           : Single");
        System.out.println("Duration           : Long");
        System.out.println("Security           : Maximum");
        System.out.println("Purpose            : Final Assessment");
    }
}