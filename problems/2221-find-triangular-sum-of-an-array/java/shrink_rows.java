class Solution {
    public int triangularSum(int[] nums) {
        int[] a = nums.clone();
        for (int len = a.length; len > 1; len--) {
            for (int i = 0; i + 1 < len; i++) {
                a[i] = (a[i] + a[i + 1]) % 10; // the next row, written in place
            }
        }
        return a[0];
    }
}
