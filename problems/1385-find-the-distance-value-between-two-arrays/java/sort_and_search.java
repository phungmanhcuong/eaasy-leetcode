class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int[] b = arr2.clone();
        Arrays.sort(b);
        int count = 0;
        for (int x : arr1) {
            int lo = 0;
            int hi = b.length; // first value >= x - d
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (b[mid] < x - d) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            if (lo == b.length || b[lo] > x + d) {
                count++; // nothing of arr2 lies in [x - d, x + d]
            }
        }
        return count;
    }
}
