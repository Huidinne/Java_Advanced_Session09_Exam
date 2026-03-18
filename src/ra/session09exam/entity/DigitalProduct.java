package ra.session09exam.entity;

public class DigitalProduct extends Product {
    private double sizeMb;

    public DigitalProduct(String id, String name, double price, double sizeMb) {
        super(id, name, price);
        this.sizeMb = sizeMb;
    }

    public double getSizeMb() {
        return sizeMb;
    }

    public void setSizeMb(double sizeMb) {
        this.sizeMb = sizeMb;
    }

    @Override
    public void displayInfo() {
        System.out.printf("[Sản phẩm kỹ thuật số ] ID: %s | Tên: %s | GIá: %.2f | Dung lượng: %.2f MB%n",
                getId(), getName(), getPrice(), sizeMb);
    }
}