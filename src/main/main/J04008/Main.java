package J04008;
import java.util.Scanner;

class Point08 {
    private double x, y;

    public Point08(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double distance(Point08 other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public double cross(Point08 b, Point08 c) {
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
            Point08 p1 = new Point08(sc.nextDouble(), sc.nextDouble());
            Point08 p2 = new Point08(sc.nextDouble(), sc.nextDouble());
            Point08 p3 = new Point08(sc.nextDouble(), sc.nextDouble());
            if (Math.abs(p1.cross(p2, p3)) < 1e-9) {
                System.out.println("INVALID");
            } else {
                double perimeter = p1.distance(p2) + p2.distance(p3) + p3.distance(p1);
                System.out.printf("%.3f%n", perimeter);
            }
        }
    }
}
