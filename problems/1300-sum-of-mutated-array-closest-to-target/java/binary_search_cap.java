class Solution {
    public int findBestValue(int[] arr, int target) {
        int lo = 0;
        int hi = 0;
        for (int x : arr) {
            hi = Math.max(hi, x);
        }
        while (lo < hi) { // smallest cap whose capped sum reaches the target
            int mid = (lo + hi) / 2;
            if (cappedSum(arr, mid) < target) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        // the best is lo or lo - 1; on a tie the smaller cap wins
        if (lo > 0 && target - cappedSum(arr, lo - 1) <= cappedSum(arr, lo) - target) {
            return lo - 1;
        }
        return lo;
    }

    private int cappedSum(int[] arr, int cap) {
        int sum = 0;
        for (int x : arr) {
            sum += Math.min(x, cap);
        }
        return sum;
    }
}
