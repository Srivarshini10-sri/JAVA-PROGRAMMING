class Student {
    String name;

    static void changeName(Student s) {
        s.name = "VARSHINI";
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "SRI";
        System.out.println("BEFORE : " + s1.name);
        changeName(s1);
        System.out.println("AFTER : " + s1.name);
    }
}
