package Laba08.payments;

public class PaymentAdapterA implements IPaymentProcessor {
    private  ExternalPaymentSystemA a;
    public PaymentAdapterA(ExternalPaymentSystemA a) { this.a = a; }

    @Override
    public void processPayment(double amount) { a.makePayment(amount); }

    @Override
    public void refundPayment(double amount) { a.makeRefund(amount); }
}
