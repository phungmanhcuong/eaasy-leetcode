import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.StringWriter;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.tools.FileObject;
import javax.tools.ForwardingJavaFileManager;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileManager;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.ToolProvider;

/**
 * Runs LeetCode-style Java solution files against JSON cases.
 *
 * <p>Input: the path of a jobs file (a JSON list). Each job names one solution file, the method (or class) to call
 * and the cases. The file is compiled in memory exactly as committed, with the imports and the ListNode / TreeNode
 * classes LeetCode provides. Output: one JSON line per job on stdout. Comparing with the expected values is done by
 * tools/run.py, so Java and Python share one comparison.
 */
public class Harness {

    static final String IMPORTS =
            "import java.util.*; import java.util.stream.*; import java.util.function.*; import java.math.*; ";

    static final String SUPPORT =
            "class ListNode { int val; ListNode next; ListNode() {} ListNode(int val) { this.val = val; }"
                    + " ListNode(int val, ListNode next) { this.val = val; this.next = next; } }\n"
                    + "class TreeNode { int val; TreeNode left; TreeNode right; TreeNode() {}"
                    + " TreeNode(int val) { this.val = val; }"
                    + " TreeNode(int val, TreeNode left, TreeNode right)"
                    + " { this.val = val; this.left = left; this.right = right; } }\n";

    static final int NODE_LIMIT = 2_000_000;

    // ---------------------------------------------------------------- JSON

    static final class Json {
        final String s;
        int i;

        Json(String s) {
            this.s = s;
        }

        static Object parse(String s) {
            Json p = new Json(s);
            Object v = p.value();
            p.ws();
            if (p.i != s.length()) throw new IllegalArgumentException("trailing JSON at " + p.i);
            return v;
        }

        void ws() {
            while (i < s.length() && Character.isWhitespace(s.charAt(i))) i++;
        }

        Object value() {
            ws();
            char c = s.charAt(i);
            if (c == '{') {
                i++;
                Map<String, Object> m = new LinkedHashMap<>();
                ws();
                if (s.charAt(i) == '}') {
                    i++;
                    return m;
                }
                while (true) {
                    ws();
                    String k = string();
                    ws();
                    i++; // ':'
                    m.put(k, value());
                    ws();
                    if (s.charAt(i++) == '}') return m;
                }
            }
            if (c == '[') {
                i++;
                List<Object> l = new ArrayList<>();
                ws();
                if (s.charAt(i) == ']') {
                    i++;
                    return l;
                }
                while (true) {
                    l.add(value());
                    ws();
                    if (s.charAt(i++) == ']') return l;
                }
            }
            if (c == '"') return string();
            if (s.startsWith("true", i)) {
                i += 4;
                return Boolean.TRUE;
            }
            if (s.startsWith("false", i)) {
                i += 5;
                return Boolean.FALSE;
            }
            if (s.startsWith("null", i)) {
                i += 4;
                return null;
            }
            int st = i;
            boolean real = false;
            while (i < s.length() && "+-0123456789.eE".indexOf(s.charAt(i)) >= 0) {
                char d = s.charAt(i);
                if (d == '.' || d == 'e' || d == 'E') real = true;
                i++;
            }
            String num = s.substring(st, i);
            if (real) return Double.parseDouble(num);
            return Long.parseLong(num);
        }

        String string() {
            StringBuilder b = new StringBuilder();
            i++; // opening quote
            while (true) {
                char c = s.charAt(i++);
                if (c == '"') return b.toString();
                if (c != '\\') {
                    b.append(c);
                    continue;
                }
                char e = s.charAt(i++);
                switch (e) {
                    case 'n' -> b.append('\n');
                    case 't' -> b.append('\t');
                    case 'r' -> b.append('\r');
                    case 'b' -> b.append('\b');
                    case 'f' -> b.append('\f');
                    case 'u' -> {
                        b.append((char) Integer.parseInt(s.substring(i, i + 4), 16));
                        i += 4;
                    }
                    default -> b.append(e);
                }
            }
        }

