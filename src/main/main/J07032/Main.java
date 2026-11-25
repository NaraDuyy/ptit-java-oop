package J07032;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class Main {
    static final int LIMIT = 1000000;

    @SuppressWarnings("unchecked")
    static ArrayList<Integer> docFile(String ten) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream(ten)))) {
            return (ArrayList<Integer>) ois.readObject();
        }
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ArrayList<Integer> a = docFile("DATA1.in");
        ArrayList<Integer> b = docFile("DATA2.in");
        int[] demA = new int[LIMIT + 1];
        int[] demB = new int[LIMIT + 1];
        for (int x : a) {
            if (x >= 0 && x <= LIMIT) {
                demA[x]++;
            }
        }
        for (int x : b) {
            if (x >= 0 && x <= LIMIT) {
                demB[x]++;
            }
        }
        StringBuilder sb = new StringBuilder();
        int soLuong = 0;
        for (int x = 0; x <= LIMIT && soLuong < 10; x++) {
            if (demA[x] > 0 && demB[x] > 0 && thoaMan(x)) {
                sb.append(x).append(' ').append(demA[x] + demB[x]).append('\n');
                soLuong++;
            }
        }
        System.out.print(sb);
    }

    static boolean thoaMan(int x) {
        String s = String.valueOf(x);
        int len = s.length();
        if (len < 3 || len % 2 == 0) {
            return false;
        }
        for (int i = 0; i < len; i++) {
            if ((s.charAt(i) - '0') % 2 == 0) {
                return false;
            }
        }
        return new StringBuilder(s).reverse().toString().equals(s);
    }
}
