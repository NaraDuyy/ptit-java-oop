package J04012;
import java.util.Scanner;

class NhanVien12 {
    private String ma;
    private String ten;
    private long luongCoBan;
    private int ngayCong;
    private String chucVu;

    public NhanVien12(String ma, String ten, long luongCoBan, int ngayCong, String chucVu) {
        this.ma = ma;
        this.ten = ten;
        this.luongCoBan = luongCoBan;
        this.ngayCong = ngayCong;
        this.chucVu = chucVu;
    }

    public long getLuongThang() {
        return luongCoBan * ngayCong;
    }

    public long getThuong() {
        long luongThang = getLuongThang();
        if (ngayCong >= 25) {
            return luongThang * 20 / 100;
        }
        if (ngayCong >= 22) {
            return luongThang * 10 / 100;
        }
        return 0;
    }

    public long getPhuCap() {
        switch (chucVu.toUpperCase()) {
            case "GD":
                return 250000;
            case "PGD":
                return 200000;
            case "TP":
                return 180000;
            case "NV":
                return 150000;
            default:
                return 0;
        }
    }

    public long getThuNhap() {
        return getLuongThang() + getThuong() + getPhuCap();
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + getLuongThang() + " " + getThuong() + " " + getPhuCap() + " " + getThuNhap();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ten = sc.nextLine().trim();
        long luongCoBan = Long.parseLong(sc.nextLine().trim());
        int ngayCong = Integer.parseInt(sc.nextLine().trim());
        String chucVu = sc.nextLine().trim();
        NhanVien12 nv = new NhanVien12("NV01", ten, luongCoBan, ngayCong, chucVu);
        System.out.println(nv);
    }
}
