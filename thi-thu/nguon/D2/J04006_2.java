import java.util.Scanner;

class SinhVien {
    private String ma, ten, lop, ngaySinh;
    private double gpa;

    public SinhVien(String ten, String lop, String ngaySinh, double gpa) {
        this.ma = "B20DCCN001";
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

    // ten + chu cai dau cua ho va dem
    public String getEmail() {
        String[] tu = ten.toLowerCase().split(" ");
        String kq = tu[tu.length - 1];
        for (int i = 0; i < tu.length - 1; i++) {
            kq += tu[i].charAt(0);
        }
        return kq + "." + ma + "@stu.ptit.edu.vn";
    }

    public String getXepLoai() {
        if (gpa >= 3.6) return "Xuat sac";
        if (gpa >= 3.2) return "Gioi";
        if (gpa >= 2.5) return "Kha";
        if (gpa >= 2.0) return "Trung binh";
        return "Yeu";
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + lop + " " + ngaySinh + " " + String.format("%.2f", gpa);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ten = sc.nextLine();
        String lop = sc.nextLine().trim();
        String ngaySinh = sc.nextLine();
        double gpa = Double.parseDouble(sc.nextLine().trim());
        SinhVien sv = new SinhVien(ten, lop, ngaySinh, gpa);
        System.out.println(sv);
        System.out.println("Email: " + sv.getEmail());
        System.out.println("Xep loai: " + sv.getXepLoai());
    }
}
