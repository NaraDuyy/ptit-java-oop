package J04003;
import java.util.Scanner;
class PhanSo{
    private long tu,mau;

    public PhanSo(long tu, long mau){
        long g = gcd(tu,mau);
        this.tu = tu / g;
        this.mau = mau / g;
    }
    private static long gcd(long a, long b){
        if(b == 0) return a;
        else return gcd(b, a%b);
    }

    @Override
    public String toString(){
        return tu + "/" + mau;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        PhanSo p = new PhanSo(a,b);
        System.out.println(p);
    }
}
