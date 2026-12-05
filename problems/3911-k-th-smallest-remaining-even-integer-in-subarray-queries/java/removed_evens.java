class Solution {
    public int[] kthRemainingInteger(int[] nums, int[][] queries) {
        int n = nums.length;
        int[] evenBefore = new int[n + 1]; // how many even numbers among nums[0 .. i - 1]
        List<Long> evens = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            evenBefore[i + 1] = evenBefore[i];
            if (nums[i] % 2 == 0) {
                evenBefore[i + 1]++;
                evens.add((long) nums[i]);
            }
        }
        int[] ans = new int[queries.length];
        for (int qi = 0; qi < queries.length; qi++) {
            int start = evenBefore[queries[qi][0]];
            int end = evenBefore[queries[qi][1] + 1]; // removed evens are evens[start .. end - 1]
            long k = queries[qi][2];
            int lo = start;
            int hi = end;
            while (lo < hi) { // first removed even with at least k survivors before it
                int mid = (lo + hi) / 2;
                long survivors = evens.get(mid) / 2 - (mid - start + 1);
                if (survivors < k) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            long before = lo - start; // removed evens that come before the answer
            ans[qi] = (int) (2 * (k + before));
        }
        return ans;
    }
}
