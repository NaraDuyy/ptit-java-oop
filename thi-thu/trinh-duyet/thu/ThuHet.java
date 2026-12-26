import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

/** Chay moi loi giai mau qua Hop tren Java thuong, de chac chan doan chen khong lam sai ket qua. */
public class ThuHet {
    public static void main(String[] a) throws Exception {
        int phan = Integer.parseInt(a[1]), tong = Integer.parseInt(a[2]), dat = 0, bai = 0, i = 0;
        List<Path> ds; try (Stream<Path> s = Files.list(Paths.get(a[0]))) { ds = s.sorted().collect(Collectors.toList()); }
        for (Path p : ds) {
            if (i++ % tong != phan) continue;
            bai++;
            String l = Hop.dich(Files.readString(p.resolve("loigiai.java")));
            if (!l.isEmpty()) { System.out.println(p.getFileName() + " CE " + l); continue; }
            boolean cx = Files.exists(p.resolve("chinhxac")), ok = true;
            List<Path> ts; try (Stream<Path> s = Files.list(p.resolve("tests"))) { ts = s.sorted().collect(Collectors.toList()); }
            for (Path t : ts) {
                List<String> f = new ArrayList<>();
                if (Files.isDirectory(t.resolve("f"))) try (Stream<Path> s = Files.list(t.resolve("f"))) { for (Path x : (Iterable<Path>) s.sorted()::iterator) { f.add(x.getFileName().toString()); f.add(Files.readString(x)); } }
                String[] r = Hop.chay(Files.readString(t.resolve("stdin")), String.join("\0", f), 5000);
                String d = Files.readString(t.resolve("out"));
                r[1] = r[1].replace("\r", "");
                if (!r[0].equals("AC") || !(cx ? May.chinhXac(r[1]).equals(May.chinhXac(d)) : May.chuan(r[1]).equals(May.chuan(d)))) { ok = false; System.out.println(p.getFileName() + " " + t.getFileName() + " " + r[0] + " " + r[2].split("\n")[0]); break; }
            }
            if (ok) dat++;
        }
        System.out.println("phan " + phan + ": " + dat + "/" + bai + " bai dat");
        if (phan == 0) {
            String[] thu = {"while (true);", "for (;;) {}", "do x++; while (true);", "while (true) try { x++; } catch (Throwable t) { }", "for (int i = 0; ; i++) for (int j = 0; ; j++) x++;", "Runnable r = () -> { while (true); }; r.run();", "while (true) System.out.println(\"xxxxxxxxxxxxxxxxxxxx\");", "f(0);", "throw new RuntimeException(\"no\");", "System.exit(0);", "int[] q = new int[1]; q[2] = 1;"};
            for (String s : thu) {
                String l = Hop.dich("public class Main {\n static int x;\n static int f(int n) { return f(n + 1) + 1; }\n public static void main(String[] a) throws Exception {\n " + s + "\n }\n}");
                long t = System.nanoTime(); String[] r = l.isEmpty() ? Hop.chay("", "", 1000) : new String[]{"CE", "", l};
                System.out.println("  " + r[0] + " " + (System.nanoTime() - t) / 1000000 + "ms  " + s + "  " + r[2].replaceAll("\\s+", " ").substring(0, Math.min(90, r[2].replaceAll("\\s+", " ").length())));
            }
            System.out.println("  loi dong: " + Hop.dich("public class Main {\n public static void main(String[] a) {\n for (int i = 0; i < 3; i++)\n  y++;\n }\n}"));
        }
    }
}
