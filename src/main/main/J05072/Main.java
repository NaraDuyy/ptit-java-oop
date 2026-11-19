package J05072;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class TinhThanh05072 {
    private String maVung;
    private String ten;
    private long gia;

    public TinhThanh05072(String maVung, String ten, long gia) {
        this.maVung = maVung;
        this.ten = ten;
        this.gia = gia;
    }

    public String getTen() {
        return ten;
    }

    public long getGia() {
        return gia;
    }
}

class CuocGoi05072 {
    private String thueBao;
    private String tinh;
    private int phut;
    private long cuoc;

    public CuocGoi05072(String thueBao, String tinh, int phut, long cuoc) {
        this.thueBao = thueBao;
        this.tinh = tinh;
        this.phut = phut;
        this.cuoc = cuoc;
    }

    public long getCuoc() {
        return cuoc;
    }

    @Override
    public String toString() {
        return thueBao + " " + tinh + " " + phut + " " + cuoc;
    }
}

public class Main {
    private static int chuyenPhut(String gio) {
        String[] p = gio.split(":");
        return Integer.parseInt(p[0]) * 60 + Integer.parseInt(p[1]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Map<String, TinhThanh05072> dsTinh = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String maVung = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long gia = Long.parseLong(sc.nextLine().trim());
            dsTinh.put(maVung, new TinhThanh05072(maVung, ten, gia));
        }
        int m = Integer.parseInt(sc.nextLine().trim());
        List<CuocGoi05072> dsCuoc = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            String thueBao = parts[0];
            int soPhut = chuyenPhut(parts[2]) - chuyenPhut(parts[1]);
            if (thueBao.charAt(0) == '0') {
                TinhThanh05072 tinh = dsTinh.get(thueBao.substring(1, 3));
                dsCuoc.add(new CuocGoi05072(thueBao, tinh.getTen(), soPhut, soPhut * tinh.getGia()));
            } else {
                int phut = (soPhut + 2) / 3;
                dsCuoc.add(new CuocGoi05072(thueBao, "Noi mang", phut, phut * 800L));
            }
        }
        dsCuoc.sort(Comparator.comparingLong(CuocGoi05072::getCuoc).reversed());
        for (CuocGoi05072 cg : dsCuoc) {
            System.out.println(cg);
        }
    }
}
