import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class NhanVien {
    private String chucVu, bacLuong, soHieu, hoTen;

    public NhanVien(String chucVu, String bacLuong, String soHieu, String hoTen) {
        this.chucVu = chucVu;
        this.bacLuong = bacLuong;
        this.soHieu = soHieu;
        this.hoTen = hoTen;
    }

    public String getChucVu() {
        return chucVu;
    }

    // luon du 2 chu so nen so sanh xau cung giong so sanh so
    public String getBacLuong() {
        return bacLuong;
    }

    public String getSoHieu() {
        return soHieu;
    }

    public String getHoTen() {
        return hoTen;
    }

    @Override
    public String toString() {
        return hoTen + " " + chucVu + " " + soHieu + " " + bacLuong;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<String, Integer> gioiHan = new HashMap<>(); // chuc vu -> so nguoi toi da
        gioiHan.put("GD", 1);
        gioiHan.put("TP", 3);
        gioiHan.put("PP", 3);
        HashMap<String, Integer> dem = new HashMap<>();     // chuc vu -> so nguoi da nhap

        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<NhanVien> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String s = sc.nextLine().trim();
            String chucVu = s.substring(0, 2);
            String bacLuong = s.substring(2, 4);
            String soHieu = s.substring(4, 7);
            String hoTen = s.substring(7).trim();

            dem.put(chucVu, dem.getOrDefault(chucVu, 0) + 1);
            if (gioiHan.containsKey(chucVu) && dem.get(chucVu) > gioiHan.get(chucVu)) {
                chucVu = "NV";
            }
            ds.add(new NhanVien(chucVu, bacLuong, soHieu, hoTen));
        }
        ds.sort(Comparator.comparing(NhanVien::getBacLuong).reversed()
                .thenComparing(NhanVien::getSoHieu)
                .thenComparing(NhanVien::getHoTen));

        int m = Integer.parseInt(sc.nextLine().trim());
        while (m-- > 0) {
            String[] a = sc.nextLine().trim().split("\\s+");
            String tuKhoa = a[1].toLowerCase();
            int k = 0;
            for (NhanVien nv : ds) {
                boolean dung;
                if (a[0].equals("TEN")) dung = nv.getHoTen().toLowerCase().contains(tuKhoa);
                else dung = nv.getChucVu().equals(a[1]);
                if (dung) {
                    System.out.println(nv);
                    k++;
                }
            }
            System.out.println("Tim thay: " + k);
        }
    }
}
