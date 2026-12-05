class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1; // last unplaced value of nums1
        int j = n - 1; // last unplaced value of nums2
        int write = m + n - 1; // next free cell, filled from the back
        while (j >= 0) { // once nums2 is used up, the rest of nums1 is already in place
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[write--] = nums1[i--];
            } else {
                nums1[write--] = nums2[j--];
            }
        }
    }
}
