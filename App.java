import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ProductManager listManager = new ProductManager();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Product Management System!");
        while (true) {
            System.out.println("\nSelect an option:");
            System.out.println("1. Create Product");
            System.out.println("2. Read Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Search Product by Name");
            System.out.println("6. Search Product by Price Range");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    listManager.createProduct(scanner);
                    break;
                case 2:
                    listManager.readProduct();
                    break;
                case 3:
                    System.out.print("Enter Product ID to update: ");
                    String updateID = scanner.nextLine();
                    listManager.updateProduct(updateID);
                    break;
                case 4:
                    System.out.print("Enter Product ID to delete: ");
                    String deleteID = scanner.nextLine();
                    listManager.deleteProduct(deleteID);
                    break;
                case 5:
                    System.out.print("Enter product name to search: ");
                    String searchName = scanner.nextLine();
                    listManager.searchProduct(searchName);
                    break;
                case 6:
                    System.out.print("Enter minimum price: ");
                    double minPrice = scanner.nextDouble();
                    System.out.print("Enter maximum price: ");
                    double maxPrice = scanner.nextDouble();
                    scanner.nextLine(); 
                    listManager.searchPrice(minPrice, maxPrice);
                    break;
                case 7:
                    System.out.println("Exiting the Product Management System.");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}

