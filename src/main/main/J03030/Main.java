package J03030;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        String s = line == null ? "" : line.trim();
        int n = s.length();
        long ans = 0;
        int run = 0;
        for (int i = 0; i < n; i++) {
            char next = i + 1 < n ? s.charAt(i + 1) : 'A';
            if (s.charAt(i) != next) {
                run++;
            } else {
                ans += (run + 1) / 2;
                run = 0;
            }
        }
        ans += (run + 1) / 2;
        System.out.println(ans);
    }
}
