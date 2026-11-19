package J07059;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("CATHI.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        List<CaThi> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ngay = sc.nextLine().trim();
            String gio = sc.nextLine().trim();
            String phong = sc.nextLine().trim();
            ds.add(new CaThi(i, ngay, gio, phong));
        }
        sc.close();
        ds.sort(Comparator.comparing(CaThi::getThoiGian).thenComparing(CaThi::getMa));
        for (CaThi ct : ds) {
            System.out.println(ct);
        }
    }
}

class CaThi {
    private String ma;
    private String ngay;
    private String gio;
    private String phong;
    private java.time.LocalDateTime thoiGian;

    public CaThi(int stt, String ngay, String gio, String phong) {
        this.ma = String.format("C%03d", stt);
        this.ngay = ngay;
        this.gio = gio;
        this.phong = phong;
        this.thoiGian = java.time.LocalDateTime.parse(ngay + " " + gio,
                java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    public String getMa() {
        return ma;
    }

    public String getNgay() {
        return ngay;
    }

    public String getGio() {
        return gio;
    }

    public String getPhong() {
        return phong;
    }

    public java.time.LocalDateTime getThoiGian() {
        return thoiGian;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s", ma, ngay, gio, phong);
    }
}
