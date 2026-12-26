import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        ObjectInputStream in = new ObjectInputStream(new FileInputStream("DATA.in"));
        ArrayList<Integer> ds = (ArrayList<Integer>) in.readObject();
        int[] dem = new int[1000];
        for (int x : ds) dem[x]++;
        for (int i = 0; i < 1000; i++) {
            if (dem[i] > 0) System.out.println(i + " " + dem[i]);
        }
    }
}
