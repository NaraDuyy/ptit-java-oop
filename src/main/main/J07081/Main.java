package J07081;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        List<SinhVien> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String hoTen = sc.nextLine().trim();
            String sdt = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            ds.add(new SinhVien(ma, hoTen, sdt, email));
        }
        Collections.sort(ds, SinhVien::soSanh);
        for (SinhVien sv : ds) {
            System.out.println(sv);
        }
        sc.close();
    }
}

class SinhVien {
    private final String ma;
    private final String hoTen;
    private final String sdt;
    private final String email;

    public SinhVien(String ma, String hoTen, String sdt, String email) {
        this.ma = ma;
        this.hoTen = hoTen;
        this.sdt = sdt;
        this.email = email;
    }

    public String getMa() {
        return ma;
    }

    public String getHoTen() {
        return hoTen;
    }

    public String getSdt() {
        return sdt;
    }

    public String getEmail() {
        return email;
    }

    public String getTen() {
        return hoTen.substring(hoTen.lastIndexOf(' ') + 1);
    }

    public String getHoDem() {
        int idx = hoTen.lastIndexOf(' ');
        if (idx < 0) {
            return "";
        }
        return hoTen.substring(0, idx);
    }

    public static int soSanh(SinhVien a, SinhVien b) {
        int c = a.getTen().compareTo(b.getTen());
        if (c != 0) {
            return c;
        }
        c = a.getHoDem().compareTo(b.getHoDem());
        if (c != 0) {
            return c;
        }
        return a.ma.compareTo(b.ma);
    }

    @Override
    public String toString() {
        return ma + " " + hoTen + " " + sdt + " " + email;
    }
}
