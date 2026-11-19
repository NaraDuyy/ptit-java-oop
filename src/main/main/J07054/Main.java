package J07054;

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
            int mon1 = Integer.parseInt(sc.nextLine().trim());
            int mon2 = Integer.parseInt(sc.nextLine().trim());
            int mon3 = Integer.parseInt(sc.nextLine().trim());
            danhSach.add(new SinhVien(String.format("SV%02d", i), hoTen, mon1, mon2, mon3));
        }
        sc.close();
        danhSach.sort((a, b) -> Integer.compare(b.getTongDiem(), a.getTongDiem()));
        int hang = 0;
        int tongTruoc = -1;
        for (int i = 0; i < danhSach.size(); i++) {
            SinhVien sv = danhSach.get(i);
            if (i == 0 || sv.getTongDiem() != tongTruoc) {
                hang = i + 1;
            }
            tongTruoc = sv.getTongDiem();
            System.out.println(sv.getMsv() + " " + sv.getHoTen() + " " + sv.getDiemTrungBinh() + " " + hang);
        }
    }
}

class SinhVien {
    private final String msv;
    private final String hoTen;
    private final int mon1;
    private final int mon2;
    private final int mon3;

    public SinhVien(String msv, String hoTen, int mon1, int mon2, int mon3) {
        this.msv = msv;
        this.hoTen = chuanHoa(hoTen);
        this.mon1 = mon1;
        this.mon2 = mon2;
        this.mon3 = mon3;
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

    public int getTongDiem() {
        return 3 * mon1 + 3 * mon2 + 2 * mon3;
    }

    public String getDiemTrungBinh() {
        return String.format("%.2f", getTongDiem() / 8.0);
    }

    @Override
    public String toString() {
        return msv + " " + hoTen + " " + getDiemTrungBinh();
    }
}
