package Observer;

public class Main {
    public static void main(String[] args) {
        Channel channel = new Channel();

        channel.subscribe(new User() {{ setName("Alice"); }});
        channel.subscribe(new User() {{ setName("Bob"); }});

        channel.notifyAllUsers("New video");
    }
}
