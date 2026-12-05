class Solution {
    public int minChanges(int[] nums, int k) {
        int n = nums.length;
        int[] diff = new int[k + 2]; // diff[x]: change in total cost when the target goes from x - 1 to x
        for (int i = 0; i < n / 2; i++) {
            int a = Math.min(nums[i], nums[n - 1 - i]);
            int b = Math.max(nums[i], nums[n - 1 - i]);
            int d = b - a; // free target
            int reach = Math.max(b, k - a); // biggest target one change can reach
            // cost: 1 everywhere, 0 at d, 2 beyond reach
            diff[0] += 1;
            diff[d] -= 1;
            diff[d + 1] += 1;
            diff[reach + 1] += 1;
        }
        int best = Integer.MAX_VALUE;
        int cost = 0;
        for (int x = 0; x <= k; x++) {
            cost += diff[x];
            best = Math.min(best, cost);
        }
        return best;
    }
}
