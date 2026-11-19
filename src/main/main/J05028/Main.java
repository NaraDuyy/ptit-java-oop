package J05028;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class DoanhNghiep05028 {
    private String ma;
    private String ten;
    private int soLuong;

    public DoanhNghiep05028(String ma, String ten, int soLuong) {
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
        List<DoanhNghiep05028> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            int soLuong = Integer.parseInt(sc.nextLine().trim());
            ds.add(new DoanhNghiep05028(ma, ten, soLuong));
        }
        ds.sort(Comparator.comparingInt(DoanhNghiep05028::getSoLuong).reversed()
                .thenComparing(DoanhNghiep05028::getMa));
        for (DoanhNghiep05028 dn : ds) {
            System.out.println(dn);
        }
        sc.close();
    }
}
