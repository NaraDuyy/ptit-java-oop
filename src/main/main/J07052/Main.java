package J07052;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("THISINH.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        List<ThiSinh> danhSach = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String hoTen = sc.nextLine().trim();
            int toan = diemSangPhay(sc.nextLine());
            int ly = diemSangPhay(sc.nextLine());
            int hoa = diemSangPhay(sc.nextLine());
            danhSach.add(new ThiSinh(ma, hoTen, toan, ly, hoa));
        }
        int chiTieu = Integer.parseInt(sc.nextLine().trim());
        sc.close();
        List<ThiSinh> xepHang = new ArrayList<>(danhSach);
        xepHang.sort((a, b) -> {
            if (a.getDiemXetTuyen() != b.getDiemXetTuyen()) {
                return Integer.compare(b.getDiemXetTuyen(), a.getDiemXetTuyen());
            }
            return a.getMa().compareTo(b.getMa());
        });
        int viTri = Math.max(0, Math.min(chiTieu, xepHang.size()) - 1);
        int diemChuan = xepHang.get(viTri).getDiemXetTuyen();
        System.out.println(dinhDangMotSo(diemChuan));
        for (ThiSinh ts : xepHang) {
            System.out.println(ts.getMa() + " " + ts.getHoTen() + " " + dinhDangGon(ts.getUuTien()) + " "
                    + dinhDangGon(ts.getDiemXetTuyen()) + " " + ts.getTrangThai(diemChuan));
        }
    }

    private static int diemSangPhay(String s) {
        return (int) Math.round(Double.parseDouble(s.trim()) * 10);
    }

    private static String dinhDangMotSo(int t) {
        return (t / 10) + "." + (t % 10);
    }

    private static String dinhDangGon(int t) {
        if (t % 10 == 0) {
            return String.valueOf(t / 10);
        }
        return (t / 10) + "." + (t % 10);
    }
}

class ThiSinh {
    private final String ma;
    private final String hoTen;
    private final int toan;
    private final int ly;
    private final int hoa;
    private final int uuTien;

    public ThiSinh(String ma, String hoTen, int toan, int ly, int hoa) {
        this.ma = ma;
        this.hoTen = chuanHoa(hoTen);
        this.toan = toan;
        this.ly = ly;
        this.hoa = hoa;
        this.uuTien = uuTienKhuVuc(ma);
    }

    private static int uuTienKhuVuc(String ma) {
        String kv = ma.substring(0, 3);
        if (kv.equals("KV1")) {
            return 5;
        }
        if (kv.equals("KV2")) {
            return 10;
        }
        if (kv.equals("KV3")) {
            return 25;
        }
        return 0;
    }

    private static String chuanHoa(String s) {
        String[] tu = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String t : tu) {
            String chu = t.toLowerCase();
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(Character.toUpperCase(chu.charAt(0))).append(chu.substring(1));
        }
        return sb.toString();
    }

    public String getMa() {
        return ma;
    }

    public String getHoTen() {
        return hoTen;
    }

    public int getUuTien() {
        return uuTien;
    }

    public int getDiemXetTuyen() {
        return 2 * toan + ly + hoa + uuTien;
    }

    public String getTrangThai(int diemChuan) {
        if (getDiemXetTuyen() >= diemChuan) {
            return "TRUNG TUYEN";
        }
        return "TRUOT";
    }

    @Override
    public String toString() {
        return ma + " " + hoTen + " " + getDiemXetTuyen();
    }
}
