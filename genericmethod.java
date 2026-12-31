public class genericmethod {
    public static <T> void display(T value) {
        System.out.println("VALUE : " + value);
    }

    public static void main(String[] args) {
        display(100);
        display("JAVA PROGRAM");
        display(454.37);
        display("A");
    }
}
