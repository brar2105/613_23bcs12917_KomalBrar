import java.util.Scanner;

class Product {
    private int id;
    private int nameCode;
    private double price;

    // Constructor to initialize product details
    public Product(int id, int nameCode, double price) {
        if (id <= 0) {
            throw new IllegalArgumentException("Product ID must be greater than 0.");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Product price cannot be negative.");
        }
        this.id = id;
        this.nameCode = nameCode;
        this.price = price;
    }

    // Method to display product details
    public void displayProductDetails() {
        System.out.println("Product ID: " + id);
        System.out.println("Product Name Code: " + nameCode);
        System.out.println("Product Price: ₹" + price);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        int id = sc.nextInt();
        int nameCode = sc.nextInt();
        double price = sc.nextDouble();

        // Creating product object
        Product product = new Product(id, nameCode, price);

        // Displaying product details
        product.displayProductDetails();

        sc.close();
    }
}
