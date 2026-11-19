package J05071;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class TinhThanh05071 {
    private String maVung;
    private String ten;
    private long gia;

    public TinhThanh05071(String maVung, String ten, long gia) {
        this.maVung = maVung;
        this.ten = ten;
        this.gia = gia;
    }

    public String getMaVung() {
        return maVung;
    }

    public String getTen() {
        return ten;
    }

    public long getGia() {
        return gia;
    }
}

class CuocGoi05071 {
    private String thueBao;
    private int batDau;
    private int ketThuc;

    public CuocGoi05071(String thueBao, String batDau, String ketThuc) {
        this.thueBao = thueBao;
        this.batDau = chuyenPhut(batDau);
        this.ketThuc = chuyenPhut(ketThuc);
    }

    private static int chuyenPhut(String gio) {
        String[] p = gio.split(":");
        return Integer.parseInt(p[0]) * 60 + Integer.parseInt(p[1]);
    }

    public boolean laLienTinh() {
        return thueBao.charAt(0) == '0';
    }

    public String getMaVungGoi() {
        return thueBao.substring(1, 3);
    }

    public String getThueBao() {
        return thueBao;
    }

    public int soPhutThuc() {
        return ketThuc - batDau;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Map<String, TinhThanh05071> dsTinh = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String maVung = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long gia = Long.parseLong(sc.nextLine().trim());
            dsTinh.put(maVung, new TinhThanh05071(maVung, ten, gia));
        }
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < m; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            CuocGoi05071 cg = new CuocGoi05071(parts[0], parts[1], parts[2]);
            if (cg.laLienTinh()) {
                TinhThanh05071 tinh = dsTinh.get(cg.getMaVungGoi());
                int phut = cg.soPhutThuc();
                long cuoc = phut * tinh.getGia();
                System.out.println(cg.getThueBao() + " " + tinh.getTen() + " " + phut + " " + cuoc);
            } else {
                int phut = (cg.soPhutThuc() + 2) / 3;
                long cuoc = phut * 800L;
                System.out.println(cg.getThueBao() + " Noi mang " + phut + " " + cuoc);
            }
        }
    }
}
