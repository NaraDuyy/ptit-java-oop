import java.util.*;

class NhanSu {
    private String ma, ten, ngaySinh;
    private double hieuSuat, trachNhiem;

    public NhanSu(int stt, String ten, String ngaySinh, double hieuSuat, double trachNhiem) {
        this.ma = String.format("NS%03d", stt);
        this.ten = ten;
        this.ngaySinh = ngaySinh;
        this.hieuSuat = hieuSuat;
        this.trachNhiem = trachNhiem;
    }

    public String getMa() { return ma; }
    public double getHieuSuat() { return hieuSuat; }
    public double getTrachNhiem() { return trachNhiem; }

    @Override
    public String toString() {
        return ma + " " + ten + " " + ngaySinh + " " + String.format("%.1f %.1f", hieuSuat, trachNhiem);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<NhanSu> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            NhanSu x = new NhanSu(i, sc.nextLine(), sc.nextLine(), Double.parseDouble(sc.nextLine().trim()), Double.parseDouble(sc.nextLine().trim()));
            if (x.getHieuSuat() < 6 && x.getTrachNhiem() < 60) ds.add(x);
        }
        ds.sort(Comparator.comparing(NhanSu::getHieuSuat).thenComparing(NhanSu::getTrachNhiem).thenComparing(NhanSu::getMa));
        for (NhanSu x : ds) System.out.println(x);
    }
}
