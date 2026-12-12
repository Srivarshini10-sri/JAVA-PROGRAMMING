public class array3 {
    public static void main(String[] args) {
        int[] a = { 10, 20, 30, 40, 50 };
        System.out.println(" METHOD 1 ;");
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }

        int[] b = new int[3];
        b[0] = 40;
        b[1] = 50;
        b[2] = 60;

        System.out.println(" METHOD 2 : ");
        for (int i = 0; i < b.length; i++) {
            System.out.println(b[i]);
        }

    }

}
