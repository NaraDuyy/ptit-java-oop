package J05015;

import java.util.ArrayList;
import java.util.Scanner;

class CuaRo05015 {
    private static final int BAT_DAU = 6 * 60;
    private static final double QUANG_DUONG = 120;

    private String ma;
    private String ten;
    private String donVi;
    private int phut;
    private long tocDo;

    public CuaRo05015(String ten, String donVi, String gioDen) {
        this.ten = ten;
        this.donVi = donVi;
        String[] t = gioDen.split(":");
        int tongPhut = Integer.parseInt(t[0].trim()) * 60 + Integer.parseInt(t[1].trim());
        this.phut = tongPhut - BAT_DAU;
        this.tocDo = Math.round(QUANG_DUONG * 60 / phut);
        this.ma = vietTat(donVi) + vietTat(ten);
    }

    private static String vietTat(String s) {
        StringBuilder sb = new StringBuilder();
        for (String w : s.trim().split("\\s+")) {
            sb.append(Character.toUpperCase(w.charAt(0)));
        }
        return sb.toString();
    }

    public int getPhut() {
        return phut;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %d Km/h", ma, ten, donVi, tocDo);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<CuaRo05015> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine().trim();
            String donVi = sc.nextLine().trim();
            String gioDen = sc.nextLine().trim();
            ds.add(new CuaRo05015(ten, donVi, gioDen));
        }
        ds.sort((a, b) -> Integer.compare(a.getPhut(), b.getPhut()));
        for (CuaRo05015 cr : ds) {
            System.out.println(cr);
        }
    }
}
