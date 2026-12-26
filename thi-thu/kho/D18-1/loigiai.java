import java.io.*;
import java.util.*;

class CaThi {
    private String ma, ngay, gio, phong;

    public CaThi(int stt, String ngay, String gio, String phong) {
        this.ma = String.format("C%03d", stt);
        this.ngay = ngay;
        this.gio = gio;
        this.phong = phong;
    }

    public String getMa() { return ma; }

    // Dua ve dang nam/thang/ngay gio ma de so sanh bang xau
    public String getKhoa() {
        String[] a = ngay.split("/");
        return a[2] + "/" + a[1] + "/" + a[0] + " " + gio + " " + ma;
    }

    @Override
    public String toString() { return ngay + " " + gio + " " + phong; }
}

class LichThi {
    private CaThi ca;
    private String tenMon, nhom, soSV;

    public LichThi(CaThi ca, String tenMon, String nhom, String soSV) {
        this.ca = ca;
        this.tenMon = tenMon;
        this.nhom = nhom;
        this.soSV = soSV;
    }

    public String getKhoa() { return ca.getKhoa(); }

    @Override
    public String toString() { return ca + " " + tenMon + " " + nhom + " " + soSV; }
}

public class Main {
    public static void main(String[] args) throws Exception {
        HashMap<String, String> mon = new HashMap<>(); // ma mon -> ten mon
        Scanner sc = new Scanner(new File("MONTHI.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            mon.put(sc.nextLine().trim(), sc.nextLine());
            sc.nextLine(); // hinh thuc thi, khong dung den
        }

        HashMap<String, CaThi> ca = new HashMap<>();
        sc = new Scanner(new File("CATHI.in"));
        n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= n; i++) {
            CaThi x = new CaThi(i, sc.nextLine().trim(), sc.nextLine().trim(), sc.nextLine().trim());
            ca.put(x.getMa(), x);
        }

        ArrayList<LichThi> ds = new ArrayList<>();
        sc = new Scanner(new File("LICHTHI.in"));
        n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            ds.add(new LichThi(ca.get(a[0]), mon.get(a[1]), a[2], a[3]));
        }
        ds.sort(Comparator.comparing(LichThi::getKhoa));
        for (LichThi x : ds) System.out.println(x);
    }
}
