class Solution {
    public int minimumTime(List<Integer> nums1, List<Integer> nums2, int x) {
        int n = nums1.size();
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> nums2.get(a) - nums2.get(b)); // slow growers are reset first
        long[] saved = new long[n + 1]; // saved[j]: the most removed by resetting j indexes at seconds 1..j
        for (int idx : order) {
            for (int j = n; j >= 1; j--) {
                // reset this index at second j: it has grown to nums1 + j * nums2
                saved[j] = Math.max(saved[j], saved[j - 1] + nums1.get(idx) + (long) j * nums2.get(idx));
            }
        }
        long s1 = 0;
        long s2 = 0;
        for (int i = 0; i < n; i++) {
            s1 += nums1.get(i);
            s2 += nums2.get(i);
        }
        for (int t = 0; t <= n; t++) {
            if (s1 + t * s2 - saved[t] <= x) {
                return t;
            }
        }
        return -1;
    }
}
