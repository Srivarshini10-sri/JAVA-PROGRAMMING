import java.util.Scanner;

public class agecitizenship {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER YOUR AGE:");
        int age = sc.nextInt();
        System.out.println("ENTER YOUR CITIZENSHIPSTATUS:");
        String citizenshipstatus = sc.next();

        if (age >= 18) {
            System.out.println("you are eligible to vote");
            if (citizenshipstatus.equals("INDIAN")) {
                System.out.println("YOU ARE ELIGIBLE FOR CITIZENSHIP");
            } else {
                System.out.println("YOU ARE NOT ELIGIBLE FOR CITIZENSHIP");
            }
        } else {
            System.out.println("you are not eligible to vote");
        }
        sc.close();
    }
}