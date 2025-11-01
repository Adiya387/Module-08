package Home08.ex1;

public class Milk extends BeverageDecorator {
    public Milk(Beverage base) { super(base); }

    @Override
    public double cost() {
        return super.cost() + 10.0; }

    @Override
    public String description() {
        return super.description() + " + молоко"; }
}