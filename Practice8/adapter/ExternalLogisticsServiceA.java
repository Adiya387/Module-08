package Prac08.adapter;

public class ExternalLogisticsServiceA {
    public int shipItem(int itemId) {
        System.out.println("External A: Отправлен товар #" + itemId);
        return itemId + 1000;
    }

    public String trackShipment(int shipmentId) {
        return "A-сервис: посылка " + shipmentId + " в пути.";
    }
}
