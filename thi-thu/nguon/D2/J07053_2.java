import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

class UngVien {
    private String ma, ten, ngaySinh;
    private String lyThuyet, thucHanh; // de kieu String vi co the la "V"

    public UngVien(int stt, String ten, String ngaySinh, String lyThuyet, String thucHanh) {
        this.ma = String.format("PH%02d", stt);
        this.ten = chuanHoaTen(ten);
        this.ngaySinh = chuanHoaNgay(ngaySinh);
        this.lyThuyet = lyThuyet;
        this.thucHanh = thucHanh;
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

    public boolean vangThi() {
        return lyThuyet.equals("V") || thucHanh.equals("V");
    }

    public long getDiem() {
        if (vangThi()) return 0;
        double a = Double.parseDouble(lyThuyet);
        double b = Double.parseDouble(thucHanh);
        double thuong = 0;
        if (a >= 8 && b >= 8) thuong = 1;
        else if (a >= 7.5 && b >= 7.5) thuong = 0.5;
        return Math.min(Math.round((a + b) / 2 + thuong), 10);
    }

    public String getXepLoai() {
        if (vangThi()) return "Vang thi";
        long d = getDiem();
        if (d < 5) return "Truot";
        if (d <= 6) return "Trung binh";
        if (d == 7) return "Kha";
        if (d == 8) return "Gioi";
        return "Xuat sac";
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + ngaySinh + " " + getDiem() + " " + getXepLoai();
    }
}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("XETTUYEN.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<UngVien> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine();
            String ngaySinh = sc.nextLine();
            String lyThuyet = sc.nextLine().trim();
            String thucHanh = sc.nextLine().trim();
            ds.add(new UngVien(i, ten, ngaySinh, lyThuyet, thucHanh));
        }
        sc.close();

        for (UngVien uv : ds) {
            System.out.println(uv);
        }
        // voi moi loai, dem so nguoi thuoc loai do
        String[] cacLoai = {"Xuat sac", "Gioi", "Kha", "Trung binh", "Truot", "Vang thi"};
        for (String loai : cacLoai) {
            int dem = 0;
            for (UngVien uv : ds) {
                if (uv.getXepLoai().equals(loai)) dem++;
            }
            System.out.println(loai + ": " + dem);
        }
    }
}
