public class thiskeywords {
    String name;
    int age;

    thiskeywords(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
    }

    public static void main(String[] args) {
        thiskeywords s1 = new thiskeywords("VARSHINI", 20);
        s1.display();
    }
}