package J05029;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class DoanhNghiep05029 {
    private String ma;
    private String ten;
    private int soLuong;

    public DoanhNghiep05029(String ma, String ten, int soLuong) {
        this.ma = ma;
        this.ten = ten;
        this.soLuong = soLuong;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public int getSoLuong() {
        return soLuong;
    }

    @Override
    public String toString() {
        return String.format("%s %s %d", ma, ten, soLuong);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<DoanhNghiep05029> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            int soLuong = Integer.parseInt(sc.nextLine().trim());
            ds.add(new DoanhNghiep05029(ma, ten, soLuong));
        }
        ds.sort(Comparator.comparingInt(DoanhNghiep05029::getSoLuong).reversed()
                .thenComparing(DoanhNghiep05029::getMa));
        int q = Integer.parseInt(sc.nextLine().trim());
        while (q-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            if (sc.hasNextLine()) {
                sc.nextLine();
            }
            System.out.printf("DANH SACH DOANH NGHIEP NHAN TU %d DEN %d SINH VIEN:\n", a, b);
            for (DoanhNghiep05029 dn : ds) {
                if (dn.getSoLuong() >= a && dn.getSoLuong() <= b) {
                    System.out.println(dn);
                }
            }
        }
        sc.close();
    }
}
