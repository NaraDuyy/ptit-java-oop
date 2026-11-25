package J02037;

import java.util.Scanner;

public class Main {
    private static String nextNonEmptyLine(Scanner sc) {
        String line = sc.nextLine().trim();
        while (line.isEmpty()) {
            line = sc.nextLine().trim();
        }
        return line;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(nextNonEmptyLine(sc));
        for (int i = 0; i < t; i++) {
            String[] tokens = nextNonEmptyLine(sc).split("\\s+");
            int evens = 0;
            int odds = 0;
            for (String token : tokens) {
                if (Integer.parseInt(token) % 2 == 0) {
                    evens++;
                } else {
                    odds++;
                }
            }
            int n = tokens.length;
            boolean ok;
            if (n % 2 == 0) {
                ok = evens > odds;
            } else {
                ok = odds > evens;
            }
            if (ok) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
