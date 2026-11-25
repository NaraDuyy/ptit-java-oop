package J07041;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"));
        ArrayList<Pair<Integer, Integer>> ds = (ArrayList<Pair<Integer, Integer>>) ois.readObject();
        ois.close();
        Comparator<Pair<Integer, Integer>> cmp = (a, b) -> {
            int c = a.getFirst().compareTo(b.getFirst());
            if (c != 0) {
                return c;
            }
            return a.getSecond().compareTo(b.getSecond());
        };
        TreeSet<Pair<Integer, Integer>> ketQua = new TreeSet<>(cmp);
        for (Pair<Integer, Integer> p : ds) {
            if (p.getFirst() < p.getSecond()) {
                ketQua.add(p);
            }
        }
        for (Pair<Integer, Integer> p : ketQua) {
            System.out.println(p);
        }
    }
}

class Pair<K, V> implements Serializable {
    private K first;
    private V second;

    public Pair(K first, V second) {
        this.first = first;
        this.second = second;
    }

    public K getFirst() {
        return first;
    }

    public void setFirst(K first) {
        this.first = first;
    }

    public V getSecond() {
        return second;
    }

    public void setSecond(V second) {
        this.second = second;
    }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}
