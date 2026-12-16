import java.util.Scanner;

public class findlargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER NUMBER OF ROWS : ");
        int rows = sc.nextInt();
        System.out.print("ENTER NUMBER OF COLUMNS : ");
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];
        System.out.println("ENTER MATRIX OF ELEMENTS : ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int max = arr[0][0];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (arr[i][j] > max) {
                    max = arr[i][j];
                }
            }
        }
        sc.close();
        System.out.println("THE MAXIUM ELEMENT IN THE ARRAY IS : " + max);
    }

}
