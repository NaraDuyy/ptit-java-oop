package J04014;

import java.math.BigInteger;
import java.util.Scanner;

class PhanSo04014 {
    private BigInteger tu;
    private BigInteger mau;

    public PhanSo04014(BigInteger tu, BigInteger mau) {
        if (mau.signum() < 0) {
            tu = tu.negate();
            mau = mau.negate();
        }
        BigInteger uoc = tu.gcd(mau);
        this.tu = tu.divide(uoc);
        this.mau = mau.divide(uoc);
    }

    public PhanSo04014 cong(PhanSo04014 other) {
        return new PhanSo04014(tu.multiply(other.mau).add(other.tu.multiply(mau)), mau.multiply(other.mau));
    }

    public PhanSo04014 nhan(PhanSo04014 other) {
        return new PhanSo04014(tu.multiply(other.tu), mau.multiply(other.mau));
    }

    public PhanSo04014 binhPhuong() {
        return nhan(this);
    }

    @Override
    public String toString() {
        return tu + "/" + mau;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            PhanSo04014 a = new PhanSo04014(sc.nextBigInteger(), sc.nextBigInteger());
            PhanSo04014 b = new PhanSo04014(sc.nextBigInteger(), sc.nextBigInteger());
            PhanSo04014 c = a.cong(b).binhPhuong();
            PhanSo04014 d = a.nhan(b).nhan(c);
            System.out.println(c + " " + d);
        }
    }
}
