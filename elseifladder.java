import java.util.Scanner;

public class elseifladder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER THE MARK : ");
        int mark = sc.nextInt();

        if (mark >= 90) {
            System.out.println("GRADE A");
        } else if (mark >= 80) {
            System.out.println("GRADE B");
        } else if (mark >= 70) {
            System.out.println("GRADE C");
        } else if (mark >= 60) {
            System.out.println("GRADE D");
        } else if (mark >= 50) {
            System.out.println("GRADE C");
        } else {
            System.out.println("FAIL");
        }
    }

}
