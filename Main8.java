
import java.util.Scanner;

public class Main8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        VehicleDAO dao = new VehicleDAO();

        int choice;

        do {

            System.out.println("\n===== VEHICLE RENTAL MANAGEMENT =====");

            System.out.println("1. Insert Vehicle");
            System.out.println("2. Display Available Vehicles");
            System.out.println("3. Search Vehicle");
            System.out.println("4. Update Vehicle Availability");
            System.out.println("5. Calculate Rental Charges");
            System.out.println("6. Display All Vehicles");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nSelect Vehicle Type");
                    System.out.println("1. Car");
                    System.out.println("2. Bike");
                    System.out.println("3. Truck");

                    System.out.print("Enter vehicle type: ");
                    int type = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Vehicle Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Rent Per Day: ");
                    double rent = sc.nextDouble();

                    if (rent <= 0) {
                        System.out.println("Rent must be greater than zero");
                        break;
                    }

                    Vehicle v = null;

                    switch (type) {

                        case 1:
                            v = new Car(0, name, rent, "Available");
                            break;

                        case 2:
                            v = new Bike(0, name, rent, "Available");
                            break;

                        case 3:
                            v = new Truck(0, name, rent, "Available");
                            break;

                        default:
                            System.out.println("Invalid vehicle type");
                    }

                    if (v != null) {
                        dao.insertVehicle(v);
                    }

                    break;

                case 2:

                    dao.displayAvailableVehicles();

                    break;

                case 3:

                    System.out.print("Enter Vehicle ID: ");
                    int searchId = sc.nextInt();

                    dao.searchVehicle(searchId);

                    break;

                case 4:

                    System.out.print("Enter Vehicle ID: ");
                    int vehicleId = sc.nextInt();

                    System.out.println("1. Available");
                    System.out.println("2. Rented");

                    System.out.print("Enter availability: ");
                    int status = sc.nextInt();

                    if (status == 1) {

                        dao.updateAvailability(vehicleId, "Available");

                    } else if (status == 2) {

                        dao.updateAvailability(vehicleId, "Rented");

                    } else {

                        System.out.println("Invalid choice");
                    }

                    break;

                case 5:

                    System.out.println("\nSelect Vehicle Type");
                    System.out.println("1. Car");
                    System.out.println("2. Bike");
                    System.out.println("3. Truck");

                    System.out.print("Enter vehicle type: ");
                    int vehicleType = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Vehicle Name: ");
                    String vehicleName = sc.nextLine();

                    System.out.print("Enter Rent Per Day: ");
                    double rentPerDay = sc.nextDouble();

                    System.out.print("Enter Number of Days: ");
                    int days = sc.nextInt();

                    if (rentPerDay <= 0 || days <= 0) {
                        System.out.println("Enter valid rent and number of days");
                        break;
                    }

                    Vehicle vehicle = null;

                    switch (vehicleType) {

                        case 1:
                            vehicle = new Car(0, vehicleName,
                                    rentPerDay, "Available");
                            break;

                        case 2:
                            vehicle = new Bike(0, vehicleName,
                                    rentPerDay, "Available");
                            break;

                        case 3:
                            vehicle = new Truck(0, vehicleName,
                                    rentPerDay, "Available");
                            break;

                        default:
                            System.out.println("Invalid vehicle type");
                    }

                    if (vehicle != null) {

                        double total = vehicle.calculateRent(days);

                        System.out.println("\n===== RENTAL DETAILS =====");

                        System.out.println("Vehicle Name: " +
                                vehicle.getVehicleName());

                        System.out.println("Vehicle Type: " +
                                vehicle.getVehicleType());

                        System.out.println("Rent Per Day: " +
                                vehicle.getRentPerDay());

                        System.out.println("Number of Days: " + days);

                        System.out.println("Total Rental Amount: " + total);
                    }

                    break;

                case 6:

                    dao.displayAllVehicles();

                    break;

                case 7:

                    System.out.println("Thank you!");

                    break;

                default:

                    System.out.println("Invalid choice");
            }

        } while (choice != 7);

        sc.close();
    }
}