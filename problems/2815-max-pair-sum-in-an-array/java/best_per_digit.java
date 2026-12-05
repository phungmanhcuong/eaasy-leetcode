class Solution {
    public int maxSum(int[] nums) {
        int[] biggest = new int[10]; // the biggest number seen so far for each largest digit (0 = none)
        int best = -1;
        for (int x : nums) {
            int d = 0;
            for (int y = x; y > 0; y /= 10) {
                d = Math.max(d, y % 10);
            }
            if (biggest[d] > 0) {
                best = Math.max(best, biggest[d] + x); // pair with the biggest earlier one
            }
            biggest[d] = Math.max(biggest[d], x);
        }
        return best;
    }
}
