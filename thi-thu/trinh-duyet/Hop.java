import com.sun.source.tree.*;
import com.sun.source.util.*;
import java.io.*;
import java.lang.reflect.*;
import java.net.*;
import java.nio.file.*;
import java.security.Permission;
import java.util.*;
import java.util.regex.*;
import javax.tools.*;

/** Chay trong trinh duyet (CheerpJ, Java 17, dich theo chuan Java 8): bien dich mot lan, chay tung test voi bo nap lop moi. */
public class Hop {
    static final String GOC = System.getProperty("hop.goc", "/files"), CODE = GOC + "/code", LOP = GOC + "/lop", TV = System.getProperty("hop.jar", "/app/hop.jar");
    /** Loi cua chinh may cham, cham.js thay thi khoi dong lai Java roi thu lai. */
    static final String LOI_MAY = "LOI MAY CHAM: ";
    static final int RA_MAX = 1 << 20;
    static String chinh, thongTin;

    static class Thoat extends SecurityException { final int ma; Thoat(int ma) { this.ma = ma; } }

    /** Tra ve "" neu dich duoc, nguoc lai la loi. */
    public static String dich(String code) {
        try {
            code = code.replace("\uFEFF", "");
            Matcher mt = Pattern.compile("public\\s+(?:final\\s+|abstract\\s+)*(?:class|interface|enum)\\s+(\\w+)").matcher(code.replaceAll("(?s)/\\*.*?\\*/|//[^\\n]*", " "));
            String ten = mt.find() ? mt.group(1) : "Main";
            xoa(new File(CODE)); xoa(new File(LOP));
            new File(CODE).mkdirs(); new File(LOP).mkdirs();
            File f = new File(CODE, ten + ".java");
            try (Writer w = new OutputStreamWriter(new FileOutputStream(f), "UTF-8")) { w.write(chen(ten, code)); }
            StringWriter s = new StringWriter();
            JavaCompiler jc = ToolProvider.getSystemJavaCompiler();
            DiagnosticCollector<JavaFileObject> dc = new DiagnosticCollector<>();
            boolean ok;
            try (StandardJavaFileManager fm = jc.getStandardFileManager(dc, Locale.ENGLISH, null)) {
                ok = jc.getTask(s, fm, dc, Arrays.asList("--release", "8", "-Xlint:-options", "-proc:none", "-cp", TV, "-d", LOP), null, fm.getJavaFileObjects(f)).call();
            }
            if (!ok) {
                for (Diagnostic<?> d : dc.getDiagnostics()) if (d.getKind() == Diagnostic.Kind.ERROR) s.append("Dong " + d.getLineNumber() + ": " + d.getMessage(Locale.ENGLISH) + "\n");
                return s.toString().isEmpty() ? "Trinh bien dich dung giua chung." : s.toString().trim();
            }
            chinh = null;
            List<Class<?>> ds = new ArrayList<>();
            StringJoiner lop = new StringJoiner(",");
            try (URLClassLoader cl = nap()) {
                String[] tep = new File(LOP).list();
                Arrays.sort(tep);
                for (String x : tep) {
                    if (!x.endsWith(".class")) continue;
                    Class<?> c = Class.forName(x.substring(0, x.length() - 6), false, cl);
                    ds.add(c);
                    lop.add(May.js(c.getSimpleName()));
                    try { if (Modifier.isStatic(c.getDeclaredMethod("main", String[].class).getModifiers()) && (chinh == null || c.getName().equals(ten))) chinh = c.getName(); }
                    catch (NoSuchMethodException e) { }
                }
                thongTin = "\"keThua\":" + May.keThua(ds) + ",\"lop\":[" + lop + "]";
            }
            return chinh == null ? "Khong tim thay ham: public static void main(String[] args)" : "";
        } catch (Throwable e) { return LOI_MAY + vet(e); }
    }

    /** "keThua" va "lop" cua bai vua dich, dang JSON. */
    public static String thongTin() { return thongTin; }

