import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName(" Doner ");
        products[0].setCategory(" Food ");
        products[0].setPrice(2000.0);

        products[1] = new Product(" Laptop", "Electronic", 300000.0);

        products[2] = new Product();
        products[2].setName(" Bouquet ");
        products[2].setCategory(" Flower ");
        products[2].setPrice(10000.0);

        products[3] = new Product(" Set ChoTam", " Food", 5500);

        products[4] = new Product("Lipgloss", " Cosmetic", 3000);


        System.out.println("==== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}