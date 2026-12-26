import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class SanPham {
    private String ma, ten;
    private long gia;
    private int baoHanh;

    public SanPham(String ma, String ten, long gia, int baoHanh) {
        this.ma = ma;
        this.ten = ten;
        this.gia = gia;
        this.baoHanh = baoHanh;
    }

    public String getMa() {
        return ma;
    }

    public long getGia() {
        return gia;
    }

    public int getBaoHanh() {
        return baoHanh;
    }
}

class KhachHang {
    // MM viet hoa la thang (mm viet thuong la phut)
    public static final DateTimeFormatter DF = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private String ma, ten, diaChi;
    private SanPham sp;
    private long soLuong;
    private LocalDate ngayMua;

    public KhachHang(String ma, String ten, String diaChi, SanPham sp, long soLuong, String ngayMua) {
        this.ma = ma;
        this.ten = ten;
        this.diaChi = diaChi;
        this.sp = sp;
        this.soLuong = soLuong;
        this.ngayMua = LocalDate.parse(ngayMua, DF);
    }

    public String getMa() {
        return ma;
    }

    public LocalDate getHetHan() {
        return ngayMua.plusMonths(sp.getBaoHanh());
    }

    public boolean conHan(LocalDate ngayKiemTra) {
        return !ngayKiemTra.isAfter(getHetHan());
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + diaChi + " " + sp.getMa() + " " + soLuong * sp.getGia()
                + " " + getHetHan().format(DF);
    }
}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MUAHANG.in"));
        HashMap<String, SanPham> dsSP = new HashMap<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long gia = Long.parseLong(sc.nextLine().trim());
            int baoHanh = Integer.parseInt(sc.nextLine().trim());
            dsSP.put(ma, new SanPham(ma, ten, gia, baoHanh));
        }

        ArrayList<KhachHang> ds = new ArrayList<>();
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= m; i++) {
            String ten = sc.nextLine().trim();
            String diaChi = sc.nextLine().trim();
            SanPham sp = dsSP.get(sc.nextLine().trim());
            long soLuong = Long.parseLong(sc.nextLine().trim());
            String ngayMua = sc.nextLine().trim();
            ds.add(new KhachHang(String.format("KH%02d", i), ten, diaChi, sp, soLuong, ngayMua));
        }
        LocalDate ngayKiemTra = LocalDate.parse(sc.nextLine().trim(), KhachHang.DF);

        ds.sort(Comparator.comparing(KhachHang::getHetHan).thenComparing(KhachHang::getMa));

        int dem = 0;
        for (KhachHang kh : ds) {
            if (kh.conHan(ngayKiemTra)) {
                System.out.println(kh + " CON HAN");
                dem++;
            } else {
                System.out.println(kh + " HET HAN");
            }
        }
        System.out.println("So khach con bao hanh: " + dem);
    }
}
