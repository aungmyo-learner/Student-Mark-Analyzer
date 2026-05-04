import java.util.List;

public class Summary {
	private final int answerStudent;
	private final List<Student> passStudents;
	private final List<Student> failStudents;
	private final int lowestMark;
	private final int highestMark;
	public Summary(int answerStudent, List<Student> passStudents, List<Student> failStudents,
			int lowestMark, int highestMark) {
		this.answerStudent = answerStudent;
		this.passStudents = passStudents;
		this.failStudents = failStudents;
		this.lowestMark = lowestMark;
		this.highestMark = highestMark;
	}
	public int getAnswerStudent() {return answerStudent;}
	public List<Student> getPassStudents() {return passStudents;}
	public List<Student> getFailStudents() {return failStudents;}
	public int getLowestMark() {return lowestMark;}
	public int getHighestMark() {return highestMark;}
}
