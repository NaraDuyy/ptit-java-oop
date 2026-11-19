package J07008;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DAYSO.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        sc.close();
        ArrayList<String> dsCon = new ArrayList<>();
        for (int mask = 1; mask < (1 << n); mask++) {
            if (Integer.bitCount(mask) < 2) {
                continue;
            }
            boolean tangDan = true;
            int truoc = Integer.MIN_VALUE;
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if (((mask >> i) & 1) == 1) {
                    if (a[i] <= truoc) {
                        tangDan = false;
                        break;
                    }
                    truoc = a[i];
                    if (sb.length() > 0) {
                        sb.append(' ');
                    }
                    sb.append(a[i]);
                }
            }
            if (tangDan) {
                dsCon.add(sb.toString());
            }
        }
        Collections.sort(dsCon);
        StringBuilder out = new StringBuilder();
        for (String s : dsCon) {
            out.append(s).append('\n');
        }
        System.out.print(out);
    }
}
