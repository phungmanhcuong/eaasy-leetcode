class Solution {
    public int[] constructTransformedArray(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            int j = ((i + nums[i]) % n + n) % n; // also works for negative steps
            res[i] = nums[j];
        }
        return res;
    }
}
