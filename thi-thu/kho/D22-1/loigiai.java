import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
        long tong = 0;
        while (sc.hasNext()) {
            try {
                long x = Long.parseLong(sc.next());
                if (x > Integer.MAX_VALUE) tong += x;
            } catch (NumberFormatException e) {
                // khong phai so long thi bo qua
            }
        }
        System.out.println(tong);
    }
}
