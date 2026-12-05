class Solution {
    public int countSubMultisets(List<Integer> nums, int l, int r) {
        final long mod = 1_000_000_007;
        Map<Integer, Integer> count = new TreeMap<>();
        int total = 0;
        for (int x : nums) {
            count.merge(x, 1, Integer::sum);
            total += x;
        }
        int top = Math.min(r, total);
        long[] ways = new long[top + 1]; // ways[s]: multisets (of values seen so far) with sum s
        ways[0] = 1;
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            int v = e.getKey();
            int c = e.getValue();
            if (v == 0) {
                continue; // zeros are handled at the end
            }
            long[] next = new long[top + 1];
            for (int s = 0; s <= top; s++) {
                // next[s] = ways[s] + ways[s - v] + ... + ways[s - c*v]
                next[s] = ways[s] + (s >= v ? next[s - v] : 0);
                if (s >= (long) (c + 1) * v) {
                    next[s] -= ways[s - (c + 1) * v]; // drop the term that uses c + 1 copies
                }
                next[s] = ((next[s] % mod) + mod) % mod;
            }
            ways = next;
        }
        long result = 0;
        for (int s = l; s <= top; s++) {
            result = (result + ways[s]) % mod;
        }
        long zeros = count.getOrDefault(0, 0) + 1; // take 0, 1, ..., all zeros
        return (int) (result * zeros % mod);
    }
}