    /** Cham mot test, tra ve JSON giong het May.java. */
    public static String cham(String in, String file, String dung, boolean cx, int hanMs) {
        long t = System.nanoTime();
        String[] r = chay(in, file, hanMs);
        May.Kq k = new May.Kq();
        k.loai = r[0]; k.out = r[1].replace("\r", ""); k.err = r[2]; k.ms = (System.nanoTime() - t) / 1000000;
        Map<String, String> m = new TreeMap<>();
        String[] f = file.isEmpty() ? new String[0] : file.split("\u0000", -1);
        for (int i = 0; i + 1 < f.length; i += 2) m.put(f[i], f[i + 1]);
        return May.jsonTest(k, in, m, dung, cx);
    }

    /** Chay thu voi du lieu tu nhap. */
    public static String thu(String in, String file, int hanMs) {
        long t = System.nanoTime();
        String[] r = chay(in, file, hanMs);
        return "{\"kq\":\"" + r[0] + "\",\"ms\":" + (System.nanoTime() - t) / 1000000 + ",\"ra\":" + May.js(May.gon(r[1].replace("\r", ""), 20000)) + ",\"loi\":" + May.js(May.gon(r[2], 4000)) + "}";
    }

    /** file: ten, noi dung, ten, noi dung... Tra ve {loai, ket qua, loi}. */
    static String[] chay(String in, String file, int hanMs) {
        PrintStream ra0 = System.out, loi0 = System.err; InputStream vao0 = System.in; SecurityManager sm0 = System.getSecurityManager();
        Dem ra = new Dem(), loi = new Dem();
        String loai = "AC";
        List<File> tam = new ArrayList<>();
        try (URLClassLoader cl = nap()) {
            String[] f = file.isEmpty() ? new String[0] : file.split("\u0000", -1);
            for (int i = 0; i + 1 < f.length; i += 2) {
                File t = new File(f[i].endsWith(".bin") ? f[i].substring(0, f[i].length() - 4) : f[i]);
                tam.add(t);
                try (OutputStream o = new BufferedOutputStream(new FileOutputStream(t), 1 << 20)) { if (f[i].endsWith(".bin")) o.write(May.nhiPhan(f[i + 1])); else o.write(f[i + 1].getBytes("UTF-8")); }
            }
            System.setIn(new ByteArrayInputStream(in.getBytes("UTF-8")));
            PrintStream po = new PrintStream(ra, false, "UTF-8"), pe = new PrintStream(loi, false, "UTF-8");
            System.setOut(po); System.setErr(pe);
            System.setSecurityManager(new SecurityManager() {
                @Override public void checkExit(int ma) { throw new Thoat(ma); }
                @Override public void checkPermission(Permission p) { }
            });
            CanhGio.dat(hanMs);
            try { Class.forName(chinh, true, cl).getMethod("main", String[].class).invoke(null, (Object) new String[0]); }
            catch (InvocationTargetException e) {
                Throwable t = e.getCause();
                while (t instanceof ExceptionInInitializerError && t.getCause() != null) t = t.getCause();
                if (t instanceof CanhGio.HetGio) loai = "TLE";
                else if (t instanceof TranBoNho) loai = "OLE";
                else if (!(t instanceof Thoat)) { loai = "RTE"; t.printStackTrace(pe); } else if (((Thoat) t).ma != 0) loai = "RTE";
            }
            po.flush(); pe.flush();
            return new String[]{loai, ra.toString("UTF-8"), loi.toString("UTF-8")};
        } catch (Throwable e) { return new String[]{"RTE", ra.toString(), vet(e)}; }
        finally { try { System.setSecurityManager(sm0); } catch (Throwable e) { } System.setIn(vao0); System.setOut(ra0); System.setErr(loi0); for (File t : tam) t.delete(); }
    }

    /** Lop cua nguoi nop chi thay thu vien Java va CanhGio. */
    static URLClassLoader nap() throws Exception {
        ClassLoader cha = new ClassLoader(ClassLoader.getSystemClassLoader().getParent()) {
            @Override protected Class<?> findClass(String n) throws ClassNotFoundException { if (n.equals("CanhGio")) return CanhGio.class; throw new ClassNotFoundException(n); }
        };
        return new URLClassLoader(new URL[]{new File(LOP).toURI().toURL()}, cha);
    }

