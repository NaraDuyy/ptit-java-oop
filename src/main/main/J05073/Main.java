package J05073;

import java.util.Scanner;

class DonHang05073 {
    private String ma;
    private double donGia;
    private double soLuong;

    public DonHang05073(String ma, double donGia, double soLuong) {
        this.ma = ma;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getMa() {
        return ma;
    }

    private double thueSuat() {
        double thue;
        switch (ma.charAt(0)) {
            case 'T':
                thue = 0.29;
                break;
            case 'C':
                thue = 0.10;
                break;
            case 'D':
                thue = 0.08;
                break;
            default:
                thue = 0.02;
                break;
        }
        if (ma.charAt(ma.length() - 1) == 'C') {
            thue *= 0.95;
        }
        return thue;
    }

    private double phiVanChuyen() {
        switch (ma.charAt(0)) {
            case 'T':
                return 0.04;
            case 'C':
                return 0.03;
            case 'D':
                return 0.025;
            default:
                return 0.005;
        }
    }

    public double giaBan() {
        double tienHang = donGia * soLuong;
        double tong = tienHang + tienHang * thueSuat() + tienHang * phiVanChuyen();
        return tong * 1.2 / soLuong;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            DonHang05073 dh = new DonHang05073(parts[0], Double.parseDouble(parts[1]), Double.parseDouble(parts[2]));
            System.out.println(dh.getMa() + " " + String.format("%.2f", dh.giaBan()));
        }
    }
}
