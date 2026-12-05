class Solution {
    public int findPairs(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        int pairs = 0;
        int lo = 0;
        int hi = 1;
        while (lo < n && hi < n) {
            if (hi <= lo) {
                hi = lo + 1; // a pair needs two different positions, with hi to the right of lo
            } else if (a[hi] - a[lo] < k) {
                hi++; // gap too small: widen
            } else if (a[hi] - a[lo] > k) {
                lo++; // gap too large: narrow
            } else {
                pairs++;
                int low = a[lo];
                while (lo < n && a[lo] == low) {
                    lo++; // skip every copy of the smaller value: the pair is counted once
                }
            }
        }
        return pairs;
    }
}
