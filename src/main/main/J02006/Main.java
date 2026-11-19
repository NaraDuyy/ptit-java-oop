package J02006;

import java.util.Scanner;
import java.util.Set;
import java.util.StringJoiner;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        Set<Integer> s = new TreeSet<>();
        for (int i = 0; i < n; i++) {
            s.add(sc.nextInt());
        }
        for (int i = 0; i < m; i++) {
            s.add(sc.nextInt());
        }
        StringJoiner sj = new StringJoiner(" ");
        for (int x : s) {
            sj.add(String.valueOf(x));
        }
        System.out.println(sj.toString());
    }
}
