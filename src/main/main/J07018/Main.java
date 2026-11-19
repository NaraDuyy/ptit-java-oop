package J07018;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        List<String> dong = docDong("SINHVIEN.in");
        int n = Integer.parseInt(dong.get(0));
        for (int i = 1; i <= n; i++) {
            int pos = 1 + (i - 1) * 4;
            SinhVien sv = new SinhVien(i, dong.get(pos), dong.get(pos + 1), dong.get(pos + 2), Double.parseDouble(dong.get(pos + 3)));
            System.out.println(sv);
        }
    }

    static List<String> docDong(String ten) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ten));
        List<String> ds = new ArrayList<>();
        while (sc.hasNextLine()) {
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) {
                ds.add(s);
            }
        }
        sc.close();
        return ds;
    }
}

class SinhVien {
    private final String msv;
    private final String name;
    private final String lop;
    private final String ngaySinh;
    private final double gpa;

    public SinhVien(int i, String name, String lop, String ngaySinh, double gpa) {
        this.msv = String.format("B20DCCN%03d", i);
        this.name = chuanHoaTen(name);
        this.lop = lop;
        this.ngaySinh = chuanHoaNgay(ngaySinh);
        this.gpa = gpa;
    }

    public String getMsv() {
        return msv;
    }

    public String getName() {
        return name;
    }

    public String getLop() {
        return lop;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public double getGpa() {
        return gpa;
    }

    private static String chuanHoaTen(String s) {
        StringBuilder sb = new StringBuilder();
        for (String w : s.trim().split("\\s+")) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1).toLowerCase());
        }
        return sb.toString();
    }

    private static String chuanHoaNgay(String s) {
        String[] a = s.trim().split("/");
        return String.format(Locale.US, "%02d/%02d/%s", Integer.parseInt(a[0].trim()), Integer.parseInt(a[1].trim()), a[2].trim());
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s %s %s %s %.2f", msv, name, lop, ngaySinh, gpa);
    }
}
