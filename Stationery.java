public class Stationery extends Product {
    private String brand;
    private String type;
    private String color;   

    public Stationery(String name, double price, int productquantity, String productID, String brand, String type, String color) {
        super(name, price, productquantity, productID);
        this.brand = brand;
        this.type = type;
        this.color = color;
    }

    public String getBrand() {
        return brand;
    }

    public String getType() {
        return type;
    }

    public String getColor() {
        return color;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Stationery{" +
                super.toString() +
                ", brand='" + brand + '\'' +
                ", type='" + type + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
}
