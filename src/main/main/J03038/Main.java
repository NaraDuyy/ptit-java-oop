package J03038;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        boolean[] seen = new boolean[26];
        int count = 0;
        for (char c : s.toCharArray()) {
            int idx = c - 'a';
            if (idx >= 0 && idx < 26 && !seen[idx]) {
                seen[idx] = true;
                count++;
            }
        }
        System.out.println(count);
    }
}
