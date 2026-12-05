class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        // sort the positions by value, so the original indices survive the sort
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(nums[a], nums[b]));
        int lo = 0;
        int hi = n - 1;
        while (lo < hi) {
            long sum = (long) nums[order[lo]] + nums[order[hi]];
            if (sum == target) {
                return new int[] {order[lo], order[hi]};
            }
            if (sum < target) {
                lo++; // only a larger left value can reach the target
            } else {
                hi--; // only a smaller right value can reach the target
            }
        }
        return new int[0];
    }
}
