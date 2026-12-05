class Solution {
    public int smallestDistancePair(int[] nums, int k) {
        int max = 0;
        for (int x : nums) {
            max = Math.max(max, x);
        }
        int[] count = new int[max + 1]; // count[d]: number of pairs at distance d
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                count[Math.abs(nums[i] - nums[j])]++;
            }
        }
        for (int d = 0; d <= max; d++) {
            k -= count[d];
            if (k <= 0) {
                return d;
            }
        }
        return -1;
    }
}
