import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    static boolean laInt(String s) {
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    static boolean laLong(String s) {
        try {
            Long.parseLong(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        long tong = 0; // tong nhieu so int co the vuot qua int
        int soLong = 0, soKhac = 0;
        while (sc.hasNext()) {
            String tu = sc.next();
            if (laInt(tu)) tong += Integer.parseInt(tu);
            else if (laLong(tu)) soLong++;
            else soKhac++;
        }
        sc.close();
        System.out.println("Tong int: " + tong);
        System.out.println("So luong long: " + soLong);
        System.out.println("So luong khac: " + soKhac);
    }
}
