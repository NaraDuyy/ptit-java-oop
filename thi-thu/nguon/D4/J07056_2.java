import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

// Lop cha: phan chung cua moi ho su dung dien
abstract class HoGiaDinh {
    protected String ma;
    protected String ten;
    protected long dau;
    protected long cuoi;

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

// Ho san xuat: dinh muc 0 nen toan bo so dien la vuot, ghi de don gia va thue
class HoLoaiD extends HoGiaDinh {
    public HoLoaiD(String ma, String ten, long dau, long cuoi) {
        super(ma, ten, dau, cuoi);
    }

    @Override
    public long getDinhMuc() {
        return 0;
    }

    @Override
    public long getVuotDinhMuc() {
        return getSoDien() * 1500;
    }

    @Override
    public long getThue() {
        return getVuotDinhMuc() * 10 / 100;
    }
}

public class Main {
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
            else if (a[0].equals("C")) ds.add(new HoLoaiC(ma, ten, dau, cuoi));
            else ds.add(new HoLoaiD(ma, ten, dau, cuoi));
        }

        // tong tien giam dan, bang nhau thi giu nguyen thu tu ma tang dan
        ds.sort(Comparator.comparing(HoGiaDinh::getTong).reversed());

        long tongThue = 0;
        for (HoGiaDinh x : ds) {
            System.out.println(x);
            tongThue += x.getThue();
        }
        System.out.println("Tong thue: " + tongThue);
    }
}
