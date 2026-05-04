public enum SubjectName {
	Myanmar,
	English,
	Mathemathicsm,
	Chemistry,
	Physics,
	Biology,
	Ecology;
	
	static SubjectName isSubject(char ch) {
		SubjectName name = null;
		switch (ch) {
		case '1':
			name = SubjectName.Myanmar;
			break;
		case '2':
			name = SubjectName.English;
			break;
		case '3':
			name = SubjectName.Mathemathicsm;
			break;
		case '4':
			name = SubjectName.Chemistry;
			break;
		case '5':
			name = SubjectName.Physics;
			break;
		case '6':
			name = SubjectName.Biology;
			break;
		case '7':
			name = SubjectName.Ecology;
			break;
		}
		return name;
	}
}
