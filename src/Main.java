
public class Main {

    public static void main(String[] args) {

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        // Create an array of 5 products
        Product[] products = new Product[5];

        // Product 1 - No-argument constructor + setters
        products[0] = new Product();
        products[0].setName("Keyboard");
        products[0].setCategory("Electronics");
        products[0].setPrice(12000);

        // Product 2 - Parameterized constructor
        products[1] = new Product("Phone", "Electronics", 250000);

        // Product 3 - No-argument constructor + setters
        products[2] = new Product();
        products[2].setName("Notebook");
        products[2].setCategory("Stationery");
        products[2].setPrice(800);

        // Product 4 - Parameterized constructor
        products[3] = new Product("Table", "Furniture", 45000);

        // Product 5 - Parameterized constructor
        products[4] = new Product("Backpack", "Accessories", 15000);

        // Display all products
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}