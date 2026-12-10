import java.util.Scanner;

public class ifcondition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks:");
        int marks = sc.nextInt();
        System.out.println(marks);
        if (marks >= 35) {
            System.out.println("you are pass");
        }
        sc.close();
    }
}
