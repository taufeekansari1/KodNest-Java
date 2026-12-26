package HomeworkQuestions;

class Product {
    int productId;
    String productName;
    double price;
    int quantity;

    Product(int productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    double calculateTotalCost() {
        return price * quantity;
    }

    double calculateBill() {
        return calculateTotalCost();
    }

    double calculateBill(double discount) {
        double total = calculateTotalCost();
        return total - (total * discount / 100);
    }

    void displayDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Cost: " + calculateTotalCost());
    }
}

public class ProductBilling {
    public static void main(String[] args) {

        Product p1 = new Product(1, "Laptop", 50000, 1);
        Product p2 = new Product(2, "Mouse", 500, 2);
        Product p3 = new Product(3, "Keyboard", 1000, 1);

        p1.displayDetails();
        System.out.println("----------------");

        p2.displayDetails();
        System.out.println("----------------");

        p3.displayDetails();

        System.out.println("Bill Without Discount: " + p1.calculateBill());
        System.out.println("Bill With 10% Discount: " + p1.calculateBill(10));
    }
}