package J07053;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("XETTUYEN.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= n; i++) {
            String hoTen = sc.nextLine().trim();
            String ngaySinh = sc.nextLine().trim();
            int lyThuyet = diemSangPhay(sc.nextLine());
            int thucHanh = diemSangPhay(sc.nextLine());
            UngVien uv = new UngVien(String.format("PH%02d", i), hoTen, namSinh(ngaySinh), lyThuyet, thucHanh);
            System.out.println(uv);
        }
        sc.close();
    }

    private static int diemSangPhay(String s) {
        return (int) Math.round(Double.parseDouble(s.trim()) * 10);
    }

    private static int namSinh(String ngaySinh) {
        String[] p = ngaySinh.split("/");
        return Integer.parseInt(p[2].trim());
    }
}

class UngVien {
    private final String ma;
    private final String hoTen;
    private final int tuoi;
    private final int diem;

    public UngVien(String ma, String hoTen, int namSinh, int lyThuyet, int thucHanh) {
        this.ma = ma;
        this.hoTen = chuanHoa(hoTen);
        this.tuoi = 2021 - namSinh;
        int thuong;
        if (lyThuyet >= 80 && thucHanh >= 80) {
            thuong = 20;
        } else if (lyThuyet >= 75 && thucHanh >= 75) {
            thuong = 10;
        } else {
            thuong = 0;
        }
        int tong = lyThuyet + thucHanh + thuong;
        this.diem = Math.min((tong + 10) / 20, 10);
    }

    private static String chuanHoa(String s) {
        String[] tu = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String t : tu) {
            String chu = t.toLowerCase();
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(Character.toUpperCase(chu.charAt(0))).append(chu.substring(1));
        }
        return sb.toString();
    }

    private String xepLoai() {
        if (diem < 5) {
            return "Truot";
        }
        if (diem <= 6) {
            return "Trung binh";
        }
        if (diem == 7) {
            return "Kha";
        }
        if (diem == 8) {
            return "Gioi";
        }
        return "Xuat sac";
    }

    public String getMa() {
        return ma;
    }

    public String getHoTen() {
        return hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public int getDiem() {
        return diem;
    }

    @Override
    public String toString() {
        return ma + " " + hoTen + " " + tuoi + " " + diem + " " + xepLoai();
    }
}
