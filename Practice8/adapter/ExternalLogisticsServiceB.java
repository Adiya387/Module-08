package Prac08.adapter;

public class ExternalLogisticsServiceB {
    public String sendPackage(String packageInfo) {
        System.out.println("External B: Отправлен пакет " + packageInfo);
        return "TRACK" + packageInfo.hashCode();
    }

    public String checkPackageStatus(String trackingCode) {
        return "B-сервис: статус пакета " + trackingCode + " — доставляется.";
    }
}
