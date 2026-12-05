class Solution {
    public int[] getAverages(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n];
        Arrays.fill(res, -1);
        long size = 2L * k + 1;
        if (size > n) {
            return res; // no index has k neighbours on both sides
        }
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            if (i >= size) {
                sum -= nums[i - (int) size]; // drop the number that left the window
            }
            if (i >= size - 1) {
                res[i - k] = (int) (sum / size); // the window's centre
            }
        }
        return res;
    }
}
