import java.io.*;
import java.util.*;

public class Main {
    static boolean khongGiam(int n) {
        String s = "" + n;
        if (s.length() < 2) return false;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) < s.charAt(i - 1)) return false;
        }
        return true;
    }

    // Dem so lan xuat hien cua tung so trong file, TreeMap tu sap xep tang dan
    static TreeMap<Integer, Integer> dem(String tenFile) throws Exception {
        ObjectInputStream in = new ObjectInputStream(new FileInputStream(tenFile));
        ArrayList<Integer> ds = (ArrayList<Integer>) in.readObject();
        TreeMap<Integer, Integer> mp = new TreeMap<>();
        for (int x : ds) mp.put(x, mp.getOrDefault(x, 0) + 1);
        return mp;
    }

    public static void main(String[] args) throws Exception {
        TreeMap<Integer, Integer> a = dem("DATA1.in");
        TreeMap<Integer, Integer> b = dem("DATA2.in");
        for (int x : a.keySet()) {
            if (b.containsKey(x) && khongGiam(x)) System.out.println(x + " " + a.get(x) + " " + b.get(x));
        }
    }
}