        static void write(StringBuilder b, Object v) {
            if (v == null) {
                b.append("null");
            } else if (v instanceof String str) {
                b.append('"');
                for (int k = 0; k < str.length(); k++) {
                    char c = str.charAt(k);
                    if (c == '"' || c == '\\') b.append('\\').append(c);
                    else if (c == '\n') b.append("\\n");
                    else if (c == '\r') b.append("\\r");
                    else if (c == '\t') b.append("\\t");
                    else if (c < 0x20) b.append(String.format("\\u%04x", (int) c));
                    else b.append(c);
                }
                b.append('"');
            } else if (v instanceof Map<?, ?> m) {
                b.append('{');
                boolean first = true;
                for (Map.Entry<?, ?> e : m.entrySet()) {
                    if (!first) b.append(',');
                    first = false;
                    write(b, String.valueOf(e.getKey()));
                    b.append(':');
                    write(b, e.getValue());
                }
                b.append('}');
            } else if (v instanceof List<?> l) {
                b.append('[');
                for (int k = 0; k < l.size(); k++) {
                    if (k > 0) b.append(',');
                    write(b, l.get(k));
                }
                b.append(']');
            } else if (v instanceof Double d) {
                if (d.isNaN() || d.isInfinite()) write(b, d.toString());
                else b.append(d);
            } else {
                b.append(v); // Long, Boolean
            }
        }
    }

    // ---------------------------------------------------------------- in-memory compile

    static final class Source extends SimpleJavaFileObject {
        final String code;

        Source(String name, String code) {
            super(URI.create("string:///" + name), Kind.SOURCE);
            this.code = code;
        }

        @Override
        public CharSequence getCharContent(boolean ignoreEncodingErrors) {
            return code;
        }
    }

    static final class ClassOut extends SimpleJavaFileObject {
        final ByteArrayOutputStream bytes = new ByteArrayOutputStream();

        ClassOut(String name) {
            super(URI.create("mem:///" + name.replace('.', '/') + ".class"), Kind.CLASS);
        }

        @Override
        public OutputStream openOutputStream() {
            return bytes;
        }
    }

    static final class MemManager extends ForwardingJavaFileManager<StandardJavaFileManager> {
        final Map<String, ClassOut> out = new HashMap<>();

        MemManager(StandardJavaFileManager m) {
            super(m);
        }

        @Override
        public JavaFileObject getJavaFileForOutput(
                JavaFileManager.Location location, String className, JavaFileObject.Kind kind, FileObject sibling) {
            ClassOut c = new ClassOut(className);
            out.put(className, c);
            return c;
        }
    }

    static final class MemLoader extends ClassLoader {
        final Map<String, ClassOut> classes;

        MemLoader(Map<String, ClassOut> classes) {
            super(Harness.class.getClassLoader());
            this.classes = classes;
        }

        @Override
        protected Class<?> findClass(String name) throws ClassNotFoundException {
            ClassOut c = classes.get(name);
            if (c == null) throw new ClassNotFoundException(name);
            byte[] b = c.bytes.toByteArray();
            return defineClass(name, b, 0, b.length);
        }
    }

    static final JavaCompiler COMPILER = ToolProvider.getSystemJavaCompiler();
    static final StandardJavaFileManager STD = COMPILER.getStandardFileManager(null, null, StandardCharsets.UTF_8);

    /** Compiles one solution file; returns the loader, or throws with the compiler's messages. */
    static MemLoader compile(String code, String support, String adapter) {
        MemManager mm = new MemManager(STD);
        StringWriter err = new StringWriter();
        List<JavaFileObject> units = new ArrayList<>();
        units.add(new Source("Solution.java", IMPORTS + code));
        units.add(new Source("Support.java", IMPORTS + support));
        if (adapter != null) {
            units.add(new Source("Adapter.java", IMPORTS + adapter));
        }
        boolean ok = COMPILER.getTask(err, mm, null, List.of("-nowarn", "-proc:none"), null, units).call();
        if (!ok) throw new IllegalStateException(err.toString().trim());
        return new MemLoader(mm.out);
    }

    // ---------------------------------------------------------------- JSON <-> Java values

