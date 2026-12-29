import java.util.Stack;
import java.util.Scanner;

public class stack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> s = new Stack<>();
        System.out.println("Enter five numbers:");
        for (int i = 0; i < 5; i++) {
            s.push(sc.nextInt());
        }
        System.out.println("Stack: " + s);
        System.out.println("Enter number to search:");
        int num = sc.nextInt();
        if (s.contains(num)) {
            System.out.println("Number found");
            System.out.println("Position from top: " +
                    (s.size() - s.indexOf(num)));
        } else {
            System.out.println("Number not found");
        }
        System.out.println("Removed top number: " + s.pop());
        System.out.println("Final Stack: " + s);
        sc.close();
    }
}
