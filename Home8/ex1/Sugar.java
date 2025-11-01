package Home08.ex1;

public class Sugar extends BeverageDecorator {
    public Sugar(Beverage base) { super(base); }

    @Override
    public double cost() {
        return super.cost() + 4.0; }

    @Override
    public String description() {
        return super.description() + " + сахар"; }
}