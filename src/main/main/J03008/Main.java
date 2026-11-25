package J03008;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            String s = sc.next();
            boolean palindrome = new StringBuilder(s).reverse().toString().equals(s);
            boolean onlyPrimeDigits = true;
            for (char c : s.toCharArray()) {
                if (c != '2' && c != '3' && c != '5' && c != '7') {
                    onlyPrimeDigits = false;
                    break;
                }
            }
            boolean beautiful = palindrome && onlyPrimeDigits;
            if (beautiful) {
                sb.append("YES");
            } else {
                sb.append("NO");
            }
            sb.append("\n");
        }
        System.out.print(sb);
    }
}
