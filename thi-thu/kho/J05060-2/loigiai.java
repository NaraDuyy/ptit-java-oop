import java.util.Scanner;

class PhuHo {
    private String ma, ten;
    private int namSinh;
    private double lyThuyet, thucHanh;

    public PhuHo(int stt, String ten, String ngaySinh, double lyThuyet, double thucHanh) {
        this.ma = String.format("PH%02d", stt);
        this.ten = ten;
        this.namSinh = Integer.parseInt(ngaySinh.split("/")[2]);
        this.lyThuyet = lyThuyet;
        this.thucHanh = thucHanh;
    }

    public int getTuoi() {
        return 2021 - namSinh;
    }

    public long getDiem() {
        double thuong = 0;
        if (lyThuyet >= 8 && thucHanh >= 8) thuong = 1;
        else if (lyThuyet >= 7.5 && thucHanh >= 7.5) thuong = 0.5;
        long diem = Math.round((lyThuyet + thucHanh) / 2 + thuong);
        return Math.min(diem, 10);
    }

    public String getXepLoai() {
        long d = getDiem();
        if (getTuoi() < 18) return "Khong du tuoi";
        if (d < 5) return "Truot";
        if (d <= 6) return "Trung binh";
        if (d == 7) return "Kha";
        if (d == 8) return "Gioi";
        return "Xuat sac";
    }

    public int getLuong() {
        String loai = getXepLoai();
        if (loai.equals("Trung binh")) return 300;
        if (loai.equals("Kha")) return 400;
        if (loai.equals("Gioi")) return 500;
        if (loai.equals("Xuat sac")) return 700;
        return 0; // truot hoac khong du tuoi
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + getTuoi() + " " + getDiem() + " " + getXepLoai() + " " + getLuong();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        int dem = 0;
        long tong = 0;
        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine().trim();
            String ngaySinh = sc.nextLine().trim();
            double lyThuyet = Double.parseDouble(sc.nextLine().trim());
            double thucHanh = Double.parseDouble(sc.nextLine().trim());
            PhuHo ph = new PhuHo(i, ten, ngaySinh, lyThuyet, thucHanh);
            System.out.println(ph);
            if (ph.getLuong() > 0) dem++;
            tong += ph.getLuong();
        }
        System.out.println("So nguoi duoc nhan: " + dem);
        System.out.println("Tong luong: " + tong);
    }
}
