import java.util.Scanner;

class Employee {
    String name;
    int salary;
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee e1 = new Employee();
        Employee e2 = new Employee();
        System.out.print("Enter first employee name: ");
        e1.name = sc.next();
        System.out.print("Enter first salary: ");
        e1.salary = sc.nextInt();
        System.out.print("Enter second employee name: ");
        e2.name = sc.next();
        System.out.print("Enter second salary: ");
        e2.salary = sc.nextInt();
        if (e1.salary > e2.salary) {
            System.out.println("Highest Salary: " + e1.name);
            System.out.println("Salary: " + e1.salary);
        } else {
            System.out.println("Highest Salary: " + e2.name);
            System.out.println("Salary: " + e2.salary);
        }
    }
}
