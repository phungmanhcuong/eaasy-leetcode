class Solution {
    public long maximizeSum(int[] nums, int k) {
        long sum = 0;
        long[] gain = new long[nums.length];
        for (int i = 0; i < nums.length; i++) {
            char[] d = Integer.toString(nums[i]).toCharArray();
            Arrays.sort(d);
            long best = Long.parseLong(new StringBuilder(new String(d)).reverse().toString()); // largest digits first
            gain[i] = best - nums[i];
            sum += nums[i];
        }
        Arrays.sort(gain);
        for (int t = 0; t < k; t++) {
            sum += gain[gain.length - 1 - t]; // the k biggest gains (all are 0 or more)
        }
        return sum;
    }
}
