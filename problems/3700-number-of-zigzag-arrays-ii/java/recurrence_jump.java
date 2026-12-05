class Solution {
    private static final long MOD = 1_000_000_007L;

    public int zigZagArrays(int n, int l, int r) {
        int m = r - l + 1;
        int count = 2 * (2 * m) + 10; // enough terms for the recurrence
        long[] terms = new long[count]; // terms[i]: arrays of length i + 2
        long[] up = new long[m];
        long[] down = new long[m];
        for (int i = 0; i < m; i++) {
            up[i] = i;
            down[i] = m - 1 - i;
        }
        for (int t = 0; t < count; t++) {
            long s = 0;
            for (int i = 0; i < m; i++) {
                s += up[i] + down[i];
            }
            terms[t] = s % MOD;
            long[] nu = new long[m];
            long[] nd = new long[m];
            long run = 0;
            for (int i = 0; i < m; i++) {
                nu[i] = run;
                run = (run + down[i]) % MOD;
            }
            run = 0;
            for (int i = m - 1; i >= 0; i--) {
                nd[i] = run;
                run = (run + up[i]) % MOD;
            }
            up = nu;
            down = nd;
        }
        int k = n - 2; // we want terms[k]
        if (k < count) {
            return (int) terms[k];
        }
        long[] rec = berlekampMassey(terms); // terms[i] = sum rec[j] * terms[i - 1 - j]
        int d = rec.length;
        if (d == 0) {
            return 0;
        }
        long[] poly = power(k, rec); // x^k modulo the recurrence polynomial
        long ans = 0;
        for (int i = 0; i < d; i++) {
            ans = (ans + poly[i] * terms[i]) % MOD;
        }
        return (int) ans;
    }

    private long[] berlekampMassey(long[] s) {
        List<Long> c = new ArrayList<>();
        List<Long> b = new ArrayList<>();
        c.add(1L);
        b.add(1L);
        int len = 0;
        int shift = 1;
        long last = 1;
        for (int i = 0; i < s.length; i++) {
            long diff = 0;
            for (int j = 0; j <= len; j++) {
                diff = (diff + c.get(j) * s[i - j]) % MOD; // how far off the current rule is
            }
            if (diff == 0) {
                shift++;
                continue;
            }
            List<Long> old = new ArrayList<>(c);
            long coef = diff * inverse(last) % MOD;
            while (c.size() < b.size() + shift) {
                c.add(0L);
            }
            for (int j = 0; j < b.size(); j++) {
                c.set(j + shift, ((c.get(j + shift) - coef * b.get(j)) % MOD + MOD) % MOD);
            }
            if (2 * len <= i) {
                len = i + 1 - len;
                b = old;
                last = diff;
                shift = 1;
            } else {
                shift++;
            }
        }
        long[] rec = new long[len];
        for (int j = 1; j <= len; j++) {
            rec[j - 1] = (MOD - (j < c.size() ? c.get(j) : 0)) % MOD;
        }
        return rec;
    }

    /** x^k modulo x^d - rec[0] x^(d-1) - ... - rec[d-1], as d coefficients. */
    private long[] power(long k, long[] rec) {
        int d = rec.length;
        long[] result = new long[d];
        long[] base = new long[d];
        if (d == 1) {
            result[0] = 1;
            base[0] = rec[0];
        } else {
            result[0] = 1;
            base[1] = 1;
        }
        while (k > 0) {
            if ((k & 1) == 1) {
                result = mulMod(result, base, rec);
            }
            base = mulMod(base, base, rec);
            k >>= 1;
        }
        return result;
    }

    private long[] mulMod(long[] a, long[] b, long[] rec) {
        int d = rec.length;
        long[] prod = new long[2 * d];
        for (int i = 0; i < d; i++) {
            if (a[i] == 0) {
                continue;
            }
            for (int j = 0; j < d; j++) {
                prod[i + j] = (prod[i + j] + a[i] * b[j]) % MOD;
            }
        }
        for (int i = 2 * d - 1; i >= d; i--) { // replace x^i using the recurrence
            if (prod[i] == 0) {
                continue;
            }
            for (int j = 0; j < d; j++) {
                prod[i - 1 - j] = (prod[i - 1 - j] + prod[i] * rec[j]) % MOD;
            }
            prod[i] = 0;
        }
        return Arrays.copyOf(prod, d);
    }

    private long inverse(long a) {
        long r = 1;
        long e = MOD - 2;
        a %= MOD;
        while (e > 0) {
            if ((e & 1) == 1) {
                r = r * a % MOD;
            }
            a = a * a % MOD;
            e >>= 1;
        }
        return r;
    }
}
