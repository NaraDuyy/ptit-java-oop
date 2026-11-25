package J07072;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DANHSACH.in"));
        List<HoTen> ds = new ArrayList<>();
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            ds.add(new HoTen(line));
        }
        sc.close();
        ds.sort(Comparator.comparing(HoTen::getTen)
                .thenComparing(HoTen::getHo)
                .thenComparing(HoTen::getDem));
        for (HoTen h : ds) {
            System.out.println(h);
        }
    }
}

class HoTen {
    private final String ho;
    private final String dem;
    private final String ten;
    private final String day;

    public HoTen(String raw) {
        String[] tu = raw.trim().split("\\s+");
        for (int i = 0; i < tu.length; i++) {
            tu[i] = tu[i].substring(0, 1).toUpperCase() + tu[i].substring(1).toLowerCase();
        }
        this.ho = tu[0];
        this.ten = tu[tu.length - 1];
        if (tu.length > 2) {
            this.dem = String.join(" ", Arrays.copyOfRange(tu, 1, tu.length - 1));
        } else {
            this.dem = "";
        }
        this.day = String.join(" ", tu);
    }

    public String getHo() {
        return ho;
    }

    public String getDem() {
        return dem;
    }

    public String getTen() {
        return ten;
    }

    @Override
    public String toString() {
        return day;
    }
}
