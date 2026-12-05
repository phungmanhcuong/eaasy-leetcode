class Solution {
    public int[] sortArray(int[] nums) {
        int[] a = nums.clone();
        int n = a.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDown(a, i, n); // build a max-heap bottom-up
        }
        for (int end = n - 1; end > 0; end--) {
            int t = a[0]; // the maximum goes to its final position
            a[0] = a[end];
            a[end] = t;
            siftDown(a, 0, end); // restore the heap on the remaining prefix
        }
        return a;
    }

    private void siftDown(int[] a, int i, int size) {
        while (true) {
            int largest = i;
            int left = 2 * i + 1;
            int right = left + 1;
            if (left < size && a[left] > a[largest]) {
                largest = left;
            }
            if (right < size && a[right] > a[largest]) {
                largest = right;
            }
            if (largest == i) {
                return;
            }
            int t = a[i];
            a[i] = a[largest];
            a[largest] = t;
            i = largest;
        }
    }
}
