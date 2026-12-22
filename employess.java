public class employess {
    String Emp_id = "EM001";
    String Name = "VARSHINI";
    double salary = 150000.00;

    void displayempdetails() {
        System.out.println("EMP_ID" + Emp_id);
        System.out.println("NAME : " + Name);
        System.out.println("SALARY : " + salary);
    }
}

class developer extends employess {
}

class Manager extends employess {
}

class main6 {
    public static void main(String[] args) {
        developer d = new developer();
        Manager m = new Manager();
        d.displayempdetails();
        m.displayempdetails();

    }
}