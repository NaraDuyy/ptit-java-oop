package J05051;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class KhachHang05051 {
    private String ma;
    private String loaiSd;
    private long chiSoCu;
    private long chiSoMoi;
    private int heSo;
    private long thanhTien;
    private long phuTroi;
    private long tongTien;

    public KhachHang05051(int stt, String loaiSd, long chiSoCu, long chiSoMoi) {
        this.ma = String.format("KH%02d", stt);
        this.loaiSd = loaiSd;
        this.chiSoCu = chiSoCu;
        this.chiSoMoi = chiSoMoi;
        this.heSo = layHeSo(loaiSd);
        long soDien = chiSoMoi - chiSoCu;
        this.thanhTien = soDien * heSo * 550;
        this.phuTroi = tinhPhuTroi(soDien, thanhTien);
        this.tongTien = thanhTien + phuTroi;
    }

    private static int layHeSo(String loaiSd) {
        switch (loaiSd) {
            case "KD":
                return 3;
            case "NN":
                return 5;
            case "TT":
                return 4;
            default:
                return 2;
        }
    }

    private static long tinhPhuTroi(long soDien, long thanhTien) {
        if (soDien < 50) {
            return 0;
        }
        if (soDien <= 100) {
            return (thanhTien * 35 + 50) / 100;
        }
        return thanhTien;
    }

    public String getMa() {
        return ma;
    }

    public int getHeSo() {
        return heSo;
    }

    public long getThanhTien() {
        return thanhTien;
    }

    public long getPhuTroi() {
        return phuTroi;
    }

    public long getTongTien() {
        return tongTien;
    }

    @Override
    public String toString() {
        return String.format("%s %d %d %d %d", ma, heSo, thanhTien, phuTroi, tongTien);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<KhachHang05051> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String loaiSd = sc.next();
            long chiSoCu = sc.nextLong();
            long chiSoMoi = sc.nextLong();
            ds.add(new KhachHang05051(i, loaiSd, chiSoCu, chiSoMoi));
        }
        ds.sort(Comparator.comparingLong(KhachHang05051::getTongTien).reversed());
        for (KhachHang05051 kh : ds) {
            System.out.println(kh);
        }
    }
}
