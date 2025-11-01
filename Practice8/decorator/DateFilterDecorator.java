package Prac08.decorator;

public class DateFilterDecorator extends ReportDecorator {
    private String fromDate;
    private String toDate;

    public DateFilterDecorator(Report report, String from, String to) {
        super(report);
        this.fromDate = from;
        this.toDate = to;
    }

    @Override
    public String generate() {
        String report = innerReport.generate();
        return report + "\n[Фильтр: даты с  " + " " +fromDate + "  по "+ " "  + toDate + "]";
    }
}