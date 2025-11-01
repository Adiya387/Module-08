package Prac08.decorator;

public class PdfExportDecorator extends ReportDecorator {
    public PdfExportDecorator(Report report) {
        super(report);
    }

    @Override
    public String generate() {
        String report = innerReport.generate();
        return "=== PDF START ===\n" + report + "\n=== PDF END ===";
    }
}
