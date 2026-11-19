package J07016;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        TreeMap<Integer, Integer> c1 = demSoNguyenTo("DATA1.in");
        TreeMap<Integer, Integer> c2 = demSoNguyenTo("DATA2.in");
        for (Map.Entry<Integer, Integer> e : c1.entrySet()) {
            int p = e.getKey();
            if (c2.containsKey(p)) {
                System.out.println(p + " " + e.getValue() + " " + c2.get(p));
            }
        }
    }

    static TreeMap<Integer, Integer> demSoNguyenTo(String fileName) throws IOException, ClassNotFoundException {
        ArrayList<Integer> list;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            list = (ArrayList<Integer>) ois.readObject();
        }
        TreeMap<Integer, Integer> count = new TreeMap<>();
        for (int x : list) {
            if (isPrime(x)) {
                count.merge(x, 1, Integer::sum);
            }
        }
        return count;
    }

    static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
