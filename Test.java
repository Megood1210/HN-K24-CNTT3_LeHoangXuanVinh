import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

class Product{
    private int id;
    private String name;
    private double price;
    private int quantity;
    private String category;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Product(int id, String name, double price, int quantity, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
    }


}

class InvalidProductException extends Exception {
    private String message;

    public InvalidProductException(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}

class ProductManager {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) throws InvalidProductException {
        boolean exists = products.stream().anyMatch(p -> p.getId() == product.getId());

        if (exists) {
            throw new InvalidProductException("ID đã tồn tại");
        }

        products.add(product);
    }

    public void displayProducts() {
        System.out.printf("%-5s %-15s %-10s %-10s %-15s\n", "ID", "Name", "Price", "Quantity", "Category");

        products.forEach(p ->
                System.out.printf("%-5d %-15s %-10.2f %-10d %-15s\n", p.getId(),
                        p.getName(),
                        p.getPrice(),
                        p.getQuantity(),
                        p.getCategory())
        );
    }

    public void updateQuantity(int id, int newQuantity) throws InvalidProductException {
        Optional<Product> product = products.stream().filter(p -> p.getId() == id).findFirst();

        if (product.isPresent()) {
            product.get().setQuantity(newQuantity);
        } else {
            throw new InvalidProductException("Không tìm thấy sản phẩm");
        }
    }

    public void removeOutOfStock() {
        products.removeIf(p -> p.getQuantity() == 0);
    }
}

public class Test {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductManager manager = new ProductManager();

        while (true) {
            System.out.println("========= PRODUCT MANAGEMENT SYSTEM =========");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Cập nhật số lượng theo ID");
            System.out.println("4. Xóa sản phẩm đã hết hàng");
            System.out.println("5. Thoát chương trình");
            System.out.println("=============================================");
            System.out.print("Lựa chọn của bạn: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Quantity: ");
                        int quantity = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Category: ");
                        String category = sc.nextLine();

                        manager.addProduct(new Product(id, name, price, quantity, category));

                        System.out.println("Thêm sản phẩm thành công");
                        break;
                    case 2:
                        manager.displayProducts();
                        break;
                    case 3:
                        System.out.print("Nhập ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Số lượng mới: ");
                        int newQuantity = sc.nextInt();

                        manager.updateQuantity(updateId, newQuantity);
                        System.out.println("Cập nhật thành công");
                        break;
                    case 4:
                        manager.removeOutOfStock();
                        System.out.println("Đã xóa sản phẩm hết hàng");
                        break;
                    case 5:
                        System.out.println("Thoát chương trình");
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ");
                }
            } catch (InvalidProductException e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }
}