package J07073;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        List<MonHoc> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            int tinChi = Integer.parseInt(sc.nextLine().trim());
            String lyThuyet = sc.nextLine().trim();
            String thucHanh = sc.nextLine().trim();
            ds.add(new MonHoc(ma, ten, tinChi, lyThuyet, thucHanh));
        }
        sc.close();
        ds.stream()
                .filter(MonHoc::isTrucTuyen)
                .sorted(Comparator.comparing(MonHoc::getMa))
                .forEach(System.out::println);
    }
}

class MonHoc {
    private final String ma;
    private final String ten;
    private final int tinChi;
    private final String lyThuyet;
    private final String thucHanh;

    public MonHoc(String ma, String ten, int tinChi, String lyThuyet, String thucHanh) {
        this.ma = ma;
        this.ten = ten;
        this.tinChi = tinChi;
        this.lyThuyet = lyThuyet;
        this.thucHanh = thucHanh;
    }

    public String getMa() {
        return ma;
    }

    public boolean isTrucTuyen() {
        return thucHanh.equalsIgnoreCase("Truc tuyen") || thucHanh.endsWith(".ptit.edu.vn");
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %s %s", ma, ten, tinChi, lyThuyet, thucHanh);
    }
}
