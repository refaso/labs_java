package lab1;

import java.util.Scanner;

public class lab1_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()){
            System.out.println("Введены некорректные данные");
            sc.close();
            return;
        }

        System.out.println("Введите денежную сумму:");
        int s = sc.nextInt();
        sc.close();

        if (s < 0){
            System.out.println("Введено отрицательное число!");
            return;
        }

        if (s % 50 != 0) {
            System.out.println("Невозможно выдать запрашиваемую сумму");
            return;
        }

        int b1000 = 0, b100 = 0, b50 = 0;

        while (s >= 1000){
            b1000 = s / 1000;
            s = s % 1000;
        }

        while (s >= 100) {
            b100 = s / 100;
            s = s % 100;
        }

        while (s >= 50){
            b50 = s / 50;
            s = s % 50;
        }
        System.out.printf("Банкомат выдаст купюры достоинством\n" +
                "1000 - %d шт.\n" +
                "100 - %d шт.\n" +
                "50 - %d шт.", b1000, b100, b50);
    }
}
