package Strategy;

public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        cart.setStrategy(new CreditCardPayment());
        cart.checkout(100);
        cart.setStrategy(new PaypalPayment());
        cart.checkout(200);
    }
}
