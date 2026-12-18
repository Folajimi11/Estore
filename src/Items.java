import java.util.ArrayList;

public class Items {

    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void displayProducts() {
        for (Product product : products) {
            System.out.println(product);
        }
    }

    public int getProductsSize() {
        return products.size();
    }

    public double getTotalPrice() {
        double total = 0;

        for (Product product : products) {
            total += product.getProductPrice();
        }
        getProductsSize();
        return total;
    }
}
