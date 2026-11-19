package J07022;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        List<String> ds = new ArrayList<>();
        while (sc.hasNext()) {
            String s = sc.next();
            if (!laSoInt(s)) {
                ds.add(s);
            }
        }
        sc.close();
        Collections.sort(ds);
        System.out.println(String.join(" ", ds));
    }

    static boolean laSoInt(String s) {
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
