import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class SinhVien {
    private String ten;
    private double tbc;
    private int renLuyen;

    public SinhVien(String ten, double tbc, int renLuyen) {
        this.ten = ten;
        this.tbc = tbc;
        this.renLuyen = renLuyen;
    }

    public String getTen() {
        return ten;
    }

    public double getTbc() {
        return tbc;
    }

    public int getRenLuyen() {
        return renLuyen;
    }

    public String getLoai() {
        if (tbc >= 3.6 && renLuyen >= 90) return "XUATSAC";
        if (tbc >= 3.2 && renLuyen >= 80) return "GIOI";
        if (tbc >= 2.5 && renLuyen >= 70) return "KHA";
        return "KHONG";
    }

    @Override
    public String toString() {
        return String.format("%s %.2f %d %s", ten, tbc, renLuyen, getLoai());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        sc.nextLine(); // bo phan con lai cua dong dau
        ArrayList<SinhVien> ds = new ArrayList<>(); // chi giu nguoi du dieu kien
        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine().trim();
            String[] a = sc.nextLine().trim().split("\\s+");
            SinhVien sv = new SinhVien(ten, Double.parseDouble(a[0]), Integer.parseInt(a[1]));
            if (!sv.getLoai().equals("KHONG")) ds.add(sv);
        }

        // reversed() dao nguoc tat ca tieu chi dung truoc no: TBC giam, RL giam
        ds.sort(Comparator.comparing(SinhVien::getTbc).thenComparing(SinhVien::getRenLuyen).reversed()
                .thenComparing(SinhVien::getTen));

        // diem TBC cua nguoi thu M, neu khong du M nguoi thi ai cung duoc nhan
        double nguong = 0;
        if (ds.size() > m) nguong = ds.get(m - 1).getTbc();

        HashMap<String, Integer> dem = new HashMap<>();
        for (SinhVien sv : ds) {
            if (sv.getTbc() >= nguong) {
                System.out.println(sv);
                dem.put(sv.getLoai(), dem.getOrDefault(sv.getLoai(), 0) + 1);
            }
        }
        System.out.println("XUATSAC: " + dem.getOrDefault("XUATSAC", 0));
        System.out.println("GIOI: " + dem.getOrDefault("GIOI", 0));
        System.out.println("KHA: " + dem.getOrDefault("KHA", 0));
    }
}
