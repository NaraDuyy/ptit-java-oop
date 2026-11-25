package J02035;
import java.io.IOException;
import java.io.InputStream;

class FastReader02035 {
    private final InputStream in;
    private final byte[] buf = new byte[1 << 16];
    private int len = 0;
    private int ptr = 0;

    FastReader02035(InputStream in) {
        this.in = in;
    }

    private int read() throws IOException {
        if (ptr == len) {
            len = in.read(buf, 0, buf.length);
            ptr = 0;
            if (len <= 0) {
                len = 0;
                return -1;
            }
        }
        return buf[ptr++];
    }

    long nextLong() throws IOException {
        int c = read();
        while (c != '-' && (c < '0' || c > '9')) {
            c = read();
        }
        boolean neg = false;
        if (c == '-') {
            neg = true;
            c = read();
        }
        long res = 0;
        while (c >= '0' && c <= '9') {
            res = res * 10 + (c - '0');
            c = read();
        }
        if (neg) {
            return -res;
        }
        return res;
    }

    int nextInt() throws IOException {
        return (int) nextLong();
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        FastReader02035 fr = new FastReader02035(System.in);
        int t = fr.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = fr.nextInt();
            long prev = fr.nextLong();
            int k = 0;
            for (int i = 1; i < n; i++) {
                long cur = fr.nextLong();
                if (k == 0 && cur < prev) {
                    k = i;
                }
                prev = cur;
            }
            sb.append(k).append("\n");
        }
        System.out.print(sb);
    }
}
