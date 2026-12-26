import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class MonThi {
    private String ma, ten, hinhThuc;

    public MonThi(String ma, String ten, String hinhThuc) {
        this.ma = ma;
        this.ten = ten;
        this.hinhThuc = hinhThuc;
    }

    public String getTen() {
        return ten;
    }
}

class CaThi {
    private String ma, ngay, gio, phong;
    private int sucChua;
    private int tongSV = 0;

    public CaThi(String ma, String ngay, String gio, String phong, int sucChua) {
        this.ma = ma;
        this.ngay = ngay;
        this.gio = gio;
        this.phong = phong;
        this.sucChua = sucChua;
    }

    public String getMa() {
        return ma;
    }

    public LocalDateTime getThoiGian() {
        return LocalDateTime.parse(ngay + " " + gio, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    public void themSV(int soSV) {
        tongSV += soSV;
    }

    public boolean quaTai() {
        return tongSV > sucChua;
    }

    public void inQuaTai() {
        System.out.println(ma + " " + tongSV + " " + sucChua);
    }

    @Override
    public String toString() {
        return ngay + " " + gio + " " + phong;
    }
}

class LichThi {
    private CaThi ca;
    private MonThi mon;
    private String nhom;
    private int soSV;

    public LichThi(CaThi ca, MonThi mon, String nhom, int soSV) {
        this.ca = ca;
        this.mon = mon;
        this.nhom = nhom;
        this.soSV = soSV;
    }

    public LocalDateTime getThoiGian() {
        return ca.getThoiGian();
    }

    public String getMaCa() {
        return ca.getMa();
    }

    public String getNhom() {
        return nhom;
    }

    @Override
    public String toString() {
        return ca + " " + mon.getTen() + " " + nhom + " " + soSV;
    }
}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        HashMap<String, MonThi> timMon = new HashMap<>();
        Scanner sc = new Scanner(new File("MONTHI.in"));
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < m; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String hinhThuc = sc.nextLine().trim();
            timMon.put(ma, new MonThi(ma, ten, hinhThuc));
        }

        // dsCa giu thu tu ma ca tang dan, timCa de tim theo ma
        ArrayList<CaThi> dsCa = new ArrayList<>();
        HashMap<String, CaThi> timCa = new HashMap<>();
        sc = new Scanner(new File("CATHI.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= n; i++) {
            String ma = String.format("C%03d", i);
            String ngay = sc.nextLine().trim();
            String gio = sc.nextLine().trim();
            String phong = sc.nextLine().trim();
            int sucChua = Integer.parseInt(sc.nextLine().trim());
            CaThi ca = new CaThi(ma, ngay, gio, phong, sucChua);
            dsCa.add(ca);
            timCa.put(ma, ca);
        }

        ArrayList<LichThi> ds = new ArrayList<>();
        sc = new Scanner(new File("LICHTHI.in"));
        int k = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < k; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            CaThi ca = timCa.get(a[0]);
            int soSV = Integer.parseInt(a[3]);
            ca.themSV(soSV);
            ds.add(new LichThi(ca, timMon.get(a[1]), a[2], soSV));
        }

        ds.sort(Comparator.comparing(LichThi::getThoiGian)
                .thenComparing(LichThi::getMaCa)
                .thenComparing(LichThi::getNhom));
        for (LichThi lt : ds) System.out.println(lt);

        System.out.println("CA THI QUA TAI:");
        int dem = 0;
        for (CaThi ca : dsCa) {
            if (ca.quaTai()) {
                ca.inQuaTai();
                dem++;
            }
        }
        if (dem == 0) System.out.println("Khong co");
    }
}
