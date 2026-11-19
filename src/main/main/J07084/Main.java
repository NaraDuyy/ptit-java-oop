package J07084;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("ONLINE.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<SinhVien> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine().trim();
            String bd = sc.nextLine().trim();
            String kt = sc.nextLine().trim();
            ds.add(new SinhVien(ten, bd, kt));
        }
        Collections.sort(ds);
        for (SinhVien sv : ds) {
            System.out.println(sv);
        }
        sc.close();
    }
}

class SinhVien implements Comparable<SinhVien> {
    private String ten;
    private long phut;

    public SinhVien(String ten, String batDau, String ketThuc) {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        this.ten = ten;
        this.phut = Duration.between(LocalDateTime.parse(batDau, f), LocalDateTime.parse(ketThuc, f)).toMinutes();
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public long getPhut() {
        return phut;
    }

    public void setPhut(long phut) {
        this.phut = phut;
    }

    @Override
    public int compareTo(SinhVien o) {
        if (phut != o.phut) {
            return Long.compare(o.phut, phut);
        }
        return ten.compareTo(o.ten);
    }

    @Override
    public String toString() {
        return String.format("%s %d", ten, phut);
    }
}
