package J05064;

import java.util.Scanner;

class GiaoVien05064 {
    private String maNgach;
    private String hoTen;
    private long luongCoBan;

    public GiaoVien05064(String maNgach, String hoTen, long luongCoBan) {
        this.maNgach = maNgach;
        this.hoTen = hoTen;
        this.luongCoBan = luongCoBan;
    }

    public String getMaNgach() {
        return maNgach;
    }

    public String getHoTen() {
        return hoTen;
    }

    public long getLuongCoBan() {
        return luongCoBan;
    }

    public String getChucVu() {
        return maNgach.substring(0, 2);
    }

    public int getBacLuong() {
        return Integer.parseInt(maNgach.substring(2));
    }

    public long getPhuCap() {
        switch (getChucVu()) {
            case "HT":
                return 2000000L;
            case "HP":
                return 900000L;
            default:
                return 500000L;
        }
    }

    public long getThuNhap() {
        return luongCoBan * getBacLuong() + getPhuCap();
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %d %d", maNgach, hoTen, getBacLuong(), getPhuCap(), getThuNhap());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        int htCount = 0;
        int hpCount = 0;
        for (int i = 0; i < n; i++) {
            String maNgach = sc.nextLine().trim();
            String hoTen = sc.nextLine().trim();
            long luongCoBan = Long.parseLong(sc.nextLine().trim());
            GiaoVien05064 gv = new GiaoVien05064(maNgach, hoTen, luongCoBan);
            String chucVu = gv.getChucVu();
            if (chucVu.equals("HT")) {
                htCount++;
                if (htCount > 1) {
                    continue;
                }
            } else if (chucVu.equals("HP")) {
                hpCount++;
                if (hpCount > 2) {
                    continue;
                }
            }
            System.out.println(gv);
        }
    }
}
