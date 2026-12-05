class Solution {
    public int getLength(int[] nums) {
        int n = nums.length;
        int best = 1;
        for (int i = 0; i < n; i++) {
            Map<Integer, Integer> count = new HashMap<>(); // value -> copies in nums[i .. j]
            Map<Integer, Integer> sameCount = new HashMap<>(); // copies -> how many values have that many
            for (int j = i; j < n; j++) {
                int old = count.getOrDefault(nums[j], 0);
                if (old > 0) {
                    if (sameCount.merge(old, -1, Integer::sum) == 0) {
                        sameCount.remove(old);
                    }
                }
                count.put(nums[j], old + 1);
                sameCount.merge(old + 1, 1, Integer::sum);
                boolean ok;
                if (count.size() == 1) {
                    ok = true; // one value only
                } else if (sameCount.size() == 2) {
                    int lo = Integer.MAX_VALUE;
                    int hi = 0;
                    for (int f : sameCount.keySet()) {
                        lo = Math.min(lo, f);
                        hi = Math.max(hi, f);
                    }
                    ok = hi == 2 * lo; // counts f and 2f, both present
                } else {
                    ok = false;
                }
                if (ok) {
                    best = Math.max(best, j - i + 1);
                }
            }
        }
        return best;
    }
}
