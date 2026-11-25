package J07057;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("THISINH.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        List<ThiSinh> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String hoTen = sc.nextLine().trim();
            double diemThi = Double.parseDouble(sc.nextLine().trim());
            String danToc = sc.nextLine().trim();
            int khuVuc = Integer.parseInt(sc.nextLine().trim());
            ds.add(new ThiSinh(i, hoTen, diemThi, danToc, khuVuc));
        }
        sc.close();
        ds.sort(Comparator.comparingDouble(ThiSinh::getTongDiem).reversed()
                .thenComparing(ThiSinh::getMa));
        for (ThiSinh ts : ds) {
            System.out.println(ts);
        }
    }
}

class ThiSinh {
    static final double DIEM_CHUAN = 20.5;
    private String ma;
    private String hoTen;
    private double diemThi;
    private String danToc;
    private int khuVuc;

    public ThiSinh(int stt, String hoTen, double diemThi, String danToc, int khuVuc) {
        this.ma = String.format("TS%02d", stt);
        this.hoTen = hoTen;
        this.diemThi = diemThi;
        this.danToc = danToc;
        this.khuVuc = khuVuc;
    }

    public String getMa() {
        return ma;
    }

    public String getHoTen() {
        return hoTen;
    }

    public double getDiemThi() {
        return diemThi;
    }

    public String getDanToc() {
        return danToc;
    }

    public int getKhuVuc() {
        return khuVuc;
    }

    private double uuTienKhuVuc() {
        if (khuVuc == 1) {
            return 1.5;
        }
        if (khuVuc == 2) {
            return 1;
        }
        return 0;
    }

    private double uuTienDanToc() {
        if (danToc.equalsIgnoreCase("Kinh")) {
            return 0;
        }
        return 1.5;
    }

    public double getTongDiem() {
        return diemThi + uuTienKhuVuc() + uuTienDanToc();
    }

    private String chuanHoa(String s) {
        StringBuilder sb = new StringBuilder();
        for (String tu : s.trim().split("\\s+")) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(Character.toUpperCase(tu.charAt(0))).append(tu.substring(1).toLowerCase());
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        String trangThai;
        if (getTongDiem() + 1e-9 >= DIEM_CHUAN) {
            trangThai = "Do";
        } else {
            trangThai = "Truot";
        }
        return String.format(Locale.US, "%s %s %.1f %s", ma, chuanHoa(hoTen), getTongDiem(), trangThai);
    }
}
