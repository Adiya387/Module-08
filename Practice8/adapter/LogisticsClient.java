package Prac08.adapter;

public class LogisticsClient {
    public static void main(String[] args) {
        IInternalDeliveryService internal = DeliveryServiceFactory.getService("internal");
        internal.deliverOrder("№1");
        System.out.println(internal.getDeliveryStatus("№1"));
        System.out.println("Стоимость: " + internal.calculateCost("№1") + "₸\n");

        IInternalDeliveryService aService = DeliveryServiceFactory.getService("a");
        aService.deliverOrder("№2");
        System.out.println(aService.getDeliveryStatus("№2"));
        System.out.println("Стоимость: " + aService.calculateCost("№2") + "₸\n");

        IInternalDeliveryService bService = DeliveryServiceFactory.getService("b");
        bService.deliverOrder("№3");
        System.out.println(bService.getDeliveryStatus("№3"));
        System.out.println("Стоимость: " + bService.calculateCost("№3") + "₸");
    }
}
