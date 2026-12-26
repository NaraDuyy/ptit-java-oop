import java.util.Scanner;

class NhanVien {
    private String ma, ten, gioiTinh, ngaySinh, diaChi, maSoThue, ngayKy;

    public NhanVien(String ten, String gioiTinh, String ngaySinh, String diaChi, String maSoThue, String ngayKy) {
        this.ma = "00001";
        this.ten = ten;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = chuanHoaNgay(ngaySinh);
        this.diaChi = diaChi;
        this.maSoThue = maSoThue;
        this.ngayKy = chuanHoaNgay(ngayKy);
    }

    private static String chuanHoaNgay(String s) {
        String[] a = s.trim().split("/");
        return String.format("%02d/%02d/%s", Integer.parseInt(a[0]), Integer.parseInt(a[1]), a[2]);
    }

    public int getTuoiKhiKy() {
        String[] a = ngaySinh.split("/");
        String[] b = ngayKy.split("/");
        int tuoi = Integer.parseInt(b[2]) - Integer.parseInt(a[2]);
        // ghep thang + ngay (vd "1122") roi so sanh xau
        String sinhNhat = a[1] + a[0];
        String lucKy = b[1] + b[0];
        if (lucKy.compareTo(sinhNhat) < 0) tuoi--; // chua den sinh nhat
        return tuoi;
    }

    public String kiemTra() {
        if (!maSoThue.matches("[0-9]{10}")) return "MA SO THUE SAI";
        if (getTuoiKhiKy() < 18) return "CHUA DU TUOI";
        return "HOP LE";
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + gioiTinh + " " + ngaySinh + " " + diaChi + " " + maSoThue + " " + ngayKy;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ten = sc.nextLine().trim();
        String gioiTinh = sc.nextLine().trim();
        String ngaySinh = sc.nextLine().trim();
        String diaChi = sc.nextLine().trim();
        String maSoThue = sc.nextLine().trim();
        String ngayKy = sc.nextLine().trim();
        NhanVien nv = new NhanVien(ten, gioiTinh, ngaySinh, diaChi, maSoThue, ngayKy);
        System.out.println(nv);
        System.out.println("Tuoi khi ky: " + nv.getTuoiKhiKy());
        System.out.println(nv.kiemTra());
    }
}
