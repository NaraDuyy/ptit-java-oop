package J07023;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Map<Integer, Integer> d1 = docFile("DATA1.in");
        Map<Integer, Integer> d2 = docFile("DATA2.in");
        TreeSet<Integer> chung = new TreeSet<>(d1.keySet());
        chung.retainAll(d2.keySet());
        for (int v : chung) {
            if (laSoNguyenTo(v) && laThuanNghich(v)) {
                System.out.println(v + " " + d1.get(v) + " " + d2.get(v));
            }
        }
    }

    private static Map<Integer, Integer> docFile(String ten) throws IOException, ClassNotFoundException {
        Map<Integer, Integer> dem = new TreeMap<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ten))) {
            ArrayList<Integer> ds = (ArrayList<Integer>) ois.readObject();
            for (int x : ds) {
                dem.merge(x, 1, Integer::sum);
            }
        }
        return dem;
    }

    private static boolean laSoNguyenTo(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    private static boolean laThuanNghich(int n) {
        String s = String.valueOf(n);
        return new StringBuilder(s).reverse().toString().equals(s);
    }
}
