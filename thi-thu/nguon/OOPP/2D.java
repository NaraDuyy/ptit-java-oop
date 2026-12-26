import java.io.*;
import java.util.*;

class SinhVien {
    private String ten;
    private int dung, nop;

    public SinhVien(String ten, int dung, int nop) {
        this.ten = ten;
        this.dung = dung;
        this.nop = nop;
    }

    public String getTen() { return ten; }
    public int getDung() { return dung; }
    public int getNop() { return nop; }

    @Override
    public String toString() { return ten + " " + dung + " " + nop; }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("LUYENTAP.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<SinhVien> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine();
            String[] a = sc.nextLine().trim().split("\\s+");
            ds.add(new SinhVien(ten, Integer.parseInt(a[0]), Integer.parseInt(a[1])));
        }
        ds.sort(Comparator.comparing(SinhVien::getDung).reversed()
                .thenComparing(SinhVien::getNop)
                .thenComparing(SinhVien::getTen));
        for (SinhVien x : ds) System.out.println(x);
    }
}
