package J07032;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    @SuppressWarnings("unchecked")
    static ArrayList<Integer> docFile(String ten) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ten))) {
            return (ArrayList<Integer>) ois.readObject();
        }
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ArrayList<Integer> a = docFile("DATA1.in");
        ArrayList<Integer> b = docFile("DATA2.in");
        TreeMap<Integer, Integer> demA = new TreeMap<>();
        for (int x : a) {
            demA.merge(x, 1, Integer::sum);
        }
        Map<Integer, Integer> demB = new HashMap<>();
        for (int x : b) {
            demB.merge(x, 1, Integer::sum);
        }
        int soLuong = 0;
        for (Map.Entry<Integer, Integer> e : demA.entrySet()) {
            if (soLuong == 10) {
                break;
            }
            int x = e.getKey();
            if (demB.containsKey(x) && thoaMan(x)) {
                System.out.println(x + " " + (e.getValue() + demB.get(x)));
                soLuong++;
            }
        }
    }

    static boolean thoaMan(int x) {
        String s = String.valueOf(x);
        int len = s.length();
        if (len < 3 || len % 2 == 0) {
            return false;
        }
        for (int i = 0; i < len; i++) {
            if ((s.charAt(i) - '0') % 2 == 0) {
                return false;
            }
        }
        return new StringBuilder(s).reverse().toString().equals(s);
    }
}
