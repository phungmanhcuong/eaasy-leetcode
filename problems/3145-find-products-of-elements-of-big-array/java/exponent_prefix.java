class Solution {
    public int[] findProductsOfElements(long[][] queries) {
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            long from = queries[q][0];
            long to = queries[q][1];
            long mod = queries[q][2];
            long exp = exponentSum(to + 1) - exponentSum(from); // exponents of elements from..to
            res[q] = (int) pow(2, exp, mod);
        }
        return res;
    }

    /** Sum of the exponents of the first n elements of big_nums. */
    private long exponentSum(long n) {
        long lo = 0;
        long hi = 1L << 50;
        while (lo < hi) { // the largest m whose numbers 1..m fit in n elements
            long mid = (lo + hi + 1) / 2;
            if (bitCount(mid, false) <= n) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        long m = lo;
        long sum = bitCount(m, true);
        long left = n - bitCount(m, false); // elements that come from the number m + 1
        long next = m + 1;
        for (int b = 0; left > 0; b++) {
            if ((next >> b & 1) == 1) { // its lowest set bits come first
                sum += b;
                left--;
            }
        }
        return sum;
    }

    /** Over the numbers 1..m: how many set bits (weighted = false), or the sum of their positions (weighted = true). */
    private long bitCount(long m, boolean weighted) {
        long total = 0;
        for (int b = 0; b < 51; b++) {
            long cycle = 1L << (b + 1);
            long ones = (m + 1) / cycle * (cycle / 2) + Math.max(0, (m + 1) % cycle - cycle / 2);
            total += weighted ? ones * b : ones;
        }
        return total;
    }

    private long pow(long base, long exp, long mod) {
        long r = 1 % mod;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                r = r * base % mod;
            }
            base = base * base % mod;
            exp >>= 1;
        }
        return r;
    }
}
