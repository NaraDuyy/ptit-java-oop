package J07040;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("NHIPHAN.in"));
        ArrayList<String> ds = (ArrayList<String>) ois.readObject();
        ois.close();
        Set<String> nhiPhan = new HashSet<>();
        for (String s : ds) {
            for (String w : s.trim().toLowerCase().split("\\s+")) {
                if (!w.isEmpty()) {
                    nhiPhan.add(w);
                }
            }
        }
        Scanner sc = new Scanner(new File("VANBAN.in"));
        Set<String> ketQua = new LinkedHashSet<>();
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim().toLowerCase();
            if (line.isEmpty()) {
                continue;
            }
            for (String w : line.split("\\s+")) {
                if (nhiPhan.contains(w)) {
                    ketQua.add(w);
                }
            }
        }
        sc.close();
        for (String w : ketQua) {
            System.out.println(w);
        }
    }
}
