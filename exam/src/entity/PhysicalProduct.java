package entity;

public class PhysicalProduct extends Product{
    protected double weight;
    public PhysicalProduct(String id, String name, double price, double weight) {
        super(id, name, price);
        this.weight = weight;
    }

    @Override
    public String displayInfo() {
        return super.displayInfo() + "Khối lượng: " + weight;
    }
}
