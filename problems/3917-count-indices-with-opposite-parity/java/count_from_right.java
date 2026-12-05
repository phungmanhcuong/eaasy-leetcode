class Solution {
    public int[] countOppositeParity(int[] nums) {
        int n = nums.length;
        int[] seen = new int[2]; // even and odd numbers to the right
        int[] ans = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            int p = nums[i] % 2;
            ans[i] = seen[1 - p]; // the other parity
            seen[p]++;
        }
        return ans;
    }
}
