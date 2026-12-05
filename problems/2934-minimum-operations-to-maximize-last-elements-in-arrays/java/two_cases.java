class Solution {
    public int minOperations(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int keep = count(nums1, nums2, nums1[n - 1], nums2[n - 1]); // last pair stays
        int swap = count(nums1, nums2, nums2[n - 1], nums1[n - 1]); // last pair swaps
        if (swap >= 0) {
            swap++; // the swap of the last pair counts too
        }
        if (keep < 0) {
            return swap;
        }
        return swap < 0 ? keep : Math.min(keep, swap);
    }

    /** Swaps needed so that every earlier pair fits under the two last values (or -1). */
    private int count(int[] a, int[] b, int lastA, int lastB) {
        int swaps = 0;
        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] <= lastA && b[i] <= lastB) {
                continue; // fine as it is
            }
            if (b[i] <= lastA && a[i] <= lastB) {
                swaps++; // fine after a swap
            } else {
                return -1;
            }
        }
        return swaps;
    }
}
