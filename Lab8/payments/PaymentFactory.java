package Laba08.payments;

public class PaymentFactory {
    public static IPaymentProcessor choose(String type) {
        switch (type.toLowerCase()) {
            case "internal": return new InternalPaymentProcessor();

            case "a": return new PaymentAdapterA(new ExternalPaymentSystemA());

            case "b": return new PaymentAdapterB(new ExternalPaymentSystemB());

            default: throw new IllegalArgumentException("Неизвестный тип: " + type);
        }
    }

    public static IPaymentProcessor chooseByCurrency(String currency) {
        switch (currency.toUpperCase()) {
            case "KZT": return choose("internal");

            case "USD": return choose("a");

            case "EUR": return choose("b");

            default:     return choose("internal");
        }
    }
}
