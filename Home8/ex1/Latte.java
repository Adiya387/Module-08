package Home08.ex1;

public class Latte implements Beverage {
    @Override
    public double cost() {
        return 65.0; }

    @Override
    public String description() {
        return "Латте"; }
}