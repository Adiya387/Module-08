package Prac08.decorator;

public class CsvExportDecorator extends ReportDecorator {
    public CsvExportDecorator(Report report) {
        super(report);
    }

    @Override
    public String generate() {
        String report = innerReport.generate();
        return report.replace(" | ", "; ").replace("  ", " ") + "\n[Экспортировано в CSV]";
    }
}
