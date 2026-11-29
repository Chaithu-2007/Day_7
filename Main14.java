
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main14 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductDAO5 dao = new ProductDAO5();

        ArrayList<Product5> products = dao.getProducts();

        HashMap<Integer, Double> priceMap = new HashMap<>();

        for (Product5 p : products) {
            priceMap.put(p.getProductId(), p.getPrice());
        }

        int choice;

        do {

            System.out.println("\n===== PRODUCT PRICE MANAGEMENT =====");
            System.out.println("1. Display All Products");
            System.out.println("2. Search Product Price");
            System.out.println("3. Display Products Above 5000");
            System.out.println("4. Update Product Price");
            System.out.println("5. Display Final Product List");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nID\tName\t\tPrice\tStock");

                    for (Product5 p : products) {
                        p.display();
                    }

                    break;

                case 2:

                    System.out.print("Enter Product ID: ");
                    int searchId = sc.nextInt();

                    if (priceMap.containsKey(searchId)) {
                        System.out.println("Product Price: ₹" + priceMap.get(searchId));
                    } else {
                        System.out.println("Product not found!");
                    }

                    break;

                case 3:

                    System.out.println("\nProducts costing more than ₹5000:");

                    for (Product5 p : products) {

                        if (p.getPrice() > 5000) {
                            p.display();
                        }
                    }

                    break;

                case 4:

                    System.out.print("Enter Product ID: ");
                    int updateId = sc.nextInt();

                    if (priceMap.containsKey(updateId)) {

                        System.out.print("Enter New Price: ");
                        double newPrice = sc.nextDouble();

                        if (newPrice < 0) {
                            System.out.println("Price cannot be negative!");
                            break;
                        }

                        boolean updated = dao.updatePrice(updateId, newPrice);

                        if (updated) {

                            for (Product5 p : products) {

                                if (p.getProductId() == updateId) {
                                    p.setPrice(newPrice);
                                    break;
                                }
                            }

                            priceMap.put(updateId, newPrice);

                            System.out.println("Product price updated successfully!");

                        } else {
                            System.out.println("Database update failed!");
                        }

                    } else {
                        System.out.println("Product not found!");
                    }

                    break;

                case 5:

                    System.out.println("\n===== FINAL PRODUCT LIST =====");
                    System.out.println("ID\tName\t\tPrice\tStock");

                    for (Product5 p : products) {
                        p.display();
                    }

                    break;

                case 6:

                    System.out.println("Thank you!");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}