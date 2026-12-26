import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
        HashSet<BigInteger> ds = new HashSet<>(); // tu loai so trung
        while (sc.hasNext()) ds.add(new BigInteger(sc.next()));

        BigInteger tong = BigInteger.ZERO;
        BigInteger tich = BigInteger.ONE;
        for (BigInteger x : ds) {
            tong = tong.add(x);
            tich = tich.multiply(x);
        }
        System.out.println(tong);
        System.out.println(tich);
    }
}
