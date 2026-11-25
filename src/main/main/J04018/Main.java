package J04018;

import java.util.Scanner;

class Complex {
    private final long re;
    private final long im;

    public Complex(long re, long im) {
        this.re = re;
        this.im = im;
    }

    public long getRe() {
        return re;
    }

    public long getIm() {
        return im;
    }

    public Complex add(Complex other) {
        return new Complex(re + other.re, im + other.im);
    }

    public Complex multiply(Complex other) {
        return new Complex(re * other.re - im * other.im, re * other.im + im * other.re);
    }

    @Override
    public String toString() {
        String dau;
        if (im < 0) {
            dau = " - ";
        } else {
            dau = " + ";
        }
        return re + dau + Math.abs(im) + "i";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            Complex a = new Complex(sc.nextLong(), sc.nextLong());
            Complex b = new Complex(sc.nextLong(), sc.nextLong());
            Complex sum = a.add(b);
            Complex c = sum.multiply(a);
            Complex d = sum.multiply(sum);
            System.out.println(c + ", " + d);
        }
    }
}
