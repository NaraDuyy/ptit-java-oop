package J03009;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    private static Set<String> splitWords(String line) {
        Set<String> words = new HashSet<>();
        for (String w : line.trim().split("\\s+")) {
            if (!w.isEmpty()) {
                words.add(w);
            }
        }
        return words;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            Set<String> first = splitWords(sc.nextLine());
            Set<String> second = splitWords(sc.nextLine());
            TreeSet<String> result = new TreeSet<>();
            for (String w : first) {
                if (!second.contains(w)) {
                    result.add(w);
                }
            }
            sb.append(String.join(" ", result)).append("\n");
        }
        System.out.print(sb);
    }
}
