class Student {
    String name;
    int age;
    String department;

    Student() {
        name = "Unknown";
        age = 0;
        department = "Not assigned";
    }

    Student(String n) {
        name = n;
        age = 20;
        department = "CSE";
    }

    Student(String n, int a) {
        name = n;
        age = a;
        department = "AI&DS";
    }

    Student(String n, int a, String d) {
        name = n;
        age = a;
        department = d;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
        System.out.println();
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("ABC");
        Student s3 = new Student("XYZ", 20);
        Student s4 = new Student("ZZZ", 30, "EEE");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}