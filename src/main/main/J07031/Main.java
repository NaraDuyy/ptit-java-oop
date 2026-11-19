package J07031;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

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
        Set<Integer> setA = new HashSet<>(a);
        Set<Integer> setB = new HashSet<>(b);
        TreeSet<Integer> sortedA = new TreeSet<>(a);
        for (int n : sortedA) {
            int m = 1000000 - n;
            if (n < m && setA.contains(m) && !setB.contains(n) && !setB.contains(m) && laSoNguyenTo(n) && laSoNguyenTo(m)) {
                System.out.println(n + " " + m);
            }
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
