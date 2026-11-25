package J03040;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            String plate = sc.next();
            StringBuilder digits = new StringBuilder();
            for (char c : plate.toCharArray()) {
                if (c >= '0' && c <= '9') {
                    digits.append(c);
                }
            }
            String last5 = digits.substring(digits.length() - 5);
            if (isBeautiful(last5)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }

    private static boolean isBeautiful(String d) {
        boolean increasing = true;
        for (int i = 0; i < 4; i++) {
            if (d.charAt(i) >= d.charAt(i + 1)) {
                increasing = false;
            }
        }
        boolean allEqual = d.chars().distinct().count() == 1;
        boolean threeAndTwo = d.charAt(0) == d.charAt(1) && d.charAt(1) == d.charAt(2) && d.charAt(3) == d.charAt(4);
        boolean lucky = d.chars().allMatch(c -> c == '6' || c == '8');
        return increasing || allEqual || threeAndTwo || lucky;
    }
}
