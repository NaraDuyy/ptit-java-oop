package J08010;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static boolean laThuanNghich(String s) {
        int i = 0;
        int j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> dem = new LinkedHashMap<>();
        while (sc.hasNext()) {
            String tu = sc.next();
            if (laThuanNghich(tu)) {
                dem.put(tu, dem.getOrDefault(tu, 0) + 1);
            }
        }
        int max = 0;
        for (String tu : dem.keySet()) {
            max = Math.max(max, tu.length());
        }
        for (Map.Entry<String, Integer> e : dem.entrySet()) {
            if (e.getKey().length() == max) {
                System.out.printf("%s %d%n", e.getKey(), e.getValue());
            }
        }
    }
}
