import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Tạo danh sách sản phẩm
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop Dell", 1500.0));
        products.add(new Product("Chuột không dây", 45.5));
        products.add(new Product("Bàn phím cơ", 120.0));
        products.add(new Product("Tai nghe", 85.0));
        products.add(new Product("Màn hình 27 inch", 320.0));

        // Tạo đối tượng triển khai
        ProductProcessor processor = new ProductProcessorImpl();

        System.out.println("=== ỨNG DỤNG QUẢN LÝ SẢN PHẨM ===");

        // Kiểm tra có sản phẩm đắt tiền (>100) không
        if (processor.hasExpensiveProduct(products)) {
            System.out.println("Có sản phẩm đắt tiền (giá > 100).");
        } else {
            System.out.println("Không có sản phẩm đắt tiền.");
        }

        // In danh sách sản phẩm
        ProductProcessor.printProductList(products);

        // Tính tổng giá trị
        double totalValue = processor.calculateTotalValue(products);
        System.out.println("Tổng giá trị tất cả sản phẩm: " + totalValue);

        // Ví dụ lọc sản phẩm giá > 100 bằng Stream (theo gợi ý)
        System.out.println("\n=== SẢN PHẨM CÓ GIÁ > 100 ===");
        List<Product> expensiveProducts = products.stream()
                .filter(p -> p.getPrice() > 100)
                .toList();

        if (expensiveProducts.isEmpty()) {
            System.out.println("Không có sản phẩm đắt tiền");
        } else {
            ProductProcessor.printProductList(expensiveProducts);
        }
    }
}