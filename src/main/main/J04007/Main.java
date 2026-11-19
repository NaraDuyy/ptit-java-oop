package J04007;

import java.util.Scanner;

class NhanVien04007 {
    private String ma;
    private String hoTen;
    private String gioiTinh;
    private String ngaySinh;
    private String diaChi;
    private String maSoThue;
    private String ngayKyHopDong;

    public NhanVien04007(String hoTen, String gioiTinh, String ngaySinh, String diaChi, String maSoThue, String ngayKyHopDong) {
        this.ma = "00001";
        this.hoTen = hoTen;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
        this.maSoThue = maSoThue;
        this.ngayKyHopDong = ngayKyHopDong;
    }

    public String getMa() {
        return ma;
    }

    public String getHoTen() {
        return hoTen;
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

    public String getMaSoThue() {
        return maSoThue;
    }

    public String getNgayKyHopDong() {
        return ngayKyHopDong;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s %s %s %s", ma, hoTen, gioiTinh, ngaySinh, diaChi, maSoThue, ngayKyHopDong);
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
        String hoTen = docDong(sc);
        String gioiTinh = docDong(sc);
        String ngaySinh = docDong(sc);
        String diaChi = docDong(sc);
        String maSoThue = docDong(sc);
        String ngayKyHopDong = docDong(sc);
        NhanVien04007 nv = new NhanVien04007(hoTen, gioiTinh, ngaySinh, diaChi, maSoThue, ngayKyHopDong);
        System.out.println(nv);
    }
}
