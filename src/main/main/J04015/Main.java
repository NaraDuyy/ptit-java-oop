package J04015;

import java.util.Scanner;

class GiaoVien04015 {
    private String maNgach;
    private String hoTen;
    private long luongCoBan;

    public GiaoVien04015(String maNgach, String hoTen, long luongCoBan) {
        this.maNgach = maNgach;
        this.hoTen = hoTen;
        this.luongCoBan = luongCoBan;
    }

    public int getBacLuong() {
        return Integer.parseInt(maNgach.substring(2));
    }

    public long getPhuCap() {
        String chucVu = maNgach.substring(0, 2);
        if (chucVu.equals("HT")) {
            return 2000000;
        }
        if (chucVu.equals("HP")) {
            return 900000;
        }
        return 500000;
    }

    public long getThuNhap() {
        return luongCoBan * getBacLuong() + getPhuCap();
    }

    @Override
    public String toString() {
        return maNgach + " " + hoTen + " " + getBacLuong() + " " + getPhuCap() + " " + getThuNhap();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String maNgach = sc.nextLine().trim();
        String hoTen = sc.nextLine().trim();
        long luongCoBan = Long.parseLong(sc.nextLine().trim());
        System.out.println(new GiaoVien04015(maNgach, hoTen, luongCoBan));
    }
}
