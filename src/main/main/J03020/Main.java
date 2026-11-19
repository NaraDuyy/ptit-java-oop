package J03020;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    static boolean isPalindrome(String w) {
        int i = 0;
        int j = w.length() - 1;
        while (i < j) {
            if (w.charAt(i) != w.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> counts = new LinkedHashMap<>();
        while (sc.hasNext()) {
            String w = sc.next();
            if (isPalindrome(w)) {
                counts.merge(w, 1, Integer::sum);
            }
        }
        int maxLen = 0;
        for (String w : counts.keySet()) {
            maxLen = Math.max(maxLen, w.length());
        }
        StringBuilder out = new StringBuilder();
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            if (e.getKey().length() == maxLen) {
                if (out.length() > 0) {
                    out.append(" ");
                }
                out.append(e.getKey()).append(" ").append(e.getValue());
            }
        }
        System.out.println(out);
    }
}
