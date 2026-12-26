import java.util.ArrayList;
import java.util.Scanner;

class NhanVien {
    private String ma, ten, gioiTinh, ngaySinh, diaChi, maSoThue, ngayKy;

    public NhanVien(int stt, String ten, String gioiTinh, String ngaySinh, String diaChi, String maSoThue, String ngayKy) {
        this.ma = String.format("%05d", stt);
        this.ten = chuanHoaTen(ten);
        this.gioiTinh = gioiTinh;
        this.ngaySinh = chuanHoaNgay(ngaySinh);
        this.diaChi = diaChi;
        this.maSoThue = maSoThue;
        this.ngayKy = chuanHoaNgay(ngayKy);
    }

    private static String chuanHoaTen(String s) {
        String[] tu = s.trim().toLowerCase().split("\\s+");
        String kq = "";
        for (String x : tu) {
            kq += Character.toUpperCase(x.charAt(0)) + x.substring(1) + " ";
        }
        return kq.trim();
    }

    private static String chuanHoaNgay(String s) {
        String[] a = s.trim().split("/");
        return String.format("%02d/%02d/%s", Integer.parseInt(a[0]), Integer.parseInt(a[1]), a[2]);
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

    // doi dd/mm/yyyy thanh yyyymmdd de so sanh nhu so nguyen
    public int getSoNgayKy() {
        String[] a = ngayKy.split("/");
        return Integer.parseInt(a[2] + a[1] + a[0]);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + gioiTinh + " " + ngaySinh + " " + diaChi + " " + maSoThue + " " + ngayKy;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<NhanVien> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine();
            String gioiTinh = sc.nextLine().trim();
            String ngaySinh = sc.nextLine();
            String diaChi = sc.nextLine().trim();
            String maSoThue = sc.nextLine().trim();
            String ngayKy = sc.nextLine();
            ds.add(new NhanVien(i, ten, gioiTinh, ngaySinh, diaChi, maSoThue, ngayKy));
        }

        int nam = 0, nu = 0;
        int min = Integer.MAX_VALUE;
        for (NhanVien nv : ds) {
            System.out.println(nv);
            if (nv.getGioiTinh().equals("Nam")) nam++;
            else nu++;
            min = Math.min(min, nv.getSoNgayKy());
        }
        System.out.println("Nam: " + nam + ", Nu: " + nu);
        System.out.println("Ky som nhat:");
        for (NhanVien nv : ds) {
            if (nv.getSoNgayKy() == min) System.out.println(nv.getMa() + " " + nv.getTen());
        }
    }
}
