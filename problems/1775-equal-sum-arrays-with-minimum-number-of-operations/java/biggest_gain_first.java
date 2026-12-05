class Solution {
    public int minOperations(int[] nums1, int[] nums2) {
        int s1 = 0;
        int s2 = 0;
        for (int x : nums1) {
            s1 += x;
        }
        for (int x : nums2) {
            s2 += x;
        }
        if (s1 == s2) {
            return 0;
        }
        int[] big = s1 > s2 ? nums1 : nums2;
        int[] small = s1 > s2 ? nums2 : nums1;
        int gap = Math.abs(s1 - s2);
        int[] gains = new int[6]; // gains[g]: numbers that can close the gap by g
        for (int x : big) {
            gains[x - 1]++; // lower it to 1
        }
        for (int x : small) {
            gains[6 - x]++; // raise it to 6
        }
        int ops = 0;
        for (int g = 5; g >= 1 && gap > 0; g--) { // the biggest changes first
            int use = Math.min(gains[g], (gap + g - 1) / g);
            ops += use;
            gap -= use * g;
        }
        return gap > 0 ? -1 : ops;
    }
}
