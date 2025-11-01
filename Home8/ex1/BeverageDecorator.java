package Home08.ex1;

public abstract class BeverageDecorator implements Beverage {

    protected  Beverage base;

    protected BeverageDecorator(Beverage base) {
        this.base = base;
    }

    @Override
    public double cost() {

        return base.cost(); }

    @Override
    public String description() {
        return base.description(); }
}