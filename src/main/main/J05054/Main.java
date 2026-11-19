package J05054;

import java.util.Scanner;

class HocSinh05054 {
    private String ten;
    private String diemText;
    private double diem;
    private int xepHang;

    public HocSinh05054(String ten, String diemText) {
        this.ten = ten;
        this.diemText = diemText;
        this.diem = Double.parseDouble(diemText);
    }

    public String getTen() {
        return ten;
    }

    public String getDiemText() {
        return diemText;
    }

    public double getDiem() {
        return diem;
    }

    public int getXepHang() {
        return xepHang;
    }

    public void setXepHang(int xepHang) {
        this.xepHang = xepHang;
    }

    public String xepLoai() {
        if (diem < 5) {
            return "Yeu";
        }
        if (diem < 7) {
            return "Trung Binh";
        }
        if (diem < 9) {
            return "Kha";
        }
        return "Gioi";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        HocSinh05054[] ds = new HocSinh05054[n];
        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine().trim();
            String diem = sc.nextLine().trim();
            ds[i] = new HocSinh05054(ten, diem);
        }
        for (int i = 0; i < n; i++) {
            int hang = 1;
            for (int j = 0; j < n; j++) {
                if (ds[j].getDiem() > ds[i].getDiem()) {
                    hang++;
                }
            }
            ds[i].setXepHang(hang);
        }
        for (int i = 0; i < n; i++) {
            HocSinh05054 hs = ds[i];
            System.out.println(String.format("HS%02d %s %s %s %d", i + 1, hs.getTen(), hs.getDiemText(), hs.xepLoai(), hs.getXepHang()));
        }
    }
}
