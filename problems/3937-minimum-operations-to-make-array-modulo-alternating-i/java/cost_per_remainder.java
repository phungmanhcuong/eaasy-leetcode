class Solution {
    public int minOperations(int[] nums, int k) {
        long[] evenCost = new long[k]; // cost to give every even index remainder r
        long[] oddCost = new long[k];
        for (int i = 0; i < nums.length; i++) {
            int have = nums[i] % k;
            for (int r = 0; r < k; r++) {
                int d = Math.abs(have - r);
                int steps = Math.min(d, k - d); // move up or down, whichever is shorter
                if (i % 2 == 0) {
                    evenCost[r] += steps;
                } else {
                    oddCost[r] += steps;
                }
            }
        }
        long best = Long.MAX_VALUE;
        for (int x = 0; x < k; x++) {
            for (int y = 0; y < k; y++) {
                if (x != y) {
                    best = Math.min(best, evenCost[x] + oddCost[y]);
                }
            }
        }
        return (int) best;
    }
}
