class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int m = n - 1;
        long[] d = new long[m]; // d[i] = nums[i + 1] - nums[i]
        for (int i = 0; i < m; i++) {
            d[i] = (long) nums[i + 1] - nums[i];
        }
        int[] endRun = new int[m]; // equal differences ending at i
        int[] startRun = new int[m]; // equal differences starting at i
        int best = 0;
        for (int i = 0; i < m; i++) {
            endRun[i] = i > 0 && d[i] == d[i - 1] ? endRun[i - 1] + 1 : 1;
            best = Math.max(best, Math.min(n, endRun[i] + 2)); // the run, plus one changed number next to it
        }
        for (int i = m - 1; i >= 0; i--) {
            startRun[i] = i + 1 < m && d[i] == d[i + 1] ? startRun[i + 1] + 1 : 1;
        }
        for (int i = 1; i + 1 < n; i++) { // change nums[i] to the average of its neighbours
            long gap = (long) nums[i + 1] - nums[i - 1];
            if (gap % 2 != 0) {
                continue;
            }
            long step = gap / 2;
            int left = i - 2 >= 0 && d[i - 2] == step ? endRun[i - 2] : 0;
            int right = i + 1 < m && d[i + 1] == step ? startRun[i + 1] : 0;
            best = Math.max(best, left + right + 3); // two new differences, plus one for the count of numbers
        }
        return best;
    }
}
