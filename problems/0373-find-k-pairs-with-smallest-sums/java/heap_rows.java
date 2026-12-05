class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        // heap entries {i, j}: the pair nums1[i] + nums2[j]; smallest sum on top
        PriorityQueue<int[]> heap = new PriorityQueue<>(
                (p, q) -> Long.compare((long) nums1[p[0]] + nums2[p[1]], (long) nums1[q[0]] + nums2[q[1]]));
        for (int i = 0; i < Math.min(k, nums1.length); i++) {
            heap.add(new int[] {i, 0}); // each row i starts with its smallest pair; rows beyond k can never be needed
        }
        List<List<Integer>> res = new ArrayList<>();
        while (res.size() < k && !heap.isEmpty()) {
            int[] top = heap.poll();
            res.add(List.of(nums1[top[0]], nums2[top[1]]));
            if (top[1] + 1 < nums2.length) {
                heap.add(new int[] {top[0], top[1] + 1}); // the next pair of the same row
            }
        }
        return res;
    }
}
