import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;
import javax.tools.*;

/** Website thi thu + may cham, chay ngay tren may cua ban. Chay: java May.java */
public class May {
    static final Path GOC = Paths.get("").toAbsolutePath();
    static final int GIOI_HAN_MS = 5000, GIOI_HAN_OUT = 1 << 20;
    static final ExecutorService THREAD = Executors.newCachedThreadPool(r -> { Thread t = new Thread(r); t.setDaemon(true); return t; });
    static final Semaphore CHO = new Semaphore(Math.max(2, Math.min(5, Runtime.getRuntime().availableProcessors() / 2)));
    static int cong = 8123;

    public static void main(String[] args) throws Exception {
        boolean mo = !Arrays.asList(args).contains("--khong-mo");
        if (ToolProvider.getSystemJavaCompiler() == null) {
            System.out.println("Can JDK (co javac), may dang chay ban JRE."); return;
        }
        for (String a : args) if (a.startsWith("--cong=")) cong = Integer.parseInt(a.substring(7));
        HttpServer sv = null;
        for (; sv == null; cong++) {
            try { sv = HttpServer.create(new InetSocketAddress("127.0.0.1", cong), 0); break; }
            catch (BindException e) {
                if (dangChay(cong)) { System.out.println("Website da chay san: http://127.0.0.1:" + cong); if (mo) moTrinhDuyet(); return; }
                if (cong > 8300) throw e;
            }
        }
        sv.createContext("/", May::xuLy);
        sv.setExecutor(THREAD);
        sv.start();
        System.out.println("Website thi thu: http://127.0.0.1:" + cong);
        System.out.println("Giu cua so nay mo trong luc lam bai. Dong cua so de tat.");
        if (mo) moTrinhDuyet();
        Thread.currentThread().join();
    }

    static boolean dangChay(int c) {
        try {
            HttpURLConnection h = (HttpURLConnection) URI.create("http://127.0.0.1:" + c + "/api/song").toURL().openConnection();
            h.setConnectTimeout(800); h.setReadTimeout(800);
            return new String(h.getInputStream().readAllBytes()).equals("thi-thu-int1332");
        } catch (Exception e) { return false; }
    }

    static void moTrinhDuyet() {
        try { new ProcessBuilder("cmd", "/c", "start", "", "http://127.0.0.1:" + cong).start(); } catch (IOException e) { }
    }

    // ---------- HTTP ----------
    static void xuLy(HttpExchange x) throws IOException {
        try {
            // Chi nhan yeu cau tu chinh trang nay, de web khac khong the bat may ban chay code
            String host = x.getRequestHeaders().getFirst("Host"), org = x.getRequestHeaders().getFirst("Origin");
            Set<String> ok = new HashSet<>(Arrays.asList("localhost:" + cong, "127.0.0.1:" + cong));
            boolean post = x.getRequestMethod().equals("POST");
            if (!ok.contains(host) || (org != null && !ok.contains(org.replaceFirst("^http://", ""))) || (post && org == null)) { gui(x, 403, "text/plain", "Khong duoc phep"); return; }
            String p = x.getRequestURI().getPath();
            if (p.equals("/api/song")) gui(x, 200, "text/plain", "thi-thu-int1332");
            else if (p.equals("/api/loigiai")) gui(x, 200, "text/plain", doc(bai(doiForm(x.getRequestURI().getRawQuery()).get("id")).resolve("loigiai.java")));
            else if (post && p.equals("/api/cham")) gui(x, 200, "application/json", cham(than(x)));
            else if (post && p.equals("/api/chay")) gui(x, 200, "application/json", chayThu(than(x)));
            else {
                if (p.equals("/")) p = "/index.html";
                Path f = GOC.resolve("web").resolve(p.substring(1)).normalize();
                if (!f.startsWith(GOC.resolve("web")) || !Files.isRegularFile(f)) { gui(x, 404, "text/plain", "Khong tim thay"); return; }
                gui(x, 200, p.endsWith(".html") ? "text/html" : p.endsWith(".json") ? "application/json" : "text/plain", doc(f));
            }
        } catch (Exception e) {
            e.printStackTrace();
            try { gui(x, 500, "text/plain", "Loi may cham: " + e); } catch (IOException ignored) { }
        }
    }

