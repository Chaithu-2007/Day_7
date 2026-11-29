
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Scanner;

public class Main17 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        OrderDAO8 dao = new OrderDAO8();

        LinkedHashMap<Integer, Order8> orders = dao.getOrders();

        LinkedList<Order8> pendingOrders = new LinkedList<>();

        for (Order8 o : orders.values()) {

            if (o.getOrderStatus().equalsIgnoreCase("Pending")) {
                pendingOrders.add(o);
            }
        }

        int choice;

        do {

            System.out.println("\n===== ONLINE ORDER MANAGEMENT =====");
            System.out.println("1. Display All Orders");
            System.out.println("2. Display Pending Orders");
            System.out.println("3. Process First Pending Order");
            System.out.println("4. Add New Order");
            System.out.println("5. Update Order Status");
            System.out.println("6. Delete Order");
            System.out.println("7. Display Remaining Pending Orders");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\nOrder ID\tCustomer\tProduct\t\tAmount\tStatus");

                    for (Order8 o : orders.values()) {
                        o.display();
                    }

                    break;

                case 2:

                    System.out.println("\nPending Orders:");

                    if (pendingOrders.isEmpty()) {
                        System.out.println("No pending orders!");
                    } else {
                        for (Order8 o : pendingOrders) {
                            o.display();
                        }
                    }

                    break;

                case 3:

                    if (!pendingOrders.isEmpty()) {

                        Order8 processedOrder = pendingOrders.peekFirst();

                        if (dao.updateOrderStatus(
                                processedOrder.getOrderId(), "Completed")) {

                            pendingOrders.removeFirst();

                            processedOrder.setOrderStatus("Completed");

                            System.out.println("Order processed successfully!");

                            System.out.println("Processed Order Details:");
                            processedOrder.display();

                        } else {
                            System.out.println("Database update failed!");
                        }

                    } else {
                        System.out.println("No pending orders to process!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Order ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String customer = sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String product = sc.nextLine();

                    System.out.print("Enter Total Amount: ");
                    double amount = sc.nextDouble();

                    sc.nextLine();

                    if (amount < 0 || orders.containsKey(id)) {
                        System.out.println("Invalid amount or duplicate order ID!");
                        break;
                    }

                    Order8 newOrder = new Order8(
                        id, customer, product, amount, "Pending"
                    );

                    if (dao.insertOrder(newOrder)) {

                        orders.put(id, newOrder);

                        pendingOrders.addLast(newOrder);

                        System.out.println("Order inserted successfully!");

                    } else {
                        System.out.println("Order insertion failed!");
                    }

                    break;

                case 5:

                    System.out.print("Enter Order ID: ");
                    int updateId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Status: ");
                    String status = sc.nextLine();

                    if (!orders.containsKey(updateId)) {
                        System.out.println("Order not found!");
                        break;
                    }

                    if (!status.equalsIgnoreCase("Pending")
                            && !status.equalsIgnoreCase("Completed")) {
                        System.out.println("Invalid order status!");
                        break;
                    }

                    Order8 order = orders.get(updateId);

                    if (dao.updateOrderStatus(updateId, status)) {

                        order.setOrderStatus(status);

                        pendingOrders.removeIf(
                            o -> o.getOrderId() == updateId
                        );

                        if (status.equalsIgnoreCase("Pending")) {
                            pendingOrders.addLast(order);
                        }

                        System.out.println("Order status updated successfully!");

                    } else {
                        System.out.println("Database update failed!");
                    }

                    break;

                case 6:

                    System.out.print("Enter Order ID to delete: ");
                    int deleteId = sc.nextInt();

                    if (orders.containsKey(deleteId)) {

                        if (dao.deleteOrder(deleteId)) {

                            Order8 deletedOrder = orders.remove(deleteId);

                            pendingOrders.remove(deletedOrder);

                            System.out.println("Order deleted successfully!");

                        } else {
                            System.out.println("Database deletion failed!");
                        }

                    } else {
                        System.out.println("Order not found!");
                    }

                    break;

                case 7:

                    System.out.println("\nRemaining Pending Orders:");

                    if (pendingOrders.isEmpty()) {
                        System.out.println("No pending orders!");
                    } else {
                        for (Order8 o : pendingOrders) {
                            o.display();
                        }
                    }

                    break;

                case 8:

                    System.out.println("Thank you!");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}