class Solution {
    public int countArrays(int[] digitSum) {
        final long mod = 1_000_000_007L;
        List<List<Integer>> bySum = new ArrayList<>(); // numbers 0..5000 by digit sum, increasing
        for (int s = 0; s <= 50; s++) {
            bySum.add(new ArrayList<>());
        }
        for (int v = 0; v <= 5000; v++) {
            int s = 0;
            for (int x = v; x > 0; x /= 10) {
                s += x % 10;
            }
            if (s <= 50) {
                bySum.get(s).add(v);
            }
        }
        List<Integer> prev = bySum.get(digitSum[0]);
        long[] ways = new long[prev.size()];
        Arrays.fill(ways, 1); // any first number works
        for (int i = 1; i < digitSum.length; i++) {
            List<Integer> cur = bySum.get(digitSum[i]);
            long[] next = new long[cur.size()];
            long run = 0; // ways of earlier candidates that are not larger
            int p = 0;
            for (int c = 0; c < cur.size(); c++) {
                while (p < prev.size() && prev.get(p) <= cur.get(c)) {
                    run = (run + ways[p++]) % mod;
                }
                next[c] = run;
            }
            prev = cur;
            ways = next;
        }
        long total = 0;
        for (long w : ways) {
            total = (total + w) % mod;
        }
        return (int) total;
    }
}
