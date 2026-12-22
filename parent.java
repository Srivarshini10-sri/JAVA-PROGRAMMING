class parent {
    void display() {
        System.out.println("PARENT CLASS METHOD");
    }
}

class Child extends parent {
    void display() {
        System.out.println("CHILD CLASS METHOD");
    }

    void show() {
        display();
        super.display();
    }
}

class Main9 {
    public static void main(String[] args) {
        Child c = new Child();
        c.show();
    }
}
