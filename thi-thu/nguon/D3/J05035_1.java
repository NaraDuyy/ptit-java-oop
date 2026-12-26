import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

class SinhVien {
    private int stt;
    private String ma, hoTen, lop, email, doanhNghiep;

    public SinhVien(int stt, String ma, String hoTen, String lop, String email, String doanhNghiep) {
        this.stt = stt;
        this.ma = ma;
        this.hoTen = hoTen;
        this.lop = lop;
        this.email = email;
        this.doanhNghiep = doanhNghiep;
    }

    public String getMa() {
        return ma;
    }

    public String getDoanhNghiep() {
        return doanhNghiep;
    }

    @Override
    public String toString() {
        return stt + " " + ma + " " + hoTen + " " + lop + " " + email + " " + doanhNghiep;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<SinhVien> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ma = sc.nextLine().trim();
            String hoTen = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            String doanhNghiep = sc.nextLine().trim();
            ds.add(new SinhVien(i, ma, hoTen, lop, email, doanhNghiep));
        }

        // sap xep 1 lan theo ma, moi truy van chi can loc
        ds.sort(Comparator.comparing(SinhVien::getMa));

        int q = Integer.parseInt(sc.nextLine().trim());
        while (q-- > 0) {
            String ten = sc.nextLine().trim();
            for (SinhVien sv : ds) {
                if (sv.getDoanhNghiep().equals(ten)) System.out.println(sv);
            }
        }
    }
}
