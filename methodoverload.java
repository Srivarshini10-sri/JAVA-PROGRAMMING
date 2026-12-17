public class methodoverload {
    static int sub(int a, int b) {
        return a - b;
    }

    static int div(int a, int b) {
        return a / b;
    }

    static int mul(int a, int b, int c) {
        return a * b * c;
    }

    public static void main(String[] args) {
        System.out.println(sub(50, 30));
        System.out.println(div(50, 5));
        System.out.println(mul(2, 3, 4));
    }
}
