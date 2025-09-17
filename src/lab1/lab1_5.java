package lab1;

import java.util.Scanner;

public class lab1_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()){
            System.out.println("Введены некорректные данные");
            sc.close();
            return;
        }

        System.out.println("Введите диапазон билетов:");
        int N = sc.nextInt(), M = sc.nextInt();
        sc.close();
        if (100000 > N || N > 999999 || 100000 > M || M > 999999){
            System.out.println("Номера билетов не валидны");
            return;
        }

        int count = 0;
        int n = N;

        while (N <= M){
            int digit1 = N / 100000, digit2 = (N / 10000) % 10, digit3 = (N / 1000) % 10;
            int digit4 = (N / 100) % 10, digit5 = (N / 10) % 10, digit6 = N % 10;

            if (digit1 + digit2 + digit3 == digit4 + digit5 + digit6)
                count++;
            N++;
        }
        System.out.printf("Количество счастливых билетов между %d и %d равно %d", n, M, count);
    }
}
