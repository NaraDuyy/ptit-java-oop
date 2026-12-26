import java.util.Scanner;

class SoPhuc {
    private long thuc, ao;

    public SoPhuc(long thuc, long ao) {
        this.thuc = thuc;
        this.ao = ao;
    }

    public SoPhuc cong(SoPhuc p) {
        return new SoPhuc(thuc + p.thuc, ao + p.ao);
    }

    public SoPhuc tru(SoPhuc p) {
        return new SoPhuc(thuc - p.thuc, ao - p.ao);
    }

    // (a + bi)(c + di) = (ac - bd) + (ad + bc)i
    public SoPhuc nhan(SoPhuc p) {
        return new SoPhuc(thuc * p.thuc - ao * p.ao, thuc * p.ao + ao * p.thuc);
    }

    public long binhPhuongModun() {
        return thuc * thuc + ao * ao;
    }

    @Override
    public String toString() {
        if (ao == 0) return "" + thuc;
        if (thuc == 0) return ao + "i";
        if (ao < 0) return thuc + " - " + (-ao) + "i";
        return thuc + " + " + ao + "i";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        long max = 0;
        while (t-- > 0) {
            SoPhuc a = new SoPhuc(sc.nextLong(), sc.nextLong());
            SoPhuc b = new SoPhuc(sc.nextLong(), sc.nextLong());
            SoPhuc c = a.tru(b).nhan(a);
            SoPhuc tong = a.cong(b);
            SoPhuc d = tong.nhan(tong);
            System.out.println(c + ", " + d);
            max = Math.max(max, c.binhPhuongModun());
        }
        System.out.println("Max: " + max);
    }
}
