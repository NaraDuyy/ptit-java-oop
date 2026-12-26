import java.util.*;

public class Main {
    static boolean khongGiam(String s) {
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) < s.charAt(i - 1)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedHashMap<String, Integer> mp = new LinkedHashMap<>(); // giu thu tu xuat hien
        while (sc.hasNext()) {
            String s = sc.next();
            if (khongGiam(s)) mp.put(s, mp.getOrDefault(s, 0) + 1);
        }
        ArrayList<String> ds = new ArrayList<>(mp.keySet());
        ds.sort((a, b) -> mp.get(b) - mp.get(a)); // bang nhau thi giu nguyen thu tu
        for (String x : ds) System.out.println(x + " " + mp.get(x));
    }
}
