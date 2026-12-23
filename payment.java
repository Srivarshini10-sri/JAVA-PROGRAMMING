class payment {
    void pay(String mode, double amount) {
        System.out.println("PAYING" + amount + "VIA" + mode);
    }
}

class upipayment extends payment {
    @Override
    void pay(String mode, double amount) {
        System.out.println("ZERO-FREE UPI " + amount + mode);
    }
}

class Main16 {
    public static void main(String[] args) {
        payment p = new upipayment();
        p.pay("GPAY", 1200.50);
    }
}
