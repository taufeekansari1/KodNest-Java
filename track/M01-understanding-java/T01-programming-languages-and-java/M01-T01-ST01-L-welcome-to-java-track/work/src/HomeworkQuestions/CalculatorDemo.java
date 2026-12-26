package HomeworkQuestions;

class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Cannot divide by zero");
            return 0;
        }
        return a / b;
    }
}

public class CalculatorDemo {
    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println("Addition 2 numbers: " + c.add(10, 20));
        System.out.println("Addition 3 numbers: " + c.add(10, 20, 30));
        System.out.println("Addition double: " + c.add(10.5, 20.5));

        System.out.println("Subtraction: " + c.subtract(20, 10));
        System.out.println("Multiplication: " + c.multiply(5, 4));
        System.out.println("Division: " + c.divide(20, 5));
    }
}