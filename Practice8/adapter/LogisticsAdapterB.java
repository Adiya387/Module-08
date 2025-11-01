package Prac08.adapter;

import java.util.HashMap;
import java.util.Map;

public class LogisticsAdapterB implements IInternalDeliveryService {
    private ExternalLogisticsServiceB serviceB = new ExternalLogisticsServiceB();
    private Map<String, String> map = new HashMap<>();

    @Override
    public void deliverOrder(String orderId) {
        String tracking = serviceB.sendPackage(orderId);
        map.put(orderId, tracking);
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        String code = map.get(orderId);
        if (code == null) return "B-Адаптер: неизвестный заказ";
        return serviceB.checkPackageStatus(code);
    }

    @Override
    public double calculateCost(String orderId) {
        return 1200 + orderId.length() * 30;
    }
}
