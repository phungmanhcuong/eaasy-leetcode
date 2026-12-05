class Solution {
    public int minNumber(int[] nums1, int[] nums2) {
        boolean[] in1 = new boolean[10];
        int a = 9;
        for (int x : nums1) {
            in1[x] = true;
            a = Math.min(a, x);
        }
        int b = 9;
        int common = 10;
        for (int x : nums2) {
            b = Math.min(b, x);
            if (in1[x]) {
                common = Math.min(common, x); // one digit from both arrays at once
            }
        }
        if (common < 10) {
            return common;
        }
        return Math.min(a, b) * 10 + Math.max(a, b); // the smaller digit goes first
    }
}
