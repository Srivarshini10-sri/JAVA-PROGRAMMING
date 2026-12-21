public class employee {
    private int salary = 300000;
    int age = 20;
    protected String dept = "AI&DS";
    public String name = "VARSHINI";

    public void displayDetails() {
        System.out.println(salary);
        System.out.println(age);
        System.out.println(dept);
        System.out.println(name);

    }
}

class main1 {
    public static void main(String[] args) {
        employee e = new employee();
        e.displayDetails();
        System.out.println("NAME : " + e.name);
        System.out.println("AGE : " + e.age);
        System.out.println("DEPARTMENT : " + e.dept);
    }
}
