import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class ProductManager implements IProductCRUD, ISearchingProduct {
    private List<Product> products;

    public ProductManager() {
        this.products = new ArrayList<>();
    }

    @Override
    public void createProduct(Scanner scanner) {
        System.out.println("Creating a new product, choose: 1. Book | 2. Stationery");
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Enter product name: ");
        String name = scanner.nextLine();
        System.out.print("Enter product price: ");
        double price = scanner.nextDouble();
        System.out.print("Enter product quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        if(choice == 1) {
            System.out.print("Enter author: ");
            String author = scanner.nextLine();
            System.out.print("Enter genre: ");
            String genre = scanner.nextLine();
            System.out.print("Enter publisher: ");
            String publisher = scanner.nextLine();
            Book book = new Book(name, price, quantity, ProductIDGenerator.generateBookID(), author, genre, publisher);
            products.add(book);
            System.out.println("Book created: " + book);
        } else if(choice == 2) {
            System.out.print("Enter brand: ");
            String brand = scanner.nextLine();
            System.out.print("Enter type: ");
            String type = scanner.nextLine();
            System.out.print("Enter color: ");
            String color = scanner.nextLine();
            Stationery stationery = new Stationery(name, price, quantity, ProductIDGenerator.generateStationeryID(), brand, type, color);
            products.add(stationery);
            System.out.println("Stationery created: " + stationery);
        } else {
            System.out.println("Invalid choice.");
        }
    }

    @Override
    public void readProduct() {
        if (products.isEmpty()) {
        System.out.println("❌ The product list is empty.");
        return;
    }
        for (Product product : products) {
            System.out.println(product);
        }
    }

    @Override
    public void updateProduct(String ProductID) {
        for (Product product : products) {
            if (product.getProductID().equals(ProductID)) {
                Scanner scanner = new Scanner(System.in);
                System.out.print("Enter new name: ");
                String newName = scanner.nextLine();    
                System.out.print("Enter new price: ");
                double newPrice = scanner.nextDouble();
                System.out.print("Enter new quantity: ");
                int newQuantity = scanner.nextInt();
                scanner.nextLine(); 
                product.setName(newName);
                product.setPrice(newPrice);
                product.setProductquantity(newQuantity);
                System.out.println("Product updated: " + product);
                return;
            }
        }
        System.out.println("Product with ID " + ProductID + " not found.");
    }

    @Override
    public void deleteProduct(String ProductID) {
        Iterator<Product> iterator = products.iterator();
        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getProductID().equals(ProductID)) {
                Scanner scanner = new Scanner(System.in);
                System.out.print("Are you sure you want to delete this product? (Y/N): ");
                String confirmation = scanner.nextLine();
                if (confirmation.equalsIgnoreCase("Y")) {
                    iterator.remove();
                    System.out.println("Product deleted: " + product);
                    return;
                }
                else {
                    System.out.println("Deletion canceled.");
                    return;
                }
            }
        }
        System.out.println("Product with ID " + ProductID + " not found.");
    }

    @Override
    public void searchProduct(String name) {
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println("Found product: " + product);
                return;
            }
        }
        System.out.println("No product found with name: " + name);
    }

    @Override
    public void searchPrice(double minPrice, double maxPrice) {
        for (Product product : products) {
            if (product.getPrice() >= minPrice && product.getPrice() <= maxPrice) {
                System.out.println("Found product in price range: " + product);
            }
        }
    }
    
}
