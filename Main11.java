
import java.util.HashSet;
import java.util.Scanner;

public class Main11 {

    public static void main(String[] args) {

        ProductDAO2 dao = new ProductDAO2();

        HashSet<String> categories = dao.getUniqueCategories();

        Scanner sc = new Scanner(System.in);

        System.out.println("===== UNIQUE PRODUCT CATEGORY MANAGEMENT =====");

        System.out.println("\nAll Unique Categories:");

        for (String category : categories) {
            System.out.println(category);
        }

        System.out.println("\nTotal Unique Categories: " + categories.size());

        System.out.println("\nEnter category to search:");
        String search = sc.nextLine();

        if (categories.contains(search)) {
            System.out.println(search + " category exists.");
        } else {
            System.out.println(search + " category does not exist.");
        }

        System.out.println("\nEnter new category to add:");
        String newCategory = sc.nextLine();

        if (categories.add(newCategory)) {
            System.out.println("Category added successfully.");
        } else {
            System.out.println("Category already exists.");
        }

        System.out.println("\nEnter category to remove:");
        String removeCategory = sc.nextLine();

        if (categories.remove(removeCategory)) {
            System.out.println("Category removed successfully.");
        } else {
            System.out.println("Category not found.");
        }

        System.out.println("\nUpdated Unique Categories:");

        for (String category : categories) {
            System.out.println(category);
        }

        System.out.println("\nTotal Unique Categories: " + categories.size());

        sc.close();
    }
}