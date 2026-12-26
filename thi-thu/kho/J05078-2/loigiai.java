import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

// Lop cha: phan chung cua moi nhan vien
abstract class NhanVien {
    protected String ma;
    protected String ten;
    protected long luongCoBan;
    protected int ngayCong;

    public NhanVien(String ma, String ten, long luongCoBan, int ngayCong) {
        this.ma = ma;
        this.ten = ten;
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

    public String getMa() {
        return ma;
    }

    public String getMaPhong() {
        return ma.substring(3);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + getLuongThang();
    }
}

class NhanVienA extends NhanVien {
    public NhanVienA(String ma, String ten, long luongCoBan, int ngayCong) {
        super(ma, ten, luongCoBan, ngayCong);
    }

    @Override
    public int[] getBangHeSo() {
        return new int[]{10, 12, 14, 20};
    }
}

class NhanVienB extends NhanVien {
    public NhanVienB(String ma, String ten, long luongCoBan, int ngayCong) {
        super(ma, ten, luongCoBan, ngayCong);
    }

    @Override
    public int[] getBangHeSo() {
        return new int[]{10, 11, 13, 16};
    }
}

class NhanVienC extends NhanVien {
    public NhanVienC(String ma, String ten, long luongCoBan, int ngayCong) {
        super(ma, ten, luongCoBan, ngayCong);
    }

    @Override
    public int[] getBangHeSo() {
        return new int[]{9, 10, 12, 14};
    }
}

class NhanVienD extends NhanVien {
    public NhanVienD(String ma, String ten, long luongCoBan, int ngayCong) {
        super(ma, ten, luongCoBan, ngayCong);
    }

    @Override
    public int[] getBangHeSo() {
        return new int[]{8, 9, 11, 13};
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

            if (ma.startsWith("A")) ds.add(new NhanVienA(ma, ten, luong, ngay));
            else if (ma.startsWith("B")) ds.add(new NhanVienB(ma, ten, luong, ngay));
            else if (ma.startsWith("C")) ds.add(new NhanVienC(ma, ten, luong, ngay));
            else ds.add(new NhanVienD(ma, ten, luong, ngay));
        }

        // luong giam dan, bang nhau thi ma tang dan
        ds.sort(Comparator.comparing(NhanVien::getLuongThang).reversed().thenComparing(NhanVien::getMa));

        int q = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < q; i++) {
            String can = sc.nextLine().trim(); // ma phong can in
            System.out.println("Bang luong phong " + mp.get(can) + ":");
            long tong = 0;
            for (NhanVien nv : ds) {
                if (nv.getMaPhong().equals(can)) {
                    System.out.println(nv);
                    tong += nv.getLuongThang();
                }
            }
            if (tong > 0) System.out.println("Tong: " + tong);
            else System.out.println("Khong co nhan vien");
        }
    }
}
