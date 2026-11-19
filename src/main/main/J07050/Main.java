package J07050;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class MatHang {
    private String ma;
    private String ten;
    private String nhom;
    private double giaMua;
    private double giaBan;

    public MatHang(String ma, String ten, String nhom, double giaMua, double giaBan) {
        this.ma = ma;
        this.ten = ten;
        this.nhom = nhom;
        this.giaMua = giaMua;
        this.giaBan = giaBan;
    }

    public double getLoiNhuan() {
        return giaBan - giaMua;
    }

    @Override
    public String toString() {
        return String.format(java.util.Locale.US, "%s %s %s %.2f", ma, ten, nhom, getLoiNhuan());
    }
}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MATHANG.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        List<MatHang> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine().trim();
            String nhom = sc.nextLine().trim();
            double giaMua = Double.parseDouble(sc.nextLine().trim());
            double giaBan = Double.parseDouble(sc.nextLine().trim());
            ds.add(new MatHang(String.format("MH%02d", i), ten, nhom, giaMua, giaBan));
        }
        ds.sort((a, b) -> Double.compare(b.getLoiNhuan(), a.getLoiNhuan()));
        for (MatHang mh : ds) {
            System.out.println(mh);
        }
        sc.close();
    }
}
