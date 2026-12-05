class Solution {
    public boolean canDistribute(int[] nums, int[] quantity) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int x : nums) {
            freq.merge(x, 1, Integer::sum);
        }
        int m = quantity.length;
        int full = (1 << m) - 1;
        int[] need = new int[1 << m]; // need[mask]: total items wanted by the customers in mask
        for (int mask = 1; mask <= full; mask++) {
            int low = Integer.numberOfTrailingZeros(mask);
            need[mask] = need[mask & (mask - 1)] + quantity[low];
        }
        boolean[] can = new boolean[1 << m]; // can[mask]: these customers can be served by the counts so far
        can[0] = true;
        for (int count : freq.values()) {
            boolean[] next = can.clone();
            for (int mask = 1; mask <= full; mask++) {
                if (next[mask]) {
                    continue;
                }
                for (int sub = mask; sub > 0; sub = (sub - 1) & mask) { // this number serves the customers in sub
                    if (need[sub] <= count && can[mask ^ sub]) {
                        next[mask] = true;
                        break;
                    }
                }
            }
            can = next;
        }
        return can[full];
    }
}
