import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class SinhVien {
    private String ma, ten, lop, ngaySinh;
    private double gpa;

    public SinhVien(int stt, String ten, String lop, String ngaySinh, double gpa) {
        this.ma = String.format("B20DCCN%03d", stt);
        this.ten = chuanHoaTen(ten);
        this.lop = lop;
        this.ngaySinh = chuanHoaNgay(ngaySinh);
        this.gpa = gpa;
    }

    private static String chuanHoaTen(String s) {
        String[] tu = s.trim().toLowerCase().split("\\s+");
        String kq = "";
        for (String x : tu) {
            kq += Character.toUpperCase(x.charAt(0)) + x.substring(1) + " ";
        }
        return kq.trim();
    }

    private static String chuanHoaNgay(String s) {
        String[] a = s.trim().split("/");
        return String.format("%02d/%02d/%s", Integer.parseInt(a[0]), Integer.parseInt(a[1]), a[2]);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + lop + " " + ngaySinh + " " + String.format("%.2f", gpa);
    }
}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SV.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        int hopLe = 0, loi = 0;
        double tong = 0;
        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine();
            String lop = sc.nextLine().trim();
            String ngaySinh = sc.nextLine();
            double gpa = Double.parseDouble(sc.nextLine().trim());
            if (gpa < 0 || gpa > 4) {
                loi++;
                continue; // bo qua, khong cap ma
            }
            hopLe++;
            tong += gpa;
            System.out.println(new SinhVien(hopLe, ten, lop, ngaySinh, gpa));
        }
        sc.close();
        System.out.println("So ban ghi loi: " + loi);
        System.out.println(String.format("GPA trung binh: %.2f", tong / hopLe));
    }
}
