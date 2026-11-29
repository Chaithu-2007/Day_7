
import java.util.Scanner;

public class Main7 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        OrderDAO dao = new OrderDAO();

        System.out.println("===== ONLINE SHOPPING ORDER MANAGEMENT =====");

        // CUSTOMER DETAILS
        System.out.println("\nEnter Customer Details");

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        Customer c = new Customer(0, name, email, phone);

        int customerId = dao.insertCustomer(c);

        if (customerId == 0) {
            System.out.println("Customer insertion failed");
            sc.close();
            return;
        }

        // PRODUCT DETAILS
        System.out.println("\nEnter Product Details");

        System.out.print("Enter Product Name: ");
        String productName = sc.nextLine();

        System.out.print("Enter Product Price: ");
        double price = sc.nextDouble();

        Product p = new Product(0, productName, price);

        int productId = dao.insertProduct(p);

        if (productId == 0) {
            System.out.println("Product insertion failed");
            sc.close();
            return;
        }

        // ORDER DETAILS
        System.out.println("\nEnter Order Details");

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero");
            sc.close();
            return;
        }

        // COMPOSITION
        Order o = new Order(c, p, quantity);

        System.out.println("\nTotal Amount: " + o.getTotalAmount());

        // INSERT ORDER
        dao.insertOrder(o);

        // DISPLAY ORDER DETAILS
        dao.displayOrders();

        sc.close();
    }
}