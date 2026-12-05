class Solution {
    public int earliestSecondToMarkIndices(int[] nums, int[] changeIndices) {
        int m = changeIndices.length;
        int lo = 1;
        int hi = m + 1; // m + 1 means "never"
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (canFinish(nums, changeIndices, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo > m ? -1 : lo;
    }

    /** Can every index be marked within the first t seconds? */
    private boolean canFinish(int[] nums, int[] change, int t) {
        int n = nums.length;
        int[] last = new int[n]; // the last second (1-based) each index can be marked, 0 = never
        for (int s = 1; s <= t; s++) {
            last[change[s - 1] - 1] = s;
        }
        for (int v : last) {
            if (v == 0) {
                return false; // this index never comes up
            }
        }
        long spare = 0; // seconds saved up for counting down
        for (int s = 1; s <= t; s++) {
            int i = change[s - 1] - 1;
            if (last[i] == s) { // last chance to mark index i
                if (spare < nums[i]) {
                    return false; // not enough time to count it down to 0
                }
                spare -= nums[i];
            } else {
                spare++;
            }
        }
        return true;
    }
}
