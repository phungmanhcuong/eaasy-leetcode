class Solution {
    public int minimumXORSum(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int[] best = new int[1 << n]; // best[used]: smallest sum, the first bitCount(used) of nums1 matched
        Arrays.fill(best, Integer.MAX_VALUE);
        best[0] = 0;
        for (int used = 0; used < (1 << n); used++) {
            if (best[used] == Integer.MAX_VALUE) {
                continue;
            }
            int i = Integer.bitCount(used); // the next element of nums1 to match
            if (i == n) {
                continue;
            }
            for (int j = 0; j < n; j++) {
                if ((used >> j & 1) == 0) {
                    int next = used | (1 << j);
                    best[next] = Math.min(best[next], best[used] + (nums1[i] ^ nums2[j]));
                }
            }
        }
        return best[(1 << n) - 1];
    }
}
