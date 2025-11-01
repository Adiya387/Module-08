package Home08.ex1;

public class Main {
        public static void main(String[] args) {
            Beverage a = new Espresso();
            System.out.println(a.description() + " : " + a.cost() );


            Beverage b = new Milk(new Espresso());
            System.out.println(b.description() + " : " + b.cost() );


            Beverage c = new Sugar(new Milk(new Latte()));
            System.out.println(c.description() + " : " + c.cost());


            Beverage d = new WhippedCream(new Caramel(new Mocha()));

            System.out.println(d.description() + " : " + d.cost() );

            Beverage e = new Ice(new Sugar(new Milk(new Espresso())));

            System.out.println(e.description() + " : " + e.cost() );

            Beverage f = new WhippedCream(new Caramel(new Sugar(new Milk(new Tea()))));
            System.out.println(f.description() + " : " + f.cost() );
        }
    }

