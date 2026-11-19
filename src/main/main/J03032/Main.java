package J03032;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            char[] c = sc.nextLine().toCharArray();
            int i = 0;
            while (i < c.length) {
                if (c[i] == ' ') {
                    i++;
                    continue;
                }
                int j = i;
                while (j < c.length && c[j] != ' ') {
                    j++;
                }
                int l = i, r = j - 1;
                while (l < r) {
                    char tmp = c[l];
                    c[l] = c[r];
                    c[r] = tmp;
                    l++;
                    r--;
                }
                i = j;
            }
            out.append(c).append('\n');
        }
        System.out.print(out);
    }
}
