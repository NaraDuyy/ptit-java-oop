import java.io.*;
import java.util.*;

class MonHoc {
    private String ma, ten, hinhThuc;

    public MonHoc(String ma, String ten, String hinhThuc) {
        this.ma = ma;
        this.ten = ten;
        this.hinhThuc = hinhThuc;
    }

    public String getMa() { return ma; }

    @Override
    public String toString() { return ma + " " + ten + " " + hinhThuc; }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        TreeMap<String, MonHoc> mp = new TreeMap<>(); // tu sap xep theo ma mon
        while (sc.hasNextLine()) {
            MonHoc x = new MonHoc(sc.nextLine(), sc.nextLine(), sc.nextLine());
            if (!mp.containsKey(x.getMa())) mp.put(x.getMa(), x); // chi giu lan dau
        }
        for (MonHoc x : mp.values()) System.out.println(x);
    }
}
