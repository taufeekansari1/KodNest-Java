package HomeworkQuestions;

class Mobile {
    String brand;
    String model;
    int ram;
    double price;

    Mobile() {
        brand = "Samsung";
        model = "A15";
        ram = 4;
        price = 15000;
    }

    Mobile(String brand, String model, int ram, double price) {
        this.brand = brand;
        this.model = model;
        this.ram = ram;
        this.price = price;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Price: " + price);
    }

    void display(String message) {
        System.out.println(message);
        display();
    }
}

public class MobileManagement {
    public static void main(String[] args) {

        Mobile m1 = new Mobile();
        Mobile m2 = new Mobile("Apple", "iPhone 16", 8, 75000);

        m1.display();
        System.out.println("----------------");

        m2.display("Mobile Information:");
    }
}
