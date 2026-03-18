package ra.session09exam.entity;

public class PhysicalProduct extends Product {
    private double weight;

    public PhysicalProduct(String id, String name, double price, double weight) {
        super(id, name, price);
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public void displayInfo() {
        System.out.printf("[Sản phẩm vật lý] ID: %s | Tên: %s | Giá: %.2f | Trọng Lượng: %.2f kg%n",
                getId(), getName(), getPrice(), weight);
    }
}