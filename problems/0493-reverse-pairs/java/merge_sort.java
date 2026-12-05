class Solution {
    private int[] tmp;

    public int reversePairs(int[] nums) {
        int[] a = nums.clone();
        tmp = new int[a.length];
        return sort(a, 0, a.length - 1);
    }

    /** Sorts a[lo..hi] and returns the number of pairs i < j in it with a[i] > 2 * a[j]. */
    private int sort(int[] a, int lo, int hi) {
        if (lo >= hi) {
            return 0;
        }
        int mid = (lo + hi) >>> 1;
        int count = sort(a, lo, mid) + sort(a, mid + 1, hi);
        // both halves are sorted: for a growing left element, the qualifying right elements form a growing prefix
        int j = mid + 1;
        for (int i = lo; i <= mid; i++) {
            while (j <= hi && (long) a[i] > 2L * a[j]) {
                j++;
            }
            count += j - (mid + 1);
        }
        // ordinary merge
        int i = lo;
        j = mid + 1;
        int k = lo;
        while (i <= mid && j <= hi) {
            tmp[k++] = a[i] <= a[j] ? a[i++] : a[j++];
        }
        while (i <= mid) {
            tmp[k++] = a[i++];
        }
        while (j <= hi) {
            tmp[k++] = a[j++];
        }
        System.arraycopy(tmp, lo, a, lo, hi - lo + 1);
        return count;
    }
}
