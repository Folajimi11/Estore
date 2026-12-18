import java.util.Scanner;
public class Main {

    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        String mainPrompt = """
                1. Customer
                2. Seller
                3. Admin
                4. Exit
                """;

        System.out.println(mainPrompt);
        System.out.println("Select an option: ");
        int userInput = input.nextInt();

        switch (userInput) {
            case 1 -> {
                String customerMenu = """
                        1. Add product to cart
                        2. View products
                        3. View shopping cart
                        4. Enter billing information
                        5. Checkout
                        """;
                System.out.println(customerMenu);
                System.out.println("Select an option: ");
                int customerInput = input.nextInt();

                switch(customerInput) {
                    case 1 -> {

                        System.out.println("Enter product id: ");
                        String id = input.next();

                        System.out.println("Enter product name: ");
                        String productName = input.next();

                        System.out.println("Enter product price: ");
                        double price = input.nextDouble();
                        input.nextLine();

                        System.out.println("Enter product category: ");
                        String category = input.nextLine();

                        ProductCategory productCategory = ProductCategory.valueOf(category.toUpperCase());
                        Product product = new Product(id, productName, price, productCategory);

                        Items items = new Items();
                        items.addProduct(product);
//                        items.displayProducts();

                    }
                    case 2 -> {
//                        System.out.println("Enter receiver's name: ");
//                        String name = input.nextLine();
//
//                        System.out.println("Enter receiver's Phonenumber: ");
//                        String phoneNumber = input.nextLine();
//
//                        System.out.println("Enter delivery address: ");
//                        String deliveryAddress = input.nextLine();
//
//                        System.out.println("Enter creditCardNumber: ");
//                        String creditCard = input.nextLine();
//
//                        BillingInformation billingInformation = new BillingInformation(name, phoneNumber, deliveryAddress, creditCard);

                        System.out.println("Enter product Id: ");
                        String id = input.next();

                        System.out.println("Enter product name: ");
                        String productName = input.next();

                        System.out.println("Enter product price: ");
                        double productPrice = input.nextDouble();
                        input.nextLine();

                        System.out.println("Enter product category: ");
                        String category = input.nextLine();

                        ProductCategory productCategory1 = ProductCategory.valueOf(category.toUpperCase());
                        Product product = new Product(id, productName, productPrice, productCategory1);

                        Items items = new Items();
                        items.displayProducts();
                    }
                }


            }
        }
    }
}