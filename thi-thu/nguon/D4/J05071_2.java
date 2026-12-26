import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class TinhThanh {
    private String ten;
    private long gia;

    public TinhThanh(String ten, long gia) {
        this.ten = ten;
        this.gia = gia;
    }

    public String getTen() {
        return ten;
    }

    public long getGia() {
        return gia;
    }
}

// Lop cha: phan chung cua moi cuoc goi
abstract class CuocGoi {
    protected String so, batDau, ketThuc;

    public CuocGoi(String so, String batDau, String ketThuc) {
        this.so = so;
        this.batDau = batDau;
        this.ketThuc = ketThuc;
    }

    // Moi lop con tu viet 3 phuong thuc nay
    public abstract String getNoiGoi();

    public abstract long getSoPhut();

    public abstract long getGia();

    private long doiPhut(String gio) {
        String[] a = gio.split(":");
        return Long.parseLong(a[0]) * 60 + Long.parseLong(a[1]);
    }

    public long getPhutThuc() {
        return doiPhut(ketThuc) - doiPhut(batDau);
    }

    public long getCuoc() {
        return getSoPhut() * getGia();
    }

    @Override
    public String toString() {
        return so + " " + getNoiGoi() + " " + getSoPhut() + " " + getCuoc();
    }
}

class NoiMang extends CuocGoi {
    public NoiMang(String so, String batDau, String ketThuc) {
        super(so, batDau, ketThuc);
    }

    @Override
    public String getNoiGoi() {
        return "Noi mang";
    }

    @Override
    public long getSoPhut() {
        return (getPhutThuc() + 2) / 3; // chia 3 lam tron len
    }

    @Override
    public long getGia() {
        return 800;
    }
}

class LienTinh extends CuocGoi {
    private TinhThanh tinh; // lop con co them thuoc tinh rieng

    public LienTinh(String so, String batDau, String ketThuc, TinhThanh tinh) {
        super(so, batDau, ketThuc);
        this.tinh = tinh;
    }

    @Override
    public String getNoiGoi() {
        return tinh.getTen();
    }

    @Override
    public long getSoPhut() {
        return getPhutThuc();
    }

    @Override
    public long getGia() {
        return tinh.getGia();
    }
}

class QuocTe extends CuocGoi {
    public QuocTe(String so, String batDau, String ketThuc) {
        super(so, batDau, ketThuc);
    }

    @Override
    public String getNoiGoi() {
        return "Quoc te";
    }

    @Override
    public long getSoPhut() {
        return Math.max(getPhutThuc(), 3); // it nhat 3 phut
    }

    @Override
    public long getGia() {
        return 5000;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        HashMap<String, TinhThanh> mp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String maVung = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long gia = Long.parseLong(sc.nextLine().trim());
            mp.put(maVung, new TinhThanh(ten, gia));
        }

        int m = Integer.parseInt(sc.nextLine().trim());
        ArrayList<CuocGoi> ds = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            if (a[0].startsWith("00")) { // phai xet "00" truoc "0"
                ds.add(new QuocTe(a[0], a[1], a[2]));
            } else if (a[0].startsWith("0")) {
                TinhThanh tinh = mp.get(a[0].substring(1, 3));
                ds.add(new LienTinh(a[0], a[1], a[2], tinh));
            } else {
                ds.add(new NoiMang(a[0], a[1], a[2]));
            }
        }

        // tien cuoc giam dan, bang nhau thi giu nguyen thu tu nhap
        ds.sort(Comparator.comparing(CuocGoi::getCuoc).reversed());

        long tong = 0;
        for (CuocGoi cg : ds) {
            System.out.println(cg);
            tong += cg.getCuoc();
        }
        System.out.println("Tong cuoc: " + tong);
    }
}
