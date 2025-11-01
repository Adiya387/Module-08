package Laba08.payments;

public class InternalPaymentProcessor implements IPaymentProcessor {

    @Override
    public void processPayment(double amount) {
        System.out.println("Внутренняя система: платёж принят — " + amount);
    }

    @Override
    public void refundPayment(double amount) {
        System.out.println("Внутренняя система: выполнен возврат " + amount);
    }
}
