class Solution {
    public int minOperations(int[] nums) {
        int[] a = nums.clone();
        int n = a.length;
        int ops = 0;
        for (int i = 0; i + 2 < n; i++) {
            if (a[i] == 0) { // only the window starting here can still fix a[i]
                a[i] ^= 1;
                a[i + 1] ^= 1;
                a[i + 2] ^= 1;
                ops++;
            }
        }
        return a[n - 2] == 1 && a[n - 1] == 1 ? ops : -1;
    }
}
