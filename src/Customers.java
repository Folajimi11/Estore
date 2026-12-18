import java.util.ArrayList;

public class Customers extends Users{
    private String customerId;
    private String customerName;

    private ArrayList<BillingInformation> billingInformation = new ArrayList<>();
    private ShoppingCart shoppingCart = new ShoppingCart();

    public Customers(int age, String email, String homeAddress,String password, String phoneNumber, String customerId, String customerName){
        super(age, email, homeAddress, password, phoneNumber);

        this.customerName = customerName;
        this.customerId = customerId;
    }

    public ArrayList<BillingInformation> getBillingInformation() {
        return billingInformation;
    }

    public ShoppingCart getShoppingCart() {
        return shoppingCart;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

}