    static void gui(HttpExchange x, int ma, String loai, String s) throws IOException {
        byte[] b = s.getBytes(StandardCharsets.UTF_8);
        x.getResponseHeaders().set("Content-Type", loai + "; charset=utf-8");
        x.getResponseHeaders().set("Cache-Control", "no-store");
        x.sendResponseHeaders(ma, b.length);
        try (OutputStream o = x.getResponseBody()) { o.write(b); }
    }

    static Map<String, String> than(HttpExchange x) throws IOException {
        byte[] b = x.getRequestBody().readNBytes(4 << 20);
        return doiForm(new String(b, StandardCharsets.UTF_8));
    }

    static Map<String, String> doiForm(String s) {
        Map<String, String> m = new LinkedHashMap<>();
        if (s != null) for (String kv : s.split("&")) {
            int i = kv.indexOf('=');
            if (i > 0) m.put(URLDecoder.decode(kv.substring(0, i), StandardCharsets.UTF_8), URLDecoder.decode(kv.substring(i + 1), StandardCharsets.UTF_8));
        }
        return m;
    }

    static String doc(Path f) throws IOException { return new String(Files.readAllBytes(f), StandardCharsets.UTF_8); }

    static Path bai(String id) throws IOException {
        if (id == null || !id.matches("[A-Z0-9]+-[12]")) throw new IOException("Ma bai sai: " + id);
        return GOC.resolve("kho").resolve(id);
    }

    static String js(String s) {
        StringBuilder b = new StringBuilder("\"");
        for (char c : s.toCharArray()) {
            if (c == '"' || c == '\\') b.append('\\').append(c);
            else if (c == '\n') b.append("\\n");
            else if (c < 32 || c == 0x2028 || c == 0x2029 || Character.isSurrogate(c)) b.append(String.format("\\u%04x", (int) c));
            else b.append(c);
        }
        return b.append('"').toString();
    }

    static String gon(String s, int n) { return s.length() <= n ? s : s.substring(0, n) + "\n... (con nua)"; }

    // ---------- Bien dich ----------
    static class Ban { Path dir; String chinh, loi = ""; boolean keThua; List<String> lop = new ArrayList<>(); }

    static Ban bienDich(String code) throws Exception {
        Ban b = new Ban();
        b.dir = Files.createTempDirectory("thithu");
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("public\\s+(?:final\\s+|abstract\\s+)*(?:class|interface|enum)\\s+(\\w+)").matcher(code.replaceAll("(?s)/\\*.*?\\*/|//[^\\n]*", " "));
        String ten = m.find() ? m.group(1) : "Main";
        Path f = b.dir.resolve(ten + ".java"), lop = Files.createDirectories(b.dir.resolve("lop"));
        Files.write(f, code.replace("\uFEFF", "").getBytes(StandardCharsets.UTF_8));
        JavaCompiler jc = ToolProvider.getSystemJavaCompiler();
        DiagnosticCollector<JavaFileObject> dc = new DiagnosticCollector<>();
        try (StandardJavaFileManager fm = jc.getStandardFileManager(dc, Locale.ENGLISH, StandardCharsets.UTF_8)) {
            boolean ok = jc.getTask(null, fm, dc, Arrays.asList("--release", "8", "-Xlint:-options", "-proc:none", "-d", lop.toString()), null, fm.getJavaFileObjects(f)).call();
            if (!ok) {
                b.loi = dc.getDiagnostics().stream().filter(d -> d.getKind() == Diagnostic.Kind.ERROR).limit(8)
                        .map(d -> "Dong " + d.getLineNumber() + ": " + d.getMessage(Locale.ENGLISH)).collect(Collectors.joining("\n"));
                if (b.loi.isEmpty()) b.loi = "Trinh bien dich dung giua chung, co the do code qua nang.";
                return b;
            }
        }
        List<Class<?>> ds = new ArrayList<>();
        try (URLClassLoader cl = new URLClassLoader(new URL[]{lop.toUri().toURL()}, null); Stream<Path> st = Files.walk(lop)) {
            for (Path p : (Iterable<Path>) st.filter(q -> q.toString().endsWith(".class"))::iterator) {
                String n = lop.relativize(p).toString().replace(File.separatorChar, '.');
                Class<?> c = Class.forName(n.substring(0, n.length() - 6), false, cl);
                ds.add(c);
                b.lop.add(js(c.getSimpleName()));
                try {
                    Method mm = c.getMethod("main", String[].class);
                    if (Modifier.isStatic(mm.getModifiers()) && mm.getDeclaringClass() == c && (b.chinh == null || c.getSimpleName().equals(ten))) b.chinh = c.getName();
                } catch (NoSuchMethodException e) { }
            }
            b.keThua = keThua(ds);
        }
        if (b.chinh == null) b.loi = "Khong tim thay ham: public static void main(String[] args)";
        return b;
    }

