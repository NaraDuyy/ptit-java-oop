package J05031;

import java.util.ArrayList;
import java.util.Scanner;

class SinhVien05031 {
    private String maSv;
    private String hoTen;
    private String lop;
    private double diem1;
    private double diem2;
    private double diem3;

    public SinhVien05031(String maSv, String hoTen, String lop, double diem1, double diem2, double diem3) {
        this.maSv = maSv;
        this.hoTen = hoTen;
        this.lop = lop;
        this.diem1 = diem1;
        this.diem2 = diem2;
        this.diem3 = diem3;
    }

    public String getHoTen() {
        return hoTen;
    }

    public String toString(int stt) {
        return String.format("%d %s %s %s %.1f %.1f %.1f", stt, maSv, hoTen, lop, diem1, diem2, diem3);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<SinhVien05031> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            double d1 = Double.parseDouble(sc.nextLine().trim());
            double d2 = Double.parseDouble(sc.nextLine().trim());
            double d3 = Double.parseDouble(sc.nextLine().trim());
            ds.add(new SinhVien05031(ma, ten, lop, d1, d2, d3));
        }
        ds.sort((a, b) -> a.getHoTen().compareTo(b.getHoTen()));
        for (int i = 0; i < ds.size(); i++) {
            System.out.println(ds.get(i).toString(i + 1));
        }
    }
}
