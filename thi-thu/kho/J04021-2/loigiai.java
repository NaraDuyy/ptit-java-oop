import java.util.Scanner;
import java.util.TreeSet;

class IntSet {
    // TreeSet tu bo phan tu trung va tu sap xep tang dan
    private TreeSet<Integer> tap = new TreeSet<>();

    public IntSet() {
    }

    public IntSet(int[] a) {
        for (int x : a) tap.add(x);
    }

    public IntSet union(IntSet other) {
        IntSet kq = new IntSet();
        kq.tap.addAll(this.tap);
        kq.tap.addAll(other.tap);
        return kq;
    }

    public IntSet difference(IntSet other) {
        IntSet kq = new IntSet();
        for (int x : tap) {
            if (!other.tap.contains(x)) kq.tap.add(x);
        }
        return kq;
    }

    // doi xung = (A \ B) hop (B \ A)
    public IntSet symmetric(IntSet other) {
        return this.difference(other).union(other.difference(this));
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
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[m];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        for (int i = 0; i < m; i++) b[i] = sc.nextInt();

        IntSet s1 = new IntSet(a);
        IntSet s2 = new IntSet(b);
        System.out.println("Hop: " + s1.union(s2));
        System.out.println("Hieu: " + s1.difference(s2));
        System.out.println("Doi xung: " + s1.symmetric(s2));
    }
}
