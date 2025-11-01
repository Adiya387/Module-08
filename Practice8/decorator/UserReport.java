package Prac08.decorator;

public class UserReport implements Report {
    @Override
    public String generate() {
        return """
                User Report:
                ID1 | Адия | Active
                ID2 | Нури| Inactive
                ID3 | Анель | Active
                """;
    }
}