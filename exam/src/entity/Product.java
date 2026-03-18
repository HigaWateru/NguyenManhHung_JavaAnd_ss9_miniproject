package entity;

public class Product {
    protected String id, name;
    protected double price;
    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
    public String displayInfo() {
        return "Tên sản phẩm: " + name + " | Giá: " + price + " | ";
    }
}
