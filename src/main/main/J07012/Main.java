package J07012;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Main {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"));
        ArrayList<String> ds = (ArrayList<String>) ois.readObject();
        ois.close();
        Map<String, Integer> demTu = new HashMap<>();
        for (String s : ds) {
            String dong = s.replaceAll("[,.?!:;()\"'\\-/]", " ").toLowerCase().trim();
            for (String tu : dong.split("\\s+")) {
                if (tu.isEmpty()) {
                    continue;
                }
                demTu.put(tu, demTu.getOrDefault(tu, 0) + 1);
            }
        }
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
