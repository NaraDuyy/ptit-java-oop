package J07011;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("VANBAN.in"));
        // Dòng đầu là N; bỏ qua các dòng trống, đọc hết các dòng văn bản còn lại.
        if (sc.hasNextLine()) {
            sc.nextLine();
        }
        Map<String, Integer> demTu = new HashMap<>();
        while (sc.hasNextLine()) {
            String dong = sc.nextLine().replaceAll("[,.?!:;()\\-/]", " ").toLowerCase().trim();
            for (String tu : dong.split("\s+")) {
                if (tu.isEmpty()) {
                    continue;
                }
                demTu.put(tu, demTu.getOrDefault(tu, 0) + 1);
            }
        }
        sc.close();
        ArrayList<String> dsTu = new ArrayList<>(demTu.keySet());
        dsTu.sort((x, y) -> {
            int cx = demTu.get(x);
            int cy = demTu.get(y);
            if (cx != cy) {
                return cy - cx;
            }
            return x.compareTo(y);
        });
        StringBuilder out = new StringBuilder();
        for (String tu : dsTu) {
            out.append(tu).append(' ').append(demTu.get(tu)).append('\n');
        }
        System.out.print(out);
    }
}
