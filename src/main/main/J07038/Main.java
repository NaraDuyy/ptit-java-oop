package J07038;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Map<String, SinhVien38> dsSinhVien = new HashMap<>();
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String msv = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            dsSinhVien.put(msv, new SinhVien38(msv, ten, lop, email));
        }
        sc.close();

        Map<String, DoanhNghiep38> dsDoanhNghiep = new HashMap<>();
        sc = new Scanner(new File("DN.in"));
        int d = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < d; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            int soSinhVien = Integer.parseInt(sc.nextLine().trim());
            dsDoanhNghiep.put(ma, new DoanhNghiep38(ma, ten, soSinhVien));
        }
        sc.close();

        sc = new Scanner(new File("THUCTAP.in"));
        int soDangKy = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < soDangKy; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            DoanhNghiep38 dn = dsDoanhNghiep.get(a[1]);
            if (dn != null) {
                dn.themSinhVien(a[0]);
            }
        }
        int soDN = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < soDN; i++) {
            String ma = sc.nextLine().trim();
            DoanhNghiep38 dn = dsDoanhNghiep.get(ma);
            if (dn == null) {
                continue;
            }
            ArrayList<String> msvs = dn.getDanhSachDangKy();
            Collections.sort(msvs);
            System.out.println("DANH SACH THUC TAP TAI " + dn.getTen() + ":");
            int soNhan = Math.min(dn.getSoSinhVien(), msvs.size());
            for (int j = 0; j < soNhan; j++) {
                SinhVien38 sv = dsSinhVien.get(msvs.get(j));
                System.out.println(sv.getMsv() + " " + sv.getTen() + " " + sv.getLop());
            }
        }
        sc.close();
    }
}

class SinhVien38 {
    private String msv;
    private String ten;
    private String lop;
    private String email;

    public SinhVien38(String msv, String ten, String lop, String email) {
        this.msv = msv;
        this.ten = chuanHoa(ten);
        this.lop = lop;
        this.email = email;
    }

    public String getMsv() {
        return msv;
    }

    public void setMsv(String msv) {
        this.msv = msv;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getLop() {
        return lop;
    }

    public void setLop(String lop) {
        this.lop = lop;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    private static String chuanHoa(String s) {
        String[] words = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(w.substring(0, 1).toUpperCase()).append(w.substring(1).toLowerCase());
        }
        return sb.toString();
    }
}

class DoanhNghiep38 {
    private String ma;
    private String ten;
    private int soSinhVien;
    private ArrayList<String> danhSachDangKy = new ArrayList<>();

    public DoanhNghiep38(String ma, String ten, int soSinhVien) {
        this.ma = ma;
        this.ten = ten;
        this.soSinhVien = soSinhVien;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getSoSinhVien() {
        return soSinhVien;
    }

    public void setSoSinhVien(int soSinhVien) {
        this.soSinhVien = soSinhVien;
    }

    public ArrayList<String> getDanhSachDangKy() {
        return danhSachDangKy;
    }

    public void themSinhVien(String msv) {
        danhSachDangKy.add(msv);
    }
}
