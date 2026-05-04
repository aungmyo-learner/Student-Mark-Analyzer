
public class Controller {
	private final Service service;
	private final Presentation uI;
	public Controller(Service service, Presentation uI) {
		this.service = service;
		this.uI = uI;
	}
	public void control() {
		String examName;
		StudentInfo request;
		Status state;
		Summary result = null;
		while(true) {
			Menu createMenu = null;
			Menu addMenu = null;
			Menu actionMenu = null;
			examName = uI.aksAnswerExame();
			state = service.isExistExam(examName);
			if(state == Status.Not_Exist) {
				createMenu = uI.notHaveExam();
				if(createMenu == Menu.Create) {
					service.createExam(examName);
					state = Status.Exist;
					addMenu = uI.askAddStudent();
				}
			}else {
				addMenu = uI.askAddStudent();
			}			
			if(addMenu == Menu.Add && state == Status.Exist) {
				request = uI.askStudentExamInfo(examName);
				service.addStudentToExam(examName, request);
			}
			actionMenu = uI.readCommand();
			if(actionMenu == Menu.Exit) break;
		}
		String want = uI.wantToKnowExam();
		result = service.wantToKnowExam(want);
		uI.reportResult(result);
	}
}
