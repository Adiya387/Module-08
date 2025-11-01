package Home08.ex2;

public class PayPalPaymentProcessor implements IPaymentProcessor {

    @Override
    public void processPayment(double amount) {

        System.out.println("Оплата через PayPal проведена: " + amount);
    }
}