package J04004;

import java.util.Scanner;

class PhanSo04004 {
    private long tu;
    private long mau;

    public PhanSo04004(long tu, long mau) {
        this.tu = tu;
        this.mau = mau;
    }

    public long getTu() {
        return tu;
    }

    public long getMau() {
        return mau;
    }

    public PhanSo04004 cong(PhanSo04004 other) {
        long newTu = this.tu * other.mau + other.tu * this.mau;
        long newMau = this.mau * other.mau;
        return new PhanSo04004(newTu, newMau);
    }

    public PhanSo04004 toiGian() {
        long d = gcd(tu, mau);
        return new PhanSo04004(tu / d, mau / d);
    }

    private static long gcd(long a, long b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }

    @Override
    public String toString() {
        return tu + "/" + mau;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long tu1 = sc.nextLong();
        long mau1 = sc.nextLong();
        long tu2 = sc.nextLong();
        long mau2 = sc.nextLong();
        PhanSo04004 p = new PhanSo04004(tu1, mau1);
        PhanSo04004 q = new PhanSo04004(tu2, mau2);
        System.out.println(p.cong(q).toiGian());
    }
}
