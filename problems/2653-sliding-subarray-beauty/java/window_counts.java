class Solution {
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {
        int n = nums.length;
        int[] count = new int[101]; // count[v + 50]: copies of v in the window
        int[] res = new int[n - k + 1];
        for (int i = 0; i < n; i++) {
            count[nums[i] + 50]++;
            if (i >= k) {
                count[nums[i - k] + 50]--; // this number left the window
            }
            if (i >= k - 1) {
                int seen = 0;
                for (int v = -50; v < 0; v++) { // only negative numbers count
                    seen += count[v + 50];
                    if (seen >= x) {
                        res[i - k + 1] = v; // the x-th smallest negative number
                        break;
                    }
                }
            }
        }
        return res;
    }
}
