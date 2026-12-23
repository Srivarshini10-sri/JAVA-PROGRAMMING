abstract class abstraction {
    void start() {
        System.out.println("VEHICLE IS STARTING");
    }
}

class Car extends abstraction {
    void drive() {
        System.out.println("CAR IS MOVING");
    }
}

class Main20 {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
        c.drive();
    }
}