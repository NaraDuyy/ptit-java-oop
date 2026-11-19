package J05016;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Scanner;

class KhachHang05016 {
    private static final long[] DON_GIA = {0, 25, 34, 50, 80};
    private static final DateTimeFormatter DINH_DANG = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private String ma;
    private String ten;
    private String soPhong;
    private long soNgay;
    private long thanhTien;

    public KhachHang05016(String ma, String ten, String soPhong, String ngayNhan, String ngayTra, long dichVu) {
        this.ma = ma;
        this.ten = ten;
        this.soPhong = soPhong;
        LocalDate nhan = LocalDate.parse(ngayNhan, DINH_DANG);
        LocalDate tra = LocalDate.parse(ngayTra, DINH_DANG);
        this.soNgay = ChronoUnit.DAYS.between(nhan, tra) + 1;
        int tang = soPhong.charAt(0) - '0';
        this.thanhTien = soNgay * DON_GIA[tang] + dichVu;
    }

    public long getThanhTien() {
        return thanhTien;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %d %d", ma, ten, soPhong, soNgay, thanhTien);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<KhachHang05016> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine().trim();
            String soPhong = sc.nextLine().trim();
            String ngayNhan = sc.nextLine().trim();
            String ngayTra = sc.nextLine().trim();
            long dichVu = Long.parseLong(sc.nextLine().trim());
            ds.add(new KhachHang05016(String.format("KH%02d", i), ten, soPhong, ngayNhan, ngayTra, dichVu));
        }
        ds.sort((a, b) -> Long.compare(b.getThanhTien(), a.getThanhTien()));
        for (KhachHang05016 kh : ds) {
            System.out.println(kh);
        }
    }
}
