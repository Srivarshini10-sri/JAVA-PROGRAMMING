public class handling {
    public static void main(String[] args) {
        int age = 20;
        try {
            if (age < 18) {
                throw new ArithmeticException("NOT ELIGIBLE TO VOTE");
            }
            System.out.println("ELIGIBLE TO VOTE");
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("PROGRAM COMPLETED");
    }
}
