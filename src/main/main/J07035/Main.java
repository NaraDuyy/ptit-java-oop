package J07035;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Map<String, SinhVien35> dsSinhVien = new HashMap<>();
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String msv = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            dsSinhVien.put(msv, new SinhVien35(msv, ten, lop, email));
        }
        sc.close();

        Map<String, String> tenMon = new HashMap<>();
        sc = new Scanner(new File("MONHOC.in"));
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < m; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            sc.nextLine();
            tenMon.put(ma, ten);
        }
        sc.close();

        sc = new Scanner(new File("BANGDIEM.in"));
        int k = Integer.parseInt(sc.nextLine().trim());
        ArrayList<BangDiem35> bangDiem = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            bangDiem.add(new BangDiem35(a[0], a[1], a[2]));
        }
        int soMon = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < soMon; i++) {
            String maMon = sc.nextLine().trim();
            ArrayList<BangDiem35> ds = new ArrayList<>();
            for (BangDiem35 bd : bangDiem) {
                if (bd.getMaMon().equals(maMon)) {
                    ds.add(bd);
                }
            }
            Collections.sort(ds);
            System.out.println("BANG DIEM MON " + tenMon.get(maMon) + ":");
            for (BangDiem35 bd : ds) {
                SinhVien35 sv = dsSinhVien.get(bd.getMsv());
                System.out.println(sv.getMsv() + " " + sv.getTen() + " " + sv.getLop() + " " + bd.getDiemStr());
            }
        }
        sc.close();
    }
}

class SinhVien35 {
    private String msv;
    private String ten;
    private String lop;
    private String email;

    public SinhVien35(String msv, String ten, String lop, String email) {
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

class BangDiem35 implements Comparable<BangDiem35> {
    private String msv;
    private String maMon;
    private String diemStr;
    private double diem;

    public BangDiem35(String msv, String maMon, String diemStr) {
        this.msv = msv;
        this.maMon = maMon;
        this.diemStr = diemStr;
        this.diem = Double.parseDouble(diemStr);
    }

    public String getMsv() {
        return msv;
    }

    public void setMsv(String msv) {
        this.msv = msv;
    }

    public String getMaMon() {
        return maMon;
    }

    public void setMaMon(String maMon) {
        this.maMon = maMon;
    }

    public String getDiemStr() {
        return diemStr;
    }

    public void setDiemStr(String diemStr) {
        this.diemStr = diemStr;
        this.diem = Double.parseDouble(diemStr);
    }

    public double getDiem() {
        return diem;
    }

    @Override
    public int compareTo(BangDiem35 o) {
        int c = Double.compare(o.diem, diem);
        if (c != 0) {
            return c;
        }
        return msv.compareTo(o.msv);
    }
}
