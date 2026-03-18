package ra.session09exam.database;

import ra.session09exam.entity.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductDatabase {
    private static final ProductDatabase INSTANCE = new ProductDatabase();
    private final List<Product> products;

    private ProductDatabase() {
        this.products = new ArrayList<>();
    }

    public static ProductDatabase getInstance() {
        return INSTANCE;
    }

    public boolean addProduct(Product product) {
        if (product == null || findById(product.getId()) != null) {
            return false;
        }
        products.add(product);
        return true;
    }

    public boolean updateProduct(String id, Product updatedProduct) {
        if (id == null || updatedProduct == null) {
            return false;
        }

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                products.set(i, updatedProduct);
                return true;
            }
        }

        return false;
    }

    public boolean deleteProduct(String id) {
        Product product = findById(id);
        if (product == null) {
            return false;
        }

        products.remove(product);
        return true;
    }

    public  List<Product> getProducts() {
        for (Product product : products) {
            product.displayInfo();
        }
        if (products.isEmpty()) {
            System.out.println("Chưa có sản phẩm nào.");
        }
        return products;
    }

    public Product findById(String id) {
        if (id == null) {
            return null;
        }

        for (Product product : products) {
            if (product.getId().equals(id)) {
                return product;
            }
        }

        return null;
    }
}