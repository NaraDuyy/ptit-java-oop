import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class SinhVien {
    private String ten;
    private int soPhien = 0;
    private long tong = 0, daiNhat = 0;

    public SinhVien(String ten) {
        this.ten = ten;
    }

    public void themPhien(long phut) {
        soPhien++;
        tong += phut;
        daiNhat = Math.max(daiNhat, phut);
    }

    public String getTen() {
        return ten;
    }

    public int getSoPhien() {
        return soPhien;
    }

    public long getTong() {
        return tong;
    }

    @Override
    public String toString() {
        return ten + " " + soPhien + " " + tong + " " + daiNhat;
    }
}

public class Main {
    public static void main(String[] args) throws IOException, ParseException {
        Scanner sc = new Scanner(new File("ONLINE.in"));
        // MM la thang, mm la phut, HH la gio 0-23
        SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        int n = Integer.parseInt(sc.nextLine().trim());
        HashMap<String, SinhVien> map = new HashMap<>(); // ho ten -> sinh vien
        int loi = 0;
        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine().trim();
            long batDau = f.parse(sc.nextLine().trim()).getTime(); // mili giay
            long ketThuc = f.parse(sc.nextLine().trim()).getTime();
            if (ketThuc <= batDau) {
                loi++;
                continue;
            }
            if (!map.containsKey(ten)) map.put(ten, new SinhVien(ten));
            map.get(ten).themPhien((ketThuc - batDau) / 1000 / 60);
        }

        ArrayList<SinhVien> ds = new ArrayList<>(map.values());
        ds.sort(Comparator.comparing(SinhVien::getTong).reversed()
                .thenComparing(SinhVien::getSoPhien)
                .thenComparing(SinhVien::getTen));
        for (SinhVien sv : ds) System.out.println(sv);
        System.out.println("Phien loi: " + loi);
    }
}
