import java.util.List;

public interface ProductProcessor {

    // Abstract method: phải triển khai
    double calculateTotalValue(List<Product> products);

    // Static method
    static void printProductList(List<Product> products) {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống.");
            return;
        }
        System.out.println("\n=== DANH SÁCH SẢN PHẨM ===");
        for (Product p : products) {
            System.out.println(p);
        }
        System.out.println("=========================");
    }

    // Default method
    default boolean hasExpensiveProduct(List<Product> products) {
        return products.stream()
                .anyMatch(p -> p.getPrice() > 100);
    }
}