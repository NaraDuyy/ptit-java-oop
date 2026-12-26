import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class CuaRo {
    private String ma, ten, donVi;
    private int phut; // thoi gian dua tinh bang phut

    public CuaRo(String ma, String ten, String donVi, int phut) {
        this.ma = ma;
        this.ten = ten;
        this.donVi = donVi;
        this.phut = phut;
    }

    public String getMa() {
        return ma;
    }

    public int getPhut() {
        return phut;
    }

    public long getVanToc() {
        return Math.round(120 / (phut / 60.0));
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + donVi + " " + getVanToc() + " Km/h";
    }
}

public class Main {
    // ghep chu cai dau cua cac tu
    static String vietTat(String s) {
        String kq = "";
        for (String tu : s.split("\\s+")) kq += tu.charAt(0);
        return kq;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<CuaRo> ds = new ArrayList<>();
        HashMap<String, Integer> dem = new HashMap<>(); // ma goc -> so nguoi da dung ma nay
        int loai = 0;
        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine().trim();
            String donVi = sc.nextLine().trim();
            String[] t = sc.nextLine().trim().split(":");
            int phut = Integer.parseInt(t[0]) * 60 + Integer.parseInt(t[1]) - 6 * 60;

            String ma = vietTat(donVi) + vietTat(ten);
            int lan = dem.getOrDefault(ma, 0) + 1;
            dem.put(ma, lan);
            if (lan > 1) ma = ma + lan;

            if (phut > 240) loai++;
            else ds.add(new CuaRo(ma, ten, donVi, phut));
        }

        ds.sort(Comparator.comparing(CuaRo::getPhut).thenComparing(CuaRo::getMa));
        for (CuaRo x : ds) System.out.println(x);
        System.out.println("Bi loai: " + loai);
    }
}