    static Object conv(Object j, Type t, ClassLoader cl) throws Exception {
        if (t instanceof ParameterizedType pt) {
            Class<?> raw = (Class<?>) pt.getRawType();
            if (Collection.class.isAssignableFrom(raw) || raw == Iterable.class) {
                if (j == null) return null;
                Type et = pt.getActualTypeArguments()[0];
                List<Object> res = new ArrayList<>();
                for (Object e : (List<?>) j) res.add(conv(e, et, cl));
                return res;
            }
            return conv(j, raw, cl);
        }
        if (t instanceof GenericArrayType gat) {
            List<?> l = (List<?>) j;
            Type ct = gat.getGenericComponentType();
            Class<?> rawC = (Class<?>) ((ParameterizedType) ct).getRawType();
            Object arr = Array.newInstance(rawC, l.size());
            for (int k = 0; k < l.size(); k++) Array.set(arr, k, conv(l.get(k), ct, cl));
            return arr;
        }
        if (!(t instanceof Class<?> c)) return generic(j);
        if (c == int.class || c == Integer.class) return j == null ? null : (Object) ((Number) j).intValue();
        if (c == long.class || c == Long.class) return j == null ? null : (Object) ((Number) j).longValue();
        if (c == double.class || c == Double.class) return j == null ? null : (Object) ((Number) j).doubleValue();
        if (c == boolean.class || c == Boolean.class) return j;
        if (c == char.class || c == Character.class) return j == null ? null : (Object) ((String) j).charAt(0);
        if (c == String.class) return j;
        if (c.isArray()) {
            if (j == null) return null;
            List<?> l = (List<?>) j;
            Class<?> ct = c.getComponentType();
            Object arr = Array.newInstance(ct, l.size());
            for (int k = 0; k < l.size(); k++) Array.set(arr, k, conv(l.get(k), ct, cl));
            return arr;
        }
        if (c.getSimpleName().equals("ListNode")) return buildList((List<?>) j, c);
        if (c.getSimpleName().equals("TreeNode")) return buildTree((List<?>) j, c);
        return generic(j);
    }

    /** JSON value for an untyped target (Object, raw List): whole numbers become Integer when they fit. */
    static Object generic(Object j) {
        if (j instanceof Long l && l >= Integer.MIN_VALUE && l <= Integer.MAX_VALUE) return l.intValue();
        if (j instanceof List<?> l) {
            List<Object> res = new ArrayList<>();
            for (Object e : l) res.add(generic(e));
            return res;
        }
        return j;
    }

    static Object buildList(List<?> vals, Class<?> c) throws Exception {
        if (vals == null) return null;
        Constructor<?> k = c.getDeclaredConstructor(int.class);
        k.setAccessible(true);
        Field next = field(c, "next");
        Object head = null;
        Object tail = null;
        for (Object v : vals) {
            Object n = k.newInstance(((Number) v).intValue());
            if (head == null) head = n;
            else next.set(tail, n);
            tail = n;
        }
        return head;
    }

    static Object buildTree(List<?> vals, Class<?> c) throws Exception {
        if (vals == null || vals.isEmpty() || vals.get(0) == null) return null;
        Constructor<?> k = c.getDeclaredConstructor(int.class);
        k.setAccessible(true);
        Field left = field(c, "left");
        Field right = field(c, "right");
        Object root = k.newInstance(((Number) vals.get(0)).intValue());
        ArrayDeque<Object> q = new ArrayDeque<>();
        q.add(root);
        int i = 1;
        while (!q.isEmpty() && i < vals.size()) {
            Object n = q.poll();
            if (vals.get(i) != null) {
                Object l = k.newInstance(((Number) vals.get(i)).intValue());
                left.set(n, l);
                q.add(l);
            }
            i++;
            if (i < vals.size() && vals.get(i) != null) {
                Object r = k.newInstance(((Number) vals.get(i)).intValue());
                right.set(n, r);
                q.add(r);
            }
            i++;
        }
        return root;
    }

    static Field field(Class<?> c, String name) throws Exception {
        Field f = c.getDeclaredField(name);
        f.setAccessible(true);
        return f;
    }

