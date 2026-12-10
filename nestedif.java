import java.util.Scanner;

public class nestedif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER MARKS:");
        int marks = sc.nextInt();

        if (marks >= 35) {
            System.out.println("you are pass");
            if (marks >= 75) {
                System.out.println("DISTINCTION");
            } else {
                System.out.println("NOT DISTINCTION");
            }
        } else {
            System.out.println("You are fail");
        }
        sc.close();
    }
}
