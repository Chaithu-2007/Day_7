

import java.util.Scanner;

public class Main2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccountDAO dao = new BankAccountDAO();

        int choice;

        do {

            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit Amount");
            System.out.println("5. Withdraw Amount");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Account ID: ");
                    int sid = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String sname = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double sbalance = sc.nextDouble();

                    BankAccount savings = new SavingsAccount(sid, sname, sbalance);

                    dao.insertAccount(savings, "Savings");

                    savings.displayAccount();

                    break;

                case 2:

                    System.out.print("Enter Account ID: ");
                    int cid = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String cname = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double cbalance = sc.nextDouble();

                    BankAccount current = new CurrentAccount(cid, cname, cbalance);

                    dao.insertAccount(current, "Current");

                    current.displayAccount();

                    break;

                case 3:

                    System.out.print("Enter Account ID: ");
                    int searchId = sc.nextInt();

                    dao.searchAccount(searchId);

                    break;

                case 4:

                    System.out.print("Enter Account ID: ");
                    int depositId = sc.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    double depositAmount = sc.nextDouble();

                    if (depositAmount > 0) {
                        dao.deposit(depositId, depositAmount);
                    } else {
                        System.out.println("Enter a valid amount!");
                    }

                    break;

                case 5:

                    System.out.print("Enter Account ID: ");
                    int withdrawId = sc.nextInt();

                    System.out.print("Enter Withdrawal Amount: ");
                    double withdrawAmount = sc.nextDouble();

                    if (withdrawAmount > 0) {
                        dao.withdraw(withdrawId, withdrawAmount);
                    } else {
                        System.out.println("Enter a valid amount!");
                    }

                    break;

                case 6:

                    System.out.println("Thank you for using Banking System!");

                    break;

                default:

                    System.out.println("Invalid choice!");

            }

        } while (choice != 6);

        sc.close();
    }
}