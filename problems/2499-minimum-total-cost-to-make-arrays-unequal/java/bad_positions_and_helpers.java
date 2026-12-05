class Solution {
    public long minimumTotalCost(int[] nums1, int[] nums2) {
        int n = nums1.length;
        long cost = 0;
        int bad = 0; // positions where the two arrays match (they must move)
        int[] count = new int[n + 1]; // how often each value sits at a bad position
        int top = 0; // the most common value at bad positions
        for (int i = 0; i < n; i++) {
            if (nums1[i] == nums2[i]) {
                cost += i;
                bad++;
                if (++count[nums1[i]] > count[top]) {
                    top = nums1[i];
                }
            }
        }
        int extra = 2 * count[top] - bad; // helpers still needed so `top` can be spread out
        for (int i = 0; i < n && extra > 0; i++) {
            if (nums1[i] != nums2[i] && nums1[i] != top && nums2[i] != top) {
                cost += i; // a position that can take a `top` without causing a new match
                extra--;
            }
        }
        return extra > 0 ? -1 : cost;
    }
}
