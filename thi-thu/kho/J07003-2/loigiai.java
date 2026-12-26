import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        int tongBuoc = 0;
        while (sc.hasNext()) {
            String s = sc.next();
            try {
                new BigInteger(s); // chi de kiem tra, sai thi nhay xuong catch

                String kq = s;
                while (s.length() > 1) {
                    int nua = s.length() / 2;
                    BigInteger a = new BigInteger(s.substring(0, nua));
                    BigInteger b = new BigInteger(s.substring(nua));
                    s = a.add(b).toString();
                    kq += " -> " + s;
                    tongBuoc++;
                }
                System.out.println(kq);
            } catch (NumberFormatException e) {
                System.out.println("Du lieu sai");
            }
        }
        sc.close();
        System.out.println("Tong so buoc: " + tongBuoc);
    }
}
