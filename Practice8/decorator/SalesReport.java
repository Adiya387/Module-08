package Prac08.decorator;

public class SalesReport implements Report {
    @Override
    public String generate() {
        return """
                Sales Report:
                11-10-2024 | Order#1 | 3000₸
                12-10-2024 | Order#2 | 1500₸
                13-10-2024 | Order#3 | 2000₸
                """;
    }
}