    /** Chen CanhGio.n() vao dau than vong lap va than ham, khong them dong nao nen so dong bao loi van dung. Code sai cu phap thi giu nguyen. */
    static String chen(String ten, String code) throws IOException {
        JavaFileObject f = new SimpleJavaFileObject(URI.create("string:///" + ten + ".java"), JavaFileObject.Kind.SOURCE) {
            @Override public CharSequence getCharContent(boolean b) { return code; }
        };
        DiagnosticCollector<JavaFileObject> dc = new DiagnosticCollector<>();
        TreeMap<Integer, String> them = new TreeMap<>();
        JavaCompiler jc = ToolProvider.getSystemJavaCompiler();
        try (StandardJavaFileManager fm = jc.getStandardFileManager(dc, null, null)) {
            JavacTask t = (JavacTask) jc.getTask(null, fm, dc, Arrays.asList("-source", "8", "-Xlint:-options", "-proc:none"), null, Collections.singletonList(f));
            SourcePositions vt = Trees.instance(t).getSourcePositions();
            for (CompilationUnitTree cu : t.parse()) new TreeScanner<Void, Void>() {
                void dat(StatementTree s) {
                    int a = (int) vt.getStartPosition(cu, s), b = (int) vt.getEndPosition(cu, s);
                    if (a < 0 || b < 0) return;
                    if (s instanceof BlockTree) them.merge(a + 1, "CanhGio.n();", (x, y) -> x + y);
                    else { them.merge(a, "{CanhGio.n();", (x, y) -> x + y); them.merge(b, "}", (x, y) -> x + y); }
                }
                @Override public Void visitWhileLoop(WhileLoopTree x, Void v) { dat(x.getStatement()); return super.visitWhileLoop(x, v); }
                @Override public Void visitDoWhileLoop(DoWhileLoopTree x, Void v) { dat(x.getStatement()); return super.visitDoWhileLoop(x, v); }
                @Override public Void visitForLoop(ForLoopTree x, Void v) { dat(x.getStatement()); return super.visitForLoop(x, v); }
                @Override public Void visitEnhancedForLoop(EnhancedForLoopTree x, Void v) { dat(x.getStatement()); return super.visitEnhancedForLoop(x, v); }
                @Override public Void visitMethod(MethodTree x, Void v) { if (x.getBody() != null && x.getReturnType() != null) dat(x.getBody()); return super.visitMethod(x, v); }
                @Override public Void visitLambdaExpression(LambdaExpressionTree x, Void v) { if (x.getBody() instanceof BlockTree) dat((BlockTree) x.getBody()); return super.visitLambdaExpression(x, v); }
            }.scan(cu, null);
        }
        for (Diagnostic<?> d : dc.getDiagnostics()) if (d.getKind() == Diagnostic.Kind.ERROR) return code;
        StringBuilder s = new StringBuilder(code);
        for (Map.Entry<Integer, String> e : them.descendingMap().entrySet()) s.insert(e.getKey(), e.getValue());
        return s.toString();
    }

    static class TranBoNho extends Error { TranBoNho() { super("In ra qua nhieu", null, false, false); } }

    /** Bo dem ket qua, dung chuong trinh khi in qua 1 MB. */
    static class Dem extends ByteArrayOutputStream {
        @Override public synchronized void write(int b) { if (count >= RA_MAX) throw new TranBoNho(); super.write(b); }
        @Override public synchronized void write(byte[] b, int o, int n) { if (count + n > RA_MAX) throw new TranBoNho(); super.write(b, o, n); }
    }

    static void xoa(File f) { File[] a = f.listFiles(); if (a != null) for (File x : a) xoa(x); f.delete(); }
    static String vet(Throwable e) { StringWriter s = new StringWriter(); e.printStackTrace(new PrintWriter(s, true)); return s.toString(); }
}
