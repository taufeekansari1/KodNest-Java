package Assignment;

class Restaurant {
    String customerName;

    void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    void displayCustomer() {
        System.out.println("Customer Name: " + customerName);
    }

    void generateBill(int price1) {
        System.out.println("One Item Bill: " + price1);
    }

    void generateBill(int price1, int price2) {
        System.out.println("Two Items Bill: " + (price1 + price2));
    }

    void generateBill(int price1, int price2, int price3) {
        System.out.println("Three Items Bill: " + (price1 + price2 + price3));
    }
}
