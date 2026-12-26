import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

// Lop cha: phan chung cua moi khach hang
abstract class KhachHang {
    protected String ma;
    protected long cu;
    protected long moi;

    public KhachHang(String ma, long cu, long moi) {
        this.ma = ma;
        this.cu = cu;
        this.moi = moi;
    }

    // Moi lop con tu viet
    public abstract int getHeSo();

    public long getSoDien() {
        return moi - cu;
    }

    public long getThanhTien() {
        return getSoDien() * getHeSo() * 550;
    }

    public long getPhuTroi() {
        if (getSoDien() < 50) return 0;
        if (getSoDien() <= 100) return Math.round(getThanhTien() * 35 / 100.0);
        return getThanhTien();
    }

    public long getTongTien() {
        return getThanhTien() + getPhuTroi();
    }

    @Override
    public String toString() {
        return ma + " " + getHeSo() + " " + getThanhTien() + " " + getPhuTroi() + " " + getTongTien();
    }
}

class KinhDoanh extends KhachHang {
    public KinhDoanh(String ma, long cu, long moi) {
        super(ma, cu, moi);
    }

    @Override
    public int getHeSo() {
        return 3;
    }
}

class NongNghiep extends KhachHang {
    public NongNghiep(String ma, long cu, long moi) {
        super(ma, cu, moi);
    }

    @Override
    public int getHeSo() {
        return 5;
    }
}

// Loai TT
class KhachTT extends KhachHang {
    public KhachTT(String ma, long cu, long moi) {
        super(ma, cu, moi);
    }

    @Override
    public int getHeSo() {
        return 4;
    }
}

class CongNghiep extends KhachHang {
    public CongNghiep(String ma, long cu, long moi) {
        super(ma, cu, moi);
    }

    @Override
    public int getHeSo() {
        return 2;
    }
}

// Gia dinh: co cach tinh phu troi rieng
class GiaDinh extends KhachHang {
    public GiaDinh(String ma, long cu, long moi) {
        super(ma, cu, moi);
    }

    @Override
    public int getHeSo() {
        return 1;
    }

    @Override
    public long getPhuTroi() {
        if (getSoDien() <= 100) return 0;
        return getThanhTien() * 20 / 100;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<KhachHang> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ma = String.format("KH%02d", i);
            String loai = sc.next();
            long cu = sc.nextLong();
            long moi = sc.nextLong();

            if (loai.equals("KD")) ds.add(new KinhDoanh(ma, cu, moi));
            else if (loai.equals("NN")) ds.add(new NongNghiep(ma, cu, moi));
            else if (loai.equals("TT")) ds.add(new KhachTT(ma, cu, moi));
            else if (loai.equals("CN")) ds.add(new CongNghiep(ma, cu, moi));
            else ds.add(new GiaDinh(ma, cu, moi));
        }

        // tong tien giam dan, bang nhau thi giu nguyen thu tu ma tang dan
        ds.sort(Comparator.comparing(KhachHang::getTongTien).reversed());

        long tong = 0;
        for (KhachHang kh : ds) {
            System.out.println(kh);
            tong += kh.getTongTien();
        }
        System.out.println("Tong cong: " + tong);
    }
}
