package J07056;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

// Lop cha: phan chung cua moi ho gia dinh
abstract class HoGiaDinh {
    protected String ma, ten;
    protected long dau, cuoi;

    public HoGiaDinh(String ma, String ten, long dau, long cuoi) {
        this.ma = ma;
        this.ten = chuanHoa(ten);
        this.dau = dau;
        this.cuoi = cuoi;
    }

    // Moi lop con tu viet
    public abstract long getDinhMuc();

    private String chuanHoa(String s) {
        String kq = "";
        for (String x : s.trim().toLowerCase().split("\\s+")) {
            kq += x.substring(0, 1).toUpperCase() + x.substring(1) + " ";
        }
        return kq.trim();
    }

    public long getSoDien() {
        return cuoi - dau;
    }

    public long getTrongDinhMuc() {
        return Math.min(getSoDien(), getDinhMuc()) * 450;
    }

    public long getVuotDinhMuc() {
        return Math.max(getSoDien() - getDinhMuc(), 0) * 1000;
    }

    public long getThue() {
        return getVuotDinhMuc() * 5 / 100;
    }

    public long getTong() {
        return getTrongDinhMuc() + getVuotDinhMuc() + getThue();
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + getTrongDinhMuc() + " " + getVuotDinhMuc() + " " + getThue() + " " + getTong();
    }
}

class HoLoaiA extends HoGiaDinh {
    public HoLoaiA(String ma, String ten, long dau, long cuoi) {
        super(ma, ten, dau, cuoi);
    }

    @Override
    public long getDinhMuc() {
        return 100;
    }
}

class HoLoaiB extends HoGiaDinh {
    public HoLoaiB(String ma, String ten, long dau, long cuoi) {
        super(ma, ten, dau, cuoi);
    }

    @Override
    public long getDinhMuc() {
        return 500;
    }
}

class HoLoaiC extends HoGiaDinh {
    public HoLoaiC(String ma, String ten, long dau, long cuoi) {
        super(ma, ten, dau, cuoi);
    }

    @Override
    public long getDinhMuc() {
        return 200;
    }
}

public class KeThua {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<HoGiaDinh> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ma = String.format("KH%02d", i);
            String ten = sc.nextLine();
            String[] a = sc.nextLine().trim().split("\\s+");
            long dau = Long.parseLong(a[1]);
            long cuoi = Long.parseLong(a[2]);

            if (a[0].equals("A")) ds.add(new HoLoaiA(ma, ten, dau, cuoi));
            else if (a[0].equals("B")) ds.add(new HoLoaiB(ma, ten, dau, cuoi));
            else ds.add(new HoLoaiC(ma, ten, dau, cuoi));
        }

        ds.sort(Comparator.comparing(HoGiaDinh::getTong).reversed()); // giam dan theo tong tien
        for (HoGiaDinh x : ds) System.out.println(x);
    }
}
