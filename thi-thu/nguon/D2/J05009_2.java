import java.util.ArrayList;
import java.util.Scanner;

class ThiSinh {
    private int ma;
    private String ten, ngaySinh;
    private double diem1, diem2, diem3;

    public ThiSinh(int ma, String ten, String ngaySinh, double diem1, double diem2, double diem3) {
        this.ma = ma;
        this.ten = ten;
        this.ngaySinh = chuanHoaNgay(ngaySinh);
        this.diem1 = diem1;
        this.diem2 = diem2;
        this.diem3 = diem3;
    }

    private static String chuanHoaNgay(String s) {
        String[] a = s.trim().split("/");
        return String.format("%02d/%02d/%s", Integer.parseInt(a[0]), Integer.parseInt(a[1]), a[2]);
    }

    public boolean biLiet() {
        return diem1 < 1 || diem2 < 1 || diem3 < 1;
    }

    public double getTong() {
        return diem1 + diem2 + diem3;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + ngaySinh + " " + String.format("%.1f", getTong());
    }
}

public class Main {
    // in tat ca thi sinh co tong diem bang diem can tim
    static void inNhom(ArrayList<ThiSinh> ds, double diem) {
        boolean co = false;
        for (ThiSinh ts : ds) {
            if (ts.getTong() == diem) {
                System.out.println(ts);
                co = true;
            }
        }
        if (!co) System.out.println("KHONG CO");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<ThiSinh> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine().trim();
            String ngaySinh = sc.nextLine();
            double d1 = Double.parseDouble(sc.nextLine().trim());
            double d2 = Double.parseDouble(sc.nextLine().trim());
            double d3 = Double.parseDouble(sc.nextLine().trim());
            ThiSinh ts = new ThiSinh(i, ten, ngaySinh, d1, d2, d3);
            if (!ts.biLiet()) ds.add(ts);
        }

        double nhat = -1, nhi = -1; // -1 nghia la khong co
        for (ThiSinh ts : ds) {
            nhat = Math.max(nhat, ts.getTong());
        }
        for (ThiSinh ts : ds) {
            if (ts.getTong() < nhat) nhi = Math.max(nhi, ts.getTong());
        }

        System.out.println("THU KHOA:");
        inNhom(ds, nhat);
        System.out.println("A KHOA:");
        inNhom(ds, nhi);
    }
}
