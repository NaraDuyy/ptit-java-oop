package J05007;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

class NhanVien05007 {
    private static int dem = 0;
    private String maNV;
    private String hoTen;
    private String gioiTinh;
    private String ngaySinh;
    private String diaChi;
    private String maSoThue;
    private String ngayKy;

    public NhanVien05007() {
        this.maNV = "";
        this.hoTen = "";
        this.gioiTinh = "";
        this.ngaySinh = "";
        this.diaChi = "";
        this.maSoThue = "";
        this.ngayKy = "";
    }

    public static int taoMa() {
        dem++;
        return dem;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getMaSoThue() {
        return maSoThue;
    }

    public void setMaSoThue(String maSoThue) {
        this.maSoThue = maSoThue;
    }

    public String getNgayKy() {
        return ngayKy;
    }

    public void setNgayKy(String ngayKy) {
        this.ngayKy = ngayKy;
    }

    public int getKhoaNgaySinh() {
        String[] temp = ngaySinh.split("/");
        return Integer.parseInt(temp[2].trim()) * 10000 + Integer.parseInt(temp[1].trim()) * 100 + Integer.parseInt(temp[0].trim());
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s %s %s %s", maNV, hoTen, gioiTinh, ngaySinh, diaChi, maSoThue, ngayKy);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<NhanVien05007> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            NhanVien05007 nv = new NhanVien05007();
            nv.setMaNV(String.format("%05d", NhanVien05007.taoMa()));
            nv.setHoTen(sc.nextLine().trim());
            nv.setGioiTinh(sc.nextLine().trim());
            nv.setNgaySinh(sc.nextLine().trim());
            nv.setDiaChi(sc.nextLine().trim());
            nv.setMaSoThue(sc.nextLine().trim());
            nv.setNgayKy(sc.nextLine().trim());
            ds.add(nv);
        }
        ds.sort(Comparator.comparingInt(NhanVien05007::getKhoaNgaySinh));
        for (NhanVien05007 nv : ds) {
            System.out.println(nv);
        }
    }
}
