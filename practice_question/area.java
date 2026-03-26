package practice_question;

public class area {
	void areas(String choice) {
		switch(choice) {
		case "Circle":int r=5;
		System.out.println(3.14*r*r);
		break;
		case "Square":int s=40;
		System.out.println(s*s);
		break;
		case "Rectangle":int l=20,b=40;
		System.out.println(l*b);
		break;
		}
		
	}
	public static void main(String[] args) {
		area obj1=new area();
		obj1.areas("Circle");
	}

}
