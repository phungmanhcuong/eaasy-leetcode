class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        int m = nums1.length;
        int n = nums2.length;
        PriorityQueue<int[]> heap = new PriorityQueue<>(
                (p, q) -> Long.compare((long) nums1[p[0]] + nums2[p[1]], (long) nums1[q[0]] + nums2[q[1]]));
        Set<Long> seen = new HashSet<>();
        heap.add(new int[] {0, 0});
        seen.add(0L);
        List<List<Integer>> res = new ArrayList<>();
        while (res.size() < k && !heap.isEmpty()) {
            int[] top = heap.poll();
            int i = top[0];
            int j = top[1];
            res.add(List.of(nums1[i], nums2[j]));
            // the two cells that can follow (i, j) in sorted order; each cell is pushed only once
            if (i + 1 < m && seen.add((long) (i + 1) * n + j)) {
                heap.add(new int[] {i + 1, j});
            }
            if (j + 1 < n && seen.add((long) i * n + j + 1)) {
                heap.add(new int[] {i, j + 1});
            }
        }
        return res;
    }
}
