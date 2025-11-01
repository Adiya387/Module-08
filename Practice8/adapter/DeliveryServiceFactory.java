package Prac08.adapter;

public class DeliveryServiceFactory {
    public static IInternalDeliveryService getService(String type) {
        return switch (type.toLowerCase()) {
            case "internal" -> new InternalDeliveryService();
            case "a" -> new LogisticsAdapterA();
            case "b" -> new LogisticsAdapterB();
            default -> throw new IllegalArgumentException("Неизвестный тип службы: " + type);
        };
    }
}
