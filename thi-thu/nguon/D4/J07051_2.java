import java.io.File;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

// Lop cha: phan chung cua moi khach hang
abstract class KhachHang {
    protected String ma;
    protected String ten;
    protected String phong;
    protected String ngayDen;
    protected String ngayDi;
    protected long dichVu;

    public KhachHang(String ma, String ten, String phong, String ngayDen, String ngayDi, long dichVu) {
        this.ma = ma;
        this.ten = chuanHoa(ten);
        this.phong = phong;
        this.ngayDen = ngayDen;
        this.ngayDi = ngayDi;
        this.dichVu = dichVu;
    }

    // Moi lop con (moi tang) tu viet
    public abstract long getDonGia();

    private String chuanHoa(String s) {
        String kq = "";
        for (String x : s.trim().toLowerCase().split("\\s+")) {
            kq += x.substring(0, 1).toUpperCase() + x.substring(1) + " ";
        }
        return kq.trim();
    }

    // Doi "5/6/2010" thanh LocalDate, khong can du 2 chu so
    private LocalDate doiNgay(String s) {
        String[] a = s.trim().split("/");
        return LocalDate.of(Integer.parseInt(a[2]), Integer.parseInt(a[1]), Integer.parseInt(a[0]));
    }

    public long getSoNgay() {
        return ChronoUnit.DAYS.between(doiNgay(ngayDen), doiNgay(ngayDi)) + 1; // tinh ca ngay nhan va tra
    }

    public long getTienPhong() {
        return getSoNgay() * getDonGia();
    }

    public long getTienDichVu() {
        return dichVu;
    }

    public long getThanhTien() {
        return getTienPhong() + getTienDichVu();
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + phong + " " + getSoNgay() + " " + getThanhTien();
    }
}

class Tang1 extends KhachHang {
    public Tang1(String ma, String ten, String phong, String ngayDen, String ngayDi, long dichVu) {
        super(ma, ten, phong, ngayDen, ngayDi, dichVu);
    }

    @Override
    public long getDonGia() {
        return 25;
    }
}

class Tang2 extends KhachHang {
    public Tang2(String ma, String ten, String phong, String ngayDen, String ngayDi, long dichVu) {
        super(ma, ten, phong, ngayDen, ngayDi, dichVu);
    }

    @Override
    public long getDonGia() {
        return 34;
    }
}

class Tang3 extends KhachHang {
    public Tang3(String ma, String ten, String phong, String ngayDen, String ngayDi, long dichVu) {
        super(ma, ten, phong, ngayDen, ngayDi, dichVu);
    }

    @Override
    public long getDonGia() {
        return 50;
    }

    @Override
    public long getTienPhong() {
        long tien = getSoNgay() * getDonGia();
        if (getSoNgay() >= 10) return tien * 90 / 100;
        return tien;
    }
}

class Tang4 extends KhachHang {
    public Tang4(String ma, String ten, String phong, String ngayDen, String ngayDi, long dichVu) {
        super(ma, ten, phong, ngayDen, ngayDi, dichVu);
    }

    @Override
    public long getDonGia() {
        return 80;
    }

    @Override
    public long getTienDichVu() {
        return 0; // mien phi dich vu
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<KhachHang> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ma = String.format("KH%02d", i);
            String ten = sc.nextLine();
            String phong = sc.nextLine().trim();
            String den = sc.nextLine();
            String di = sc.nextLine();
            long dichVu = Long.parseLong(sc.nextLine().trim());

            if (phong.startsWith("1")) ds.add(new Tang1(ma, ten, phong, den, di, dichVu));
            else if (phong.startsWith("2")) ds.add(new Tang2(ma, ten, phong, den, di, dichVu));
            else if (phong.startsWith("3")) ds.add(new Tang3(ma, ten, phong, den, di, dichVu));
            else ds.add(new Tang4(ma, ten, phong, den, di, dichVu));
        }

        // thanh tien giam dan, bang nhau thi giu nguyen thu tu ma tang dan
        ds.sort(Comparator.comparing(KhachHang::getThanhTien).reversed());

        long tong = 0;
        for (KhachHang kh : ds) {
            System.out.println(kh);
            tong += kh.getThanhTien();
        }
        System.out.println("Tong thu: " + tong);
    }
}
