import java.util.Scanner;

class lab_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        if (year > 0){
            if (year % 12 == 0)
                System.out.println("Справка: " + year + " - год Обезьяны");
            if (year % 12 == 1)
                System.out.println("Справка: " + year + " - год Курицы");
            if (year % 12 == 2)
                System.out.println("Справка: " + year + " - год Собаки");
            if (year % 12 == 3)
                System.out.println("Справка: " + year + " - год Свиньи");
            if (year % 12 == 4)
                System.out.println("Справка: " + year + " - год Крысы");
            if (year % 12 == 5)
                System.out.println("Справка: " + year + " - год Коровы");
            if (year % 12 == 6)
                System.out.println("Справка: " + year + " - год Тигра");
            if (year % 12 == 7)
                System.out.println("Справка: " + year + " - год Зайца");
            if (year % 12 == 8)
                System.out.println("Справка: " + year + " - год Дракона");
            if (year % 12 == 9)
                System.out.println("Справка: " + year + " - год Змеи");
            if (year % 12 == 10)
                System.out.println("Справка: " + year + " - год Лошади");
            if (year % 12 == 11)
                System.out.println("Справка: " + year + " - год Овцы");
        }
    }
}
