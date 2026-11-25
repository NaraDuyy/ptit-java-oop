package J07015;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class Main {
    static final int MAX = 10000;

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ArrayList<Integer> list;
        try (ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream("SONGUYEN.in")))) {
            list = (ArrayList<Integer>) ois.readObject();
        }
        boolean[] composite = new boolean[MAX];
        composite[0] = composite[1] = true;
        for (int i = 2; (long) i * i < MAX; i++) {
            if (!composite[i]) {
                for (int j = i * i; j < MAX; j += i) {
                    composite[j] = true;
                }
            }
        }
        int[] count = new int[MAX];
        for (int x : list) {
            if (x >= 0 && x < MAX && !composite[x]) {
                count[x]++;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int p = 0; p < MAX; p++) {
            if (count[p] > 0) {
                sb.append(p).append(' ').append(count[p]).append('\n');
            }
        }
        System.out.print(sb);
    }
}
