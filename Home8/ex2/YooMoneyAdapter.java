package Home08.ex2;

public class YooMoneyAdapter implements IPaymentProcessor {
    private  YooMoneyService ym;

    public YooMoneyAdapter(YooMoneyService ym) {
        this.ym = ym;
    }

    @Override
    public void processPayment(double amount) {
        ym.pay(amount);
    }
}