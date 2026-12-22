public class Collage {
    String Collage = "NGP COLLAGE";

    void displayCollage() {
        System.out.println(Collage);
    }
}

class Student extends Collage {
}

class Teacher extends Collage {
}

class main5 {
    public static void main(String[] args) {
        Student s = new Student();
        Teacher t = new Teacher();
        s.displayCollage();
        t.displayCollage();
    }
}