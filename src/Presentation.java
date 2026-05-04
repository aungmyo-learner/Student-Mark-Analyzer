import java.util.List;
import java.util.Scanner;

public class Presentation {
	private final Scanner sc;
	public Presentation(Scanner sc) {
		this.sc = sc;
	}
	public String aksAnswerExame() {
		System.out.println("Enter Exam's name.");
		return sc.nextLine().toLowerCase().trim();
	}
	public Menu notHaveExam() {
		while(true) {
			System.out.println("Your Exam isn't exist.\n1. Do you list your exam?  0.Cancel");
			char ch =sc.nextLine().charAt(0);
			Menu menu = Menu.forCreate(ch);
			if(menu != null) return menu;
		}
	}
	public Menu askAddStudent() {
		while (true) {
			System.out.println("1.Add Student 0.Exit");
			char ch = sc.nextLine().charAt(0);
			Menu menu = Menu.forAddStudent(ch);
			if(menu != null) return menu;
		}
	}
	public StudentInfo askStudentExamInfo(String examName) {
		StudentInfo request = null;
		SubjectName subjectName = null;
		System.out.println("Enter Your Name for " + examName + " Exam");
		String name = sc.nextLine().toLowerCase().trim();
		if(name.isBlank()) {
			request = new StudentInfo(name, subjectName, 0);
		}else {
			char subject;
			int mark;
			while(true) {
				System.out.println("Choice:\n1.Myanmar\n2.English\n3.Mathematics\n4.Chemistry\n5.Physics\n6.Biology\n7.Ecology");
				subject = sc.nextLine().charAt(0);
				subjectName = SubjectName.isSubject(subject);
				if(subjectName != null) break;
			}
			while(true) {
				System.out.println("Enter mark.");
				mark = Integer.parseInt(sc.nextLine());
				if(mark >=0) break;
				else System.out.println("Your mark is being negative");
			}
			request = new StudentInfo(name, subjectName, mark);
		}
		return request;
	}
	public Menu readCommand() {
		while (true) {
			System.out.println("1.Continue 0.Stop");
			char cmd = sc.nextLine().charAt(0);
			Menu menu = Menu.forStop(cmd);
			if(menu != null) return menu;
		}
	}
	public String wantToKnowExam() {
		while(true) {
			System.out.println("Enter you want to know exam.");
			String exam = sc.nextLine().toLowerCase().trim();
			if(!exam.isBlank()) return exam;
		}
	}
	public void reportResult(Summary result) {
		if(result != null) {
			int answerCountStudent = result.getAnswerStudent();
			List<Student> passStudents = result.getPassStudents();
			List<Student> failStudents = result.getFailStudents();	
			int highestMark = result.getHighestMark();
			int lowestMark = result.getLowestMark();
			showPassStudent(answerCountStudent, passStudents, highestMark, lowestMark);
			showFailStudent(failStudents);
		}else {
			System.out.println("Haven't!");
		}
	}
	private void showPassStudent(int answerCountStudent, List<Student> passStudents, int highestMark, int lowestMark) {
		System.out.println("Answer Student: " + answerCountStudent);
		System.out.println("Passed and  Distinction Student's List.");
		for (Student student : passStudents) {
			System.out.print(student.getName() + " \t");
			List<Subject> subjects = student.getDistinctionSubjects();
			for (Subject subject : subjects) {
				System.out.print(subject.getName() + " ");
			}
			System.out.println();
		}
		System.out.println("___________________________________________");

		System.out.println("Highest Mark: " + highestMark);
		System.out.println("Lowest Mark: " + lowestMark);
		System.out.println("___________________________________________");
	}
	private void showFailStudent(List<Student> failStudents) {
		System.out.println("Failed Student's List.");
		for (Student student : failStudents) {
			System.out.println(student.getName());
		}
	}
}
