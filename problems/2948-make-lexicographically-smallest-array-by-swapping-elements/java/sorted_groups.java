class Solution {
    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int n = nums.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(nums[a], nums[b])); // indexes by value
        int[] res = new int[n];
        int start = 0;
        for (int i = 1; i <= n; i++) {
            if (i == n || nums[order[i]] - nums[order[i - 1]] > limit) { // a big gap ends the group
                int[] positions = new int[i - start];
                for (int t = start; t < i; t++) {
                    positions[t - start] = order[t];
                }
                Arrays.sort(positions);
                for (int t = 0; t < positions.length; t++) {
                    res[positions[t]] = nums[order[start + t]]; // smallest value to the leftmost spot
                }
                start = i;
            }
        }
        return res;
    }
}
