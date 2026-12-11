import java.util.Scanner;

public class amstrongnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER THE NUMBERE:");
        int n = sc.nextInt();
        int original = n;
        int count = 0;
        int temp = n;
        int sum = 0;
        if (n < 0) {
            System.out.println("NOT AN AMSTRONG NUMBER");
        } else {
            do {
                count++;
                temp = temp / 10;
            } while (temp != 0);
            temp = n;
            while (temp != 0) {
                int digit = temp % 10;
                sum = sum + (int) Math.pow(digit, count);
                temp = temp / 10;
            }
        }
        if (sum == original) {
            System.out.println(original + "  is an amstrong number");
        } else {
            System.out.println(original + "  is not an amstrong number");
        }
    }
}
