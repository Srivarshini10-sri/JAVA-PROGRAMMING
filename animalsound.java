abstract class animalsound {
    abstract void sound();

    static class Dog extends animalsound {
        @Override
        void sound() {
            System.out.println("DOG BARKS");
        }
    }

    static class Cat extends animalsound {
        @Override
        void sound() {
            System.out.println("CAT MEOWS");
        }
    }

    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();
        d.sound();
        c.sound();
    }
}