package lab1;

public class lab1_2 {
    public static void main(String[] args) {
        for (int i = 1; i < 10; i++) {
            for (int j = 1; j < 10; j++)
                System.out.printf("%d x %d = %d\t", i, j, i * j);
            System.out.println();
        }
        System.out.println();

        for (int i = 1; i < 10; i++) {
            for (int j = 1; j < 10; j++)
                System.out.printf("%d\t", i * j);
            System.out.println();
        }
    }
}
