import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Scanner;

class HoTen {
    private String ho, ten, demVaTen;

    public HoTen(String s) {
        // tach cac tu, bo khoang trong thua
        String[] tu = s.trim().toLowerCase().split("\\s+");
        ho = tu[0].toUpperCase();
        ten = vietHoaDau(tu[tu.length - 1]);
        demVaTen = "";
        for (int i = 1; i < tu.length; i++) {
            demVaTen += vietHoaDau(tu[i]) + " ";
        }
        demVaTen = demVaTen.trim();
    }

    private String vietHoaDau(String tu) {
        return tu.substring(0, 1).toUpperCase() + tu.substring(1);
    }

    public String getHo() {
        return ho;
    }

    public String getTen() {
        return ten;
    }

    @Override
    public String toString() {
        return demVaTen + ", " + ho;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<HoTen> ds = new ArrayList<>();
        HashSet<String> cacHo = new HashSet<>(); // HashSet tu bo phan tu trung
        for (int i = 0; i < n; i++) {
            HoTen x = new HoTen(sc.nextLine());
            ds.add(x);
            cacHo.add(x.getHo());
        }

        // sort giu nguyen thu tu nhap khi bang nhau
        ds.sort(Comparator.comparing(HoTen::getTen).thenComparing(HoTen::getHo));

        for (HoTen x : ds) System.out.println(x);
        System.out.println("So ho khac nhau: " + cacHo.size());
    }
}
