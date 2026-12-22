public class animal {
    void eat() {
        System.out.println("ANIMAL IS EATING");
    }
}

class Dog extends animal {
    void bark() {
        System.out.println("DOG IS BARKING");
    }
}

class main7 {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.bark();
    }
}
