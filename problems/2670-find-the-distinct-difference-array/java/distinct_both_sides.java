class Solution {
    public int[] distinctDifferenceArray(int[] nums) {
        int n = nums.length;
        int[] suffix = new int[n + 1]; // suffix[i]: distinct values in nums[i..]
        Set<Integer> seen = new HashSet<>();
        for (int i = n - 1; i >= 0; i--) {
            seen.add(nums[i]);
            suffix[i] = seen.size();
        }
        seen.clear();
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            seen.add(nums[i]);
            res[i] = seen.size() - suffix[i + 1]; // prefix up to i minus the suffix after i
        }
        return res;
    }
}
