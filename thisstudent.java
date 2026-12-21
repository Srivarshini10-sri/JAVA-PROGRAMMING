public class thisstudent {
    String name = "VARSHINI";

    void display() {
        System.out.println(name);
    }

    void show(thisstudent s) {
        s.display();
    }

    void callDisplay() {
        show(this);
    }
}

class Main3 {
    public static void main(String[] args) {

        thisstudent s1 = new thisstudent();

        s1.callDisplay();
    }
}
