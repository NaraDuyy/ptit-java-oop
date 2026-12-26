package J07023;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class Main {
    static boolean[] composite;

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Map<Integer, Integer> d1 = docFile("DATA1.in");
        Map<Integer, Integer> d2 = docFile("DATA2.in");
        int max = 2;
        for (int v : d1.keySet()) {
            max = Math.max(max, v);
        }
        for (int v : d2.keySet()) {
            max = Math.max(max, v);
        }
        composite = new boolean[max + 1];
        composite[0] = true;
        if (max >= 1) {
            composite[1] = true;
        }
        for (int i = 2; (long) i * i <= max; i++) {
            if (!composite[i]) {
                for (int j = i * i; j <= max; j += i) {
                    composite[j] = true;
                }
            }
        }
        TreeSet<Integer> chung = new TreeSet<>(d1.keySet());
        chung.retainAll(d2.keySet());
        StringBuilder sb = new StringBuilder();
        for (int v : chung) {
            if (!composite[v] && laThuanNghich(v)) {
                sb.append(v).append(' ').append(d1.get(v)).append(' ').append(d2.get(v)).append('\n');
            }
        }
        System.out.print(sb);
    }

    @SuppressWarnings("unchecked")
    private static Map<Integer, Integer> docFile(String ten) throws IOException, ClassNotFoundException {
        Map<Integer, Integer> dem = new HashMap<>();
        try (ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream(ten)))) {
            ArrayList<Integer> ds = (ArrayList<Integer>) ois.readObject();
            for (int x : ds) {
                dem.merge(x, 1, Integer::sum);
            }
        }
        return dem;
    }

    private static boolean laThuanNghich(int n) {
        String s = String.valueOf(n);
        return new StringBuilder(s).reverse().toString().equals(s);
    }
}
