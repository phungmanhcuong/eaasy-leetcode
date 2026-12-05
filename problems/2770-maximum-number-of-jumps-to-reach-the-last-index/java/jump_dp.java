class Solution {
    public int maximumJumps(int[] nums, int target) {
        int n = nums.length;
        int[] most = new int[n]; // most jumps to reach each index; -1 = cannot reach
        Arrays.fill(most, -1);
        most[0] = 0;
        for (int j = 1; j < n; j++) {
            for (int i = 0; i < j; i++) {
                if (most[i] >= 0 && Math.abs((long) nums[j] - nums[i]) <= target) {
                    most[j] = Math.max(most[j], most[i] + 1); // jump from i to j
                }
            }
        }
        return most[n - 1];
    }
}
