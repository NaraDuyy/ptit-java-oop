import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeMap;

class VanDongVien {
    private String ma, ten, donVi;
    private int thucTe, uuTien; // tinh bang giay

    public VanDongVien(String ma, String ten, String donVi, String ngaySinh, String xuatPhat, String denDich) {
        this.ma = ma;
        this.ten = ten;
        this.donVi = donVi;
        this.thucTe = doiGiay(denDich) - doiGiay(xuatPhat);
        int tuoi = 2021 - Integer.parseInt(ngaySinh.split("/")[2]);
        if (tuoi < 18) uuTien = 0;
        else if (tuoi < 25) uuTien = 1;
        else if (tuoi < 32) uuTien = 2;
        else uuTien = 3;
    }

    private int doiGiay(String s) {
        String[] a = s.split(":");
        return Integer.parseInt(a[0]) * 3600 + Integer.parseInt(a[1]) * 60 + Integer.parseInt(a[2]);
    }

    private String dinhDang(int giay) {
        return String.format("%02d:%02d:%02d", giay / 3600, giay % 3600 / 60, giay % 60);
    }

    public String getMa() {
        return ma;
    }

    public String getDonVi() {
        return donVi;
    }

    public int getXepHang() {
        return thucTe - uuTien;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + dinhDang(thucTe) + " " + dinhDang(uuTien) + " " + dinhDang(getXepHang());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<VanDongVien> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ma = String.format("VDV%02d", i);
            String ten = sc.nextLine().trim();
            String donVi = sc.nextLine().trim();
            String ngaySinh = sc.nextLine().trim();
            String xuatPhat = sc.nextLine().trim();
            String denDich = sc.nextLine().trim();
            ds.add(new VanDongVien(ma, ten, donVi, ngaySinh, xuatPhat, denDich));
        }
        ds.sort(Comparator.comparing(VanDongVien::getXepHang).thenComparing(VanDongVien::getMa));

        TreeMap<String, Integer> diem = new TreeMap<>(); // don vi -> tong diem
        int hang = 1;
        for (int i = 0; i < n; i++) {
            VanDongVien vdv = ds.get(i);
            // khac thanh tich nguoi truoc thi moi doi hang, bang thi giu hang cu
            if (i > 0 && vdv.getXepHang() != ds.get(i - 1).getXepHang()) hang = i + 1;
            System.out.println(vdv + " " + hang);

            int d = 1;
            if (hang == 1) d = 5;
            else if (hang == 2) d = 3;
            else if (hang == 3) d = 2;
            diem.put(vdv.getDonVi(), diem.getOrDefault(vdv.getDonVi(), 0) + d);
        }

        System.out.println("DIEM DON VI");
        // ten don vi da tang dan san, sort theo diem van giu thu tu do khi bang nhau
        ArrayList<String> dv = new ArrayList<>(diem.keySet());
        dv.sort((a, b) -> diem.get(b) - diem.get(a));
        for (String x : dv) System.out.println(x + " " + diem.get(x));
    }
}
