package J07071;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DANHSACH.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        List<HoTen> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ds.add(new HoTen(sc.nextLine().trim()));
        }
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < m; i++) {
            String vietTat = sc.nextLine().trim();
            List<HoTen> ketQua = new ArrayList<>();
            for (HoTen ht : ds) {
                if (ht.khop(vietTat)) {
                    ketQua.add(ht);
                }
            }
            ketQua.sort(Comparator.comparing(HoTen::getTen).thenComparing(HoTen::getHoTen));
            for (HoTen ht : ketQua) {
                System.out.println(ht.getHoTen());
            }
        }
        sc.close();
    }
}

class HoTen {
    private String hoTen;
    private String[] tu;

    public HoTen(String hoTen) {
        this.hoTen = hoTen;
        this.tu = hoTen.trim().split("\\s+");
    }

    public String getHoTen() {
        return hoTen;
    }

    public String getTen() {
        return tu[tu.length - 1];
    }

    public boolean khop(String vietTat) {
        String[] phan = vietTat.trim().split("\\.");
        if (phan.length != tu.length) {
            return false;
        }
        for (int i = 0; i < tu.length; i++) {
            String p = phan[i];
            if (p.isEmpty()) {
                return false;
            }
            if (p.equals("*")) {
                continue;
            }
            if (Character.toUpperCase(p.charAt(0)) != Character.toUpperCase(tu[i].charAt(0))) {
                return false;
            }
        }
        return true;
    }
}
