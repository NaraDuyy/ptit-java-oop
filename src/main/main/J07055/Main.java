package J07055;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("BANGDIEM.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        List<SinhVien> danhSach = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String hoTen = sc.nextLine().trim();
            int luyenTap = Integer.parseInt(sc.nextLine().trim());
            int thucHanh = Integer.parseInt(sc.nextLine().trim());
            int thi = Integer.parseInt(sc.nextLine().trim());
            danhSach.add(new SinhVien(String.format("SV%02d", i), hoTen, luyenTap, thucHanh, thi));
        }
        sc.close();
        danhSach.sort((a, b) -> Integer.compare(b.getTongKet(), a.getTongKet()));
        for (SinhVien sv : danhSach) {
            System.out.println(sv.getMsv() + " " + sv.getHoTen() + " " + sv.getDiemTongKet() + " " + sv.getXepLoai());
        }
    }
}

class SinhVien {
    private final String msv;
    private final String hoTen;
    private final int luyenTap;
    private final int thucHanh;
    private final int thi;

    public SinhVien(String msv, String hoTen, int luyenTap, int thucHanh, int thi) {
        this.msv = msv;
        this.hoTen = chuanHoa(hoTen);
        this.luyenTap = luyenTap;
        this.thucHanh = thucHanh;
        this.thi = thi;
    }

    private static String chuanHoa(String s) {
        String[] tu = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String t : tu) {
            String chu = t.toLowerCase();
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(Character.toUpperCase(chu.charAt(0))).append(chu.substring(1));
        }
        return sb.toString();
    }

    public String getMsv() {
        return msv;
    }

    public String getHoTen() {
        return hoTen;
    }

    public int getTongKet() {
        return 25 * luyenTap + 35 * thucHanh + 40 * thi;
    }

    public String getDiemTongKet() {
        return String.format("%d.%02d", getTongKet() / 100, getTongKet() % 100);
    }

    public String getXepLoai() {
        int t = getTongKet();
        if (t >= 800) {
            return "GIOI";
        }
        if (t >= 650) {
            return "KHA";
        }
        if (t >= 500) {
            return "TRUNG BINH";
        }
        return "KEM";
    }

    @Override
    public String toString() {
        return msv + " " + hoTen + " " + getDiemTongKet() + " " + getXepLoai();
    }
}
