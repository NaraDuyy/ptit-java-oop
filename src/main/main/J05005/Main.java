package J05005;

import java.util.ArrayList;
import java.util.Scanner;

class SinhVien05005 {
    private String maSV;
    private String hoTen;
    private String ngaySinh;
    private String lop;
    private double gpa;

    public SinhVien05005() {
        this.maSV = "";
        this.hoTen = "";
        this.ngaySinh = "";
        this.lop = "";
        this.gpa = 0;
    }

    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getLop() {
        return lop;
    }

    public void setLop(String lop) {
        this.lop = lop;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public static String chuanHoaTen(String ten) {
        String[] words = ten.trim().toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1));
        }
        return sb.toString();
    }

    public static String chuanHoaNgay(String ngay) {
        String[] temp = ngay.split("/");
        return String.format("%02d/%02d/%s", Integer.parseInt(temp[0].trim()), Integer.parseInt(temp[1].trim()), temp[2].trim());
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s %.2f", maSV, hoTen, lop, ngaySinh, gpa);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<SinhVien05005> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            SinhVien05005 sv = new SinhVien05005();
            sv.setMaSV(String.format("B20DCCN%03d", i + 1));
            sv.setHoTen(SinhVien05005.chuanHoaTen(sc.nextLine()));
            sv.setLop(sc.nextLine().trim());
            sv.setNgaySinh(SinhVien05005.chuanHoaNgay(sc.nextLine().trim()));
            sv.setGpa(Double.parseDouble(sc.nextLine().trim()));
            ds.add(sv);
        }
        ds.sort((a, b) -> Double.compare(b.getGpa(), a.getGpa()));
        for (SinhVien05005 sv : ds) {
            System.out.println(sv);
        }
    }
}
