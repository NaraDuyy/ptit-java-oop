package J05066;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class NhanVien05066 {
    private String maNhanVien;
    private String hoTen;

    public NhanVien05066(String maNhanVien, String hoTen) {
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
    }

    public String getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getChucVu() {
        return maNhanVien.substring(0, 2);
    }

    public String getBacLuongChuoi() {
        return maNhanVien.substring(2, 4);
    }

    public int getBacLuong() {
        return Integer.parseInt(getBacLuongChuoi());
    }

    public String getSoHieuChuoi() {
        return maNhanVien.substring(4);
    }

    public int getSoHieu() {
        return Integer.parseInt(getSoHieuChuoi());
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s", hoTen, getChucVu(), getSoHieuChuoi(), getBacLuongChuoi());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<NhanVien05066> danhSach = new ArrayList<>();
        int gdCount = 0;
        int tpCount = 0;
        int ppCount = 0;
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            String[] parts = line.split("\\s+", 2);
            String ma = parts[0];
            String hoTen = parts[1].trim();
            String chucVu = ma.substring(0, 2);
            if (chucVu.equals("GD")) {
                gdCount++;
                if (gdCount > 1) {
                    ma = "NV" + ma.substring(2);
                }
            } else if (chucVu.equals("TP")) {
                tpCount++;
                if (tpCount > 3) {
                    ma = "NV" + ma.substring(2);
                }
            } else if (chucVu.equals("PP")) {
                ppCount++;
                if (ppCount > 3) {
                    ma = "NV" + ma.substring(2);
                }
            }
            danhSach.add(new NhanVien05066(ma, hoTen));
        }
        danhSach.sort(Comparator.comparingInt(NhanVien05066::getBacLuong).reversed()
                .thenComparingInt(NhanVien05066::getSoHieu));
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int q = 0; q < m; q++) {
            String tuKhoa = sc.nextLine().trim().toLowerCase();
            for (NhanVien05066 nv : danhSach) {
                if (nv.getHoTen().toLowerCase().contains(tuKhoa)) {
                    System.out.println(nv);
                }
            }
            System.out.println();
        }
    }
}
