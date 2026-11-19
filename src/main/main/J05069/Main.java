package J05069;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class CauLacBo05069 {
    private String ma;
    private String ten;
    private long giaVe;

    public CauLacBo05069(String ma, String ten, long giaVe) {
        this.ma = ma;
        this.ten = ten;
        this.giaVe = giaVe;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public long getGiaVe() {
        return giaVe;
    }
}

class TranDau05069 {
    private String ma;
    private long soCoDong;

    public TranDau05069(String ma, long soCoDong) {
        this.ma = ma;
        this.soCoDong = soCoDong;
    }

    public String getMa() {
        return ma;
    }

    public String getMaClb() {
        return ma.substring(1, 3);
    }

    public long doanhThu(CauLacBo05069 clb) {
        return soCoDong * clb.getGiaVe();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Map<String, CauLacBo05069> dsClb = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long giaVe = Long.parseLong(sc.nextLine().trim());
            dsClb.put(ma, new CauLacBo05069(ma, ten, giaVe));
        }
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < m; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            TranDau05069 td = new TranDau05069(parts[0], Long.parseLong(parts[1]));
            CauLacBo05069 clb = dsClb.get(td.getMaClb());
            System.out.println(td.getMa() + " " + clb.getTen() + " " + td.doanhThu(clb));
        }
    }
}
