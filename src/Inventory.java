import java.util.ArrayList;

public class Inventory {
    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void showInventory() {
        System.out.println("---- Inventory ----");
        for (Product p : products) {
            System.out.println(p);
        }
    }
}
