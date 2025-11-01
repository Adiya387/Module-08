package Prac08.decorator;

public class SortingDecorator extends ReportDecorator {
    private String sortBy;

    public SortingDecorator(Report report, String sortBy) {
        super(report);
        this.sortBy = sortBy;
    }

    @Override
    public String generate() {
        String report = innerReport.generate();
        return report + "\n[Сортировка по: " + sortBy + "]";
    }
}
