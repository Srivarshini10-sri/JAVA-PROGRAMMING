public class staticinstance {
    String name;

    static void displaymoviename() {
        System.out.println("JANA NAYAGAN");
    }

    void displaycharacter() {
        System.out.println("CHARACTER NAME : " + name);
    }

    public static void main(String[] args) {
        staticinstance.displaymoviename();

        staticinstance c1 = new staticinstance();
        c1.name = "VIJAY";
        c1.displaycharacter();
    }
}
