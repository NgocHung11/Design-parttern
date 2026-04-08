package State;

public class ProcessingState implements State{
    public void handle() {
        System.out.println("Order processing");
    }
}
