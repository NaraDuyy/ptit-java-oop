import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("VANBAN.in"));
        sc.nextLine(); // bo qua dong ghi so N, sau do doc den het file

        // TreeMap: tu -> so lan, cac tu luon theo thu tu tu dien
        TreeMap<String, Integer> dem = new TreeMap<>();
        while (sc.hasNextLine()) {
            // thay moi dau cau bang khoang trong (dau - dat cuoi cung trong [])
            String dong = sc.nextLine().toLowerCase().replaceAll("[,.?!:;()/-]", " ");
            for (String tu : dong.trim().split("\\s+")) {
                if (tu.isEmpty()) continue; // dong khong co tu nao
                dem.put(tu, dem.getOrDefault(tu, 0) + 1);
            }
        }
        sc.close();

        ArrayList<String> ds = new ArrayList<>(dem.keySet());
        // so lan giam dan, bang nhau thi theo thu tu tu dien
        ds.sort((a, b) -> {
            int x = dem.get(a), y = dem.get(b);
            if (x != y) return y - x;
            return a.compareTo(b);
        });

        for (String tu : ds) {
            System.out.println(tu + " " + dem.get(tu));
        }
    }
}
