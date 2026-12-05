class Solution {
    public List<Boolean> validSubarrays(int[] nums, int k, int[][] queries) {
        int n = nums.length;
        long[] px = new long[n + 1]; // prefix XOR of tags
        for (int i = 0; i < n; i++) {
            px[i + 1] = px[i] ^ tag(nums[i]);
        }
        int q = queries.length;
        Integer[] order = new Integer[q];
        for (int i = 0; i < q; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(queries[a][1], queries[b][1]));
        int[] tree = new int[n + 1]; // 1 at the last position of each value seen so far
        Map<Integer, Integer> last = new HashMap<>();
        int[] distinct = new int[q];
        int pos = 0;
        for (int qi : order) {
            int r = queries[qi][1];
            while (pos <= r) {
                Integer prev = last.get(nums[pos]);
                if (prev != null) {
                    add(tree, prev, -1); // only the latest copy counts
                }
                add(tree, pos, 1);
                last.put(nums[pos], pos);
                pos++;
            }
            distinct[qi] = sum(tree, r) - sum(tree, queries[qi][0] - 1);
        }
        List<Boolean> res = new ArrayList<>();
        for (int i = 0; i < q; i++) {
            int l = queries[i][0];
            int r = queries[i][1];
            boolean allEven = px[r + 1] == px[l]; // every tag cancelled out
            res.add(allEven && distinct[i] == k);
        }
        return res;
    }

    private long tag(long x) { // splitmix64: a fixed but well-mixed 64-bit value per number
        long z = x + 0x9E3779B97F4A7C15L;
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return z ^ (z >>> 31);
    }

    private void add(int[] t, int i, int v) {
        for (i++; i < t.length; i += i & -i) {
            t[i] += v;
        }
    }

    private int sum(int[] t, int i) { // positions 0 .. i
        int s = 0;
        for (i++; i > 0; i -= i & -i) {
            s += t[i];
        }
        return s;
    }
}
