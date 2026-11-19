package J07029;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ArrayList<Integer> list;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"))) {
            list = (ArrayList<Integer>) ois.readObject();
        }
        TreeMap<Integer, Integer> dem = new TreeMap<>();
        for (int x : list) {
            if (laSoNguyenTo(x)) {
                dem.merge(x, 1, Integer::sum);
            }
        }
        int soLuong = 0;
        for (Map.Entry<Integer, Integer> e : dem.descendingMap().entrySet()) {
            if (soLuong == 10) {
                break;
            }
            System.out.println(e.getKey() + " " + e.getValue());
            soLuong++;
        }
    }

    static boolean laSoNguyenTo(int n) {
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
