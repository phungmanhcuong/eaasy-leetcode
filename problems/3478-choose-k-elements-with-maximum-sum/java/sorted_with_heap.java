class Solution {
    public long[] findMaxSum(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(nums1[a], nums1[b]));
        PriorityQueue<Integer> heap = new PriorityQueue<>(); // the k largest nums2 values so far
        long sum = 0;
        long[] res = new long[n];
        int i = 0;
        while (i < n) {
            int j = i;
            while (j < n && nums1[order[j]] == nums1[order[i]]) {
                res[order[j]] = sum; // only strictly smaller nums1 values are in the heap
                j++;
            }
            for (int t = i; t < j; t++) { // now add this group
                heap.add(nums2[order[t]]);
                sum += nums2[order[t]];
                if (heap.size() > k) {
                    sum -= heap.poll(); // drop the smallest
                }
            }
            i = j;
        }
        return res;
    }
}
