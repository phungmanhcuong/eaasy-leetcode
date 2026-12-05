class Solution {
    public long minOperations(int[] nums1, int[] nums2, int k) {
        long up = 0;
        long down = 0;
        for (int i = 0; i < nums1.length; i++) {
            long d = (long) nums2[i] - nums1[i];
            if (d == 0) {
                continue;
            }
            if (k == 0 || d % k != 0) {
                return -1; // steps of k cannot close this gap
            }
            if (d > 0) {
                up += d;
            } else {
                down -= d;
            }
        }
        return up == down ? (k == 0 ? 0 : up / k) : -1; // every +k is paired with a -k
    }
}
