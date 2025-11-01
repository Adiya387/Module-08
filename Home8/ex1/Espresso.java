package Home08.ex1;

public class Espresso implements Beverage {
    @Override
    public double cost() {
        return 55.0; }

    @Override
    public String description() {
        return "Эспрессо"; }
}