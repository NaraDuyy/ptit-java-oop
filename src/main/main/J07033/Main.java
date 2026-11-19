package J07033;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<SinhVien> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String msv = sc.nextLine().trim();
            String hoTen = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            ds.add(new SinhVien(msv, hoTen, lop, email));
        }
        sc.close();
        ds.sort(Comparator.comparing(SinhVien::getMsv));
        for (SinhVien sv : ds) {
            System.out.println(sv);
        }
    }
}

class SinhVien {
    private String msv;
    private String hoTen;
    private String lop;
    private String email;

    public SinhVien(String msv, String hoTen, String lop, String email) {
        this.msv = msv;
        this.hoTen = chuanHoa(hoTen);
        this.lop = lop;
        this.email = email;
    }

    public String getMsv() {
        return msv;
    }

    public void setMsv(String msv) {
        this.msv = msv;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = chuanHoa(hoTen);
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
        StringBuilder sb = new StringBuilder();
        for (String t : s.trim().split("\\s+")) {
            if (t.isEmpty()) {
                continue;
            }
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(t.substring(0, 1).toUpperCase()).append(t.substring(1).toLowerCase());
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s", msv, hoTen, lop, email);
    }
}
