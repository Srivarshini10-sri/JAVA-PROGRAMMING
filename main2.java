class encapsulation {
    private int marks = 90;

    public void displayMarks() {
        System.out.println("Student mark:" + marks);
    }
}

public class main2 {
    public static void main(String[] args) {
        encapsulation e1 = new encapsulation();
        // e1.marks = 105;
        e1.displayMarks();
    }
}
