import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

class KhachHang {
    private String ma, ten, gioiTinh, ngaySinh, diaChi;

    public KhachHang(String ma, String ten, String gioiTinh, String ngaySinh, String diaChi) {
        this.ma = ma;
        this.ten = ten;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
    }

    public String getTen() {
        return ten;
    }

    public String getDiaChi() {
        return diaChi;
    }
}

class MatHang {
    private String ma, ten, donVi;
    private long giaMua, giaBan;
    private int tonKho;

    public MatHang(String ma, String ten, String donVi, long giaMua, long giaBan, int tonKho) {
        this.ma = ma;
        this.ten = ten;
        this.donVi = donVi;
        this.giaMua = giaMua;
        this.giaBan = giaBan;
        this.tonKho = tonKho;
    }

    // Du hang thi tru kho va tra ve true, khong du thi tra ve false
    public boolean ban(int soLuong) {
        if (soLuong > tonKho) return false;
        tonKho -= soLuong;
        return true;
    }

    public String getTen() {
        return ten;
    }

    public String getDonVi() {
        return donVi;
    }

    public long getGiaBan() {
        return giaBan;
    }
}

class HoaDon {
    private String ma;
    private KhachHang kh;
    private MatHang mh;
    private int soLuong;

    public HoaDon(String ma, KhachHang kh, MatHang mh, int soLuong) {
        this.ma = ma;
        this.kh = kh;
        this.mh = mh;
        this.soLuong = soLuong;
    }

    public long getThanhTien() {
        return soLuong * mh.getGiaBan();
    }

    @Override
    public String toString() {
        return ma + " " + kh.getTen() + " " + kh.getDiaChi() + " " + mh.getTen() + " " + mh.getDonVi()
                + " " + mh.getGiaBan() + " " + soLuong + " " + getThanhTien();
    }
}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        HashMap<String, KhachHang> dsKH = new HashMap<>();
        Scanner sc = new Scanner(new File("KH.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= n; i++) {
            String ma = String.format("KH%03d", i);
            String ten = sc.nextLine().trim();
            String gioiTinh = sc.nextLine().trim();
            String ngaySinh = sc.nextLine().trim();
            String diaChi = sc.nextLine().trim();
            dsKH.put(ma, new KhachHang(ma, ten, gioiTinh, ngaySinh, diaChi));
        }

        HashMap<String, MatHang> dsMH = new HashMap<>();
        sc = new Scanner(new File("MH.in"));
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= m; i++) {
            String ma = String.format("MH%03d", i);
            String ten = sc.nextLine().trim();
            String donVi = sc.nextLine().trim();
            long giaMua = Long.parseLong(sc.nextLine().trim());
            long giaBan = Long.parseLong(sc.nextLine().trim());
            int tonKho = Integer.parseInt(sc.nextLine().trim());
            dsMH.put(ma, new MatHang(ma, ten, donVi, giaMua, giaBan, tonKho));
        }

        sc = new Scanner(new File("HD.in"));
        int k = Integer.parseInt(sc.nextLine().trim());
        long tong = 0;
        for (int i = 1; i <= k; i++) {
            String ma = String.format("HD%03d", i);
            String[] a = sc.nextLine().trim().split("\\s+");
            KhachHang kh = dsKH.get(a[0]);
            MatHang mh = dsMH.get(a[1]);
            int soLuong = Integer.parseInt(a[2]);
            if (mh.ban(soLuong)) {
                HoaDon hd = new HoaDon(ma, kh, mh, soLuong);
                System.out.println(hd);
                tong += hd.getThanhTien();
            } else {
                System.out.println(ma + " Khong du hang");
            }
        }
        System.out.println("Tong doanh thu: " + tong);
    }
}
