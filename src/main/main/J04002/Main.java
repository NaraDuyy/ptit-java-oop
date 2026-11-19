package J04002;
import java.util.Scanner;

class Rectange {
    private double width;
    private double height;
    private String color;

    public Rectange() {
        this.width = 1;
        this.height = 1;
    }

    public Rectange(double width, double height, String color) {
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double findArea() {
        return width * height;
    }

    public double findPerimeter() {
        return 2 * (width + height);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double width = sc.nextDouble();
        double height = sc.nextDouble();
        String color = sc.next();
        if (!isPositiveInteger(width) || !isPositiveInteger(height)) {
            System.out.println("INVALID");
            return;
        }
        Rectange r = new Rectange(width, height, color);
        String normalized = color.substring(0, 1).toUpperCase() + color.substring(1).toLowerCase();
        System.out.printf("%d %d %s%n", (long) r.findPerimeter(), (long) r.findArea(), normalized);
    }

    private static boolean isPositiveInteger(double x) {
        return x > 0 && x == Math.floor(x);
    }
}
