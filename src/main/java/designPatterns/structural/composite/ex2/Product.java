package designPatterns.structural.composite.ex2;

public class Product implements CartComponent {

    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void display() {
        System.out.println("Product " + name + " price is " + price);
    }
}
