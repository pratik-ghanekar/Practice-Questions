package practice_question;

public class status {
    void checkStatus(int choice) {
        switch(choice) {
            case 1: System.out.println("Login Success");
            break;
            case 2: System.out.println("Invalid Password");
            break;
            case 3: System.out.println("Account Locked");
            break;
            default: System.out.println("Invalid choice");
        }
    }


    public static void main(String[] args) {

        status obj = new status();
        obj.checkStatus(2);
    }
}


