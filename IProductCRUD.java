import java.util.Scanner;

public interface IProductCRUD {
    void createProduct(Scanner scanner);
    void readProduct();
    void updateProduct(String ProductID);
    void deleteProduct(String ProductID);
}
