import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

// Lop cha: phan chung cua moi nhan vien
abstract class NhanVien {
    protected String ma;
    protected String ten;
    protected String phong;
    protected long luongCoBan;
    protected int ngayCong;

    public NhanVien(String ma, String ten, String phong, long luongCoBan, int ngayCong) {
        this.ma = ma;
        this.ten = ten;
        this.phong = phong;
        this.luongCoBan = luongCoBan;
        this.ngayCong = ngayCong;
    }

    // Moi lop con tra ve 1 dong trong bang he so
    public abstract int[] getBangHeSo();

    public int getHeSo() {
        int nam = Integer.parseInt(ma.substring(1, 3));
        int[] bang = getBangHeSo();
        if (nam <= 3) return bang[0];
        if (nam <= 8) return bang[1];
        if (nam <= 15) return bang[2];
        return bang[3];
    }

    public long getLuongThang() {
        return luongCoBan * ngayCong * getHeSo() * 1000;
    }

    // Muc thuong mac dinh (nhom C, D), nhom khac thi ghi de
    public long getMucThuong() {
        return 500000;
    }

    public long getThuong() {
        if (ngayCong >= 25) return getMucThuong();
        return 0;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + phong + " " + getLuongThang() + " " + getThuong();
    }
}

class NhanVienA extends NhanVien {
    public NhanVienA(String ma, String ten, String phong, long luongCoBan, int ngayCong) {
        super(ma, ten, phong, luongCoBan, ngayCong);
    }

    @Override
    public int[] getBangHeSo() {
        return new int[]{10, 12, 14, 20};
    }

    @Override
    public long getMucThuong() {
        return 1000000;
    }
}

class NhanVienB extends NhanVien {
    public NhanVienB(String ma, String ten, String phong, long luongCoBan, int ngayCong) {
        super(ma, ten, phong, luongCoBan, ngayCong);
    }

    @Override
    public int[] getBangHeSo() {
        return new int[]{10, 11, 13, 16};
    }

    @Override
    public long getMucThuong() {
        return 1000000;
    }
}

class NhanVienC extends NhanVien {
    public NhanVienC(String ma, String ten, String phong, long luongCoBan, int ngayCong) {
        super(ma, ten, phong, luongCoBan, ngayCong);
    }

    @Override
    public int[] getBangHeSo() {
        return new int[]{9, 10, 12, 14};
    }
}

class NhanVienD extends NhanVien {
    public NhanVienD(String ma, String ten, String phong, long luongCoBan, int ngayCong) {
        super(ma, ten, phong, luongCoBan, ngayCong);
    }

    @Override
    public int[] getBangHeSo() {
        return new int[]{8, 9, 11, 13};
    }
}

// Thoi vu: he so luon la 7, khong co thuong
class NhanVienE extends NhanVien {
    public NhanVienE(String ma, String ten, String phong, long luongCoBan, int ngayCong) {
        super(ma, ten, phong, luongCoBan, ngayCong);
    }

    @Override
    public int[] getBangHeSo() {
        return new int[]{7, 7, 7, 7};
    }

    @Override
    public long getMucThuong() {
        return 0;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = Integer.parseInt(sc.nextLine().trim());
        HashMap<String, String> mp = new HashMap<>(); // ma phong -> ten phong
        for (int i = 0; i < m; i++) {
            String s = sc.nextLine().trim();
            mp.put(s.substring(0, 2), s.substring(2).trim());
        }

        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<NhanVien> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long luong = Long.parseLong(sc.nextLine().trim());
            int ngay = Integer.parseInt(sc.nextLine().trim());
            String phong = mp.get(ma.substring(3));

            if (ma.startsWith("A")) ds.add(new NhanVienA(ma, ten, phong, luong, ngay));
            else if (ma.startsWith("B")) ds.add(new NhanVienB(ma, ten, phong, luong, ngay));
            else if (ma.startsWith("C")) ds.add(new NhanVienC(ma, ten, phong, luong, ngay));
            else if (ma.startsWith("D")) ds.add(new NhanVienD(ma, ten, phong, luong, ngay));
            else ds.add(new NhanVienE(ma, ten, phong, luong, ngay));
        }

        long tong = 0;
        for (NhanVien nv : ds) {
            System.out.println(nv);
            tong += nv.getLuongThang() + nv.getThuong();
        }
        System.out.println("Tong chi: " + tong);
    }
}
