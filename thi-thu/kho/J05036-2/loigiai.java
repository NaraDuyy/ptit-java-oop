import java.util.ArrayList;
import java.util.Scanner;

class MatHang {
    private String ma, ten, donVi;
    private long donGia, soLuong;

    public MatHang(int stt, String ten, String donVi, long donGia, long soLuong) {
        this.ma = String.format("MH%02d", stt);
        this.ten = ten;
        this.donVi = donVi;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getMa() {
        return ma;
    }

    public long getPhi() {
        long tienHang = donGia * soLuong;
        // don gia la boi cua 1000 nen chia 100 luon het
        if (tienHang >= 10000000) return tienHang * 3 / 100;
        return tienHang * 5 / 100;
    }

    public long getThanhTien() {
        return donGia * soLuong + getPhi();
    }

    public long getGiaBan() {
        return Math.round(getThanhTien() * 102 / 100.0);
    }

    // Math.ceil: lam tron len. Chia 100, lam tron len roi nhan lai 100
    public long getGiaBanLe() {
        double giaLe = (double) getGiaBan() / soLuong;
        return (long) Math.ceil(giaLe / 100) * 100;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + donVi + " " + getPhi() + " " + getThanhTien() + " " + getGiaBan() + " " + getGiaBanLe();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<MatHang> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine().trim();
            String donVi = sc.nextLine().trim();
            long donGia = Long.parseLong(sc.nextLine().trim());
            long soLuong = Long.parseLong(sc.nextLine().trim());
            ds.add(new MatHang(i, ten, donVi, donGia, soLuong));
        }

        long tong = 0;
        MatHang max = ds.get(0);
        for (MatHang mh : ds) {
            System.out.println(mh);
            tong += mh.getGiaBan();
            // dung dau > nen khi bang nhau se giu ma nho hon
            if (mh.getGiaBan() > max.getGiaBan()) max = mh;
        }
        System.out.println("Tong gia ban: " + tong);
        System.out.println("Gia ban lon nhat: " + max.getMa());
    }
}
