class Solution {
    public int minimizeMax(int[] nums, int p) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int lo = 0;
        int hi = a[a.length - 1] - a[0];
        while (lo < hi) { // the smallest d that allows p pairs
            int mid = lo + (hi - lo) / 2;
            int pairs = 0;
            for (int i = 0; i + 1 < a.length && pairs < p; i++) {
                if (a[i + 1] - a[i] <= mid) {
                    pairs++;
                    i++; // both are used: skip the partner
                }
            }
            if (pairs >= p) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
