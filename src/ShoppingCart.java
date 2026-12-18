public class ShoppingCart {

    private Items items = new Items();

    public void addProduct(Product product){
        if(product == null){
            throw new IllegalArgumentException("Product cannot be null");
        }

        if(product.getProductPrice() <= 0) {
            throw new IllegalArgumentException("Product price must be greater than zero");
        }

        items.addProduct(product);
        System.out.println("Product added successfully!");
    }

    public void displayShoppingItems(){
        items.displayProducts();
    }

    public double getShoppingListTotal() {
        return items.getTotalPrice();
    }
}
