package J07030;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class Main {
    static final int LIMIT = 1000000;

    @SuppressWarnings("unchecked")
    static ArrayList<Integer> docFile(String ten) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream(ten)))) {
            return (ArrayList<Integer>) ois.readObject();
        }
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ArrayList<Integer> a = docFile("DATA1.in");
        ArrayList<Integer> b = docFile("DATA2.in");
        boolean[] composite = new boolean[LIMIT + 1];
        composite[0] = composite[1] = true;
        for (int i = 2; (long) i * i <= LIMIT; i++) {
            if (!composite[i]) {
                for (int j = i * i; j <= LIMIT; j += i) {
                    composite[j] = true;
                }
            }
        }
        boolean[] inB = new boolean[LIMIT + 1];
        for (int m : b) {
            if (m >= 0 && m <= LIMIT) {
                inB[m] = true;
            }
        }
        boolean[] seen = new boolean[LIMIT + 1];
        StringBuilder sb = new StringBuilder();
        for (int n : a) {
            if (n < 0 || n > LIMIT || seen[n]) {
                continue;
            }
            seen[n] = true;
        }
        for (int n = 0; n <= LIMIT; n++) {
            if (!seen[n] || composite[n]) {
                continue;
            }
            int m = LIMIT - n;
            if (n < m && m >= 0 && inB[m] && !composite[m]) {
                sb.append(n).append(' ').append(m).append('\n');
            }
        }
        System.out.print(sb);
    }
}
