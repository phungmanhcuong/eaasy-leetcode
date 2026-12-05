class Solution {
    public int[] maxSubsequence(int[] nums, int k) {
        int n = nums.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) {
            idx[i] = i;
        }
        Arrays.sort(idx, (a, b) -> nums[b] - nums[a]); // largest numbers first
        int[] keep = new int[k];
        for (int i = 0; i < k; i++) {
            keep[i] = idx[i];
        }
        Arrays.sort(keep); // back to the original order
        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = nums[keep[i]];
        }
        return res;
    }
}
