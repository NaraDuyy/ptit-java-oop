package J07046;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("KHACH.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<KhachHang> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine().trim();
            String maPhong = sc.nextLine().trim();
            String ngayDen = sc.nextLine().trim();
            String ngayDi = sc.nextLine().trim();
            ds.add(new KhachHang(i, ten, maPhong, ngayDen, ngayDi));
        }
        sc.close();
        ds.sort((a, b) -> Long.compare(b.getSoNgay(), a.getSoNgay()));
        for (KhachHang kh : ds) {
            System.out.println(kh);
        }
    }
}

class KhachHang {
    private static final DateTimeFormatter DINH_DANG = DateTimeFormatter.ofPattern("d/M/yyyy");
    private String ma;
    private String ten;
    private String maPhong;
    private long soNgay;

    public KhachHang(int stt, String ten, String maPhong, String ngayDen, String ngayDi) {
        this.ma = String.format("KH%02d", stt);
        this.ten = ten;
        this.maPhong = maPhong;
        LocalDate den = LocalDate.parse(ngayDen, DINH_DANG);
        LocalDate di = LocalDate.parse(ngayDi, DINH_DANG);
        this.soNgay = ChronoUnit.DAYS.between(den, di);
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getMaPhong() {
        return maPhong;
    }

    public void setMaPhong(String maPhong) {
        this.maPhong = maPhong;
    }

    public long getSoNgay() {
        return soNgay;
    }

    public void setSoNgay(long soNgay) {
        this.soNgay = soNgay;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + maPhong + " " + soNgay;
    }
}
