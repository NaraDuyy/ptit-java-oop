package J07051;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final long[] DON_GIA_THEO_TANG = {0, 25, 34, 50, 80};

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        List<KhachHang> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ten = chuanHoaTen(sc.nextLine());
            String soPhong = sc.nextLine().trim();
            LocalDate nhan = parseNgay(sc.nextLine().trim());
            LocalDate tra = parseNgay(sc.nextLine().trim());
            long dichVu = Long.parseLong(sc.nextLine().trim());
            long soNgay = ChronoUnit.DAYS.between(nhan, tra) + 1;
            long tang = soPhong.charAt(0) - '0';
            long thanhTien = soNgay * DON_GIA_THEO_TANG[(int) tang] + dichVu;
            ds.add(new KhachHang(String.format("KH%02d", i), ten, soPhong, soNgay, thanhTien));
        }
        ds.sort((a, b) -> Long.compare(b.getThanhTien(), a.getThanhTien()));
        for (KhachHang kh : ds) {
            System.out.println(kh);
        }
        sc.close();
    }

    static String chuanHoaTen(String s) {
        String[] tu = s.trim().toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String t : tu) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(Character.toUpperCase(t.charAt(0))).append(t.substring(1));
        }
        return sb.toString();
    }

    static LocalDate parseNgay(String s) {
        String[] p = s.split("/");
        return LocalDate.of(Integer.parseInt(p[2]), Integer.parseInt(p[1]), Integer.parseInt(p[0]));
    }
}

class KhachHang {
    private String ma;
    private String ten;
    private String soPhong;
    private long soNgay;
    private long thanhTien;

    public KhachHang(String ma, String ten, String soPhong, long soNgay, long thanhTien) {
        this.ma = ma;
        this.ten = ten;
        this.soPhong = soPhong;
        this.soNgay = soNgay;
        this.thanhTien = thanhTien;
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

    public String getSoPhong() {
        return soPhong;
    }

    public void setSoPhong(String soPhong) {
        this.soPhong = soPhong;
    }

    public long getSoNgay() {
        return soNgay;
    }

    public void setSoNgay(long soNgay) {
        this.soNgay = soNgay;
    }

    public long getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(long thanhTien) {
        this.thanhTien = thanhTien;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + soPhong + " " + soNgay + " " + thanhTien;
    }
}
