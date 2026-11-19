package J05013;

import java.util.ArrayList;
import java.util.Scanner;

class UngVien05013 {
    private String ma;
    private String ten;
    private double lyThuyet;
    private double thucHanh;
    private double diemTB;
    private String xepLoai;

    public UngVien05013(String ma, String ten, double lyThuyet, double thucHanh) {
        this.ma = ma;
        this.ten = ten;
        this.lyThuyet = lyThuyet;
        this.thucHanh = thucHanh;
        this.diemTB = (lyThuyet + thucHanh) / 2;
        this.xepLoai = xepLoai(diemTB);
    }

    public static double chuanHoa(String s) {
        double v = Double.parseDouble(s);
        if (!s.contains(".") && v > 10) {
            return v / 10;
        }
        return v;
    }

    private static String xepLoai(double diem) {
        if (diem < 5) {
            return "TRUOT";
        }
        if (diem < 8) {
            return "CAN NHAC";
        }
        if (diem <= 9.5) {
            return "DAT";
        }
        return "XUAT SAC";
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public double getDiemTB() {
        return diemTB;
    }

    public String getXepLoai() {
        return xepLoai;
    }

    @Override
    public String toString() {
        return String.format("%s %s %.2f %s", ma, ten, diemTB, xepLoai);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<UngVien05013> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine().trim();
            double lyThuyet = UngVien05013.chuanHoa(sc.nextLine().trim());
            double thucHanh = UngVien05013.chuanHoa(sc.nextLine().trim());
            ds.add(new UngVien05013(String.format("TS%02d", i), ten, lyThuyet, thucHanh));
        }
        ds.sort((a, b) -> Double.compare(b.getDiemTB(), a.getDiemTB()));
        for (UngVien05013 uv : ds) {
            System.out.println(uv);
        }
    }
}
