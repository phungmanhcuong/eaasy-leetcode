class Solution {
    public int maxWidthRamp(int[] nums) {
        int n = nums.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> nums[a] != nums[b] ? Integer.compare(nums[a], nums[b]) : Integer.compare(a, b));
        int best = 0;
        int smallestIndex = n; // smallest index among the values not larger than the current one
        for (int j : order) {
            best = Math.max(best, j - smallestIndex);
            smallestIndex = Math.min(smallestIndex, j);
        }
        return best;
    }
}
