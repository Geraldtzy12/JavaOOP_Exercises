import java.util.*;

class Product {
    String name; int qty;
    public Product(String name, int qty) { this.name = name; this.qty = qty; }
}

class Inventory {
    private List<Product> products = new ArrayList<>();
    public void addProduct(Product p) { products.add(p); }
    public void removeProduct(String name) {
        products.removeIf(p -> p.name.equalsIgnoreCase(name));
    }
    public void checkLowInventory(int threshold) {
        for (Product p : products) {
            if (p.qty < threshold) System.out.println(p.name + " is low (" + p.qty + ")");
        }
    }
}

public class InventoryExample {
    public static void main(String[] args) {
        Inventory inv = new Inventory();
        inv.addProduct(new Product("Pen", 3));
        inv.addProduct(new Product("Pencil", 20));
        inv.checkLowInventory(5);
    }
}