import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class LoaiPhong {
    private String kyHieu, ten;
    private long donGia;
    private double phi;
    private int soLuot = 0;
    private double doanhThu = 0;

    public LoaiPhong(String dong) {
        String[] a = dong.trim().split("\\s+");
        kyHieu = a[0];
        ten = a[1];
        donGia = Long.parseLong(a[2]);
        phi = Double.parseDouble(a[3]);
    }

    public void datPhong(int soNgay) {
        soLuot++;
        doanhThu += donGia * soNgay * (1 + phi);
    }

    public String getKyHieu() {
        return kyHieu;
    }

    public String getTen() {
        return ten;
    }

    public double getDoanhThu() {
        return doanhThu;
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %.2f", kyHieu, ten, soLuot, doanhThu);
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("PHONG.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<LoaiPhong> ds = new ArrayList<>();
        HashMap<String, LoaiPhong> map = new HashMap<>(); // ky hieu -> loai phong
        for (int i = 0; i < n; i++) {
            LoaiPhong p = new LoaiPhong(sc.nextLine());
            ds.add(p);
            map.put(p.getKyHieu(), p);
        }

        int m = Integer.parseInt(sc.nextLine().trim());
        int sai = 0;
        for (int i = 0; i < m; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            if (map.containsKey(a[0])) map.get(a[0]).datPhong(Integer.parseInt(a[1]));
            else sai++;
        }

        ds.sort(Comparator.comparing(LoaiPhong::getDoanhThu).reversed().thenComparing(LoaiPhong::getTen));
        for (LoaiPhong p : ds) System.out.println(p);
        System.out.println("Khong hop le: " + sai);
    }
}
