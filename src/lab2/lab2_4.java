package lab2;

import java.util.Random;
import java.util.Arrays;

public class lab2_4 {
    public static void main(String[] args) {
        int array[] = new int[20];
        Random r = new Random();

        for (int i = 0; i < 20; i++)
            array[i] = r.nextInt(1, 1000);

        for (int i = 0; i < 20; i++) {
            System.out.printf("%d ", array[i]);
        }
        System.out.println();

        Arrays.sort(array);
        int count = 0;
        for (int i = 0; i < 20; i++) {
            if (array[i] % 10 == 3)
                count++;
        }
        
        if (count == 0)
            return;
        
        else {
            int array2[] = new int[count];
            int s = 0;
            for (int i = 19; i >= 0; i--) {
                if (array[i] % 10 == 3){
                    array2[s] = array[i];
                    s++;
                } 
            }
            for (int i = 0; i < count; i++) {
                System.out.printf("%d ", array2[i]);
            }
        }
    }
}
