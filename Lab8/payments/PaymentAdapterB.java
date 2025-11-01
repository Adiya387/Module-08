package Laba08.payments;

public class PaymentAdapterB implements IPaymentProcessor {
    private  ExternalPaymentSystemB b;
    public PaymentAdapterB(ExternalPaymentSystemB b) { this.b = b; }

    @Override
    public void processPayment(double amount) { b.sendPayment(amount); }

    @Override
    public void refundPayment(double amount) { b.processRefund(amount); }
}
