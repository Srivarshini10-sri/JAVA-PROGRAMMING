import java.util.Scanner;

public class registration {
    static void checkage(int age) throws Exception {
        if (age < 18) {
            throw new Exception("NOT ELIGIBLE");
        }
        System.out.println("ELIGIBLE FOR RESISTRATION");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER AGE : ");
        int age = sc.nextInt();
        try {
            checkage(age);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}