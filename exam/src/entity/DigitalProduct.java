package entity;

public class DigitalProduct extends Product{
    protected double size;
    public DigitalProduct(String id, String name, double price, double size) {
        super(id, name, price);
        this.size = size;
    }

    @Override
    public String displayInfo() {
        return super.displayInfo() + "Dung lượng: " + size + "MB";
    }
}
