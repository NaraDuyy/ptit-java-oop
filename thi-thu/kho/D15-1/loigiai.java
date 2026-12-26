import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DAYSO.in"));
        int n = sc.nextInt();
        ArrayList<BigInteger> ds = new ArrayList<>();
        BigInteger tong = BigInteger.ZERO;
        for (int i = 0; i < n; i++) {
            BigInteger x = new BigInteger(sc.next());
            ds.add(x);
            tong = tong.add(x);
        }
        System.out.println(Collections.min(ds));
        System.out.println(Collections.max(ds));
        System.out.println(tong);
    }
}
