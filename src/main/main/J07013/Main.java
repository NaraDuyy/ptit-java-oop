package danhsachsinhvien1;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("SV.in"))) {
            ArrayList<SinhVien> ds = (ArrayList<SinhVien>) ois.readObject();
            for (SinhVien sv : ds) {
                System.out.println(sv);
            }
        }
    }
}

class SinhVien implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private String ma;
    private String ten;
    private String lop;
    private java.util.Date ngaysinh;
    private float gpa;

    public SinhVien(int id, String ten, String lop, String ngaysinh, float gpa) {
        this.ma = String.format("B20DCCN%03d", id);
        this.ten = ten;
        this.lop = lop;
        this.ngaysinh = chuanHoa(ngaysinh);
        this.gpa = gpa;
    }

    private static java.util.Date chuanHoa(String s) {
        String[] a = s.trim().split("/");
        java.util.Calendar c = java.util.Calendar.getInstance();
        c.clear();
        c.set(Integer.parseInt(a[2].trim()), Integer.parseInt(a[1].trim()) - 1, Integer.parseInt(a[0].trim()));
        return c.getTime();
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public String getLop() {
        return lop;
    }

    public java.util.Date getNgaysinh() {
        return ngaysinh;
    }

    public float getGpa() {
        return gpa;
    }

    @Override
    public String toString() {
        String ns = String.format("%02d/%02d/%04d",
                ngaysinh.getDate(), ngaysinh.getMonth() + 1, ngaysinh.getYear() + 1900);
        return String.format("%s %s %s %s %.2f", ma, ten, lop, ns, gpa);
    }
}
