package Decorator;

public class Main {
    public static void main(String[] args) {
        Coffee coffee = new SugarDecorator(
                new MilkDecorator(
                        new BasicCoffee()
                )
        );
        System.out.println(coffee.getDescription());
        System.out.println(coffee.cost());
    }
}
