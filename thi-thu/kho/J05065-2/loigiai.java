import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

// Lop cha: phan chung cua moi nhan vien
abstract class NhanVien {
    protected String ten;
    protected int bac;
    protected int soHieu;

    public NhanVien(String ten, int bac, int soHieu) {
        this.ten = ten;
        this.bac = bac;
        this.soHieu = soHieu;
    }

    // Moi lop con tu viet
    public abstract String getChucVu();

    public abstract long getPhuCap();

    public long getLuong() {
        return bac * 1500 + getPhuCap();
    }

    public int getBac() {
        return bac;
    }

    public int getSoHieu() {
        return soHieu;
    }

    @Override
    public String toString() {
        return String.format("%s %s %03d %02d %d", ten, getChucVu(), soHieu, bac, getLuong());
    }
}

class GiamDoc extends NhanVien {
    public GiamDoc(String ten, int bac, int soHieu) {
        super(ten, bac, soHieu);
    }

    @Override
    public String getChucVu() {
        return "GD";
    }

    @Override
    public long getPhuCap() {
        return 5000;
    }
}

class TruongPhong extends NhanVien {
    public TruongPhong(String ten, int bac, int soHieu) {
        super(ten, bac, soHieu);
    }

    @Override
    public String getChucVu() {
        return "TP";
    }

    @Override
    public long getPhuCap() {
        return 3000;
    }
}

class PhoPhong extends NhanVien {
    public PhoPhong(String ten, int bac, int soHieu) {
        super(ten, bac, soHieu);
    }

    @Override
    public String getChucVu() {
        return "PP";
    }

    @Override
    public long getPhuCap() {
        return 2000;
    }
}

class NhanVienThuong extends NhanVien {
    public NhanVienThuong(String ten, int bac, int soHieu) {
        super(ten, bac, soHieu);
    }

    @Override
    public String getChucVu() {
        return "NV";
    }

    @Override
    public long getPhuCap() {
        return bac * 100; // 100 cho moi bac luong
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<NhanVien> ds = new ArrayList<>();
        int gd = 0, tp = 0, pp = 0; // dem so nguoi da nhan chuc vu
        for (int i = 1; i <= n; i++) {
            String[] a = sc.nextLine().trim().split("\\s+", 2); // a[0] la ma, a[1] la ho ten
            String chucVu = a[0].substring(0, 2);
            int bac = Integer.parseInt(a[0].substring(2, 4));
            int soHieu = Integer.parseInt(a[0].substring(4));

            if (chucVu.equals("GD") && gd < 1) {
                ds.add(new GiamDoc(a[1], bac, soHieu));
                gd++;
            } else if (chucVu.equals("TP") && tp < 3) {
                ds.add(new TruongPhong(a[1], bac, soHieu));
                tp++;
            } else if (chucVu.equals("PP") && pp < 3) {
                ds.add(new PhoPhong(a[1], bac, soHieu));
                pp++;
            } else {
                ds.add(new NhanVienThuong(a[1], bac, soHieu)); // ca nguoi bi du cung vao day
            }
        }

        // bac luong giam dan, bang nhau thi so hieu tang dan
        ds.sort(Comparator.comparing(NhanVien::getBac).reversed().thenComparing(NhanVien::getSoHieu));

        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < m; i++) {
            String can = sc.nextLine().trim();
            long tong = 0;
            for (NhanVien nv : ds) {
                if (nv.getChucVu().equals(can)) {
                    System.out.println(nv);
                    tong += nv.getLuong();
                }
            }
            if (tong > 0) System.out.println("Tong luong: " + tong);
            else System.out.println("Khong co nhan vien");
        }
    }
}
