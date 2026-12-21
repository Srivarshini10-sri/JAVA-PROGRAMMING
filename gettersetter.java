public class gettersetter {
    private String name;
    private int marks;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setmarks(int marks) {
        if (marks > 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks");
        }
    }

    public int getmarks() {
        return marks;
    }
}

class Main4 {
    public static void main(String[] args) {
        gettersetter e1 = new gettersetter();
        e1.setName("VARSHINI");
        e1.setmarks(96);
        System.out.println("Student Name: " + e1.getName());
        System.out.println("Student Marks: " + e1.getmarks());
    }
}
