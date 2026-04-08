package AbstractFactory;

public class Main {
    public static void main(String[] args) {
        GUIFactory factory = new WindowsFactory();
        GUIFactory factory2 = new MacFactory();
        Button button = factory.createButton();
        Button button2 = factory2.createButton();
        Checkbox checkbox = factory.createCheckbox();

        button.render();
        checkbox.render();
        button2.render();
    }
}
