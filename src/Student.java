import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student {
	private final String name;
	private List<Subject> subjects = new ArrayList<>();
	public Student(String name) {
		this.name = name;
	}
	public String getName() {return name;}
	public List<Subject> getSubjects(){return Collections.unmodifiableList(subjects);}
	void addSubject(SubjectName subject, int mark) {
		add(subject, mark);
	}
	private void add(SubjectName s, int mark) {
		Subject subject =findSubject(s);
		if(subject == null) {
			subject = new Subject(s);
			subjects.add(subject);
		}
		subject.setMark(mark);
	}
	boolean isPassExam() {
		return isPass();
	}
	private boolean isPass() {
		for (Subject subject : subjects) {
			if(subject.getMark()<40) return false;
		}
		return true;
	}
	boolean isDistinction() {
		return distinction();
	}
	private boolean distinction() {
		for (Subject subject : subjects) {
			switch (subject.getName()) {
			case Myanmar:
			case English:
				if(subject.getMark() >=75) return true;
				break;
			case Mathemathicsm:
			case Chemistry:
			case Physics:
			case Biology:
			case Ecology:
				if(subject.getMark() >=80) return true;
				break;
			}
		}
		return false;
	}
	public List<Subject> getDistinctionSubjects() {
		return distinctionSubjects();
	}
	private List<Subject> distinctionSubjects() {
		List<Subject> distinctionSubjects = new ArrayList<>();
		for (Subject subject : subjects) {
			switch (subject.getName()) {
			case Myanmar:
			case English:
				if(subject.getMark() >=75)
					distinctionSubjects.add(subject);
				break;
			case Mathemathicsm:
			case Chemistry:
			case Physics:
			case Biology:
			case Ecology:
				if(subject.getMark() >=80)
					distinctionSubjects.add(subject);					
				break;
			}
		}
		return distinctionSubjects;
	}
	int getTotalMark() {
		int totalMark =0;
		for (Subject subject : subjects) {
			totalMark += subject.getMark();
		}
		return totalMark;
	}
	private Subject findSubject(SubjectName name) {
		Subject subject = null;
		for (Subject s : subjects) {
			if(s.getName().equals(name)) {
				subject = s;
				break;
			}
		}
		return subject;
	}
}
