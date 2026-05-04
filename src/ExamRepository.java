import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ExamRepository {
	private List<Exam> exams = new ArrayList<>();
	public List<Exam> getExams(){return Collections.unmodifiableList(exams);}
	
	void add(Exam exam) {
		exams.add(exam);
	}
	void addStudent(Exam exam, StudentInfo request) {
		Student student = exam.findByName(request.getName());
		if(student == null) {
			student = new Student(request.getName());
			exam.addStudent(student);
		}
		student.addSubject(request.getSubject(), request.getMarks());
	}
	public Exam findExam(String name) {
		Exam exam = null;
		for (Exam e : exams) {
			if (e.getExamName().equals(name)) {
				exam = e;
				break;
			}
		}
		return exam;
	}
}
