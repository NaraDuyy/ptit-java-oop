import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class SinhVien {
    private String ma, ten, lop, email;
    private double diem;

    public SinhVien(String ma, String ten, String lop, String email, double diem) {
        this.ma = ma;
        this.ten = chuanHoa(ten);
        this.lop = lop;
        this.email = email;
        this.diem = diem;
    }

    private String chuanHoa(String s) {
        String kq = "";
        for (String tu : s.trim().toLowerCase().split("\\s+")) {
            kq += Character.toUpperCase(tu.charAt(0)) + tu.substring(1) + " ";
        }
        return kq.trim();
    }

    public String getMa() {
        return ma;
    }

    public double getDiem() {
        return diem;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + lop + " " + String.format("%.2f", diem);
    }
}

class DoanhNghiep {
    private String ma, ten;
    private int toiDa;
    private ArrayList<SinhVien> dangKy = new ArrayList<>();

    public DoanhNghiep(String ma, String ten, int toiDa) {
        this.ma = ma;
        this.ten = ten;
        this.toiDa = toiDa;
    }

    public void them(SinhVien sv) {
        dangKy.add(sv);
    }

    public void in() {
        System.out.println("DANH SACH THUC TAP TAI " + ten + ":");
        dangKy.sort(Comparator.comparing(SinhVien::getDiem).reversed().thenComparing(SinhVien::getMa));
        // so nguoi duoc nhan khong vuot qua so nguoi dang ky
        int nhan = Math.min(toiDa, dangKy.size());
        for (int i = 0; i < nhan; i++) System.out.println(dangKy.get(i));
        System.out.println("Khong duoc nhan: " + (dangKy.size() - nhan));
    }
}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        HashMap<String, SinhVien> dsSV = new HashMap<>();
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            double diem = Double.parseDouble(sc.nextLine().trim());
            dsSV.put(ma, new SinhVien(ma, ten, lop, email, diem));
        }

        HashMap<String, DoanhNghiep> dsDN = new HashMap<>();
        sc = new Scanner(new File("DN.in"));
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < m; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            int toiDa = Integer.parseInt(sc.nextLine().trim());
            dsDN.put(ma, new DoanhNghiep(ma, ten, toiDa));
        }

        sc = new Scanner(new File("THUCTAP.in"));
        int k = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < k; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            dsDN.get(a[1]).them(dsSV.get(a[0]));
        }

        int q = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < q; i++) {
            dsDN.get(sc.nextLine().trim()).in();
        }
    }
}
