public class Main {
    public static void main(String[] args) {
        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Keyboard");
        products[0].setCategory("Electronics");
        products[0].setPrice(12000);

        products[1] = new Product("Phone", "Electronics", 250000);

        products[2] = new Product();
        products[2].setName("Notebook");
        products[2].setCategory("Stationery");
        products[2].setPrice(800);

        products[3] = new Product("Table", "Furniture", 45000);

        products[4] = new Product("Backpack", "Accessories", 15000);

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}