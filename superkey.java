class fruit {
    String name = "MANGO";
}

class juice extends fruit {
    String name = "APPLE JUICE";

    void display() {
        System.out.println(name);
        System.out.println(super.name);
    }
}

class main {
    public static void main(String[] args) {
        juice c = new juice();
        c.display();
    }
}
