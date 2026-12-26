import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
        long tong = 0;
        while (sc.hasNext()) {
            String s = sc.next();
            try {
                tong += Integer.parseInt(s);
            } catch (NumberFormatException e) {
                // khong phai so int thi bo qua
            }
        }
        System.out.println(tong);
    }
}
