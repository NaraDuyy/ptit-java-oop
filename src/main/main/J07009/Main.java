package J07009;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("DATA.in"));
        int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        for (int i = 0; i < m; i++) b[i] = sc.nextInt();
        IntSet s1 = new IntSet(a);
        IntSet s2 = new IntSet(b);
        IntSet s3 = s1.intersection(s2);
        System.out.println(s3);
    }
}

class IntSet {
    private TreeSet<Integer> tap = new TreeSet<>();

    public IntSet() {
    }

    public IntSet(int[] a) {
        for (int x : a) {
            tap.add(x);
        }
    }

    public void add(int x) {
        tap.add(x);
    }

    public boolean contains(int x) {
        return tap.contains(x);
    }

    public IntSet intersection(IntSet other) {
        IntSet ketQua = new IntSet();
        for (int x : tap) {
            if (other.contains(x)) {
                ketQua.add(x);
            }
        }
        return ketQua;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int x : tap) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(x);
        }
        return sb.toString();
    }
}
