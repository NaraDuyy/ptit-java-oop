package J05081;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class MatHang05081 {
    private String ma;
    private String ten;
    private String donViTinh;
    private long giaMua;
    private long giaBan;

    public MatHang05081(String ma, String ten, String donViTinh, long giaMua, long giaBan) {
        this.ma = ma;
        this.ten = ten;
        this.donViTinh = donViTinh;
        this.giaMua = giaMua;
        this.giaBan = giaBan;
    }

    public String getMa() {
        return ma;
    }

    public long getLoiNhuan() {
        return giaBan - giaMua;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %d %d %d", ma, ten, donViTinh, giaMua, giaBan, getLoiNhuan());
    }
}

public class Main {
    private static String dong(Scanner sc) {
        String s;
        do {
            s = sc.nextLine().trim();
        } while (s.isEmpty());
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = Integer.parseInt(dong(sc));
        List<MatHang05081> danhSach = new ArrayList<>();
        for (int i = 1; i <= m; i++) {
            String ma = String.format("MH%03d", i);
            String ten = dong(sc);
            String donViTinh = dong(sc);
            long giaMua = Long.parseLong(dong(sc));
            long giaBan = Long.parseLong(dong(sc));
            danhSach.add(new MatHang05081(ma, ten, donViTinh, giaMua, giaBan));
        }
        danhSach.sort(Comparator.comparingLong(MatHang05081::getLoiNhuan).reversed()
                .thenComparing(MatHang05081::getMa));
        for (MatHang05081 mh : danhSach) {
            System.out.println(mh);
        }
    }
}
