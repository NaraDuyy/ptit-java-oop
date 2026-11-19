package J07005;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) throws IOException {
        Map<Integer, Integer> dem = new TreeMap<>();
        try (DataInputStream in = new DataInputStream(new BufferedInputStream(new FileInputStream("DATA.IN")))) {
            while (true) {
                int x = in.readInt();
                dem.put(x, dem.getOrDefault(x, 0) + 1);
            }
        } catch (EOFException e) {
        }
        for (Map.Entry<Integer, Integer> e : dem.entrySet()) {
            System.out.printf("%d %d%n", e.getKey(), e.getValue());
        }
    }
}
