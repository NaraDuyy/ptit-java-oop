import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeSet;

public class Main {
    static boolean laInt(String s) {
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    static boolean laSo(String s) {
        try {
            Double.parseDouble(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        ArrayList<String> nhomSo = new ArrayList<>();
        TreeSet<String> nhomChu = new TreeSet<>(); // tu sap xep va bo trung
        while (sc.hasNext()) {
            String tu = sc.next();
            if (laInt(tu)) continue;
            if (laSo(tu)) nhomSo.add(tu);
            else nhomChu.add(tu);
        }
        sc.close();

        // giu nguyen dang xau, chi doi sang double de so sanh
        nhomSo.sort(Comparator.comparing(s -> Double.parseDouble(s)));

        if (nhomSo.isEmpty()) System.out.println("KHONG CO");
        else System.out.println(String.join(" ", nhomSo));

        if (nhomChu.isEmpty()) System.out.println("KHONG CO");
        else System.out.println(String.join(" ", nhomChu));
    }
}
