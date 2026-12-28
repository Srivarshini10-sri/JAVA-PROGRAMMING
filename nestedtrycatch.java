import java.util.Scanner;

public class nestedtrycatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();
            try {
                System.out.print("Enter Basic Salary: ");
                double salary = sc.nextDouble();
                System.out.print("Enter Bonus: ");
                double bonus = sc.nextDouble();
                double total = salary + bonus;
                System.out.println("Employee Name: " + name);
                System.out.println("Final Salary: " + total);
            } catch (Exception e) {
                System.out.println("Invalid Numeric Input!");
            }
        } catch (Exception e) {
            System.out.println("Invalid Employee Details!");
        }
        sc.close();
    }
}
