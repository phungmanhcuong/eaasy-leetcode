class Solution {
    public int[] applyOperations(int[] nums) {
        int[] a = nums.clone();
        int n = a.length;
        for (int i = 0; i + 1 < n; i++) {
            if (a[i] == a[i + 1]) {
                a[i] *= 2; // one step at a time, in order
                a[i + 1] = 0;
            }
        }
        int k = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] != 0) {
                a[k++] = a[i]; // non-zero numbers to the front, in order
            }
        }
        while (k < n) {
            a[k++] = 0;
        }
        return a;
    }
}
