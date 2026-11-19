package J05021;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class SinhVien05021 {
    private String ma;
    private String hoTen;
    private String lop;
    private String email;

    public SinhVien05021(String ma, String hoTen, String lop, String email) {
        this.ma = ma;
        this.hoTen = hoTen;
        this.lop = lop;
        this.email = email;
    }

    public String getMa() {
        return ma;
    }

    @Override
    public String toString() {
        return ma + " " + hoTen + " " + lop + " " + email;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<SinhVien05021> danhSach = new ArrayList<>();
        while (sc.hasNextLine()) {
            String ma = sc.nextLine().trim();
            if (ma.isEmpty()) {
                continue;
            }
            String hoTen = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            danhSach.add(new SinhVien05021(ma, hoTen, lop, email));
        }
        danhSach.sort(Comparator.comparing(SinhVien05021::getMa));
        for (SinhVien05021 sv : danhSach) {
            System.out.println(sv);
        }
        sc.close();
    }
}
