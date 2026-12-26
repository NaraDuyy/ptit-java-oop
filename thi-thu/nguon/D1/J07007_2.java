import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("VANBAN.in"));
        // tu -> tap cac dong co tu do. TreeMap, TreeSet tu sap xep va tu bo trung
        TreeMap<String, TreeSet<Integer>> viTri = new TreeMap<>();
        int soDong = 0;
        while (sc.hasNextLine()) {
            String dong = sc.nextLine().trim().toLowerCase();
            soDong++;
            for (String tu : dong.split("\\s+")) {
                if (!viTri.containsKey(tu)) {
                    viTri.put(tu, new TreeSet<>());
                }
                viTri.get(tu).add(soDong);
            }
        }
        sc.close();

        int dem = 0;
        for (String tu : viTri.keySet()) {
            String kq = tu + ":";
            for (int d : viTri.get(tu)) kq += " " + d;
            System.out.println(kq);
            if (viTri.get(tu).size() >= 2) dem++;
        }
        System.out.println("So tu xuat hien o nhieu dong: " + dem);
    }
}
