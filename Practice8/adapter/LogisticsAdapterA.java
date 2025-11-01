package Prac08.adapter;

import java.util.HashMap;
import java.util.Map;

public class LogisticsAdapterA implements IInternalDeliveryService {
    private ExternalLogisticsServiceA serviceA = new ExternalLogisticsServiceA();
    private Map<String, Integer> map = new HashMap<>();

    @Override
    public void deliverOrder(String orderId) {
        int id = orderId.hashCode() % 1000;
        int shipmentId = serviceA.shipItem(id);
        map.put(orderId, shipmentId);
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        Integer shipmentId = map.get(orderId);
        if (shipmentId == null) return "A-Адаптер: неизвестный заказ";
        return serviceA.trackShipment(shipmentId);
    }

    @Override
    public double calculateCost(String orderId) {
        return 1500 + orderId.length() * 20;
    }
}
