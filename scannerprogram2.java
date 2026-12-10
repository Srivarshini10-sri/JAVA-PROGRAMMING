import java.util.Scanner;

public class scannerprogram2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter ipl team name:");
        String team = sc.nextLine();
        System.out.println("Enter captain name:");
        String captain = sc.nextLine();
        System.out.println("Enter number of trophoys:");
        int trophoys = sc.nextInt();

        System.out.println(team);
        System.out.println(captain);
        System.out.println(trophoys);
        sc.close();
    }
}