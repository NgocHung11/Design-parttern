package State;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();

        order.setState(new NewState());
        order.process();

        order.setState(new ProcessingState());
        order.process();
    }
}
