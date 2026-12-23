class vehiclesound {
    void start() {
        System.out.println("Vehicle is starting");
    }
}

class Car extends vehiclesound {
    void start() {
        System.out.println("Beep sound");
    }
}

class Bike extends vehiclesound {
    void start() {
        System.out.println("Vroom sound");
    }
}

class Bus extends vehiclesound {
    void start() {
        System.out.println("Horn sound");
    }
}

class Main18 {
    public static void main(String[] args) {
        Car c = new Car();
        Bike b = new Bike();
        Bus d = new Bus();

        c.start();
        b.start();
        d.start();
    }
}
