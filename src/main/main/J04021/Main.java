package J04021;

import java.util.Scanner;
import java.util.TreeSet;
import java.util.stream.Collectors;

class IntSet {
    private TreeSet<Integer> elements = new TreeSet<>();

    public IntSet() {
    }

    public IntSet(int[] a) {
        for (int x : a) {
            elements.add(x);
        }
    }

    public void add(int x) {
        elements.add(x);
    }

    public boolean contains(int x) {
        return elements.contains(x);
    }

    public int size() {
        return elements.size();
    }

    public IntSet union(IntSet other) {
        IntSet result = new IntSet();
        result.elements.addAll(elements);
        result.elements.addAll(other.elements);
        return result;
    }

    @Override
    public String toString() {
        return elements.stream().map(String::valueOf).collect(Collectors.joining(" "));
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
        for(int i = 0; i<n; i++) a[i] = sc.nextInt();
        for(int i = 0; i<m; i++) b[i] = sc.nextInt();
        IntSet s1 = new IntSet(a);
        IntSet s2 = new IntSet(b);
        IntSet s3 = s1.union(s2);
        System.out.println(s3);
    }
}
