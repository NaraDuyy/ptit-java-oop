package J01010;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            String s = sc.next();
            StringBuilder sb = new StringBuilder();
            boolean valid = true;
            for (char c : s.toCharArray()) {
                switch (c) {
                    case '0':
                    case '8':
                    case '9':
                        sb.append('0');
                        break;
                    case '1':
                        sb.append('1');
                        break;
                    default:
                        valid = false;
                }
                if (!valid) {
                    break;
                }
            }
            if (!valid) {
                System.out.println("INVALID");
                continue;
            }
            String result = sb.toString().replaceFirst("^0+", "");
            if (result.isEmpty()) {
                System.out.println("INVALID");
            } else {
                System.out.println(result);
            }
        }
    }
}
