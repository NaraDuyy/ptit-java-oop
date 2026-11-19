package J05076;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class MatHang05076 {
    private String ma;
    private String ten;
    private String xepLoai;

    MatHang05076(String ma, String ten, String xepLoai) {
        this.ma = ma;
        this.ten = ten;
        this.xepLoai = xepLoai;
    }

    String getMa() {
        return ma;
    }

    String getTen() {
        return ten;
    }

    int getLaiSuat() {
        if (xepLoai.equals("A")) {
            return 8;
        }
        if (xepLoai.equals("B")) {
            return 5;
        }
        return 2;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Map<String, MatHang05076> ds = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String xepLoai = sc.nextLine().trim();
            ds.put(ma, new MatHang05076(ma, ten, xepLoai));
        }
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < m; i++) {
            String ma = sc.next();
            long slNhap = sc.nextLong();
            long donGiaNhap = sc.nextLong();
            long slXuat = sc.nextLong();
            MatHang05076 mh = ds.get(ma);
            long tongNhap = slNhap * donGiaNhap;
            long tongXuat = slXuat * donGiaNhap * (100 + mh.getLaiSuat()) / 100;
            System.out.println(ma + " " + mh.getTen() + " " + tongNhap + " " + tongXuat);
        }
    }
}
