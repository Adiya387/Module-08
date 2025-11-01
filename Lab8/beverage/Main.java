package Laba08.beverage;
public class Main {

        public static void main(String[] args) {

            IBeverage d1 = new Coffee();
            System.out.println(d1.getDescription() + " : " + d1.getCost());

            IBeverage d2 = new MilkDecorator(new Coffee());
            System.out.println(d2.getDescription() + " : " + d2.getCost() );

            IBeverage d3 = new ChocolateDecorator(new SugarDecorator(new MilkDecorator(new Coffee())));
            System.out.println(d3.getDescription() + " : " + d3.getCost());

            IBeverage d4 = new CinnamonDecorator(new VanillaDecorator(new Coffee()));
            System.out.println(d4.getDescription() + " : " + d4.getCost() );

            IBeverage d5 = new ChocolateDecorator(
                    new CinnamonDecorator(
                            new VanillaDecorator(
                                    new SugarDecorator(
                                            new MilkDecorator(new Coffee())))));
            System.out.println(d5.getDescription() + " : " + d5.getCost() );

        }
    }


