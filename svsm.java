class svsm {
    static String company = "ABC Company";
    int id;
    String name;

    svsm(int id, String name) {
        this.id = id;
        this.name = name;
    }

    static void displayCompany() {
        System.out.println("Company Name: " + company);
    }

    void displayEmployee() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
    }
}

class Main {
    public static void main(String[] args) {

        svsm e1 = new svsm(101, "Arun");
        svsm e2 = new svsm(102, "Priya");

        svsm.displayCompany();

        e1.displayEmployee();
        e2.displayEmployee();
    }
}
