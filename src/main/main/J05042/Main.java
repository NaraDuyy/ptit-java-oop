package J05042;

import java.util.Arrays;
import java.util.Scanner;

class XepHang05042 {
    private String ten;
    private int soBaiDung;
    private long soLuotSubmit;

    public XepHang05042(String ten, int soBaiDung, long soLuotSubmit) {
        this.ten = ten;
        this.soBaiDung = soBaiDung;
        this.soLuotSubmit = soLuotSubmit;
    }

    public String getTen() {
        return ten;
    }

    public int getSoBaiDung() {
        return soBaiDung;
    }

    public long getSoLuotSubmit() {
        return soLuotSubmit;
    }

    @Override
    public String toString() {
        return String.format("%s %d %d", ten, soBaiDung, soLuotSubmit);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        XepHang05042[] ds = new XepHang05042[n];
        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine().trim();
            String[] p = sc.nextLine().trim().split("\\s+");
            ds[i] = new XepHang05042(ten, Integer.parseInt(p[0]), Long.parseLong(p[1]));
        }
        Arrays.sort(ds, (a, b) -> {
            if (a.getSoBaiDung() != b.getSoBaiDung()) {
                return Integer.compare(b.getSoBaiDung(), a.getSoBaiDung());
            }
            if (a.getSoLuotSubmit() != b.getSoLuotSubmit()) {
                return Long.compare(a.getSoLuotSubmit(), b.getSoLuotSubmit());
            }
            return a.getTen().compareTo(b.getTen());
        });
        for (XepHang05042 x : ds) {
            System.out.println(x);
        }
    }
}
