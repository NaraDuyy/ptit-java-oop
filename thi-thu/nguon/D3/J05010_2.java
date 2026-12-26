import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class MatHang {
    private int ma;
    private String ten;
    private double giaMua, giaBan;

    public MatHang(int ma, String ten, double giaMua, double giaBan) {
        this.ma = ma;
        this.ten = ten;
        this.giaMua = giaMua;
        this.giaBan = giaBan;
    }

    public int getMa() {
        return ma;
    }

    public double getLoiNhuan() {
        return giaBan - giaMua;
    }

    @Override
    public String toString() {
        return String.format("%d %s %.2f", ma, ten, getLoiNhuan());
    }
}

class NhomHang {
    private String ten;
    private ArrayList<MatHang> ds = new ArrayList<>();

    public NhomHang(String ten) {
        this.ten = ten;
    }

    public void them(MatHang mh) {
        ds.add(mh);
    }

    public String getTen() {
        return ten;
    }

    public double getTong() {
        double tong = 0;
        for (MatHang mh : ds) tong += mh.getLoiNhuan();
        return tong;
    }

    public void in() {
        ds.sort(Comparator.comparing(MatHang::getLoiNhuan).reversed().thenComparing(MatHang::getMa));
        System.out.println(String.format("Nhom %s: %d %.2f", ten, ds.size(), getTong()));
        for (MatHang mh : ds) System.out.println(mh);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        HashMap<String, NhomHang> map = new HashMap<>(); // ten nhom -> nhom hang
        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine().trim();
            String nhom = sc.nextLine().trim();
            double giaMua = Double.parseDouble(sc.nextLine().trim());
            double giaBan = Double.parseDouble(sc.nextLine().trim());

            if (!map.containsKey(nhom)) map.put(nhom, new NhomHang(nhom));
            map.get(nhom).them(new MatHang(i, ten, giaMua, giaBan));
        }

        ArrayList<NhomHang> dsNhom = new ArrayList<>(map.values());
        dsNhom.sort(Comparator.comparing(NhomHang::getTong).reversed().thenComparing(NhomHang::getTen));
        for (NhomHang nhom : dsNhom) nhom.in();
    }
}
