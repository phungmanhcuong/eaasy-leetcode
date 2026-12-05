class Solution {
    private static final long MOD = 1_000_000_007L;

    public int totalBeauty(int[] nums) {
        int maxV = 0;
        for (int x : nums) {
            maxV = Math.max(maxV, x);
        }
        List<List<Integer>> byDivisor = new ArrayList<>(); // byDivisor[d]: multiples of d, in array order
        for (int d = 0; d <= maxV; d++) {
            byDivisor.add(new ArrayList<>());
        }
        List<List<Integer>> divisors = new ArrayList<>();
        for (int v = 0; v <= maxV; v++) {
            divisors.add(new ArrayList<>());
        }
        for (int d = 1; d <= maxV; d++) {
            for (int v = d; v <= maxV; v += d) {
                divisors.get(v).add(d);
            }
        }
        for (int x : nums) {
            for (int d : divisors.get(x)) {
                byDivisor.get(d).add(x / d);
            }
        }
        long[] exact = new long[maxV + 1];
        long total = 0;
        for (int d = maxV; d >= 1; d--) {
            long cnt = increasing(byDivisor.get(d), maxV / d); // all of them divisible by d
            for (int m = 2 * d; m <= maxV; m += d) {
                cnt -= exact[m]; // remove those whose gcd is a bigger multiple of d
            }
            cnt = ((cnt % MOD) + MOD) % MOD;
            exact[d] = cnt;
            total = (total + cnt * d) % MOD;
        }
        return (int) total;
    }

    /** Number of non-empty strictly increasing subsequences of seq (values 1..top). */
    private long increasing(List<Integer> seq, int top) {
        if (seq.isEmpty()) {
            return 0;
        }
        long[] tree = new long[top + 1];
        long all = 0;
        for (int v : seq) {
            long ways = 1; // v alone
            for (int i = v - 1; i > 0; i -= i & -i) {
                ways += tree[i]; // extend every subsequence ending with a smaller value
            }
            ways %= MOD;
            all = (all + ways) % MOD;
            for (int i = v; i <= top; i += i & -i) {
                tree[i] = (tree[i] + ways) % MOD;
            }
        }
        return all;
    }
}
