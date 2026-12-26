package Assignment;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the customer name: ");
        String customerName = sc.nextLine();
        System.out.print("Enter item 1 price: ");
        int price1 = sc.nextInt();
        System.out.print("Enter item 2 price: ");
        int price2 = sc.nextInt();
        System.out.print("Enter item 3 price: ");
        int price3 = sc.nextInt();

        Restaurant r = new Restaurant();
        r.setCustomerName(customerName);
        r.displayCustomer();
        r.generateBill(price1);
        r.generateBill(price1, price2);
        r.generateBill(price1, price2, price3);

        sc.close();
    }
}