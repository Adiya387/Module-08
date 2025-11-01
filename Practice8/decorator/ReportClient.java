package Prac08.decorator;

public class ReportClient {
    public static void main(String[] args) {
        Report sales = new SalesReport();

        System.out.println(sales.generate());

        Report filtered = new DateFilterDecorator(sales, "11-10-2024", "15-10-2024");
        System.out.println(filtered.generate());

        Report sorted = new SortingDecorator(filtered, "amount");
        System.out.println(sorted.generate());

        Report csv = new CsvExportDecorator(sorted);
        System.out.println(csv.generate());

        Report pdf = new PdfExportDecorator(sorted);
        System.out.println(pdf.generate());
    }
}
