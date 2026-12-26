import java.io.*;
import java.util.*;

class ThiSinh {
    private String ma, ten;
    private int tuoi, diem;

    public ThiSinh(int stt, String ten, String ngaySinh, double lt, double th) {
        this.ma = String.format("PH%02d", stt);
        this.ten = chuanHoa(ten);
        this.tuoi = 2021 - Integer.parseInt(ngaySinh.split("/")[2]);
        double d = (lt + th) / 2;
        if (lt >= 8 && th >= 8) d += 1;
        else if (lt >= 7.5 && th >= 7.5) d += 0.5;
        this.diem = (int) Math.min(10, Math.round(d));
    }

    private String chuanHoa(String s) {
        String kq = "";
        for (String x : s.trim().toLowerCase().split("\\s+")) {
            kq += x.substring(0, 1).toUpperCase() + x.substring(1) + " ";
        }
        return kq.trim();
    }

    public String getXepLoai() {
        if (diem < 5) return "Truot";
        if (diem <= 6) return "Trung binh";
        if (diem == 7) return "Kha";
        if (diem == 8) return "Gioi";
        return "Xuat sac";
    }

    @Override
    public String toString() { return ma + " " + ten + " " + tuoi + " " + diem + " " + getXepLoai(); }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("XETTUYEN.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine();
            String ngay = sc.nextLine().trim();
            double lt = Double.parseDouble(sc.nextLine().trim());
            double th = Double.parseDouble(sc.nextLine().trim());
            System.out.println(new ThiSinh(i, ten, ngay, lt, th));
        }
    }
}
