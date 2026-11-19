package J07078;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("STRING.in"));
        int t = Integer.parseInt(sc.nextLine().trim());
        while (t-- > 0) {
            String s1 = sc.nextLine().trim();
            String s2 = sc.nextLine().trim();
            System.out.println(new TimXau(s1, s2).timViTri());
        }
        sc.close();
    }
}

class TimXau {
    private String s1;
    private String s2;

    public TimXau(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
    }

    public String getS1() {
        return s1;
    }

    public void setS1(String s1) {
        this.s1 = s1;
    }

    public String getS2() {
        return s2;
    }

    public void setS2(String s2) {
        this.s2 = s2;
    }

    public String timViTri() {
        StringBuilder sb = new StringBuilder();
        int m = s2.length();
        int n = s1.length();
        if (m == 0 || m > n) {
            return "";
        }
        int[] fail = new int[m];
        for (int i = 1, k = 0; i < m; i++) {
            while (k > 0 && s2.charAt(i) != s2.charAt(k)) {
                k = fail[k - 1];
            }
            if (s2.charAt(i) == s2.charAt(k)) {
                k++;
            }
            fail[i] = k;
        }
        for (int i = 0, k = 0; i < n; i++) {
            while (k > 0 && s1.charAt(i) != s2.charAt(k)) {
                k = fail[k - 1];
            }
            if (s1.charAt(i) == s2.charAt(k)) {
                k++;
            }
            if (k == m) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(i - m + 2);
                k = fail[k - 1];
            }
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return timViTri();
    }
}
