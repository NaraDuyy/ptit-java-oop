import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

// Lop cha: phan chung cua moi don hang
abstract class DonHang {
    protected String ma;
    protected long soLuong;

    public DonHang(String ma, long soLuong) {
        this.ma = ma;
        this.soLuong = soLuong;
    }

    // Moi lop con tu viet
    public abstract long getDonGia();

    // Thue tinh theo phan nghin: 3% = 30, 3.5% = 35 (tranh so thuc)
    public abstract long getThueSuat();

    // Phi moi truong tren 1 don vi
    public abstract long getPhiMoiTruong();

    public String getHang() {
        if (ma.endsWith("BP")) return "British Petro";
        if (ma.endsWith("ES")) return "Esso";
        if (ma.endsWith("SH")) return "Shell";
        if (ma.endsWith("CA")) return "Castrol";
        if (ma.endsWith("MO")) return "Mobil";
        return "Trong Nuoc";
    }

    public long getTienHang() {
        return getDonGia() * soLuong;
    }

    public long getThue() {
        if (ma.endsWith("TN")) return 0; // hang trong nuoc khong chiu thue
        return getTienHang() * getThueSuat() / 1000;
    }

    public long getTongPhi() {
        return getPhiMoiTruong() * soLuong;
    }

    public long getThanhTien() {
        return getTienHang() + getThue() + getTongPhi();
    }

    public String getMa() {
        return ma;
    }

    @Override
    public String toString() {
        return ma + " " + getHang() + " " + getDonGia() + " " + getThue() + " " + getTongPhi() + " " + getThanhTien();
    }
}

class Xang extends DonHang {
    public Xang(String ma, long soLuong) {
        super(ma, soLuong);
    }

    @Override
    public long getDonGia() {
        return 128000;
    }

    @Override
    public long getThueSuat() {
        return 30;
    }

    @Override
    public long getPhiMoiTruong() {
        return 1000;
    }
}

class Dau extends DonHang {
    public Dau(String ma, long soLuong) {
        super(ma, soLuong);
    }

    @Override
    public long getDonGia() {
        return 11200;
    }

    @Override
    public long getThueSuat() {
        return 35;
    }

    @Override
    public long getPhiMoiTruong() {
        return 500;
    }
}

class Nhot extends DonHang {
    public Nhot(String ma, long soLuong) {
        super(ma, soLuong);
    }

    @Override
    public long getDonGia() {
        return 9700;
    }

    @Override
    public long getThueSuat() {
        return 20;
    }

    @Override
    public long getPhiMoiTruong() {
        return 300;
    }
}

class Gas extends DonHang {
    public Gas(String ma, long soLuong) {
        super(ma, soLuong);
    }

    @Override
    public long getDonGia() {
        return 25000;
    }

    @Override
    public long getThueSuat() {
        return 50;
    }

    @Override
    public long getPhiMoiTruong() {
        return 0;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<DonHang> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.next();
            long soLuong = sc.nextLong();
            if (ma.startsWith("X")) ds.add(new Xang(ma, soLuong));
            else if (ma.startsWith("D")) ds.add(new Dau(ma, soLuong));
            else if (ma.startsWith("N")) ds.add(new Nhot(ma, soLuong));
            else ds.add(new Gas(ma, soLuong));
        }

        // thanh tien giam dan, bang nhau thi ma tang dan
        ds.sort(Comparator.comparing(DonHang::getThanhTien).reversed().thenComparing(DonHang::getMa));

        long tongThue = 0;
        for (DonHang x : ds) {
            System.out.println(x);
            tongThue += x.getThue();
        }
        System.out.println("Tong thue: " + tongThue);
    }
}