    static Object ser(Object v) throws Exception {
        if (v == null || v instanceof String || v instanceof Boolean) return v;
        if (v instanceof Double || v instanceof Float) return ((Number) v).doubleValue();
        if (v instanceof Number n) return n.longValue();
        if (v instanceof Character ch) return String.valueOf(ch);
        Class<?> c = v.getClass();
        if (c.isArray()) {
            int n = Array.getLength(v);
            List<Object> l = new ArrayList<>(n);
            for (int k = 0; k < n; k++) l.add(ser(Array.get(v, k)));
            return l;
        }
        if (v instanceof Collection<?> col) {
            List<Object> l = new ArrayList<>(col.size());
            for (Object e : col) l.add(ser(e));
            return l;
        }
        if (v instanceof Map<?, ?> m) {
            Map<String, Object> o = new LinkedHashMap<>();
            for (Map.Entry<?, ?> e : m.entrySet()) o.put(String.valueOf(e.getKey()), ser(e.getValue()));
            return o;
        }
        if (c.getSimpleName().equals("ListNode")) {
            Field val = field(c, "val");
            Field next = field(c, "next");
            List<Object> l = new ArrayList<>();
            for (Object n = v; n != null; n = next.get(n)) {
                if (l.size() > NODE_LIMIT) throw new IllegalStateException("list longer than the limit (cycle?)");
                l.add(((Number) val.get(n)).longValue());
            }
            return l;
        }
        if (c.getSimpleName().equals("TreeNode")) {
            Field val = field(c, "val");
            Field left = field(c, "left");
            Field right = field(c, "right");
            List<Object> l = new ArrayList<>();
            // LinkedList-style queue that accepts nulls
            List<Object> q = new ArrayList<>();
            q.add(v);
            for (int k = 0; k < q.size(); k++) {
                if (k > NODE_LIMIT) throw new IllegalStateException("tree larger than the limit (cycle?)");
                Object n = q.get(k);
                if (n == null) {
                    l.add(null);
                    continue;
                }
                l.add(((Number) val.get(n)).longValue());
                q.add(left.get(n));
                q.add(right.get(n));
            }
            while (!l.isEmpty() && l.get(l.size() - 1) == null) l.remove(l.size() - 1);
            return l;
        }
        return String.valueOf(v);
    }

    // ---------------------------------------------------------------- calling the solution

    static Method findMethod(Class<?> c, String name, int argc) {
        Method best = null;
        for (Method m : c.getDeclaredMethods()) {
            if (!m.getName().equals(name) || m.getParameterCount() != argc) continue;
            if (best == null || (Modifier.isPublic(m.getModifiers()) && !Modifier.isPublic(best.getModifiers()))) {
                best = m;
            }
        }
        if (best == null) throw new IllegalStateException("no method " + name + " with " + argc + " parameters");
        best.setAccessible(true);
        return best;
    }

    static Object[] convArgs(List<?> args, Type[] types, ClassLoader cl) throws Exception {
        Object[] a = new Object[types.length];
        for (int k = 0; k < types.length; k++) a[k] = conv(args.get(k), types[k], cl);
        return a;
    }

