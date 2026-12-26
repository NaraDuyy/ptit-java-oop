import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class LopHocPhan {
    private String tenMon;
    private double gio;

    public LopHocPhan(String tenMon, double gio) {
        this.tenMon = tenMon;
        this.gio = gio;
    }

    public String getTenMon() {
        return tenMon;
    }

    public double getGio() {
        return gio;
    }

    @Override
    public String toString() {
        return tenMon + " " + String.format("%.2f", gio);
    }
}

class GiangVien {
    private String ma, ten;
    private ArrayList<LopHocPhan> dsLop = new ArrayList<>();

    public GiangVien(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
    }

    public void themLop(LopHocPhan lop) {
        dsLop.add(lop);
    }

    public void in() {
        System.out.println("Giang vien: " + ten);
        dsLop.sort(Comparator.comparing(LopHocPhan::getGio).reversed()
                .thenComparing(LopHocPhan::getTenMon));
        double tong = 0;
        for (LopHocPhan lop : dsLop) {
            System.out.println(lop);
            tong += lop.getGio();
        }
        System.out.println("Tong: " + String.format("%.2f", tong));
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> tenMon = new HashMap<>();
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < m; i++) {
            // split voi so 2: chi cat o khoang trong dau tien
            String[] a = sc.nextLine().trim().split("\\s+", 2);
            tenMon.put(a[0], a[1]);
        }

        HashMap<String, GiangVien> dsGV = new HashMap<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] a = sc.nextLine().trim().split("\\s+", 2);
            dsGV.put(a[0], new GiangVien(a[0], a[1]));
        }

        int k = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < k; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            dsGV.get(a[0]).themLop(new LopHocPhan(tenMon.get(a[1]), Double.parseDouble(a[2])));
        }

        int q = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < q; i++) {
            String ma = sc.nextLine().trim();
            if (dsGV.containsKey(ma)) dsGV.get(ma).in();
            else System.out.println("Khong tim thay " + ma);
        }
    }
}
