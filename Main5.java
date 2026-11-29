
import java.util.Scanner;

public class Main5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PatientDAO dao = new PatientDAO();

        int choice;

        do {

            System.out.println("\n===== HOSPITAL PATIENT MANAGEMENT =====");

            System.out.println("1. Register Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Doctor Assignment");
            System.out.println("5. Delete Patient");
            System.out.println("6. Display Doctor Details");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();

                    System.out.print("Enter Doctor Name: ");
                    String doctor = sc.nextLine();

                    System.out.print("Enter Consultation Fee: ");
                    double fee = sc.nextDouble();

                    Patient p = new Patient(id, name, age, disease, doctor, fee);

                    dao.addPatient(p);

                    p.displayDetails();

                    break;

                case 2:

                    dao.viewPatients();

                    break;

                case 3:

                    System.out.print("Enter Patient ID: ");
                    int searchId = sc.nextInt();

                    dao.searchPatient(searchId);

                    break;

                case 4:

                    System.out.print("Enter Patient ID: ");
                    int updateId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Doctor Name: ");
                    String newDoctor = sc.nextLine();

                    dao.updateDoctor(updateId, newDoctor);

                    break;

                case 5:

                    System.out.print("Enter Patient ID: ");
                    int deleteId = sc.nextInt();

                    dao.deletePatient(deleteId);

                    break;

                case 6:

                    sc.nextLine();

                    System.out.print("Enter Doctor Name: ");
                    String doctorName = sc.nextLine();

                    System.out.print("Enter Doctor Age: ");
                    int doctorAge = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Specialization: ");
                    String specialization = sc.nextLine();

                    Doctor d = new Doctor(doctorName, doctorAge, specialization);

                    d.displayDetails();

                    break;

                case 7:

                    System.out.println("Thank you for using Hospital Management System!");

                    break;

                default:

                    System.out.println("Invalid choice!");

            }

        } while (choice != 7);

        sc.close();
    }
}