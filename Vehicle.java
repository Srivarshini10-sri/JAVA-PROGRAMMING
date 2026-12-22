public class Vehicle {
    String brand = "MAHINDRA";

    void displayVehicle() {
        System.out.println("BRAND : " + brand);
    }
}

class Car extends Vehicle {
    String model = "THAR";

    void displayCar() {
        System.out.println("MODEL : " + model);
    }
}

class Thar extends Car {
    int seating = 4;

    void displayThar() {
        System.out.println("SEATING : " + seating);
    }
}

class Main7 {
    public static void main(String[] args) {
        Thar e = new Thar();
        e.displayVehicle();
        e.displayCar();
        e.displayThar();
    }
}


