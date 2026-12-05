class Solution {
    public int minOperations(int[] nums, int sum) {
        final int inf = Integer.MAX_VALUE / 2;
        int[] best = new int[sum + 1]; // fewest operations to make each total from the elements so far
        Arrays.fill(best, inf);
        best[0] = 0;
        for (int x : nums) {
            Map<Integer, Integer> cost = new HashMap<>(); // value -> fewest operations to reach it
            for (long v = x, t = 0; v <= sum; v *= 2, t++) {
                cost.merge((int) v, (int) t, Math::min); // doublings only
            }
            for (int v = x / 2, t = 1; v > 0; v /= 2, t++) {
                if (v <= sum) {
                    cost.merge(v, t, Math::min); // halvings only
                }
            }
            int[] next = best.clone(); // skip this element
            for (Map.Entry<Integer, Integer> e : cost.entrySet()) {
                int v = e.getKey();
                int c = e.getValue();
                for (int s = v; s <= sum; s++) {
                    if (best[s - v] + c < next[s]) {
                        next[s] = best[s - v] + c;
                    }
                }
            }
            best = next;
        }
        return best[sum] >= inf ? -1 : best[sum];
    }
}
