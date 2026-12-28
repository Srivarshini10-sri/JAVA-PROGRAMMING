import java.util.Scanner;

public class account {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter balance: ");
        double balance = sc.nextDouble();
        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();
        try {
            if (amount > balance || amount <= 0) {
                throw new IllegalArgumentException("Invalid amount");
            }
            System.out.println("Remaining balance: " + (balance - amount));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}