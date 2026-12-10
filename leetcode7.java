import java.util.Scanner;

public class leetcode7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        int b = 0;
        while (a != 0) {
            int digit = a % 10;
            b = b * 10 + digit;
            a = a / 10;
        }
        System.out.println("Reversed number: " + b);
    }
}
