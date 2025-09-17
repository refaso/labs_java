package lab8;

import java.util.Scanner;

public class lab8_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word = sc.next(); sc.close();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (!Character.isUpperCase(c))
                sb.append(c);
        }
        System.out.println(sb);
    }
}
