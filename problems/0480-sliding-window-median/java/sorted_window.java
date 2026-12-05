class Solution {
    public double[] medianSlidingWindow(int[] nums, int k) {
        int[] window = new int[k]; // the current window, sorted
        double[] res = new double[nums.length - k + 1];
        int size = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i >= k) {
                int pos = lowerBound(window, size, nums[i - k]); // the leaving value is certainly there
                System.arraycopy(window, pos + 1, window, pos, size - pos - 1);
                size--;
            }
            int pos = lowerBound(window, size, nums[i]);
            System.arraycopy(window, pos, window, pos + 1, size - pos);
            window[pos] = nums[i];
            size++;
            if (i >= k - 1) {
                res[i - k + 1] = k % 2 == 1 ? window[k / 2] : ((double) window[k / 2 - 1] + window[k / 2]) / 2;
            }
        }
        return res;
    }

    private int lowerBound(int[] a, int size, int target) {
        int lo = 0;
        int hi = size;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (a[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
