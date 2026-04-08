package State;

public class DeliveredState implements State{
    public void handle() {
        System.out.println("Order delivered");
    }
}
