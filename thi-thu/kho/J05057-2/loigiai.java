import java.util.Scanner;

class ThiSinh {
    private String ma, ten;
    private double toan, ly, hoa;

    public ThiSinh(String ma, String ten, double toan, double ly, double hoa) {
        this.ma = ma;
        this.ten = ten;
        this.toan = toan;
        this.ly = ly;
        this.hoa = hoa;
    }

    public String getKhuVuc() {
        return ma.substring(0, 3);
    }

    public double getUuTien() {
        if (getKhuVuc().equals("KV1")) return 0.5;
        if (getKhuVuc().equals("KV2")) return 1;
        return 2.5;
    }

    public double getTongDiem() {
        return toan * 2 + ly + hoa;
    }

    public double getDiemXetTuyen() {
        return getTongDiem() + getUuTien();
    }

    // so nguyen thi bo phan ".0"
    public static String dinhDang(double x) {
        if (x == (int) x) return "" + (int) x;
        return "" + x;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + dinhDang(getUuTien()) + " " + dinhDang(getTongDiem());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        double diemChuan = Double.parseDouble(sc.nextLine().trim());
        int kv1 = 0, kv2 = 0, kv3 = 0;
        double max = 0;
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            double toan = Double.parseDouble(sc.nextLine().trim());
            double ly = Double.parseDouble(sc.nextLine().trim());
            double hoa = Double.parseDouble(sc.nextLine().trim());
            ThiSinh ts = new ThiSinh(ma, ten, toan, ly, hoa);

            if (ts.getDiemXetTuyen() >= diemChuan) {
                System.out.println(ts + " TRUNG TUYEN");
                if (ts.getKhuVuc().equals("KV1")) kv1++;
                else if (ts.getKhuVuc().equals("KV2")) kv2++;
                else kv3++;
            } else {
                System.out.println(ts + " TRUOT");
            }
            max = Math.max(max, ts.getDiemXetTuyen());
        }
        System.out.println("KV1: " + kv1);
        System.out.println("KV2: " + kv2);
        System.out.println("KV3: " + kv3);
        System.out.println("Diem xet tuyen cao nhat: " + ThiSinh.dinhDang(max));
    }
}
