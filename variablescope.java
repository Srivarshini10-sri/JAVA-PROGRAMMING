public class variablescope {
    static void change(int x) {
        x = 20;
        System.out.println("INSIDE METHOD : " + x);
    }

    public static void main(string[] args) {
        int a = 10;
        System.out.println("BEFORE METHOD : " + a);
        change(a);
        System.out.println("AFTER METHOD : " + a);
    }
}