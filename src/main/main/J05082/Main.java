package J05082;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class KhachHang05082 {
    private String ma;
    private String ten;
    private String gioiTinh;
    private LocalDate ngaySinh;
    private String diaChi;

    public KhachHang05082(String ma, String ten, String gioiTinh, LocalDate ngaySinh, String diaChi) {
        this.ma = ma;
        this.ten = ten;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
    }

    public LocalDate getNgaySinh() {
        return ngaySinh;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s %02d/%02d/%d", ma, ten, gioiTinh, diaChi,
                ngaySinh.getDayOfMonth(), ngaySinh.getMonthValue(), ngaySinh.getYear());
    }
}

public class Main {
    private static String dong(Scanner sc) {
        String s;
        do {
            s = sc.nextLine().trim();
        } while (s.isEmpty());
        return s;
    }

    private static String chuanHoaTen(String s) {
        String[] tu = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String t : tu) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(t.substring(0, 1).toUpperCase()).append(t.substring(1).toLowerCase());
        }
        return sb.toString();
    }

    private static LocalDate chuanHoaNgay(String s) {
        String[] p = s.trim().split("/");
        return LocalDate.of(Integer.parseInt(p[2].trim()), Integer.parseInt(p[1].trim()), Integer.parseInt(p[0].trim()));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(dong(sc));
        List<KhachHang05082> danhSach = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ma = String.format("KH%03d", i);
            String ten = chuanHoaTen(dong(sc));
            String gioiTinh = dong(sc);
            LocalDate ngaySinh = chuanHoaNgay(dong(sc));
            String diaChi = dong(sc);
            danhSach.add(new KhachHang05082(ma, ten, gioiTinh, ngaySinh, diaChi));
        }
        danhSach.sort(Comparator.comparing(KhachHang05082::getNgaySinh));
        for (KhachHang05082 kh : danhSach) {
            System.out.println(kh);
        }
    }
}
