package J06004;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class SinhVien06004 {
    private String maSinhVien;
    private String hoTen;
    private String soDienThoai;
    private int nhom;

    public SinhVien06004(String maSinhVien, String hoTen, String soDienThoai, int nhom) {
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
        List<SinhVien06004> dsSinhVien = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String sdt = sc.nextLine().trim();
            int nhom = Integer.parseInt(sc.nextLine().trim());
            dsSinhVien.add(new SinhVien06004(ma, ten, sdt, nhom));
        }
        String[] baiTap = new String[m + 1];
        for (int i = 1; i <= m; i++) {
            baiTap[i] = sc.nextLine().trim();
        }
        dsSinhVien.sort(Comparator.comparing(SinhVien06004::getMaSinhVien));
        for (SinhVien06004 sv : dsSinhVien) {
            System.out.println(sv.getMaSinhVien() + " " + sv.getHoTen() + " " + sv.getSoDienThoai() + " " + sv.getNhom() + " " + baiTap[sv.getNhom()]);
        }
    }
}
