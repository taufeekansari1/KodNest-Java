public class Mobile {

    String brand;
    String model;
    double price;
    int batteryPercentage;
    boolean is5G;

    void makeCall() {
        System.out.println("Making a call");
    }

    void sendMessage() {
        System.out.println("Sending a message");
    }

    void playMusix() {
        System.out.println("Playing music");
    }

    void chargeMobile() {
        System.out.println("Updated Battery Percentage: " + 10);
    }

    void displayDetails() {
        System.out.println("Mobile Details");
        System.out.println("--------------");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Battery Percentage: " + batteryPercentage);
        System.out.println("5G Support: " + is5G);
    }

    public static void main(String[] args) {
        Mobile myMobile = new Mobile();

        myMobile.brand = "Realme";
        myMobile.model = "Gt7t";
        myMobile.price = 36599.0;
        myMobile.batteryPercentage = 78;
        myMobile.is5G = true;

        myMobile.makeCall();
        myMobile.sendMessage();
        myMobile.playMusix();
        myMobile.chargeMobile();
        myMobile.displayDetails();
    }
}
