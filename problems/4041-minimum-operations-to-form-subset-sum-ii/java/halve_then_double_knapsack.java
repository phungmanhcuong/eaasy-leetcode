class Solution {
    public int minOperations(int[] nums, int sum) {
        final int inf = Integer.MAX_VALUE / 2;
        int[] best = new int[sum + 1]; // fewest operations to make each total from the elements so far
        Arrays.fill(best, inf);
        best[0] = 0;
        for (int x : nums) {
            Map<Integer, Integer> cost = new HashMap<>(); // value -> fewest operations to reach it
            int b = 0;
            for (int base = x; base > 0; base /= 2, b++) { // b halvings first
                int a = 0;
                for (long v = base; v <= sum; v *= 2, a++) { // then a doublings
                    cost.merge((int) v, a + b, Math::min);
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
