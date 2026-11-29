
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main12 {

    public static void main(String[] args) {

        CustomerDAO2 dao = new CustomerDAO2();

        TreeMap<Integer, Customer2> customers = dao.getAllCustomers();

        Scanner sc = new Scanner(System.in);

        System.out.println("===== CUSTOMER CONTACT DIRECTORY =====");

        System.out.println("\nAll Customers in Ascending Order:");

        System.out.println("ID\tName\tPhone\t\tCity");

        for (Customer2 c : customers.values()) {
            c.display();
        }

        System.out.println("\nEnter Customer ID to Search:");

        int searchId = sc.nextInt();

        if (customers.containsKey(searchId)) {

            System.out.println("\nCustomer Found:");

            customers.get(searchId).display();

        } else {

            System.out.println("Customer Not Found.");
        }

        if (!customers.isEmpty()) {

            System.out.println("\nFirst Customer:");

            customers.get(customers.firstKey()).display();

            System.out.println("\nLast Customer:");

            customers.get(customers.lastKey()).display();
        }

        System.out.println("\nEnter Customer ID to Update Phone Number:");

        int updateId = sc.nextInt();

        sc.nextLine();

        if (customers.containsKey(updateId)) {

            System.out.println("Enter New Phone Number:");

            String newPhone = sc.nextLine();

            boolean updated = dao.updatePhoneNumber(updateId, newPhone);

            if (updated) {

                customers.get(updateId).setPhoneNumber(newPhone);

                System.out.println("Phone Number Updated Successfully.");

            } else {

                System.out.println("Database Update Failed.");
            }

        } else {

            System.out.println("Customer Not Found.");
        }

        System.out.println("\nUpdated Customer Details:");

        System.out.println("ID\tName\tPhone\t\tCity");

        for (Map.Entry<Integer, Customer2> entry : customers.entrySet()) {

            System.out.print("Key: " + entry.getKey() + " ");

            entry.getValue().display();
        }

        System.out.println("\nTotal Number of Customers: " + customers.size());

        sc.close();
    }
}