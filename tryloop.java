public class tryloop {
    public static void main(String[] args) {
        int totalAmount = 5000;
        int quantity = 5;
        try {
            System.out.println("ORDER PROCESS STARTED");
            try {
                int pricePerItem = totalAmount / quantity;
                System.out.println("PRICE FIR ITEM : " + pricePerItem);
            } catch (ArithmeticException e) {
                System.out.println("ERROR : QUANTITY CANNOT BR ZERO");
            }
            System.out.println("ORDER DETAILS CHECKED");
            int[] orderIds = { 101, 102, 103, 104, 105 };
            System.out.println("ORDERID : " + orderIds[5]);
        } catch (Exception e) {
            System.out.println("ERROR :  unable to process the order");
        }
        System.out.println("APPLICATION COMPLETED");
    }

}
