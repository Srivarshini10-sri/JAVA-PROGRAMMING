public class bank {
    private double balance;

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("AMOUNT DEPOSITED : " + amount);
        } else {
            System.out.println("INVALID DEPOSIT AMOUNT : ");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("AMOUNT WITHDRAW : " + amount);
        } else {
            System.out.println("INSUFFICIENT AMOUNT");
        }
    }

    public void displayBalance() {
        System.out.println("CURRENT BALANCE : " + balance);
    }
}

class bankMain {
    public static void main(String[] args) {
        bank account = new bank();
        account.deposit(50000);
        account.withdraw(20000);
        account.displayBalance();
    }
}
