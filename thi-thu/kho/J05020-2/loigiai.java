import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeMap;

class SinhVien {
    private String ma, hoTen, lop, email;

    public SinhVien(String ma, String hoTen, String lop, String email) {
        this.ma = ma;
        this.hoTen = hoTen;
        this.lop = lop;
        this.email = email;
    }

    public String getMa() {
        return ma;
    }

    public String getLop() {
        return lop;
    }

    @Override
    public String toString() {
        return ma + " " + hoTen + " " + email;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        // ten lop -> danh sach sinh vien cua lop, TreeMap tu xep ten lop tang dan
        TreeMap<String, ArrayList<SinhVien>> nhom = new TreeMap<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String hoTen = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            SinhVien sv = new SinhVien(ma, hoTen, lop, email);

            if (!nhom.containsKey(lop)) nhom.put(lop, new ArrayList<>());
            nhom.get(lop).add(sv);
        }

        // sort giu nguyen thu tu cu khi bang nhau, nen cung si so thi van theo ten lop
        ArrayList<String> dsLop = new ArrayList<>(nhom.keySet());
        dsLop.sort((a, b) -> nhom.get(b).size() - nhom.get(a).size());

        for (String lop : dsLop) {
            ArrayList<SinhVien> ds = nhom.get(lop);
            ds.sort(Comparator.comparing(SinhVien::getMa));
            System.out.println("Lop " + lop + ": " + ds.size());
            for (SinhVien sv : ds) System.out.println(sv);
        }
    }
}
