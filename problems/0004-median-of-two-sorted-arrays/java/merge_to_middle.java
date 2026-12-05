class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int total = nums1.length + nums2.length;
        int i = 0;
        int j = 0;
        int prev = 0;
        int cur = 0;
        // take the smallest remaining value total/2 + 1 times; the last two taken are the middle
        for (int taken = 0; taken <= total / 2; taken++) {
            prev = cur;
            if (j == nums2.length || (i < nums1.length && nums1[i] <= nums2[j])) {
                cur = nums1[i++];
            } else {
                cur = nums2[j++];
            }
        }
        return total % 2 == 1 ? cur : (prev + (double) cur) / 2;
    }
}
