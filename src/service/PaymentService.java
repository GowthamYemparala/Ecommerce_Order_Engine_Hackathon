package service;

public class PaymentService {

    public static boolean pay() {
        for (int i = 0; i < 3; i++) {
            if (Math.random() > 0.3) {
                System.out.println("Payment Successful");
                return true;
            }
            System.out.println("Retrying Payment...");
        }
        return false;
    }
}