import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class CauLacBo {
    private String ma, ten;
    private long giaVe;
    private int soTran = 0;
    private long tongDoanhThu = 0;

    public CauLacBo(String ma, String ten, long giaVe) {
        this.ma = ma;
        this.ten = ten;
        this.giaVe = giaVe;
    }

    // Goi moi khi CLB co them mot tran
    public void themTran(long doanhThu) {
        soTran++;
        tongDoanhThu += doanhThu;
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

    public int getSoTran() {
        return soTran;
    }

    public long getTongDoanhThu() {
        return tongDoanhThu;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + soTran + " " + tongDoanhThu;
    }
}

class TranDau {
    private String ma;
    private CauLacBo clb;
    private long soCoDong;

    public TranDau(String ma, CauLacBo clb, long soCoDong) {
        this.ma = ma;
        this.clb = clb;
        this.soCoDong = soCoDong;
    }

    public String getMa() {
        return ma;
    }

    public String getTenDoi() {
        return clb.getTen();
    }

    public long getDoanhThu() {
        return soCoDong * clb.getGiaVe();
    }

    @Override
    public String toString() {
        return ma + " " + getTenDoi() + " " + getDoanhThu();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        HashMap<String, CauLacBo> dsClb = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long giaVe = Long.parseLong(sc.nextLine().trim());
            dsClb.put(ma, new CauLacBo(ma, ten, giaVe));
        }

        int m = Integer.parseInt(sc.nextLine().trim());
        ArrayList<TranDau> dsTran = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            // ky tu thu 2 va 3 cua ma tran la ma CLB
            CauLacBo clb = dsClb.get(a[0].substring(1, 3));
            TranDau t = new TranDau(a[0], clb, Long.parseLong(a[1]));
            clb.themTran(t.getDoanhThu());
            dsTran.add(t);
        }

        dsTran.sort(Comparator.comparing(TranDau::getDoanhThu).reversed()
                .thenComparing(TranDau::getTenDoi)
                .thenComparing(TranDau::getMa));
        for (TranDau t : dsTran) System.out.println(t);

        System.out.println("TONG HOP:");
        ArrayList<CauLacBo> ds = new ArrayList<>(dsClb.values());
        ds.sort(Comparator.comparing(CauLacBo::getTongDoanhThu).reversed()
                .thenComparing(CauLacBo::getMa));
        for (CauLacBo c : ds) {
            if (c.getSoTran() > 0) System.out.println(c);
        }
    }
}
