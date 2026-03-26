package practice_question;

public class Employee {
    int id;
    double salary;

    public static void main(String[] args) {
        Employee e = new Employee();
        e.id = 1;
        e.salary = 60000;

        if(e.salary > 50000) {
            System.out.println("High Salary");
        } else {
            System.out.println("Normal Salary");
        }
    }
}
