package lab2;

import java.util.Random;

public class lab2_5 {
    public static void main(String[] args) {
        int array[][] = new int[8][8];
        int count = 0;
        Random r = new Random();
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                array[i][j] = r.nextInt(-10, 10);
            }
        }

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                System.out.printf("%d ", array[i][j]);
            }
            System.out.println();
        }


        System.out.println();
        for (int i = 1; i < 7; i++) {
            for (int j = 1; j < 7; j++) {
                boolean q1 = array[i][j] < array[i][j + 1];
                boolean q2 = array[i][j] < array[i][j - 1];
                boolean q3 = array[i][j] < array[i + 1][j];
                boolean q4 = array[i][j] < array[i - 1][j];
                if (q1 && q2 && q3 && q4) {
                    count++;
                    System.out.printf("Элемент: %d Индексы: i = %d j = %d\n", array[i][j], i, j);
                }
            }
        }
        System.out.printf("Количество: %d", count);
    }
}
