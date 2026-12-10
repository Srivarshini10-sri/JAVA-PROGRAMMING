import java.util.Scanner;

public class dowhile2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("IPL TEAM");
            System.out.println("CSK");
            System.out.println("RCB");
            System.out.println("MI");
            System.out.println("SRH");
            choice = sc.nextInt();
        } while (choice != 0);
        System.out.println("Program Exited");
        sc.close();
    }
}
