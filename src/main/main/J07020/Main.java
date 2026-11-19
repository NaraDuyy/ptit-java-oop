package J07020;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        List<String> dongKH = docDong("KH.in");
        Map<String, KhachHang> dsKH = new HashMap<>();
        int soKH = Integer.parseInt(dongKH.get(0));
        for (int i = 1; i <= soKH; i++) {
            int pos = 1 + (i - 1) * 4;
            KhachHang kh = new KhachHang(String.format("KH%03d", i), dongKH.get(pos), dongKH.get(pos + 1), dongKH.get(pos + 2), dongKH.get(pos + 3));
            dsKH.put(kh.getMa(), kh);
        }
        List<String> dongMH = docDong("MH.in");
        Map<String, MatHang> dsMH = new HashMap<>();
        int soMH = Integer.parseInt(dongMH.get(0));
        for (int i = 1; i <= soMH; i++) {
            int pos = 1 + (i - 1) * 4;
            MatHang mh = new MatHang(String.format("MH%03d", i), dongMH.get(pos), dongMH.get(pos + 1), Long.parseLong(dongMH.get(pos + 2)), Long.parseLong(dongMH.get(pos + 3)));
            dsMH.put(mh.getMa(), mh);
        }
        List<String> dongHD = docDong("HD.in");
        int soHD = Integer.parseInt(dongHD.get(0));
        for (int i = 1; i <= soHD; i++) {
            String[] a = dongHD.get(i).split("\\s+");
            HoaDon hd = new HoaDon(String.format("HD%03d", i), dsKH.get(a[0]), dsMH.get(a[1]), Integer.parseInt(a[2]));
            System.out.println(hd);
        }
    }

    static List<String> docDong(String ten) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ten));
        List<String> ds = new ArrayList<>();
        while (sc.hasNextLine()) {
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) {
                ds.add(s);
            }
        }
        sc.close();
        return ds;
    }
}

class KhachHang {
    private final String ma;
    private final String ten;
    private final String gioiTinh;
    private final String ngaySinh;
    private final String diaChi;

    public KhachHang(String ma, String ten, String gioiTinh, String ngaySinh, String diaChi) {
        this.ma = ma;
        this.ten = ten;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public String getDiaChi() {
        return diaChi;
    }
}

class MatHang {
    private final String ma;
    private final String ten;
    private final String donVi;
    private final long giaMua;
    private final long giaBan;

    public MatHang(String ma, String ten, String donVi, long giaMua, long giaBan) {
        this.ma = ma;
        this.ten = ten;
        this.donVi = donVi;
        this.giaMua = giaMua;
        this.giaBan = giaBan;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public String getDonVi() {
        return donVi;
    }

    public long getGiaMua() {
        return giaMua;
    }

    public long getGiaBan() {
        return giaBan;
    }
}

class HoaDon {
    private final String ma;
    private final KhachHang khachHang;
    private final MatHang matHang;
    private final int soLuong;

    public HoaDon(String ma, KhachHang khachHang, MatHang matHang, int soLuong) {
        this.ma = ma;
        this.khachHang = khachHang;
        this.matHang = matHang;
        this.soLuong = soLuong;
    }

    public long thanhTien() {
        return matHang.getGiaBan() * soLuong;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s %s %d %d %d %d", ma, khachHang.getTen(), khachHang.getDiaChi(), matHang.getTen(), matHang.getDonVi(), matHang.getGiaMua(), matHang.getGiaBan(), soLuong, thanhTien());
    }
}
