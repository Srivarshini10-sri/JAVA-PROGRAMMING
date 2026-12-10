import java.util.Scanner;

public class elseifcondition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("IF RCB WON:");
        String RCB = sc.nextLine();

        if (RCB.equals("yes")) {
            System.out.println("ESALA CUP NAMDHU");
        } else {
            System.out.println("ESALA CUP IS NOT NAMDHU");
        }

        sc.close();

    }

}
