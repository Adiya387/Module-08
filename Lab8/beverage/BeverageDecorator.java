package Laba08.beverage;

public abstract class BeverageDecorator implements IBeverage {
    protected  IBeverage beverage;
    protected BeverageDecorator(IBeverage beverage) {
        this.beverage = beverage;
    }
    @Override
    public double getCost() {
        return beverage.getCost(); }
    @Override
    public String getDescription() {
        return beverage.getDescription(); }
}
