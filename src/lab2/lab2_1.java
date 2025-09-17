package lab2;

import java.util.Random;

public class lab2_1 {
    public static void main(String[] args) {
        int array[] = new int[20];
        Random r = new Random();
        int count = 0, summ = 0;

        for (int i = 0; i < 20; i++) {
            array[i] = r.nextInt(0, 1000);
            int d1 = array[i] / 100, d3 = array[i] % 10;
            if (array[i] >= 100 && array[i] <= 999) {
                if (d1 == d3) {
                    //System.out.println(array[i]); //для проверки
                    count++;
                    summ += array[i];
                }
            }
        }
        for (int i = 0; i < 20; i++) {
            System.out.printf("%d ", array[i]);
        }
        System.out.printf("\nКоличество - %d\nСумма - %d", count, summ);
    }
}
