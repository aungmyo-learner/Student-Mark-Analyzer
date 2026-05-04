import java.util.List;

public class Service {
	private final ExamRepository collect;
	public Service(ExamRepository collect) {
		this.collect = collect;
	}
	Status isExistExam(String name) {
		return isExist(name);
	}
	private Status isExist(String name) {
		Status status = null;
		if(validWords(name)) {
			Exam exam = collect.findExam(name);
			if(exam == null) {
				status = Status.Not_Exist;
			}else {
				status = Status.Exist;
			}
		}
		return status;
	}
	public void createExam(String name) {
		if(validWords(name)) {
			Exam exam = collect.findExam(name);
			if(exam == null) {
				exam = new Exam(name);
				collect.add(exam);
			}
		}
	}
	public void addStudentToExam(String examName,StudentInfo request) {
		Exam exam = collect.findExam(examName);
		if(exam != null) {
			if(validWords(request.getName()) && validMark(request.getMarks())) {
				collect.addStudent(exam, request);
			}
		}
	}
	public Summary wantToKnowExam(String name) {
		Summary summary = null;
		if(validWords(name)) {
			Exam exam = collect.findExam(name);
			if(exam != null) {
				int existInExam = exam.getSubmitStudent();
				List<Student> passStudents = exam.getPassStudents();
				List<Student> failStudents = exam.getFailStudents();
				int highestMark = exam.getHighestMark();
				int lowestMark = exam.getLowestMark();
				summary = new Summary(existInExam, passStudents, failStudents, lowestMark, highestMark);
			}
		}
		return summary;
	}
	private boolean validWords(String name) {
		return !name.isBlank();
	}
	private boolean validMark(int mark) {
		return !(mark <0);
	}
}
