package J03010;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Map<String, Integer> counter = new HashMap<>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            String[] words = sc.nextLine().trim().split("\\s+");
            StringBuilder base = new StringBuilder(words[words.length - 1].toLowerCase());
            for (int j = 0; j < words.length - 1; j++) {
                base.append(Character.toLowerCase(words[j].charAt(0)));
            }
            String key = base.toString();
            int count = counter.getOrDefault(key, 0) + 1;
            counter.put(key, count);
            sb.append(key);
            if (count > 1) {
                sb.append(count);
            }
            sb.append("@ptit.edu.vn\n");
        }
        System.out.print(sb);
    }
}
