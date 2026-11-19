package J05037;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class MatHang05037 {
    private String maHang;
    private String tenHang;
    private String donVi;
    private long phiVanChuyen;
    private long thanhTien;
    private long giaBanLe;

    public MatHang05037(String maHang, String tenHang, String donVi, long phiVanChuyen, long thanhTien, long giaBanLe) {
        this.maHang = maHang;
        this.tenHang = tenHang;
        this.donVi = donVi;
        this.phiVanChuyen = phiVanChuyen;
        this.thanhTien = thanhTien;
        this.giaBanLe = giaBanLe;
    }

    public String getMaHang() {
        return maHang;
    }

    public String getTenHang() {
        return tenHang;
    }

    public String getDonVi() {
        return donVi;
    }

    public long getPhiVanChuyen() {
        return phiVanChuyen;
    }

    public long getThanhTien() {
        return thanhTien;
    }

    public long getGiaBanLe() {
        return giaBanLe;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %d %d %d", maHang, tenHang, donVi, phiVanChuyen, thanhTien, giaBanLe);
    }
}

public class Main {
    private static String docDong(Scanner sc) {
        String s;
        do {
            s = sc.nextLine().trim();
        } while (s.isEmpty());
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(docDong(sc));
        List<MatHang05037> danhSach = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String tenHang = docDong(sc);
            String donVi = docDong(sc);
            long donGia = Long.parseLong(docDong(sc));
            long soLuong = Long.parseLong(docDong(sc));
            long tienHang = donGia * soLuong;
            long phi = (tienHang * 5 + 50) / 100;
            long thanhTien = tienHang + phi;
            long num = thanhTien * 102;
            long den = 10000L * soLuong;
            long giaBanLe = ((num + den - 1) / den) * 100;
            String maHang = String.format("MH%02d", i + 1);
            danhSach.add(new MatHang05037(maHang, tenHang, donVi, phi, thanhTien, giaBanLe));
        }
        danhSach.sort(Comparator.comparingLong(MatHang05037::getGiaBanLe).reversed());
        for (MatHang05037 mh : danhSach) {
            System.out.println(mh);
        }
    }
}
