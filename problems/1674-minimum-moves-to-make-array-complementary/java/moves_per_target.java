class Solution {
    public int minMoves(int[] nums, int limit) {
        int n = nums.length;
        int[] diff = new int[2 * limit + 2]; // changes in "moves needed" as the target sum T grows
        for (int i = 0; i < n / 2; i++) {
            int a = Math.min(nums[i], nums[n - 1 - i]);
            int b = Math.max(nums[i], nums[n - 1 - i]);
            diff[2] += 2; // by default, both numbers must change
            diff[a + 1] -= 1; // from a + 1 on, changing only b is enough ...
            diff[a + b] -= 1; // ... and at exactly a + b nothing changes
            diff[a + b + 1] += 1;
            diff[b + limit + 1] += 1; // above b + limit, both must change again
        }
        int best = Integer.MAX_VALUE;
        int moves = 0;
        for (int t = 2; t <= 2 * limit; t++) {
            moves += diff[t];
            best = Math.min(best, moves);
        }
        return best;
    }
}
