import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class SinhVien {
    private String ma, ten, lop, email;

    public SinhVien(String ma, String ten, String lop, String email) {
        this.ma = ma;
        this.ten = chuanHoa(ten);
        this.lop = lop;
        this.email = email;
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

    @Override
    public String toString() {
        return ma + " " + ten + " " + lop;
    }
}

class Diem {
    private SinhVien sv;
    private String diem; // giu nguyen dang chuoi de in ra giong du lieu vao

    public Diem(SinhVien sv, String diem) {
        this.sv = sv;
        this.diem = diem;
    }

    public String getMaSV() {
        return sv.getMa();
    }

    public double getDiem() {
        return Double.parseDouble(diem);
    }

    @Override
    public String toString() {
        return sv + " " + diem;
    }
}

class MonHoc {
    private String ma, ten;
    private int tinChi;
    private ArrayList<Diem> dsDiem = new ArrayList<>();

    public MonHoc(String ma, String ten, int tinChi) {
        this.ma = ma;
        this.ten = ten;
        this.tinChi = tinChi;
    }

    public void them(Diem d) {
        dsDiem.add(d);
    }

    public void in() {
        System.out.println("BANG DIEM MON " + ten + ":");
        dsDiem.sort(Comparator.comparing(Diem::getDiem).reversed().thenComparing(Diem::getMaSV));
        int hang = 1, quaMon = 0;
        for (int i = 0; i < dsDiem.size(); i++) {
            Diem d = dsDiem.get(i);
            // khac diem nguoi truoc thi hang = vi tri, bang diem thi giu hang cu
            if (i > 0 && d.getDiem() != dsDiem.get(i - 1).getDiem()) hang = i + 1;
            System.out.println(hang + " " + d);
            if (d.getDiem() >= 4) quaMon++;
        }
        System.out.println("Qua mon: " + quaMon + "/" + dsDiem.size());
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
            dsSV.put(ma, new SinhVien(ma, ten, lop, email));
        }

        HashMap<String, MonHoc> dsMon = new HashMap<>();
        sc = new Scanner(new File("MONHOC.in"));
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < m; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            int tinChi = Integer.parseInt(sc.nextLine().trim());
            dsMon.put(ma, new MonHoc(ma, ten, tinChi));
        }

        sc = new Scanner(new File("BANGDIEM.in"));
        int k = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < k; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            dsMon.get(a[1]).them(new Diem(dsSV.get(a[0]), a[2]));
        }

        int q = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < q; i++) {
            dsMon.get(sc.nextLine().trim()).in();
        }
    }
}
