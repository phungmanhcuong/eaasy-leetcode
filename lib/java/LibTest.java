import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/** Checks every template against a simple version on random inputs. Run: see lib/README.md. */
public final class LibTest {
    private static final Random R = new Random(7);
    private static int checks = 0;

    private static void check(boolean ok, String what) {
        checks++;
        if (!ok) {
            throw new AssertionError(what);
        }
    }

    private static int rand(int lo, int hi) {
        return lo + R.nextInt(hi - lo + 1);
    }

    private static int[] randArray(int len, int lo, int hi) {
        int[] a = new int[len];
        for (int i = 0; i < len; i++) {
            a[i] = rand(lo, hi);
        }
        return a;
    }

    public static void main(String[] args) {
        for (int t = 0; t < 300; t++) {
            int lo = rand(-5, 5);
            int hi = rand(lo - 1, 10);
            int cut = rand(lo - 1, hi + 2);
            int want = hi + 1;
            for (int x = lo; x <= hi; x++) {
                if (x >= cut) {
                    want = x;
                    break;
                }
            }
            check(BinarySearch.firstTrue(lo, hi, x -> x >= cut) == want, "binary search");
        }
        for (int t = 0; t < 300; t++) {
            int[] a = randArray(rand(1, 8), -9, 9);
            PrefixSums p = new PrefixSums(a);
            int l = rand(0, a.length - 1);
            int r = rand(l, a.length - 1);
            long s = 0;
            for (int i = l; i <= r; i++) {
                s += a[i];
            }
            check(p.rangeSum(l, r) == s, "prefix sums");
            int[][] ups = new int[3][];
            long[] want = new long[a.length];
            for (int k = 0; k < 3; k++) {
                int ul = rand(0, a.length - 1);
                ups[k] = new int[] {ul, rand(ul, a.length - 1), rand(-3, 3)};
                for (int i = ups[k][0]; i <= ups[k][1]; i++) {
                    want[i] += ups[k][2];
                }
            }
            check(Arrays.equals(PrefixSums.applyRangeAdds(a.length, ups), want), "difference array");
        }
        for (int t = 0; t < 300; t++) {
            int[] a = randArray(rand(0, 8), 0, 6);
            int lim = rand(0, 12);
            int want = 0;
            for (int i = 0; i < a.length; i++) {
                long s = 0;
                for (int j = i; j < a.length; j++) {
                    s += a[j];
                    if (s <= lim) {
                        want = Math.max(want, j - i + 1);
                    }
                }
            }
            check(SlidingWindow.longestWindow(a, lim) == want, "sliding window");
        }
        for (int t = 0; t < 300; t++) {
            int[] a = randArray(rand(1, 8), 0, 5);
            int[] ng = MonotonicStack.nextGreater(a);
            for (int i = 0; i < a.length; i++) {
                int w = -1;
                for (int j = i + 1; j < a.length; j++) {
                    if (a[j] > a[i]) {
                        w = j;
                        break;
                    }
                }
                check(ng[i] == w, "next greater");
            }
            int k = rand(1, a.length);
            int[] wm = MonotonicStack.windowMaxima(a, k);
            for (int i = 0; i + k <= a.length; i++) {
                int m = Integer.MIN_VALUE;
                for (int j = i; j < i + k; j++) {
                    m = Math.max(m, a[j]);
                }
                check(wm[i] == m, "window maxima");
            }
        }
        for (int t = 0; t < 200; t++) {
            int n = rand(1, 8);
            UnionFind uf = new UnionFind(n);
            int[] label = new int[n];
            for (int i = 0; i < n; i++) {
                label[i] = i;
            }
            for (int s = 0; s < 6; s++) {
                int a = rand(0, n - 1);
                int b = rand(0, n - 1);
                check(uf.union(a, b) == (label[a] != label[b]), "union result");
                int old = label[b];
                for (int i = 0; i < n; i++) {
                    if (label[i] == old) {
                        label[i] = label[a];
                    }
                }
            }
            Set<Integer> distinct = new HashSet<>();
            for (int x : label) {
                distinct.add(x);
            }
            check(uf.groups == distinct.size(), "group count");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    check((uf.find(i) == uf.find(j)) == (label[i] == label[j]), "same group");
                }
            }
        }
        for (int t = 0; t < 100; t++) {
            int rows = rand(1, 5);
            int cols = rand(1, 5);
            char[][] g = new char[rows][cols];
            List<int[]> open = new ArrayList<>();
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    g[r][c] = R.nextInt(3) == 0 ? '#' : '.';
                    if (g[r][c] == '.') {
                        open.add(new int[] {r, c});
                    }
                }
            }
            if (open.isEmpty()) {
                continue;
            }
            int[] start = open.get(R.nextInt(open.size()));
            int[][] got = Bfs.gridDistances(g, new int[][] {start});
            int big = 1 << 20;
            int[][] ref = new int[rows][cols];
            for (int[] row : ref) {
                Arrays.fill(row, big);
            }
            ref[start[0]][start[1]] = 0;
            for (int round = 0; round < rows * cols; round++) {
                for (int[] cell : open) {
                    int[][] nb = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
                    for (int[] d : nb) {
                        int nr = cell[0] + d[0];
                        int nc = cell[1] + d[1];
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && g[nr][nc] == '.') {
                            ref[nr][nc] = Math.min(ref[nr][nc], ref[cell[0]][cell[1]] + 1);
                        }
                    }
                }
            }
            for (int[] cell : open) {
                int want = ref[cell[0]][cell[1]] >= big ? -1 : ref[cell[0]][cell[1]];
                check(got[cell[0]][cell[1]] == want, "grid bfs");
            }
        }
        for (int t = 0; t < 200; t++) {
            int n = rand(1, 6);
            int[][] edges = new int[rand(0, 12)][];
            for (int i = 0; i < edges.length; i++) {
                edges[i] = new int[] {rand(0, n - 1), rand(0, n - 1), rand(0, 9)};
            }
            long inf = Long.MAX_VALUE;
            long[] ref = new long[n];
            Arrays.fill(ref, inf);
            ref[0] = 0;
            for (int round = 0; round < n; round++) {
                for (int[] e : edges) {
                    if (ref[e[0]] != inf) {
                        ref[e[1]] = Math.min(ref[e[1]], ref[e[0]] + e[2]);
                    }
                }
            }
            check(Arrays.equals(Dijkstra.dijkstra(n, edges, 0), ref), "dijkstra");
        }
        for (int t = 0; t < 300; t++) {
            int n = rand(1, 6);
            int[][] edges = new int[rand(0, 7)][];
            for (int i = 0; i < edges.length; i++) {
                edges[i] = new int[] {rand(0, n - 1), rand(0, n - 1)};
            }
            boolean cyclic = false; // a self-loop or any cycle: Floyd-Warshall reachability
            boolean[][] reach = new boolean[n][n];
            for (int[] e : edges) {
                reach[e[0]][e[1]] = true;
            }
            for (int k = 0; k < n; k++) {
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        reach[i][j] |= reach[i][k] && reach[k][j];
                    }
                }
            }
            for (int i = 0; i < n; i++) {
                cyclic |= reach[i][i];
            }
            List<Integer> got = TopoSort.order(n, edges);
            if (cyclic) {
                check(got.isEmpty(), "topo cycle");
            } else {
                check(got.size() == n, "topo size");
                for (int[] e : edges) {
                    check(got.indexOf(e[0]) < got.indexOf(e[1]), "topo order");
                }
            }
        }
        for (int t = 0; t < 200; t++) {
            int[] a = randArray(rand(1, 9), -9, 9);
            Fenwick fw = new Fenwick(a.length);
            SegmentTree st = new SegmentTree(a);
            SparseTable sp = new SparseTable(a);
            for (int i = 0; i < a.length; i++) {
                fw.add(i, a[i]);
            }
            int l0 = rand(0, a.length - 1);
            int r0 = rand(l0, a.length - 1);
            check(sp.query(l0, r0) == Arrays.stream(a, l0, r0 + 1).min().getAsInt(), "sparse table");
            for (int s = 0; s < 5; s++) {
                int i = rand(0, a.length - 1);
                int v = rand(-9, 9);
                fw.add(i, v - a[i]);
                st.set(i, v);
                a[i] = v;
                int l = rand(0, a.length - 1);
                int r = rand(l, a.length - 1);
                check(fw.rangeSum(l, r) == Arrays.stream(a, l, r + 1).sum(), "fenwick");
                check(st.query(l, r) == Arrays.stream(a, l, r + 1).min().getAsInt(), "segment tree");
            }
        }
        for (int t = 0; t < 200; t++) {
            List<String> words = new ArrayList<>();
            Trie trie = new Trie();
            for (int k = 0; k < 4; k++) {
                String w = randWord(rand(0, 3));
                words.add(w);
                trie.insert(w);
            }
            String q = randWord(rand(0, 3));
            check(trie.contains(q) == words.contains(q), "trie contains");
            check(trie.hasPrefix(q) == words.stream().anyMatch(w -> w.startsWith(q)), "trie prefix");
        }
        for (int t = 0; t < 300; t++) {
            String s = randWord(rand(0, 9));
            String p = randWord(rand(1, 3));
            List<Integer> want = new ArrayList<>();
            for (int i = 0; i + p.length() <= s.length(); i++) {
                if (s.startsWith(p, i)) {
                    want.add(i);
                }
            }
            check(Kmp.findAll(s, p).equals(want), "kmp find");
            int[] z = Kmp.zFunction(s);
            for (int i = 0; i < s.length(); i++) {
                int k = 0;
                while (i + k < s.length() && s.charAt(k) == s.charAt(i + k)) {
                    k++;
                }
                check(z[i] == k, "z function");
            }
        }
        ModMath mm = new ModMath(60);
        long[][] pascal = new long[61][61];
        for (int n = 0; n <= 60; n++) {
            pascal[n][0] = 1;
            for (int k = 1; k <= n; k++) {
                pascal[n][k] = (pascal[n - 1][k - 1] + (k <= n - 1 ? pascal[n - 1][k] : 0)) % ModMath.MOD;
            }
            for (int k = -1; k <= n + 1; k++) {
                check(mm.choose(n, k) == (k >= 0 && k <= n ? pascal[n][k] : 0), "binomial");
            }
        }
        List<Integer> primes = new ArrayList<>();
        for (int p = 2; p <= 100; p++) {
            boolean prime = true;
            for (int d = 2; d < p; d++) {
                prime &= p % d != 0;
            }
            if (prime) {
                primes.add(p);
            }
        }
        check(ModMath.primesUpTo(100).equals(primes) && ModMath.primesUpTo(1).isEmpty(), "sieve");
        for (int t = 0; t < 200; t++) {
            int n = rand(1, 9);
            int[] parent = new int[n];
            parent[0] = -1;
            for (int i = 1; i < n; i++) {
                parent[i] = rand(0, i - 1);
            }
            Lca lca = new Lca(parent);
            int a = rand(0, n - 1);
            int b = rand(0, n - 1);
            Set<Integer> onB = new HashSet<>();
            for (int v = b; v >= 0; v = parent[v]) {
                onB.add(v);
            }
            int want = a;
            while (!onB.contains(want)) {
                want = parent[want];
            }
            check(lca.query(a, b) == want, "lca");
        }
        for (int t = 0; t < 300; t++) {
            int[] a = randArray(rand(0, 7), -5, 5);
            Arrays.sort(a);
            int target = rand(-8, 8);
            boolean exists = false;
            for (int i = 0; i < a.length; i++) {
                for (int j = i + 1; j < a.length; j++) {
                    exists |= a[i] + a[j] == target;
                }
            }
            int[] got = TwoPointers.pairWithSum(a, target);
            check((got != null) == exists, "two pointers found");
            if (got != null) {
                check(got[0] < got[1] && a[got[0]] + a[got[1]] == target, "two pointers pair");
            }
        }
        System.out.println("lib/java: " + checks + " checks passed");
    }

    private static String randWord(int len) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) {
            sb.append(R.nextBoolean() ? 'a' : 'b');
        }
        return sb.toString();
    }
}
