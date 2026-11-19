package J07028;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner mh = new Scanner(new File("MONHOC.in"));
        int m = Integer.parseInt(mh.nextLine().trim());
        for (int i = 0; i < m; i++) {
            mh.nextLine();
        }
        Scanner gv = new Scanner(new File("GIANGVIEN.in"));
        int n = Integer.parseInt(gv.nextLine().trim());
        LinkedHashMap<String, GiangVien> map = new LinkedHashMap<>();
        for (int i = 0; i < n; i++) {
            String line = gv.nextLine().trim();
            int p = line.indexOf(' ');
            String ma = line.substring(0, p);
            String ten = line.substring(p + 1).trim();
            map.put(ma, new GiangVien(ma, ten));
        }
        Scanner gc = new Scanner(new File("GIOCHUAN.in"));
        int k = Integer.parseInt(gc.nextLine().trim());
        for (int i = 0; i < k; i++) {
            String ma = gc.next();
            gc.next();
            double gio = Double.parseDouble(gc.next());
            GiangVien g = map.get(ma);
            if (g != null) {
                g.setGio(g.getGio() + gio);
            }
        }
        for (GiangVien g : map.values()) {
            System.out.println(g);
        }
        mh.close();
        gv.close();
        gc.close();
    }
}

class GiangVien {
    private String ma, ten;
    private double gio;

    public GiangVien(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public double getGio() {
        return gio;
    }

    public void setGio(double gio) {
        this.gio = gio;
    }

    @Override
    public String toString() {
        return ten + " " + String.format("%.2f", gio);
    }
}
