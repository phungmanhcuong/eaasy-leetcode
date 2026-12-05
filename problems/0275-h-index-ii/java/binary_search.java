class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int lo = 0;
        int hi = n; // first index i with citations[i] >= n - i; n when there is none
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (citations[mid] >= n - mid) {
                hi = mid; // the n - mid papers from mid on all have at least n - mid citations
            } else {
                lo = mid + 1;
            }
        }
        return n - lo;
    }
}
