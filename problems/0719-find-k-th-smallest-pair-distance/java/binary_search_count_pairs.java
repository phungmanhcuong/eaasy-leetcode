class Solution {
    public int smallestDistancePair(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int lo = 0;
        int hi = a[a.length - 1] - a[0];
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (pairsWithin(a, mid) >= k) {
                hi = mid; // at least k pairs have distance <= mid: the answer is mid or smaller
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /** Number of pairs (i < j) with a[j] - a[i] <= d, for sorted a. */
    private int pairsWithin(int[] a, int d) {
        int count = 0;
        int left = 0;
        for (int right = 0; right < a.length; right++) {
            while (a[right] - a[left] > d) {
                left++;
            }
            count += right - left; // partners of a[right] among the elements to its left
        }
        return count;
    }
}
