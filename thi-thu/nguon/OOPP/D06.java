import java.io.*;
import java.util.*;

class SinhVien {
    private String ma, ten, lop, ngaySinh;
    private double gpa;

    public SinhVien(int stt, String ten, String lop, String ngaySinh, double gpa) {
        this.ma = String.format("B20DCCN%03d", stt);
        this.ten = ten;
        this.lop = lop;
        this.ngaySinh = chuanHoa(ngaySinh);
        this.gpa = gpa;
    }

    private String chuanHoa(String s) {
        String[] a = s.split("/");
        return String.format("%02d/%02d/%s", Integer.parseInt(a[0]), Integer.parseInt(a[1]), a[2]);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + lop + " " + ngaySinh + " " + String.format("%.2f", gpa);
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("SV.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= n; i++) {
            SinhVien sv = new SinhVien(i, sc.nextLine(), sc.nextLine(), sc.nextLine().trim(), Double.parseDouble(sc.nextLine().trim()));
            System.out.println(sv);
        }
    }
}
