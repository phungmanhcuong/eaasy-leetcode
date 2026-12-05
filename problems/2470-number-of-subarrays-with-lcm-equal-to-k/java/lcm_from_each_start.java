class Solution {
    public int subarrayLCM(int[] nums, int k) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            long l = 1;
            for (int j = i; j < nums.length; j++) {
                l = l / gcd(l, nums[j]) * nums[j];
                if (k % l != 0) {
                    break; // the LCM only grows: it can never come back to k
                }
                if (l == k) {
                    count++;
                }
            }
        }
        return count;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
