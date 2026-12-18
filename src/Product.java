public class Product {
    private String productId;
    private String productName;
    private double productPrice;
    private ProductCategory productCategory;

    public Product(String productId, String productName, double productPrice, ProductCategory productCategory) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productCategory = productCategory;
    }

    public double getProductPrice() {
        return productPrice;
    }
}
