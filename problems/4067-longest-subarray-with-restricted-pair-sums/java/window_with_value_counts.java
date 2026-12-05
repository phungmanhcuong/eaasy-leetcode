class Solution {
    private int[] count = new int[501]; // copies of each value in the window

    public int maxSubarray(int[] nums) {
        int best = 0;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            int v = nums[right];
            count[v]++;
            while (breaks(v)) { // the new number is part of a bad triple
                count[nums[left]]--;
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    /** Does the window (which contains v) have a + b = c using v? */
    private boolean breaks(int v) {
        for (int a = 1; a < v; a++) { // v as the sum: a + (v - a) = v
            int b = v - a;
            if (count[a] > 0 && count[b] > 0 && (a != b || count[a] >= 2)) {
                return true;
            }
        }
        for (int a = 1; a + v <= 500; a++) { // v as a part: v + a = c
            if (count[a] == 0 || count[a + v] == 0) {
                continue;
            }
            if (a == v && count[v] < 2) {
                continue; // v + v needs two copies of v
            }
            return true;
        }
        return false;
    }
}
