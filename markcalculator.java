class markcalculator {
    int calculate(int a, int b, int c) {
        return a + b + c;
    }

    double calculate(double total, int n) {
        return total / n;
    }

    public static void main(String[] args) {

        markcalculator s = new markcalculator();

        int total = s.calculate(100, 90, 70);
        double average = s.calculate(total, 3);

        System.out.println("TOTAL MARKS : " + total);
        System.out.println("AVERAGE MARKS : " + average);
    }
}
