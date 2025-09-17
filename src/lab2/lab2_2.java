package lab2;

import java.util.Random;
import java.util.Arrays;

public class lab2_2 {
    public static void main(String[] args) {
        int array[] = new int[20];
        Random r = new Random();

        for (int i = 0; i < 20; i++) {
            array[i] = r.nextInt(0, 1000);
            System.out.printf("%d ", array[i]);
        }
        System.out.println();

        Arrays.sort(array);

        for (int i = 19; i >= 0; i--) {
            if (array[i] % 2 == 0){
                System.out.println(array[i]);
                return;
            }
        }
    }
}
