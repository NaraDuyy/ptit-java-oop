import java.io.*;
import java.util.*;

class SinhVien {
    private String ma, ten, deTai, gio;

    public SinhVien(String ma, String ten, String deTai) {
        this.ma = ma;
        this.ten = ten;
        this.deTai = deTai;
    }

    public void setGio(String gio) { this.gio = gio; }
    public String getMa() { return ma; }
    public String getGio() { return gio; }
    public boolean caSang() { return gio.compareTo("12:00") < 0; }

    @Override
    public String toString() {
        int h = Integer.parseInt(gio.substring(0, 2));
        if (h > 12) h = h - 12;
        return ma + " " + ten + " " + deTai + " " + String.format("%02d", h) + gio.substring(2);
    }
}

public class Main {
    static void in(String ca, ArrayList<SinhVien> ds) {
        System.out.println("DANH SACH SINH VIEN BAO CAO CA " + ca + ": " + ds.size());
        for (SinhVien x : ds) System.out.println(x);
    }

    public static void main(String[] args) throws Exception {
        HashMap<String, SinhVien> mp = new HashMap<>();
        Scanner sc = new Scanner(new File("BAITAP.in"));
        while (sc.hasNextLine()) {
            SinhVien x = new SinhVien(sc.nextLine().trim(), sc.nextLine(), sc.nextLine());
            mp.put(x.getMa(), x);
        }

        ArrayList<SinhVien> ds = new ArrayList<>();
        sc = new Scanner(new File("BAOCAO.in"));
        while (sc.hasNextLine()) {
            SinhVien x = mp.get(sc.nextLine().trim());
            x.setGio(sc.nextLine().trim());
            ds.add(x);
        }
        ds.sort(Comparator.comparing(SinhVien::getGio));

        ArrayList<SinhVien> sang = new ArrayList<>(), chieu = new ArrayList<>();
        for (SinhVien x : ds) {
            if (x.caSang()) sang.add(x);
            else chieu.add(x);
        }
        in("SANG", sang);
        in("CHIEU", chieu);
    }
}
