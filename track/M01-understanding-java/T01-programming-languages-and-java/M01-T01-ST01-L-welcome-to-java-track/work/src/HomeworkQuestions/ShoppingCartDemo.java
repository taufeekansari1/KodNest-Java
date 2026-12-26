package HomeworkQuestions;

class ShoppingCart {
    String productName;
    double price;
    int quantity;

    ShoppingCart(String productName, double price) {
        this.productName = productName;
        this.price = price;
        this.quantity = 1;
    }

    ShoppingCart(String productName, double price, int quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    double calculateTotal() {
        return price * quantity;
    }

    double calculateTotal(double discount) {
        double total = calculateTotal();
        return total - (total * discount / 100);
    }

    void displayBill() {
        System.out.println("Product: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Bill: " + calculateTotal());
    }
}

public class ShoppingCartDemo {
    public static void main(String[] args) {

        ShoppingCart s1 = new ShoppingCart("Laptop", 50000, 1);
        ShoppingCart s2 = new ShoppingCart("Mouse", 500, 2);
        ShoppingCart s3 = new ShoppingCart("Keyboard", 1000);

        s1.displayBill();
        System.out.println("----------------");

        s2.displayBill();
        System.out.println("----------------");

        s3.displayBill();

        System.out.println("Final Bill Without Discount: " +
                s1.calculateTotal());

        System.out.println("Final Bill With 10% Discount: " +
                s1.calculateTotal(10));
    }
}