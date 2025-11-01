package Home08.ex1;

public class Ice extends BeverageDecorator {

    public Ice(Beverage base) { super(base); }

    @Override
    public double cost() {

        return super.cost() + 3.0; }

    @Override
    public String description() {

        return super.description() + " + лёд"; }
}