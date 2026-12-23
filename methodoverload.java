class MethodOverload {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    double add(double b, int a) {
        return b + a;
    }
}

class Main13 {
    public static void main(String[] args) {
        MethodOverload m = new MethodOverload();
        System.out.println(m.add(10, 20));
        System.out.println(m.add(27, 29, 30));
        System.out.println(m.add(10.5, 20.5));
        System.out.println(m.add(10.5, 20));
    }
}
