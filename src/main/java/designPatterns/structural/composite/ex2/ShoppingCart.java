package designPatterns.structural.composite.ex2;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart implements CartComponent {
    private String name;
    private List<CartComponent> items = new ArrayList<>();

    public ShoppingCart(String name) {
        this.name = name;
    }

    public void addItem(CartComponent item) {
        items.add(item);
    }

    public void removeItem(CartComponent item) {
        items.remove(item);
    }

    @Override
    public double getPrice() {
        return items.stream().mapToDouble(CartComponent::getPrice).sum();
    }

    @Override
    public void display() {
        for (CartComponent item : items) {
            item.display();
        }
        System.out.println("Total-"+getPrice());
    }
}
