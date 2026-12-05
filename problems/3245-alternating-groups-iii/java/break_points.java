class Solution {
    private int n;
    private long[] cnt; // Fenwick tree: number of runs with each length
    private long[] sum; // Fenwick tree: total length of those runs
    private TreeSet<Integer> breaks = new TreeSet<>(); // i is a break if colors[i] == colors[i + 1] (around the circle)

    public List<Integer> numberOfAlternatingGroups(int[] colors, int[][] queries) {
        n = colors.length;
        cnt = new long[n + 1];
        sum = new long[n + 1];
        int[] c = colors.clone();
        for (int i = 0; i < n; i++) {
            if (c[i] == c[(i + 1) % n]) {
                addBreak(i);
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int[] q : queries) {
            if (q[0] == 1) {
                int size = q[1];
                if (breaks.isEmpty()) {
                    res.add(n); // the whole circle alternates: every start works
                } else {
                    long runs = count(n) - count(size - 1); // runs of length at least size
                    long total = total(n) - total(size - 1);
                    res.add((int) (total - (long) (size - 1) * runs)); // a run of L gives L - size + 1 groups
                }
            } else {
                int i = q[1];
                if (c[i] == q[2]) {
                    continue;
                }
                int before = (i - 1 + n) % n;
                if (c[before] == c[i]) {
                    removeBreak(before);
                }
                if (c[i] == c[(i + 1) % n]) {
                    removeBreak(i);
                }
                c[i] = q[2];
                if (c[before] == c[i]) {
                    addBreak(before);
                }
                if (c[i] == c[(i + 1) % n]) {
                    addBreak(i);
                }
            }
        }
        return res;
    }

    /** Length of the run between break a and the next break b (wrapping around). */
    private int gap(int a, int b) {
        int d = ((b - a) % n + n) % n;
        return d == 0 ? n : d;
    }

    private void addBreak(int p) {
        if (breaks.isEmpty()) {
            change(n, 1); // one break: a single run of all n tiles
            breaks.add(p);
            return;
        }
        Integer a = breaks.lower(p);
        if (a == null) {
            a = breaks.last();
        }
        Integer b = breaks.higher(p);
        if (b == null) {
            b = breaks.first();
        }
        change(gap(a, b), -1); // the run a..b splits into a..p and p..b
        change(gap(a, p), 1);
        change(gap(p, b), 1);
        breaks.add(p);
    }

    private void removeBreak(int p) {
        breaks.remove(p);
        if (breaks.isEmpty()) {
            change(n, -1);
            return;
        }
        Integer a = breaks.lower(p);
        if (a == null) {
            a = breaks.last();
        }
        Integer b = breaks.higher(p);
        if (b == null) {
            b = breaks.first();
        }
        change(gap(a, p), -1); // the runs a..p and p..b join into a..b
        change(gap(p, b), -1);
        change(gap(a, b), 1);
    }

    private void change(int len, int d) {
        for (int i = len; i <= n; i += i & -i) {
            cnt[i] += d;
            sum[i] += (long) d * len;
        }
    }

    private long count(int len) {
        long s = 0;
        for (int i = len; i > 0; i -= i & -i) {
            s += cnt[i];
        }
        return s;
    }

    private long total(int len) {
        long s = 0;
        for (int i = len; i > 0; i -= i & -i) {
            s += sum[i];
        }
        return s;
    }
}
