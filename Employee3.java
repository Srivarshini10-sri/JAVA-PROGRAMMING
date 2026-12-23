public class Employee3 {
    void calculateBonus(double salary) {
        System.out.println("EMPLOYEE BONUS");
    }
}

class Manager extends Employee3 {
    @Override
    void calculateBonus(double salary) {
        double bonus = salary * 15 / 100;
        System.out.println("SALARY : " + salary);
        System.out.println("MANAGER BONUS : " + bonus);
    }
}

class Main19 {
    public static void main(String[] args) {
        Manager m = new Manager();
        m.calculateBonus(500000);
    }
}
