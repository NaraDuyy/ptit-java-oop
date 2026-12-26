import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

class HoTen {
    private String hoTen;
    private String[] tu;

    public HoTen(String hoTen) {
        this.hoTen = hoTen;
        this.tu = hoTen.split("\\s+");
    }

    public String getHo() {
        return tu[0];
    }

    public String getTen() {
        return tu[tu.length - 1];
    }

    public boolean khop(String vietTat) {
        String[] p = vietTat.split("\\."); // dau . phai viet la \\.
        if (p.length != tu.length) return false;
        for (int i = 0; i < p.length; i++) {
            if (p[i].equals("*")) continue;
            if (p[i].charAt(0) != tu[i].charAt(0)) return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return hoTen;
    }
}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DANHSACH.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<HoTen> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ds.add(new HoTen(sc.nextLine().trim()));
        }
        // sap xep 1 lan truoc, danh sach loc ra se dung thu tu luon
        ds.sort(Comparator.comparing(HoTen::getTen).thenComparing(HoTen::getHo));

        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < m; i++) {
            String vietTat = sc.nextLine().trim();
            ArrayList<HoTen> kq = new ArrayList<>();
            for (HoTen x : ds) {
                if (x.khop(vietTat)) kq.add(x);
            }
            System.out.println(vietTat + ": " + kq.size());
            for (HoTen x : kq) System.out.println(x);
        }
        sc.close();
    }
}
