package J05061;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class PhuHo05061 {
    private String ma;
    private String hoTen;
    private int tuoi;
    private int diemTb;
    private String xepLoai;

    public PhuHo05061(String ma, String hoTen, int tuoi, int diemTb, String xepLoai) {
        this.ma = ma;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.diemTb = diemTb;
        this.xepLoai = xepLoai;
    }

    public String getMa() {
        return ma;
    }

    public int getDiemTb() {
        return diemTb;
    }

    @Override
    public String toString() {
        return ma + " " + hoTen + " " + tuoi + " " + diemTb + " " + xepLoai;
    }
}

public class Main {
    static String xepLoai(int d) {
        if (d < 5) {
            return "Truot";
        }
        if (d <= 6) {
            return "Trung binh";
        }
        if (d == 7) {
            return "Kha";
        }
        if (d == 8) {
            return "Gioi";
        }
        return "Xuat sac";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<PhuHo05061> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String hoTen = sc.nextLine().trim();
            String ngaySinh = sc.nextLine().trim();
            int namSinh = Integer.parseInt(ngaySinh.split("/")[2]);
            double lyThuyet = Double.parseDouble(sc.nextLine().trim());
            double thucHanh = Double.parseDouble(sc.nextLine().trim());
            double nhoNhat = Math.min(lyThuyet, thucHanh);
            double thuong = 0;
            if (nhoNhat >= 8) {
                thuong = 1;
            } else if (nhoNhat >= 7.5) {
                thuong = 0.5;
            }
            int diem = (int) Math.min(10, Math.round((lyThuyet + thucHanh) / 2 + thuong));
            ds.add(new PhuHo05061(String.format("PH%02d", i), hoTen, 2021 - namSinh, diem, xepLoai(diem)));
        }
        ds.sort(Comparator.comparingInt(PhuHo05061::getDiemTb).reversed().thenComparing(PhuHo05061::getMa));
        for (PhuHo05061 ph : ds) {
            System.out.println(ph);
        }
    }
}
