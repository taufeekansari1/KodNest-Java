package HomeworkQuestions;

class Car {
    String brand;
    String model;
    double price;
    int manufacturingYear;

    Car(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.price = 500000;
        this.manufacturingYear = 2025;
    }

    Car(String brand, String model, double price, int manufacturingYear) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.manufacturingYear = manufacturingYear;
    }

    double calculateDiscount() {
        return price * 0.10;
    }

    double calculateFinalPrice() {
        return price - calculateDiscount();
    }

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Manufacturing Year: " + manufacturingYear);
        System.out.println("Discount: " + calculateDiscount());
        System.out.println("Final Price: " + calculateFinalPrice());
    }
}

public class CarShowroom {
    public static void main(String[] args) {

        Car c1 = new Car("Tata", "Nexon");
        Car c2 = new Car("Hyundai", "Creta", 1200000, 2026);

        c1.displayDetails();
        System.out.println("----------------");
        c2.displayDetails();
    }
}
