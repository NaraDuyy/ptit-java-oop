import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        ObjectInputStream in = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ArrayList<String> a = (ArrayList<String>) in.readObject();
        in = new ObjectInputStream(new FileInputStream("DATA2.in"));
        ArrayList<Integer> b = (ArrayList<Integer>) in.readObject();

        TreeSet<String> kq = new TreeSet<>(); // khong trung va tu sap xep
        for (String x : new HashSet<>(a)) {
            for (int y : new HashSet<>(b)) kq.add(x + y);
        }
        StringBuilder sb = new StringBuilder();
        for (String x : kq) sb.append(x).append("\n");
        System.out.print(sb);
    }
}
