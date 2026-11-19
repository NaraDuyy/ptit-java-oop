package J06003;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class SinhVien06003 {
    private String maSinhVien;
    private String hoTen;
    private String soDienThoai;
    private int nhom;

    public SinhVien06003(String maSinhVien, String hoTen, String soDienThoai, int nhom) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
        this.nhom = nhom;
    }

    public String getMaSinhVien() {
        return maSinhVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public int getNhom() {
        return nhom;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] dau = sc.nextLine().trim().split("\\s+");
        int n = Integer.parseInt(dau[0]);
        int m = Integer.parseInt(dau[1]);
        List<SinhVien06003> dsSinhVien = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String sdt = sc.nextLine().trim();
            int nhom = Integer.parseInt(sc.nextLine().trim());
            dsSinhVien.add(new SinhVien06003(ma, ten, sdt, nhom));
        }
        String[] baiTap = new String[m + 1];
        for (int i = 1; i <= m; i++) {
            baiTap[i] = sc.nextLine().trim();
        }
        int q = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < q; i++) {
            int nhom = Integer.parseInt(sc.nextLine().trim());
            System.out.println("DANH SACH NHOM " + nhom + ":");
            for (SinhVien06003 sv : dsSinhVien) {
                if (sv.getNhom() == nhom) {
                    System.out.println(sv.getMaSinhVien() + " " + sv.getHoTen() + " " + sv.getSoDienThoai());
                }
            }
            System.out.println();
            System.out.println("Bai tap dang ky: " + baiTap[nhom]);
        }
    }
}
