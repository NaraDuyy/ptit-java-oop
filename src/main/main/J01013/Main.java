package J01013;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public class Main {
    static DataInputStream in = new DataInputStream(System.in);

    static int readInt() throws IOException {
        int ret = 0;
        int b = in.read();
        while (b != '-' && (b < '0' || b > '9')) {
            b = in.read();
        }
        boolean neg = false;
        if (b == '-') {
            neg = true;
            b = in.read();
        }
        while (b >= '0' && b <= '9') {
            ret = ret * 10 + (b - '0');
            b = in.read();
        }
        return neg ? -ret : ret;
    }

    public static void main(String[] args) throws IOException {
        int n = readInt();
        int maxV = 2000000;
        int[] spf = new int[maxV + 1];
        for (int i = 2; i <= maxV; i++) {
            if (spf[i] == 0) {
                for (int j = i; j <= maxV; j += i) {
                    if (spf[j] == 0) {
                        spf[j] = i;
                    }
                }
            }
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            int x = readInt();
            while (x > 1) {
                int p = spf[x];
                total += p;
                x /= p;
            }
        }
        System.out.println(total);
    }
}
