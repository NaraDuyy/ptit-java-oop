package J03037;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int[] first = new int[26];
        int[] second = new int[26];
        for (int i = 0; i < 26; i++) {
            first[i] = -1;
            second[i] = -1;
        }
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'A';
            if (first[c] < 0) {
                first[c] = i;
            } else {
                second[c] = i;
            }
        }
        int count = 0;
        for (int a = 0; a < 26; a++) {
            for (int b = a + 1; b < 26; b++) {
                int a1 = first[a], a2 = second[a];
                int b1 = first[b], b2 = second[b];
                boolean in1 = b1 > a1 && b1 < a2;
                boolean in2 = b2 > a1 && b2 < a2;
                if (in1 != in2) {
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
