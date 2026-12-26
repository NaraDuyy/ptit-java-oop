import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.TreeSet;

class IntSet {
    private TreeSet<Integer> tap = new TreeSet<>();

    public void add(int x) {
        tap.add(x);
    }

    public TreeSet<Integer> getTap() {
        return tap;
    }

    public IntSet intersection(IntSet other) {
        IntSet kq = new IntSet();
        for (int x : tap) {
            if (other.tap.contains(x)) kq.add(x);
        }
        return kq;
    }

    @Override
    public String toString() {
        if (tap.isEmpty()) return "RONG";
        String s = "";
        for (int x : tap) s += x + " ";
        return s.trim();
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("DATA.in"));
        int k = sc.nextInt();
        IntSet giao = null;
        TreeMap<Integer, Integer> dem = new TreeMap<>(); // so -> so tap chua no

        for (int i = 0; i < k; i++) {
            int n = sc.nextInt();
            IntSet s = new IntSet();
            for (int j = 0; j < n; j++) s.add(sc.nextInt());

            if (giao == null) giao = s; // tap dau tien
            else giao = giao.intersection(s);

            // duyet tren tap (khong phai tren day) nen moi so chi dem 1 lan
            for (int x : s.getTap()) {
                dem.put(x, dem.getOrDefault(x, 0) + 1);
            }
        }

        // TreeMap duyet khoa tang dan, dung dau > nen giu lai so nho nhat
        int so = 0, max = 0;
        for (int x : dem.keySet()) {
            if (dem.get(x) > max) {
                max = dem.get(x);
                so = x;
            }
        }
        System.out.println("Giao: " + giao);
        System.out.println("Nhieu nhat: " + so + " " + max);
    }
}
