package J07006;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("DATA.in"))) {
            ArrayList<Integer> ds = (ArrayList<Integer>) in.readObject();
            Map<Integer, Integer> dem = new TreeMap<>();
            for (int x : ds) {
                dem.put(x, dem.getOrDefault(x, 0) + 1);
            }
            for (Map.Entry<Integer, Integer> e : dem.entrySet()) {
                System.out.printf("%d %d%n", e.getKey(), e.getValue());
            }
        }
    }
}
