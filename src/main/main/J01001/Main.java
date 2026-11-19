package J01001;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        if (a <= 0 || b <= 0) {
            System.out.println("0 0");
        } else {
            System.out.println(2 * (a + b) + " " + a * b);
        }
    }
}
