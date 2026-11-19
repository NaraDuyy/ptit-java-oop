package J05033;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class ThoiGian05033 {
    private int gio;
    private int phut;
    private int giay;

    public ThoiGian05033(int gio, int phut, int giay) {
        this.gio = gio;
        this.phut = phut;
        this.giay = giay;
    }

    public int getGio() {
        return gio;
    }

    public int getPhut() {
        return phut;
    }

    public int getGiay() {
        return giay;
    }

    @Override
    public String toString() {
        return String.format("%d %d %d", gio, phut, giay);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<ThoiGian05033> danhSach = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int gio = sc.nextInt();
            int phut = sc.nextInt();
            int giay = sc.nextInt();
            danhSach.add(new ThoiGian05033(gio, phut, giay));
        }
        danhSach.sort(Comparator.comparingInt(ThoiGian05033::getGio)
                .thenComparingInt(ThoiGian05033::getPhut)
                .thenComparingInt(ThoiGian05033::getGiay));
        for (ThoiGian05033 t : danhSach) {
            System.out.println(t);
        }
    }
}
