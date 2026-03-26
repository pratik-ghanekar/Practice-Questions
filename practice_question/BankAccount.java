package practice_question;

public class BankAccount {
    double balance;

    public static void main(String[] args) {
        BankAccount b = new BankAccount();
        b.balance = 800;

        if(b.balance < 1000) {
            System.out.println("Low Balance");
        } else {
            System.out.println("Sufficient Balance");
        }
    }
}
