package designPatterns.structural.composite.ex2;

public class Test {
    public static void main(String[] args) {
        Product p1 = new Product("laptop", 1.0);
        Product p2 = new Product("keyboard", 2.0);
        Product p3 = new Product("mouse", 3.0);

        ShoppingCart accessoriesBundle = new ShoppingCart("accessoriesBundle");
        accessoriesBundle.addItem(p3);
        accessoriesBundle.addItem(p2);

        ShoppingCart companiesBundle = new ShoppingCart("companiesBundle");
        companiesBundle.addItem(p1);

        ShoppingCart mainBundle = new ShoppingCart("mainBundle");
        mainBundle.addItem(accessoriesBundle);
        mainBundle.addItem(companiesBundle);
        mainBundle.display();


    }
}
