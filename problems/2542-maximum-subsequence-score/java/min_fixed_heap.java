class Solution {
    public long maxScore(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) {
            idx[i] = i;
        }
        Arrays.sort(idx, (a, b) -> nums2[b] - nums2[a]); // largest nums2 first
        PriorityQueue<Integer> heap = new PriorityQueue<>(); // the k largest nums1 so far
        long sum = 0;
        long best = 0;
        for (int i : idx) {
            heap.add(nums1[i]);
            sum += nums1[i];
            if (heap.size() > k) {
                sum -= heap.poll(); // drop the smallest nums1
            }
            if (heap.size() == k) {
                best = Math.max(best, sum * nums2[i]); // nums2[i] is the smallest nums2 so far
            }
        }
        return best;
    }
}
