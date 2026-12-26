import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("VANBAN.in"));
        int n = sc.nextInt();
        int k = sc.nextInt();
        sc.nextLine(); // bo phan con lai cua dong dau

        HashMap<String, Integer> dem = new HashMap<>(); // tu -> so lan
        for (int i = 0; i < n; i++) {
            // thay moi dau cau bang khoang trong (dau - dat cuoi cung trong [])
            String dong = sc.nextLine().toLowerCase().replaceAll("[,.?!:;()/-]", " ");
            for (String tu : dong.trim().split("\\s+")) {
                if (tu.isEmpty() || tu.matches("[0-9]+")) continue;
                dem.put(tu, dem.getOrDefault(tu, 0) + 1);
            }
        }
        sc.close();

        ArrayList<String> ds = new ArrayList<>();
        for (String tu : dem.keySet()) {
            if (dem.get(tu) >= k) ds.add(tu);
        }
        // so lan giam dan, bang nhau thi theo thu tu tu dien
        ds.sort((a, b) -> {
            int x = dem.get(a), y = dem.get(b);
            if (x != y) return y - x;
            return a.compareTo(b);
        });

        if (ds.isEmpty()) System.out.println("KHONG CO");
        for (String tu : ds) {
            System.out.println(tu + " " + dem.get(tu));
        }
    }
}
