package ra.session09exam;

import ra.session09exam.database.ProductDatabase;
import ra.session09exam.entity.Product;
import ra.session09exam.factory.ProductFactory;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ProductDatabase productDatabase = ProductDatabase.getInstance();

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = readInt("Lựa chọn của bạn: ");

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    displayProducts();
                    break;
                case 3:
                    updateProduct();
                    break;
                case 4:
                    deleteProduct();
                    break;
                case 5:
                    System.out.println("Thoát trương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        } while (choice != 5);
    }

    private static void printMenu() {
        System.out.println("\n---------------------- QUẢN LÝ SẢN PHẨM ----------------------");
        System.out.println("1. Thêm mới sản phẩm");
        System.out.println("2. Xem danh sách sản phẩm");
        System.out.println("3. Cập nhật thông tin sản phẩm");
        System.out.println("4. Xóa sản phẩm");
        System.out.println("5. Thoát");
        System.out.println("--------------------------------------------------------------");
    }

    private static void addProduct() {
        System.out.println("\n=== THÊM MỚI SẢN PHẨM ===");
        int type = readInt("Chọn loại (1. Physical Product, 2. Digital Product): ");

        if (type != 1 && type != 2) {
            System.out.println("Loại sản phẩm không hợp lệ.");
            return;
        }

        String id = readNonEmptyString("Nhập id: ");
        if (productDatabase.findById(id) != null) {
            System.out.println("ID đã tồn tại. Vui lòng chọn ID khác.");
            return;
        }
        String name = readNonEmptyString("Nhập tên: ");
        double price = readDouble("Nhập giá: ", 0);

        Product product;
        if (type == 1) {
            double weight = readDouble("Nhập trọng lượng (kg): ", 0);
            product = ProductFactory.createProduct(type, id, name, price, weight);
        } else {
            double size = readDouble("Nhập dung lượng (MB): ", 0);
            product = ProductFactory.createProduct(type, id, name, price, size);
        }

        boolean added = productDatabase.addProduct(product);
        if (added) {
            System.out.println("Thêm sản phẩm thành công.");
        } else {
            System.out.println("Thêm thất bại");
        }
    }

    private static void displayProducts() {
        System.out.println("\n=== DANH SÁCH SẢN PHẨM ===");
        productDatabase.getProducts();
    }

    private static void updateProduct() {
        System.out.println("\n=== CẬP NHẬT SẢN PHẨM ===");
        String id = readNonEmptyString("Nhập id cần cập nhật: ");
        Product existing = productDatabase.findById(id);

        if (existing == null) {
            System.out.println("Không tìm thấy sản phẩm với id: " + id);
            return;
        }

        int type = readInt("Chọn loại mới (1. Physical Product, 2. Digital Product): ");
        if (type != 1 && type != 2) {
            System.out.println("Loại sản phẩm không hợp lệ.");
            return;
        }

        String name = readNonEmptyString("Nhập tên mới: ");
        double price = readDouble("Nhập giá mới: ", 0);

        Product updatedProduct;
        if (type == 1) {
            double weight = readDouble("Nhập trọng lượng mới (kg): ", 0);
            updatedProduct = ProductFactory.createProduct(type, id, name, price, weight);
        } else {
            double size = readDouble("Nhập dung lượng mới (MB): ", 0);
            updatedProduct = ProductFactory.createProduct(type, id, name, price, size);
        }

        boolean updated = productDatabase.updateProduct(id, updatedProduct);
        if (updated) {
            System.out.println("Cập nhật thành công.");
        } else {
            System.out.println("Cập nhật thất bại.");
        }
    }

    private static void deleteProduct() {
        System.out.println("\n=== XÓA SẢN PHẨM ===");
        String id = readNonEmptyString("Nhập id cần xóa: ");
        boolean deleted = productDatabase.deleteProduct(id);

        if (deleted) {
            System.out.println("Xóa sản phẩm thành công.");
        } else {
            System.out.println("Không tìm thấy sản phẩm với id: " + id);
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Vui lòng nhập số nguyên hợp lệ.");
            }
        }
    }

    private static double readDouble(String prompt, double minValue) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (value < minValue) {
                    System.out.println("Giá trị phải lớn hơn hoặc bằng" + minValue + ".");
                    continue;
                }
                return value;
            } catch (NumberFormatException exception) {
                System.out.println("Vui lòng nhập số hợp lệ.");
            }
        }
    }

    private static String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Không được để trống .");
        }
    }
}