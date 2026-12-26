package Loops;

public class NestedLoopPractice3 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i == 5) { // Nothing will be happen because it breaks only the inner loop.
                    break;
                }
                System.out.println(j);
            }
            System.out.println();
        }
    }

}
