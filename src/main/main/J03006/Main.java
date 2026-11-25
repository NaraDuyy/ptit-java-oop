package J03006;
import java.util.Scanner;

class SoDep03006 {
    public static boolean laSoDep(String s) {
        for (int i = 0; i < s.length(); i++) {
            if ((s.charAt(i) - '0') % 2 != 0) {
                return false;
            }
        }
        int trai = 0;
        int phai = s.length() - 1;
        while (trai < phai) {
            if (s.charAt(trai) != s.charAt(phai)) {
                return false;
            }
            trai++;
            phai--;
        }
        return true;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            String s = sc.next();
            if (SoDep03006.laSoDep(s)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
