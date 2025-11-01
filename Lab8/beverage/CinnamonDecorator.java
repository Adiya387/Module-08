package Laba08.beverage;

public class CinnamonDecorator extends BeverageDecorator {
    public CinnamonDecorator(IBeverage beverage) { super(beverage); }
    @Override
    public double getCost() {
        return super.getCost() + 6.0; }
    @Override
    public String getDescription() {
        return super.getDescription() + " + корица"; }
}
