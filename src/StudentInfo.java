public class StudentInfo {
	private final String name;
	private final SubjectName subject;
	private final int marks;
	public StudentInfo(String name, SubjectName subject, int marks) {
		this.name = name;
		this.subject = subject;
		this.marks = marks;
	}
	public String getName() {return name;}
	public SubjectName getSubject() {return subject;}
	public int getMarks() {return marks;}
}
