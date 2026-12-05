class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n = mountainArr.length();
        // 1. the peak: the first index whose right neighbour is smaller
        int lo = 0;
        int hi = n - 1;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (mountainArr.get(mid) < mountainArr.get(mid + 1)) {
                lo = mid + 1; // still climbing: the peak is to the right
            } else {
                hi = mid;
            }
        }
        int peak = lo;
        // 2. the ascending part first: it holds the smaller index
        int found = search(mountainArr, target, 0, peak, true);
        if (found >= 0) {
            return found;
        }
        // 3. the descending part
        return search(mountainArr, target, peak + 1, n - 1, false);
    }

    private int search(MountainArray arr, int target, int lo, int hi, boolean ascending) {
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            int value = arr.get(mid);
            if (value == target) {
                return mid;
            }
            if ((value < target) == ascending) {
                lo = mid + 1; // the target lies further along the slope
            } else {
                hi = mid - 1;
            }
        }
        return -1;
    }
}