    /** Co it nhat 2 lop con cua cung mot lop cha (hoac interface) tu viet, va moi lop con deu ghi de phuong thuc. */
    static boolean keThua(List<Class<?>> ds) {
        Map<Class<?>, Integer> dem = new HashMap<>();
        for (Class<?> c : ds) {
            if (c.isAnonymousClass()) continue;
            List<Class<?>> cha = new ArrayList<>(Arrays.asList(c.getInterfaces()));
            if (c.getSuperclass() != null) cha.add(c.getSuperclass());
            for (Class<?> p : cha) if (ds.contains(p) && ghiDe(c, p)) dem.merge(p, 1, Integer::sum);
        }
        return dem.values().stream().anyMatch(x -> x >= 2);
    }

    static boolean ghiDe(Class<?> con, Class<?> cha) {
        for (Method a : con.getDeclaredMethods())
            if (!a.isSynthetic() && !Modifier.isStatic(a.getModifiers()))
                for (Method b : cha.getDeclaredMethods())
                    if (a.getName().equals(b.getName()) && Arrays.equals(a.getParameterTypes(), b.getParameterTypes())) return true;
        return false;
    }

    // ---------- Chay ----------
    static class Kq { String loai = "AC", out = "", err = ""; long ms; }

    static Kq chay(Ban b, String in, Map<String, String> file) throws Exception {
        CHO.acquire();
        Path w = Files.createTempDirectory(b.dir, "chay");
        try {
            for (Map.Entry<String, String> e : file.entrySet()) {
                String ten = Paths.get(e.getKey()).getFileName().toString();
                if (ten.endsWith(".bin")) Files.write(w.resolve(ten.substring(0, ten.length() - 4)), nhiPhan(e.getValue()));
                else Files.write(w.resolve(ten), e.getValue().getBytes(StandardCharsets.UTF_8));
            }
            Files.write(b.dir.resolve(w.getFileName() + ".txt"), in.getBytes(StandardCharsets.UTF_8));
            Kq k = new Kq();
            long t = System.nanoTime();
            Process p = new ProcessBuilder(Paths.get(System.getProperty("java.home"), "bin", "java").toString(), "-XX:+UseSerialGC", "-XX:TieredStopAtLevel=1", "-Xmx256m", "-Dfile.encoding=UTF-8", "-Dstdout.encoding=UTF-8", "-Dstderr.encoding=UTF-8", "-cp", b.dir.resolve("lop").toString(), b.chinh)
                    .directory(w.toFile()).redirectInput(b.dir.resolve(w.getFileName() + ".txt").toFile()).start();
            Future<String> o = THREAD.submit(() -> hut(p.getInputStream(), p)), e = THREAD.submit(() -> hut(p.getErrorStream(), p));
            boolean xong = p.waitFor(GIOI_HAN_MS, TimeUnit.MILLISECONDS);
            k.ms = (System.nanoTime() - t) / 1000000;
            if (!xong) { p.destroyForcibly().waitFor(); k.loai = "TLE"; }
            k.out = o.get(3, TimeUnit.SECONDS).replace("\r", ""); k.err = e.get(3, TimeUnit.SECONDS).replace("\r", "");
            if (o.get().length() >= GIOI_HAN_OUT) k.loai = "OLE";
            else if (xong && p.exitValue() != 0) k.loai = "RTE";
            return k;
        } finally { CHO.release(); }
    }

    /** "[1, 2]" thanh ArrayList<Integer>, "[AB, CD]" thanh ArrayList<String>, ghi bang ObjectOutputStream. */
    static byte[] nhiPhan(String s) throws IOException {
        List<String> a = Arrays.stream(s.replaceAll("[\\[\\]\"']", " ").split("[,\\s]+")).filter(x -> !x.isEmpty()).collect(Collectors.toList());
        ArrayList<Object> ds = new ArrayList<>(a);
        try { ArrayList<Object> so = new ArrayList<>(); for (String x : a) so.add(Integer.parseInt(x)); ds = so; } catch (NumberFormatException e) { }
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        try (ObjectOutputStream o = new ObjectOutputStream(b)) { o.writeObject(ds); }
        return b.toByteArray();
    }

