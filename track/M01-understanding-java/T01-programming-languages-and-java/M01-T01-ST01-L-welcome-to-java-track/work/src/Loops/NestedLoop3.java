package Loops;

public class NestedLoop3 {
    public static void main(String[] args) {

        // DO-WHILE-NESTED-LOOP
        int i = 1;
        do {
            int j = 1;
            do {
                System.out.println(j);
                j++;
            } while (j <= 5);
            System.out.println();
            i++;
        } while (i <= 5);
    }

}
