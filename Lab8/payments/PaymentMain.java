package Laba08.payments;

public class PaymentMain {
    public static void main(String[] args) {

        IPaymentProcessor p1 = PaymentFactory.choose("internal");
        p1.processPayment(1000.0);
        p1.refundPayment(300.0);
        System.out.println();

        IPaymentProcessor p2 = PaymentFactory.choose("a");
        p2.processPayment(2500.0);
        p2.refundPayment(500.0);
        System.out.println();

        IPaymentProcessor p3 = PaymentFactory.choose("b");
        p3.processPayment(4300.0);
        p3.refundPayment(1200.0);
        System.out.println();

        IPaymentProcessor p4 = PaymentFactory.chooseByCurrency("USD");
        p4.processPayment(777.0);
        p4.refundPayment(111.0);
    }
}
