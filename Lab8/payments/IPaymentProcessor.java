package Laba08.payments;

public interface IPaymentProcessor {
    void processPayment(double amount);
    void refundPayment(double amount);
}
