class Solution {
    private int[] buffer;

    public int[] sortArray(int[] nums) {
        int[] a = nums.clone();
        buffer = new int[a.length];
        sort(a, 0, a.length - 1);
        return a;
    }

    private void sort(int[] a, int lo, int hi) {
        if (lo >= hi) {
            return;
        }
        int mid = lo + (hi - lo) / 2;
        sort(a, lo, mid);
        sort(a, mid + 1, hi);
        // merge the two sorted halves through the buffer
        int i = lo;
        int j = mid + 1;
        int k = lo;
        while (i <= mid && j <= hi) {
            buffer[k++] = a[i] <= a[j] ? a[i++] : a[j++]; // <= keeps equal elements in order (stable)
        }
        while (i <= mid) {
            buffer[k++] = a[i++];
        }
        while (j <= hi) {
            buffer[k++] = a[j++];
        }
        System.arraycopy(buffer, lo, a, lo, hi - lo + 1);
    }
}
