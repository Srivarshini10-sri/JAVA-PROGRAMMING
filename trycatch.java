public class trycatch {
    public static void main(String[] args) {
        int[] numbers = { 10, 20, 30, 40, 50, 60, 70 };
        try {
            int result = 10 / 2;
            System.out.println(result);
            System.out.println(numbers[2]);
        } catch (ArithmeticException e) {
            System.out.println("CANNOT DIVIDE BY ZERO");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("INVALID ARRAY INDEX");
        }
        System.out.println("PROGRAM COMPLETED");
    }
}
