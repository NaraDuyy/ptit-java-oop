package J05048;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class TheoDoi05048 {
    private String maHang;
    private long soLuongNhap;

    public TheoDoi05048(String maHang, long soLuongNhap) {
        this.maHang = maHang;
        this.soLuongNhap = soLuongNhap;
    }

    public long getSoLuongXuat() {
        long heSo = maHang.charAt(0) == 'A' ? 60 : 70;
        return (soLuongNhap * heSo + 50) / 100;
    }

    public long getDonGia() {
        return maHang.charAt(maHang.length() - 1) == 'Y' ? 110000 : 135000;
    }

    public long getTien() {
        return getSoLuongXuat() * getDonGia();
    }

    public long getThue() {
        char dau = maHang.charAt(0);
        char cuoi = maHang.charAt(maHang.length() - 1);
        long phanTram;
        if (dau == 'A') {
            phanTram = cuoi == 'Y' ? 8 : 11;
        } else {
            phanTram = cuoi == 'Y' ? 17 : 22;
        }
        return getTien() * phanTram / 100;
    }

    @Override
    public String toString() {
        return String.format("%s %d %d %d %d %d", maHang, soLuongNhap, getSoLuongXuat(), getDonGia(), getTien(), getThue());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<TheoDoi05048> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String maHang = sc.nextLine().trim();
            long soLuongNhap = Long.parseLong(sc.nextLine().trim());
            ds.add(new TheoDoi05048(maHang, soLuongNhap));
        }
        for (TheoDoi05048 td : ds) {
            System.out.println(td);
        }
    }
}
