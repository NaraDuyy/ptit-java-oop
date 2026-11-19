package J04019;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    static class Point {
        private double x;
        private double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public double getX() {
            return x;
        }

        public double getY() {
            return y;
        }

        public static Point nextPoint(Scanner sc) {
            return new Point(sc.nextDouble(), sc.nextDouble());
        }

        public double distanceTo(Point other) {
            return Math.hypot(x - other.x, y - other.y);
        }
    }

    static class Triangle {
        private Point a;
        private Point b;
        private Point c;

        public Triangle(Point a, Point b, Point c) {
            this.a = a;
            this.b = b;
            this.c = c;
        }

        public boolean valid() {
            double cross = (b.getX() - a.getX()) * (c.getY() - a.getY()) - (b.getY() - a.getY()) * (c.getX() - a.getX());
            return Math.abs(cross) > 1e-9;
        }

        public String getPerimeter() {
            double perimeter = a.distanceTo(b) + b.distanceTo(c) + c.distanceTo(a);
            return String.format(Locale.US, "%.3f", perimeter);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- >0){
            Triangle a = new Triangle(Point.nextPoint(sc), Point.nextPoint(sc), Point.nextPoint(sc));
            if(!a.valid()){
                System.out.println("INVALID");
            } else{
                System.out.println(a.getPerimeter());
            }
        }
    }
}
