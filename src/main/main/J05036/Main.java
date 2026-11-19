package J05036;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class MatHang05036 {
    private String maHang;
    private String tenHang;
    private String donVi;
    private long phiVanChuyen;
    private long thanhTien;
    private long giaBan;

    public MatHang05036(String maHang, String tenHang, String donVi, long phiVanChuyen, long thanhTien, long giaBan) {
        this.maHang = maHang;
        this.tenHang = tenHang;
        this.donVi = donVi;
        this.phiVanChuyen = phiVanChuyen;
        this.thanhTien = thanhTien;
        this.giaBan = giaBan;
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

    public long getGiaBan() {
        return giaBan;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %d %d %d", maHang, tenHang, donVi, phiVanChuyen, thanhTien, giaBan);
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
        List<MatHang05036> danhSach = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String tenHang = docDong(sc);
            String donVi = docDong(sc);
            long donGia = Long.parseLong(docDong(sc));
            long soLuong = Long.parseLong(docDong(sc));
            long tienHang = donGia * soLuong;
            long phi = (tienHang * 5 + 50) / 100;
            long thanhTien = tienHang + phi;
            long giaBan = (thanhTien * 102 + 50) / 100;
            String maHang = String.format("MH%02d", i + 1);
            danhSach.add(new MatHang05036(maHang, tenHang, donVi, phi, thanhTien, giaBan));
        }
        for (MatHang05036 mh : danhSach) {
            System.out.println(mh);
        }
    }
}
