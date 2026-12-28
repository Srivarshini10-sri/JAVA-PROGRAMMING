import java.util.Scanner;

public class password {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE PASSWORD : ");
        String password = sc.nextLine();
        if (password.length() < 8) {
            throw new IllegalArgumentException("Password must contain atleast 8 characters");
        }
        System.out.println("Password accepted");
        sc.close();
    }
}
