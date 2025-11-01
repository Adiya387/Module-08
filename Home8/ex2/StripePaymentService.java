package Home08.ex2;

public class StripePaymentService {

    public void makeTransaction(double totalAmount) {

        System.out.println("Stripe принял транзакцию на сумму: " + totalAmount);
    }
}