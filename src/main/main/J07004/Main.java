package J07004;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        Map<Integer, Integer> dem = new TreeMap<>();
        while (sc.hasNextInt()) {
            int x = sc.nextInt();
            dem.put(x, dem.getOrDefault(x, 0) + 1);
        }
        sc.close();
        for (Map.Entry<Integer, Integer> e : dem.entrySet()) {
            System.out.printf("%d %d%n", e.getKey(), e.getValue());
        }
    }
}
