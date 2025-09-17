package lab1;

import java.util.Scanner;

public class lab1_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()){
            System.out.println("Введены некорректые данные");
            sc.close();
            return;
        }
        System.out.println("Введите количество этажей:");
        int N = sc.nextInt();

        if (!sc.hasNextInt()){
            System.out.println("Введены некорректые данные");
            sc.close();
            return;
        }

        System.out.println("Введите номер квартиры:");
        int M = sc.nextInt(); sc.close();
        int floor = (M % 3 == 0) ? M / 3 : M / 3 + 1;

        if (floor <= N && N > 0 && M > 0) {
            if (floor % 2 == 1)
                System.out.println("Лифт остановится на следующем этаже: " + floor);
            else
                System.out.println("Лифт остановится на следующем этаже: " + (floor - 1));
        }
        else System.out.println("Введены некорректные данные");
    }
}
