class methodoverriding {
    void sound() {
        System.out.println("ANIMAL MAKES A SOUND");
    }
}

class Dog extends methodoverriding {
    @Override
    void sound() {
        System.out.println("DOG BARKS");
    }
}

class Cat extends methodoverriding {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

class Main15 {
    public static void main(String[] args) {
        methodoverriding animal = new methodoverriding();
        animal.sound();

        methodoverriding animals = new methodoverriding();
        animals.sound();
    }
}