    static String hut(InputStream i, Process p) throws IOException {
        byte[] b = i.readNBytes(GIOI_HAN_OUT);
        if (b.length == GIOI_HAN_OUT) p.destroyForcibly();
        return new String(b, StandardCharsets.UTF_8);
    }

    static void xoa(Path d) {
        try (Stream<Path> s = Files.walk(d)) { s.sorted(Comparator.reverseOrder()).forEach(p -> p.toFile().delete()); } catch (IOException e) { }
    }

    static List<String> chuan(String s) {
        return Arrays.stream(s.split("\n")).map(l -> l.trim().replaceAll("\\s+", " ")).filter(l -> !l.isEmpty()).collect(Collectors.toList());
    }

    /** So ca khoang trang, chi bo qua khoang trang cuoi dong va dong trong cuoi file. */
    static List<String> chinhXac(String s) {
        return Arrays.stream(s.replaceAll("\\s+$", "").split("\n")).map(l -> l.replaceAll("\\s+$", "")).collect(Collectors.toList());
    }

    static Map<String, String> file(Path test) throws IOException {
        Map<String, String> m = new TreeMap<>();
        Path d = test.resolve("f");
        if (Files.isDirectory(d)) try (Stream<Path> s = Files.list(d)) { for (Path p : (Iterable<Path>) s::iterator) m.put(p.getFileName().toString(), doc(p)); }
        return m;
    }

    /** So ket qua voi dap an, tra ve JSON cua mot test. Ban chay trong trinh duyet (trinh-duyet/Hop.java) dung chung ham nay. */
    static String jsonTest(Kq k, String in, Map<String, String> f, String dung, boolean cx) {
        if (k.loai.equals("AC") && !(cx ? chinhXac(k.out).equals(chinhXac(dung)) : chuan(k.out).equals(chuan(dung)))) k.loai = "WA";
        StringBuilder r = new StringBuilder("{\"kq\":\"" + k.loai + "\",\"ms\":" + k.ms);
        if (!k.loai.equals("AC")) {
            StringBuilder vao = new StringBuilder(in);
            for (Map.Entry<String, String> e : f.entrySet()) vao.append("--- ").append(e.getKey()).append(" ---\n").append(gon(e.getValue(), 3000)).append('\n');
            r.append(",\"vao\":").append(js(gon(vao.toString(), 6000))).append(",\"dung\":").append(js(gon(dung, 4000)))
             .append(",\"ra\":").append(js(gon(k.out, 4000))).append(",\"loi\":").append(js(gon(k.err, 2500)));
        }
        return r.append('}').toString();
    }

    static String cham(Map<String, String> q) throws Exception {
        Path thu = bai(q.get("id")).resolve("tests");
        boolean cx = Files.exists(bai(q.get("id")).resolve("chinhxac"));
        Ban b = bienDich(q.getOrDefault("code", ""));
        try {
            if (!b.loi.isEmpty()) return "{\"ce\":" + js(gon(b.loi, 4000)) + "}";
            List<Path> ts;
            try (Stream<Path> s = Files.list(thu)) { ts = s.sorted().collect(Collectors.toList()); }
            List<Future<String>> fs = new ArrayList<>();
            for (Path t : ts) fs.add(THREAD.submit(() -> {
                String in = doc(t.resolve("stdin")), dung = doc(t.resolve("out"));
                Map<String, String> f = file(t);
                Kq k = chay(b, in, f);
                return jsonTest(k, in, f, dung, cx);
            }));
            List<String> kq = new ArrayList<>();
            for (Future<String> f : fs) kq.add(f.get());
            return "{\"keThua\":" + b.keThua + ",\"lop\":[" + String.join(",", b.lop) + "],\"tests\":[" + String.join(",", kq) + "]}";
        } finally { xoa(b.dir); }
    }

    static String chayThu(Map<String, String> q) throws Exception {
        Ban b = bienDich(q.getOrDefault("code", ""));
        try {
            if (!b.loi.isEmpty()) return "{\"ce\":" + js(gon(b.loi, 4000)) + "}";
            Map<String, String> f = new TreeMap<>();
            q.forEach((k, v) -> { if (k.startsWith("file:")) f.put(k.substring(5), v); });
            Kq k = chay(b, q.getOrDefault("stdin", ""), f);
            return "{\"kq\":\"" + k.loai + "\",\"ms\":" + k.ms + ",\"ra\":" + js(gon(k.out, 20000)) + ",\"loi\":" + js(gon(k.err, 4000)) + "}";
        } finally { xoa(b.dir); }
    }
}
