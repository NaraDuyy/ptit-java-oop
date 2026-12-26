import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class MonHoc {
    private String ma, ten;
    private int tinChi;

    public MonHoc(String ma, String ten, int tinChi) {
        this.ma = ma;
        this.ten = ten;
        this.tinChi = tinChi;
    }

    public String getTen() {
        return ten;
    }

    public int getTinChi() {
        return tinChi;
    }
}

class NhomLop {
    private String ma;
    private MonHoc mon;
    private int thu, kip;
    private String giangVien, phong;

    public NhomLop(String ma, MonHoc mon, int thu, int kip, String giangVien, String phong) {
        this.ma = ma;
        this.mon = mon;
        this.thu = thu;
        this.kip = kip;
        this.giangVien = giangVien;
        this.phong = phong;
    }

    public String getMa() {
        return ma;
    }

    public MonHoc getMon() {
        return mon;
    }

    public int getThu() {
        return thu;
    }

    public int getKip() {
        return kip;
    }

    public String getGiangVien() {
        return giangVien;
    }

    public boolean trungLich(NhomLop khac) {
        return thu == khac.thu && kip == khac.kip;
    }

    @Override
    public String toString() {
        return ma + " " + mon.getTen() + " " + thu + " " + kip + " " + phong;
    }
}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        HashMap<String, MonHoc> dsMon = new HashMap<>();
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < m; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            int tinChi = Integer.parseInt(sc.nextLine().trim());
            dsMon.put(ma, new MonHoc(ma, ten, tinChi));
        }

        ArrayList<NhomLop> tatCa = new ArrayList<>();
        sc = new Scanner(new File("LICHGD.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= n; i++) {
            MonHoc mon = dsMon.get(sc.nextLine().trim());
            int thu = Integer.parseInt(sc.nextLine().trim());
            int kip = Integer.parseInt(sc.nextLine().trim());
            String giangVien = sc.nextLine().trim();
            String phong = sc.nextLine().trim();
            tatCa.add(new NhomLop(String.format("HP%03d", i), mon, thu, kip, giangVien, phong));
        }
        String canTim = sc.nextLine().trim();

        // loc rieng cac nhom cua giang vien can tim
        ArrayList<NhomLop> ds = new ArrayList<>();
        for (NhomLop x : tatCa) {
            if (x.getGiangVien().equals(canTim)) ds.add(x);
        }
        ds.sort(Comparator.comparing(NhomLop::getThu)
                .thenComparing(NhomLop::getKip)
                .thenComparing(NhomLop::getMa));

        System.out.println("LICH GIANG DAY GIANG VIEN " + canTim + ":");
        int tong = 0;
        for (NhomLop x : ds) {
            // dem so nhom cung gio, tinh ca chinh no nen > 1 moi la trung
            int dem = 0;
            for (NhomLop y : ds) {
                if (x.trungLich(y)) dem++;
            }
            if (dem > 1) System.out.println(x + " TRUNG LICH");
            else System.out.println(x);
            tong += x.getMon().getTinChi();
        }
        System.out.println("Tong tin chi: " + tong);
    }
}
