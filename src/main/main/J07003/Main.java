package J07003;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        String s = sc.next();
        sc.close();
        while (s.length() > 1) {
            int half = s.length() / 2;
            BigInteger sum = new BigInteger(s.substring(0, half)).add(new BigInteger(s.substring(half)));
            s = sum.toString();
            System.out.println(s);
        }
    }
}
