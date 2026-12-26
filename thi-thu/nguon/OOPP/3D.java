import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            // LinkedHashMap giu thu tu xuat hien lan dau
            LinkedHashMap<Integer, Integer> mp = new LinkedHashMap<>();
            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                mp.put(x, mp.getOrDefault(x, 0) + 1);
            }
            ArrayList<Integer> ds = new ArrayList<>(mp.keySet());
            ds.sort((a, b) -> mp.get(b) - mp.get(a)); // so lan giam dan
            StringBuilder sb = new StringBuilder();
            for (int x : ds) {
                for (int i = 0; i < mp.get(x); i++) sb.append(x).append(" ");
            }
            System.out.println(sb);
        }
    }
}
