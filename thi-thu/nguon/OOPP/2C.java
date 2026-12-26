import java.io.*;
import java.util.*;

class SinhVien {
    private String ma, ten, lop, email, sdt;

    public SinhVien(String ma, String ten, String lop, String email, String sdt) {
        this.ma = ma;
        this.ten = ten;
        this.lop = lop;
        this.email = email;
        this.sdt = "0" + sdt;
    }

    public String getMa() { return ma; }
    public String getLop() { return lop; }

    @Override
    public String toString() {
        return ma + " " + ten + " " + lop + " " + email + " " + sdt;
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DANHSACH.in"));
        ArrayList<SinhVien> ds = new ArrayList<>();
        while (sc.hasNextLine()) { // doc den het du lieu
            ds.add(new SinhVien(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
        }
        ds.sort(Comparator.comparing(SinhVien::getLop).thenComparing(SinhVien::getMa));
        for (SinhVien x : ds) System.out.println(x);
    }
}
