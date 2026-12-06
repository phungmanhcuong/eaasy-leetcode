import java.util.ArrayList;
import java.util.List;

final class ModMath {
    static final long MOD = 1_000_000_007L;
    private final long[] fact;
    private final long[] inv;

    /** n choose k modulo a prime, O(1) per query after O(n) setup. */
    ModMath(int n) {
        fact = new long[n + 1];
        inv = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        inv[n] = pow(fact[n], MOD - 2); // Fermat: a^(p-2) is the inverse of a
        for (int i = n; i > 0; i--) {
            inv[i - 1] = inv[i] * i % MOD;
        }
    }

    long choose(int n, int k) {
        if (k < 0 || k > n) {
            return 0;
        }
        return fact[n] * inv[k] % MOD * inv[n - k] % MOD;
    }

    static long pow(long b, long e) {
        long r = 1;
        b %= MOD;
        for (; e > 0; e >>= 1) {
            if ((e & 1) == 1) {
                r = r * b % MOD;
            }
            b = b * b % MOD;
        }
        return r;
    }

    /** Sieve of Eratosthenes. */
    static List<Integer> primesUpTo(int n) {
        List<Integer> res = new ArrayList<>();
        if (n < 2) {
            return res;
        }
        boolean[] composite = new boolean[n + 1];
        for (int p = 2; p <= n; p++) {
            if (!composite[p]) {
                res.add(p);
                for (long m = (long) p * p; m <= n; m += p) {
                    composite[(int) m] = true; // cross out multiples from p^2
                }
            }
        }
        return res;
    }
}
