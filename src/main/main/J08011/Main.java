package J08011;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static boolean laKhongGiam(String s) {
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i - 1) > s.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> dem = new LinkedHashMap<>();
        while (sc.hasNext()) {
            String so = sc.next();
            if (laKhongGiam(so)) {
                dem.put(so, dem.getOrDefault(so, 0) + 1);
            }
        }
        List<Map.Entry<String, Integer>> ds = new ArrayList<>(dem.entrySet());
        ds.sort((a, b) -> b.getValue() - a.getValue());
        for (Map.Entry<String, Integer> e : ds) {
            System.out.printf("%s %d%n", e.getKey(), e.getValue());
        }
    }
}
