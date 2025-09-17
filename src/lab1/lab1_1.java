package lab1;

import java.util.Scanner;

class lab1_1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()){
            System.out.println("Введены некорректные данные");
            sc.close();
            return;
        }

        System.out.println("Введите год:");
        int year = sc.nextInt(); sc.close();
        if (year > 0) {
            if (year % 12 == 0)
                System.out.println(year + " - год Курицы");
            if (year % 12 == 1)
                System.out.println(year + " - год Собаки");
            if (year % 12 == 2)
                System.out.println(year + " - год Свиньи");
            if (year % 12 == 3)
                System.out.println(year + " - год Крысы");
            if (year % 12 == 4)
                System.out.println(year + " - год Коровы");
            if (year % 12 == 5)
                System.out.println(year + " - год Тигра");
            if (year % 12 == 6)
                System.out.println(year + " - год Зайца");
            if (year % 12 == 7)
                System.out.println(year + " - год Дракона");
            if (year % 12 == 8)
                System.out.println(year + " - год Змеи");
            if (year % 12 == 9)
                System.out.println(year + " - год Лошади");
            if (year % 12 == 10)
                System.out.println(year + " - год Овцы");
            if (year % 12 == 11)
                System.out.println(year + " - год Обезьяны");
        }
        else
            System.out.println("Введен некорректный год");
    }
}