package J07016;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class Main {
    static final int MAX = 10000;
    static boolean[] composite = new boolean[MAX];

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        composite[0] = composite[1] = true;
        for (int i = 2; (long) i * i < MAX; i++) {
            if (!composite[i]) {
                for (int j = i * i; j < MAX; j += i) {
                    composite[j] = true;
                }
            }
        }
        int[] c1 = demSoNguyenTo("DATA1.in");
        int[] c2 = demSoNguyenTo("DATA2.in");
        StringBuilder sb = new StringBuilder();
        for (int p = 0; p < MAX; p++) {
            if (c1[p] > 0 && c2[p] > 0) {
                sb.append(p).append(' ').append(c1[p]).append(' ').append(c2[p]).append('\n');
            }
        }
        System.out.print(sb);
    }

    static int[] demSoNguyenTo(String fileName) throws IOException, ClassNotFoundException {
        ArrayList<Integer> list;
        try (ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(fileName)))) {
            list = (ArrayList<Integer>) ois.readObject();
        }
        int[] count = new int[MAX];
        for (int x : list) {
            if (x >= 0 && x < MAX && !composite[x]) {
                count[x]++;
            }
        }
        return count;
    }
}
