package J05008;

import java.util.Scanner;

class Point05008 {
    private int x;
    private int y;

    public Point05008(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public long cross(Point05008 other) {
        return (long) x * other.getY() - (long) other.getX() * y;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            Point05008[] points = new Point05008[n];
            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                int y = sc.nextInt();
                points[i] = new Point05008(x, y);
            }
            long sum = 0;
            for (int i = 0; i < n; i++) {
                sum += points[i].cross(points[(i + 1) % n]);
            }
            System.out.println(String.format("%.3f", Math.abs(sum) / 2.0));
        }
    }
}
