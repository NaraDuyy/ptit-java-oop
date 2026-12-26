import java.util.Scanner;

class ThiSinh {
    private String ma, ten;
    private double toan, ly, hoa;

    public ThiSinh(String ma, String ten, double toan, double ly, double hoa) {
        this.ma = ma;
        this.ten = chuanHoaTen(ten);
        this.toan = toan;
        this.ly = ly;
        this.hoa = hoa;
    }

    private static String chuanHoaTen(String s) {
        String[] tu = s.trim().toLowerCase().split("\\s+");
        String kq = "";
        for (String x : tu) {
            kq += Character.toUpperCase(x.charAt(0)) + x.substring(1) + " ";
        }
        return kq.trim();
    }

    public double getUuTien() {
        if (ma.startsWith("KV1")) return 0.5;
        if (ma.startsWith("KV2")) return 1;
        return 2.5;
    }

    public double getTongDiem() {
        return toan * 2 + ly + hoa;
    }

    public double getDiemXetTuyen() {
        return getTongDiem() + getUuTien();
    }

    public boolean biLiet() {
        return toan < 2 || ly < 2 || hoa < 2;
    }

    public boolean trungTuyen(double diemChuan) {
        return !biLiet() && getDiemXetTuyen() >= diemChuan;
    }

    // so nguyen thi bo phan ".0"
    public static String dinhDang(double x) {
        if (x == (int) x) return "" + (int) x;
        return "" + x;
    }

    public void in(double diemChuan) {
        String trangThai = "TRUOT";
        if (trungTuyen(diemChuan)) trangThai = "TRUNG TUYEN";
        System.out.println(ma + " " + ten + " " + dinhDang(getUuTien()) + " " + dinhDang(getTongDiem()) + " " + trangThai);

        double chenh = Math.abs(getDiemXetTuyen() - diemChuan);
        if (biLiet()) System.out.println("Bi diem liet");
        else if (trungTuyen(diemChuan)) System.out.println("Vuot diem chuan: " + dinhDang(chenh));
        else System.out.println("Con thieu: " + dinhDang(chenh));
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double diemChuan = Double.parseDouble(sc.nextLine().trim());
        String ma = sc.nextLine().trim();
        String ten = sc.nextLine();
        double toan = Double.parseDouble(sc.nextLine().trim());
        double ly = Double.parseDouble(sc.nextLine().trim());
        double hoa = Double.parseDouble(sc.nextLine().trim());
        ThiSinh ts = new ThiSinh(ma, ten, toan, ly, hoa);
        ts.in(diemChuan);
    }
}
