
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class Main16 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BookDAO7 dao = new BookDAO7();

        ArrayList<Book7> books = dao.getBooks();

        HashSet<String> authors = new HashSet<>();

        for (Book7 b : books) {
            authors.add(b.getAuthor());
        }

        int choice;

        do {

            System.out.println("\n===== LIBRARY BOOK MANAGEMENT =====");
            System.out.println("1. Display All Books");
            System.out.println("2. Display Unique Authors");
            System.out.println("3. Search Book By ID");
            System.out.println("4. Display Books By Category");
            System.out.println("5. Update Available Copies");
            System.out.println("6. Delete Book");
            System.out.println("7. Add New Book");
            System.out.println("8. Display Final Book List");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\nBook ID\tName\t\tAuthor\t\tCategory\tCopies");

                    for (Book7 b : books) {
                        b.display();
                    }

                    break;

                case 2:

                    System.out.println("\nUnique Authors:");

                    for (String author : authors) {
                        System.out.println(author);
                    }

                    System.out.println("Total Unique Authors: " + authors.size());

                    break;

                case 3:

                    System.out.print("Enter Book ID: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Book7 b : books) {

                        if (b.getBookId() == searchId) {
                            System.out.println("\nBook Found:");
                            b.display();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Book not found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    boolean categoryFound = false;

                    System.out.println("\nBooks in " + category + " category:");

                    for (Book7 b : books) {

                        if (b.getCategory().equalsIgnoreCase(category)) {
                            b.display();
                            categoryFound = true;
                        }
                    }

                    if (!categoryFound) {
                        System.out.println("No books found in this category!");
                    }

                    break;

                case 5:

                    System.out.print("Enter Book ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Available Copies: ");
                    int copies = sc.nextInt();

                    if (copies < 0) {
                        System.out.println("Copies cannot be negative!");
                        break;
                    }

                    boolean updated = false;

                    for (Book7 b : books) {

                        if (b.getBookId() == updateId) {

                            if (dao.updateCopies(updateId, copies)) {

                                b.setAvailableCopies(copies);

                                System.out.println("Available copies updated successfully!");
                            } else {
                                System.out.println("Database update failed!");
                            }

                            updated = true;
                            break;
                        }
                    }

                    if (!updated) {
                        System.out.println("Book not found!");
                    }

                    break;

                case 6:

                    System.out.print("Enter Book ID to delete: ");
                    int deleteId = sc.nextInt();

                    boolean deleted = false;

                    for (Book7 b : books) {

                        if (b.getBookId() == deleteId) {

                            if (dao.deleteBook(deleteId)) {

                                books.remove(b);

                                authors.clear();

                                for (Book7 book : books) {
                                    authors.add(book.getAuthor());
                                }

                                System.out.println("Book deleted successfully!");

                            } else {
                                System.out.println("Database delete failed!");
                            }

                            deleted = true;
                            break;
                        }
                    }

                    if (!deleted) {
                        System.out.println("Book not found!");
                    }

                    break;

                case 7:

                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String cat = sc.nextLine();

                    System.out.print("Enter Available Copies: ");
                    int available = sc.nextInt();

                    if (available < 0) {
                        System.out.println("Copies cannot be negative!");
                        break;
                    }

                    Book7 newBook = new Book7(id, name, author, cat, available);

                    if (dao.insertBook(newBook)) {

                        books.add(newBook);
                        authors.add(author);

                        System.out.println("Book inserted successfully!");

                    } else {
                        System.out.println("Book insertion failed!");
                    }

                    break;

                case 8:

                    System.out.println("\n===== FINAL BOOK LIST =====");
                    System.out.println("Book ID\tName\t\tAuthor\t\tCategory\tCopies");

                    for (Book7 b : books) {
                        b.display();
                    }

                    System.out.println("\nUnique Authors:");

                    for (String a : authors) {
                        System.out.println(a);
                    }

                    break;

                case 9:

                    System.out.println("Thank you!");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}