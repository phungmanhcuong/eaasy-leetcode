class Solution {
    public int minimumSize(int[] nums, int maxOperations) {
        int lo = 1;
        int hi = 1_000_000_000; // the smallest "largest bag" that is reachable
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            long splits = 0;
            for (int x : nums) {
                splits += (x - 1) / mid; // pieces of at most `mid` need this many cuts
            }
            if (splits <= maxOperations) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
