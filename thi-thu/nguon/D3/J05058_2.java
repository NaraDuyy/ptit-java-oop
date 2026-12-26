import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeMap;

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

    public String getMa() {
        return ma;
    }

    public String getKhuVuc() {
        return ma.substring(0, 3);
    }

    public double getUuTien() {
        if (getKhuVuc().equals("KV1")) return 0.5;
        if (getKhuVuc().equals("KV2")) return 1;
        return 2.5;
    }

    public double getXetTuyen() {
        return toan * 2 + ly + hoa + getUuTien();
    }

    public String getTrangThai() {
        if (toan <= 1 || ly <= 1 || hoa <= 1) return "DIEM LIET";
        if (getXetTuyen() >= 24) return "TRUNG TUYEN";
        return "TRUOT";
    }

    // so nguyen thi bo phan ".0"
    private String dinhDang(double x) {
        if (x == (int) x) return "" + (int) x;
        return "" + x;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + dinhDang(getUuTien()) + " " + dinhDang(getXetTuyen()) + " " + getTrangThai();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<ThiSinh> ds = new ArrayList<>();
        TreeMap<String, Integer> duThi = new TreeMap<>();     // khu vuc -> so thi sinh
        TreeMap<String, Integer> trungTuyen = new TreeMap<>(); // khu vuc -> so trung tuyen
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            double toan = Double.parseDouble(sc.nextLine().trim());
            double ly = Double.parseDouble(sc.nextLine().trim());
            double hoa = Double.parseDouble(sc.nextLine().trim());
            ThiSinh ts = new ThiSinh(ma, ten, toan, ly, hoa);
            ds.add(ts);

            String kv = ts.getKhuVuc();
            duThi.put(kv, duThi.getOrDefault(kv, 0) + 1);
            if (ts.getTrangThai().equals("TRUNG TUYEN")) {
                trungTuyen.put(kv, trungTuyen.getOrDefault(kv, 0) + 1);
            }
        }

        ds.sort(Comparator.comparing(ThiSinh::getXetTuyen).reversed().thenComparing(ThiSinh::getMa));
        for (ThiSinh ts : ds) System.out.println(ts);
        for (String kv : duThi.keySet()) {
            System.out.println(kv + ": " + trungTuyen.getOrDefault(kv, 0) + "/" + duThi.get(kv));
        }
    }
}
