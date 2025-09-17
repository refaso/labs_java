package lab2;

import java.util.Scanner;

public class lab2_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите начально диапазона: ");
        int A = sc.nextInt();
        System.out.println("Введите конец диапазона: ");
        int B = sc.nextInt();
        System.out.println("Введите шаг: ");
        int E = sc.nextInt();
        sc.close();

        if (E < 0){
            System.out.println("Шаг не может быть отрицательным");
            return;
        }

        if (E == 0){
            System.out.println("Шаг не может быть равен нулю");
            return;
        }

        int count = 0;

        if (E > 0 && A <= B) {
            for (int i = A; i <= B; i += E)
                count++;
        }

        if (count == 0) {
            System.out.println("Нет точек");
            return;
        }

        if (A < 0 || B < 0)
            return;

        double array[][] = new double[count][4];
        int id = 0;
        System.out.println("Аргумент | Значение 1 функции | Значение 2 функции | Значение 3 функции");
        for (int i = A; i <= B; i += E) {
            double f1 = Math.pow(i, 2) - 10 * i + 15;
            double f2 = 2 * Math.sin(i + (Math.PI / 3));
            double f3 = (i >= 0) ? Math.pow(Math.E, Math.sqrt(i)) : Double.NaN;

            array[id][0] = i;
            array[id][1] = f1;
            array[id][2] = f2;
            array[id][3] = f3;
            id++;
        }

        for (double[] doubles : array) {
            System.out.printf("%f | %f | %f | %f\n", doubles[0], doubles[1], doubles[2], doubles[3]);
        }
    }
}
