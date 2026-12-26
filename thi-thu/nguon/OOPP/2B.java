import java.io.*;
import java.util.*;

public class Main {
    static String taoEmail(String s) {
        String[] a = s.trim().toLowerCase().split("\\s+");
        String kq = a[a.length - 1];
        for (int i = 0; i < a.length - 1; i++) kq += a[i].charAt(0);
        return kq;
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DANHSACH.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        HashMap<String, Integer> dem = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String e = taoEmail(sc.nextLine());
            dem.put(e, dem.getOrDefault(e, 0) + 1);
            if (dem.get(e) > 1) e = e + dem.get(e);
            System.out.println(e + "@ptit.edu.vn");
        }
    }
}
