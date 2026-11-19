package J05070;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class CauLacBo05070 {
    private String ma;
    private String ten;
    private long giaVe;

    public CauLacBo05070(String ma, String ten, long giaVe) {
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

class KetQuaTranDau05070 {
    private String maTran;
    private String tenDoi;
    private long doanhThu;

    public KetQuaTranDau05070(String maTran, String tenDoi, long doanhThu) {
        this.maTran = maTran;
        this.tenDoi = tenDoi;
        this.doanhThu = doanhThu;
    }

    public String getTenDoi() {
        return tenDoi;
    }

    public long getDoanhThu() {
        return doanhThu;
    }

    @Override
    public String toString() {
        return maTran + " " + tenDoi + " " + doanhThu;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Map<String, CauLacBo05070> dsClb = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long giaVe = Long.parseLong(sc.nextLine().trim());
            dsClb.put(ma, new CauLacBo05070(ma, ten, giaVe));
        }
        int m = Integer.parseInt(sc.nextLine().trim());
        List<KetQuaTranDau05070> ketQua = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            String maTran = parts[0];
            long soCoDong = Long.parseLong(parts[1]);
            CauLacBo05070 clb = dsClb.get(maTran.substring(1, 3));
            ketQua.add(new KetQuaTranDau05070(maTran, clb.getTen(), soCoDong * clb.getGiaVe()));
        }
        ketQua.sort(Comparator.comparingLong(KetQuaTranDau05070::getDoanhThu).reversed()
                .thenComparing(KetQuaTranDau05070::getTenDoi));
        for (KetQuaTranDau05070 kq : ketQua) {
            System.out.println(kq);
        }
    }
}
