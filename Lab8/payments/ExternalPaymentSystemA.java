package Laba08.payments;

public class ExternalPaymentSystemA {
    public void makePayment(double amount) {
        System.out.println("Система A: проведён платёж на " + amount );
    }

    public void makeRefund(double amount) {
        System.out.println("Система A: возвращено " + amount + "  на источник оплаты.");
    }
}
