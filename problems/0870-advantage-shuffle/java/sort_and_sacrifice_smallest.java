class Solution {
    public int[] advantageCount(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int[] sorted = nums1.clone();
        Arrays.sort(sorted);
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> nums2[b] - nums2[a]); // positions of nums2 from its largest value down
        int[] res = new int[n];
        int lo = 0; // smallest number still available
        int hi = n - 1; // largest number still available
        for (int idx : order) {
            if (sorted[hi] > nums2[idx]) {
                res[idx] = sorted[hi--]; // our best beats their best remaining: use it
            } else {
                res[idx] = sorted[lo++]; // nothing can beat it: lose with the weakest number
            }
        }
        return res;
    }
}
