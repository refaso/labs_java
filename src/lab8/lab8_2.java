package lab8;

import java.util.Scanner;

public class lab8_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine(); sc.close();
        StringBuilder sb = new StringBuilder();
        for (int i = line.length() - 1; i >= 0; i--) {
            char c = line.charAt(i);
            sb.append(c);
        }
        System.out.println(sb);
    }
}
