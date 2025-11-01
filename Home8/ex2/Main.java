package Home08.ex2;

public class Main {
    public static void main(String[] args) {
        IPaymentProcessor p1 = new PayPalPaymentProcessor();
        p1.processPayment(1200.0);

        IPaymentProcessor p2 = new StripePaymentAdapter(new StripePaymentService());
        p2.processPayment(2750.5);

        IPaymentProcessor p3 = new YooMoneyAdapter(new YooMoneyService());
        p3.processPayment(899.99);
    }
}