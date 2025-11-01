package Home08.ex1;

public class WhippedCream extends BeverageDecorator {

    public WhippedCream(Beverage base) { super(base); }

    @Override
    public double cost() {
        return super.cost() + 12.0; }

    @Override
    public String description() {
        return super.description() + " + сливки"; }
}