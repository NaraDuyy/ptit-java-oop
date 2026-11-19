package J05032;

import java.util.Scanner;

class NguoiDung05032 {
    private String ten;
    private int ngay;
    private int thang;
    private int nam;

    public NguoiDung05032(String ten, String ngaySinh) {
        String[] p = ngaySinh.split("/");
        this.ten = ten;
        this.ngay = Integer.parseInt(p[0]);
        this.thang = Integer.parseInt(p[1]);
        this.nam = Integer.parseInt(p[2]);
    }

    public String getTen() {
        return ten;
    }

    public int getKey() {
        return nam * 10000 + thang * 100 + ngay;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        NguoiDung05032 treNhat = null;
        NguoiDung05032 giaNhat = null;
        for (int i = 0; i < n; i++) {
            NguoiDung05032 x = new NguoiDung05032(sc.next(), sc.next());
            if (treNhat == null || x.getKey() > treNhat.getKey()) {
                treNhat = x;
            }
            if (giaNhat == null || x.getKey() < giaNhat.getKey()) {
                giaNhat = x;
            }
        }
        System.out.println(treNhat.getTen());
        System.out.println(giaNhat.getTen());
    }
}
