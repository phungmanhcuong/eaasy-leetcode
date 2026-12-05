class Solution {
    public int minRemovals(int[] nums, int target) {
        final int size = 1 << 14;
        int[] kept = new int[size]; // most numbers kept so far whose XOR is x (-1: impossible)
        Arrays.fill(kept, -1);
        kept[0] = 0; // keep nothing
        for (int v : nums) {
            int[] next = kept.clone(); // remove v
            for (int x = 0; x < size; x++) {
                if (kept[x] >= 0) {
                    next[x ^ v] = Math.max(next[x ^ v], kept[x] + 1); // keep v
                }
            }
            kept = next;
        }
        return kept[target] < 0 ? -1 : nums.length - kept[target];
    }
}
