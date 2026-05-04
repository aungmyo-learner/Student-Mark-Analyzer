import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Exam {
	private final String examName;
	private List<Student> students = new ArrayList<>();
	
	public Exam(String examName) {
		this.examName = examName;
	}
	public String getExamName() {return examName;}
	public List<Student> getStudents() {return Collections.unmodifiableList(students);}
	
	public void addStudent(Student student) {
		add(student);
	}
	private void add(Student student) {
		students.add(student);
	}
	int getSubmitStudent() {
		return students.size();
	}
	List<Student> getPassStudents() {
		List<Student> passStudents = new ArrayList<>();
		for (Student student : students) {
			if(student.isPassExam()) {
				passStudents.add(student);
			}
		}
		return passStudents;
	}
	List<Student> getFailStudents() {
		List<Student> failStudents = new ArrayList<>();
		for (Student student : students) {
			if(!student.isPassExam()) {
				failStudents.add(student);
			}
		}
		return failStudents;
	}
	int getHighestMark() {
		int highestMark =0;
		for (Student student : students) {
			int totalMark = student.getTotalMark();
			if(totalMark > highestMark) {
				highestMark = totalMark;
			}
		}
		return highestMark;
	}
	int getLowestMark() {
		int lowestMark =students.getFirst().getTotalMark();
		for (Student student : students) {
			int totalMark = student.getTotalMark();
			if(totalMark < lowestMark) {
				lowestMark = totalMark;
			}
		}
		return lowestMark;
	}
	Student findByName(String name) {
		Student student = null;
		for (Student s : students) {
			if(s.getName().equals(name)) {
				student = s;
				break;
			}
		}
		return student;
	}
}
