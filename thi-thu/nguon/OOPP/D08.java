import java.io.*;
import java.util.*;

class MonHoc {
    private String ma, ten;
    private int tinChi;

    public MonHoc(String ma, String ten, int tinChi) {
        this.ma = ma;
        this.ten = ten;
        this.tinChi = tinChi;
    }

    public String getTen() { return ten; }

    @Override
    public String toString() { return ma + " " + ten + " " + tinChi; }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<MonHoc> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) ds.add(new MonHoc(sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine().trim())));
        ds.sort(Comparator.comparing(MonHoc::getTen));
        for (MonHoc x : ds) System.out.println(x);
    }
}
