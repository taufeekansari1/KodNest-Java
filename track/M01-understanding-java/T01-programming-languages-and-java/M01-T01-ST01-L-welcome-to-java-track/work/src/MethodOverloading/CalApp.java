package MethodOverloading;

public class CalApp {
    public static void main(String[] args) {
        Addition ad = new Addition();

        int res = ad.add(10, 10);
        System.out.println(res);

        System.out.println(ad.add(10.2, 5.3));
    }

}
