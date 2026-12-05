public class Main {
    public static void main(String[] args) {
        // Order Basic Black Coffee
        Coffee order1 = new BlackCoffee();
        System.out.println("=============Order 1=============");
        System.out.println(order1.getDescription());
        System.out.println("Total: " + order1.getCost());
        

        // Order Black Coffee + Milk
        Coffee order2 = new Milk(new BlackCoffee());
        System.out.println("=============Order 2=============");
        System.out.println(order2.getDescription());
        System.out.println("Total: " + order2.getCost());


        // Order Black Coffee + Milk + Caramel Syrup
        Coffee order3 = new CaramelSyrup(new Milk(new BlackCoffee()));
        System.out.println("=============Order 3=============");
        System.out.println(order3.getDescription());
        System.out.println("Total: " + order3.getCost());
    }
}