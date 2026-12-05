class Solution {
    public int maximumLength(int[] nums) {
        Map<Long, Integer> count = new HashMap<>();
        for (int x : nums) {
            count.merge((long) x, 1, Integer::sum);
        }
        int ones = count.getOrDefault(1L, 0);
        int best = ones % 2 == 1 ? ones : Math.max(ones - 1, 0); // an odd number of 1s
        for (long x : count.keySet()) {
            if (x == 1) {
                continue;
            }
            int len = 0;
            long v = x;
            while (count.getOrDefault(v, 0) >= 2) { // a pair on this level: one each side
                len += 2;
                v = v * v;
                if (v > 1_000_000_000L) {
                    break;
                }
            }
            len += count.getOrDefault(v, 0) >= 1 ? 1 : -1; // the top; without it, reuse the last pair's copy
            best = Math.max(best, len);
        }
        return best;
    }
}
