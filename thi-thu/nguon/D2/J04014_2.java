import java.util.Scanner;

class PhanSo {
    private long tu, mau;

    // Ham khoi tao: dua dau am len tu so va rut gon luon
    public PhanSo(long tu, long mau) {
        if (mau < 0) {
            tu = -tu;
            mau = -mau;
        }
        long u = ucln(Math.abs(tu), mau);
        this.tu = tu / u;
        this.mau = mau / u;
    }

    private static long ucln(long a, long b) {
        while (b != 0) {
            long du = a % b;
            a = b;
            b = du;
        }
        return a;
    }

    public PhanSo cong(PhanSo p) {
        return new PhanSo(tu * p.mau + p.tu * mau, mau * p.mau);
    }

    public PhanSo tru(PhanSo p) {
        return new PhanSo(tu * p.mau - p.tu * mau, mau * p.mau);
    }

    public PhanSo nhan(PhanSo p) {
        return new PhanSo(tu * p.tu, mau * p.mau);
    }

    public PhanSo chia(PhanSo p) {
        return new PhanSo(tu * p.mau, mau * p.tu);
    }

    // Mau so luon duong nen nhan cheo de so sanh duoc
    public String soSanh(PhanSo p) {
        long trai = tu * p.mau;
        long phai = p.tu * mau;
        if (trai > phai) return "LON HON";
        if (trai < phai) return "NHO HON";
        return "BANG NHAU";
    }

    @Override
    public String toString() {
        if (mau == 1) return "" + tu;
        return tu + "/" + mau;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            PhanSo a = new PhanSo(sc.nextLong(), sc.nextLong());
            PhanSo b = new PhanSo(sc.nextLong(), sc.nextLong());
            PhanSo tong = a.cong(b);
            PhanSo c = tong.nhan(tong);
            PhanSo d = c.chia(a).tru(b);
            System.out.println(c + " " + d + " " + a.soSanh(b));
        }
    }
}
