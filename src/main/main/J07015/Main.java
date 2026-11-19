package J07015;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ArrayList<Integer> list;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("SONGUYEN.in"))) {
            list = (ArrayList<Integer>) ois.readObject();
        }
        TreeMap<Integer, Integer> count = new TreeMap<>();
        for (int x : list) {
            if (isPrime(x)) {
                count.merge(x, 1, Integer::sum);
            }
        }
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }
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
