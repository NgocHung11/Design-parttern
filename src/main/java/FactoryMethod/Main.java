package FactoryMethod;

public class Main {
    public static void main(String[] args) {
        Shape s = ShapeFactory.createShape("circle");
        s.draw();
    }
}
