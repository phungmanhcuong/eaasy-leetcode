class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int lo = 0;
        int hi = arr.length - 1;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1; // mid < hi, so mid + 1 is a valid index
            if (arr[mid] < arr[mid + 1]) {
                lo = mid + 1; // still climbing: the peak is to the right of mid
            } else {
                hi = mid; // descending: the peak is mid or to its left
            }
        }
        return lo;
    }
}
