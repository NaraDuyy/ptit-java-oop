import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class SinhVien {
    private String ma, ten, lop, email;
    private int tichLuy = 0;

    public SinhVien(String ma, String ten, String lop, String email) {
        this.ma = ma;
        this.ten = chuanHoa(ten);
        this.lop = lop;
        this.email = email;
    }

    private String chuanHoa(String s) {
        String kq = "";
        for (String tu : s.trim().toLowerCase().split("\\s+")) {
            kq += Character.toUpperCase(tu.charAt(0)) + tu.substring(1) + " ";
        }
        return kq.trim();
    }

    public void congTinChi(int tinChi) {
        tichLuy += tinChi;
    }

    public String getMa() {
        return ma;
    }

    public String getLop() {
        return lop;
    }

    public int getTichLuy() {
        return tichLuy;
    }

    @Override
    public String toString() {
        return ma + " " + ten;
    }
}

class MonHoc {
    private String ma, ten;
    private int tinChi;

    public MonHoc(String ma, String ten, int tinChi) {
        this.ma = ma;
        this.ten = ten;
        this.tinChi = tinChi;
    }

    public String getMa() {
        return ma;
    }

    public int getTinChi() {
        return tinChi;
    }

    @Override
    public String toString() {
        return ma + " " + ten;
    }
}

class Diem {
    private SinhVien sv;
    private MonHoc mon;
    private String diem; // giu nguyen dang chuoi de in ra giong du lieu vao

    public Diem(SinhVien sv, MonHoc mon, String diem) {
        this.sv = sv;
        this.mon = mon;
        this.diem = diem;
    }

    public String getMaSV() {
        return sv.getMa();
    }

    public String getMaMon() {
        return mon.getMa();
    }

    public String getLop() {
        return sv.getLop();
    }

    @Override
    public String toString() {
        return sv + " " + mon + " " + diem;
    }
}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        HashMap<String, SinhVien> timSV = new HashMap<>();
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            timSV.put(ma, new SinhVien(ma, ten, lop, email));
        }

        HashMap<String, MonHoc> timMon = new HashMap<>();
        sc = new Scanner(new File("MONHOC.in"));
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < m; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            int tinChi = Integer.parseInt(sc.nextLine().trim());
            timMon.put(ma, new MonHoc(ma, ten, tinChi));
        }

        ArrayList<Diem> dsDiem = new ArrayList<>();
        sc = new Scanner(new File("BANGDIEM.in"));
        int k = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < k; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            SinhVien sv = timSV.get(a[0]);
            MonHoc mon = timMon.get(a[1]);
            dsDiem.add(new Diem(sv, mon, a[2]));
            if (Double.parseDouble(a[2]) >= 4) sv.congTinChi(mon.getTinChi());
        }

        // sap xep mot lan, luc in chi can loc theo lop
        dsDiem.sort(Comparator.comparing(Diem::getMaMon).thenComparing(Diem::getMaSV));
        ArrayList<SinhVien> dsSV = new ArrayList<>(timSV.values());
        dsSV.sort(Comparator.comparing(SinhVien::getTichLuy).reversed().thenComparing(SinhVien::getMa));

        int q = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < q; i++) {
            String lop = sc.nextLine().trim();
            System.out.println("BANG DIEM lop " + lop + ":");
            for (Diem d : dsDiem) {
                if (d.getLop().equals(lop)) System.out.println(d);
            }
            System.out.println("TIN CHI TICH LUY:");
            for (SinhVien sv : dsSV) {
                if (sv.getLop().equals(lop)) System.out.println(sv + " " + sv.getTichLuy());
            }
        }
    }
}
