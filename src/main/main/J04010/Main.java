package J04010;
import java.util.Scanner;

class Point10 {
    private double x, y;

    public Point10(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double distance(Point10 other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public double cross(Point10 b, Point10 c) {
        return (b.x - this.x) * (c.y - this.y) - (b.y - this.y) * (c.x - this.x);
    }

    @Override
    public String toString() {
        return String.format("(%.4f, %.4f)", x, y);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            Point10 p1 = new Point10(sc.nextDouble(), sc.nextDouble());
            Point10 p2 = new Point10(sc.nextDouble(), sc.nextDouble());
            Point10 p3 = new Point10(sc.nextDouble(), sc.nextDouble());
            if (Math.abs(p1.cross(p2, p3)) < 1e-9) {
                System.out.println("INVALID");
            } else {
                double a = p1.distance(p2);
                double b = p2.distance(p3);
                double c = p3.distance(p1);
                double s = (a + b + c) / 2;
                double area = Math.sqrt(Math.max(0, s * (s - a) * (s - b) * (s - c)));
                double r = a * b * c / (4 * area);
                System.out.printf("%.3f%n", Math.PI * r * r);
            }
        }
    }
}
