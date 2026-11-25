package J03007;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            String s = sc.next();
            boolean palindrome = new StringBuilder(s).reverse().toString().equals(s);
            boolean edgeEights = s.charAt(0) == '8' && s.charAt(s.length() - 1) == '8';
            int sum = 0;
            for (char c : s.toCharArray()) {
                sum += c - '0';
            }
            boolean beautiful = palindrome && edgeEights && sum % 10 == 0;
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
