package J07007;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("VANBAN.in"));
        TreeSet<String> tu = new TreeSet<>();
        while (sc.hasNext()) {
            tu.add(sc.next().toLowerCase());
        }
        sc.close();
        for (String t : tu) {
            System.out.println(t);
        }
    }
}
