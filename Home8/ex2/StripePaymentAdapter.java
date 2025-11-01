package Home08.ex2;

public class StripePaymentAdapter implements IPaymentProcessor {

    private  StripePaymentService stripe;

    public StripePaymentAdapter(StripePaymentService stripe) {
        this.stripe = stripe;
    }

    @Override
    public void processPayment(double amount) {
        stripe.makeTransaction(amount);
    }
}