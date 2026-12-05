class Solution {
    public long splitArray(int[] nums) {
        int n = nums.length;
        boolean[] incUpTo = new boolean[n]; // nums[0..i] strictly increasing
        boolean[] decFrom = new boolean[n]; // nums[i..n-1] strictly decreasing
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            incUpTo[i] = i == 0 || (incUpTo[i - 1] && nums[i - 1] < nums[i]);
            prefix[i + 1] = prefix[i] + nums[i];
        }
        for (int i = n - 1; i >= 0; i--) {
            decFrom[i] = i == n - 1 || (decFrom[i + 1] && nums[i] > nums[i + 1]);
        }
        long best = -1;
        for (int i = 0; i + 1 < n; i++) { // left = 0..i, right = i+1..n-1
            if (incUpTo[i] && decFrom[i + 1]) {
                long diff = Math.abs(prefix[i + 1] - (prefix[n] - prefix[i + 1]));
                if (best == -1 || diff < best) {
                    best = diff;
                }
            }
        }
        return best;
    }
}
