package Laba08.payments;

public class ExternalPaymentSystemB {
    public void sendPayment(double amount) {
        System.out.println("Сервис B: сумма " + amount + "  отправлена к обработке.");
    }

    public void processRefund(double amount) {
        System.out.println("Сервис B: возврат оформлен на " + amount);
    }
}
