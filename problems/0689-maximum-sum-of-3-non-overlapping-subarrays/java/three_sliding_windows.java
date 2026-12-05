class Solution {
    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        long s1 = 0; // sums of three adjacent windows starting at i, i + k, i + 2k
        long s2 = 0;
        long s3 = 0;
        for (int i = 0; i < k; i++) {
            s1 += nums[i];
            s2 += nums[i + k];
            s3 += nums[i + 2 * k];
        }
        long best1 = s1; // best single window ending before the second window
        int at1 = 0;
        long best12 = s1 + s2; // best pair of windows ending before the third window
        int[] at12 = {0, k};
        long best123 = s1 + s2 + s3;
        int[] res = {0, k, 2 * k};
        for (int i = 1; i + 3 * k <= nums.length; i++) {
            s1 += nums[i + k - 1] - nums[i - 1];
            s2 += nums[i + 2 * k - 1] - nums[i + k - 1];
            s3 += nums[i + 3 * k - 1] - nums[i + 2 * k - 1];
            if (s1 > best1) {
                best1 = s1;
                at1 = i;
            }
            if (best1 + s2 > best12) {
                best12 = best1 + s2;
                at12 = new int[] {at1, i + k};
            }
            if (best12 + s3 > best123) {
                best123 = best12 + s3;
                res = new int[] {at12[0], at12[1], i + 2 * k};
            }
        }
        return res;
    }
}
