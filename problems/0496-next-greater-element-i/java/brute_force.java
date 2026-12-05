class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] res = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            res[i] = -1;
            boolean found = false; // have we passed nums1[i] in nums2?
            for (int y : nums2) {
                if (found && y > nums1[i]) {
                    res[i] = y;
                    break;
                }
                if (y == nums1[i]) {
                    found = true;
                }
            }
        }
        return res;
    }
}
