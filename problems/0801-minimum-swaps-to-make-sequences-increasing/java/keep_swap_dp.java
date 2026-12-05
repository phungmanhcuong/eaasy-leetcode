class Solution {
    public int minSwap(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int keep = 0; // fewest swaps for the prefix when position i is not swapped
        int swap = 1; // fewest swaps for the prefix when position i is swapped
        for (int i = 1; i < n; i++) {
            int nextKeep = Integer.MAX_VALUE;
            int nextSwap = Integer.MAX_VALUE;
            // the two positions are in order as they stand: do the same thing at both (keep-keep or swap-swap)
            if (nums1[i - 1] < nums1[i] && nums2[i - 1] < nums2[i]) {
                nextKeep = keep;
                nextSwap = swap + 1;
            }
            // they are in order crosswise: do different things (swap-keep or keep-swap)
            if (nums1[i - 1] < nums2[i] && nums2[i - 1] < nums1[i]) {
                nextKeep = Math.min(nextKeep, swap);
                nextSwap = Math.min(nextSwap, keep + 1);
            }
            keep = nextKeep;
            swap = nextSwap;
        }
        return Math.min(keep, swap);
    }
}
