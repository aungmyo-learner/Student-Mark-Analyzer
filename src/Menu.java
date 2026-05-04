public enum Menu {
	Create,
	Add,
	Continue,
	Exit;
	
	public static Menu forCreate(char ch) {
		Menu menu = null;
		switch (ch) {
		case '1':
			menu = Menu.Create;
			break;
		case '0':
			menu = Menu.Exit;
			break;
		}
		return menu;
	}
	public static Menu forAddStudent(char ch) {
		Menu menu = null;
		switch (ch) {
		case '1':
			menu = Menu.Add;
			break;
		case '0':
			menu = Menu.Exit;
			break;
		}
		return menu;
	}
	public static Menu forStop(char ch) {
		Menu menu = null;
		switch (ch) {
		case '1':
			menu = Menu.Continue;
			break;
		case '0':
			menu = Menu.Exit;
			break;
		}
		return menu;
	}
}
