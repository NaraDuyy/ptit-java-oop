import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

// Lop cha: phan chung cua moi mat hang
abstract class MatHang {
    protected String ma;
    protected long nhap;

    public MatHang(String ma, long nhap) {
        this.ma = ma;
        this.nhap = nhap;
    }

    // Moi lop con tu viet
    public abstract String getNhom();

    public abstract long getXuat();

    public abstract long getPhanTramThue();

    public boolean cuoiLaY() {
        return ma.endsWith("Y");
    }

    public long getDonGia() {
        if (cuoiLaY()) return 110000;
        return 135000;
    }

    public long getTien() {
        return getXuat() * getDonGia();
    }

    public long getThue() {
        return getTien() * getPhanTramThue() / 100;
    }

    public String getMa() {
        return ma;
    }

    @Override
    public String toString() {
        return ma + " " + nhap + " " + getXuat() + " " + getDonGia() + " " + getTien() + " " + getThue();
    }
}

class HangA extends MatHang {
    public HangA(String ma, long nhap) {
        super(ma, nhap);
    }

    @Override
    public String getNhom() {
        return "A";
    }

    @Override
    public long getXuat() {
        return Math.round(nhap * 60 / 100.0);
    }

    @Override
    public long getPhanTramThue() {
        if (cuoiLaY()) return 8;
        return 11;
    }
}

class HangB extends MatHang {
    public HangB(String ma, long nhap) {
        super(ma, nhap);
    }

    @Override
    public String getNhom() {
        return "B";
    }

    @Override
    public long getXuat() {
        return Math.round(nhap * 70 / 100.0);
    }

    @Override
    public long getPhanTramThue() {
        if (cuoiLaY()) return 17;
        return 22;
    }
}

class HangC extends MatHang {
    public HangC(String ma, long nhap) {
        super(ma, nhap);
    }

    @Override
    public String getNhom() {
        return "C";
    }

    @Override
    public long getXuat() {
        return Math.round(nhap * 80 / 100.0);
    }

    @Override
    public long getPhanTramThue() {
        if (cuoiLaY()) return 5;
        return 9;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<MatHang> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.next();
            long nhap = sc.nextLong();
            if (ma.startsWith("A")) ds.add(new HangA(ma, nhap));
            else if (ma.startsWith("B")) ds.add(new HangB(ma, nhap));
            else ds.add(new HangC(ma, nhap));
        }

        // thue giam dan, bang nhau thi ma tang dan
        ds.sort(Comparator.comparing(MatHang::getThue).reversed().thenComparing(MatHang::getMa));

        String[] cacNhom = {"A", "B", "C"};
        for (String nhom : cacNhom) {
            int dem = 0;
            for (MatHang x : ds) {
                if (x.getNhom().equals(nhom)) dem++;
            }
            System.out.println("Nhom " + nhom + ": " + dem + " mat hang");
            for (MatHang x : ds) {
                if (x.getNhom().equals(nhom)) System.out.println(x);
            }
        }
    }
}
