import java.util.Scanner;

public class largestnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a > b) {
            System.out.println("LARGEST NUM :" + a);
        } else {
            System.out.println("LARGEST NUM :" + b);
        }
    }
}
