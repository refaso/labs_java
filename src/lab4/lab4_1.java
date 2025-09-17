package lab4;

public class lab4_1 {
    public static void main(String[] args) {
        Book bookFirst = new Book("Java 8.Полное руководство", "Г.Шилдт", 1, 4);
        Book bookSecond = new Book("Крейцерова соната", "Л. Толстой", 25, 3);

        Reader firstReader = new Reader("Петров", bookFirst);
        Reader secondReader = new Reader("Васечкин", bookSecond);

        int daySdachi = 29;
        int monthSdachi = 3;

        bookFirst.vovr(daySdachi, monthSdachi, firstReader.getName());
        bookSecond.vovr(daySdachi, monthSdachi, secondReader.getName());
    }
}
