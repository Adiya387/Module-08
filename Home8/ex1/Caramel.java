package Home08.ex1;

public class Caramel extends BeverageDecorator {

    public Caramel(Beverage base) { super(base); }

    @Override
    public double cost() {
        return super.cost() + 9.0; }

    @Override
    public String description() {
        return super.description() + " + карамель"; }
}