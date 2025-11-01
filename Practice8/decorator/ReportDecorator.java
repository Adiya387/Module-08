package Prac08.decorator;

public abstract class ReportDecorator implements Report {
    protected Report innerReport;

    public ReportDecorator(Report report) {
        this.innerReport = report;
    }

    @Override
    public String generate() {
        return innerReport.generate();
    }
}