package J05024;

import java.util.ArrayList;
import java.util.Scanner;

class SinhVien05024 {
    private String maSinhVien;
    private String hoTen;
    private String lop;
    private String email;

    public SinhVien05024(String maSinhVien, String hoTen, String lop, String email) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        this.lop = lop;
        this.email = email;
    }

    public String getMaSinhVien() {
        return maSinhVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public String getLop() {
        return lop;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s", maSinhVien, hoTen, lop, email);
    }
}

public class Main {
    static String maNganh(String nganh) {
        String s = nganh.toLowerCase().replace(" ", "");
        if (s.equals("ketoan")) {
            return "DCKT";
        }
        if (s.equals("congnghethongtin")) {
            return "DCCN";
        }
        if (s.equals("antoanthongtin")) {
            return "DCAT";
        }
        if (s.equals("vienthong")) {
            return "DCVT";
        }
        if (s.equals("dientu")) {
            return "DCDT";
        }
        return "";
    }

    static boolean thuocNganh(SinhVien05024 sv, String code) {
        if (code.isEmpty() || !sv.getMaSinhVien().contains(code)) {
            return false;
        }
        boolean coLoaiE = code.equals("DCCN") || code.equals("DCAT");
        return !(coLoaiE && sv.getLop().toUpperCase().startsWith("E"));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<SinhVien05024> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String hoTen = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            ds.add(new SinhVien05024(ma, hoTen, lop, email));
        }
        int q = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < q; i++) {
            String nganh = sc.nextLine().trim();
            String code = maNganh(nganh);
            System.out.println("DANH SACH SINH VIEN NGANH " + nganh.toUpperCase() + ":");
            for (SinhVien05024 sv : ds) {
                if (thuocNganh(sv, code)) {
                    System.out.println(sv);
                }
            }
        }
        sc.close();
    }
}
