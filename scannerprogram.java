import java.util.Scanner;

public class scannerprogram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = sc.nextLine();
        System.out.println("Enter your salary:");
        double salary = sc.nextDouble();
        System.out.println("Enter your company name:");
        String company = sc.next();

        System.out.println(name);
        System.out.println(salary);
        System.out.println(company);
        sc.close();
    }
}
