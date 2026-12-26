import java.util.Scanner;

class Point {
    private int x, y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    // binh phuong khoang cach, la so nguyen nen khong sai so
    public long binhPhuongKhoangCach(Point p) {
        long dx = x - p.x;
        long dy = y - p.y;
        return dx * dx + dy * dy;
    }
}

class Triangle {
    private Point a, b, c;

    public Triangle(Point a, Point b, Point c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    private long tinhS() {
        long s = (long) (b.getX() - a.getX()) * (c.getY() - a.getY())
                - (long) (c.getX() - a.getX()) * (b.getY() - a.getY());
        return Math.abs(s);
    }

    public boolean hopLe() {
        return tinhS() != 0;
    }

    public double getDienTich() {
        return tinhS() / 2.0;
    }

    public double getChuVi() {
        return Math.sqrt(a.binhPhuongKhoangCach(b))
                + Math.sqrt(b.binhPhuongKhoangCach(c))
                + Math.sqrt(c.binhPhuongKhoangCach(a));
    }

    public String getLoai() {
        long x = a.binhPhuongKhoangCach(b);
        long y = b.binhPhuongKhoangCach(c);
        long z = c.binhPhuongKhoangCach(a);
        long max = Math.max(x, Math.max(y, z));
        long haiCanhKia = x + y + z - max;
        if (max == haiCanhKia) return "VUONG";
        if (max > haiCanhKia) return "TU";
        return "NHON";
    }

    @Override
    public String toString() {
        return String.format("%.3f %.3f %s", getChuVi(), getDienTich(), getLoai());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        double max = 0;
        while (t-- > 0) {
            Point a = new Point(sc.nextInt(), sc.nextInt());
            Point b = new Point(sc.nextInt(), sc.nextInt());
            Point c = new Point(sc.nextInt(), sc.nextInt());
            Triangle tg = new Triangle(a, b, c);
            if (tg.hopLe()) {
                System.out.println(tg);
                max = Math.max(max, tg.getDienTich());
            } else {
                System.out.println("INVALID");
            }
        }
        System.out.println(String.format("Dien tich lon nhat: %.3f", max));
    }
}
