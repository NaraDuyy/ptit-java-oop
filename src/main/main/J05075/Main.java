package J05075;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class SinhVien05075 {
    private String ma;
    private String ten;
    private String lop;

    SinhVien05075(String ma, String ten, String lop) {
        this.ma = ma;
        this.ten = ten;
        this.lop = lop;
    }

    String getMa() {
        return ma;
    }

    String getTen() {
        return ten;
    }

    String getLop() {
        return lop;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        SinhVien05075[] ds = new SinhVien05075[n];
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            ds[i] = new SinhVien05075(ma, ten, lop);
        }
        Map<String, Integer> diem = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.next();
            String diemDanh = sc.next();
            int d = 10;
            for (char c : diemDanh.toCharArray()) {
                if (c == 'v') {
                    d -= 2;
                } else if (c == 'm') {
                    d -= 1;
                }
            }
            diem.put(ma, Math.max(d, 0));
        }
        String lopCanKe = sc.next();
        for (SinhVien05075 sv : ds) {
            if (!sv.getLop().equals(lopCanKe)) {
                continue;
            }
            int d = diem.get(sv.getMa());
            String ghiChu = "";
            if (d == 0) {
                ghiChu = " KDDK";
            }
            System.out.println(sv.getMa() + " " + sv.getTen() + " " + sv.getLop() + " " + d + ghiChu);
        }
    }
}
