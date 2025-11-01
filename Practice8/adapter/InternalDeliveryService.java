package Prac08.adapter;

import java.util.HashMap;
import java.util.Map;

public class InternalDeliveryService implements IInternalDeliveryService {
    private Map<String, String> statuses = new HashMap<>();

    @Override
    public void deliverOrder(String orderId) {
        statuses.put(orderId, "Доставляется");
        System.out.println("Внутренняя служба: заказ " + orderId + " принят в доставку.");
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return statuses.getOrDefault(orderId, "Неизвестный заказ");
    }

    @Override
    public double calculateCost(String orderId) {
        return 1000 + orderId.length() * 50;
    }
}
