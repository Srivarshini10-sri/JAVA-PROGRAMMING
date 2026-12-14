import java.util.Scanner;

public class arraytwod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER ROWS:");
        int rows = sc.nextInt();
        System.out.print("ENETR COLUMNS:");
        int columns = sc.nextInt();
        int[][] arr = new int[rows][columns];
        System.out.println("ENTER ARRAY ELEMENTS:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("2D array:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}