class Solution {
    public int maxSum(int[] nums1, int[] nums2) {
        int i = 0;
        int j = 0;
        long a = 0; // sum of nums1 since the last shared value
        long b = 0; // sum of nums2 since the last shared value
        long total = 0;
        while (i < nums1.length || j < nums2.length) {
            if (j == nums2.length || (i < nums1.length && nums1[i] < nums2[j])) {
                a += nums1[i++];
            } else if (i == nums1.length || nums2[j] < nums1[i]) {
                b += nums2[j++];
            } else { // a value in both arrays: we may switch here
                total += Math.max(a, b) + nums1[i];
                a = 0;
                b = 0;
                i++;
                j++;
            }
        }
        total += Math.max(a, b); // the last stretch
        return (int) (total % 1_000_000_007);
    }
}
