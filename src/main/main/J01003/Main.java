package J01003;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        if (a == 0) {
            if (b == 0) {
                System.out.println("VSN");
            } else {
                System.out.println("VN");
            }
        } else {
            double x = -b / a;
            if (x == 0) {
                x = 0;
            }
            System.out.println(String.format(Locale.US, "%.2f", x));
        }
    }
}
