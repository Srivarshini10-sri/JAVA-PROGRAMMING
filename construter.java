public class construter {
    String name;
    int age;
    double mark;

    void display() {
        System.out.println("STUDENT NAME : " + name);
        System.out.println("STUDENT AGE : " + age);
        System.out.println("STUDENT MARK : " + mark);
    }

    public static void main(String[] args) {
        construter s1 = new construter();
        s1.display();
    }
}