    @SuppressWarnings("unchecked")
    static Object runCase(MemLoader cl, Map<String, Object> job, Map<String, Object> cs) throws Exception {
        String kind = (String) job.get("kind");
        String name = (String) job.get("name");
        List<Object> args = (List<Object>) cs.get("args");
        Map<String, Object> res = new LinkedHashMap<>();
        if (job.get("adapter") != null) {
            // a problem-specific Adapter builds the input (cycles, random pointers, graphs), calls the
            // solution and returns a plain value: static Object run(List<Object> args)
            Method run = cl.loadClass("Adapter").getDeclaredMethod("run", List.class);
            run.setAccessible(true);
            res.put("value", ser(run.invoke(null, generic(args))));
            return res;
        }
        if ("design".equals(kind)) {
            List<Object> ops = (List<Object>) cs.get("ops");
            Class<?> c = cl.loadClass(name);
            Object obj = null;
            List<Object> outs = new ArrayList<>();
            for (int k = 0; k < ops.size(); k++) {
                List<Object> a = (List<Object>) args.get(k);
                if (k == 0) {
                    Constructor<?> ctor = null;
                    for (Constructor<?> x : c.getDeclaredConstructors()) {
                        if (x.getParameterCount() == a.size()) ctor = x;
                    }
                    if (ctor == null) throw new IllegalStateException("no constructor with " + a.size() + " parameters");
                    ctor.setAccessible(true);
                    obj = ctor.newInstance(convArgs(a, ctor.getGenericParameterTypes(), cl));
                    outs.add(null);
                } else {
                    Method m = findMethod(c, (String) ops.get(k), a.size());
                    Object r = m.invoke(obj, convArgs(a, m.getGenericParameterTypes(), cl));
                    outs.add(m.getReturnType() == void.class ? null : ser(r));
                }
            }
            res.put("value", outs);
            return res;
        }
        Class<?> c = cl.loadClass("Solution");
        Constructor<?> ctor = c.getDeclaredConstructor();
        ctor.setAccessible(true);
        Object sol = ctor.newInstance();
        Method m = findMethod(c, name, args.size());
        Object[] a = convArgs(args, m.getGenericParameterTypes(), cl);
        Object r = m.invoke(sol, a);
        res.put("value", m.getReturnType() == void.class ? null : ser(r));
        List<Object> after = new ArrayList<>();
        for (Object x : a) {
            try {
                after.add(ser(x));
            } catch (Exception e) {
                after.add(null);
            }
        }
        res.put("args", after);
        return res;
    }

    @SuppressWarnings({"unchecked", "deprecation"})
    static Map<String, Object> timed(MemLoader cl, Map<String, Object> job, Map<String, Object> cs, long timeoutMs) {
        Map<String, Object>[] box = new Map[1];
        Thread t =
                new Thread(
                        null,
                        () -> {
                            Map<String, Object> r;
                            try {
                                r = (Map<String, Object>) runCase(cl, job, cs);
                            } catch (Throwable e) {
                                Throwable x = e instanceof InvocationTargetException ite ? ite.getCause() : e;
                                r = new LinkedHashMap<>();
                                r.put("error", String.valueOf(x));
                            }
                            box[0] = r;
                        },
                        "case",
                        512L << 20);
        t.setDaemon(true);
        long t0 = System.nanoTime();
        t.start();
        try {
            t.join(timeoutMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();   // keep the caller's interrupt; the result check below still runs
        }
        Map<String, Object> r = box[0];
        if (r == null) {
            try {
                t.stop();
            } catch (Throwable ignored) {
                // newer JDKs refuse stop(); the daemon thread is left behind
            }
            r = new LinkedHashMap<>();
            r.put("timeout", true);
        }
        r.put("ms", (System.nanoTime() - t0) / 1_000_000);
        return r;
    }

    @SuppressWarnings("unchecked")
    public static void main(String[] argv) throws Exception {
        List<Object> jobs = (List<Object>) Json.parse(Files.readString(Path.of(argv[0])));
        PrintStream out = new PrintStream(new java.io.FileOutputStream(java.io.FileDescriptor.out), false, "UTF-8");
        // Anything a solution prints goes to stderr, so stdout stays one JSON line per job.
        System.setOut(System.err);
        for (Object o : jobs) {
            Map<String, Object> job = (Map<String, Object>) o;
            Map<String, Object> res = new LinkedHashMap<>();
            res.put("id", job.get("id"));
            try {
                String code = Files.readString(Path.of((String) job.get("file")));
                String support = SUPPORT;
                Object extra = job.get("support");
                if (extra != null) support += Files.readString(Path.of((String) extra)); // problem-specific node classes
                Object adapterPath = job.get("adapter");
                String adapter = adapterPath == null ? null : Files.readString(Path.of((String) adapterPath));
                MemLoader cl = compile(code, support, adapter);
                long timeout = ((Number) job.getOrDefault("timeout_ms", 10000L)).longValue();
                List<Object> results = new ArrayList<>();
                for (Object cs : (List<Object>) job.get("cases")) {
                    results.add(timed(cl, job, (Map<String, Object>) cs, timeout));
                }
                res.put("results", results);
            } catch (Throwable e) {
                res.put("compile_error", String.valueOf(e.getMessage()));
            }
            StringBuilder b = new StringBuilder();
            Json.write(b, res);
            out.println(b);
            out.flush();
        }
        System.exit(0);
    }
}
