import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class LoaiPhong {
    private String kyHieu, ten;
    private double donGia, phi;
    private int soLuot = 0;
    private double doanhThu = 0;

    public LoaiPhong(String kyHieu, String ten, double donGia, double phi) {
        this.kyHieu = kyHieu;
        this.ten = ten;
        this.donGia = donGia;
        this.phi = phi;
    }

    public String getKyHieu() { return kyHieu; }
    public double getDonGia() { return donGia; }
    public double getPhi() { return phi; }

    // Moi khi co khach thi cong them 1 luot va so tien
    public void themKhach(double tien) {
        soLuot++;
        doanhThu += tien;
    }

    @Override
    public String toString() {
        return ten + " " + soLuot + " " + String.format("%.2f", doanhThu);
    }
}

class KhachHang {
    private String ma, ten, maPhong;
    private LocalDate den, di;
    private LoaiPhong loai;

    public KhachHang(String ma, String ten, String maPhong, LocalDate den, LocalDate di, LoaiPhong loai) {
        this.ma = ma;
        this.ten = ten;
        this.maPhong = maPhong;
        this.den = den;
        this.di = di;
        this.loai = loai;
    }

    public long getSoNgay() {
        long d = ChronoUnit.DAYS.between(den, di);
        if (d == 0) return 1;
        return d;
    }

    public double getTien() {
        double tien = getSoNgay() * loai.getDonGia();
        tien = tien + tien * loai.getPhi();
        if (getSoNgay() < 10) return tien;
        if (getSoNgay() < 20) return tien * 0.98;
        if (getSoNgay() < 30) return tien * 0.96;
        return tien * 0.94;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + maPhong + " " + getSoNgay() + " " + String.format("%.2f", getTien());
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        int m = Integer.parseInt(sc.nextLine().trim());
        ArrayList<LoaiPhong> dsLoai = new ArrayList<>();        // giu thu tu trong file
        HashMap<String, LoaiPhong> mp = new HashMap<>();        // tra cuu theo ky hieu
        for (int i = 0; i < m; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            LoaiPhong lp = new LoaiPhong(a[0], a[1], Double.parseDouble(a[2]), Double.parseDouble(a[3]));
            dsLoai.add(lp);
            mp.put(lp.getKyHieu(), lp);
        }

        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<KhachHang> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine().trim();
            String maPhong = sc.nextLine().trim();
            LocalDate den = LocalDate.parse(sc.nextLine().trim(), f);
            LocalDate di = LocalDate.parse(sc.nextLine().trim(), f);
            LoaiPhong lp = mp.get(maPhong.substring(2, 3));
            KhachHang kh = new KhachHang(String.format("KH%02d", i), ten, maPhong, den, di, lp);
            lp.themKhach(kh.getTien());
            ds.add(kh);
        }

        // sort giu nguyen thu tu khi bang nhau, nen ma khach hang van tang dan
        ds.sort(Comparator.comparing(KhachHang::getSoNgay).reversed());
        for (KhachHang kh : ds) System.out.println(kh);

        System.out.println("THONG KE");
        for (LoaiPhong lp : dsLoai) System.out.println(lp);
    }
}
