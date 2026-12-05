class Solution {
    public int minAbsDifference(int[] nums, int goal) {
        int n = nums.length;
        int[] left = sums(nums, 0, n / 2);
        int[] right = sums(nums, n / 2, n);
        Arrays.sort(right);
        long best = Long.MAX_VALUE;
        for (int a : left) {
            long want = (long) goal - a; // the best partner from the right half
            int lo = 0;
            int hi = right.length;
            while (lo < hi) { // first right sum >= want
                int mid = (lo + hi) / 2;
                if (right[mid] < want) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            if (lo < right.length) {
                best = Math.min(best, Math.abs(a + (long) right[lo] - goal));
            }
            if (lo > 0) {
                best = Math.min(best, Math.abs(a + (long) right[lo - 1] - goal));
            }
        }
        return (int) best;
    }

    /** All subset sums of nums[from..to). */
    private int[] sums(int[] nums, int from, int to) {
        int size = to - from;
        int[] res = new int[1 << size];
        for (int i = 0; i < size; i++) {
            int bit = 1 << i;
            for (int mask = 0; mask < bit; mask++) {
                res[mask | bit] = res[mask] + nums[from + i]; // add item i to every smaller subset
            }
        }
        return res;
    }
}
