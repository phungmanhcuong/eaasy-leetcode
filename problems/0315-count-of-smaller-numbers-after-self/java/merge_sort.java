class Solution {
    private int[] nums;
    private int[] count;
    private int[] idx; // indices of nums, being sorted by value
    private int[] tmp;

    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        this.nums = nums;
        count = new int[n];
        idx = new int[n];
        tmp = new int[n];
        for (int i = 0; i < n; i++) {
            idx[i] = i;
        }
        sort(0, n - 1);
        List<Integer> res = new ArrayList<>(n);
        for (int c : count) {
            res.add(c);
        }
        return res;
    }

    private void sort(int lo, int hi) {
        if (lo >= hi) {
            return;
        }
        int mid = (lo + hi) >>> 1;
        sort(lo, mid);
        sort(mid + 1, hi);
        int i = lo;
        int j = mid + 1;
        int k = lo;
        while (i <= mid) {
            // move past every right-half element that is strictly smaller than the current left one
            while (j <= hi && nums[idx[j]] < nums[idx[i]]) {
                tmp[k++] = idx[j++];
            }
            count[idx[i]] += j - (mid + 1); // all of them were to its right in the original order
            tmp[k++] = idx[i++];
        }
        while (j <= hi) {
            tmp[k++] = idx[j++];
        }
        System.arraycopy(tmp, lo, idx, lo, hi - lo + 1);
    }
}
