package J07085;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.math.BigInteger;
import java.util.ArrayList;

public class Main {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"))) {
            ArrayList<String> ds = (ArrayList<String>) ois.readObject();
            for (String s : ds) {
                StringBuilder so = new StringBuilder();
                int tong = 0;
                for (char c : s.toCharArray()) {
                    if (Character.isDigit(c)) {
                        so.append(c);
                        tong += c - '0';
                    }
                }
                if (so.length() == 0) {
                    System.out.println("0 0");
                } else {
                    System.out.println(new BigInteger(so.toString()) + " " + tong);
                }
            }
        }
    }
}
