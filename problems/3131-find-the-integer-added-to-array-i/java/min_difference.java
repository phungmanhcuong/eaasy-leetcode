class Solution {
    public int addedInteger(int[] nums1, int[] nums2) {
        int a = Integer.MAX_VALUE;
        int b = Integer.MAX_VALUE;
        for (int x : nums1) {
            a = Math.min(a, x);
        }
        for (int x : nums2) {
            b = Math.min(b, x);
        }
        return b - a; // the smallest number moved by x as well
    }
}
