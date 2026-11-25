package J07077;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("BIEUTHUC.in"));
        int t = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < t; i++) {
            String s = sc.next();
            System.out.println(new BieuThuc(s).tinh());
        }
        sc.close();
    }
}

class BieuThuc {
    private final String s;
    private int pos;

    public BieuThuc(String s) {
        this.s = s;
        this.pos = 0;
    }

    public long tinh() {
        return bieuThuc();
    }

    private long bieuThuc() {
        long kq = hang();
        while (pos < s.length() && (s.charAt(pos) == '+' || s.charAt(pos) == '-')) {
            char op = s.charAt(pos++);
            long r = hang();
            if (op == '+') {
                kq = kq + r;
            } else {
                kq = kq - r;
            }
        }
        return kq;
    }

    private long hang() {
        long kq = nhanTu();
        while (pos < s.length() && (s.charAt(pos) == '*' || s.charAt(pos) == '/')) {
            char op = s.charAt(pos++);
            long r = nhanTu();
            if (op == '*') {
                kq = kq * r;
            } else {
                kq = kq / r;
            }
        }
        return kq;
    }

    private long nhanTu() {
        if (s.charAt(pos) == '(') {
            pos++;
            long kq = bieuThuc();
            pos++;
            return kq;
        }
        long kq = 0;
        while (pos < s.length() && Character.isDigit(s.charAt(pos))) {
            kq = kq * 10 + (s.charAt(pos++) - '0');
        }
        return kq;
    }
}
