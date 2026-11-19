package J05003;

import java.util.Scanner;

class SinhVien05003 {
    private String maSV;
    private String hoTen;
    private String ngaySinh;
    private String lop;
    private double gpa;

    public SinhVien05003() {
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
        SinhVien05003[] ds = new SinhVien05003[n];
        for (int i = 0; i < n; i++) {
            SinhVien05003 sv = new SinhVien05003();
            sv.setMaSV(String.format("B20DCCN%03d", i + 1));
            sv.setHoTen(sc.nextLine().trim());
            sv.setLop(sc.nextLine().trim());
            sv.setNgaySinh(SinhVien05003.chuanHoaNgay(sc.nextLine().trim()));
            sv.setGpa(Double.parseDouble(sc.nextLine().trim()));
            ds[i] = sv;
        }
        for (SinhVien05003 sv : ds) {
            System.out.println(sv);
        }
    }
}
