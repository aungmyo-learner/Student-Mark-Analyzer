import java.util.Scanner;

public class StudentMarksAnalyzer {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ExamRepository list = new ExamRepository();
		Service servie = new Service(list);
		Presentation uI = new Presentation(sc);
		Controller controller = new Controller(servie, uI);
		controller.control();
		sc.close();
	}
}
