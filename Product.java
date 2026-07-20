public class Product {
    private String name;
    private double price;
    private int productquantity;
    private String productID;

    public Product(String name, double price, int productquantity, String productID) {
        this.name = name;
        this.price = price;
        this.productquantity = productquantity;
        this.productID = productID;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getProductquantity() {
        return productquantity;
    }

    public String getProductID() {
        return productID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setProductquantity(int productquantity) {
        this.productquantity = productquantity;
    }

    public void setProductID(String productID) {
        this.productID = productID;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", productquantity=" + productquantity +
                ", productID=" + productID +
                '}';
    }
}
