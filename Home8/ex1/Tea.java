package Home08.ex1;


public class Tea implements Beverage {
    @Override
    public double cost() {
        return 35.0; }

    @Override
    public String description() {
        return "Чай"; }
}