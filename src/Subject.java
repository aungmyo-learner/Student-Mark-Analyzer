public class Subject {
	private final SubjectName name;
	private int mark;
	public Subject(SubjectName name) {
		this.name = name;
	}
	public SubjectName getName() {return name;}
	public int getMark() {return mark;}
	public void setMark(int mark) { this.mark = mark;}
}
