package practice_question;

public class lang {
	void language(int choice) {
		switch(choice) {
		case 1:System.out.println("java");
		break;
		case 2:System.out.println("python");
		break;
		case 3:System.out.println("c++");
		break;
		case 4:System.out.println("javascript");
		break;
		case 5:System.out.println("SQL");
		break;
		default:System.out.println("enter again");	
		
		}
	}
	public static void main(String[] args) {
		lang cho=new lang();
		cho.language(3);
	}

}
